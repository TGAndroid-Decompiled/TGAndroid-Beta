package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class wz6 {
    public a07 a;

    public wz6(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    a07 a07Var = new a07(str, i, i2);
                    i45.b(i, i2, str);
                    this.a = a07Var;
                    return;
                }
                this.a = new a07(str, i, i2);
                return;
            }
            kr5.i("packageName should be nonempty");
            throw null;
        }
        m6d.h("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wz6)) {
            return false;
        }
        return this.a.equals(((wz6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
