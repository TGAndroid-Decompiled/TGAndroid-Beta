package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
public final class xmf {
    public static final Object g = new Object();
    public static xmf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile vg9 c;
    public final a55 d;
    public final short e;
    public final int f;

    public xmf(Context context, Looper looper) {
        tif tifVar = new tif(this, (byte) 1);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, tifVar);
        Looper.getMainLooper();
        this.c = handler;
        this.d = a55.F();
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

    public final av2 b(lgf lgfVar, c7e c7eVar, String str) {
        av2 av2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            vif vifVar = (vif) hashMap.get(lgfVar);
            if (vifVar == null) {
                vifVar = new vif(this, lgfVar);
                vifVar.a.put(c7eVar, c7eVar);
                av2Var = vifVar.a(str);
                hashMap.put(lgfVar, vifVar);
            } else {
                this.c.removeMessages(0, lgfVar);
                if (!vifVar.a.containsKey(c7eVar)) {
                    vifVar.a.put(c7eVar, c7eVar);
                    byte b = vifVar.b;
                    if (b != 1) {
                        if (b == 2) {
                            av2Var = vifVar.a(str);
                        }
                    } else {
                        c7eVar.onServiceConnected(vifVar.f, vifVar.d);
                    }
                    av2Var = null;
                } else {
                    String lgfVar2 = lgfVar.toString();
                    StringBuilder sb = new StringBuilder(lgfVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(lgfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            if (vifVar.c) {
                return av2.f;
            }
            if (av2Var == null) {
                av2Var = new av2(-1, null, null);
            }
            return av2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        lgf lgfVar = new lgf(str, str2, z);
        f5f.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            vif vifVar = (vif) hashMap.get(lgfVar);
            if (vifVar != null) {
                if (vifVar.a.containsKey(serviceConnection)) {
                    vifVar.a.remove(serviceConnection);
                    if (vifVar.a.isEmpty()) {
                        this.c.sendMessageDelayed(this.c.obtainMessage(0, lgfVar), this.e);
                    }
                } else {
                    String lgfVar2 = lgfVar.toString();
                    StringBuilder sb = new StringBuilder(lgfVar2.length() + 76);
                    sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb.append(lgfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                String lgfVar3 = lgfVar.toString();
                StringBuilder sb2 = new StringBuilder(lgfVar3.length() + 50);
                sb2.append("Nonexistent connection status for service config: ");
                sb2.append(lgfVar3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
