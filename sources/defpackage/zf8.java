package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class zf8 implements me9 {
    public final tg8 a;

    public zf8(tg8 tg8Var) {
        this.a = tg8Var;
    }

    @Override
    public final void B(View view, af9 af9Var, boolean z, boolean z2) {
        s28 s28Var = new s28(this, af9Var, view, (byte) 12);
        if (!z) {
            this.a.X(s28Var);
        } else {
            s28Var.run();
        }
    }

    @Override
    public final boolean J() {
        return true;
    }

    @Override
    public final boolean L() {
        ((cmb) this.a.u1).b(false);
        return false;
    }

    @Override
    public final boolean n0() {
        return false;
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void a0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
