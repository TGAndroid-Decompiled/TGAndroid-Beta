package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class y47 {
    public final Context a;
    public final l47 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public e57 h;
    public v47 i;
    public w47 j;
    public int f = 8388611;
    public final w47 k = new w47(this);

    public y47(Context context, l47 l47Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = l47Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final v47 a() {
        v47 v47Var = this.i;
        if (v47Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            x47.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                v47Var = new hd1(context2, this.e, this.d, this.c);
            } else {
                v47Var = new pua(context2, this.b, this.e, this.d, this.c);
            }
            v47Var.l(this.b);
            v47Var.r(this.k);
            v47Var.n(this.e);
            v47Var.h(this.h);
            v47Var.o(this.g);
            v47Var.p(this.f);
            this.i = v47Var;
        }
        return v47Var;
    }

    public final boolean b() {
        v47 v47Var = this.i;
        if (v47Var != null && v47Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        w47 w47Var = this.j;
        if (w47Var != null) {
            w47Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        v47 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = hlc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            a.q(i);
            a.t(i2);
            int i4 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a.a = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        a.g();
    }
}
