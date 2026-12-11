package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class x37 {
    public a47 a;

    public x37(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new a47(str, i, i2);
                    return;
                } else {
                    this.a = new a47(str, i, i2);
                    return;
                }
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
        if (!(obj instanceof x37)) {
            return false;
        }
        return this.a.equals(((x37) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
