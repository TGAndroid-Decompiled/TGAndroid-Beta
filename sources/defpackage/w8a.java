package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class w8a extends d8a {
    public final ohb O;
    public final c9a P;

    public w8a(c9a c9aVar, ohb ohbVar, Context context) {
        super(context);
        this.P = c9aVar;
        this.O = ohbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new b8a(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, yn2.o(-16777216, 160)});
    }

    @Override
    public final void b(int i) {
        khb khbVar;
        c9a c9aVar = this.P;
        x8a x8aVar = c9aVar.F;
        if (!c9aVar.x) {
            if (x8aVar.getCurrentItem() != i) {
                try {
                    x8aVar.x(i, false);
                } catch (Throwable th) {
                    zd4.g(th, true);
                    x8aVar.getAdapter().g();
                    x8aVar.x(i, false);
                }
            }
            ohb ohbVar = this.O;
            if (ohbVar.O0 != null && (khbVar = ohbVar.u0) != null) {
                if (i < 10) {
                    khbVar.j(false);
                } else if (i >= this.F.size() - 10) {
                    ohbVar.u0.j(true);
                }
            }
        }
    }
}
