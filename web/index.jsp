<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%> 
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Welcome</title>

    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">
    <link rel="manifest" href="${pageContext.request.contextPath}/manifest.json">

    <meta name="theme-color" content="#004B87">
    <meta name="msapplication-TileColor" content="#004B87">

    <!-- ✅ FIXED -->
    <meta name="msapplication-TileImage" content="${pageContext.request.contextPath}/icons/logo-144.png">
    <link rel="apple-touch-icon" href="${pageContext.request.contextPath}/icons/logo-180.png">

    <style>
        body { 
            font-family:'Poppins',sans-serif;
            margin:0;
            padding:0;
            background:#f8f9fa;
            color:#004B87;
            text-align:center;
        }
        .header { background:#e6f0f7; padding:20px; }
        .header h1 { margin:0; font-size:28px; font-weight:700; }
        .container { margin-top:50px; }
        .welcome-box { 
            background:#fff;
            padding:30px;
            border-radius:12px;
            box-shadow:0 4px 8px rgba(0,0,0,0.1);
            display:inline-block;
        }
        .btn {
            display:inline-block;
            text-decoration:none;
            padding:12px 20px;
            margin:10px;
            border-radius:8px;
            background-color:#004B87; 
            color:white;
            font-weight:600;
        }
        .btn:hover { background-color:#00335f; }
        #installBtn {
            margin-top:20px;
            padding:12px 20px;
            background:#004B87;
            color:white;
            border-radius:8px; 
            font-weight:600;
            border:none;
            cursor:pointer; 
            display:none;
        }
        .footer { margin-top:50px; padding:15px; background:#e6f0f7; }
        #statusBar {
            background:#ffc107;
            color:#000;
            padding:10px;
            display:none;
            font-weight:600;
        }
    </style>

    <script>
        let deferredPrompt;

        if ('serviceWorker' in navigator) {
            window.addEventListener('load', () => {
                navigator.serviceWorker.register('${pageContext.request.contextPath}/service-worker.js')
                    .then(reg => {
                        console.log('SW registered');
                        reg.update();
                    })
                    .catch(err => console.log('SW failed:', err));
            });
        }

        window.addEventListener('beforeinstallprompt', (e) => {
            e.preventDefault();
            deferredPrompt = e;
            document.getElementById("installBtn").style.display = "inline-block";
        });

        function installApp() {
            if (deferredPrompt) {
                deferredPrompt.prompt();
                deferredPrompt.userChoice.then(() => { deferredPrompt = null; });
            } else {
                alert("Install not available. Please use browser menu → Install app.");
            }
        }

        function checkServer() {
            fetch("${pageContext.request.contextPath}/health")
                .then(res => {
                    if (!res.ok) throw new Error();
                    document.getElementById("statusBar").style.display = "none";
                })
                .catch(() => {
                    document.getElementById("statusBar").style.display = "block";
                });
        }

        setInterval(checkServer, 5000);
        window.onload = checkServer;
    </script>
</head>

<body>

    <img src="${pageContext.request.contextPath}/1.jpeg" alt="TUT Logo" width="120"/>

    <div class="header">
        <h1>TUT Computer Problem Reporting</h1>
    </div>

    <button id="installBtn" onclick="installApp()">Install App</button>

    <div class="container home-page">
        <div class="welcome-box">
            <h2>Welcome!</h2>
            <p>Please select an option below to continue:</p>
            <div class="button-group">

                <a href="${pageContext.request.contextPath}/AdminLogin.jsp" class="btn">
                    IT Technician
                </a>

                <a href="${pageContext.request.contextPath}/Report_Problem.jsp" class="btn">
                    Staff Reporting a Computer Problem
                </a>

                <a href="${pageContext.request.contextPath}/Check_Problem.jsp" class="btn">
                    Check Reported Problem
                </a>

            </div>
        </div>
    </div>

    <div class="footer">
        &copy; 2025 TUT Computer Problem Reporting
    </div>

</body>
</html>