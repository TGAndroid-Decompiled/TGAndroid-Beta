package defpackage;

import j$.util.Objects;
public final class w91 extends na {
    public final int c;
    public String d;
    public String e;
    public int f;
    public long g;
    public int h;
    public boolean i;
    public boolean j;

    public w91(int i, String str) {
        super(i, true);
        this.c = -1;
        this.d = str;
    }

    public static w91 b(int i, long j, String str, int i2) {
        w91 w91Var = new w91(11);
        w91Var.f = i;
        w91Var.d = str;
        w91Var.g = j;
        w91Var.h = i2;
        w91Var.j = false;
        return w91Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && w91.class == obj.getClass()) {
                w91 w91Var = (w91) obj;
                int i = this.a;
                if (i == w91Var.a) {
                    if (i != 9 && i != 10 && i != 8 && i != 4 && i != 2 && i != 0 && i != 13) {
                        if (i == 3) {
                            return Objects.equals(this.d, w91Var.d);
                        }
                        if (i == 1) {
                            return Objects.equals(this.e, w91Var.e);
                        }
                        if (i == 11) {
                            if (this.f != w91Var.f || this.g != w91Var.g) {
                                return false;
                            }
                        } else if (i != 7 || this.c != w91Var.c) {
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

    public w91(int i, int i2) {
        super(7, true);
        this.c = i;
    }

    public w91(int i) {
        super(i, true);
        this.c = -1;
    }
}
