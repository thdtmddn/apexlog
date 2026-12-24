# ApexLog

**ApexLog**는 **Gran Turismo 7 (GT7)** 심레이싱 드라이버를 위한 Android 주행 기록 및 세팅 관리 앱입니다.  
서킷별 최고 랩타임, 주행 차량, 타이어 컴파운드, TC(트랙션 컨트롤) 세팅, 주행 메모를 한눈에 기록하고 관리할 수 있습니다.

---

## 주요 기능

### 1. 주행 세션 기록 및 관리
- **세션 CRUD**: 서킷, 차량, 최고 랩타임, 타이어 세팅, TC 레벨, 기록 일자, 주행 메모를 간편하게 등록·수정·삭제할 수 있습니다.
- **통합 실시간 검색**: 서킷명, 차량 모델명, 기록 일자(`yyyy.MM.dd`), 메모 내용으로 원하는 세션을 즉시 필터링합니다.
- **최신순 자동 정렬**: 기록 일자 및 등록 시각 기준으로 최신 주행 기록이 상단에 표시됩니다.
- **오프라인 로컬 저장**: Room 데이터베이스를 사용해 네트워크 연결 없이도 모든 기록이 기기에 안전하게 저장됩니다. (최초 실행 시 4개의 GT7 샘플 세션 자동 제공)

### 2. GT7 서킷 & 차량 내장 데이터베이스
- **45개 GT7 서킷 지원**
  - **실제 서킷 (21개)**: Suzuka, Nürburgring Nordschleife / 24h / GP, Spa-Francorchamps, Le Mans, Monza, Laguna Seca, Mount Panorama 등
  - **오리지널 서킷 (20개)**: Trial Mountain, Deep Forest, Grand Valley, Dragon Trail, Tokyo Expressway, Lago Maggiore 등
  - **더트 / 스노우 (4개)**: Colorado Springs, Fishermans Ranch, Sardegna - Windmills, Lake Louise
  - 카테고리 필터 및 서킷명·국가·레이아웃 검색을 지원합니다.
- **20개 브랜드, 130종 이상 GT7 차량 스펙 내장**
  - Porsche, Ferrari, BMW, Mercedes-Benz, Lamborghini, Audi, Aston Martin, McLaren, Toyota, Nissan, Honda, Mazda, Subaru, Hyundai/Genesis 등 주요 브랜드 수록
  - 브랜드별 탐색 및 한글/영문 통합 검색 지원
  - 차량 상세 스펙(국가, 출력 `PS`, 토크 `Nm`, 파워트레인 `NA / TC / SC / 하이브리드 / 전기`)을 세션 상세 화면에서 자동으로 함께 표시합니다.

### 3. 텔레메트리 중심 입력 & 상세 화면
- **정밀 랩타임 입력**: `분 : 초 . 밀리초` 단위 분리 입력과 실시간 미리보기를 지원하며, 상세 화면에서 스톱워치 스타일의 대형 랩타임 디스플레이로 강조 표시합니다.
- **타이어 세팅 배지 & 카드**: 카테고리(**컴포트 / 스포츠 / 레이싱**)와 컴파운드(**소프트 / 미디엄 / 하드**) 조합을 컬러 배지와 카드로 직관적으로 구분합니다.
- **TC(Traction Control) 레벨 게이지**: `0 (OFF)`부터 `5`까지 단계별 설정과 시각적 게이지를 제공합니다.
- **기록 일자 & 주행 메모**: 날짜 선택기(DatePicker)로 주행 날짜를 지정하고, 코너별 브레이킹 포인트나 세팅 피드백을 메모로 남길 수 있습니다.

### 4. 모터스포츠 다크 테마 UI
- 다크 아스팔트(`DarkAsphalt`) 기반 배경과 Apex Red / Telemetry Cyan 포인트 컬러를 적용한 Edge-to-Edge Material 3 인터페이스를 제공합니다.
- 목록 화면과 상세 화면 간 부드러운 슬라이드·페이드 전환 애니메이션을 지원합니다.

---

## 기술 스택

| 구분 | 기술 |
| --- | --- |
| Language | Kotlin 2.2 |
| UI | Jetpack Compose, Material 3 |
| Architecture | MVVM (`ViewModel`, `StateFlow`, `Repository`) |
| Local DB | Room 2.7 + KSP |
| Async | Kotlin Coroutines & Flow |
| Test | JUnit 4, Robolectric, Compose UI Test |
| SDK | `minSdk 24` / `targetSdk 36` / `compileSdk 36` |

---

## 프로젝트 구조

```text
app/src/main/java/com/example/
├── MainActivity.kt                  # 앱 진입점 및 화면 전환(Main ↔ Detail)
├── data/
│   ├── RacingSession.kt             # Room Entity (주행 세션 모델)
│   ├── RacingSessionDao.kt          # Room DAO
│   ├── RacingDatabase.kt            # Room Database 싱글톤
│   ├── RacingRepository.kt          # 데이터 접근 및 초기 샘플 시딩
│   ├── Gt7Circuits.kt               # GT7 45개 서킷 데이터
│   └── Gt7Cars.kt                   # GT7 브랜드/차량 및 제원 데이터
└── ui/
    ├── SimRacingViewModel.kt        # UI 상태 관리, 검색/정렬, CRUD 로직
    ├── screens/
    │   ├── MainLogScreen.kt         # 주행 기록 목록 및 검색 화면
    │   └── SessionDetailScreen.kt   # 세션 상세 텔레메트리 화면
    ├── dialogs/
    │   ├── AddEditSessionDialog.kt  # 주행 기록 추가/수정 다이얼로그
    │   ├── CircuitSelectDialog.kt   # 서킷 선택 및 카테고리 필터 다이얼로그
    │   └── CarSelectDialog.kt       # 브랜드/차량 선택 다이얼로그
    ├── components/                  # 랩타임 입력/배지, 타이어 카드, TC 게이지 등
    └── theme/                       # 다크 아스팔트 컬러 팔레트 및 타이포그래피
```

---

## 빌드 및 실행

### 요구 사항
- Android Studio (최신 안정 버전 권장)
- Android SDK 36

### 로컬 실행
1. 저장소를 클론한 뒤 Android Studio에서 프로젝트를 엽니다.
   ```bash
   git clone https://github.com/thdtmddn/apexlog.git
   ```
2. Gradle Sync 완료 후 에뮬레이터 또는 실제 기기에서 `app` 모듈을 실행합니다.

### Debug APK 빌드
```bash
./gradlew :app:assembleDebug
```
빌드가 완료되면 아래 경로에 APK가 생성됩니다.
```text
app/build/outputs/apk/debug/app-debug.apk
```

### 테스트 실행
```bash
./gradlew :app:testDebugUnitTest
```
