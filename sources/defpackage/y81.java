package defpackage;

import j$.util.Objects;
public final class y81 extends na {
    public final int c;
    public String d;
    public String e;
    public int f;
    public long g;
    public int h;
    public boolean i;
    public boolean j;

    public y81(int i, String str) {
        super(i, true);
        this.c = -1;
        this.d = str;
    }

    public static y81 b(int i, long j, String str, int i2) {
        y81 y81Var = new y81(11);
        y81Var.f = i;
        y81Var.d = str;
        y81Var.g = j;
        y81Var.h = i2;
        y81Var.j = false;
        return y81Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && y81.class == obj.getClass()) {
                y81 y81Var = (y81) obj;
                int i = this.a;
                if (i == y81Var.a) {
                    if (i != 9 && i != 10 && i != 8 && i != 4 && i != 2 && i != 0 && i != 13) {
                        if (i == 3) {
                            return Objects.equals(this.d, y81Var.d);
                        }
                        if (i == 1) {
                            return Objects.equals(this.e, y81Var.e);
                        }
                        if (i == 11) {
                            if (this.f != y81Var.f || this.g != y81Var.g) {
                                return false;
                            }
                        } else if (i != 7 || this.c != y81Var.c) {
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

    public y81(int i, int i2) {
        super(7, true);
        this.c = i;
    }

    public y81(int i) {
        super(i, true);
        this.c = -1;
    }
}
