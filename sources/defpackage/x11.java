package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
public final class x11 implements d11 {
    public final HandlerThread a;
    public final Handler b;
    public final a21 c;
    public final o11 d;
    public final NativeInstance e;
    public final w11 f;
    public final Object g = new Object();
    public boolean h;
    public final v11 i;

    public x11(int i, h4c h4cVar, int i2, NativeInstance nativeInstance, w11 w11Var) {
        this.e = nativeInstance;
        this.f = w11Var;
        HandlerThread handlerThread = new HandlerThread("BroadcastListener");
        this.a = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.b = handler;
        this.c = new a21(i, h4cVar, i2, false, new k60(handler, (byte) 0), null);
        this.d = new o11(this, true);
        this.i = new v11(nativeInstance);
    }

    @Override
    public final void a(String str) {
        if (y21.a) {
            tg4.b("[BroadcastListener] ".concat(str));
        }
    }

    @Override
    public final void c(k11 k11Var) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            int i = k11Var.d;
            if (i > 0 && !this.e.deliverListenerAudio(k11Var.a, k11Var.c, i)) {
                a("segment " + k11Var.a + " was not queued");
            }
            ArrayList arrayList = k11Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                n11 n11Var = (n11) obj;
                if (!this.i.a(k11Var.a, n11Var)) {
                    this.e.deliverListenerVideo(k11Var.a, n11Var.d, n11Var.e);
                }
            }
        }
    }

    @Override
    public final void e(u01 u01Var) {
        this.c.b(u01Var);
    }

    @Override
    public final void f() {
        boolean z;
        w11 w11Var = this.f;
        synchronized (this.g) {
            z = this.h;
        }
        if (!z) {
            w11Var.onRejoinRequested();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            this.e.playListenerAudio(j, j2 * 1000, i);
            this.i.d(j, i, j2);
        }
    }

    @Override
    public final long h() {
        return System.nanoTime() / 1000000;
    }

    @Override
    public final oi i(h11 h11Var, g11 g11Var) {
        return this.c.a(h11Var, new n(h11Var, g11Var, (byte) 28));
    }

    @Override
    public final c11 j(Runnable runnable, long j) {
        j20 j20Var = new j20(this, runnable, (byte) 29);
        this.b.postDelayed(j20Var, Math.max(0L, j));
        return new n(this, j20Var, (byte) 27);
    }

    public final void k() {
        synchronized (this.g) {
            this.h = true;
        }
        v11 v11Var = this.i;
        v11Var.f = true;
        ArrayList arrayList = new ArrayList(v11Var.b.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            v11Var.e((String) obj);
        }
        v11Var.e.clear();
        this.b.post(new nt0(this, (byte) 12));
    }

    @Override
    public final void b(float f) {
    }

    @Override
    public final void d(long j) {
    }
}
