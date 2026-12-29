package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class we3 {
    public static final gj9 r;
    public final cqe a;
    public final aqe b;
    public final bh0 c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final int l;
    public final boolean m;
    public final long n;
    public final jv5 o;
    public final ConcurrentHashMap p;
    public long q;

    static {
        yr4 yr4Var = fv5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        fxh.a(6, objArr);
        r = fv5.o(6, objArr);
    }

    public we3(bh0 bh0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
        a(i5, 0, "bufferForPlaybackMs", "0");
        a(i6, 0, "bufferForPlaybackForLocalPlaybackMs", "0");
        a(i7, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(i8, 0, "bufferForPlaybackAfterRebufferForLocalPlaybackMs", "0");
        a(i, i5, "minBufferMs", "bufferForPlaybackMs");
        a(i2, i6, "minBufferForLocalPlaybackMs", "bufferForPlaybackForLocalPlaybackMs");
        a(i, i7, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(i2, i8, "minBufferForLocalPlaybackMs", "bufferForPlaybackAfterRebufferForLocalPlaybackMs");
        a(i3, i, "maxBufferMs", "minBufferMs");
        a(i4, i2, "maxBufferForLocalPlaybackMs", "minBufferForLocalPlaybackMs");
        a(0, 0, "backBufferDurationMs", "0");
        this.a = new cqe();
        this.b = new aqe();
        this.c = bh0Var;
        this.d = lbf.X(i);
        this.e = lbf.X(i2);
        this.f = lbf.X(i3);
        this.g = lbf.X(i4);
        this.h = lbf.X(i5);
        this.i = lbf.X(i6);
        this.j = lbf.X(i7);
        this.k = lbf.X(i8);
        this.l = -1;
        this.m = z;
        this.n = lbf.X(0L);
        this.p = new ConcurrentHashMap();
        this.o = jv5.b(map);
        this.q = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        wyh.i(z, "%s cannot be less than %s", str, str2);
    }

    public final int b(mq8 mq8Var) {
        int i;
        ve3 ve3Var = (ve3) this.p.get(mq8Var);
        ve3Var.getClass();
        synchronized (ve3Var) {
            i = ve3Var.d;
        }
        this.c.getClass();
        return i << 16;
    }

    public final boolean c(defpackage.eh6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we3.c(eh6):boolean");
    }

    public final void d() {
        boolean isEmpty = this.p.isEmpty();
        bh0 bh0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (bh0Var) {
                bh0Var.C(0);
            }
            return;
        }
        for (ve3 ve3Var : this.p.values()) {
            i += ve3Var.c;
        }
        bh0Var.C(i);
    }
}
