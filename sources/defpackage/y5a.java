package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class y5a {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && y5a.class == obj.getClass()) {
                y5a y5aVar = (y5a) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(y5aVar.c)) || Objects.equals(this.c, y5aVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != y5aVar.a || this.b != y5aVar.b || !z) {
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
