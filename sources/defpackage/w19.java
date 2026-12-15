package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
public final class w19 implements g55, p45 {
    public final tm0 a;

    public w19(tm0 tm0Var) {
        this.a = tm0Var;
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        b().J(f, f2, f3, f4, canvas);
    }

    @Override
    public final int a() {
        return ((p45) b()).a();
    }

    public final g55 b() {
        f55 f = o45.f();
        boolean z = f.a;
        tm0 tm0Var = this.a;
        if (!z) {
            return tm0Var.c;
        }
        if (f.b && Build.VERSION.SDK_INT >= 33) {
            return tm0Var.a;
        }
        return tm0Var.b;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((p45) b()).d(f, f2, i, canvas, rectF);
    }

    @Override
    public final int e() {
        return ((p45) b()).e();
    }

    @Override
    public final int f() {
        return ((p45) b()).f();
    }

    @Override
    public final boolean g() {
        g55 b = b();
        if ((b instanceof p45) && ((p45) b).g()) {
            return true;
        }
        return false;
    }
}
