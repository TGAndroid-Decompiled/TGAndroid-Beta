package defpackage;

import j$.util.Objects;
public final class yx7 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public dy7 g;
    public int h;
    public boolean i;

    public static yx7 b(int i, String str, boolean z) {
        ?? naVar = new na(1, true);
        naVar.c = i;
        naVar.e = str;
        naVar.i = z;
        return naVar;
    }

    public static yx7 c(int i, String str, String str2) {
        ?? naVar = new na(5, true);
        naVar.c = i;
        naVar.e = str;
        naVar.f = str2;
        return naVar;
    }

    public static yx7 d(int i, String str) {
        ?? naVar = new na(4, true);
        naVar.c = i;
        naVar.e = str;
        return naVar;
    }

    @Override
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (yx7.class == naVar.getClass()) {
                yx7 yx7Var = (yx7) naVar;
                if (this.c == yx7Var.c && this.d == yx7Var.d && this.h == yx7Var.h && this.i == yx7Var.i && Objects.equals(this.e, yx7Var.e) && Objects.equals(this.f, yx7Var.f) && this.g == yx7Var.g) {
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
            if (obj != null && yx7.class == obj.getClass()) {
                yx7 yx7Var = (yx7) obj;
                if (this.c == yx7Var.c && this.h == yx7Var.h) {
                    if (this.a != 8) {
                        if (this.d == yx7Var.d && Objects.equals(this.e, yx7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, yx7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == yx7Var.g) {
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
