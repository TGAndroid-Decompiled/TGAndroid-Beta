package defpackage;
public abstract class z2f {
    public static ip a(o58 o58Var) {
        String str;
        int m = o58Var.m();
        if (o58Var.m() == 1684108385) {
            int m2 = o58Var.m();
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
                j10.p(i, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            o58Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            o58Var.k(0, i2, bArr2);
            return new ip(3, str, null, bArr2);
        }
        hod.f("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static stb b(int i, o58 o58Var, String str) {
        int m = o58Var.m();
        if (o58Var.m() == 1684108385 && m >= 22) {
            o58Var.O(10);
            int H = o58Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = o58Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new stb(str, null, bu5.u(valueOf));
            }
        }
        hod.f("MetadataUtil", "Failed to parse index/count attribute: ".concat(xz5.e(i)));
        return null;
    }

    public static int c(o58 o58Var) {
        int m = o58Var.m();
        if (o58Var.m() == 1684108385) {
            o58Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (o58Var.j() & 128) == 0) {
                            return o58Var.E();
                        }
                    } else {
                        return o58Var.D();
                    }
                } else {
                    return o58Var.H();
                }
            } else {
                return o58Var.A();
            }
        }
        hod.f("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static jr5 d(int i, String str, o58 o58Var, boolean z, boolean z2) {
        int c = c(o58Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new stb(str, null, bu5.u(Integer.toString(c)));
            }
            return new dp2("und", str, Integer.toString(c));
        }
        hod.f("MetadataUtil", "Failed to parse uint8 attribute: ".concat(xz5.e(i)));
        return null;
    }

    public static stb e(int i, o58 o58Var, String str) {
        int m = o58Var.m();
        if (o58Var.m() == 1684108385) {
            o58Var.O(8);
            return new stb(str, null, bu5.u(o58Var.w(m - 16)));
        }
        hod.f("MetadataUtil", "Failed to parse text attribute: ".concat(xz5.e(i)));
        return null;
    }

    public static void f(int i, kl7 kl7Var, rr4 rr4Var, kl7 kl7Var2, kl7... kl7VarArr) {
        il7[] il7VarArr;
        if (kl7Var2 == null) {
            kl7Var2 = new kl7(new il7[0]);
        }
        if (kl7Var != null) {
            yt5 p = bu5.p();
            for (il7 il7Var : kl7Var.a) {
                if (tr6.class.isAssignableFrom(il7Var.getClass())) {
                    p.c((il7) tr6.class.cast(il7Var));
                }
            }
            zt5 listIterator = p.f().listIterator(0);
            while (listIterator.hasNext()) {
                tr6 tr6Var = (tr6) listIterator.next();
                if (!tr6Var.a.equals("com.android.capture.fps") || i == 2) {
                    kl7Var2 = kl7Var2.a(tr6Var);
                }
            }
        }
        for (kl7 kl7Var3 : kl7VarArr) {
            kl7Var2 = kl7Var2.b(kl7Var3);
        }
        if (kl7Var2.a.length > 0) {
            rr4Var.l = kl7Var2;
        }
    }
}
