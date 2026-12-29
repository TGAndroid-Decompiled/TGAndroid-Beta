package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class wx3 extends Dialog {
    public final hw0 a;

    public wx3(hw0 hw0Var, Context context) {
        super(context);
        this.a = hw0Var;
    }

    @Override
    public final void dismiss() {
        xx3 xx3Var = (xx3) this.a.b;
        xx3Var.a.m(false);
        xx3Var.a.f();
    }
}
