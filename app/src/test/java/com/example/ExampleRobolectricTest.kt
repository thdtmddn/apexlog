package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.RacingSession
import com.example.ui.components.formatLapTimeToTwoDigitMin
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("ApexLog", appName)
  }

  @Test
  fun `create racing session model`() {
    val session = RacingSession(
      circuitName = "Suzuka Circuit",
      carModel = "Hyundai Elantra N",
      tireCategory = "레이싱",
      tireCompound = "소프트",
      tcLevel = 2,
      bestLapTime = "1:58.842",
      recordDate = "2026.10.16"
    )
    assertEquals("Suzuka Circuit", session.circuitName)
    assertEquals("Hyundai Elantra N", session.carModel)
    assertEquals("레이싱", session.tireCategory)
    assertEquals("소프트", session.tireCompound)
    assertEquals(2, session.tcLevel)
    assertEquals("01:58.842", formatLapTimeToTwoDigitMin(session.bestLapTime))
    assertEquals("2026.10.16", session.recordDate)
    assertNotNull(session.timestamp)
  }
}
