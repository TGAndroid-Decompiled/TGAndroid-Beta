package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
public final class w1g {
    public static final Object g = new Object();
    public static w1g h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile rq9 c;
    public final qb5 d;
    public final short e;
    public final int f;

    public w1g(Context context, Looper looper) {
        txf txfVar = new txf(this, (byte) 1);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, txfVar);
        Looper.getMainLooper();
        this.c = handler;
        this.d = qb5.y();
        this.e = (short) 5000;
        this.f = 300000;
    }

    public static HandlerThread a() {
        synchronized (g) {
            HandlerThread handlerThread = i;
            if (handlerThread != null) {
                return handlerThread;
            }
            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
            i = handlerThread2;
            handlerThread2.start();
            return i;
        }
    }

    public final vx2 b(kvf kvfVar, eme emeVar, String str) {
        vx2 vx2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            vxf vxfVar = (vxf) hashMap.get(kvfVar);
            if (vxfVar == null) {
                vxfVar = new vxf(this, kvfVar);
                vxfVar.a.put(emeVar, emeVar);
                vx2Var = vxfVar.a(str);
                hashMap.put(kvfVar, vxfVar);
            } else {
                this.c.removeMessages(0, kvfVar);
                if (!vxfVar.a.containsKey(emeVar)) {
                    vxfVar.a.put(emeVar, emeVar);
                    byte b = vxfVar.b;
                    if (b != 1) {
                        if (b == 2) {
                            vx2Var = vxfVar.a(str);
                        }
                    } else {
                        emeVar.onServiceConnected(vxfVar.f, vxfVar.d);
                    }
                    vx2Var = null;
                } else {
                    String kvfVar2 = kvfVar.toString();
                    StringBuilder sb = new StringBuilder(kvfVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(kvfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            if (vxfVar.c) {
                return vx2.f;
            }
            if (vx2Var == null) {
                vx2Var = new vx2(-1, null, null);
            }
            return vx2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        kvf kvfVar = new kvf(str, str2, z);
        zkf.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            vxf vxfVar = (vxf) hashMap.get(kvfVar);
            if (vxfVar != null) {
                if (vxfVar.a.containsKey(serviceConnection)) {
                    vxfVar.a.remove(serviceConnection);
                    if (vxfVar.a.isEmpty()) {
                        this.c.sendMessageDelayed(this.c.obtainMessage(0, kvfVar), this.e);
                    }
                } else {
                    String kvfVar2 = kvfVar.toString();
                    StringBuilder sb = new StringBuilder(kvfVar2.length() + 76);
                    sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb.append(kvfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                String kvfVar3 = kvfVar.toString();
                StringBuilder sb2 = new StringBuilder(kvfVar3.length() + 50);
                sb2.append("Nonexistent connection status for service config: ");
                sb2.append(kvfVar3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
