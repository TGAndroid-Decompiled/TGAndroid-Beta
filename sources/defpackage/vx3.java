package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class vx3 extends Dialog {
    public final hw0 a;

    public vx3(hw0 hw0Var, Context context) {
        super(context);
        this.a = hw0Var;
    }

    @Override
    public final void dismiss() {
        wx3 wx3Var = (wx3) this.a.b;
        wx3Var.a.m(false);
        wx3Var.a.f();
    }
}
