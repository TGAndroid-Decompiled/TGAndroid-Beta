package defpackage;

import android.os.Bundle;
public final class w37 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public w37(v37 v37Var) {
        Bundle bundle;
        this.a = v37Var.a;
        this.b = v37Var.b;
        this.c = v37Var.c;
        this.d = v37Var.d;
        Bundle bundle2 = v37Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
