package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
public final class xj implements ea4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final qq3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public ga4 l;
    public u7c m;
    public u7c n;
    public j4a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = gic.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public xj(int i) {
        this.b = i;
        qq3 qq3Var = new qq3();
        this.c = qq3Var;
        this.n = qq3Var;
    }

    @Override
    public final int b(defpackage.fa4 r28, defpackage.t21 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj.b(fa4, t21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        return h((bd3) fa4Var);
    }

    @Override
    public final void d(long j, long j2) {
        long i0;
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        j4a j4aVar = this.o;
        if (j4aVar instanceof et5) {
            et5 et5Var = (et5) j4aVar;
            ld ldVar = et5Var.b;
            if (ldVar.b == 0) {
                i0 = -9223372036854775807L;
            } else {
                i0 = ldVar.i0(gic.c(et5Var.a, j));
            }
            this.k = i0;
            if (Math.abs(this.q - i0) < 20000) {
                return;
            }
            this.p = true;
            this.n = this.c;
        } else if (j != 0 && (j4aVar instanceof fv2)) {
            fv2 fv2Var = (fv2) j4aVar;
            this.k = ((Math.max(0L, j - fv2Var.b) << 3) * 1000000) / fv2Var.e;
        } else {
            this.k = 0L;
        }
    }

    @Override
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.l = ga4Var;
        u7c e0 = ga4Var.e0(0, 1);
        this.m = e0;
        this.n = e0;
        ga4Var.B();
    }

    public final int g(bd3 bd3Var) {
        String str;
        boolean z;
        bd3Var.f = 0;
        byte[] bArr = this.a;
        bd3Var.d(bArr, 0, 1, false);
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
            throw f38.a(sb.toString(), null);
        }
        throw f38.a("Invalid padding bits for frame header " + ((int) b), null);
    }

    public final boolean h(bd3 bd3Var) {
        bd3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        bd3Var.d(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            bd3Var.l(bArr.length, false);
            return true;
        }
        bd3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        bd3Var.d(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        bd3Var.l(bArr3.length, false);
        return true;
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
