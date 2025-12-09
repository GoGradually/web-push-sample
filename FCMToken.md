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