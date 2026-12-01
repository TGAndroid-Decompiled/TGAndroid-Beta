package defpackage;

import android.text.TextUtils;
public final class xa4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (obj instanceof xa4) {
            xa4 xa4Var = (xa4) obj;
            if (this.a == xa4Var.a && this.b == xa4Var.b && this.d == xa4Var.d && TextUtils.equals(this.c, xa4Var.c)) {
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
