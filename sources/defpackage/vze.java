package defpackage;
public abstract class vze {
    public static io a(n28 n28Var) {
        String str;
        int m = n28Var.m();
        if (n28Var.m() == 1684108385) {
            int m2 = n28Var.m();
            byte[] bArr = lz0.a;
            int i = m2 & 16777215;
            if (i == 13) {
                str = "image/jpeg";
            } else if (i == 14) {
                str = "image/png";
            } else {
                str = null;
            }
            if (str == null) {
                m00.p(i, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            n28Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            n28Var.k(0, i2, bArr2);
            return new io(3, str, null, bArr2);
        }
        bld.f("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static oqb b(int i, n28 n28Var, String str) {
        int m = n28Var.m();
        if (n28Var.m() == 1684108385 && m >= 22) {
            n28Var.O(10);
            int H = n28Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = n28Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new oqb(str, null, or5.u(valueOf));
            }
        }
        bld.f("MetadataUtil", "Failed to parse index/count attribute: ".concat(kx5.e(i)));
        return null;
    }

    public static int c(n28 n28Var) {
        int m = n28Var.m();
        if (n28Var.m() == 1684108385) {
            n28Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (n28Var.j() & 128) == 0) {
                            return n28Var.E();
                        }
                    } else {
                        return n28Var.D();
                    }
                } else {
                    return n28Var.H();
                }
            } else {
                return n28Var.A();
            }
        }
        bld.f("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static wo5 d(int i, String str, n28 n28Var, boolean z, boolean z2) {
        int c = c(n28Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new oqb(str, null, or5.u(Integer.toString(c)));
            }
            return new go2("und", str, Integer.toString(c));
        }
        bld.f("MetadataUtil", "Failed to parse uint8 attribute: ".concat(kx5.e(i)));
        return null;
    }

    public static oqb e(int i, n28 n28Var, String str) {
        int m = n28Var.m();
        if (n28Var.m() == 1684108385) {
            n28Var.O(8);
            return new oqb(str, null, or5.u(n28Var.w(m - 16)));
        }
        bld.f("MetadataUtil", "Failed to parse text attribute: ".concat(kx5.e(i)));
        return null;
    }

    public static void f(int i, gj7 gj7Var, iq4 iq4Var, gj7 gj7Var2, gj7... gj7VarArr) {
        ej7[] ej7VarArr;
        if (gj7Var2 == null) {
            gj7Var2 = new gj7(new ej7[0]);
        }
        if (gj7Var != null) {
            lr5 p = or5.p();
            for (ej7 ej7Var : gj7Var.a) {
                if (cp6.class.isAssignableFrom(ej7Var.getClass())) {
                    p.c((ej7) cp6.class.cast(ej7Var));
                }
            }
            mr5 listIterator = p.f().listIterator(0);
            while (listIterator.hasNext()) {
                cp6 cp6Var = (cp6) listIterator.next();
                if (!cp6Var.a.equals("com.android.capture.fps") || i == 2) {
                    gj7Var2 = gj7Var2.a(cp6Var);
                }
            }
        }
        for (gj7 gj7Var3 : gj7VarArr) {
            gj7Var2 = gj7Var2.b(gj7Var3);
        }
        if (gj7Var2.a.length > 0) {
            iq4Var.l = gj7Var2;
        }
    }
}
