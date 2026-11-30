package defpackage;
public abstract class yye {
    public static int a(ae1 ae1Var, int i, int i2, int i3) {
        boolean z;
        if (Math.max(Math.max(i, i2), i3) <= 31) {
            z = true;
        } else {
            z = false;
        }
        u0f.f(z);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        oue.a(oue.a(i4, i5), 1 << i3);
        if (ae1Var.b() >= i) {
            int f = ae1Var.f(i);
            if (f == i4) {
                if (ae1Var.b() >= i2) {
                    int f2 = ae1Var.f(i2);
                    f += f2;
                    if (f2 == i5) {
                        if (ae1Var.b() < i3) {
                            return -1;
                        }
                        return ae1Var.f(i3) + f;
                    }
                } else {
                    return -1;
                }
            }
            return f;
        }
        return -1;
    }

    public static void b(ae1 ae1Var) {
        ae1Var.n(3);
        ae1Var.n(8);
        boolean e = ae1Var.e();
        boolean e2 = ae1Var.e();
        if (e) {
            ae1Var.n(5);
        }
        if (e2) {
            ae1Var.n(6);
        }
    }

    public static void c(ae1 ae1Var) {
        int i;
        int f;
        int f2 = ae1Var.f(2);
        int i2 = 6;
        if (f2 == 0) {
            ae1Var.n(6);
            return;
        }
        int i3 = 5;
        int a = a(ae1Var, 5, 8, 16) + 1;
        if (f2 == 1) {
            ae1Var.n(a * 7);
        } else if (f2 == 2) {
            if (ae1Var.e()) {
                i2 = 8;
                i = 1;
                i3 = 7;
            } else {
                i = 5;
            }
            int i4 = 0;
            while (i4 < a) {
                if (ae1Var.e()) {
                    ae1Var.n(7);
                    f = 0;
                } else {
                    if (ae1Var.f(2) == 3 && ae1Var.f(i3) * i != 0) {
                        ae1Var.m();
                    }
                    f = ae1Var.f(i2) * i;
                    if (f != 0 && f != 180) {
                        ae1Var.m();
                    }
                    ae1Var.m();
                }
                if (f != 0 && f != 180 && ae1Var.e()) {
                    i4++;
                }
                i4++;
            }
        }
    }
}
