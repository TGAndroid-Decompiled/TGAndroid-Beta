package defpackage;

import android.text.TextUtils;
public final class wa4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (obj instanceof wa4) {
            wa4 wa4Var = (wa4) obj;
            if (this.a == wa4Var.a && this.b == wa4Var.b && this.d == wa4Var.d && TextUtils.equals(this.c, wa4Var.c)) {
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
