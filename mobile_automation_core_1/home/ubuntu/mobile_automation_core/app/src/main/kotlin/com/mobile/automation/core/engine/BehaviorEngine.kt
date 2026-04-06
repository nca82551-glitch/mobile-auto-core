package com.mobile.automation.core.engine

import kotlin.random.Random

object BehaviorEngine {

    enum class BehaviorProfile { ECO, NORMAL, HUMAN_LIKE }

    var currentProfile: BehaviorProfile = BehaviorProfile.NORMAL

    fun getRandomDelay(): Long {
        return when (currentProfile) {
            BehaviorProfile.ECO -> Random.nextLong(50, 200)
            BehaviorProfile.NORMAL -> Random.nextLong(100, 500)
            BehaviorProfile.HUMAN_LIKE -> Random.nextLong(200, 1000)
        }
    }

    fun getTouchOffset(width: Int, height: Int): Pair<Float, Float> {
        // Simulate imperfect touch offsets
        val offsetX = Random.nextFloat() * (width * 0.2f) - (width * 0.1f)
        val offsetY = Random.nextFloat() * (height * 0.2f) - (height * 0.1f)
        return Pair(offsetX, offsetY)
    }

    fun shouldIntroduceIdlePause(): Boolean {
        return when (currentProfile) {
            BehaviorProfile.ECO -> false
            BehaviorProfile.NORMAL -> Random.nextFloat() < 0.1f // 10% chance
            BehaviorProfile.HUMAN_LIKE -> Random.nextFloat() < 0.3f // 30% chance
        }
    }

    fun getIdlePauseDuration(): Long {
        return Random.nextLong(1000, 5000)
    }
}
