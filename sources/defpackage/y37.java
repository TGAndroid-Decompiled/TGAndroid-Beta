package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class y37 {
    public c47 a;

    public y37(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    c47 c47Var = new c47(str, i, i2);
                    x85.b(i, i2, str);
                    this.a = c47Var;
                    return;
                }
                this.a = new c47(str, i, i2);
                return;
            }
            ih6.i("packageName should be nonempty");
            throw null;
        }
        t8d.i("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y37)) {
            return false;
        }
        return this.a.equals(((y37) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
