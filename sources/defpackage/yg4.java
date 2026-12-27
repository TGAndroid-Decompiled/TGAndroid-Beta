package defpackage;

import android.text.TextUtils;
public final class yg4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (obj instanceof yg4) {
            yg4 yg4Var = (yg4) obj;
            if (this.a == yg4Var.a && this.b == yg4Var.b && this.d == yg4Var.d && TextUtils.equals(this.c, yg4Var.c)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.b * 7;
        return this.c.hashCode() + i + ((this.a ? 1 : 0) * 31) + (this.d ? 1 : 0) + 2;
    }
}
