package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;
public final class z42 extends View {
    public final int a;
    public final cb3 b;
    public final id5 c;
    public final id5 d;
    public int e;
    public int f;

    public z42(Context context, int i, cb3 cb3Var) {
        super(context);
        this.c = new id5(2);
        this.d = new id5(2);
        this.e = -1;
        this.f = -1;
        this.b = cb3Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = m4d.a;
        rqd a = f4d.a(this);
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
        id5 id5Var = this.c;
        id5Var.c(cn.M(12.0f) + statusBarInset, 0);
        id5Var.setBounds(0, 0, width, cn.M(52.0f) + statusBarInset);
        id5 id5Var2 = this.d;
        id5Var2.c(statusBarInset / 3, 0);
        id5Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        cb3 cb3Var = this.b;
        int q1 = l8c.q1(0.5f, l8c.u0(i, cb3Var));
        id5 id5Var = this.c;
        id5Var.b(q1);
        id5Var.draw(canvas);
        int q12 = l8c.q1(0.95f, l8c.u0(i, cb3Var));
        id5 id5Var2 = this.d;
        id5Var2.b(q12);
        id5Var2.draw(canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}
