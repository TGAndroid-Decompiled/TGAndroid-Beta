package defpackage;

import android.os.Bundle;
public final class vy6 {
    public final Bundle a;
    public rz6 b;

    public vy6(rz6 rz6Var, boolean z) {
        if (rz6Var != null) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = rz6Var;
            bundle.putBundle("selector", rz6Var.a);
            bundle.putBoolean("activeScan", z);
            return;
        }
        qf6.j("selector must not be null");
        throw null;
    }

    public final void a() {
        if (this.b == null) {
            rz6 b = rz6.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = rz6.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vy6) {
            vy6 vy6Var = (vy6) obj;
            a();
            rz6 rz6Var = this.b;
            vy6Var.a();
            if (rz6Var.equals(vy6Var.b) && b() == vy6Var.b()) {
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
        rz6 rz6Var = this.b;
        rz6Var.a();
        sb.append(!rz6Var.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
