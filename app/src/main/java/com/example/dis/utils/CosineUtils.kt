package com.example.dis.utils

fun cosineSimilarity(a: FloatArray, b: FloatArray): Float {
    var dotProduct = 0.0
    var normA = 0.0
    var normB = 0.0
    for (i in a.indices) {
        dotProduct += a[i] * b[i]
        normA += a[i] * a[i]
        normB += b[i] * b[i]
    }
    return (dotProduct / (kotlin.math.sqrt(normA) * kotlin.math.sqrt(normB))).toFloat()
}
