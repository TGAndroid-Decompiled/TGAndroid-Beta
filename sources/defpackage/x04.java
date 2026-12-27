package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class x04 extends Dialog {
    public final hx0 a;

    public x04(hx0 hx0Var, Context context) {
        super(context);
        this.a = hx0Var;
    }

    @Override
    public final void dismiss() {
        y04 y04Var = (y04) this.a.b;
        y04Var.a.m(false);
        y04Var.a.f();
    }
}
