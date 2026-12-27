package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
public final class yj5 extends Paint {
    public final pl5 a;

    public yj5(pl5 pl5Var) {
        this.a = pl5Var;
    }

    @Override
    public final void setAlpha(int i) {
        super.setAlpha(i);
        ViewGroup viewGroup = this.a.b;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }
}
