package org.telegram.messenger;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
public class WearAuthListenerService extends Service implements ui1 {
    public static final int r = 0;
    public ComponentName a;
    public usf b;
    public ovd c;
    public Intent d;
    public Looper e;
    public boolean h;
    public final Object f = new Object();
    public final e2e n = new e2e(new ymd(this));

    @Override
    public final android.os.IBinder onBind(android.content.Intent r4) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.WearAuthListenerService.onBind(android.content.Intent):android.os.IBinder");
    }

    @Override
    public final void onCreate() {
        super.onCreate();
        this.a = new ComponentName(this, getClass().getName());
        if (Log.isLoggable("WearableLS", 3)) {
            Log.d("WearableLS", "onCreate: ".concat(String.valueOf(this.a)));
        }
        Looper looper = this.e;
        if (looper == null) {
            HandlerThread handlerThread = new HandlerThread("WearableListenerService");
            handlerThread.start();
            looper = handlerThread.getLooper();
            this.e = looper;
        }
        this.b = new usf(this, looper);
        Intent intent = new Intent("com.google.android.gms.wearable.BIND_LISTENER");
        this.d = intent;
        intent.setComponent(this.a);
        this.c = new ovd(this);
    }

    @Override
    public final void onDestroy() {
        if (Log.isLoggable("WearableLS", 3)) {
            Log.d("WearableLS", "onDestroy: ".concat(String.valueOf(this.a)));
        }
        synchronized (this.f) {
            this.h = true;
            usf usfVar = this.b;
            if (usfVar != null) {
                usfVar.getLooper().quit();
                usfVar.a("quit");
            } else {
                throw new IllegalStateException("onDestroy: mServiceHandler not set, did you override onCreate() but forget to call super.onCreate()? component=".concat(String.valueOf(this.a)));
            }
        }
        super.onDestroy();
    }

    @Override
    public final void a(q4e q4eVar) {
    }

    @Override
    public final void b(q4e q4eVar) {
    }

    @Override
    public final void c(q4e q4eVar) {
    }

    @Override
    public final void d(q4e q4eVar) {
    }
}
