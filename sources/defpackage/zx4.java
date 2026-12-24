package defpackage;

import android.text.TextUtils;
public final class zx4 extends gy4 {
    public final hy4 y;

    public zx4(hy4 hy4Var) {
        super(hy4Var);
        this.y = hy4Var;
    }

    @Override
    public final void F(boolean z) {
        hy4 hy4Var = this.y;
        t7 t7Var = hy4Var.H;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        hy4Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        teb tebVar = this.y.s;
        if (isEmpty) {
            tebVar.setStickerType(11);
            tebVar.d.setText(wi6.M0(2131745350, null));
            return;
        }
        tebVar.setStickerType(1);
        tebVar.d.setText(wi6.a0(null, null, 2131747763, this.f));
    }
}
