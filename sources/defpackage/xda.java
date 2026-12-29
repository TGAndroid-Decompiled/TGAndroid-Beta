package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class xda extends eda {
    public final lmb R;
    public final dea S;

    public xda(dea deaVar, lmb lmbVar, Context context) {
        super(context);
        this.S = deaVar;
        this.R = lmbVar;
        this.x = -1;
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.M = new GestureDetector(new cda(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.L = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, so2.p(-16777216, 160)});
    }

    @Override
    public final void b(int i) {
        hmb hmbVar;
        dea deaVar = this.S;
        yda ydaVar = deaVar.I;
        if (!deaVar.x) {
            if (ydaVar.getCurrentItem() != i) {
                try {
                    ydaVar.x(i, false);
                } catch (Throwable th) {
                    ug4.g(th, true);
                    ydaVar.getAdapter().g();
                    ydaVar.x(i, false);
                }
            }
            lmb lmbVar = this.R;
            if (lmbVar.R0 != null && (hmbVar = lmbVar.x0) != null) {
                if (i < 10) {
                    hmbVar.c(false);
                } else if (i >= this.I.size() - 10) {
                    lmbVar.x0.c(true);
                }
            }
        }
    }
}
