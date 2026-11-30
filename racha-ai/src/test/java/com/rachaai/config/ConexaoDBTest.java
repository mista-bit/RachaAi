package com.rachaai.config;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ConexaoDBTest {
    @Test
    void usesAppDataForWindowsConfiguration() {
        String path = ConexaoDB.configPath(
                "Windows 11", "C:\\Users\\test\\AppData\\Roaming", null, null);

        assertEquals("C:\\Users\\test\\AppData\\Roaming\\RachaAi\\", path);
    }

    @Test
    void usesXdgConfigHomeForLinuxWhenAvailable() {
        String path = ConexaoDB.configPath(
                "Linux", null, "/home/test/.config", "/home/test");

        assertEquals("/home/test/.config/RachaAi/", path);
    }

    @Test
    void fallsBackToUserConfigDirectoryOnLinux() {
        String path = ConexaoDB.configPath(
                "Linux", null, "", "/home/test");

        assertEquals("/home/test/.config/RachaAi/", path);
    }

    @Test
    void failsClearlyWhenWindowsAppDataIsUnavailable() {
        assertThrows(IllegalStateException.class, () ->
                ConexaoDB.configPath("Windows 11", null, null, null));
    }

    @Test
    void rejectsUnsupportedOperatingSystems() {
        assertThrows(IllegalStateException.class, () ->
                ConexaoDB.configPath("Mac OS X", null, null, "/Users/test"));
    }
}
