package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class zt1 extends qhc {
    public final wx1 e;

    public zt1(wx1 wx1Var, Context context, int i, z6c z6cVar) {
        super(i, z6cVar, context);
        this.e = wx1Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() != 0.0f) {
            wx1 wx1Var = this.e;
            aVar = ((e) wx1Var).actionBar;
            if (!aVar.E() && !wx1Var.j8()) {
                return super.onTouchEvent(motionEvent);
            }
            return false;
        }
        return false;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
