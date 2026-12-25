package defpackage;
public abstract class xm6 {
    public final n68 a;
    public boolean b;
    public int c = -1;
    public final bx7 d;

    public xm6(bx7 bx7Var, n68 n68Var) {
        this.d = bx7Var;
        this.a = n68Var;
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
            bx7 bx7Var = this.d;
            int i2 = bx7Var.c;
            bx7Var.c = i + i2;
            if (!bx7Var.d) {
                bx7Var.d = true;
                while (true) {
                    try {
                        int i3 = bx7Var.c;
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
                            bx7Var.e();
                        } else if (z3) {
                            bx7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        bx7Var.d = false;
                    }
                }
            }
            if (this.b) {
                bx7Var.c(this);
            }
        }
    }

    public boolean d(kg6 kg6Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
