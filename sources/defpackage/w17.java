package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class w17 {
    public a27 a;

    public w17(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    a27 a27Var = new a27(str, i, i2);
                    k65.b(i, i2, str);
                    this.a = a27Var;
                    return;
                }
                this.a = new a27(str, i, i2);
                return;
            }
            ue6.j("packageName should be nonempty");
            throw null;
        }
        s5d.j("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w17)) {
            return false;
        }
        return this.a.equals(((w17) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
