package com.maxdgf.minirandomizer.appwidget

/** Tries to parse specific enum's constant by given name.
 * If parsing failed, returns default value.
 *
 * @param name enum's constant name
 * @param default default value to return
 *
 * @return parsed enum's constant. */
inline fun <reified T : Enum<T>> parseEnumByNameOrDefault(name: String?, default: T): T =
    name?.let { text ->
        // try parse specific enum's constant by name or return default value
        runCatching { enumValueOf<T>(text) }.getOrDefault(default)
    } ?: default

/** Tries to parse specific enum's constant by given name.
 * If parsing failed, returns null.
 * @param name enum's constant name
 * @return parsed enum's constant or null. */
inline fun <reified T : Enum<T>> parseEnumByNameOrNull(name: String?): T? =
    name?.let { text ->
        // try parse specific enum's constant by name or return null
        runCatching { enumValueOf<T>(text) }.getOrNull()
    }