package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class w07 {
    public z07 a;

    public w07(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new z07(str, i, i2);
                    return;
                } else {
                    this.a = new z07(str, i, i2);
                    return;
                }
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
        if (!(obj instanceof w07)) {
            return false;
        }
        return this.a.equals(((w07) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
