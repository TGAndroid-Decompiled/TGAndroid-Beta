package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class y88 implements v79 {
    public final t98 a;

    public y88(t98 t98Var) {
        this.a = t98Var;
    }

    @Override
    public final void a(View view, k89 k89Var, boolean z, boolean z2) {
        qf7 qf7Var = new qf7(this, k89Var, view, (byte) 29);
        if (!z) {
            this.a.d0(qf7Var);
        } else {
            qf7Var.run();
        }
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c() {
        ((agb) this.a.G1).b(false);
        return false;
    }

    @Override
    public final boolean q() {
        return false;
    }

    @Override
    public final void n() {
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
