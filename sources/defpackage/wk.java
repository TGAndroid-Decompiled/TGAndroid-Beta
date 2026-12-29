package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
public final class wk implements xb4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final byte[] a;
    public final int b;
    public final fs3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int i;
    public int j;
    public long k;
    public zb4 l;
    public e0f m;
    public e0f n;
    public b9a o;
    public boolean p;
    public long q;
    public boolean r;

    static {
        String str = lbf.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public wk(int i) {
        this.b = (i & 2) != 0 ? i | 1 : i;
        this.a = new byte[1];
        this.i = -1;
        fs3 fs3Var = new fs3();
        this.c = fs3Var;
        this.n = fs3Var;
    }

    @Override
    public final int b(defpackage.yb4 r28, defpackage.p31 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wk.b(yb4, p31):int");
    }

    @Override
    public final boolean c(yb4 yb4Var) {
        return h((td3) yb4Var);
    }

    @Override
    public final void d(long j, long j2) {
        long H;
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        b9a b9aVar = this.o;
        if (b9aVar instanceof dw5) {
            dw5 dw5Var = (dw5) b9aVar;
            ne neVar = dw5Var.b;
            if (neVar.b == 0) {
                H = -9223372036854775807L;
            } else {
                H = neVar.H(lbf.c(dw5Var.a, j));
            }
            this.k = H;
            if (Math.abs(this.q - H) < 20000) {
                return;
            }
            this.p = true;
            this.n = this.c;
        } else if (j != 0 && (b9aVar instanceof iv2)) {
            iv2 iv2Var = (iv2) b9aVar;
            this.k = ((Math.max(0L, j - iv2Var.b) << 3) * 1000000) / iv2Var.e;
        } else {
            this.k = 0L;
        }
    }

    @Override
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final void f(zb4 zb4Var) {
        this.l = zb4Var;
        e0f Z0 = zb4Var.Z0(0, 1);
        this.m = Z0;
        this.n = Z0;
        zb4Var.z0();
    }

    public final int g(td3 td3Var) {
        String str;
        boolean z;
        td3Var.f = 0;
        byte[] bArr = this.a;
        td3Var.i(bArr, 0, 1, false);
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
            throw u88.a(sb.toString(), null);
        }
        throw u88.a("Invalid padding bits for frame header " + ((int) b), null);
    }

    public final boolean h(td3 td3Var) {
        td3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        td3Var.i(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            td3Var.h(bArr.length, false);
            return true;
        }
        td3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        td3Var.i(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        td3Var.h(bArr3.length, false);
        return true;
    }

    @Override
    public final xb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
