package defpackage;

import android.text.TextUtils;
public final class wb3 {
    public final String a;
    public final er4 b;
    public final er4 c;
    public final byte d;
    public final int e;

    public wb3(String str, er4 er4Var, er4 er4Var2, int i, int i2) {
        boolean z;
        if (i != 0 && i2 != 0) {
            z = false;
        } else {
            z = true;
        }
        v2f.f(z);
        v2f.f(!TextUtils.isEmpty(str));
        this.a = str;
        er4Var.getClass();
        this.b = er4Var;
        er4Var2.getClass();
        this.c = er4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && wb3.class == obj.getClass()) {
                wb3 wb3Var = (wb3) obj;
                if (this.d == wb3Var.d && this.e == wb3Var.e && this.a.equals(wb3Var.a) && this.b.equals(wb3Var.b) && this.c.equals(wb3Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i = zt2.i((((527 + this.d) * 31) + this.e) * 31, 31, this.a);
        return this.c.hashCode() + ((this.b.hashCode() + i) * 31);
    }
}
