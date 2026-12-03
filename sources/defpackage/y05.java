package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
public final class y05 extends cm {
    public final z05 N;

    public y05(z05 z05Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = z05Var;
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
