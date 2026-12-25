package defpackage;

import android.text.TextUtils;
public final class y25 extends f35 {
    public final g35 y;

    public y25(g35 g35Var) {
        super(g35Var);
        this.y = g35Var;
    }

    @Override
    public final void F(boolean z) {
        g35 g35Var = this.y;
        t7 t7Var = g35Var.K;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        g35Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        plb plbVar = this.y.s;
        if (isEmpty) {
            plbVar.setStickerType(11);
            plbVar.d.setText(uo6.M0(2131745322, null));
            return;
        }
        plbVar.setStickerType(1);
        plbVar.d.setText(uo6.a0(null, null, 2131747735, this.f));
    }
}
