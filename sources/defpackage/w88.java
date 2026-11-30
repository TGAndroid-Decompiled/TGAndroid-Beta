package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class w88 implements v79 {
    public final t98 a;

    public w88(t98 t98Var) {
        this.a = t98Var;
    }

    @Override
    public final void a(View view, k89 k89Var, boolean z, boolean z2) {
        t98 t98Var = this.a;
        if (!z) {
            t98Var.d0(new vd7(this, view, k89Var, z, z2));
        } else {
            jj.X(t98Var.s2, t98Var.r1, 1, new zv1(this, z, k89Var, view));
        }
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c() {
        return this.a.G0();
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        t98 t98Var = this.a;
        Paint paint = t98Var.d2;
        ep epVar = t98Var.F1;
        float f4 = -f2;
        float f5 = -f3;
        epVar.j(f4, f5, t98Var.getMeasuredWidth() + f4, t98Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) epVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        canvas.drawRect(rectF, (Paint) epVar.a);
        canvas.drawRect(rectF, paint);
    }

    @Override
    public final void n() {
        ((agb) this.a.G1).b(false);
    }

    @Override
    public final boolean q() {
        return false;
    }
}
