package defpackage;
public abstract class xnf {
    public static java.lang.String a(android.content.Context r4, defpackage.g57 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xnf.a(android.content.Context, g57):java.lang.String");
    }

    public static int b(String str) {
        int h = ns7.h(str);
        if (h == 4) {
            return 2;
        }
        return h;
    }

    public static float c(ew4 ew4Var, uz5 uz5Var) {
        int i;
        int i2;
        int i3 = ew4Var.G;
        int i4 = ew4Var.B;
        int i5 = ew4Var.A;
        if (i3 % 180 == 0) {
            i2 = i5;
            i = i4;
        } else {
            i = i5;
            i2 = i4;
        }
        float f = 0.0f;
        for (int i6 = 0; i6 < uz5Var.size(); i6++) {
            p04 p04Var = (p04) uz5Var.get(i6);
            if (p04Var instanceof d85) {
                d85 d85Var = (d85) p04Var;
                if (p04Var instanceof naa) {
                    float f2 = ((naa) p04Var).a;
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
                } else if (!d85Var.d(i2, i)) {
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
