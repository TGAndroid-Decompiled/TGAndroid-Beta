package defpackage;
public abstract class xff {
    public static kp a(jd8 jd8Var) {
        String str;
        int m = jd8Var.m();
        if (jd8Var.m() == 1684108385) {
            int m2 = jd8Var.m();
            byte[] bArr = x01.a;
            int i = m2 & 16777215;
            if (i == 13) {
                str = "image/jpeg";
            } else if (i == 14) {
                str = "image/png";
            } else {
                str = null;
            }
            if (str == null) {
                wz8.q(i, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            jd8Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            jd8Var.k(0, i2, bArr2);
            return new kp(3, str, null, bArr2);
        }
        v0e.g("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static s3c b(int i, jd8 jd8Var, String str) {
        int m = jd8Var.m();
        if (jd8Var.m() == 1684108385 && m >= 22) {
            jd8Var.O(10);
            int H = jd8Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = jd8Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new s3c(str, null, uz5.u(valueOf));
            }
        }
        v0e.g("MetadataUtil", "Failed to parse index/count attribute: ".concat(b66.e(i)));
        return null;
    }

    public static int c(jd8 jd8Var) {
        int m = jd8Var.m();
        if (jd8Var.m() == 1684108385) {
            jd8Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (jd8Var.j() & 128) == 0) {
                            return jd8Var.E();
                        }
                    } else {
                        return jd8Var.D();
                    }
                } else {
                    return jd8Var.H();
                }
            } else {
                return jd8Var.A();
            }
        }
        v0e.g("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static bx5 d(int i, String str, jd8 jd8Var, boolean z, boolean z2) {
        int c = c(jd8Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new s3c(str, null, uz5.u(Integer.toString(c)));
            }
            return new tq2("und", str, Integer.toString(c));
        }
        v0e.g("MetadataUtil", "Failed to parse uint8 attribute: ".concat(b66.e(i)));
        return null;
    }

    public static s3c e(int i, jd8 jd8Var, String str) {
        int m = jd8Var.m();
        if (jd8Var.m() == 1684108385) {
            jd8Var.O(8);
            return new s3c(str, null, uz5.u(jd8Var.w(m - 16)));
        }
        v0e.g("MetadataUtil", "Failed to parse text attribute: ".concat(b66.e(i)));
        return null;
    }

    public static void f(int i, es7 es7Var, dw4 dw4Var, es7 es7Var2, es7... es7VarArr) {
        cs7[] cs7VarArr;
        if (es7Var2 == null) {
            es7Var2 = new es7(new cs7[0]);
        }
        if (es7Var != null) {
            sz5 p = uz5.p();
            for (cs7 cs7Var : es7Var.a) {
                if (oy6.class.isAssignableFrom(cs7Var.getClass())) {
                    p.c((cs7) oy6.class.cast(cs7Var));
                }
            }
            xu4 listIterator = p.g().listIterator(0);
            while (listIterator.hasNext()) {
                oy6 oy6Var = (oy6) listIterator.next();
                if (!oy6Var.a.equals("com.android.capture.fps") || i == 2) {
                    es7Var2 = es7Var2.a(oy6Var);
                }
            }
        }
        for (es7 es7Var3 : es7VarArr) {
            es7Var2 = es7Var2.b(es7Var3);
        }
        if (es7Var2.a.length > 0) {
            dw4Var.l = es7Var2;
        }
    }
}
