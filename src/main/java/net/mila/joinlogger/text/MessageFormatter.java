package net.mila.joinlogger.text;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

import java.util.regex.Pattern;

public final class MessageFormatter {
    private static final MiniMessage MINI_MESSAGE = MiniMessage.miniMessage();
    private static final LegacyComponentSerializer LEGACY_FORMAT = LegacyComponentSerializer.legacyAmpersand();
    private static final Pattern MINI_MESSAGE_TAG =
            Pattern.compile("<[!/]?(?:[a-zA-Z][a-zA-Z0-9_-]*|#[0-9a-fA-F]{6})");

    private MessageFormatter() {
    }

    public static Component deserialize(String message) {
        if (MINI_MESSAGE_TAG.matcher(message).find()) {
            return MINI_MESSAGE.deserialize(message);
        }
        return LEGACY_FORMAT.deserialize(message);
    }
}
