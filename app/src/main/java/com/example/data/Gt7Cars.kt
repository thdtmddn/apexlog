package com.example.data

data class Gt7Brand(
    val id: String,
    val name: String,
    val country: String,
    val cars: List<String>
)

object Gt7CarData {
    val allBrands: List<Gt7Brand> = listOf(
        Gt7Brand(
            id = "porsche",
            name = "Porsche (포르쉐)",
            country = "독일",
            cars = listOf(
                "Porsche 911 GT3 RS (992)",
                "Porsche 911 GT3 R (991)",
                "Porsche 911 RSR (991)",
                "Porsche 911 GT3 (997)",
                "Porsche Cayman GT4 Clubsport",
                "Porsche 718 Cayman GT4",
                "Porsche Carrera GTS (904)",
                "Porsche 917 Living Legend",
                "Porsche Taycan Turbo S"
            )
        ),
        Gt7Brand(
            id = "ferrari",
            name = "Ferrari (페라리)",
            country = "이탈리아",
            cars = listOf(
                "Ferrari 296 GT3",
                "Ferrari 458 Italia GT3",
                "Ferrari 458 Italia Gr.4",
                "Ferrari F8 Tributo",
                "Ferrari 430 Scuderia",
                "Ferrari LaFerrari",
                "Ferrari Enzo Ferrari",
                "Ferrari FXX K",
                "Ferrari F40"
            )
        ),
        Gt7Brand(
            id = "bmw",
            name = "BMW",
            country = "독일",
            cars = listOf(
                "BMW M4 GT3",
                "BMW M6 GT3",
                "BMW Z4 GT3",
                "BMW M4 Gr.4",
                "BMW M3 (E46)",
                "BMW M3 Sport Evolution (E30)",
                "BMW M2 Competition",
                "BMW M3 Coupé (E92)"
            )
        ),
        Gt7Brand(
            id = "mercedes",
            name = "Mercedes-Benz (메르세데스-벤츠)",
            country = "독일",
            cars = listOf(
                "Mercedes-AMG GT3",
                "Mercedes-AMG GT Black Series",
                "Mercedes-AMG GT R",
                "Mercedes-Benz SLS AMG GT3",
                "Mercedes-Benz SLS AMG Gr.4",
                "Mercedes-Benz 190E 2.5-16 Evolution II",
                "Sauber Mercedes C9"
            )
        ),
        Gt7Brand(
            id = "lamborghini",
            name = "Lamborghini (람보르기니)",
            country = "이탈리아",
            cars = listOf(
                "Lamborghini Huracán GT3",
                "Lamborghini Huracán Gr.4",
                "Lamborghini Aventador LP750-4 SV",
                "Lamborghini Murciélago LP640",
                "Lamborghini Veneno",
                "Lamborghini Countach LP400",
                "Lamborghini Countach 25th Anniversary"
            )
        ),
        Gt7Brand(
            id = "audi",
            name = "Audi (아우디)",
            country = "독일",
            cars = listOf(
                "Audi R8 LMS GT3 evo",
                "Audi R8 LMS evo II",
                "Audi TT Cup",
                "Audi R8 Coupé V10 plus",
                "Audi RS 5 Turbo DTM",
                "Audi R18 TDI (Le Mans)",
                "Audi Sport quattro S1 Pikes Peak"
            )
        ),
        Gt7Brand(
            id = "aston_martin",
            name = "Aston Martin (애스턴마틴)",
            country = "영국",
            cars = listOf(
                "Aston Martin V12 Vantage GT3",
                "Aston Martin Vantage Gr.4",
                "Aston Martin Vulcan",
                "Aston Martin One-77",
                "Aston Martin DB11",
                "Aston Martin DBR9 GT1"
            )
        ),
        Gt7Brand(
            id = "mclaren",
            name = "McLaren (맥라렌)",
            country = "영국",
            cars = listOf(
                "McLaren 650S GT3",
                "McLaren 650S Gr.4",
                "McLaren 720S",
                "McLaren P1 GTR",
                "McLaren F1 GTR - BMW",
                "McLaren MP4-12C"
            )
        ),
        Gt7Brand(
            id = "nissan",
            name = "Nissan (닛산)",
            country = "일본",
            cars = listOf(
                "Nissan GT-R NISMO GT3",
                "Nissan GT-R (R35) NISMO",
                "Nissan Skyline GT-R V·spec II (R34)",
                "Nissan Skyline GT-R V·spec (R33)",
                "Nissan Skyline GT-R (R32)",
                "Nissan Fairlady Z Version S (RZ34)",
                "Nissan Silvia spec-R Aero (S15)",
                "Nissan R92CP"
            )
        ),
        Gt7Brand(
            id = "toyota",
            name = "Toyota (토요타)",
            country = "일본",
            cars = listOf(
                "Toyota GR Supra Racing Concept",
                "Toyota GR Supra RZ",
                "Toyota GR Yaris RZ",
                "Toyota GR86 RZ",
                "Toyota Castrol TOM'S Supra",
                "Toyota 86 GT",
                "Toyota Supra RZ (JZA80)",
                "Toyota TS050 - Hybrid",
                "Toyota 2000GT"
            )
        ),
        Gt7Brand(
            id = "honda",
            name = "Honda (혼다)",
            country = "일본",
            cars = listOf(
                "Honda NSX GT3",
                "Honda NSX Gr.4",
                "Honda NSX Type R (NA2)",
                "Honda NSX Type R (NA1)",
                "Honda Civic Type R (FL5)",
                "Honda Civic Type R (FK8)",
                "Honda Civic Type R (EK9)",
                "Honda S2000",
                "RAYBRIG NSX CONCEPT-GT"
            )
        ),
        Gt7Brand(
            id = "mazda",
            name = "Mazda (마쓰다)",
            country = "일본",
            cars = listOf(
                "Mazda RX-Vision GT3 Concept",
                "Mazda Atenza Gr.3",
                "Mazda Atenza Gr.4",
                "Mazda RX-7 Spirit R Type A (FD)",
                "Mazda RX-7 GT-X (FC)",
                "Mazda Roadster (ND) S",
                "Mazda 787B"
            )
        ),
        Gt7Brand(
            id = "subaru",
            name = "Subaru (스바루)",
            country = "일본",
            cars = listOf(
                "Subaru BRZ GT300",
                "Subaru WRX Gr.3",
                "Subaru WRX Gr.4",
                "Subaru WRX STI Type S",
                "Subaru BRZ S",
                "Subaru Impreza Coupe WRX typeR STi"
            )
        ),
        Gt7Brand(
            id = "chevrolet",
            name = "Chevrolet (쉐보레)",
            country = "미국",
            cars = listOf(
                "Chevrolet Corvette C7 Gr.3",
                "Chevrolet Corvette C7 Gr.4",
                "Chevrolet Corvette C8 Stingray",
                "Chevrolet Camaro ZL1 1LE",
                "Chevrolet Corvette ZR1 (C6)",
                "Chevrolet Corvette Stingray (C3)"
            )
        ),
        Gt7Brand(
            id = "ford",
            name = "Ford (포드)",
            country = "미국",
            cars = listOf(
                "Ford GT LM Spec II Test Car",
                "Ford GT '17",
                "Ford Mustang Gr.3",
                "Ford Mustang Gr.4",
                "Ford Mustang GT",
                "Ford GT40 Mark I"
            )
        ),
        Gt7Brand(
            id = "dodge",
            name = "Dodge (닷지)",
            country = "미국",
            cars = listOf(
                "Dodge Viper SRT GT3-R",
                "Dodge Viper Gr.4",
                "Dodge Viper GTS",
                "Dodge Charger SRT Hellcat"
            )
        ),
        Gt7Brand(
            id = "hyundai",
            name = "Hyundai / Genesis (현대 / 제네시스)",
            country = "한국",
            cars = listOf(
                "Hyundai Elantra N",
                "Hyundai Elantra N TC",
                "Hyundai IONIQ 5 N",
                "Hyundai IONIQ 6 N",
                "Genesis X GR3",
                "Genesis X GR4",
                "Hyundai Genesis Coupe 3.8 Track",
                "Hyundai N 2025 Vision Gran Turismo"
            )
        ),
        Gt7Brand(
            id = "renault_alpine",
            name = "Renault / Alpine (르노 / 알핀)",
            country = "프랑스",
            cars = listOf(
                "Renault Sport R.S.01 GT3",
                "Renault Sport Megane Trophy",
                "Alpine A110 Première Édition",
                "Alpine Vision Gran Turismo"
            )
        ),
        Gt7Brand(
            id = "alfa_romeo",
            name = "Alfa Romeo (알파 로메오)",
            country = "이탈리아",
            cars = listOf(
                "Alfa Romeo 4C Gr.3",
                "Alfa Romeo 4C Gr.4",
                "Alfa Romeo Giulia Quadrifoglio",
                "Alfa Romeo 155 2.5 V6 TI"
            )
        ),
        Gt7Brand(
            id = "lexus",
            name = "Lexus (렉서스)",
            country = "일본",
            cars = listOf(
                "Lexus RC F GT3",
                "Lexus RC F Gr.4",
                "Lexus LFA",
                "Lexus LC500",
                "Lexus SC430 (SUPER GT)"
            )
        ),
        Gt7Brand(
            id = "redbull",
            name = "Gran Turismo / Red Bull",
            country = "인터내셔널",
            cars = listOf(
                "Gran Turismo Red Bull X2019 Competition",
                "Gran Turismo Red Bull X2014 Standard",
                "Gran Turismo Red Bull X2014 Junior"
            )
        )
    )
}
