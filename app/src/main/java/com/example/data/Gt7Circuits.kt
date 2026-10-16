package com.example.data

data class Gt7Circuit(
    val name: String,
    val category: String, // "실제 서킷", "오리지널", "더트/스노우"
    val country: String,
    val layouts: String
)

object Gt7CircuitData {
    val allCircuits: List<Gt7Circuit> = listOf(
        // 실제 서킷 (Real-World Circuits)
        Gt7Circuit("Suzuka Circuit", "실제 서킷", "일본", "Full Course / East Course"),
        Gt7Circuit("Fuji International Speedway", "실제 서킷", "일본", "Full Course / Short"),
        Gt7Circuit("Tsukuba Circuit", "실제 서킷", "일본", "Full Course"),
        Gt7Circuit("Autopolis International Racing Course", "실제 서킷", "일본", "Full Course / Short"),
        Gt7Circuit("Nürburgring Nordschleife", "실제 서킷", "독일", "Nordschleife 20.8km"),
        Gt7Circuit("Nürburgring 24h", "실제 서킷", "독일", "24h Layout 25.4km"),
        Gt7Circuit("Nürburgring GP", "실제 서킷", "독일", "GP / Sprint"),
        Gt7Circuit("Circuit de Spa-Francorchamps", "실제 서킷", "벨기에", "Full Course 7.0km"),
        Gt7Circuit("Circuit de la Sarthe (Le Mans)", "실제 서킷", "프랑스", "With / Without Chicanes"),
        Gt7Circuit("Autodromo Nazionale Monza", "실제 서킷", "이탈리아", "Full / No Chicane"),
        Gt7Circuit("Circuit de Barcelona-Catalunya", "실제 서킷", "스페인", "GP / National / Rallycross"),
        Gt7Circuit("Red Bull Ring", "실제 서킷", "오스트리아", "Full / Short Track"),
        Gt7Circuit("Brands Hatch", "실제 서킷", "영국", "Grand Prix / Indy"),
        Gt7Circuit("Goodwood Motor Circuit", "실제 서킷", "영국", "Full Course"),
        Gt7Circuit("WeatherTech Raceway Laguna Seca", "실제 서킷", "미국", "Full Course 3.6km"),
        Gt7Circuit("Daytona International Speedway", "실제 서킷", "미국", "Road Course / Tri-Oval"),
        Gt7Circuit("Michelin Raceway Road Atlanta", "실제 서킷", "미국", "Full Course 4.08km"),
        Gt7Circuit("Watkins Glen International", "실제 서킷", "미국", "Long Course / Short Course"),
        Gt7Circuit("Willow Springs International Raceway", "실제 서킷", "미국", "Big Willow / Streets"),
        Gt7Circuit("Mount Panorama (Bathurst)", "실제 서킷", "호주", "Full Course 6.2km"),
        Gt7Circuit("Autódromo de Interlagos", "실제 서킷", "브라질", "Full Course 4.3km"),

        // 오리지널 서킷 (Original Circuits)
        Gt7Circuit("Trial Mountain Circuit", "오리지널", "미국", "Full Course"),
        Gt7Circuit("Deep Forest Raceway", "오리지널", "스위스", "Full Course / Reverse"),
        Gt7Circuit("Grand Valley Highway 1", "오리지널", "미국", "Full Course / South"),
        Gt7Circuit("High Speed Ring", "오리지널", "일본", "Full Course / Reverse"),
        Gt7Circuit("Dragon Trail - Seaside", "오리지널", "크로아티아", "Full Course / Reverse"),
        Gt7Circuit("Dragon Trail - Gardens", "오리지널", "크로아티아", "Full Course / Reverse"),
        Gt7Circuit("Tokyo Expressway - Central", "오리지널", "일본", "Clockwise / Counterclockwise"),
        Gt7Circuit("Tokyo Expressway - East", "오리지널", "일본", "Clockwise / Counterclockwise"),
        Gt7Circuit("Tokyo Expressway - South", "오리지널", "일본", "Clockwise / Counterclockwise"),
        Gt7Circuit("Autodrome Lago Maggiore", "오리지널", "이탈리아", "Full / East / West / Center"),
        Gt7Circuit("Kyoto Driving Park - Yamagiwa", "오리지널", "일본", "Yamagiwa / Miyabi"),
        Gt7Circuit("Circuit de Sainte-Croix", "오리지널", "프랑스", "Layout A / B / C"),
        Gt7Circuit("Alsace - Village", "오리지널", "프랑스", "Full Course / Test Track"),
        Gt7Circuit("Blue Moon Bay Speedway", "오리지널", "미국", "Tri-Oval / Infield"),
        Gt7Circuit("Broad Bean Raceway", "오리지널", "미국", "Short Oval"),
        Gt7Circuit("Northern Isle Speedway", "오리지널", "미국", "Short Oval"),
        Gt7Circuit("Sardegna - Road Track", "오리지널", "이탈리아", "Layout A / B / C"),
        Gt7Circuit("Special Stage Route X", "오리지널", "미국", "30km Oval Test"),
        Gt7Circuit("Eiger Nordwand", "오리지널", "스위스", "Full Course / Short"),

        // 더트 & 스노우 (Dirt & Snow)
        Gt7Circuit("Colorado Springs", "더트/스노우", "미국", "Dirt Track"),
        Gt7Circuit("Fishermans Ranch", "더트/스노우", "미국", "Dirt Track"),
        Gt7Circuit("Sardegna - Windmills", "더트/스노우", "이탈리아", "Dirt Track"),
        Gt7Circuit("Lake Louise", "더트/스노우", "캐나다", "Snow Long / Short / Tri-Oval")
    )
}
