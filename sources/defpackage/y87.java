package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class y87 {
    public final Context a;
    public final l87 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public e97 h;
    public v87 i;
    public w87 j;
    public int f = 8388611;
    public final w87 k = new w87(this);

    public y87(Context context, l87 l87Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = l87Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final v87 a() {
        v87 v87Var = this.i;
        if (v87Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            x87.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                v87Var = new te1(context2, this.e, this.d, this.c);
            } else {
                v87Var = new n0b(context2, this.b, this.e, this.d, this.c);
            }
            v87Var.l(this.b);
            v87Var.r(this.k);
            v87Var.n(this.e);
            v87Var.h(this.h);
            v87Var.o(this.g);
            v87Var.p(this.f);
            this.i = v87Var;
        }
        return v87Var;
    }

    public final boolean b() {
        v87 v87Var = this.i;
        if (v87Var != null && v87Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        w87 w87Var = this.j;
        if (w87Var != null) {
            w87Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        v87 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = trc.a;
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
