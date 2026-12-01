package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class y98 implements v89 {
    public final ua8 a;

    public y98(ua8 ua8Var) {
        this.a = ua8Var;
    }

    @Override
    public final void j(View view, k99 k99Var, boolean z, boolean z2) {
        yg7 yg7Var = new yg7(this, k99Var, view, (byte) 28);
        if (!z) {
            this.a.d0(yg7Var);
        } else {
            yg7Var.run();
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean l() {
        ((bhb) this.a.G1).b(false);
        return false;
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final void r() {
    }

    @Override
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
