package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class z27 {
    public c37 a;

    public z27(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new c37(str, i, i2);
                    return;
                } else {
                    this.a = new c37(str, i, i2);
                    return;
                }
            }
            zf6.i("packageName should be nonempty");
            throw null;
        }
        b8d.i("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z27)) {
            return false;
        }
        return this.a.equals(((z27) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
