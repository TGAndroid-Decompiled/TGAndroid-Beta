package defpackage;

import j$.util.Objects;
public final class xw7 extends ma {
    public int c;
    public int d;
    public String e;
    public String f;
    public cx7 g;
    public int h;
    public boolean i;

    public static xw7 b(int i, String str, boolean z) {
        ?? maVar = new ma(1, true);
        maVar.c = i;
        maVar.e = str;
        maVar.i = z;
        return maVar;
    }

    public static xw7 c(int i, String str, String str2) {
        ?? maVar = new ma(5, true);
        maVar.c = i;
        maVar.e = str;
        maVar.f = str2;
        return maVar;
    }

    public static xw7 d(int i, String str) {
        ?? maVar = new ma(4, true);
        maVar.c = i;
        maVar.e = str;
        return maVar;
    }

    @Override
    public final boolean a(ma maVar) {
        if (this != maVar) {
            if (xw7.class == maVar.getClass()) {
                xw7 xw7Var = (xw7) maVar;
                if (this.c == xw7Var.c && this.d == xw7Var.d && this.h == xw7Var.h && this.i == xw7Var.i && Objects.equals(this.e, xw7Var.e) && Objects.equals(this.f, xw7Var.f) && this.g == xw7Var.g) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && xw7.class == obj.getClass()) {
                xw7 xw7Var = (xw7) obj;
                if (this.c == xw7Var.c && this.h == xw7Var.h) {
                    if (this.a != 8) {
                        if (this.d == xw7Var.d && Objects.equals(this.e, xw7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, xw7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == xw7Var.g) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
