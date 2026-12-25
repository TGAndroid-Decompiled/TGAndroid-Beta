package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;
public final class x42 extends View {
    public final int a;
    public final ab3 b;
    public final fd5 c;
    public final fd5 d;
    public int e;
    public int f;

    public x42(Context context, int i, ab3 ab3Var) {
        super(context);
        this.c = new fd5(2);
        this.d = new fd5(2);
        this.e = -1;
        this.f = -1;
        this.b = ab3Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = b3d.a;
        ipd a = u2d.a(this);
        if (a != null) {
            return cn.J0(a, false).b;
        }
        return cn.m;
    }

    public final void a() {
        int width = getWidth();
        int statusBarInset = getStatusBarInset();
        if (width == this.e && statusBarInset == this.f) {
            return;
        }
        this.e = width;
        this.f = statusBarInset;
        fd5 fd5Var = this.c;
        fd5Var.c(cn.M(12.0f) + statusBarInset, 0);
        fd5Var.setBounds(0, 0, width, cn.M(52.0f) + statusBarInset);
        fd5 fd5Var2 = this.d;
        fd5Var2.c(statusBarInset / 3, 0);
        fd5Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        ab3 ab3Var = this.b;
        int q1 = d7c.q1(0.5f, d7c.u0(i, ab3Var));
        fd5 fd5Var = this.c;
        fd5Var.b(q1);
        fd5Var.draw(canvas);
        int q12 = d7c.q1(0.95f, d7c.u0(i, ab3Var));
        fd5 fd5Var2 = this.d;
        fd5Var2.b(q12);
        fd5Var2.draw(canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}
