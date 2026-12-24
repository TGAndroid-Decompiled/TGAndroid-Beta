package defpackage;

import android.os.Bundle;
public final class x97 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public x97(w97 w97Var) {
        Bundle bundle;
        this.a = w97Var.a;
        this.b = w97Var.b;
        this.c = w97Var.c;
        this.d = w97Var.d;
        Bundle bundle2 = w97Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
