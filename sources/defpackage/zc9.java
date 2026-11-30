package defpackage;

import j$.util.Objects;
public final class zc9 {
    public final vg0 a;
    public final int b;
    public final vg0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public zc9(vg0 vg0Var, vg0 vg0Var2, int i) {
        this.a = vg0Var;
        this.b = i;
        this.c = vg0Var2;
    }

    public static void b(vg0 vg0Var) {
        boolean z;
        byte b = vg0Var.n;
        if (b == 2) {
            if (b == 2) {
                z = true;
            } else {
                z = false;
            }
            yye.p(z);
            vg0Var.n = (byte) 1;
            vg0Var.x();
        }
    }

    public static boolean k(vg0 vg0Var) {
        if (vg0Var.n != 0) {
            return true;
        }
        return false;
    }

    public static void o(vg0 vg0Var, long j) {
        vg0Var.E = true;
        if (vg0Var instanceof lob) {
            lob lobVar = (lob) vg0Var;
            yye.p(lobVar.E);
            lobVar.c0 = j;
        }
    }

    public final void a(vg0 vg0Var, oc3 oc3Var) {
        boolean z;
        boolean z2 = true;
        if (this.a != vg0Var && this.c != vg0Var) {
            z = false;
        } else {
            z = true;
        }
        yye.p(z);
        if (!k(vg0Var)) {
            return;
        }
        if (vg0Var == ((vg0) oc3Var.e)) {
            oc3Var.f = null;
            oc3Var.e = null;
            oc3Var.a = true;
        }
        b(vg0Var);
        if (vg0Var.n != 1) {
            z2 = false;
        }
        yye.p(z2);
        vg0Var.c.t();
        vg0Var.n = (byte) 0;
        vg0Var.r = null;
        vg0Var.s = null;
        vg0Var.E = false;
        vg0Var.q();
        vg0Var.H = null;
        vg0Var.I = -9223372036854775807L;
    }

    public final int c() {
        int i;
        boolean k = k(this.a);
        vg0 vg0Var = this.c;
        if (vg0Var != null && k(vg0Var)) {
            i = 1;
        } else {
            i = 0;
        }
        return (k ? 1 : 0) + i;
    }

    public final vg0 d(cv6 cv6Var) {
        jv9 jv9Var;
        if (cv6Var != null && (jv9Var = cv6Var.c[this.b]) != null) {
            vg0 vg0Var = this.a;
            if (vg0Var.r == jv9Var) {
                return vg0Var;
            }
            vg0 vg0Var2 = this.c;
            if (vg0Var2 != null && vg0Var2.r == jv9Var) {
                return vg0Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean e(cv6 cv6Var, vg0 vg0Var) {
        if (vg0Var != null) {
            jv9[] jv9VarArr = cv6Var.c;
            int i = this.b;
            jv9 jv9Var = jv9VarArr[i];
            jv9 jv9Var2 = vg0Var.r;
            if (jv9Var2 != null) {
                if (jv9Var2 == jv9Var) {
                    if (jv9Var != null && !vg0Var.m()) {
                        cv6 cv6Var2 = cv6Var.m;
                        if (cv6Var.g.f && cv6Var2 != null && cv6Var2.e && ((vg0Var instanceof lob) || (vg0Var instanceof hh7) || vg0Var.y >= cv6Var2.e())) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                do {
                    cv6Var = cv6Var.m;
                    if (cv6Var == null) {
                        return false;
                    }
                } while (!Objects.equals(cv6Var.c[i], vg0Var.r));
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean f() {
        boolean z;
        vg0 vg0Var = this.a;
        if (k(vg0Var)) {
            z = vg0Var.n();
        } else {
            z = true;
        }
        vg0 vg0Var2 = this.c;
        if (vg0Var2 != null && vg0Var2.n != 0) {
            return z & vg0Var2.n();
        }
        return z;
    }

    public final boolean g() {
        byte b = this.d;
        if (b != 2 && b != 5 && b != 3 && b != 4) {
            return false;
        }
        return true;
    }

    public final boolean h(cv6 cv6Var) {
        boolean z;
        boolean z2;
        byte b = this.d;
        if ((b == 2 || b == 5) && d(cv6Var) == this.a) {
            z = true;
        } else {
            z = false;
        }
        byte b2 = this.d;
        if ((b2 == 3 || b2 == 4) && d(cv6Var) == this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean i(cv6 cv6Var) {
        if (d(cv6Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        byte b = this.d;
        if (b != 0 && b != 2 && b != 5) {
            vg0 vg0Var = this.c;
            vg0Var.getClass();
            if (vg0Var.n != 0) {
                return true;
            }
            return false;
        }
        return k(this.a);
    }

    public final void l(boolean z) {
        boolean z2 = true;
        if (z) {
            if (this.e) {
                vg0 vg0Var = this.a;
                if (vg0Var.n != 0) {
                    z2 = false;
                }
                yye.p(z2);
                vg0Var.c.t();
                vg0Var.v();
                this.e = false;
            }
        } else if (this.f) {
            vg0 vg0Var2 = this.c;
            vg0Var2.getClass();
            if (vg0Var2.n != 0) {
                z2 = false;
            }
            yye.p(z2);
            vg0Var2.c.t();
            vg0Var2.v();
            this.f = false;
        }
    }

    public final int m(vg0 vg0Var, cv6 cv6Var, u4c u4cVar, oc3 oc3Var) {
        vg0 vg0Var2;
        Object[] objArr;
        int i;
        byte b;
        byte b2;
        jv9[] jv9VarArr = cv6Var.c;
        if (vg0Var == null || vg0Var.n == 0 || (vg0Var == (vg0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (vg0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        jv9 jv9Var = vg0Var.r;
        int i2 = this.b;
        boolean z = false;
        if (jv9Var != jv9VarArr[i2]) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean q = u4cVar.q(i2);
        if (!q || objArr != null) {
            if (!vg0Var.E) {
                n74 n74Var = ((n74[]) u4cVar.d)[i2];
                if (n74Var != null) {
                    i = n74Var.length();
                } else {
                    i = 0;
                }
                ip4[] ip4VarArr = new ip4[i];
                for (int i3 = 0; i3 < i; i3++) {
                    n74Var.getClass();
                    ip4VarArr[i3] = n74Var.i(i3);
                }
                jv9 jv9Var2 = jv9VarArr[i2];
                jv9Var2.getClass();
                vg0Var.C(ip4VarArr, jv9Var2, cv6Var.e(), cv6Var.p, cv6Var.g.a);
                return 3;
            } else if (!vg0Var.n()) {
                return 0;
            } else {
                a(vg0Var, oc3Var);
                if (!q || g()) {
                    if (vg0Var == vg0Var2) {
                        z = true;
                    }
                    l(z);
                    return 1;
                }
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        vg0 vg0Var = this.c;
        if (vg0Var == null || vg0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        vg0 vg0Var = this.a;
        byte b2 = vg0Var.n;
        boolean z = false;
        if (b2 == 1 && this.d != 5) {
            if (b2 == 1) {
                z = true;
            }
            yye.p(z);
            vg0Var.n = (byte) 2;
            vg0Var.w();
            return;
        }
        vg0 vg0Var2 = this.c;
        if (vg0Var2 != null && (b = vg0Var2.n) == 1 && this.d != 4) {
            if (b == 1) {
                z = true;
            }
            yye.p(z);
            vg0Var2.n = (byte) 2;
            vg0Var2.w();
        }
    }
}
