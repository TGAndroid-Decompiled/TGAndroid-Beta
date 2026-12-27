package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class z97 {
    public final tb7 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final y97 e;
    public final Bundle f;

    public z97(tb7 tb7Var, int i, int i2, boolean z, y97 y97Var, Bundle bundle) {
        this.a = tb7Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = y97Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z97)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        z97 z97Var = (z97) obj;
        y97 y97Var = z97Var.e;
        y97 y97Var2 = this.e;
        if (y97Var2 == null && y97Var == null) {
            return this.a.equals(z97Var.a);
        }
        return Objects.equals(y97Var2, y97Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        tb7 tb7Var = this.a;
        sb.append(tb7Var.a.a);
        sb.append(", uid=");
        return ayb.j(sb, tb7Var.a.c, "}");
    }
}
