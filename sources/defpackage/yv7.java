package defpackage;

import j$.util.Objects;
public final class yv7 extends ka {
    public int c;
    public int d;
    public String e;
    public String f;
    public dw7 g;
    public int h;
    public boolean i;

    public static yv7 b(int i, String str, boolean z) {
        ?? kaVar = new ka(1, true);
        kaVar.c = i;
        kaVar.e = str;
        kaVar.i = z;
        return kaVar;
    }

    public static yv7 c(int i, String str, String str2) {
        ?? kaVar = new ka(5, true);
        kaVar.c = i;
        kaVar.e = str;
        kaVar.f = str2;
        return kaVar;
    }

    public static yv7 d(int i, String str) {
        ?? kaVar = new ka(4, true);
        kaVar.c = i;
        kaVar.e = str;
        return kaVar;
    }

    @Override
    public final boolean a(ka kaVar) {
        if (this != kaVar) {
            if (yv7.class == kaVar.getClass()) {
                yv7 yv7Var = (yv7) kaVar;
                if (this.c == yv7Var.c && this.d == yv7Var.d && this.h == yv7Var.h && this.i == yv7Var.i && Objects.equals(this.e, yv7Var.e) && Objects.equals(this.f, yv7Var.f) && this.g == yv7Var.g) {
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
            if (obj != null && yv7.class == obj.getClass()) {
                yv7 yv7Var = (yv7) obj;
                if (this.c == yv7Var.c && this.h == yv7Var.h) {
                    if (this.a != 8) {
                        if (this.d == yv7Var.d && Objects.equals(this.e, yv7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, yv7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == yv7Var.g) {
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
