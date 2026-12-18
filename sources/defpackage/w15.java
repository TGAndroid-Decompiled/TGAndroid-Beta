package defpackage;

import android.text.TextUtils;
public final class w15 extends d25 {
    public final e25 y;

    public w15(e25 e25Var) {
        super(e25Var);
        this.y = e25Var;
    }

    @Override
    public final void F(boolean z) {
        e25 e25Var = this.y;
        t7 t7Var = e25Var.K;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        e25Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        rkb rkbVar = this.y.s;
        if (isEmpty) {
            rkbVar.setStickerType(11);
            rkbVar.d.setText(on6.M0(2131745364, null));
            return;
        }
        rkbVar.setStickerType(1);
        rkbVar.d.setText(on6.a0(null, null, 2131747776, this.f));
    }
}
