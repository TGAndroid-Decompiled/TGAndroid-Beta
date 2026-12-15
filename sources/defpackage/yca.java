package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class yca extends fca {
    public final nmb O;
    public final eda P;

    public yca(eda edaVar, nmb nmbVar, Context context) {
        super(context);
        this.P = edaVar;
        this.O = nmbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new dca(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, hp2.o(-16777216, 160)});
    }

    @Override
    public final void b(int i) {
        jmb jmbVar;
        eda edaVar = this.P;
        zca zcaVar = edaVar.F;
        if (!edaVar.x) {
            if (zcaVar.getCurrentItem() != i) {
                try {
                    zcaVar.x(i, false);
                } catch (Throwable th) {
                    bg4.g(th, true);
                    zcaVar.getAdapter().g();
                    zcaVar.x(i, false);
                }
            }
            nmb nmbVar = this.O;
            if (nmbVar.O0 != null && (jmbVar = nmbVar.u0) != null) {
                if (i < 10) {
                    jmbVar.i(false);
                } else if (i >= this.F.size() - 10) {
                    nmbVar.u0.i(true);
                }
            }
        }
    }
}
