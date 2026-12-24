package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
public final class vxf implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final kvf e;
    public ComponentName f;
    public final w1g h;

    public vxf(w1g w1gVar, kvf kvfVar) {
        this.h = w1gVar;
        this.e = kvfVar;
    }

    public final vx2 a(String str) {
        try {
            Intent a = uzd.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(y9e.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                w1g w1gVar = this.h;
                qb5 qb5Var = w1gVar.d;
                Context context = w1gVar.b;
                kvf kvfVar = this.e;
                boolean G = qb5Var.G(context, str, a, this, 4225);
                this.c = G;
                if (G) {
                    w1gVar.c.sendMessageDelayed(w1gVar.c.obtainMessage(1, kvfVar), w1gVar.f);
                    return vx2.f;
                }
                this.b = (byte) 2;
                try {
                    w1gVar.d.F(w1gVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new vx2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (jzd e) {
            return e.a;
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        w1g w1gVar = this.h;
        synchronized (w1gVar.a) {
            w1gVar.c.removeMessages(1, this.e);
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
        w1g w1gVar = this.h;
        synchronized (w1gVar.a) {
            w1gVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
