package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class z77 {
    public final Context a;
    public final m77 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public f87 h;
    public w77 i;
    public x77 j;
    public int f = 8388611;
    public final x77 k = new x77(this);

    public z77(Context context, m77 m77Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = m77Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final w77 a() {
        w77 w77Var = this.i;
        if (w77Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            y77.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                w77Var = new pe1(context2, this.e, this.d, this.c);
            } else {
                w77Var = new zya(context2, this.b, this.e, this.d, this.c);
            }
            w77Var.l(this.b);
            w77Var.r(this.k);
            w77Var.n(this.e);
            w77Var.h(this.h);
            w77Var.o(this.g);
            w77Var.p(this.f);
            this.i = w77Var;
        }
        return w77Var;
    }

    public final boolean b() {
        w77 w77Var = this.i;
        if (w77Var != null && w77Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        x77 x77Var = this.j;
        if (x77Var != null) {
            x77Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        w77 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = qpc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            a.q(i);
            a.t(i2);
            int i4 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a.a = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        a.f();
    }
}
