package org.telegram.messenger;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
public class WearAuthListenerService extends Service implements sj1 {
    public static final int r = 0;
    public ComponentName a;
    public hvf b;
    public cyd c;
    public Intent d;
    public Looper e;
    public boolean h;
    public final Object f = new Object();
    public final s4e n = new s4e(new npd(this));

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
        this.b = new hvf(this, looper);
        Intent intent = new Intent("com.google.android.gms.wearable.BIND_LISTENER");
        this.d = intent;
        intent.setComponent(this.a);
        this.c = new cyd(this);
    }

    @Override
    public final void onDestroy() {
        if (Log.isLoggable("WearableLS", 3)) {
            Log.d("WearableLS", "onDestroy: ".concat(String.valueOf(this.a)));
        }
        synchronized (this.f) {
            this.h = true;
            hvf hvfVar = this.b;
            if (hvfVar != null) {
                hvfVar.getLooper().quit();
                hvfVar.a("quit");
            } else {
                throw new IllegalStateException("onDestroy: mServiceHandler not set, did you override onCreate() but forget to call super.onCreate()? component=".concat(String.valueOf(this.a)));
            }
        }
        super.onDestroy();
    }

    @Override
    public final void a(f7e f7eVar) {
    }

    @Override
    public final void b(f7e f7eVar) {
    }

    @Override
    public final void c(f7e f7eVar) {
    }

    @Override
    public final void d(f7e f7eVar) {
    }
}
