package defpackage;

import j$.util.Objects;
public final class w61 extends ja {
    public final int c;
    public String d;
    public String e;
    public int f;
    public long g;
    public int h;
    public boolean i;
    public boolean j;

    public w61(int i, String str) {
        super(i, true);
        this.c = -1;
        this.d = str;
    }

    public static w61 b(int i, long j, String str, int i2) {
        w61 w61Var = new w61(11);
        w61Var.f = i;
        w61Var.d = str;
        w61Var.g = j;
        w61Var.h = i2;
        w61Var.j = false;
        return w61Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && w61.class == obj.getClass()) {
                w61 w61Var = (w61) obj;
                int i = this.a;
                if (i == w61Var.a) {
                    if (i != 9 && i != 10 && i != 8 && i != 4 && i != 2 && i != 0 && i != 13) {
                        if (i == 3) {
                            return Objects.equals(this.d, w61Var.d);
                        }
                        if (i == 1) {
                            return Objects.equals(this.e, w61Var.e);
                        }
                        if (i == 11) {
                            if (this.f != w61Var.f || this.g != w61Var.g) {
                                return false;
                            }
                        } else if (i != 7 || this.c != w61Var.c) {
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

    public w61(int i, int i2) {
        super(7, true);
        this.c = i;
    }

    public w61(int i) {
        super(i, true);
        this.c = -1;
    }
}
