package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
public final class xh0 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public xh0(kp2 kp2Var) {
        this.c = 0;
        Charset charset = i46.a;
        this.d = kp2Var;
        kp2Var.b = this;
    }

    public static void F(int i) {
        if ((i & 3) == 0) {
            return;
        }
        throw new IOException("Failed to parse the message.");
    }

    public static void G(int i) {
        if ((i & 7) == 0) {
            return;
        }
        throw new IOException("Failed to parse the message.");
    }

    public final void A(int i) {
        if (((kp2) this.d).b() == i) {
            return;
        }
        throw w46.e();
    }

    public final void B(int i) {
        if ((this.a & 7) == i) {
            return;
        }
        throw w46.b();
    }

    public final synchronized void C(int i) {
        boolean z;
        if (i < this.a) {
            z = true;
        } else {
            z = false;
        }
        this.a = i;
        if (z) {
            E();
        }
    }

    public final boolean D() {
        int i;
        kp2 kp2Var = (kp2) this.d;
        if (!kp2Var.c() && (i = this.a) != this.b) {
            return kp2Var.x(i);
        }
        return false;
    }

    public final synchronized void E() {
        int max = Math.max(0, swc.g(this.a, 65536) - this.b);
        int i = this.c;
        if (max >= i) {
            return;
        }
        Arrays.fill((il[]) this.d, max, i, (Object) null);
        this.c = max;
    }

    public final synchronized il a() {
        il ilVar;
        int i = this.b + 1;
        this.b = i;
        int i2 = this.c;
        if (i2 > 0) {
            int i3 = i2 - 1;
            this.c = i3;
            ilVar = ((il[]) this.d)[i3];
            ilVar.getClass();
            ((il[]) this.d)[this.c] = null;
        } else {
            il ilVar2 = new il(0, new byte[65536]);
            il[] ilVarArr = (il[]) this.d;
            if (i > ilVarArr.length) {
                this.d = (il[]) Arrays.copyOf(ilVarArr, ilVarArr.length << 1);
            }
            ilVar = ilVar2;
        }
        return ilVar;
    }

    public final yh0 b() {
        return ((yh0[]) this.d)[this.a];
    }

    public final int c() {
        int i = this.c;
        if (i != 0) {
            this.a = i;
            this.c = 0;
        } else {
            i = ((kp2) this.d).u();
            this.a = i;
        }
        if (i != 0 && i != this.b) {
            return i >>> 3;
        }
        return Integer.MAX_VALUE;
    }

    public final byte[][] d(int i, int i2) {
        int i3 = this.b * i2;
        byte[][] bArr = (byte[][]) Array.newInstance(Byte.TYPE, i3, this.c * i);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = (i3 - i4) - 1;
            byte[] bArr2 = ((yh0[]) this.d)[i4 / i2].a;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public final void e(Object obj, jba jbaVar, gf4 gf4Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            jbaVar.i(obj, this, gf4Var);
            if (this.a == this.b) {
                return;
            }
            throw new IOException("Failed to parse the message.");
        } finally {
            this.b = i;
        }
    }

    public final void f(Object obj, jba jbaVar, gf4 gf4Var) {
        kp2 kp2Var = (kp2) this.d;
        int v = kp2Var.v();
        if (kp2Var.a < 100) {
            int e = kp2Var.e(v);
            kp2Var.a++;
            jbaVar.i(obj, this, gf4Var);
            kp2Var.a(0);
            kp2Var.a--;
            kp2Var.d(e);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void g(h46 h46Var) {
        int u;
        kp2 kp2Var = (kp2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = kp2Var.b() + kp2Var.v();
                do {
                    h46Var.add(Boolean.valueOf(kp2Var.f()));
                } while (kp2Var.b() < b);
                A(b);
                return;
            }
            throw w46.b();
        }
        do {
            h46Var.add(Boolean.valueOf(kp2Var.f()));
            if (kp2Var.c()) {
                return;
            }
            u = kp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final o81 h() {
        B(2);
        return ((kp2) this.d).g();
    }

    public final void i(h46 h46Var) {
        int u;
        kp2 kp2Var = (kp2) this.d;
        if ((this.a & 7) == 2) {
            do {
                h46Var.add(h());
                if (kp2Var.c()) {
                    return;
                }
                u = kp2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw w46.b();
    }

    public final void j(h46 h46Var) {
        int u;
        kp2 kp2Var = (kp2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = kp2Var.v();
                G(v);
                int b = kp2Var.b() + v;
                do {
                    h46Var.add(Double.valueOf(kp2Var.h()));
                } while (kp2Var.b() < b);
                return;
            }
            throw w46.b();
        }
        do {
            h46Var.add(Double.valueOf(kp2Var.h()));
            if (kp2Var.c()) {
                return;
            }
            u = kp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void k(h46 h46Var) {
        int u;
        kp2 kp2Var = (kp2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = kp2Var.b() + kp2Var.v();
                do {
                    h46Var.add(Integer.valueOf(kp2Var.i()));
                } while (kp2Var.b() < b);
                A(b);
                return;
            }
            throw w46.b();
        }
        do {
            h46Var.add(Integer.valueOf(kp2Var.i()));
            if (kp2Var.c()) {
                return;
            }
            u = kp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final Object l(vpd vpdVar, Class cls, gf4 gf4Var) {
        kp2 kp2Var = (kp2) this.d;
        switch (vpdVar.ordinal()) {
            case 0:
                B(1);
                return Double.valueOf(kp2Var.h());
            case 1:
                B(5);
                return Float.valueOf(kp2Var.l());
            case 2:
                B(0);
                return Long.valueOf(kp2Var.n());
            case 3:
                B(0);
                return Long.valueOf(kp2Var.w());
            case 4:
                B(0);
                return Integer.valueOf(kp2Var.m());
            case 5:
                B(1);
                return Long.valueOf(kp2Var.k());
            case 6:
                B(5);
                return Integer.valueOf(kp2Var.j());
            case 7:
                B(0);
                return Boolean.valueOf(kp2Var.f());
            case 8:
                B(2);
                return kp2Var.t();
            case 9:
            default:
                to6.k("unsupported field type.");
                return null;
            case 10:
                B(2);
                jba a = gd9.c.a(cls);
                f45 a2 = a.a();
                f(a2, a, gf4Var);
                a.c(a2);
                return a2;
            case 11:
                return h();
            case 12:
                B(0);
                return Integer.valueOf(kp2Var.v());
            case 13:
                B(0);
                return Integer.valueOf(kp2Var.i());
            case 14:
                B(5);
                return Integer.valueOf(kp2Var.o());
            case 15:
                B(1);
                return Long.valueOf(kp2Var.p());
            case 16:
                B(0);
                return Integer.valueOf(kp2Var.q());
            case 17:
                B(0);
                return Long.valueOf(kp2Var.r());
        }
    }

    public final void m(h46 h46Var) {
        int u;
        kp2 kp2Var = (kp2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    h46Var.add(Integer.valueOf(kp2Var.j()));
                    if (!kp2Var.c()) {
                        u = kp2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw w46.b();
        }
        int v = kp2Var.v();
        F(v);
        int b = kp2Var.b() + v;
        do {
            h46Var.add(Integer.valueOf(kp2Var.j()));
        } while (kp2Var.b() < b);
    }

    public final void n(h46 h46Var) {
        int u;
        kp2 kp2Var = (kp2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = kp2Var.v();
                G(v);
                int b = kp2Var.b() + v;
                do {
                    h46Var.add(Long.valueOf(kp2Var.k()));
                } while (kp2Var.b() < b);
                return;
            }
            throw w46.b();
        }
        do {
            h46Var.add(Long.valueOf(kp2Var.k()));
            if (kp2Var.c()) {
                return;
            }
            u = kp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void o(h46 h46Var) {
        int u;
        kp2 kp2Var = (kp2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    h46Var.add(Float.valueOf(kp2Var.l()));
                    if (!kp2Var.c()) {
                        u = kp2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw w46.b();
        }
        int v = kp2Var.v();
        F(v);
        int b = kp2Var.b() + v;
        do {
            h46Var.add(Float.valueOf(kp2Var.l()));
        } while (kp2Var.b() < b);
    }

    public final void p(h46 h46Var) {
        int u;
        kp2 kp2Var = (kp2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = kp2Var.b() + kp2Var.v();
                do {
                    h46Var.add(Integer.valueOf(kp2Var.m()));
                } while (kp2Var.b() < b);
                A(b);
                return;
            }
            throw w46.b();
        }
        do {
            h46Var.add(Integer.valueOf(kp2Var.m()));
            if (kp2Var.c()) {
                return;
            }
            u = kp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void q(h46 h46Var) {
        int u;
        kp2 kp2Var = (kp2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = kp2Var.b() + kp2Var.v();
                do {
                    h46Var.add(Long.valueOf(kp2Var.n()));
                } while (kp2Var.b() < b);
                A(b);
                return;
            }
            throw w46.b();
        }
        do {
            h46Var.add(Long.valueOf(kp2Var.n()));
            if (kp2Var.c()) {
                return;
            }
            u = kp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void r(h46 h46Var) {
        int u;
        kp2 kp2Var = (kp2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    h46Var.add(Integer.valueOf(kp2Var.o()));
                    if (!kp2Var.c()) {
                        u = kp2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw w46.b();
        }
        int v = kp2Var.v();
        F(v);
        int b = kp2Var.b() + v;
        do {
            h46Var.add(Integer.valueOf(kp2Var.o()));
        } while (kp2Var.b() < b);
    }

    public final void s(h46 h46Var) {
        int u;
        kp2 kp2Var = (kp2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = kp2Var.v();
                G(v);
                int b = kp2Var.b() + v;
                do {
                    h46Var.add(Long.valueOf(kp2Var.p()));
                } while (kp2Var.b() < b);
                return;
            }
            throw w46.b();
        }
        do {
            h46Var.add(Long.valueOf(kp2Var.p()));
            if (kp2Var.c()) {
                return;
            }
            u = kp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void t(h46 h46Var) {
        int u;
        kp2 kp2Var = (kp2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = kp2Var.b() + kp2Var.v();
                do {
                    h46Var.add(Integer.valueOf(kp2Var.q()));
                } while (kp2Var.b() < b);
                A(b);
                return;
            }
            throw w46.b();
        }
        do {
            h46Var.add(Integer.valueOf(kp2Var.q()));
            if (kp2Var.c()) {
                return;
            }
            u = kp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void u(h46 h46Var) {
        int u;
        kp2 kp2Var = (kp2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = kp2Var.b() + kp2Var.v();
                do {
                    h46Var.add(Long.valueOf(kp2Var.r()));
                } while (kp2Var.b() < b);
                A(b);
                return;
            }
            throw w46.b();
        }
        do {
            h46Var.add(Long.valueOf(kp2Var.r()));
            if (kp2Var.c()) {
                return;
            }
            u = kp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void v(h46 h46Var, boolean z) {
        String s;
        int u;
        kp2 kp2Var = (kp2) this.d;
        if ((this.a & 7) == 2) {
            do {
                if (z) {
                    B(2);
                    s = kp2Var.t();
                } else {
                    B(2);
                    s = kp2Var.s();
                }
                h46Var.add(s);
                if (kp2Var.c()) {
                    return;
                }
                u = kp2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw w46.b();
    }

    public final void w(h46 h46Var) {
        int u;
        kp2 kp2Var = (kp2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = kp2Var.b() + kp2Var.v();
                do {
                    h46Var.add(Integer.valueOf(kp2Var.v()));
                } while (kp2Var.b() < b);
                A(b);
                return;
            }
            throw w46.b();
        }
        do {
            h46Var.add(Integer.valueOf(kp2Var.v()));
            if (kp2Var.c()) {
                return;
            }
            u = kp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void x(h46 h46Var) {
        int u;
        kp2 kp2Var = (kp2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = kp2Var.b() + kp2Var.v();
                do {
                    h46Var.add(Long.valueOf(kp2Var.w()));
                } while (kp2Var.b() < b);
                A(b);
                return;
            }
            throw w46.b();
        }
        do {
            h46Var.add(Long.valueOf(kp2Var.w()));
            if (kp2Var.c()) {
                return;
            }
            u = kp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final synchronized void y(il ilVar) {
        int i = this.c;
        this.c = i + 1;
        ((il[]) this.d)[i] = ilVar;
        this.b--;
    }

    public final synchronized void z(p11 p11Var) {
        while (p11Var != null) {
            int i = this.c;
            this.c = i + 1;
            il ilVar = (il) p11Var.c;
            ilVar.getClass();
            ((il[]) this.d)[i] = ilVar;
            this.b--;
            p11Var = (p11) p11Var.d;
            if (p11Var == null || ((il) p11Var.c) == null) {
                p11Var = null;
            }
        }
    }

    public xh0() {
        this.c = 0;
        this.d = new il[100];
    }
}
