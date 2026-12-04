package com.rivavafi.universal.domain.portfolio

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PortfolioReportsTest {

    private val assetsDir = listOf(File("src/main/assets"), File("app/src/main/assets"))
        .first { it.isDirectory }

    @Test
    fun everyBundledPdfIsAttachedToAReport() {
        val mapped = PortfolioReports.all.map { it.pdfAsset }.toSet() +
            PortfolioReports.PORTFOLIO_REPORT_ASSET
        val bundled = assetsDir.listFiles { f -> f.extension.equals("pdf", true) }!!
            .map { it.name }.toSet()
        assertEquals(bundled, mapped)
    }

    @Test
    fun tickersAndAssetsResolveToTheSameReport() {
        PortfolioReports.all.forEach { report ->
            assertEquals(report, PortfolioReports.forTicker(report.ticker))
            assertEquals(report, PortfolioReports.forTicker(report.quoteSymbol))
            assertEquals(report, PortfolioReports.forAsset(report.pdfAsset))
            assertTrue(report.metrics.isNotEmpty())
            assertTrue(report.sections.isNotEmpty())
        }
    }

    @Test
    fun quoteSymbolsUseTheRightExchange() {
        assertEquals("IREDA.NS", PortfolioReports.quoteSymbolFor("IREDA"))
        assertEquals("HAL.NS", PortfolioReports.quoteSymbolFor("HAL"))
        assertEquals("RTX", PortfolioReports.quoteSymbolFor("RTX"))
        assertEquals("MU", PortfolioReports.quoteSymbolFor("MU"))
        assertNotNull(PortfolioReports.forTicker("WMT"))
    }
}
