package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class z47 {
    public d57 a;

    public z47(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    d57 d57Var = new d57(str, i, i2);
                    t95.b(i, i2, str);
                    this.a = d57Var;
                    return;
                }
                this.a = new d57(str, i, i2);
                return;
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
        if (!(obj instanceof z47)) {
            return false;
        }
        return this.a.equals(((z47) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
