package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class w37 {
    public final Context a;
    public final j37 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public c47 h;
    public t37 i;
    public u37 j;
    public int f = 8388611;
    public final u37 k = new u37(this);

    public w37(Context context, j37 j37Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = j37Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final t37 a() {
        t37 t37Var = this.i;
        if (t37Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            v37.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                t37Var = new hd1(context2, this.e, this.d, this.c);
            } else {
                t37Var = new hta(context2, this.b, this.e, this.d, this.c);
            }
            t37Var.l(this.b);
            t37Var.r(this.k);
            t37Var.n(this.e);
            t37Var.h(this.h);
            t37Var.o(this.g);
            t37Var.p(this.f);
            this.i = t37Var;
        }
        return t37Var;
    }

    public final boolean b() {
        t37 t37Var = this.i;
        if (t37Var != null && t37Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        u37 u37Var = this.j;
        if (u37Var != null) {
            u37Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        t37 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = zjc.a;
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
