package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
public final class xx8 implements v25, e25 {
    public final im0 a;

    public xx8(im0 im0Var) {
        this.a = im0Var;
    }

    @Override
    public final int a() {
        return ((e25) b()).a();
    }

    public final v25 b() {
        u25 f = d25.f();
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
        ((e25) b()).d(f, f2, i, canvas, rectF);
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        b().e(f, f2, f3, f4, canvas);
    }

    @Override
    public final int f() {
        return ((e25) b()).f();
    }

    @Override
    public final int g() {
        return ((e25) b()).g();
    }

    @Override
    public final boolean h() {
        v25 b = b();
        if ((b instanceof e25) && ((e25) b).h()) {
            return true;
        }
        return false;
    }
}
