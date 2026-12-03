package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class x8a {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && x8a.class == obj.getClass()) {
                x8a x8aVar = (x8a) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(x8aVar.c)) || Objects.equals(this.c, x8aVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != x8aVar.a || this.b != x8aVar.b || !z) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), Boolean.valueOf(this.b), this.c);
    }
}
