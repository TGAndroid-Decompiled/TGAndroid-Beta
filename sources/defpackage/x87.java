package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class x87 {
    public final Context a;
    public final k87 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public d97 h;
    public u87 i;
    public v87 j;
    public int f = 8388611;
    public final v87 k = new v87(this);

    public x87(Context context, k87 k87Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = k87Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final u87 a() {
        u87 u87Var = this.i;
        if (u87Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            w87.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                u87Var = new te1(context2, this.e, this.d, this.c);
            } else {
                u87Var = new m0b(context2, this.b, this.e, this.d, this.c);
            }
            u87Var.l(this.b);
            u87Var.r(this.k);
            u87Var.n(this.e);
            u87Var.h(this.h);
            u87Var.o(this.g);
            u87Var.p(this.f);
            this.i = u87Var;
        }
        return u87Var;
    }

    public final boolean b() {
        u87 u87Var = this.i;
        if (u87Var != null && u87Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        v87 v87Var = this.j;
        if (v87Var != null) {
            v87Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        u87 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = rrc.a;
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
