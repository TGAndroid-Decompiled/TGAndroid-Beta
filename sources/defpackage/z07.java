package defpackage;

import android.os.Bundle;
public final class z07 {
    public final Bundle a;
    public v17 b;

    public z07(v17 v17Var, boolean z) {
        if (v17Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = v17Var;
            bundle.putBundle("selector", v17Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        jh6.j("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            v17 b = v17.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = v17.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z07) {
            z07 z07Var = (z07) obj;
            a();
            v17 v17Var = this.b;
            z07Var.a();
            if (v17Var.equals(z07Var.b) && b() == z07Var.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        a();
        return this.b.hashCode() ^ b();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscoveryRequest{ selector=");
        a();
        sb.append(this.b);
        sb.append(", activeScan=");
        sb.append(b());
        sb.append(", isValid=");
        a();
        v17 v17Var = this.b;
        v17Var.a();
        sb.append(!v17Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
