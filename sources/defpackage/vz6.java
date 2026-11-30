package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class vz6 {
    public yz6 a;

    public vz6(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new yz6(str, i, i2);
                    return;
                } else {
                    this.a = new yz6(str, i, i2);
                    return;
                }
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
        if (!(obj instanceof vz6)) {
            return false;
        }
        return this.a.equals(((vz6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
