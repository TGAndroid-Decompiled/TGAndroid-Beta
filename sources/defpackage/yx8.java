package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
public final class yx8 implements w25, f25 {
    public final im0 a;

    public yx8(im0 im0Var) {
        this.a = im0Var;
    }

    @Override
    public final int a() {
        return ((f25) b()).a();
    }

    public final w25 b() {
        v25 f = e25.f();
        boolean z = f.a;
        im0 im0Var = this.a;
        if (!z) {
            return im0Var.c;
        }
        if (f.b && Build.VERSION.SDK_INT >= 33) {
            return im0Var.a;
        }
        return im0Var.b;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((f25) b()).d(f, f2, i, canvas, rectF);
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        b().e(f, f2, f3, f4, canvas);
    }

    @Override
    public final int f() {
        return ((f25) b()).f();
    }

    @Override
    public final int g() {
        return ((f25) b()).g();
    }

    @Override
    public final boolean h() {
        w25 b = b();
        if ((b instanceof f25) && ((f25) b).h()) {
            return true;
        }
        return false;
    }
}
