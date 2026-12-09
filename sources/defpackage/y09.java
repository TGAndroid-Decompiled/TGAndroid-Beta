package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
public final class y09 implements q45, z35 {
    public final sm0 a;

    public y09(sm0 sm0Var) {
        this.a = sm0Var;
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        b().J(f, f2, f3, f4, canvas);
    }

    @Override
    public final int a() {
        return ((z35) b()).a();
    }

    public final q45 b() {
        p45 f = y35.f();
        boolean z = f.a;
        sm0 sm0Var = this.a;
        if (!z) {
            return sm0Var.c;
        }
        if (f.b && Build.VERSION.SDK_INT >= 33) {
            return sm0Var.a;
        }
        return sm0Var.b;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((z35) b()).d(f, f2, i, canvas, rectF);
    }

    @Override
    public final int e() {
        return ((z35) b()).e();
    }

    @Override
    public final int f() {
        return ((z35) b()).f();
    }

    @Override
    public final boolean g() {
        q45 b = b();
        if ((b instanceof z35) && ((z35) b).g()) {
            return true;
        }
        return false;
    }
}
