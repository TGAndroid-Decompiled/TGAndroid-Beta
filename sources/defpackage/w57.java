package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class w57 {
    public final Context a;
    public final j57 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public c67 h;
    public t57 i;
    public u57 j;
    public int f = 8388611;
    public final u57 k = new u57(this);

    public w57(Context context, j57 j57Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = j57Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final t57 a() {
        t57 t57Var = this.i;
        if (t57Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            v57.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                t57Var = new td1(context2, this.e, this.d, this.c);
            } else {
                t57Var = new uva(context2, this.b, this.e, this.d, this.c);
            }
            t57Var.l(this.b);
            t57Var.r(this.k);
            t57Var.n(this.e);
            t57Var.g(this.h);
            t57Var.o(this.g);
            t57Var.p(this.f);
            this.i = t57Var;
        }
        return t57Var;
    }

    public final boolean b() {
        t57 t57Var = this.i;
        if (t57Var != null && t57Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        u57 u57Var = this.j;
        if (u57Var != null) {
            u57Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        t57 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = pmc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            a.q(i);
            a.t(i2);
            int i4 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a.a = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        a.h();
    }
}
