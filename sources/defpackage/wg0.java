package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
public final class wg0 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public wg0(ko2 ko2Var) {
        this.c = 0;
        Charset charset = e36.a;
        this.d = ko2Var;
        ko2Var.b = this;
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
        if (((ko2) this.d).b() == i) {
            return;
        }
        throw r36.e();
    }

    public final void B(int i) {
        if ((this.a & 7) == i) {
            return;
        }
        throw r36.b();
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
        ko2 ko2Var = (ko2) this.d;
        if (!ko2Var.c() && (i = this.a) != this.b) {
            return ko2Var.x(i);
        }
        return false;
    }

    public final synchronized void E() {
        int max = Math.max(0, ovc.g(this.a, 65536) - this.b);
        int i = this.c;
        if (max >= i) {
            return;
        }
        Arrays.fill((ik[]) this.d, max, i, (Object) null);
        this.c = max;
    }

    public final synchronized ik a() {
        ik ikVar;
        int i = this.b + 1;
        this.b = i;
        int i2 = this.c;
        if (i2 > 0) {
            int i3 = i2 - 1;
            this.c = i3;
            ikVar = ((ik[]) this.d)[i3];
            ikVar.getClass();
            ((ik[]) this.d)[this.c] = null;
        } else {
            ik ikVar2 = new ik(0, new byte[65536]);
            ik[] ikVarArr = (ik[]) this.d;
            if (i > ikVarArr.length) {
                this.d = (ik[]) Arrays.copyOf(ikVarArr, ikVarArr.length << 1);
            }
            ikVar = ikVar2;
        }
        return ikVar;
    }

    public final xg0 b() {
        return ((xg0[]) this.d)[this.a];
    }

    public final int c() {
        int i = this.c;
        if (i != 0) {
            this.a = i;
            this.c = 0;
        } else {
            i = ((ko2) this.d).u();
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
            byte[] bArr2 = ((xg0[]) this.d)[i4 / i2].a;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public final void e(Object obj, vaa vaaVar, ee4 ee4Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            vaaVar.i(obj, this, ee4Var);
            if (this.a == this.b) {
                return;
            }
            throw new IOException("Failed to parse the message.");
        } finally {
            this.b = i;
        }
    }

    public final void f(Object obj, vaa vaaVar, ee4 ee4Var) {
        ko2 ko2Var = (ko2) this.d;
        int v = ko2Var.v();
        if (ko2Var.a < 100) {
            int e = ko2Var.e(v);
            ko2Var.a++;
            vaaVar.i(obj, this, ee4Var);
            ko2Var.a(0);
            ko2Var.a--;
            ko2Var.d(e);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void g(d36 d36Var) {
        int u;
        ko2 ko2Var = (ko2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = ko2Var.b() + ko2Var.v();
                do {
                    d36Var.add(Boolean.valueOf(ko2Var.f()));
                } while (ko2Var.b() < b);
                A(b);
                return;
            }
            throw r36.b();
        }
        do {
            d36Var.add(Boolean.valueOf(ko2Var.f()));
            if (ko2Var.c()) {
                return;
            }
            u = ko2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final q71 h() {
        B(2);
        return ((ko2) this.d).g();
    }

    public final void i(d36 d36Var) {
        int u;
        ko2 ko2Var = (ko2) this.d;
        if ((this.a & 7) == 2) {
            do {
                d36Var.add(h());
                if (ko2Var.c()) {
                    return;
                }
                u = ko2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw r36.b();
    }

    public final void j(d36 d36Var) {
        int u;
        ko2 ko2Var = (ko2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = ko2Var.v();
                G(v);
                int b = ko2Var.b() + v;
                do {
                    d36Var.add(Double.valueOf(ko2Var.h()));
                } while (ko2Var.b() < b);
                return;
            }
            throw r36.b();
        }
        do {
            d36Var.add(Double.valueOf(ko2Var.h()));
            if (ko2Var.c()) {
                return;
            }
            u = ko2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void k(d36 d36Var) {
        int u;
        ko2 ko2Var = (ko2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = ko2Var.b() + ko2Var.v();
                do {
                    d36Var.add(Integer.valueOf(ko2Var.i()));
                } while (ko2Var.b() < b);
                A(b);
                return;
            }
            throw r36.b();
        }
        do {
            d36Var.add(Integer.valueOf(ko2Var.i()));
            if (ko2Var.c()) {
                return;
            }
            u = ko2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final Object l(pod podVar, Class cls, ee4 ee4Var) {
        ko2 ko2Var = (ko2) this.d;
        switch (podVar.ordinal()) {
            case 0:
                B(1);
                return Double.valueOf(ko2Var.h());
            case 1:
                B(5);
                return Float.valueOf(ko2Var.l());
            case 2:
                B(0);
                return Long.valueOf(ko2Var.n());
            case 3:
                B(0);
                return Long.valueOf(ko2Var.w());
            case 4:
                B(0);
                return Integer.valueOf(ko2Var.m());
            case 5:
                B(1);
                return Long.valueOf(ko2Var.k());
            case 6:
                B(5);
                return Integer.valueOf(ko2Var.j());
            case 7:
                B(0);
                return Boolean.valueOf(ko2Var.f());
            case 8:
                B(2);
                return ko2Var.t();
            case 9:
            default:
                nn6.k("unsupported field type.");
                return null;
            case 10:
                B(2);
                vaa a = oc9.c.a(cls);
                d35 a2 = a.a();
                f(a2, a, ee4Var);
                a.c(a2);
                return a2;
            case 11:
                return h();
            case 12:
                B(0);
                return Integer.valueOf(ko2Var.v());
            case 13:
                B(0);
                return Integer.valueOf(ko2Var.i());
            case 14:
                B(5);
                return Integer.valueOf(ko2Var.o());
            case 15:
                B(1);
                return Long.valueOf(ko2Var.p());
            case 16:
                B(0);
                return Integer.valueOf(ko2Var.q());
            case 17:
                B(0);
                return Long.valueOf(ko2Var.r());
        }
    }

    public final void m(d36 d36Var) {
        int u;
        ko2 ko2Var = (ko2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    d36Var.add(Integer.valueOf(ko2Var.j()));
                    if (!ko2Var.c()) {
                        u = ko2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw r36.b();
        }
        int v = ko2Var.v();
        F(v);
        int b = ko2Var.b() + v;
        do {
            d36Var.add(Integer.valueOf(ko2Var.j()));
        } while (ko2Var.b() < b);
    }

    public final void n(d36 d36Var) {
        int u;
        ko2 ko2Var = (ko2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = ko2Var.v();
                G(v);
                int b = ko2Var.b() + v;
                do {
                    d36Var.add(Long.valueOf(ko2Var.k()));
                } while (ko2Var.b() < b);
                return;
            }
            throw r36.b();
        }
        do {
            d36Var.add(Long.valueOf(ko2Var.k()));
            if (ko2Var.c()) {
                return;
            }
            u = ko2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void o(d36 d36Var) {
        int u;
        ko2 ko2Var = (ko2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    d36Var.add(Float.valueOf(ko2Var.l()));
                    if (!ko2Var.c()) {
                        u = ko2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw r36.b();
        }
        int v = ko2Var.v();
        F(v);
        int b = ko2Var.b() + v;
        do {
            d36Var.add(Float.valueOf(ko2Var.l()));
        } while (ko2Var.b() < b);
    }

    public final void p(d36 d36Var) {
        int u;
        ko2 ko2Var = (ko2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = ko2Var.b() + ko2Var.v();
                do {
                    d36Var.add(Integer.valueOf(ko2Var.m()));
                } while (ko2Var.b() < b);
                A(b);
                return;
            }
            throw r36.b();
        }
        do {
            d36Var.add(Integer.valueOf(ko2Var.m()));
            if (ko2Var.c()) {
                return;
            }
            u = ko2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void q(d36 d36Var) {
        int u;
        ko2 ko2Var = (ko2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = ko2Var.b() + ko2Var.v();
                do {
                    d36Var.add(Long.valueOf(ko2Var.n()));
                } while (ko2Var.b() < b);
                A(b);
                return;
            }
            throw r36.b();
        }
        do {
            d36Var.add(Long.valueOf(ko2Var.n()));
            if (ko2Var.c()) {
                return;
            }
            u = ko2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void r(d36 d36Var) {
        int u;
        ko2 ko2Var = (ko2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    d36Var.add(Integer.valueOf(ko2Var.o()));
                    if (!ko2Var.c()) {
                        u = ko2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw r36.b();
        }
        int v = ko2Var.v();
        F(v);
        int b = ko2Var.b() + v;
        do {
            d36Var.add(Integer.valueOf(ko2Var.o()));
        } while (ko2Var.b() < b);
    }

    public final void s(d36 d36Var) {
        int u;
        ko2 ko2Var = (ko2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = ko2Var.v();
                G(v);
                int b = ko2Var.b() + v;
                do {
                    d36Var.add(Long.valueOf(ko2Var.p()));
                } while (ko2Var.b() < b);
                return;
            }
            throw r36.b();
        }
        do {
            d36Var.add(Long.valueOf(ko2Var.p()));
            if (ko2Var.c()) {
                return;
            }
            u = ko2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void t(d36 d36Var) {
        int u;
        ko2 ko2Var = (ko2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = ko2Var.b() + ko2Var.v();
                do {
                    d36Var.add(Integer.valueOf(ko2Var.q()));
                } while (ko2Var.b() < b);
                A(b);
                return;
            }
            throw r36.b();
        }
        do {
            d36Var.add(Integer.valueOf(ko2Var.q()));
            if (ko2Var.c()) {
                return;
            }
            u = ko2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void u(d36 d36Var) {
        int u;
        ko2 ko2Var = (ko2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = ko2Var.b() + ko2Var.v();
                do {
                    d36Var.add(Long.valueOf(ko2Var.r()));
                } while (ko2Var.b() < b);
                A(b);
                return;
            }
            throw r36.b();
        }
        do {
            d36Var.add(Long.valueOf(ko2Var.r()));
            if (ko2Var.c()) {
                return;
            }
            u = ko2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void v(d36 d36Var, boolean z) {
        String s;
        int u;
        ko2 ko2Var = (ko2) this.d;
        if ((this.a & 7) == 2) {
            do {
                if (z) {
                    B(2);
                    s = ko2Var.t();
                } else {
                    B(2);
                    s = ko2Var.s();
                }
                d36Var.add(s);
                if (ko2Var.c()) {
                    return;
                }
                u = ko2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw r36.b();
    }

    public final void w(d36 d36Var) {
        int u;
        ko2 ko2Var = (ko2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = ko2Var.b() + ko2Var.v();
                do {
                    d36Var.add(Integer.valueOf(ko2Var.v()));
                } while (ko2Var.b() < b);
                A(b);
                return;
            }
            throw r36.b();
        }
        do {
            d36Var.add(Integer.valueOf(ko2Var.v()));
            if (ko2Var.c()) {
                return;
            }
            u = ko2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void x(d36 d36Var) {
        int u;
        ko2 ko2Var = (ko2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = ko2Var.b() + ko2Var.v();
                do {
                    d36Var.add(Long.valueOf(ko2Var.w()));
                } while (ko2Var.b() < b);
                A(b);
                return;
            }
            throw r36.b();
        }
        do {
            d36Var.add(Long.valueOf(ko2Var.w()));
            if (ko2Var.c()) {
                return;
            }
            u = ko2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final synchronized void y(ik ikVar) {
        int i = this.c;
        this.c = i + 1;
        ((ik[]) this.d)[i] = ikVar;
        this.b--;
    }

    public final synchronized void z(q01 q01Var) {
        while (q01Var != null) {
            int i = this.c;
            this.c = i + 1;
            ik ikVar = (ik) q01Var.c;
            ikVar.getClass();
            ((ik[]) this.d)[i] = ikVar;
            this.b--;
            q01Var = (q01) q01Var.d;
            if (q01Var == null || ((ik) q01Var.c) == null) {
                q01Var = null;
            }
        }
    }

    public wg0() {
        this.c = 0;
        this.d = new ik[100];
    }
}
