package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class x27 {
    public final s47 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final w27 e;
    public final Bundle f;

    public x27(s47 s47Var, int i, int i2, boolean z, w27 w27Var, Bundle bundle) {
        this.a = s47Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = w27Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x27)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        x27 x27Var = (x27) obj;
        w27 w27Var = x27Var.e;
        w27 w27Var2 = this.e;
        if (w27Var2 == null && w27Var == null) {
            return this.a.equals(x27Var.a);
        }
        return Objects.equals(w27Var2, w27Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        s47 s47Var = this.a;
        sb.append(s47Var.a.a);
        sb.append(", uid=");
        return ms9.k(sb, s47Var.a.c, "}");
    }
}
