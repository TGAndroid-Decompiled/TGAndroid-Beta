package defpackage;

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;
public final class wj5 implements v5c {
    public static final np4 f;
    public static final np4 g;
    public final v5c a;
    public final np4 b;
    public np4 c;
    public byte[] d;
    public int e;

    static {
        mp4 mp4Var = new mp4();
        mp4Var.s = oi7.n("application/id3");
        f = new np4(mp4Var);
        mp4 mp4Var2 = new mp4();
        mp4Var2.s = oi7.n("application/x-emsg");
        g = new np4(mp4Var2);
    }

    public wj5(v5c v5cVar, int i) {
        this.a = v5cVar;
        if (i != 1) {
            if (i == 3) {
                this.b = g;
            } else {
                wd6.i(jl9.j(i, "Unknown metadataType: "));
                throw null;
            }
        } else {
            this.b = f;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, u5c u5cVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        i18 i18Var = new i18(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        np4 np4Var = this.b;
        String str2 = np4Var.t;
        String str3 = np4Var.t;
        if (!Objects.equals(str, str2)) {
            if ("application/x-emsg".equals(this.c.t)) {
                q54 c = qr.c(i18Var);
                np4 a = c.a();
                if (a != null && Objects.equals(str3, a.t)) {
                    byte[] c2 = c.c();
                    c2.getClass();
                    i18Var = new i18(c2);
                } else {
                    np4 a2 = c.a();
                    xjd.f("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + a2);
                    return;
                }
            } else {
                xjd.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
        }
        int a3 = i18Var.a();
        v5c v5cVar = this.a;
        v5cVar.e(a3, i18Var);
        v5cVar.a(j, i, a3, 0, u5cVar);
    }

    @Override
    public final void b(i18 i18Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        i18Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override
    public final int c(l73 l73Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = l73Var.read(bArr, this.e, i);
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
    public final void e(int i, i18 i18Var) {
        irb.b(this, i18Var, i);
    }

    @Override
    public final int f(l73 l73Var, int i, boolean z) {
        return c(l73Var, i, z);
    }

    @Override
    public final void g(np4 np4Var) {
        this.c = np4Var;
        this.a.g(this.b);
    }

    @Override
    public final void d(long j) {
    }
}
