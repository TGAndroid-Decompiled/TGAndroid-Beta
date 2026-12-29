package defpackage;

import android.os.Bundle;
public final class z37 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public z37(y37 y37Var) {
        Bundle bundle;
        this.a = y37Var.a;
        this.b = y37Var.b;
        this.c = y37Var.c;
        this.d = y37Var.d;
        Bundle bundle2 = y37Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
