package dev.sanmer.github.artifacts.ktx

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.LocalTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.TimeZoneContext
import kotlinx.datetime.TransitionHandler
import kotlinx.datetime.toInstant
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant

fun Instant.toLocalDate(
    timeZone: TimeZone = TimeZoneContext.System.currentTimeZone()
) = toLocalDateTime(timeZone).date

fun LocalDate.toInstant(
    timeZone: TimeZone = TimeZoneContext.System.currentTimeZone(),
    time: LocalTime = LocalTime(0, 0, 0, 0)
) = LocalDateTime(this, time).toInstant(timeZone, TransitionHandler.USE_OFFSET_BEFORE)