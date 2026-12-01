package defpackage;

import android.content.Context;
public final class y90 extends e33 {
    public final Context a;
    public final rk2 b;
    public final rk2 c;
    public final String d;

    public y90(Context context, rk2 rk2Var, rk2 rk2Var2, String str) {
        if (context != null) {
            this.a = context;
            if (rk2Var != null) {
                this.b = rk2Var;
                if (rk2Var2 != null) {
                    this.c = rk2Var2;
                    if (str != null) {
                        this.d = str;
                        return;
                    } else {
                        u5d.j("Null backendName");
                        throw null;
                    }
                }
                u5d.j("Null monotonicClock");
                throw null;
            }
            u5d.j("Null wallClock");
            throw null;
        }
        u5d.j("Null applicationContext");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e33) {
            y90 y90Var = (y90) ((e33) obj);
            if (this.a.equals(y90Var.a) && this.b.equals(y90Var.b) && this.c.equals(y90Var.c) && this.d.equals(y90Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return m00.k(sb, this.d, "}");
    }
}
