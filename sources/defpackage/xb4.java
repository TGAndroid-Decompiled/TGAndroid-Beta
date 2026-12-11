package defpackage;

import android.text.TextUtils;
public final class xb4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (obj instanceof xb4) {
            xb4 xb4Var = (xb4) obj;
            if (this.a == xb4Var.a && this.b == xb4Var.b && this.d == xb4Var.d && TextUtils.equals(this.c, xb4Var.c)) {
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
