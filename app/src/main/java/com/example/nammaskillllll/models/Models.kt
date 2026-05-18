package com.example.nammaskillllll.models

data class CourseBatch(
    val id: String,
    val title: String,
    val trade: String,
    val durationType: DurationType,
    val center: SkillCenter,
    val startDate: String,
    val eligibility: String,
    val jobStatus: JobStatus,
    val seatsAvailable: Int,
    val description: String,
    val skillsLearned: List<String>
)

data class SkillCenter(
    val id: String,
    val name: String,
    val district: String,
    val address: String,
    val phone: String,
    val distanceKm: Double
)

data class CandidateProfile(
    val fullName: String = "",
    val age: String = "",
    val mobile: String = "",
    val village: String = "",
    val education: String = "",
    val preferredTrade: String = "",
    val previousExperience: String = ""
)

enum class DurationType {
    SHORT_TERM,
    LONG_TERM
}

enum class JobStatus {
    JOB_ASSISTANCE,
    PLACEMENT_LINKED,
    SELF_EMPLOYMENT
}

data class SuccessStory(
    val id: String,
    val name: String,
    val course: String,
    val outcome: String,
    val quote: String,
    val colorHex: Long
)
