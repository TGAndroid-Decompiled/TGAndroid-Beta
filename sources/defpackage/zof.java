package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
public final class zof {
    public static final Object g = new Object();
    public static zof h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile ai9 c;
    public final pv2 d;
    public final short e;
    public final int f;

    public zof(Context context, Looper looper) {
        vkf vkfVar = new vkf(this, (byte) 1);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, vkfVar);
        Looper.getMainLooper();
        this.c = handler;
        this.d = pv2.R();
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

    public final mv2 b(nif nifVar, e9e e9eVar, String str) {
        mv2 mv2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            xkf xkfVar = (xkf) hashMap.get(nifVar);
            if (xkfVar == null) {
                xkfVar = new xkf(this, nifVar);
                xkfVar.a.put(e9eVar, e9eVar);
                mv2Var = xkfVar.a(str);
                hashMap.put(nifVar, xkfVar);
            } else {
                this.c.removeMessages(0, nifVar);
                if (!xkfVar.a.containsKey(e9eVar)) {
                    xkfVar.a.put(e9eVar, e9eVar);
                    byte b = xkfVar.b;
                    if (b != 1) {
                        if (b == 2) {
                            mv2Var = xkfVar.a(str);
                        }
                    } else {
                        e9eVar.onServiceConnected(xkfVar.f, xkfVar.d);
                    }
                    mv2Var = null;
                } else {
                    String nifVar2 = nifVar.toString();
                    StringBuilder sb = new StringBuilder(nifVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(nifVar2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            if (xkfVar.c) {
                return mv2.f;
            }
            if (mv2Var == null) {
                mv2Var = new mv2(-1, null, null);
            }
            return mv2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        nif nifVar = new nif(str, str2, z);
        j7f.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            xkf xkfVar = (xkf) hashMap.get(nifVar);
            if (xkfVar != null) {
                if (xkfVar.a.containsKey(serviceConnection)) {
                    xkfVar.a.remove(serviceConnection);
                    if (xkfVar.a.isEmpty()) {
                        this.c.sendMessageDelayed(this.c.obtainMessage(0, nifVar), this.e);
                    }
                } else {
                    String nifVar2 = nifVar.toString();
                    StringBuilder sb = new StringBuilder(nifVar2.length() + 76);
                    sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb.append(nifVar2);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                String nifVar3 = nifVar.toString();
                StringBuilder sb2 = new StringBuilder(nifVar3.length() + 50);
                sb2.append("Nonexistent connection status for service config: ");
                sb2.append(nifVar3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
