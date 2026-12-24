package defpackage;

import j$.util.Objects;
public final class y91 extends na {
    public final int c;
    public String d;
    public String e;
    public int f;
    public long g;
    public int h;
    public boolean i;
    public boolean j;

    public y91(int i, String str) {
        super(i, true);
        this.c = -1;
        this.d = str;
    }

    public static y91 b(int i, long j, String str, int i2) {
        y91 y91Var = new y91(11);
        y91Var.f = i;
        y91Var.d = str;
        y91Var.g = j;
        y91Var.h = i2;
        y91Var.j = false;
        return y91Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && y91.class == obj.getClass()) {
                y91 y91Var = (y91) obj;
                int i = this.a;
                if (i == y91Var.a) {
                    if (i != 9 && i != 10 && i != 8 && i != 4 && i != 2 && i != 0 && i != 13) {
                        if (i == 3) {
                            return Objects.equals(this.d, y91Var.d);
                        }
                        if (i == 1) {
                            return Objects.equals(this.e, y91Var.e);
                        }
                        if (i == 11) {
                            if (this.f != y91Var.f || this.g != y91Var.g) {
                                return false;
                            }
                        } else if (i != 7 || this.c != y91Var.c) {
                            return false;
                        }
                    }
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public y91(int i, int i2) {
        super(7, true);
        this.c = i;
    }

    public y91(int i) {
        super(i, true);
        this.c = -1;
    }
}
