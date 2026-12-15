package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class x47 {
    public b57 a;

    public x47(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    b57 b57Var = new b57(str, i, i2);
                    r95.b(i, i2, str);
                    this.a = b57Var;
                    return;
                }
                this.a = new b57(str, i, i2);
                return;
            }
            hi6.j("packageName should be nonempty");
            throw null;
        }
        zad.f("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x47)) {
            return false;
        }
        return this.a.equals(((x47) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
