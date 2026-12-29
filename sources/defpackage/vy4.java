package defpackage;

import android.text.TextUtils;
public final class vy4 extends cz4 {
    public final dz4 y;

    public vy4(dz4 dz4Var) {
        super(dz4Var);
        this.y = dz4Var;
    }

    @Override
    public final void F(boolean z) {
        dz4 dz4Var = this.y;
        r7 r7Var = dz4Var.K;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
        dz4Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        scb scbVar = this.y.s;
        if (isEmpty) {
            scbVar.setStickerType(11);
            scbVar.d.setText(fj6.M0(2131745289, null));
            return;
        }
        scbVar.setStickerType(1);
        scbVar.d.setText(fj6.a0(null, null, 2131747702, this.f));
    }
}
