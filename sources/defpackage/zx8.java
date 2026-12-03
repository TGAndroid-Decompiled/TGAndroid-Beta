package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
public final class zx8 implements x25, g25 {
    public final jm0 a;

    public zx8(jm0 jm0Var) {
        this.a = jm0Var;
    }

    @Override
    public final int a() {
        return ((g25) b()).a();
    }

    public final x25 b() {
        w25 f = f25.f();
        boolean z = f.a;
        jm0 jm0Var = this.a;
        if (!z) {
            return jm0Var.c;
        }
        if (f.b && Build.VERSION.SDK_INT >= 33) {
            return jm0Var.a;
        }
        return jm0Var.b;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((g25) b()).d(f, f2, i, canvas, rectF);
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        b().e(f, f2, f3, f4, canvas);
    }

    @Override
    public final int f() {
        return ((g25) b()).f();
    }

    @Override
    public final int g() {
        return ((g25) b()).g();
    }

    @Override
    public final boolean h() {
        x25 b = b();
        if ((b instanceof g25) && ((g25) b).h()) {
            return true;
        }
        return false;
    }
}
