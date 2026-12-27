package defpackage;
public abstract class x9h {
    public static java.lang.String a(android.content.Context r4, defpackage.l67 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x9h.a(android.content.Context, l67):java.lang.String");
    }

    public static int b(String str) {
        int h = vt7.h(str);
        if (h == 4) {
            return 2;
        }
        return h;
    }

    public static float c(cx4 cx4Var, t06 t06Var) {
        int i;
        int i2;
        int i3 = cx4Var.G;
        int i4 = cx4Var.B;
        int i5 = cx4Var.A;
        if (i3 % 180 == 0) {
            i2 = i5;
            i = i4;
        } else {
            i = i5;
            i2 = i4;
        }
        float f = 0.0f;
        for (int i6 = 0; i6 < t06Var.size(); i6++) {
            r14 r14Var = (r14) t06Var.get(i6);
            if (r14Var instanceof g95) {
                g95 g95Var = (g95) r14Var;
                if (r14Var instanceof tba) {
                    float f2 = ((tba) r14Var).a;
                    if (f2 % 90.0f == 0.0f) {
                        f += f2;
                        if (f % 180.0f == 0.0f) {
                            i2 = i5;
                            i = i4;
                        } else {
                            i = i5;
                            i2 = i4;
                        }
                    } else {
                        return -1.0f;
                    }
                } else if (!g95Var.d(i2, i)) {
                    return -1.0f;
                }
            } else {
                return -1.0f;
            }
        }
        float f3 = f % 360.0f;
        if (f3 % 90.0f == 0.0f) {
            return f3;
        }
        return -1.0f;
    }
}
