package com.maxdgf.minirandomizer

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.matcher.ViewMatchers.assertThat
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.work.Data
import androidx.work.ListenableWorker.Result
import androidx.work.testing.TestListenableWorkerBuilder
import com.maxdgf.minirandomizer.appwidget.logic.work.CastLotsWorker
import com.maxdgf.minirandomizer.appwidget.logic.work.CoinFlipWorker
import com.maxdgf.minirandomizer.appwidget.logic.work.DiceRollWorker
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.runTest
import org.hamcrest.CoreMatchers.`is`
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CoroutineWorkersTest {
    private lateinit var context: Context

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
    }

    @Test
    fun test_CastLotsWorker_without_provided_appwidget_id_int() = runBlocking {
        val worker = TestListenableWorkerBuilder<CastLotsWorker>(context)
            .setInputData(Data.EMPTY) // "glance_appwidget_id_int" int parameter is not provided
            .build()

        val result = worker.doWork()

        assertThat(result, `is`(Result.failure()))
    }

    @Test
    fun test_CoinFlipWorker_without_provided_appwidget_id_int() = runBlocking {
        val worker = TestListenableWorkerBuilder<CoinFlipWorker>(context)
            .setInputData(Data.EMPTY) // "glance_appwidget_id_int" int parameter is not provided
            .build()

        val result = worker.doWork()

        assertThat(result, `is`(Result.failure()))
    }

    @Test
    fun test_DiceRollWorker_without_provided_appwidget_id_int() = runBlocking {
        val worker = TestListenableWorkerBuilder<DiceRollWorker>(context)
            .setInputData(Data.EMPTY) // "glance_appwidget_id_int" int parameter is not provided
            .build()

        val result = worker.doWork()

        assertThat(result, `is`(Result.failure()))
    }
}