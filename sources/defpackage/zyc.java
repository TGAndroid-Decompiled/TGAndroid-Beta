package defpackage;

import java.math.RoundingMode;
public final class zyc implements azc {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final p84 a;
    public final o4c b;
    public final qq9 c;
    public final int d;
    public final byte[] e;
    public final b08 f;
    public final int g;
    public final ip4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public zyc(p84 p84Var, o4c o4cVar, qq9 qq9Var) {
        int i;
        this.a = p84Var;
        this.b = o4cVar;
        this.c = qq9Var;
        int i2 = qq9Var.b;
        int max = Math.max(1, i2 / 10);
        this.g = max;
        b08 b08Var = new b08((byte[]) qq9Var.f);
        b08Var.t();
        int t = b08Var.t();
        this.d = t;
        int i3 = qq9Var.a;
        int i4 = qq9Var.c;
        int i5 = (((i4 - (i3 << 2)) << 3) / (qq9Var.d * i3)) + 1;
        if (t == i5) {
            int g = xec.g(max, t);
            this.e = new byte[g * i4];
            this.f = new b08((t << 1) * i3 * g);
            int i6 = ((i4 * i2) << 3) / t;
            hp4 hp4Var = new hp4();
            hp4Var.s = lh7.n("audio/raw");
            hp4Var.i = i6;
            hp4Var.j = i6;
            hp4Var.t = (max << 1) * i3;
            hp4Var.M = i3;
            int i7 = qq9Var.e;
            if (i7 == 0) {
                i = -1;
            } else {
                i = i7 << 2;
            }
            hp4Var.N = i;
            hp4Var.O = i2;
            hp4Var.P = 2;
            this.h = new ip4(hp4Var);
            return;
        }
        throw e08.a("Expected frames per block: " + i5 + "; got: " + t, null);
    }

    @Override
    public final boolean a(defpackage.lb3 r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zyc.a(lb3, long):boolean");
    }

    @Override
    public final void b(long j) {
        this.i = 0;
        this.j = j;
        this.k = 0;
        this.l = 0L;
    }

    @Override
    public final void c(int i, long j) {
        ezc ezcVar = new ezc(this.c, this.d, i, j);
        this.a.m0(ezcVar);
        ip4 ip4Var = this.h;
        o4c o4cVar = this.b;
        o4cVar.g(ip4Var);
        o4cVar.d(ezcVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        qq9 qq9Var = this.c;
        long j3 = qq9Var.b;
        String str = xec.a;
        long b0 = j + xec.b0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * qq9Var.a;
        this.b.a(b0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
