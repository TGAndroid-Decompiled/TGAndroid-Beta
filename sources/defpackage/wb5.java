package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
public final class wb5 extends Paint {
    public final nd5 a;

    public wb5(nd5 nd5Var) {
        this.a = nd5Var;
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
