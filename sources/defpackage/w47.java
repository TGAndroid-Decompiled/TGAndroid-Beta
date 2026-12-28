package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class w47 {
    public z47 a;

    public w47(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new z47(str, i, i2);
                    return;
                } else {
                    this.a = new z47(str, i, i2);
                    return;
                }
            }
            ji6.l("packageName should be nonempty");
            throw null;
        }
        i1g.h("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w47)) {
            return false;
        }
        return this.a.equals(((w47) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
