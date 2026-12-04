package com.rivavafi.universal.domain.portfolio

enum class PortfolioMarket { INDIAN, US }

data class ReportMetric(val label: String, val value: String)

data class ReportSection(val heading: String, val points: List<String>)

/**
 * A Rivava research PDF bundled in assets, with the figures shown in the app taken from that PDF
 * (and, for the ten current holdings, from Rivava_Portfolio_1Year_Return_Report_CONFIDENTIAL.pdf).
 */
data class PortfolioReport(
    val ticker: String,
    val quoteSymbol: String,
    val name: String,
    val exchange: String,
    val market: PortfolioMarket,
    val pdfAsset: String,
    val reportTitle: String,
    val metrics: List<ReportMetric>,
    val returnPositive: Boolean,
    val referencePrice: Double,
    val badgeText: String,
    val badgeBgColor: Long,
    val badgeTextColor: Long,
    val sections: List<ReportSection>
) {
    val currencySymbol: String get() = if (market == PortfolioMarket.INDIAN) "₹" else "$"
}

object PortfolioReports {

    const val PORTFOLIO_REPORT_ASSET = "Rivava_Portfolio_1Year_Return_Report_CONFIDENTIAL.pdf"
    const val PORTFOLIO_REPORT_TITLE = "Rivava Portfolio 1-Year Return Report"
    const val PORTFOLIO_REPORT_PERIOD = "3 Dec 2025 to 3 Dec 2026"
    const val PORTFOLIO_EQUAL_WEIGHT_RETURN = "+43.5%"
    const val PORTFOLIO_MEDIAN_RETURN = "+23.0%"
    const val PORTFOLIO_HOLDINGS_IN_PROFIT = "9 of 10"
    const val PORTFOLIO_RETURN_EX_MU_AMD = "+14.7%"

    val portfolioReportSections = listOf(
        ReportSection(
            "Executive Summary",
            listOf(
                "Over $PORTFOLIO_REPORT_PERIOD the ten stocks in the Rivava portfolio returned $PORTFOLIO_EQUAL_WEIGHT_RETURN on an equal-weighted price basis (median $PORTFOLIO_MEDIAN_RETURN).",
                "Nine of the ten holdings rose. The only decliner was Hyundai Motor India (-17.7%).",
                "US holdings averaged +77.5% and Indian holdings +9.6%, each in local currency.",
                "Micron and AMD contributed 31.8 of the 43.5 percentage points (73%). Without them the other eight holdings averaged $PORTFOLIO_RETURN_EX_MU_AMD."
            )
        ),
        ReportSection(
            "Holding-Level Returns",
            listOf(
                "Micron Technology (MU): $234.16 → $719.51, +207.3%",
                "Advanced Micro Devices (AMD): $217.60 → $457.75, +110.4%",
                "Lockheed Martin (LMT): $446.80 → $606.65, +35.8%",
                "Apple (AAPL): $284.15 → $350.95, +23.5%",
                "Hindustan Aeronautics (HAL): ₹4,436.30 → ~₹5,470, +23.3%",
                "Indian Hotels Company (INDHOTEL): ~₹735 → ~₹901, +22.6%",
                "Tata Motors Comm. Vehicles (TMCV): ₹360.40 → ₹412.95, +14.6%",
                "Walmart (WMT): $114.41 → $126.64, +10.7%",
                "Bharat Electronics (BEL): ₹403.95 → ₹424.20, +5.0%",
                "Hyundai Motor India (HYUNDAI): ₹2,385.20 → ₹1,964.00, -17.7%"
            )
        ),
        ReportSection(
            "Methodology",
            listOf(
                "Equal weights; buy on 3 Dec 2025 and hold to the latest close (2 Dec 2026 for US stocks, 3 Dec 2026 for Indian stocks).",
                "Price return only. Dividends, taxes, brokerage and currency effects are excluded.",
                "Past performance does not predict future returns. Not investment advice."
            )
        )
    )

    private fun oneYearMetrics(start: String, latest: String, oneYearReturn: String) = listOf(
        ReportMetric("Price (3 Dec 2025)", start),
        ReportMetric("Latest Price", latest),
        ReportMetric("1Y Return", oneYearReturn)
    )

    private fun oneYearSection(start: String, latest: String, oneYearReturn: String, confidence: String) = ReportSection(
        "1-Year Return (Rivava Portfolio Report)",
        listOf(
            "Price on 3 Dec 2025: $start",
            "Latest price: $latest",
            "1-year price return: $oneYearReturn (data confidence: $confidence)"
        )
    )

    val all: List<PortfolioReport> = listOf(
        // Indian
        PortfolioReport(
            ticker = "IREDA",
            quoteSymbol = "IREDA.NS",
            name = "Indian Renewable Energy Development Agency",
            exchange = "NSE",
            market = PortfolioMarket.INDIAN,
            pdfAsset = "portfolio_ireda.pdf",
            reportTitle = "IREDA Investment Thesis",
            metrics = listOf(
                ReportMetric("IPO Price", "₹32"),
                ReportMetric("Status", "Sold"),
                ReportMetric("Returns", "715.125%")
            ),
            returnPositive = true,
            referencePrice = 107.33,
            badgeText = "IRED",
            badgeBgColor = 0xFF0D3328,
            badgeTextColor = 0xFF14F195,
            sections = listOf(
                ReportSection(
                    "Trade Details",
                    listOf(
                        "IPO issue price: ₹32 per share",
                        "Listing date: 29 November 2023 at ₹50 per share (+56.25% listing gain)",
                        "Selling price: ₹228.84 per share on 5 July 2024",
                        "Returns generated: 715.125%",
                        "Public shareholding: 23.67%"
                    )
                ),
                ReportSection(
                    "Investment Thesis",
                    listOf(
                        "Rivava initiated its position early, around the IPO price of about ₹32.",
                        "PSU stocks grew strongly in the Modi 2.0 era on policy support, better governance and stronger financials.",
                        "The company had low to negligible debt and consistent profit growth.",
                        "Rivava chose IREDA over Tata Technologies on fundamentals rather than brand bias; IREDA went on to outperform it and the broader market.",
                        "Key factors: market-cap expansion potential, strong financials and low leverage, consistent profit growth, and momentum/price patterns."
                    )
                ),
                ReportSection(
                    "Exit Thesis",
                    listOf(
                        "Ahead of the general elections, Rivava expected the government would not return with a single-party majority and began a phased exit.",
                        "The Modi 3.0 coalition government validated this view, with lower momentum across PSU stocks.",
                        "The timely exit protected profits and avoided the phase of reduced growth and volatility."
                    )
                )
            )
        ),
        PortfolioReport(
            ticker = "INDHOTEL",
            quoteSymbol = "INDHOTEL.NS",
            name = "Indian Hotels Co. Ltd.",
            exchange = "NSE",
            market = PortfolioMarket.INDIAN,
            pdfAsset = "portfolio_ihcl.pdf",
            reportTitle = "Indian Hotels (IHCL) Research Report",
            metrics = oneYearMetrics("~₹735", "~₹901", "+22.6%"),
            returnPositive = true,
            referencePrice = 901.0,
            badgeText = "INDH",
            badgeBgColor = 0xFF381216,
            badgeTextColor = 0xFFFF3366,
            sections = listOf(
                oneYearSection("~₹735", "~₹901", "+22.6%", "Medium"),
                ReportSection(
                    "Financial Highlights (Consolidated)",
                    listOf(
                        "FY26 revenue ₹9,689 cr and net profit ₹2,247 cr (net margin 23.2%).",
                        "Revenue grew from ₹4,021 cr in FY17 to ₹9,689 cr in FY26, about 10.3% a year.",
                        "Q2 FY27 (Sep-26): revenue ₹2,484 cr (+22% YoY), net profit ₹380 cr (+19% YoY).",
                        "Market cap ₹1,28,251 cr on 3 Dec 2026."
                    )
                ),
                ReportSection(
                    "Takeaway",
                    listOf(
                        "Fully recovered from COVID, now earning record revenue and profit.",
                        "Watch: FY26 profit growth (10%) lagged revenue growth (16%), and dependence on the December and March quarters."
                    )
                )
            )
        ),
        PortfolioReport(
            ticker = "HAL",
            quoteSymbol = "HAL.NS",
            name = "Hindustan Aeronautics Ltd.",
            exchange = "NSE",
            market = PortfolioMarket.INDIAN,
            pdfAsset = "portfolio_hal.pdf",
            reportTitle = "Hindustan Aeronautics (HAL) Research Report",
            metrics = oneYearMetrics("₹4,436.30", "~₹5,470", "+23.3%"),
            returnPositive = true,
            referencePrice = 5470.0,
            badgeText = "HAL",
            badgeBgColor = 0xFF1E2A4A,
            badgeTextColor = 0xFF93C5FD,
            sections = listOf(
                oneYearSection("₹4,436.30", "~₹5,470", "+23.3%", "Medium-high"),
                ReportSection(
                    "Financial Highlights (Consolidated)",
                    listOf(
                        "FY26 revenue ₹33,089 cr and net profit ₹9,116 cr (net margin 27.5%).",
                        "Q2 FY27 (Sep-26): revenue ₹7,613 cr (+15% YoY), net profit ₹1,936 cr (+16% YoY).",
                        "Market cap ₹3,64,643 cr on 3 Dec 2026."
                    )
                ),
                ReportSection(
                    "Takeaway",
                    listOf(
                        "Steady revenue growth, rising profitability and a large market re-rating.",
                        "Results are lumpy by quarter (the March quarter is the largest), so annual comparisons are more reliable."
                    )
                )
            )
        ),
        PortfolioReport(
            ticker = "TMCV",
            quoteSymbol = "TMCV.NS",
            name = "Tata Motors Commercial Vehicles",
            exchange = "NSE",
            market = PortfolioMarket.INDIAN,
            pdfAsset = "portfolio_tmcv.pdf",
            reportTitle = "Tata Motors CV (TMCV) Research Report",
            metrics = oneYearMetrics("₹360.40", "₹412.95", "+14.6%"),
            returnPositive = true,
            referencePrice = 412.95,
            badgeText = "TMCV",
            badgeBgColor = 0xFF102A43,
            badgeTextColor = 0xFF38BDF8,
            sections = listOf(
                oneYearSection("₹360.40", "₹412.95", "+14.6%", "High"),
                ReportSection(
                    "Financial Highlights (Standalone)",
                    listOf(
                        "Listed on NSE in November 2025 after the demerger.",
                        "Q2 FY27 (Sep-26): revenue ₹23,930 cr (+42% YoY), net profit ₹2,138 cr.",
                        "FY26 revenue about ₹77,399 cr and net profit about ₹3,400 cr (includes large exceptional items).",
                        "Quarter-end market cap ₹1,55,378 cr (Sep-26)."
                    )
                ),
                ReportSection(
                    "Takeaway",
                    listOf(
                        "Strong recent revenue growth and three profitable quarters in a row.",
                        "Profit figures are distorted by one-off items and should be read with the consolidated numbers."
                    )
                )
            )
        ),
        PortfolioReport(
            ticker = "BEL",
            quoteSymbol = "BEL.NS",
            name = "Bharat Electronics Ltd.",
            exchange = "NSE",
            market = PortfolioMarket.INDIAN,
            pdfAsset = "portfolio_bel.pdf",
            reportTitle = "Bharat Electronics (BEL) Research Report",
            metrics = oneYearMetrics("₹403.95", "₹424.20", "+5.0%"),
            returnPositive = true,
            referencePrice = 424.20,
            badgeText = "BEL",
            badgeBgColor = 0xFF2A1F3D,
            badgeTextColor = 0xFFC4B5FD,
            sections = listOf(
                oneYearSection("₹403.95", "₹424.20", "+5.0%", "High"),
                ReportSection(
                    "Financial Highlights (Consolidated)",
                    listOf(
                        "FY26 revenue ₹27,610 cr and net profit ₹6,062 cr (net margin 22.0%).",
                        "FY17 to FY26: revenue grew 13.0% a year and net profit 16.6% a year.",
                        "Q2 FY27 (Sep-26): revenue ₹7,328 cr (+27% YoY), net profit ₹1,540 cr (+20% YoY).",
                        "Market cap ₹3,05,183 cr on 2 Dec 2026."
                    )
                ),
                ReportSection(
                    "Takeaway",
                    listOf(
                        "Nine years of rising revenue with profit growth outpacing revenue.",
                        "Market cap has drifted down since Jun-25 while profit kept growing."
                    )
                )
            )
        ),
        PortfolioReport(
            ticker = "HYUNDAI",
            quoteSymbol = "HYUNDAI.NS",
            name = "Hyundai Motor India Ltd.",
            exchange = "NSE",
            market = PortfolioMarket.INDIAN,
            pdfAsset = "portfolio_hyundai.pdf",
            reportTitle = "Hyundai Motor India Research Report",
            metrics = oneYearMetrics("₹2,385.20", "₹1,964.00", "-17.7%"),
            returnPositive = false,
            referencePrice = 1964.0,
            badgeText = "HYUN",
            badgeBgColor = 0xFF0F2F3A,
            badgeTextColor = 0xFF5EEAD4,
            sections = listOf(
                oneYearSection("₹2,385.20", "₹1,964.00", "-17.7%", "Medium-high"),
                ReportSection(
                    "Financial Highlights (Standalone)",
                    listOf(
                        "FY26 revenue ₹68,991 cr and net profit ₹5,322 cr (net margin 7.7%).",
                        "Profit peaked at ₹5,954 cr in FY24; revenue growth has stalled since (0.3% a year FY24 to FY26).",
                        "Q2 FY27 (Sep-26): revenue ₹20,191 cr (+18% YoY), net profit ₹1,189 cr (-24% YoY).",
                        "Quarter-end market cap ₹1,65,027 cr (Sep-26)."
                    )
                ),
                ReportSection(
                    "Takeaway",
                    listOf(
                        "The only decliner in the Rivava portfolio over the year.",
                        "Higher revenue is not converting into higher profit, which points to margin pressure."
                    )
                )
            )
        ),
        // US
        PortfolioReport(
            ticker = "RTX",
            quoteSymbol = "RTX",
            name = "RTX Corporation",
            exchange = "NYSE",
            market = PortfolioMarket.US,
            pdfAsset = "portfolio_rtx.pdf",
            reportTitle = "RTX Investment Thesis",
            metrics = listOf(
                ReportMetric("Buy Price", "82.22 USD"),
                ReportMetric("Status", "Still Active"),
                ReportMetric("Returns", "138.64%")
            ),
            returnPositive = true,
            referencePrice = 183.29,
            badgeText = "RTX",
            badgeBgColor = 0xFF122852,
            badgeTextColor = 0xFF60A5FA,
            sections = listOf(
                ReportSection(
                    "Trade Details",
                    listOf(
                        "Purchase price: 82.22 USD per share on 10 November 2023",
                        "Status: still active",
                        "Returns generated (unrealised): 138.64%",
                        "Entry market cap: 117.98 billion USD; market cap 264.09 billion USD (as of 4 April 2026)",
                        "Public shareholding: 19.0%"
                    )
                ),
                ReportSection(
                    "Investment Thesis",
                    listOf(
                        "Undervalued relative to sector peer Lockheed Martin; the gap has since narrowed with ~80%+ market-cap growth.",
                        "One of the world's largest defence and aerospace contractors: Patriot, Tomahawk and Pratt & Whitney.",
                        "The Russia–Ukraine war and Middle East tensions raised global defence demand.",
                        "Technology-intensive business with an edge in high-end defence systems.",
                        "Short-term corrections from Israel–US–Iran tensions reflect temporary pressure, not structural weakness.",
                        "The Pentagon is expected to propose a ~$200 billion defence budget expansion."
                    )
                ),
                ReportSection(
                    "Rivava's Philosophy",
                    listOf(
                        "We do not invest with the intention of profiting from conflict.",
                        "Defence investments are viewed through the lens of global security and protection."
                    )
                )
            )
        ),
        PortfolioReport(
            ticker = "NVDA",
            quoteSymbol = "NVDA",
            name = "NVIDIA Corporation",
            exchange = "NASDAQ",
            market = PortfolioMarket.US,
            pdfAsset = "portfolio_nvidia.pdf",
            reportTitle = "NVIDIA Investment Thesis",
            metrics = listOf(
                ReportMetric("Buying Price", "$23.36"),
                ReportMetric("Status", "Sold"),
                ReportMetric("Returns", "575.4%")
            ),
            returnPositive = true,
            referencePrice = 239.24,
            badgeText = "NVDA",
            badgeBgColor = 0xFF1B3813,
            badgeTextColor = 0xFF84CC16,
            sections = listOf(
                ReportSection(
                    "Trade Details",
                    listOf(
                        "Buying price: $23.36 on 11 Mar 2023",
                        "Selling price: $157.74 on 27 June 2025",
                        "Market cap: ≈ $577 billion at buying, ≈ $3.91 trillion at selling",
                        "Returns generated: 575.4%"
                    )
                ),
                ReportSection(
                    "Rivava+ Checklist",
                    listOf(
                        "Debt: very low (total debt ≈ $8.5 billion vs ≈ $49.7 billion liquid cash).",
                        "Profitability score: 10/10, with a 10+ year profitability streak.",
                        "Excellent technological adaptability, innovation and R&D.",
                        "Retail trade availability ~29–30%."
                    )
                )
            )
        ),
        PortfolioReport(
            ticker = "MU",
            quoteSymbol = "MU",
            name = "Micron Technology, Inc.",
            exchange = "NASDAQ",
            market = PortfolioMarket.US,
            pdfAsset = "portfolio_micron.pdf",
            reportTitle = "Micron Technology Research Report",
            metrics = oneYearMetrics("$234.16", "$719.51", "+207.3%"),
            returnPositive = true,
            referencePrice = 719.51,
            badgeText = "MU",
            badgeBgColor = 0xFF132F4C,
            badgeTextColor = 0xFF7DD3FC,
            sections = listOf(
                oneYearSection("$234.16", "$719.51", "+207.3%", "High"),
                ReportSection(
                    "Financial Highlights",
                    listOf(
                        "FY26 revenue $133.2B (+256.3%) and net income $85.0B (net margin 63.8%), driven by AI demand.",
                        "Q4 FY26: revenue $54,229M (+379.3% YoY), net income $37,701M.",
                        "Market cap $814.1B (2 Dec 2026)."
                    )
                ),
                ReportSection(
                    "Takeaway",
                    listOf(
                        "Top performer in the Rivava portfolio, contributing +20.7 percentage points.",
                        "Memory is a cyclical business; prices and profits rise and fall sharply with supply and demand."
                    )
                )
            )
        ),
        PortfolioReport(
            ticker = "AMD",
            quoteSymbol = "AMD",
            name = "Advanced Micro Devices, Inc.",
            exchange = "NASDAQ",
            market = PortfolioMarket.US,
            pdfAsset = "portfolio_amd.pdf",
            reportTitle = "AMD Research Report",
            metrics = oneYearMetrics("$217.60", "$457.75", "+110.4%"),
            returnPositive = true,
            referencePrice = 457.75,
            badgeText = "AMD",
            badgeBgColor = 0xFF3A1414,
            badgeTextColor = 0xFFF87171,
            sections = listOf(
                oneYearSection("$217.60", "$457.75", "+110.4%", "High"),
                ReportSection(
                    "Financial Highlights",
                    listOf(
                        "2025 revenue $34.6B and net income $4.3B.",
                        "Q3 2026: revenue $13,377M (+44.7% YoY), net income $2,428M (+95.3% YoY).",
                        "Revenue CAGR 26.6% a year from 2017 to 2025.",
                        "Market cap $696.3B (27 Nov 2026)."
                    )
                ),
                ReportSection(
                    "Takeaway",
                    listOf(
                        "Second-best performer in the Rivava portfolio, contributing +11.0 percentage points.",
                        "Ryzen and EPYC CPUs, Radeon graphics and Instinct AI accelerators drive growth."
                    )
                )
            )
        ),
        PortfolioReport(
            ticker = "LMT",
            quoteSymbol = "LMT",
            name = "Lockheed Martin Corporation",
            exchange = "NYSE",
            market = PortfolioMarket.US,
            pdfAsset = "portfolio_lockheed_martin.pdf",
            reportTitle = "Lockheed Martin Research Report",
            metrics = oneYearMetrics("$446.80", "$606.65", "+35.8%"),
            returnPositive = true,
            referencePrice = 606.65,
            badgeText = "LMT",
            badgeBgColor = 0xFF1F2937,
            badgeTextColor = 0xFFE5E7EB,
            sections = listOf(
                oneYearSection("$446.80", "$606.65", "+35.8%", "High"),
                ReportSection(
                    "Financial Highlights",
                    listOf(
                        "2025 revenue $75.0B and net income $5.0B.",
                        "Q3 2026: revenue $20,711M (+11.3% YoY), net income $1,845M (+14.0% YoY).",
                        "Market cap $139.0B (23 Oct 2026)."
                    )
                ),
                ReportSection(
                    "Takeaway",
                    listOf(
                        "World's largest defence contractor by revenue; key programme F-35 Lightning II.",
                        "The US government, mainly the Department of Defense, is its largest customer."
                    )
                )
            )
        ),
        PortfolioReport(
            ticker = "AAPL",
            quoteSymbol = "AAPL",
            name = "Apple Inc.",
            exchange = "NASDAQ",
            market = PortfolioMarket.US,
            pdfAsset = "portfolio_apple.pdf",
            reportTitle = "Apple Research Report",
            metrics = oneYearMetrics("$284.15", "$350.95", "+23.5%"),
            returnPositive = true,
            referencePrice = 350.95,
            badgeText = "AAPL",
            badgeBgColor = 0xFF27272A,
            badgeTextColor = 0xFFF4F4F5,
            sections = listOf(
                oneYearSection("$284.15", "$350.95", "+23.5%", "Medium-high"),
                ReportSection(
                    "Financial Highlights",
                    listOf(
                        "FY26 revenue $478.8B (+15.1%) and net income $132.2B (net margin 27.6%).",
                        "Q4 FY26: revenue $114,477M (+11.7% YoY), net income $30,711M (+11.8% YoY).",
                        "No loss-making quarter in 40 quarters.",
                        "Market cap $5,100B (2 Dec 2026); first closed above $5 trillion on 14 Oct 2026."
                    )
                )
            )
        ),
        PortfolioReport(
            ticker = "WMT",
            quoteSymbol = "WMT",
            name = "Walmart Inc.",
            exchange = "NASDAQ",
            market = PortfolioMarket.US,
            pdfAsset = "portfolio_walmart.pdf",
            reportTitle = "Walmart Research Report",
            metrics = oneYearMetrics("$114.41", "$126.64", "+10.7%"),
            returnPositive = true,
            referencePrice = 126.64,
            badgeText = "WMT",
            badgeBgColor = 0xFF0B2545,
            badgeTextColor = 0xFFFACC15,
            sections = listOf(
                oneYearSection("$114.41", "$126.64", "+10.7%", "Medium"),
                ReportSection(
                    "Financial Highlights",
                    listOf(
                        "FY26 revenue $713.2B (+4.7%) and net income $21.9B (net margin 3.1%).",
                        "Q3 FY27: revenue $188,835M (+5.2% YoY), net income $4,945M (-19.5% YoY).",
                        "Market cap $1,056B (27 Nov 2026); passed $1 trillion for the first time in Apr 2026."
                    )
                ),
                ReportSection(
                    "Takeaway",
                    listOf(
                        "World's largest retailer by revenue with very steady sales.",
                        "Net income is volatile because equity-investment gains and losses are reported in the same line."
                    )
                )
            )
        )
    )

    val indian: List<PortfolioReport> get() = all.filter { it.market == PortfolioMarket.INDIAN }
    val us: List<PortfolioReport> get() = all.filter { it.market == PortfolioMarket.US }

    fun forTicker(ticker: String): PortfolioReport? =
        all.firstOrNull { it.ticker.equals(ticker, ignoreCase = true) || it.quoteSymbol.equals(ticker, ignoreCase = true) }

    fun forAsset(assetName: String): PortfolioReport? =
        all.firstOrNull { it.pdfAsset.equals(assetName, ignoreCase = true) }

    /** Maps a ticker such as "HAL" to the symbol used for quotes ("HAL.NS"); unknown symbols pass through. */
    fun quoteSymbolFor(symbol: String): String = forTicker(symbol)?.quoteSymbol ?: symbol
}
