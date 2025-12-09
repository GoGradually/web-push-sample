## 웹 푸쉬 알림 테스트 프로젝트

1. 표준 Web Push(VAPID, `web-push` 라이브러리 사용) 구현
   - 비교적 저수준이기에, 내부 동작이 어떻게 돌아가는지 이해 가능
2. FCM 토큰 방식 구현
    - 고수준이기에 간단히 구현 가능하지만 이해하기 난해, 설명하기 어려움
    - 1번 먼저 쳐내고 해당 방식 구현 시도 예정


---

## Web Push 구현

### Web Push 구현 목표

1. 브라우저에서
   - Notification 권한 요청
   - pushManager.subscribe() 로 `endpoint`, `keys.p256dh`, `keys.auth` 획득
2. 서버에서
    - VAPID 키 쌍 생성 및 관리
    - payload 암호화, HTTP 요청 직접 전송
3. 서비스워커에서
    - 'push' 이벤트 수신 및 알림 표시
    - 'notificationclick' 이벤트 처리
    - cilents.openWindow() 로 특정 URL 열기


구현: [WebPush.md](docs/web-push/WebPush.md)

---

## FCM 토큰 방식 구현

### FCM 토큰 기반 방식 구현 목표

1. 클라이언트
    - getToken()으로 FCM registration token 획득
    - FCM SDK의 onMessage, onBackgroundMessage 이벤트 처리
2. 서버
   - Admin SDK 방식
     - FirebaseMessaging.getInstance().send() 로 푸시 전송
   - HTTPv1 방식
     - 서비스 계정 / OAuth2로 Access Token 발급
     - FCM endpoint로 JSON POST

설계 관점에서
- 사용자 <->FCM 토큰 매핑 테이블 설계
- 토픽, 그룹 전송 개념 도입


구현: [FCMToken.md](docs/fcm/FCMToken.md)