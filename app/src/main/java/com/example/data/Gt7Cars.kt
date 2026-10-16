package com.example.data

data class Gt7CarSpec(
    val name: String,
    val country: String,
    val ps: Int,
    val torqueNm: Int,
    val powerType: String // 전기, NA, TC, SC, 하이브리드
) {
    val specSummary: String
        get() = "$country · ${ps} PS · ${torqueNm} Nm · $powerType"
}

data class Gt7Brand(
    val id: String,
    val name: String,
    val country: String,
    val cars: List<Gt7CarSpec>,
    val koreanName: String = ""
)

object Gt7CarData {
    val allBrands: List<Gt7Brand> = listOf(
        Gt7Brand(
            id = "porsche",
            name = "Porsche",
            koreanName = "포르쉐",
            country = "독일",
            cars = listOf(
                Gt7CarSpec("Porsche 911 GT3 RS (992)", "독일", 525, 465, "NA"),
                Gt7CarSpec("Porsche 911 GT3 R (991)", "독일", 550, 480, "NA"),
                Gt7CarSpec("Porsche 911 RSR (991)", "독일", 510, 470, "NA"),
                Gt7CarSpec("Porsche 911 GT3 (997)", "독일", 415, 405, "NA"),
                Gt7CarSpec("Porsche Cayman GT4 Clubsport", "독일", 385, 420, "NA"),
                Gt7CarSpec("Porsche 718 Cayman GT4", "독일", 420, 420, "NA"),
                Gt7CarSpec("Porsche Carrera GTS (904)", "독일", 180, 201, "NA"),
                Gt7CarSpec("Porsche 917 Living Legend", "독일", 1000, 850, "TC"),
                Gt7CarSpec("Porsche Taycan Turbo S", "독일", 761, 1050, "전기")
            )
        ),
        Gt7Brand(
            id = "ferrari",
            name = "Ferrari",
            koreanName = "페라리",
            country = "이탈리아",
            cars = listOf(
                Gt7CarSpec("Ferrari 296 GT3", "이탈리아", 600, 712, "TC"),
                Gt7CarSpec("Ferrari 458 Italia GT3", "이탈리아", 550, 550, "NA"),
                Gt7CarSpec("Ferrari 458 Italia Gr.4", "이탈리아", 400, 460, "NA"),
                Gt7CarSpec("Ferrari F8 Tributo", "이탈리아", 720, 770, "TC"),
                Gt7CarSpec("Ferrari 430 Scuderia", "이탈리아", 510, 470, "NA"),
                Gt7CarSpec("Ferrari LaFerrari", "이탈리아", 963, 900, "하이브리드"),
                Gt7CarSpec("Ferrari Enzo Ferrari", "이탈리아", 660, 657, "NA"),
                Gt7CarSpec("Ferrari FXX K", "이탈리아", 1050, 900, "하이브리드"),
                Gt7CarSpec("Ferrari F40", "이탈리아", 478, 577, "TC")
            )
        ),
        Gt7Brand(
            id = "bmw",
            name = "BMW",
            koreanName = "BMW",
            country = "독일",
            cars = listOf(
                Gt7CarSpec("BMW M4 GT3", "독일", 590, 700, "TC"),
                Gt7CarSpec("BMW M6 GT3", "독일", 585, 720, "TC"),
                Gt7CarSpec("BMW Z4 GT3", "독일", 515, 515, "NA"),
                Gt7CarSpec("BMW M4 Gr.4", "독일", 410, 550, "TC"),
                Gt7CarSpec("BMW M3 (E46)", "독일", 343, 365, "NA"),
                Gt7CarSpec("BMW M3 Sport Evolution (E30)", "독일", 238, 240, "NA"),
                Gt7CarSpec("BMW M2 Competition", "독일", 410, 550, "TC"),
                Gt7CarSpec("BMW M3 Coupé (E92)", "독일", 420, 400, "NA")
            )
        ),
        Gt7Brand(
            id = "mercedes",
            name = "Mercedes-Benz",
            koreanName = "메르세데스-벤츠",
            country = "독일",
            cars = listOf(
                Gt7CarSpec("Mercedes-AMG GT3", "독일", 550, 650, "NA"),
                Gt7CarSpec("Mercedes-AMG GT Black Series", "독일", 730, 800, "TC"),
                Gt7CarSpec("Mercedes-AMG GT R", "독일", 585, 700, "TC"),
                Gt7CarSpec("Mercedes-Benz SLS AMG GT3", "독일", 550, 650, "NA"),
                Gt7CarSpec("Mercedes-Benz SLS AMG Gr.4", "독일", 415, 520, "NA"),
                Gt7CarSpec("Mercedes-Benz 190E 2.5-16 Evolution II", "독일", 235, 245, "NA"),
                Gt7CarSpec("Sauber Mercedes C9", "독일", 730, 810, "TC")
            )
        ),
        Gt7Brand(
            id = "lamborghini",
            name = "Lamborghini",
            koreanName = "람보르기니",
            country = "이탈리아",
            cars = listOf(
                Gt7CarSpec("Lamborghini Huracán GT3", "이탈리아", 580, 570, "NA"),
                Gt7CarSpec("Lamborghini Huracán Gr.4", "이탈리아", 415, 490, "NA"),
                Gt7CarSpec("Lamborghini Aventador LP750-4 SV", "이탈리아", 750, 690, "NA"),
                Gt7CarSpec("Lamborghini Murciélago LP640", "이탈리아", 640, 660, "NA"),
                Gt7CarSpec("Lamborghini Veneno", "이탈리아", 750, 690, "NA"),
                Gt7CarSpec("Lamborghini Countach LP400", "이탈리아", 375, 361, "NA"),
                Gt7CarSpec("Lamborghini Countach 25th Anniversary", "이탈리아", 455, 500, "NA")
            )
        ),
        Gt7Brand(
            id = "audi",
            name = "Audi",
            koreanName = "아우디",
            country = "독일",
            cars = listOf(
                Gt7CarSpec("Audi R8 LMS GT3 evo", "독일", 585, 550, "NA"),
                Gt7CarSpec("Audi R8 LMS evo II", "독일", 585, 550, "NA"),
                Gt7CarSpec("Audi TT Cup", "독일", 310, 400, "TC"),
                Gt7CarSpec("Audi R8 Coupé V10 plus", "독일", 610, 560, "NA"),
                Gt7CarSpec("Audi RS 5 Turbo DTM", "독일", 640, 650, "TC"),
                Gt7CarSpec("Audi R18 TDI (Le Mans)", "독일", 540, 900, "TC"),
                Gt7CarSpec("Audi Sport quattro S1 Pikes Peak", "독일", 600, 590, "TC")
            )
        ),
        Gt7Brand(
            id = "aston_martin",
            name = "Aston Martin",
            koreanName = "애스턴마틴",
            country = "영국",
            cars = listOf(
                Gt7CarSpec("Aston Martin V12 Vantage GT3", "영국", 600, 700, "NA"),
                Gt7CarSpec("Aston Martin Vantage Gr.4", "영국", 410, 500, "TC"),
                Gt7CarSpec("Aston Martin Vulcan", "영국", 820, 780, "NA"),
                Gt7CarSpec("Aston Martin One-77", "영국", 760, 750, "NA"),
                Gt7CarSpec("Aston Martin DB11", "영국", 608, 700, "TC"),
                Gt7CarSpec("Aston Martin DBR9 GT1", "영국", 600, 700, "NA")
            )
        ),
        Gt7Brand(
            id = "mclaren",
            name = "McLaren",
            koreanName = "맥라렌",
            country = "영국",
            cars = listOf(
                Gt7CarSpec("McLaren 650S GT3", "영국", 500, 500, "TC"),
                Gt7CarSpec("McLaren 650S Gr.4", "영국", 400, 480, "TC"),
                Gt7CarSpec("McLaren 720S", "영국", 720, 770, "TC"),
                Gt7CarSpec("McLaren P1 GTR", "영국", 1000, 1000, "하이브리드"),
                Gt7CarSpec("McLaren F1 GTR - BMW", "영국", 600, 650, "NA"),
                Gt7CarSpec("McLaren MP4-12C", "영국", 600, 600, "TC")
            )
        ),
        Gt7Brand(
            id = "nissan",
            name = "Nissan",
            koreanName = "닛산",
            country = "일본",
            cars = listOf(
                Gt7CarSpec("Nissan GT-R NISMO GT3", "일본", 550, 650, "TC"),
                Gt7CarSpec("Nissan GT-R (R35) NISMO", "일본", 600, 652, "TC"),
                Gt7CarSpec("Nissan Skyline GT-R V·spec II (R34)", "일본", 280, 392, "TC"),
                Gt7CarSpec("Nissan Skyline GT-R V·spec (R33)", "일본", 280, 368, "TC"),
                Gt7CarSpec("Nissan Skyline GT-R (R32)", "일본", 280, 353, "TC"),
                Gt7CarSpec("Nissan Fairlady Z Version S (RZ34)", "일본", 405, 475, "TC"),
                Gt7CarSpec("Nissan Silvia spec-R Aero (S15)", "일본", 250, 275, "TC"),
                Gt7CarSpec("Nissan R92CP", "일본", 800, 785, "TC")
            )
        ),
        Gt7Brand(
            id = "toyota",
            name = "Toyota",
            koreanName = "토요타",
            country = "일본",
            cars = listOf(
                Gt7CarSpec("Toyota GR Supra Racing Concept", "일본", 600, 680, "TC"),
                Gt7CarSpec("Toyota GR Supra RZ", "일본", 387, 500, "TC"),
                Gt7CarSpec("Toyota GR Yaris RZ", "일본", 272, 370, "TC"),
                Gt7CarSpec("Toyota GR86 RZ", "일본", 235, 250, "NA"),
                Gt7CarSpec("Toyota Castrol TOM'S Supra", "일본", 493, 600, "TC"),
                Gt7CarSpec("Toyota 86 GT", "일본", 200, 205, "NA"),
                Gt7CarSpec("Toyota Supra RZ (JZA80)", "일본", 280, 451, "TC"),
                Gt7CarSpec("Toyota TS050 - Hybrid", "일본", 1000, 900, "하이브리드"),
                Gt7CarSpec("Toyota 2000GT", "일본", 150, 175, "NA")
            )
        ),
        Gt7Brand(
            id = "honda",
            name = "Honda",
            koreanName = "혼다",
            country = "일본",
            cars = listOf(
                Gt7CarSpec("Honda NSX GT3", "일본", 573, 645, "TC"),
                Gt7CarSpec("Honda NSX Gr.4", "일본", 410, 490, "하이브리드"),
                Gt7CarSpec("Honda NSX Type R (NA2)", "일본", 280, 304, "NA"),
                Gt7CarSpec("Honda NSX Type R (NA1)", "일본", 280, 294, "NA"),
                Gt7CarSpec("Honda Civic Type R (FL5)", "일본", 330, 420, "TC"),
                Gt7CarSpec("Honda Civic Type R (FK8)", "일본", 320, 400, "TC"),
                Gt7CarSpec("Honda Civic Type R (EK9)", "일본", 185, 160, "NA"),
                Gt7CarSpec("Honda S2000", "일본", 250, 218, "NA"),
                Gt7CarSpec("RAYBRIG NSX CONCEPT-GT", "일본", 550, 500, "TC")
            )
        ),
        Gt7Brand(
            id = "mazda",
            name = "Mazda",
            koreanName = "마쓰다",
            country = "일본",
            cars = listOf(
                Gt7CarSpec("Mazda RX-Vision GT3 Concept", "일본", 570, 540, "NA"),
                Gt7CarSpec("Mazda Atenza Gr.3", "일본", 570, 550, "TC"),
                Gt7CarSpec("Mazda Atenza Gr.4", "일본", 400, 460, "TC"),
                Gt7CarSpec("Mazda RX-7 Spirit R Type A (FD)", "일본", 280, 314, "TC"),
                Gt7CarSpec("Mazda RX-7 GT-X (FC)", "일본", 205, 270, "TC"),
                Gt7CarSpec("Mazda Roadster (ND) S", "일본", 131, 150, "NA"),
                Gt7CarSpec("Mazda 787B", "일본", 700, 608, "NA")
            )
        ),
        Gt7Brand(
            id = "subaru",
            name = "Subaru",
            koreanName = "스바루",
            country = "일본",
            cars = listOf(
                Gt7CarSpec("Subaru BRZ GT300", "일본", 350, 441, "TC"),
                Gt7CarSpec("Subaru WRX Gr.3", "일본", 560, 620, "TC"),
                Gt7CarSpec("Subaru WRX Gr.4", "일본", 390, 500, "TC"),
                Gt7CarSpec("Subaru WRX STI Type S", "일본", 308, 422, "TC"),
                Gt7CarSpec("Subaru BRZ S", "일본", 200, 205, "NA"),
                Gt7CarSpec("Subaru Impreza Coupe WRX typeR STi", "일본", 280, 353, "TC")
            )
        ),
        Gt7Brand(
            id = "chevrolet",
            name = "Chevrolet",
            koreanName = "쉐보레",
            country = "미국",
            cars = listOf(
                Gt7CarSpec("Chevrolet Corvette C7 Gr.3", "미국", 570, 650, "NA"),
                Gt7CarSpec("Chevrolet Corvette C7 Gr.4", "미국", 400, 500, "NA"),
                Gt7CarSpec("Chevrolet Corvette C8 Stingray", "미국", 502, 637, "NA"),
                Gt7CarSpec("Chevrolet Camaro ZL1 1LE", "미국", 659, 881, "SC"),
                Gt7CarSpec("Chevrolet Corvette ZR1 (C6)", "미국", 647, 819, "SC"),
                Gt7CarSpec("Chevrolet Corvette Stingray (C3)", "미국", 300, 488, "NA")
            )
        ),
        Gt7Brand(
            id = "ford",
            name = "Ford",
            koreanName = "포드",
            country = "미국",
            cars = listOf(
                Gt7CarSpec("Ford GT LM Spec II Test Car", "미국", 600, 680, "SC"),
                Gt7CarSpec("Ford GT '17", "미국", 656, 745, "TC"),
                Gt7CarSpec("Ford Mustang Gr.3", "미국", 560, 650, "NA"),
                Gt7CarSpec("Ford Mustang Gr.4", "미국", 400, 500, "NA"),
                Gt7CarSpec("Ford Mustang GT", "미국", 441, 542, "NA"),
                Gt7CarSpec("Ford GT40 Mark I", "미국", 385, 446, "NA")
            )
        ),
        Gt7Brand(
            id = "dodge",
            name = "Dodge",
            koreanName = "닷지",
            country = "미국",
            cars = listOf(
                Gt7CarSpec("Dodge Viper SRT GT3-R", "미국", 680, 860, "NA"),
                Gt7CarSpec("Dodge Viper Gr.4", "미국", 420, 550, "NA"),
                Gt7CarSpec("Dodge Viper GTS", "미국", 649, 814, "NA"),
                Gt7CarSpec("Dodge Charger SRT Hellcat", "미국", 717, 881, "SC")
            )
        ),
        Gt7Brand(
            id = "hyundai",
            name = "Hyundai / Genesis",
            koreanName = "현대 / 제네시스",
            country = "한국",
            cars = listOf(
                Gt7CarSpec("Hyundai Elantra N", "한국", 280, 392, "TC"),
                Gt7CarSpec("Hyundai Elantra N TC", "한국", 350, 450, "TC"),
                Gt7CarSpec("Hyundai IONIQ 5 N", "한국", 650, 770, "전기"),
                Gt7CarSpec("Hyundai IONIQ 6 N", "한국", 650, 770, "전기"),
                Gt7CarSpec("Genesis X GR3", "한국", 570, 650, "TC"),
                Gt7CarSpec("Genesis X GR4", "한국", 400, 500, "TC"),
                Gt7CarSpec("Hyundai Genesis Coupe 3.8 Track", "한국", 306, 361, "NA"),
                Gt7CarSpec("Hyundai N 2025 Vision Gran Turismo", "한국", 884, 1000, "하이브리드")
            )
        ),
        Gt7Brand(
            id = "renault_alpine",
            name = "Renault / Alpine",
            koreanName = "르노 / 알핀",
            country = "프랑스",
            cars = listOf(
                Gt7CarSpec("Renault Sport R.S.01 GT3", "프랑스", 550, 600, "TC"),
                Gt7CarSpec("Renault Sport Megane Trophy", "프랑스", 360, 390, "NA"),
                Gt7CarSpec("Alpine A110 Première Édition", "프랑스", 252, 320, "TC"),
                Gt7CarSpec("Alpine Vision Gran Turismo", "프랑스", 450, 580, "NA")
            )
        ),
        Gt7Brand(
            id = "alfa_romeo",
            name = "Alfa Romeo",
            koreanName = "알파 로메오",
            country = "이탈리아",
            cars = listOf(
                Gt7CarSpec("Alfa Romeo 4C Gr.3", "이탈리아", 550, 600, "TC"),
                Gt7CarSpec("Alfa Romeo 4C Gr.4", "이탈리아", 380, 460, "TC"),
                Gt7CarSpec("Alfa Romeo Giulia Quadrifoglio", "이탈리아", 510, 600, "TC"),
                Gt7CarSpec("Alfa Romeo 155 2.5 V6 TI", "이탈리아", 420, 300, "NA")
            )
        ),
        Gt7Brand(
            id = "lexus",
            name = "Lexus",
            koreanName = "렉서스",
            country = "일본",
            cars = listOf(
                Gt7CarSpec("Lexus RC F GT3", "일본", 540, 530, "NA"),
                Gt7CarSpec("Lexus RC F Gr.4", "일본", 400, 490, "NA"),
                Gt7CarSpec("Lexus LFA", "일본", 560, 480, "NA"),
                Gt7CarSpec("Lexus LC500", "일본", 477, 540, "NA"),
                Gt7CarSpec("Lexus SC430 (SUPER GT)", "일본", 500, 510, "NA")
            )
        ),
        Gt7Brand(
            id = "redbull",
            name = "Gran Turismo / Red Bull",
            koreanName = "그란투리스모 / 레드불",
            country = "인터내셔널",
            cars = listOf(
                Gt7CarSpec("Gran Turismo Red Bull X2019 Competition", "인터내셔널", 800, 710, "NA"),
                Gt7CarSpec("Gran Turismo Red Bull X2014 Standard", "인터내셔널", 800, 700, "TC"),
                Gt7CarSpec("Gran Turismo Red Bull X2014 Junior", "인터내셔널", 250, 245, "NA")
            )
        )
    )

    val allCarSpecs: List<Gt7CarSpec> = allBrands.flatMap { it.cars }

    fun findCarSpec(carModelName: String): Gt7CarSpec? {
        if (carModelName.isBlank()) return null
        return allCarSpecs.find { it.name.equals(carModelName, ignoreCase = true) }
            ?: allCarSpecs.find { carModelName.contains(it.name, ignoreCase = true) || it.name.contains(carModelName, ignoreCase = true) }
    }
}
