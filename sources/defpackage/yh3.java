package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class yh3 {
    public static final zq9 r;
    public final vcc a;
    public final tcc b;
    public final xh0 c;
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
    public final f16 o;
    public final ConcurrentHashMap p;
    public long q;

    static {
        bw4 bw4Var = b16.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        ljf.a(6, objArr);
        r = b16.o(6, objArr);
    }

    public yh3(xh0 xh0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new vcc();
        this.b = new tcc();
        this.c = xh0Var;
        this.d = ayc.X(i);
        this.e = ayc.X(i2);
        this.f = ayc.X(i3);
        this.g = ayc.X(i4);
        this.h = ayc.X(i5);
        this.i = ayc.X(i6);
        this.j = ayc.X(i7);
        this.k = ayc.X(i8);
        this.l = -1;
        this.m = z;
        this.n = ayc.X(0L);
        this.p = new ConcurrentHashMap();
        this.o = f16.b(map);
        this.q = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        alf.i(z, "%s cannot be less than %s", str, str2);
    }

    public final int b(jx8 jx8Var) {
        int i;
        xh3 xh3Var = (xh3) this.p.get(jx8Var);
        xh3Var.getClass();
        synchronized (xh3Var) {
            i = xh3Var.d;
        }
        this.c.getClass();
        return i << 16;
    }

    public final boolean c(defpackage.nn6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh3.c(nn6):boolean");
    }

    public final void d() {
        boolean isEmpty = this.p.isEmpty();
        xh0 xh0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (xh0Var) {
                xh0Var.C(0);
            }
            return;
        }
        for (xh3 xh3Var : this.p.values()) {
            i += xh3Var.c;
        }
        xh0Var.C(i);
    }
}
