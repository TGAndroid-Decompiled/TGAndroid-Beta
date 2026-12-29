package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
public final class y11 implements e11 {
    public final HandlerThread a;
    public final Handler b;
    public final b21 c;
    public final p11 d;
    public final NativeInstance e;
    public final x11 f;
    public final Object g = new Object();
    public boolean h;
    public final w11 i;

    public y11(int i, y6c y6cVar, int i2, NativeInstance nativeInstance, x11 x11Var) {
        this.e = nativeInstance;
        this.f = x11Var;
        HandlerThread handlerThread = new HandlerThread("BroadcastListener");
        this.a = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.b = handler;
        this.c = new b21(i, y6cVar, i2, false, new k60(handler, (byte) 0), null);
        this.d = new p11(this, true);
        this.i = new w11(nativeInstance);
    }

    @Override
    public final void a(String str) {
        if (z21.a) {
            ug4.b("[BroadcastListener] ".concat(str));
        }
    }

    @Override
    public final void c(l11 l11Var) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            int i = l11Var.d;
            if (i > 0 && !this.e.deliverListenerAudio(l11Var.a, l11Var.c, i)) {
                a("segment " + l11Var.a + " was not queued");
            }
            ArrayList arrayList = l11Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                o11 o11Var = (o11) obj;
                if (!this.i.a(l11Var.a, o11Var)) {
                    this.e.deliverListenerVideo(l11Var.a, o11Var.d, o11Var.e);
                }
            }
        }
    }

    @Override
    public final void e(v01 v01Var) {
        this.c.b(v01Var);
    }

    @Override
    public final void f() {
        boolean z;
        x11 x11Var = this.f;
        synchronized (this.g) {
            z = this.h;
        }
        if (!z) {
            x11Var.onRejoinRequested();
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
    public final oi i(i11 i11Var, h11 h11Var) {
        return this.c.a(i11Var, new n(i11Var, h11Var, (byte) 28));
    }

    @Override
    public final d11 j(Runnable runnable, long j) {
        j20 j20Var = new j20(this, runnable, (byte) 29);
        this.b.postDelayed(j20Var, Math.max(0L, j));
        return new n(this, j20Var, (byte) 27);
    }

    public final void k() {
        synchronized (this.g) {
            this.h = true;
        }
        w11 w11Var = this.i;
        w11Var.f = true;
        ArrayList arrayList = new ArrayList(w11Var.b.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            w11Var.e((String) obj);
        }
        w11Var.e.clear();
        this.b.post(new nt0(this, (byte) 12));
    }

    @Override
    public final void b(float f) {
    }

    @Override
    public final void d(long j) {
    }
}
