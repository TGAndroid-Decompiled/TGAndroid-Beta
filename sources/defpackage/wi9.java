package defpackage;

import j$.util.Objects;
public final class wi9 {
    public final ui0 a;
    public final int b;
    public final ui0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public wi9(ui0 ui0Var, ui0 ui0Var2, int i) {
        this.a = ui0Var;
        this.b = i;
        this.c = ui0Var2;
    }

    public static void b(ui0 ui0Var) {
        boolean z;
        byte b = ui0Var.n;
        if (b == 2) {
            if (b == 2) {
                z = true;
            } else {
                z = false;
            }
            evh.q(z);
            ui0Var.n = (byte) 1;
            ui0Var.x();
        }
    }

    public static boolean k(ui0 ui0Var) {
        if (ui0Var.n != 0) {
            return true;
        }
        return false;
    }

    public static void o(ui0 ui0Var, long j) {
        ui0Var.H = true;
        if (ui0Var instanceof xge) {
            xge xgeVar = (xge) ui0Var;
            evh.q(xgeVar.H);
            xgeVar.f0 = j;
        }
    }

    public final void a(ui0 ui0Var, we3 we3Var) {
        boolean z;
        boolean z2 = true;
        if (this.a != ui0Var && this.c != ui0Var) {
            z = false;
        } else {
            z = true;
        }
        evh.q(z);
        if (!k(ui0Var)) {
            return;
        }
        if (ui0Var == ((ui0) we3Var.e)) {
            we3Var.f = null;
            we3Var.e = null;
            we3Var.a = true;
        }
        b(ui0Var);
        if (ui0Var.n != 1) {
            z2 = false;
        }
        evh.q(z2);
        ui0Var.c.b();
        ui0Var.n = (byte) 0;
        ui0Var.r = null;
        ui0Var.s = null;
        ui0Var.H = false;
        ui0Var.p();
        ui0Var.K = null;
        ui0Var.L = -9223372036854775807L;
    }

    public final int c() {
        int i;
        boolean k = k(this.a);
        ui0 ui0Var = this.c;
        if (ui0Var != null && k(ui0Var)) {
            i = 1;
        } else {
            i = 0;
        }
        return (k ? 1 : 0) + i;
    }

    public final ui0 d(g07 g07Var) {
        f1a f1aVar;
        if (g07Var != null && (f1aVar = g07Var.c[this.b]) != null) {
            ui0 ui0Var = this.a;
            if (ui0Var.r == f1aVar) {
                return ui0Var;
            }
            ui0 ui0Var2 = this.c;
            if (ui0Var2 != null && ui0Var2.r == f1aVar) {
                return ui0Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean e(g07 g07Var, ui0 ui0Var) {
        if (ui0Var != null) {
            f1a[] f1aVarArr = g07Var.c;
            int i = this.b;
            f1a f1aVar = f1aVarArr[i];
            f1a f1aVar2 = ui0Var.r;
            if (f1aVar2 != null) {
                if (f1aVar2 == f1aVar) {
                    if (f1aVar != null && !ui0Var.k()) {
                        g07 g07Var2 = g07Var.m;
                        if (g07Var.g.f && g07Var2 != null && g07Var2.e && ((ui0Var instanceof xge) || (ui0Var instanceof om7) || ui0Var.y >= g07Var2.e())) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                do {
                    g07Var = g07Var.m;
                    if (g07Var == null) {
                        return false;
                    }
                } while (!Objects.equals(g07Var.c[i], ui0Var.r));
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean f() {
        boolean z;
        ui0 ui0Var = this.a;
        if (k(ui0Var)) {
            z = ui0Var.l();
        } else {
            z = true;
        }
        ui0 ui0Var2 = this.c;
        if (ui0Var2 != null && ui0Var2.n != 0) {
            return z & ui0Var2.l();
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

    public final boolean h(g07 g07Var) {
        boolean z;
        boolean z2;
        byte b = this.d;
        if ((b == 2 || b == 5) && d(g07Var) == this.a) {
            z = true;
        } else {
            z = false;
        }
        byte b2 = this.d;
        if ((b2 == 3 || b2 == 4) && d(g07Var) == this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean i(g07 g07Var) {
        if (d(g07Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        byte b = this.d;
        if (b != 0 && b != 2 && b != 5) {
            ui0 ui0Var = this.c;
            ui0Var.getClass();
            if (ui0Var.n != 0) {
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
                ui0 ui0Var = this.a;
                if (ui0Var.n != 0) {
                    z2 = false;
                }
                evh.q(z2);
                ui0Var.c.b();
                ui0Var.v();
                this.e = false;
            }
        } else if (this.f) {
            ui0 ui0Var2 = this.c;
            ui0Var2.getClass();
            if (ui0Var2.n != 0) {
                z2 = false;
            }
            evh.q(z2);
            ui0Var2.c.b();
            ui0Var2.v();
            this.f = false;
        }
    }

    public final int m(ui0 ui0Var, g07 g07Var, gxe gxeVar, we3 we3Var) {
        ui0 ui0Var2;
        Object[] objArr;
        int i;
        byte b;
        byte b2;
        f1a[] f1aVarArr = g07Var.c;
        if (ui0Var == null || ui0Var.n == 0 || (ui0Var == (ui0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (ui0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        f1a f1aVar = ui0Var.r;
        int i2 = this.b;
        boolean z = false;
        if (f1aVar != f1aVarArr[i2]) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean r = gxeVar.r(i2);
        if (!r || objArr != null) {
            if (!ui0Var.H) {
                ra4 ra4Var = ((ra4[]) gxeVar.d)[i2];
                if (ra4Var != null) {
                    i = ra4Var.length();
                } else {
                    i = 0;
                }
                dt4[] dt4VarArr = new dt4[i];
                for (int i3 = 0; i3 < i; i3++) {
                    ra4Var.getClass();
                    dt4VarArr[i3] = ra4Var.i(i3);
                }
                f1a f1aVar2 = f1aVarArr[i2];
                f1aVar2.getClass();
                ui0Var.C(dt4VarArr, f1aVar2, g07Var.e(), g07Var.p, g07Var.g.a);
                return 3;
            } else if (!ui0Var.l()) {
                return 0;
            } else {
                a(ui0Var, we3Var);
                if (!r || g()) {
                    if (ui0Var == ui0Var2) {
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
        ui0 ui0Var = this.c;
        if (ui0Var == null || ui0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        ui0 ui0Var = this.a;
        byte b2 = ui0Var.n;
        boolean z = false;
        if (b2 == 1 && this.d != 5) {
            if (b2 == 1) {
                z = true;
            }
            evh.q(z);
            ui0Var.n = (byte) 2;
            ui0Var.w();
            return;
        }
        ui0 ui0Var2 = this.c;
        if (ui0Var2 != null && (b = ui0Var2.n) == 1 && this.d != 4) {
            if (b == 1) {
                z = true;
            }
            evh.q(z);
            ui0Var2.n = (byte) 2;
            ui0Var2.w();
        }
    }
}
