package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
public final class xkf implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final nif e;
    public ComponentName f;
    public final zof h;

    public xkf(zof zofVar, nif nifVar) {
        this.h = zofVar;
        this.e = nifVar;
    }

    public final mv2 a(String str) {
        try {
            Intent a = smd.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(ywd.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                zof zofVar = this.h;
                pv2 pv2Var = zofVar.d;
                Context context = zofVar.b;
                nif nifVar = this.e;
                boolean Y = pv2Var.Y(context, str, a, this, 4225);
                this.c = Y;
                if (Y) {
                    zofVar.c.sendMessageDelayed(zofVar.c.obtainMessage(1, nifVar), zofVar.f);
                    return mv2.f;
                }
                this.b = (byte) 2;
                try {
                    zofVar.d.X(zofVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new mv2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (hmd e) {
            return e.a;
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zof zofVar = this.h;
        synchronized (zofVar.a) {
            zofVar.c.removeMessages(1, this.e);
            this.d = iBinder;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceConnected(componentName, iBinder);
            }
            this.b = (byte) 1;
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        zof zofVar = this.h;
        synchronized (zofVar.a) {
            zofVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
