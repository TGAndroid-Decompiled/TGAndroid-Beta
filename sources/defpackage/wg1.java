package defpackage;

import android.os.Bundle;
public final class wg1 extends ov1 {
    public final yx0 Nd;

    public wg1(Bundle bundle, yx0 yx0Var) {
        super(bundle);
        this.Nd = yx0Var;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yx0 yx0Var = this.Nd;
        yx0Var.U(null);
        yx0Var.show();
    }
}
