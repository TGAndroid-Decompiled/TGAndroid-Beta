package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
public final class yj implements fa4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final rq3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public ha4 l;
    public v7c m;
    public v7c n;
    public k4a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = hic.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public yj(int i) {
        this.b = i;
        rq3 rq3Var = new rq3();
        this.c = rq3Var;
        this.n = rq3Var;
    }

    @Override
    public final int b(defpackage.ga4 r28, defpackage.u21 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj.b(ga4, u21):int");
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        return h((cd3) ga4Var);
    }

    @Override
    public final void d(long j, long j2) {
        long i0;
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        k4a k4aVar = this.o;
        if (k4aVar instanceof gt5) {
            gt5 gt5Var = (gt5) k4aVar;
            md mdVar = gt5Var.b;
            if (mdVar.b == 0) {
                i0 = -9223372036854775807L;
            } else {
                i0 = mdVar.i0(hic.c(gt5Var.a, j));
            }
            this.k = i0;
            if (Math.abs(this.q - i0) < 20000) {
                return;
            }
            this.p = true;
            this.n = this.c;
        } else if (j != 0 && (k4aVar instanceof gv2)) {
            gv2 gv2Var = (gv2) k4aVar;
            this.k = ((Math.max(0L, j - gv2Var.b) << 3) * 1000000) / gv2Var.e;
        } else {
            this.k = 0L;
        }
    }

    @Override
    public final List e() {
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override
    public final void f(ha4 ha4Var) {
        this.l = ha4Var;
        v7c e0 = ha4Var.e0(0, 1);
        this.m = e0;
        this.n = e0;
        ha4Var.B();
    }

    public final int g(cd3 cd3Var) {
        String str;
        boolean z;
        cd3Var.f = 0;
        byte[] bArr = this.a;
        cd3Var.d(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) <= 0) {
            int i = (b >> 3) & 15;
            if (i >= 0 && i <= 15 && (!(z = this.d) ? i < 12 || i > 14 : i < 10 || i > 13)) {
                if (z) {
                    return t[i];
                }
                return s[i];
            }
            StringBuilder sb = new StringBuilder("Illegal AMR ");
            if (this.d) {
                str = "WB";
            } else {
                str = "NB";
            }
            sb.append(str);
            sb.append(" frame type ");
            sb.append(i);
            throw g38.a(sb.toString(), null);
        }
        throw g38.a("Invalid padding bits for frame header " + ((int) b), null);
    }

    public final boolean h(cd3 cd3Var) {
        cd3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        cd3Var.d(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            cd3Var.l(bArr.length, false);
            return true;
        }
        cd3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        cd3Var.d(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        cd3Var.l(bArr3.length, false);
        return true;
    }

    @Override
    public final fa4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
