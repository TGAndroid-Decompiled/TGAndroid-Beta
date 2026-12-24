package defpackage;
public abstract class zg6 {
    public final p08 a;
    public boolean b;
    public int c = -1;
    public final hr7 d;

    public zg6(hr7 hr7Var, p08 p08Var) {
        this.d = hr7Var;
        this.a = p08Var;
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
            hr7 hr7Var = this.d;
            int i2 = hr7Var.c;
            hr7Var.c = i + i2;
            if (!hr7Var.d) {
                hr7Var.d = true;
                while (true) {
                    try {
                        int i3 = hr7Var.c;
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
                            hr7Var.e();
                        } else if (z3) {
                            hr7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        hr7Var.d = false;
                    }
                }
            }
            if (this.b) {
                hr7Var.c(this);
            }
        }
    }

    public boolean d(ma6 ma6Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
