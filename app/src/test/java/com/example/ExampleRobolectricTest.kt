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
    assertEquals("01:58.842", formatLapTimeToTwoDigitMin(session.bestLapTime))
    assertEquals("2026.10.16", session.recordDate)
    assertNotNull(session.timestamp)
  }

  @Test
  fun `verify car specs and circuit data`() {
    val elantraSpec = com.example.data.Gt7CarData.findCarSpec("Hyundai Elantra N")
    assertNotNull(elantraSpec)
    assertEquals("한국", elantraSpec?.country)
    assertEquals(280, elantraSpec?.ps)
    assertEquals(392, elantraSpec?.torqueNm)
    assertEquals("TC", elantraSpec?.powerType)
    assertEquals("한국 · 280 PS · 392 Nm · TC", elantraSpec?.specSummary)

    val ioniq5n = com.example.data.Gt7CarData.findCarSpec("Hyundai IONIQ 5 N")
    assertNotNull(ioniq5n)
    assertEquals("한국 · 650 PS · 770 Nm · 전기", ioniq5n?.specSummary)

    val suzuka = com.example.data.Gt7CircuitData.allCircuits.find { it.name == "Suzuka Circuit" }
    assertNotNull(suzuka)
    assertEquals("일본", suzuka?.country)
    assertEquals("실제 서킷", suzuka?.category)
  }
}
