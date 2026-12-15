package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class zca extends gca {
    public final qmb O;
    public final fda P;

    public zca(fda fdaVar, qmb qmbVar, Context context) {
        super(context);
        this.P = fdaVar;
        this.O = qmbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new eca(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, hp2.o(-16777216, 160)});
    }

    @Override
    public final void b(int i) {
        mmb mmbVar;
        fda fdaVar = this.P;
        ada adaVar = fdaVar.F;
        if (!fdaVar.x) {
            if (adaVar.getCurrentItem() != i) {
                try {
                    adaVar.x(i, false);
                } catch (Throwable th) {
                    cg4.g(th, true);
                    adaVar.getAdapter().g();
                    adaVar.x(i, false);
                }
            }
            qmb qmbVar = this.O;
            if (qmbVar.O0 != null && (mmbVar = qmbVar.u0) != null) {
                if (i < 10) {
                    mmbVar.i(false);
                } else if (i >= this.F.size() - 10) {
                    qmbVar.u0.i(true);
                }
            }
        }
    }
}
