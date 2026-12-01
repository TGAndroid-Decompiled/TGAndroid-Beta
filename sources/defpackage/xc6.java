package defpackage;
public abstract class xc6 {
    public final kv7 a;
    public boolean b;
    public int c = -1;
    public final cn7 d;

    public xc6(cn7 cn7Var, kv7 kv7Var) {
        this.d = cn7Var;
        this.a = kv7Var;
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
            cn7 cn7Var = this.d;
            int i2 = cn7Var.c;
            cn7Var.c = i + i2;
            if (!cn7Var.d) {
                cn7Var.d = true;
                while (true) {
                    try {
                        int i3 = cn7Var.c;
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
                            cn7Var.e();
                        } else if (z3) {
                            cn7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        cn7Var.d = false;
                    }
                }
            }
            if (this.b) {
                cn7Var.c(this);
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
