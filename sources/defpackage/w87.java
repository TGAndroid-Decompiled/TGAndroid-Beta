package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class w87 {
    public final Context a;
    public final j87 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public c97 h;
    public t87 i;
    public u87 j;
    public int f = 8388611;
    public final u87 k = new u87(this);

    public w87(Context context, j87 j87Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = j87Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final t87 a() {
        t87 t87Var = this.i;
        if (t87Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            v87.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                t87Var = new ve1(context2, this.e, this.d, this.c);
            } else {
                t87Var = new vya(context2, this.b, this.e, this.d, this.c);
            }
            t87Var.l(this.b);
            t87Var.r(this.k);
            t87Var.n(this.e);
            t87Var.h(this.h);
            t87Var.o(this.g);
            t87Var.p(this.f);
            this.i = t87Var;
        }
        return t87Var;
    }

    public final boolean b() {
        t87 t87Var = this.i;
        if (t87Var != null && t87Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        u87 u87Var = this.j;
        if (u87Var != null) {
            u87Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        t87 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = fef.a;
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
