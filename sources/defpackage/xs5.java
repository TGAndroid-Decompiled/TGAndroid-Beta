package defpackage;

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;
public final class xs5 implements rkc {
    public static final ew4 f;
    public static final ew4 g;
    public final rkc a;
    public final ew4 b;
    public ew4 c;
    public byte[] d;
    public int e;

    static {
        dw4 dw4Var = new dw4();
        dw4Var.s = ns7.n("application/id3");
        f = new ew4(dw4Var);
        dw4 dw4Var2 = new dw4();
        dw4Var2.s = ns7.n("application/x-emsg");
        g = new ew4(dw4Var2);
    }

    public xs5(rkc rkcVar, int i) {
        this.a = rkcVar;
        if (i != 1) {
            if (i == 3) {
                this.b = g;
            } else {
                nn6.k(le9.l(i, "Unknown metadataType: "));
                throw null;
            }
        } else {
            this.b = f;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, qkc qkcVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        jd8 jd8Var = new jd8(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        ew4 ew4Var = this.b;
        String str2 = ew4Var.t;
        String str3 = ew4Var.t;
        if (!Objects.equals(str, str2)) {
            if ("application/x-emsg".equals(this.c.t)) {
                ab4 c = rs.c(jd8Var);
                ew4 a = c.a();
                if (a != null && Objects.equals(str3, a.t)) {
                    byte[] c2 = c.c();
                    c2.getClass();
                    jd8Var = new jd8(c2);
                } else {
                    ew4 a2 = c.a();
                    v0e.g("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + a2);
                    return;
                }
            } else {
                v0e.g("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
        }
        int a3 = jd8Var.a();
        rkc rkcVar = this.a;
        rkcVar.e(a3, jd8Var);
        rkcVar.a(j, i, a3, 0, qkcVar);
    }

    @Override
    public final void b(jd8 jd8Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        jd8Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override
    public final int c(ab3 ab3Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = ab3Var.read(bArr, this.e, i);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        this.e += read;
        return read;
    }

    @Override
    public final void e(int i, jd8 jd8Var) {
        cyb.d(this, jd8Var, i);
    }

    @Override
    public final int f(ab3 ab3Var, int i, boolean z) {
        return c(ab3Var, i, z);
    }

    @Override
    public final void g(ew4 ew4Var) {
        this.c = ew4Var;
        this.a.g(this.b);
    }

    @Override
    public final void d(long j) {
    }
}
