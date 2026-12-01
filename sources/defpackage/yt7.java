package defpackage;

import j$.util.Objects;
public final class yt7 extends ja {
    public int c;
    public int d;
    public String e;
    public String f;
    public du7 g;
    public int h;
    public boolean i;

    public static yt7 b(int i, String str, boolean z) {
        ?? jaVar = new ja(1, true);
        jaVar.c = i;
        jaVar.e = str;
        jaVar.i = z;
        return jaVar;
    }

    public static yt7 c(int i, String str, String str2) {
        ?? jaVar = new ja(5, true);
        jaVar.c = i;
        jaVar.e = str;
        jaVar.f = str2;
        return jaVar;
    }

    public static yt7 d(int i, String str) {
        ?? jaVar = new ja(4, true);
        jaVar.c = i;
        jaVar.e = str;
        return jaVar;
    }

    @Override
    public final boolean a(ja jaVar) {
        if (this != jaVar) {
            if (yt7.class == jaVar.getClass()) {
                yt7 yt7Var = (yt7) jaVar;
                if (this.c == yt7Var.c && this.d == yt7Var.d && this.h == yt7Var.h && this.i == yt7Var.i && Objects.equals(this.e, yt7Var.e) && Objects.equals(this.f, yt7Var.f) && this.g == yt7Var.g) {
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
            if (obj != null && yt7.class == obj.getClass()) {
                yt7 yt7Var = (yt7) obj;
                if (this.c == yt7Var.c && this.h == yt7Var.h) {
                    if (this.a != 8) {
                        if (this.d == yt7Var.d && Objects.equals(this.e, yt7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, yt7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == yt7Var.g) {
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
