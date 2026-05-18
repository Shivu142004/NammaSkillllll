package com.example.nammaskillllll.data

import com.example.nammaskillllll.models.CourseBatch

interface CourseRepository {
    suspend fun getCourseBatches(): List<CourseBatch>
}

class LocalCourseRepository : CourseRepository {
    override suspend fun getCourseBatches(): List<CourseBatch> {
        return SampleData.courseBatches
    }
}

class FirebaseCourseRepository : CourseRepository {
    override suspend fun getCourseBatches(): List<CourseBatch> {
        // Connect Firebase Firestore collection: course_batches
        TODO("Connect Firebase Firestore collection: course_batches")
    }
}
