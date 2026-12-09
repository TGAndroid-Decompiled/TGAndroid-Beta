package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class zhb extends hib {
    public final fib N;

    public zhb(fib fibVar, Context context, iwb iwbVar, vhb vhbVar) {
        super(context, iwbVar, vhbVar);
        this.N = fibVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        fib fibVar = this.N;
        bb5 bb5Var = fibVar.E;
        float y = getY();
        FrameLayout frameLayout = fibVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        bb5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        fib fibVar = this.N;
        bb5 bb5Var = fibVar.E;
        float y = getY();
        FrameLayout frameLayout = fibVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        bb5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
