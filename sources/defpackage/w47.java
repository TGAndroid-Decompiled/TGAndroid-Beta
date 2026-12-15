package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class w47 {
    public a57 a;

    public w47(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    a57 a57Var = new a57(str, i, i2);
                    q95.b(i, i2, str);
                    this.a = a57Var;
                    return;
                }
                this.a = new a57(str, i, i2);
                return;
            }
            gi6.j("packageName should be nonempty");
            throw null;
        }
        xad.f("package shouldn't be null");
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
