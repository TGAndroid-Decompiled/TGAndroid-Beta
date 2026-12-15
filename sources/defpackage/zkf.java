package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
public final class zkf implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final pif e;
    public ComponentName f;
    public final bpf h;

    public zkf(bpf bpfVar, pif pifVar) {
        this.h = bpfVar;
        this.e = pifVar;
    }

    public final mv2 a(String str) {
        try {
            Intent a = umd.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(axd.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                bpf bpfVar = this.h;
                pv2 pv2Var = bpfVar.d;
                Context context = bpfVar.b;
                pif pifVar = this.e;
                boolean Y = pv2Var.Y(context, str, a, this, 4225);
                this.c = Y;
                if (Y) {
                    bpfVar.c.sendMessageDelayed(bpfVar.c.obtainMessage(1, pifVar), bpfVar.f);
                    return mv2.f;
                }
                this.b = (byte) 2;
                try {
                    bpfVar.d.X(bpfVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new mv2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (jmd e) {
            return e.a;
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        bpf bpfVar = this.h;
        synchronized (bpfVar.a) {
            bpfVar.c.removeMessages(1, this.e);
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
        bpf bpfVar = this.h;
        synchronized (bpfVar.a) {
            bpfVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
