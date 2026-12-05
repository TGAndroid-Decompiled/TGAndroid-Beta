package defpackage;

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;
public final class wl5 implements j9c {
    public static final mr4 f;
    public static final mr4 g;
    public final j9c a;
    public final mr4 b;
    public mr4 c;
    public byte[] d;
    public int e;

    static {
        lr4 lr4Var = new lr4();
        lr4Var.s = uk7.n("application/id3");
        f = new mr4(lr4Var);
        lr4 lr4Var2 = new lr4();
        lr4Var2.s = uk7.n("application/x-emsg");
        g = new mr4(lr4Var2);
    }

    public wl5(j9c j9cVar, int i) {
        this.a = j9cVar;
        if (i != 1) {
            if (i == 3) {
                this.b = g;
            } else {
                zf6.i(io9.j(i, "Unknown metadataType: "));
                throw null;
            }
        } else {
            this.b = f;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, i9c i9cVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        l48 l48Var = new l48(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        mr4 mr4Var = this.b;
        String str2 = mr4Var.t;
        String str3 = mr4Var.t;
        if (!Objects.equals(str, str2)) {
            if ("application/x-emsg".equals(this.c.t)) {
                g74 c = ds.c(l48Var);
                mr4 a = c.a();
                if (a != null && Objects.equals(str3, a.t)) {
                    byte[] c2 = c.c();
                    c2.getClass();
                    l48Var = new l48(c2);
                } else {
                    mr4 a2 = c.a();
                    qnd.f("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + a2);
                    return;
                }
            } else {
                qnd.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
        }
        int a3 = l48Var.a();
        j9c j9cVar = this.a;
        j9cVar.e(a3, l48Var);
        j9cVar.a(j, i, a3, 0, i9cVar);
    }

    @Override
    public final void b(l48 l48Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        l48Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override
    public final int c(y83 y83Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = y83Var.read(bArr, this.e, i);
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
    public final void e(int i, l48 l48Var) {
        wub.b(this, l48Var, i);
    }

    @Override
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override
    public final void g(mr4 mr4Var) {
        this.c = mr4Var;
        this.a.g(this.b);
    }

    @Override
    public final void d(long j) {
    }
}
