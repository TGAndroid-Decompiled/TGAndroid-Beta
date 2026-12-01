package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class x57 {
    public final Context a;
    public final k57 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public d67 h;
    public u57 i;
    public v57 j;
    public int f = 8388611;
    public final v57 k = new v57(this);

    public x57(Context context, k57 k57Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = k57Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final u57 a() {
        u57 u57Var = this.i;
        if (u57Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            w57.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                u57Var = new td1(context2, this.e, this.d, this.c);
            } else {
                u57Var = new tva(context2, this.b, this.e, this.d, this.c);
            }
            u57Var.l(this.b);
            u57Var.r(this.k);
            u57Var.n(this.e);
            u57Var.g(this.h);
            u57Var.o(this.g);
            u57Var.p(this.f);
            this.i = u57Var;
        }
        return u57Var;
    }

    public final boolean b() {
        u57 u57Var = this.i;
        if (u57Var != null && u57Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        v57 v57Var = this.j;
        if (v57Var != null) {
            v57Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        u57 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = lmc.a;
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
