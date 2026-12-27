package defpackage;

import android.text.TextUtils;
public final class xe3 {
    public final String a;
    public final cx4 b;
    public final cx4 c;
    public final byte d;
    public final int e;

    public xe3(String str, cx4 cx4Var, cx4 cx4Var2, int i, int i2) {
        boolean z;
        if (i != 0 && i2 != 0) {
            z = false;
        } else {
            z = true;
        }
        i4h.f(z);
        i4h.f(!TextUtils.isEmpty(str));
        this.a = str;
        cx4Var.getClass();
        this.b = cx4Var;
        cx4Var2.getClass();
        this.c = cx4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && xe3.class == obj.getClass()) {
                xe3 xe3Var = (xe3) obj;
                if (this.d == xe3Var.d && this.e == xe3Var.e && this.a.equals(xe3Var.a) && this.b.equals(xe3Var.b) && this.c.equals(xe3Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int k = sw2.k((((527 + this.d) * 31) + this.e) * 31, 31, this.a);
        return this.c.hashCode() + ((this.b.hashCode() + k) * 31);
    }
}
