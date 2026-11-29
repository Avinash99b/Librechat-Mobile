package com.garfiec.librechat.core.model.preferences

/**
 * Which speakers get a bubble background while the Message Bubble setting is on. The user picks
 * this per role so a chat can keep, say, their own prompts plain while the replies stay carded.
 *
 * [isUser] is the message author: true for the person typing, false for the assistant.
 */
enum class MessageBubbleMode {
    BOTH,
    ASSISTANT,
    USER,
    ;

    fun appliesTo(isUser: Boolean): Boolean = when (this) {
        BOTH -> true
        ASSISTANT -> !isUser
        USER -> isUser
    }

    fun toStorageString(): String = when (this) {
        BOTH -> "both"
        ASSISTANT -> "assistant"
        USER -> "user"
    }

    companion object {
        fun fromString(value: String?): MessageBubbleMode = when (value) {
            "assistant" -> ASSISTANT
            "user" -> USER
            else -> BOTH
        }
    }
}
