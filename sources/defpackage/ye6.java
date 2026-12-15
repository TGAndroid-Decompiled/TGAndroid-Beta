package defpackage;

import android.text.TextUtils;
public final class ye6 extends na {
    public final String c;
    public final int d;
    public final int e;
    public final boolean f;

    public ye6(int i, int i2, int i3, int i4, String str) {
        super(i, false);
        this.c = str;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    public static ye6 b(int i, String str) {
        return new ye6(4, 0, i, 0, str);
    }

    public static ye6 c(int i, int i2, String str) {
        return new ye6(3, i, i2, 0, str);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ye6) {
                ye6 ye6Var = (ye6) obj;
                int i = ye6Var.a;
                int i2 = this.a;
                if (i == i2) {
                    if (i2 != 3 || ye6Var.d == this.d) {
                        if (i2 != 5 || ye6Var.f == this.f) {
                            if ((i2 != 3 && i2 != 4) || ye6Var.e == this.e) {
                                if ((i2 == 0 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) && !TextUtils.equals(ye6Var.c, this.c)) {
                                    return false;
                                }
                                return true;
                            }
                            return false;
                        }
                        return false;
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
