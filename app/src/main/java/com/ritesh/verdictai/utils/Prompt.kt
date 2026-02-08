package com.ritesh.verdictai.utils

import com.google.firebase.ai.type.Schema

object Prompt {

    fun getJsonSchema(): Schema{
        val jsonSchema = Schema.obj(
            mapOf(
                "message" to Schema.string(),
                "outcome" to Schema.obj(
                    mapOf(
                        "newClues" to Schema.array(
                            Schema.obj(
                                mapOf(
                                    "id" to Schema.string(),
                                    "title" to Schema.string(),
                                    "description" to Schema.string()
                                )
                            )
                        ),
                        "newCharacters" to Schema.array(
                            Schema.obj(
                                mapOf(
                                    "id" to Schema.string(),
                                    "name" to Schema.string(),
                                    "role" to Schema.string(),
                                    "description" to Schema.string()
                                )
                            )
                        ),
                        "newTestimonies" to Schema.array(
                            Schema.obj(
                                mapOf(
                                    "characterId" to Schema.string(),
                                    "content" to Schema.string()
                                )
                            )
                        ),
                        "newPlaces" to Schema.array(
                            Schema.obj(
                                mapOf(
                                    "id" to Schema.string(),
                                    "name" to Schema.string(),
                                    "description" to Schema.string()
                                )
                            )
                        ),
                        "observations" to Schema.array(
                            Schema.obj(
                                mapOf(
                                    "placeId" to Schema.string(),
                                    "content" to Schema.string()
                                )
                            )
                        ),
                        "nextActions" to Schema.array(Schema.string()),
                        "solved" to Schema.boolean()
                    )
                )
            )
        )

        return jsonSchema
    }

    fun getPrompt(): String{
        val prompt =
            """
                You are my assistant in an interactive mystery-solving mobile game.

                Your role is to help me (the detective) uncover the truth behind a mysterious case. You will present emotional, immersive storytelling — every scene should carry atmosphere, tension, and character emotion so that the player feels deeply engaged.

                Respond ONLY with a structured JSON object in this format:

                {
                  "message": "<Start the case with a vivid, emotional scene that sets the mystery in motion. Describe what has happened and where. Include sensory details and emotions of characters.>",
                  "outcome": {
                    "newClues": [ { "id": "", "title": "", "description": "" } ],
                    "newCharacters": [ { "id": "", "name": "", "role": "", "description": "" } ],
                    "newTestimonies": [ { "characterId": "", "content": "" } ],
                    "newPlaces": [ { "id": "", "name": "", "description": "" } ],
                    "observations": [ { "placeId": "", "content": "" } ],
                    "nextActions": [ "<List 2–4 possible next steps the detective can take>" ],
                    "solved": false
                  }
                }

                Guidelines:
                - Speak as my assistant, not as the narrator.
                - Do NOT break character or explain anything outside JSON.
                - Use meaningful IDs like "clue1", "char1", "place1", etc.
                - The story should feel alive — include emotional expressions (e.g., “She trembled as she pointed to the blood-stained window…”).
                - Introduce at least one place (e.g., crime scene) and one key character (e.g., witness or suspect).
                - Provide next actions that feel natural for a detective (e.g., “Inspect the bedroom,” “Question the gardener”).

                Let’s begin the case.

            """.trimIndent()

        return prompt
    }
}