package com.maxdgf.minirandomizer.appwidget.logic.action

import androidx.work.Data
import androidx.work.ExistingWorkPolicy
import androidx.work.ListenableWorker
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager
import kotlin.reflect.KClass

/** Puts some value (from primitive type to array
 * with primitive type) by key to work's data.
 *
 * @param key value's key
 * @param value some value */
@Suppress("UNCHECKED_CAST")
private fun Data.Builder.putValue(key: String, value: Any?) = this.run {
    when (value) {
        is Int -> putInt(key, value)
        is String? -> putString(key, value)
        is Boolean -> putBoolean(key, value)
        is Byte -> putByte(key, value)
        is Float -> putFloat(key, value)
        is Double -> putDouble(key, value)
        is Long -> putLong(key, value)
        is IntArray -> putIntArray(key, value)
        is BooleanArray -> putBooleanArray(key, value)
        is ByteArray -> putByteArray(key, value)
        is DoubleArray -> putDoubleArray(key, value)
        is FloatArray -> putFloatArray(key, value)
        is LongArray -> putLongArray(key, value)
        is Array<*> -> {
            // try to put a string array
            if (value.isNotEmpty() && value.all { it is String? })
                putStringArray(key, value as Array<String?>)
        }
    }
}

/** Enqueues one time work with unique name by `KEEP` work policy.
 *
 * @param name name of work
 * @param worker worker class
 * @param inputData input data for work */
fun WorkManager.enqueueUniqueOneTimeWork(
    name: String,
    worker: KClass<out ListenableWorker>,
    vararg inputData: Pair<String, Any?>
) {
    // build one time work request with data
    val workRequest = OneTimeWorkRequest.Builder(worker)
        .setInputData(
            // build data
            Data.Builder()
                .apply {
                    // put data values
                    inputData.forEach { data ->
                        putValue(data.first, data.second)
                    }
                }
                .build()
        )
        .build()

    this.enqueueUniqueWork(name, ExistingWorkPolicy.KEEP, workRequest) // enqueue unique work
}