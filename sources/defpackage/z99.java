package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
public final class z99 implements cb5, la5 {
    public final ko0 a;

    public z99(ko0 ko0Var) {
        this.a = ko0Var;
    }

    @Override
    public final int a() {
        return ((la5) b()).a();
    }

    public final cb5 b() {
        bb5 f = ka5.f();
        boolean z = f.a;
        ko0 ko0Var = this.a;
        if (!z) {
            return ko0Var.c;
        }
        if (f.b && Build.VERSION.SDK_INT >= 33) {
            return ko0Var.a;
        }
        return ko0Var.b;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((la5) b()).d(f, f2, i, canvas, rectF);
    }

    @Override
    public final int e() {
        return ((la5) b()).e();
    }

    @Override
    public final int g() {
        return ((la5) b()).g();
    }

    @Override
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        b().h(f, f2, f3, f4, canvas);
    }

    @Override
    public final boolean i() {
        cb5 b = b();
        if ((b instanceof la5) && ((la5) b).i()) {
            return true;
        }
        return false;
    }
}
