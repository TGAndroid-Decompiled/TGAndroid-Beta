package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class y47 {
    public b57 a;

    public y47(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new b57(str, i, i2);
                    return;
                } else {
                    this.a = new b57(str, i, i2);
                    return;
                }
            }
            ji6.j("packageName should be nonempty");
            throw null;
        }
        bbd.f("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y47)) {
            return false;
        }
        return this.a.equals(((y47) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
