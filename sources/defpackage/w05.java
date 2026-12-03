package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
public final class w05 extends bm {
    public final x05 N;

    public w05(x05 x05Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = x05Var;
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
