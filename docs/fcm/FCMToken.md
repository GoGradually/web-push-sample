## FCM 토큰 방식 구현

### FCM 토큰 기반 방식 구현 목표

FCM 토큰 기반 푸쉬 알림 또한 기본적으로 앞서 다뤘던 웹 푸시 알림과 유사한 흐름을 가진다.

1. JavaScript Firebase Cloud Messaging 클라이언트 앱 설정
2. 서버 환경 및 FCM 설정 (백엔드의 기기를 향한 알림 발송)
3. JS 클라이언트에서 메시지 수신 및 알림 표시
- 심화: 토픽/그룹 전송

---

튜토리얼: https://firebase.google.com/docs/cloud-messaging/get-started?hl=ko&platform=web#web

웹 푸시/FCM 문맥에서 보통 이렇게 구분합니다.

## 1. Web Modular API

Firebase v9\+에서 도입된 **모듈식(import 기반) API 스타일**입니다.

- ES 모듈을 사용:
  ```javascript
  import { initializeApp } from "firebase/app";
  import { getMessaging, getToken, onMessage } from "firebase/messaging";
  ```
- 필요한 함수만 가져오므로 **트리 셰이킹**에 유리 → 번들 크기 감소
- 함수 중심(함수형 스타일)에 가깝고, 이름이 `getXxx`, `onXxx` 형태
- React/Vite 같은 현대 프론트엔드 빌드 환경에 적합

## 2. Web Namespaced API

Firebase v8 이전에 사용하던 **네임스페이스 방식의 전역 API 스타일**입니다.

- 전역 `firebase` 객체를 사용:
  ```javascript
  firebase.initializeApp(firebaseConfig);
  const messaging = firebase.messaging();
  messaging.getToken();
  ```
- 스크립트를 `<script src="...firebase-app.js">` 식으로 로딩
- 모든 기능이 `firebase.xxx()` 네임스페이스에 매달려 있음
- 트리 셰이킹이 어렵고 번들 크기가 상대적으로 큼
- 문서에서는 **deprecated(기존 방식)** 으로 간주, 신규 프로젝트 비추천

## 3. 정리

- \*공통점\*: 둘 다 같은 Firebase Cloud Messaging 기능을 제공
- \*차이점\*:
    - 사용 방식: `import` 기반(모듈러) vs 전역 `firebase` 객체(namespace)
    - 번들 최적화: 모듈러가 유리
    - 버전: v9\+ 기본은 모듈러, namespace는 호환성 레이어/구버전 스타일

새 프로젝트나 React/Vite 기반 PWA에서는 **Web Modular API** 사용을 권장합니다.

![img_4.png](img_4.png)

![img_1.png](img_1.png)

![img_2.png](img_2.png)


![img.png](img.png)


![img_3.png](img_3.png)

```ts
import { useState } from 'react';
import { getMessaging, getToken } from 'firebase/messaging';
import '../config/FcmConfig';

const VAPID_PUBLIC_KEY = 'BD7sIpaZUGsVTwOnbPsmGIaj10wY8kgbSg83qY4td7hAcdGjHwCzSswqGKN0aOS5xHLs9nwd0uc50Fvurr0Ha24';

async function ensureNotificationPermission() {
    if (!('Notification' in window)) {
        throw new Error('이 브라우저는 알림을 지원하지 않습니다.');
    }
    if (Notification.permission === 'granted') {
        return;
    }
    if (Notification.permission === 'denied') {
        throw new Error('알림 권한이 차단되어 있습니다. 브라우저 설정을 확인해주세요.');
    }
    const permission = await Notification.requestPermission();
    if (permission !== 'granted') {
        throw new Error('알림 권한이 허용되지 않았습니다.');
    }
}

async function fetchFcmToken() {
    await ensureNotificationPermission();
    const messaging = getMessaging();
    const token = await getToken(messaging, { vapidKey: VAPID_PUBLIC_KEY });
    if (!token) {
        throw new Error('FCM 토큰을 가져오지 못했습니다.');
    }
    return token;
}

function FcmTokenGetButton() {
    const [token, setToken] = useState<string | null>(null);
    const [error, setError] = useState<string | null>(null);
    const [isLoading, setIsLoading] = useState(false);
    const [copied, setCopied] = useState(false);

    const handleClick = async () => {
        if (isLoading) {
            return;
        }
        setIsLoading(true);
        setError(null);
        setCopied(false);
        try {
            const newToken = await fetchFcmToken();
            setToken(newToken);
        } catch (err) {
            console.error(err);
            setToken(null);
            setError(err instanceof Error ? err.message : '알 수 없는 오류가 발생했습니다.');
        } finally {
            setIsLoading(false);
        }
    };

    const handleCopy = async () => {
        if (!token || !navigator.clipboard) {
            return;
        }
        await navigator.clipboard.writeText(token);
        setCopied(true);
    };

    return (
        <div>
            <button onClick={handleClick} disabled={isLoading}>
                {isLoading ? '토큰 가져오는 중...' : 'FCM 토큰 가져오기'}
            </button>
            {token && (
                <div>
                    <p>FCM Token</p>
                    <textarea readOnly value={token} rows={3} />
                    <button onClick={handleCopy}>{copied ? '복사 완료' : '복사'}</button>
                </div>
            )}
            {error && <p>오류: {error}</p>}
        </div>
    );
}

export default FcmTokenGetButton;

```

![img_5.png](img_5.png)

![img_7.png](img_7.png)