package com.example.nammaskillllll.data

import com.example.nammaskillllll.models.*

object SampleData {
    val centers = listOf(
        SkillCenter("1", "Government Skill Center", "Mandya", "Hoskote Road, Mandya", "08232-220000", 5.2),
        SkillCenter("2", "Women Skill Center", "Mysuru", "JLB Road, Mysuru", "0821-2400000", 12.5),
        SkillCenter("3", "Digital Skill Hub", "Bengaluru Rural", "Doddaballapur Main Rd, Bengaluru", "080-23000000", 25.0),
        SkillCenter("4", "Technical Training Center", "Hassan", "BM Road, Hassan", "08172-260000", 8.4),
        SkillCenter("5", "Industrial Training Center", "Tumakuru", "BH Road, Tumakuru", "0816-2270000", 15.1),
        SkillCenter("6", "Community Skill Center", "Chikkaballapur", "BB Road, Chikkaballapur", "08156-270000", 6.8)
    )

    val courseBatches = listOf(
        CourseBatch(
            "1", "Electrician Assistant", "Electrician", DurationType.SHORT_TERM, centers[0],
            "20 May 2026", "10th Pass", JobStatus.PLACEMENT_LINKED, 25,
            "Learn basic electrical wiring, maintenance, and safety protocols for residential and commercial buildings.",
            listOf("House Wiring", "Fault Finding", "Safety Procedures", "Meter Reading")
        ),
        CourseBatch(
            "2", "Sewing Machine Operator", "Sewing", DurationType.SHORT_TERM, centers[1],
            "25 May 2026", "8th Pass", JobStatus.SELF_EMPLOYMENT, 30,
            "Master the art of garment construction and machine operation to start your own tailoring business.",
            listOf("Pattern Making", "Stitching", "Garment Finishing", "Maintenance")
        ),
        CourseBatch(
            "3", "Android Basics with Kotlin", "Coding", DurationType.LONG_TERM, centers[2],
            "01 June 2026", "12th Pass", JobStatus.JOB_ASSISTANCE, 15,
            "Start your career in tech by learning the fundamentals of Android app development using modern Kotlin.",
            listOf("Kotlin Syntax", "UI Layouts", "API Integration", "App Deployment")
        ),
        CourseBatch(
            "4", "Mobile Phone Repair", "Mobile Repair", DurationType.SHORT_TERM, centers[3],
            "05 June 2026", "10th Pass", JobStatus.SELF_EMPLOYMENT, 20,
            "A comprehensive course on repairing hardware and software issues for all major smartphone brands.",
            listOf("Hardware Soldering", "Screen Replacement", "OS Flashing", "Troubleshooting")
        ),
        CourseBatch(
            "5", "Welding Technician", "Welding", DurationType.LONG_TERM, centers[4],
            "10 June 2026", "10th Pass", JobStatus.PLACEMENT_LINKED, 12,
            "Advanced training in various welding techniques like ARC, MIG, and TIG for industrial applications.",
            listOf("Safety Protocols", "ARC Welding", "Blueprint Reading", "Metal Fabrication")
        ),
        CourseBatch(
            "6", "Beauty & Wellness Assistant", "Beauty", DurationType.SHORT_TERM, centers[5],
            "15 June 2026", "8th Pass", JobStatus.SELF_EMPLOYMENT, 25,
            "Professional training in salon services including skincare, hair styling, and makeup techniques.",
            listOf("Skincare", "Hair Styling", "Makeup Artistry", "Salon Management")
        )
    )

    val successStories = listOf(
        SuccessStory("1", "Ramesh Kumar", "Electrician Assistant", "Got a job", "The training changed my life. I now work for a big construction firm in Mandya.", 0xFFE3F2FD),
        SuccessStory("2", "Sumati Rao", "Sewing Machine Operator", "Started self-employment", "I opened my own boutique in my village and now employ two others.", 0xFFF1F8E9),
        SuccessStory("3", "Prakash J", "Mobile Phone Repair", "Opened a small business", "Mobile repair is in high demand. Namma-Skill gave me the confidence to start.", 0xFFFFF3E0),
        SuccessStory("4", "Anitha M", "Beauty & Wellness", "Started self-employment", "Now I provide bridal makeup services in my town. I am financially independent.", 0xFFFCE4EC)
    )
}
