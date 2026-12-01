package defpackage;

import j$.util.Objects;
public final class xt7 extends ja {
    public int c;
    public int d;
    public String e;
    public String f;
    public cu7 g;
    public int h;
    public boolean i;

    public static xt7 b(int i, String str, boolean z) {
        ?? jaVar = new ja(1, true);
        jaVar.c = i;
        jaVar.e = str;
        jaVar.i = z;
        return jaVar;
    }

    public static xt7 c(int i, String str, String str2) {
        ?? jaVar = new ja(5, true);
        jaVar.c = i;
        jaVar.e = str;
        jaVar.f = str2;
        return jaVar;
    }

    public static xt7 d(int i, String str) {
        ?? jaVar = new ja(4, true);
        jaVar.c = i;
        jaVar.e = str;
        return jaVar;
    }

    @Override
    public final boolean a(ja jaVar) {
        if (this != jaVar) {
            if (xt7.class == jaVar.getClass()) {
                xt7 xt7Var = (xt7) jaVar;
                if (this.c == xt7Var.c && this.d == xt7Var.d && this.h == xt7Var.h && this.i == xt7Var.i && Objects.equals(this.e, xt7Var.e) && Objects.equals(this.f, xt7Var.f) && this.g == xt7Var.g) {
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
            if (obj != null && xt7.class == obj.getClass()) {
                xt7 xt7Var = (xt7) obj;
                if (this.c == xt7Var.c && this.h == xt7Var.h) {
                    if (this.a != 8) {
                        if (this.d == xt7Var.d && Objects.equals(this.e, xt7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, xt7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == xt7Var.g) {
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
