package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class x07 {
    public b17 a;

    public x07(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    b17 b17Var = new b17(str, i, i2);
                    m55.b(i, i2, str);
                    this.a = b17Var;
                    return;
                }
                this.a = new b17(str, i, i2);
                return;
            }
            wd6.i("packageName should be nonempty");
            throw null;
        }
        p4d.j("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x07)) {
            return false;
        }
        return this.a.equals(((x07) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
