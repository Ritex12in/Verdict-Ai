package com.ritesh.verdictai.model

data class AssistantResponse(
    val message: String,
    val outcome:Outcome
)

data class Outcome(
    val newClues:List<Clue>,
    val newCharacters: List<Character>,
    val newTestimonies:List<Testimony>,
    val newPlaces:List<Place>,
    val observations:List<Observation>,
    val nextActions: List<String>,
    val solved: Boolean
)

data class Clue(
    val id: String,
    val title: String,
    val description: String
)

data class Character(
    val id: String,
    val name: String,
    val role: String,
    val description: String
)

data class Testimony(
    val characterId: String,
    val content: String
)

data class Place(
    val id: String,
    val name: String,
    val description: String
)

data class Observation(
    val placeId: String,
    val content: String
)


