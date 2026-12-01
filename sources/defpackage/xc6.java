package defpackage;
public abstract class xc6 {
    public final gv7 a;
    public boolean b;
    public int c = -1;
    public final bn7 d;

    public xc6(bn7 bn7Var, gv7 gv7Var) {
        this.d = bn7Var;
        this.a = gv7Var;
    }

    public final void a(boolean z) {
        int i;
        boolean z2;
        boolean z3;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            bn7 bn7Var = this.d;
            int i2 = bn7Var.c;
            bn7Var.c = i + i2;
            if (!bn7Var.d) {
                bn7Var.d = true;
                while (true) {
                    try {
                        int i3 = bn7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        if (i2 == 0 && i3 > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 > 0 && i3 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z2) {
                            bn7Var.e();
                        } else if (z3) {
                            bn7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        bn7Var.d = false;
                    }
                }
            }
            if (this.b) {
                bn7Var.c(this);
            }
        }
    }

    public boolean d(k66 k66Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
