package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class we3 {
    public static final gk9 q;
    public final x4c a;
    public final v4c b;
    public final lg0 c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final boolean l;
    public final long m;
    public final pv5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        jv5 jv5Var = lv5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        j9f.a(6, objArr);
        q = lv5.o(6, objArr);
    }

    public we3(lg0 lg0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new x4c();
        this.b = new v4c();
        this.c = lg0Var;
        this.d = spc.T(i);
        this.e = spc.T(i2);
        this.f = spc.T(i3);
        this.g = spc.T(i4);
        this.h = spc.T(i5);
        this.i = spc.T(i6);
        this.j = spc.T(i7);
        this.k = spc.T(i8);
        this.l = z;
        this.m = spc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = pv5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        vaf.i(z, "%s cannot be less than %s", str, str2);
    }

    public final int b(vq8 vq8Var) {
        int i;
        ve3 ve3Var = (ve3) this.o.get(vq8Var);
        ve3Var.getClass();
        synchronized (ve3Var) {
            i = ve3Var.d;
        }
        return i << 16;
    }

    public final boolean c(defpackage.mh6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we3.c(mh6):boolean");
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        lg0 lg0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (lg0Var) {
                lg0Var.C(0);
            }
            return;
        }
        for (ve3 ve3Var : this.o.values()) {
            i += ve3Var.c;
        }
        lg0Var.C(i);
    }
}
