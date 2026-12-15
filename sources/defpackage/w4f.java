package defpackage;
public abstract class w4f {
    public static jp a(p68 p68Var) {
        String str;
        int m = p68Var.m();
        if (p68Var.m() == 1684108385) {
            int m2 = p68Var.m();
            byte[] bArr = i01.a;
            int i = m2 & 16777215;
            if (i == 13) {
                str = "image/jpeg";
            } else if (i == 14) {
                str = "image/png";
            } else {
                str = null;
            }
            if (str == null) {
                zs8.q(i, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            p68Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            p68Var.k(0, i2, bArr2);
            return new jp(3, str, null, bArr2);
        }
        zpd.f("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static gvb b(int i, p68 p68Var, String str) {
        int m = p68Var.m();
        if (p68Var.m() == 1684108385 && m >= 22) {
            p68Var.O(10);
            int H = p68Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = p68Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new gvb(str, null, wu5.u(valueOf));
            }
        }
        zpd.f("MetadataUtil", "Failed to parse index/count attribute: ".concat(t06.e(i)));
        return null;
    }

    public static int c(p68 p68Var) {
        int m = p68Var.m();
        if (p68Var.m() == 1684108385) {
            p68Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (p68Var.j() & 128) == 0) {
                            return p68Var.E();
                        }
                    } else {
                        return p68Var.D();
                    }
                } else {
                    return p68Var.H();
                }
            } else {
                return p68Var.A();
            }
        }
        zpd.f("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static es5 d(int i, String str, p68 p68Var, boolean z, boolean z2) {
        int c = c(p68Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new gvb(str, null, wu5.u(Integer.toString(c)));
            }
            return new pp2("und", str, Integer.toString(c));
        }
        zpd.f("MetadataUtil", "Failed to parse uint8 attribute: ".concat(t06.e(i)));
        return null;
    }

    public static gvb e(int i, p68 p68Var, String str) {
        int m = p68Var.m();
        if (p68Var.m() == 1684108385) {
            p68Var.O(8);
            return new gvb(str, null, wu5.u(p68Var.w(m - 16)));
        }
        zpd.f("MetadataUtil", "Failed to parse text attribute: ".concat(t06.e(i)));
        return null;
    }

    public static void f(int i, hm7 hm7Var, es4 es4Var, hm7 hm7Var2, hm7... hm7VarArr) {
        fm7[] fm7VarArr;
        if (hm7Var2 == null) {
            hm7Var2 = new hm7(new fm7[0]);
        }
        if (hm7Var != null) {
            tu5 p = wu5.p();
            for (fm7 fm7Var : hm7Var.a) {
                if (ns6.class.isAssignableFrom(fm7Var.getClass())) {
                    p.c((fm7) ns6.class.cast(fm7Var));
                }
            }
            uu5 listIterator = p.f().listIterator(0);
            while (listIterator.hasNext()) {
                ns6 ns6Var = (ns6) listIterator.next();
                if (!ns6Var.a.equals("com.android.capture.fps") || i == 2) {
                    hm7Var2 = hm7Var2.a(ns6Var);
                }
            }
        }
        for (hm7 hm7Var3 : hm7VarArr) {
            hm7Var2 = hm7Var2.b(hm7Var3);
        }
        if (hm7Var2.a.length > 0) {
            es4Var.l = hm7Var2;
        }
    }
}
