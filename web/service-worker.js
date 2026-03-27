const CACHE_NAME = 'tut-app-cache-v2';

const BASE_PATH = self.location.pathname.replace(/\/service-worker\.js$/, '');

const PRE_CACHE_URLS = [
    `${BASE_PATH}/index.jsp`,
    `${BASE_PATH}/offline.html`,
    `${BASE_PATH}/1.jpeg`,
    `${BASE_PATH}/icons/logo-192.png`,
    `${BASE_PATH}/icons/logo-512.png`
];

self.addEventListener('install', event => {
    event.waitUntil(
        caches.open(CACHE_NAME).then(cache => cache.addAll(PRE_CACHE_URLS))
    );
    self.skipWaiting();
});

self.addEventListener('activate', event => {
    event.waitUntil(
        caches.keys().then(keys =>
            Promise.all(
                keys
                    .filter(key => key !== CACHE_NAME)
                    .map(key => caches.delete(key))
            )
        )
    );
    self.clients.claim();
});

self.addEventListener('fetch', event => {
    if (event.request.method !== 'GET') return;

    if (
        event.request.url.includes(`${BASE_PATH}/health`) ||
        event.request.url.includes(`${BASE_PATH}/Report_Problem`) ||
        event.request.url.includes(`${BASE_PATH}/AdminLogin`)
    ) {
        event.respondWith(fetch(event.request));
        return;
    }

    event.respondWith(
        fetch(event.request)
            .then(networkResponse => {
                if (
                    networkResponse &&
                    networkResponse.status === 200 &&
                    networkResponse.type === 'basic'
                ) {
                    const responseClone = networkResponse.clone();
                    caches.open(CACHE_NAME).then(cache => {
                        cache.put(event.request, responseClone);
                    });
                }
                return networkResponse;
            })
            .catch(() => {
                if (event.request.destination === 'image') {
                    return caches.match(`${BASE_PATH}/icons/logo-192.png`);
                }
                return caches.match(`${BASE_PATH}/offline.html`);
            })
    );
});