package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class wh3 {
    public static final zp9 r;
    public final kbc a;
    public final ibc b;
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
    public final b16 o;
    public final ConcurrentHashMap p;
    public long q;

    static {
        zv4 zv4Var = x06.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        fif.a(6, objArr);
        r = x06.o(6, objArr);
    }

    public wh3(xh0 xh0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new kbc();
        this.b = new ibc();
        this.c = xh0Var;
        this.d = swc.X(i);
        this.e = swc.X(i2);
        this.f = swc.X(i3);
        this.g = swc.X(i4);
        this.h = swc.X(i5);
        this.i = swc.X(i6);
        this.j = swc.X(i7);
        this.k = swc.X(i8);
        this.l = -1;
        this.m = z;
        this.n = swc.X(0L);
        this.p = new ConcurrentHashMap();
        this.o = b16.b(map);
        this.q = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        tjf.i(z, "%s cannot be less than %s", str, str2);
    }

    public final int b(jw8 jw8Var) {
        int i;
        vh3 vh3Var = (vh3) this.p.get(jw8Var);
        vh3Var.getClass();
        synchronized (vh3Var) {
            i = vh3Var.d;
        }
        this.c.getClass();
        return i << 16;
    }

    public final boolean c(defpackage.kn6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh3.c(kn6):boolean");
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
        for (vh3 vh3Var : this.p.values()) {
            i += vh3Var.c;
        }
        xh0Var.C(i);
    }
}
