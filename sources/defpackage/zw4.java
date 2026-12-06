package defpackage;

import android.text.TextUtils;
public final class zw4 extends gx4 {
    public final hx4 y;

    public zw4(hx4 hx4Var) {
        super(hx4Var);
        this.y = hx4Var;
    }

    @Override
    public final void F(boolean z) {
        hx4 hx4Var = this.y;
        t7 t7Var = hx4Var.H;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        hx4Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        pab pabVar = this.y.s;
        if (isEmpty) {
            pabVar.setStickerType(11);
            pabVar.d.setText(fg6.M0(2131745433, null));
            return;
        }
        pabVar.setStickerType(1);
        pabVar.d.setText(fg6.a0(null, null, 2131747845, this.f));
    }
}
