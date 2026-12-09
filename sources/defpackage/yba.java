package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class yba extends fba {
    public final zkb O;
    public final eca P;

    public yba(eca ecaVar, zkb zkbVar, Context context) {
        super(context);
        this.P = ecaVar;
        this.O = zkbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new dba(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, vo2.o(-16777216, 160)});
    }

    @Override
    public final void b(int i) {
        vkb vkbVar;
        eca ecaVar = this.P;
        zba zbaVar = ecaVar.F;
        if (!ecaVar.x) {
            if (zbaVar.getCurrentItem() != i) {
                try {
                    zbaVar.x(i, false);
                } catch (Throwable th) {
                    mf4.g(th, true);
                    zbaVar.getAdapter().g();
                    zbaVar.x(i, false);
                }
            }
            zkb zkbVar = this.O;
            if (zkbVar.O0 != null && (vkbVar = zkbVar.u0) != null) {
                if (i < 10) {
                    vkbVar.h(false);
                } else if (i >= this.F.size() - 10) {
                    zkbVar.u0.h(true);
                }
            }
        }
    }
}
