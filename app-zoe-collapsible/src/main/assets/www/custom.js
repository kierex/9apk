function closeApp() {
    if (window.Android && window.Android.exitApp) {
        window.Android.exitApp();
    } else if (navigator.app && navigator.app.exitApp) {
        navigator.app.exitApp();
    } else {
        window.close();
    }
}
