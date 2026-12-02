package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class y8a {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && y8a.class == obj.getClass()) {
                y8a y8aVar = (y8a) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(y8aVar.c)) || Objects.equals(this.c, y8aVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != y8aVar.a || this.b != y8aVar.b || !z) {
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
