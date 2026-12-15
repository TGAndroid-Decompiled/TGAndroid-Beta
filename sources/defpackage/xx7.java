package defpackage;

import j$.util.Objects;
public final class xx7 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public cy7 g;
    public int h;
    public boolean i;

    public static xx7 b(int i, String str, boolean z) {
        ?? naVar = new na(1, true);
        naVar.c = i;
        naVar.e = str;
        naVar.i = z;
        return naVar;
    }

    public static xx7 c(int i, String str, String str2) {
        ?? naVar = new na(5, true);
        naVar.c = i;
        naVar.e = str;
        naVar.f = str2;
        return naVar;
    }

    public static xx7 d(int i, String str) {
        ?? naVar = new na(4, true);
        naVar.c = i;
        naVar.e = str;
        return naVar;
    }

    @Override
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (xx7.class == naVar.getClass()) {
                xx7 xx7Var = (xx7) naVar;
                if (this.c == xx7Var.c && this.d == xx7Var.d && this.h == xx7Var.h && this.i == xx7Var.i && Objects.equals(this.e, xx7Var.e) && Objects.equals(this.f, xx7Var.f) && this.g == xx7Var.g) {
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
            if (obj != null && xx7.class == obj.getClass()) {
                xx7 xx7Var = (xx7) obj;
                if (this.c == xx7Var.c && this.h == xx7Var.h) {
                    if (this.a != 8) {
                        if (this.d == xx7Var.d && Objects.equals(this.e, xx7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, xx7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == xx7Var.g) {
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
