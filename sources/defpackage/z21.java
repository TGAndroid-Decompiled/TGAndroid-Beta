package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
public final class z21 implements f21 {
    public final HandlerThread a;
    public final Handler b;
    public final c31 c;
    public final q21 d;
    public final NativeInstance e;
    public final y21 f;
    public final Object g = new Object();
    public boolean h;
    public final x21 i;

    public z21(int i, TLRPC.InputGroupCall inputGroupCall, int i2, NativeInstance nativeInstance, y21 y21Var) {
        this.e = nativeInstance;
        this.f = y21Var;
        HandlerThread handlerThread = new HandlerThread("BroadcastListener");
        this.a = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.b = handler;
        this.c = new c31(i, inputGroupCall, i2, false, new z60(handler, (byte) 0), null);
        this.d = new q21(this, true);
        this.i = new x21(nativeInstance);
    }

    @Override
    public final void a(String str) {
        if (a41.a) {
            mk4.b("[BroadcastListener] ".concat(str));
        }
    }

    @Override
    public final void c(m21 m21Var) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            int i = m21Var.d;
            if (i > 0 && !this.e.deliverListenerAudio(m21Var.a, m21Var.c, i)) {
                a("segment " + m21Var.a + " was not queued");
            }
            ArrayList arrayList = m21Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                p21 p21Var = (p21) obj;
                if (!this.i.a(m21Var.a, p21Var)) {
                    this.e.deliverListenerVideo(m21Var.a, p21Var.d, p21Var.e);
                }
            }
        }
    }

    @Override
    public final void e(w11 w11Var) {
        this.c.b(w11Var);
    }

    @Override
    public final void f() {
        boolean z;
        y21 y21Var = this.f;
        synchronized (this.g) {
            z = this.h;
        }
        if (!z) {
            y21Var.onRejoinRequested();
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
    public final qi i(j21 j21Var, i21 i21Var) {
        return this.c.a(j21Var, new n(j21Var, i21Var, (byte) 28));
    }

    @Override
    public final e21 j(Runnable runnable, long j) {
        y20 y20Var = new y20(this, runnable, (byte) 29);
        this.b.postDelayed(y20Var, Math.max(0L, j));
        return new n(this, y20Var, (byte) 27);
    }

    public final void k() {
        synchronized (this.g) {
            this.h = true;
        }
        x21 x21Var = this.i;
        x21Var.f = true;
        ArrayList arrayList = new ArrayList(x21Var.b.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            x21Var.e((String) obj);
        }
        x21Var.e.clear();
        this.b.post(new lu0(this, (byte) 12));
    }

    @Override
    public final void b(float f) {
    }

    @Override
    public final void d(long j) {
    }
}
