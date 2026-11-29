package defpackage;

import j$.util.Objects;
public final class wr7 extends ka {
    public int c;
    public int d;
    public String e;
    public String f;
    public bs7 g;
    public int h;
    public boolean i;

    public static wr7 b(int i, String str, boolean z) {
        ?? kaVar = new ka(1, true);
        kaVar.c = i;
        kaVar.e = str;
        kaVar.i = z;
        return kaVar;
    }

    public static wr7 c(int i, String str, String str2) {
        ?? kaVar = new ka(5, true);
        kaVar.c = i;
        kaVar.e = str;
        kaVar.f = str2;
        return kaVar;
    }

    public static wr7 d(int i, String str) {
        ?? kaVar = new ka(4, true);
        kaVar.c = i;
        kaVar.e = str;
        return kaVar;
    }

    @Override
    public final boolean a(ka kaVar) {
        if (this != kaVar) {
            if (wr7.class == kaVar.getClass()) {
                wr7 wr7Var = (wr7) kaVar;
                if (this.c == wr7Var.c && this.d == wr7Var.d && this.h == wr7Var.h && this.i == wr7Var.i && Objects.equals(this.e, wr7Var.e) && Objects.equals(this.f, wr7Var.f) && this.g == wr7Var.g) {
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
            if (obj != null && wr7.class == obj.getClass()) {
                wr7 wr7Var = (wr7) obj;
                if (this.c == wr7Var.c && this.h == wr7Var.h) {
                    if (this.a != 8) {
                        if (this.d == wr7Var.d && Objects.equals(this.e, wr7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, wr7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == wr7Var.g) {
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
