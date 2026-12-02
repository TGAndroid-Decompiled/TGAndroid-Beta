package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
public final class x05 extends bm {
    public final y05 N;

    public x05(y05 y05Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = y05Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.N;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
