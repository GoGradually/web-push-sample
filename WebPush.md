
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



