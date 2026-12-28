package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
public final class wk implements wb4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final byte[] a;
    public final int b;
    public final es3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int i;
    public int j;
    public long k;
    public yb4 l;
    public axe m;
    public axe n;
    public f7a o;
    public boolean p;
    public long q;
    public boolean r;

    static {
        String str = t7f.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public wk(int i) {
        this.b = (i & 2) != 0 ? i | 1 : i;
        this.a = new byte[1];
        this.i = -1;
        es3 es3Var = new es3();
        this.c = es3Var;
        this.n = es3Var;
    }

    @Override
    public final int b(defpackage.xb4 r28, defpackage.o31 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wk.b(xb4, o31):int");
    }

    @Override
    public final boolean c(xb4 xb4Var) {
        return h((sd3) xb4Var);
    }

    @Override
    public final void d(long j, long j2) {
        long H;
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        f7a f7aVar = this.o;
        if (f7aVar instanceof bw5) {
            bw5 bw5Var = (bw5) f7aVar;
            ne neVar = bw5Var.b;
            if (neVar.b == 0) {
                H = -9223372036854775807L;
            } else {
                H = neVar.H(t7f.c(bw5Var.a, j));
            }
            this.k = H;
            if (Math.abs(this.q - H) < 20000) {
                return;
            }
            this.p = true;
            this.n = this.c;
        } else if (j != 0 && (f7aVar instanceof hv2)) {
            hv2 hv2Var = (hv2) f7aVar;
            this.k = ((Math.max(0L, j - hv2Var.b) << 3) * 1000000) / hv2Var.e;
        } else {
            this.k = 0L;
        }
    }

    @Override
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override
    public final void f(yb4 yb4Var) {
        this.l = yb4Var;
        axe X0 = yb4Var.X0(0, 1);
        this.m = X0;
        this.n = X0;
        yb4Var.n0();
    }

    public final int g(sd3 sd3Var) {
        String str;
        boolean z;
        sd3Var.f = 0;
        byte[] bArr = this.a;
        sd3Var.i(bArr, 0, 1, false);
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
            throw c78.a(sb.toString(), null);
        }
        throw c78.a("Invalid padding bits for frame header " + ((int) b), null);
    }

    public final boolean h(sd3 sd3Var) {
        sd3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        sd3Var.i(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            sd3Var.h(bArr.length, false);
            return true;
        }
        sd3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        sd3Var.i(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        sd3Var.h(bArr3.length, false);
        return true;
    }

    @Override
    public final wb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
