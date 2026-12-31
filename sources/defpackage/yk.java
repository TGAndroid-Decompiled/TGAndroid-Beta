package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
public final class yk implements w94 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final byte[] a;
    public final int b;
    public final pq3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int i;
    public int j;
    public long k;
    public y94 l;
    public m8f m;
    public m8f n;
    public a3a o;
    public boolean p;
    public long q;
    public boolean r;

    static {
        String str = pjf.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public yk(int i) {
        this.b = (i & 2) != 0 ? i | 1 : i;
        this.a = new byte[1];
        this.i = -1;
        pq3 pq3Var = new pq3();
        this.c = pq3Var;
        this.n = pq3Var;
    }

    @Override
    public final int b(defpackage.x94 r28, defpackage.d31 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk.b(x94, d31):int");
    }

    @Override
    public final boolean c(x94 x94Var) {
        return h((ec3) x94Var);
    }

    @Override
    public final void d(long j, long j2) {
        long G;
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        a3a a3aVar = this.o;
        if (a3aVar instanceof ts5) {
            ts5 ts5Var = (ts5) a3aVar;
            pe peVar = ts5Var.b;
            if (peVar.b == 0) {
                G = -9223372036854775807L;
            } else {
                G = peVar.G(pjf.c(ts5Var.a, j));
            }
            this.k = G;
            if (Math.abs(this.q - G) < 20000) {
                return;
            }
            this.p = true;
            this.n = this.c;
        } else if (j != 0 && (a3aVar instanceof tt2)) {
            tt2 tt2Var = (tt2) a3aVar;
            this.k = ((Math.max(0L, j - tt2Var.b) << 3) * 1000000) / tt2Var.e;
        } else {
            this.k = 0L;
        }
    }

    @Override
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override
    public final void f(y94 y94Var) {
        this.l = y94Var;
        m8f D1 = y94Var.D1(0, 1);
        this.m = D1;
        this.n = D1;
        y94Var.O0();
    }

    public final int g(ec3 ec3Var) {
        String str;
        boolean z;
        ec3Var.f = 0;
        byte[] bArr = this.a;
        ec3Var.f(bArr, 0, 1, false);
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
            throw k48.a(sb.toString(), null);
        }
        throw k48.a("Invalid padding bits for frame header " + ((int) b), null);
    }

    public final boolean h(ec3 ec3Var) {
        ec3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        ec3Var.f(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            ec3Var.j(bArr.length, false);
            return true;
        }
        ec3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        ec3Var.f(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        ec3Var.j(bArr3.length, false);
        return true;
    }

    @Override
    public final w94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
