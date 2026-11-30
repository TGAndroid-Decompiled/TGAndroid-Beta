package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class xh5 extends g69 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = egc.a;
        d = "1";
        e = "2";
    }

    public xh5() {
        this.b = false;
        this.c = false;
    }

    @Override
    public final boolean b() {
        return this.b;
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(g69.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xh5) {
            xh5 xh5Var = (xh5) obj;
            if (this.c == xh5Var.c && this.b == xh5Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public xh5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
