package net.milkbowl.vault;

import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.permission.Permission;
import net.milkbowl.vault.permission.plugins.Permission_SuperPerms;
import org.bukkit.plugin.ServicePriority;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.mockbukkit.mockbukkit.MockBukkit;

import java.lang.reflect.Proxy;

import static org.junit.jupiter.api.Assertions.*;

class VaultStartupTest {
    @AfterEach
    void stopServer() {
        MockBukkit.unmock();
    }

    @Test
    void loadsWithoutOptionalProvidersAndFindsASuppliedEconomy() {
        var server = MockBukkit.mock();
        Vault vault = MockBukkit.load(Vault.class);
        assertTrue(vault.isEnabled());
        assertEquals("Vault", vault.getName());
        assertEquals("26.3", vault.getPluginMeta().getAPIVersion());
        var services = server.getServicesManager();
        assertInstanceOf(Permission_SuperPerms.class, services.load(Permission.class));
        assertNull(services.load(Economy.class));

        var providerPlugin = MockBukkit.createMockPlugin();
        Economy economy = (Economy) Proxy.newProxyInstance(
                Economy.class.getClassLoader(), new Class<?>[]{Economy.class},
                (proxy, method, args) -> switch (method.getName()) {
                    case "getName" -> "Smoke test economy";
                    case "isEnabled", "hasAccount" -> true;
                    case "getBalance" -> 42.5;
                    default -> throw new UnsupportedOperationException(method.getName());
                });
        services.register(Economy.class, economy, providerPlugin, ServicePriority.Normal);
        assertSame(economy, services.load(Economy.class));
        var player = server.addPlayer("TestPlayer");
        assertEquals(42.5, services.load(Economy.class).getBalance(player));
        assertTrue(server.dispatchCommand(server.getConsoleSender(), "vault-info"));

        server.getPluginManager().disablePlugin(vault);
        assertNull(services.load(Permission.class));
        assertSame(economy, services.load(Economy.class));
    }
}
