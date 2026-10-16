# ApexLog - 심레이싱 기록 관리 앱 (Sim Racing Session Log)

심레이싱 드라이버가 서킷, 차량, 타이어 상태, TC(Traction Control) 레벨, 최고 랩타임 및 주행 랩수를 직관적으로 기록하고 분석할 수 있는 모바일 로깅 앱입니다.

## User Review & Critical Decisions

> [!IMPORTANT]
> 사전 질의응답을 통해 확인된 핵심 요구사항과 권장 기본 설정 요약입니다.

- **기록 측정 방식 (확정)**: 세트당 **최고 랩타임(Best Lap Time)** 및 **총 주행 랩 수(Total Laps)** 기록 방식 적용 (분:초.밀리초 형식 정밀 입력 및 포맷팅 지원).
- **지원 게임 프리셋 (확정)**: **ACC (Assetto Corsa Competizione), iRacing, AC (Assetto Corsa), GT7 (Gran Turismo 7), F1 24** 기본 프리셋 칩 및 커스텀 입력 지원.
- **필수 입력 항목 (확정)**:
  1. 서킷 (Circuit / Track)
  2. 차량 (Vehicle / Car model)
  3. 타이어 상태 (Tire condition: Soft/Medium/Hard/Wet, 신품/마모도/공기압 상태)
  4. TC Level (Traction Control: 0~12 단계 슬라이더/스텝퍼)
  5. 최고 랩타임 (Best Lap) & 총 랩수 (Lap Count)
- **데이터 영속성**: 기기 로컬에 안전하게 보관되는 **Room Database** 적용 (오프라인 완벽 지원, 빠른 로딩).
- **디자인 테마**: 레이싱 텔레메트리 감성의 **카본 다크 테마(Carbon Racing Dark)**에 레이싱 레드/애시드 시안 액센트를 더해 가독성과 전문성 극대화.

---

## 1. Overview & Core Concept

- **What It Does**: 사용자가 심레이싱 세션을 마친 후, 해당 세트의 주요 세팅값(서킷, 차량, 타이어 상태, TC 레벨)과 주행 성과(최고 랩타임, 주행 랩수, 메모)를 저장하고, 메인 피드에서 일목요연하게 탐색하며 상세 화면에서 세부 스펙을 열람 및 수정/삭제할 수 있는 종합 로깅 도구입니다.
- **Target Audience**: ACC, iRacing, AC, GT7, F1 등을 플레이하며 트랙별 최적 세팅과 랩타임 추이를 체계적으로 축적하고자 하는 심레이서.
- **Key Value**: 레이스 종료 후 10초 만에 핵심 정보를 간편하게 기록하고, 이전 세션의 타이어 상태와 TC 세팅에 따른 베스트 랩타임을 즉시 대조 분석할 수 있습니다.

---

## 2. User Experience & Visual Design

### Key User Flows

1. **메인 화면 (기록 Set 리스트)**
   - 상단: 타이틀바, 게임 필터 칩(전체, ACC, iRacing, GT7 등), 총 기록 세트 수 요약 배너.
   - 중앙: 카드형 세션 리스트 (서킷명, 차량명, 최고 랩타임 하이라이트 배지, TC 레벨 태그, 타이어 상태 인디케이터, 기록 일시).
   - 우하단: 눈에 띄는 **원형 추가 버튼 (Floating Action Button)**.
   - 빈 화면(Empty State): 첫 실행 시 세션을 바로 추가할 수 있도록 유도하는 친절한 그래픽 카드 제공.

2. **기록 추가 모달 / 바텀시트**
   - 게임 타이틀 선택 칩 (ACC, iRacing, AC, GT7, F1 등).
   - 1. 서킷 이름 입력 (대표 서킷 퀵 추천 태그: Spa, Monza, Nürburgring 등).
   - 2. 차량 모델명 입력 (GT3, Formula 등).
   - 3. 타이어 상태 (컴파운드: Soft / Medium / Hard / Wet 및 상태 텍스트/마모율).
   - 4. TC 레벨 (0: OFF ~ 12 단계 정밀 조절 스텝퍼 / 슬라이더).
   - 5. 최고 랩타임 (분:초.밀리초 인풋) 및 총 주행 랩 수.
   - 옵션: 세션 노트 (날씨, 트랙 온도, 메모).
   - [저장하기] 버튼 탭 시 햅틱 피드백과 함께 즉시 목록에 반영.

3. **기록 Set 상세 화면 (Session Detail)**
   - 메인 카드를 탭하여 진입 (BackHandler 지원).
   - 상단 헤더: 서킷 및 차량 헤더, 대형 베스트 랩타임 스톱워치 스타일 디스플레이.
   - 상세 스펙 그리드:
     - TC Level (게이지 스타일 UI)
     - 타이어 상태 및 컴파운드 배지
     - 총 주행 랩수 & 평균 랩 예측치
     - 게임 타이틀 배지
     - 세션 메모 및 기록 일시
   - 하단 액션: 기록 수정 및 삭제 다이얼로그 지원.

### Visual Identity & Theme

- **Aesthetic**: 고성능 레이싱 콕핏 텔레메트리 (High-Performance Sim Racing Telemetry).
- **Color Palette**:
  - Background: Deep Asphalt Dark (`#0F1115`) & Surface Card (`#1A1D24`)
  - Accent Red: Apex Red (`#E53935`) for Best Lap & FAB action
  - Accent Cyan: Telemetry Cyan (`#00E5FF`) for TC Level & active stats
  - Text: Bright White (`#FFFFFF`) for headers, Muted Silver (`#9E9EB0`) for telemetry labels
- **Component Styling**:
  - 모서리 반경 16dp의 세련된 M3 Surface Elevated Card.
  - 모노스페이스 스타일의 랩타임 타이포그래피로 레이싱 타이머 느낌 연출.
  - 최저 48dp 터치 타겟 준수 및 자연스러운 리플 효과.

---

## 3. Key Product Decisions & Trade-Offs

- **데이터베이스 (Room Database vs Firestore vs 메모리)**:
  - *결정*: **Room Database** 사용.
  - *이유*: 심레이서가 레이스 중 즉시 기록할 때 네트워크 지연 없이 즉각 반응해야 하며, 오프라인 환경에서도 원활히 동작해야 합니다. 앱 템플릿에 KSP와 Room이 완벽하게 구성되어 있어 안정성이 높습니다.
- **네비게이션 (M3 Navigation State vs 단일 화면 모달)**:
  - *결정*: 메인 화면(`MainLogScreen`)과 상세 화면(`SessionDetailScreen`)을 상태 기반 백스택(`BackHandler` 적용)으로 분리하고, 추가는 직관적인 BottomSheet/Dialog로 제공하여 매끄러운 원핸드 인터랙션 보장.

---

## 4. Technical Architecture & Data Strategy

```
┌────────────────────────────────────────────────────────┐
│                      Presentation                      │
│                                                        │
│  ┌────────────────────────┐  ┌──────────────────────┐  │
│  │     MainLogScreen      │  │ SessionDetailScreen  │  │
│  │ (Session Sets List +   │  │ (Telemetry & Specs,  │  │
│  │  Game Filters + FAB)   │  │  Delete/Edit Action) │  │
│  └───────────┬────────────┘  └──────────▲───────────┘  │
│              │                          │              │
│              │ Open Detail / Add Dialog │              │
│              ▼                          │              │
│  ┌──────────────────────────────────────┴───────────┐  │
│  │               SimRacingViewModel                 │  │
│  │   - uiState: StateFlow<SessionListUiState>       │  │
│  │   - addSession(), deleteSession(), select()      │  │
│  └───────────────────────┬──────────────────────────┘  │
└──────────────────────────┼─────────────────────────────┘
                           │
┌──────────────────────────▼─────────────────────────────┐
│                      Data Layer                        │
│                                                        │
│  ┌──────────────────────────────────────────────────┐  │
│  │             SimRacingRepository                  │  │
│  └───────────────────────┬──────────────────────────┘  │
│                          │                             │
│  ┌───────────────────────▼──────────────────────────┐  │
│  │         Room Database (RacingSessionDao)         │  │
│  │ Entity: RacingSession(id, track, car, tireState, │  │
│  │         tcLevel, bestLap, lapCount, game, date)  │  │
│  └──────────────────────────────────────────────────┘  │
└────────────────────────────────────────────────────────┘
```

### Data Model Entity

```kotlin
@Entity(tableName = "racing_sessions")
data class RacingSession(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val gameTitle: String,       // ACC, iRacing, GT7, AC, F1, etc.
    val trackName: String,       // 서킷 이름 (e.g. Spa-Francorchamps)
    val carModel: String,        // 차량 모델 (e.g. Porsche 911 GT3 R)
    val tireCondition: String,   // 타이어 상태 (e.g. Soft (New), Medium 85%)
    val tcLevel: Int,            // TC 레벨 (0 ~ 12)
    val bestLapTime: String,     // 최고 랩타임 (e.g. 2:16.842)
    val totalLaps: Int,          // 총 랩수 (e.g. 25)
    val notes: String = "",      // 추가 세션 메모
    val timestamp: Long = System.currentTimeMillis()
)
```

---

## 5. Next Steps Upon Approval

1. `metadata.json` 및 `strings.xml`에 정식 앱 이름(`ApexLog - 심레이싱 기록`) 및 설명 반영.
2. Room Entity, DAO, Database 및 Repository 구현.
3. ViewModel 및 StateFlow 반응형 상태 머신 구축.
4. M3 Jetpack Compose UI 구현:
   - 레이싱 테마 메인 화면 및 세트 카드 리스트
   - 우측 하단 원형 Floating Action Button 및 추가 BottomSheet
   - 기록 세부 스펙 텔레메트리 상세 화면 및 삭제/편집 기능
   - 빠른 초기 테스트를 위한 샘플 프리셋 데이터 제공.
5. `compile_applet`으로 빌드 및 정상 컴파일 검증.
