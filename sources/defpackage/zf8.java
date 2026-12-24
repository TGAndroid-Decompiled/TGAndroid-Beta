package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class zf8 implements gf9 {
    public final vg8 a;

    public zf8(vg8 vg8Var) {
        this.a = vg8Var;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final void b(View view, vf9 vf9Var, boolean z, boolean z2) {
        vg8 vg8Var = this.a;
        if (!z) {
            vg8Var.X(new sj7(this, view, vf9Var, z, z2));
        } else {
            dk.X(vg8Var.d2, vg8Var.c1, 1, new xw1(this, z, vf9Var, view));
        }
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final boolean p() {
        return this.a.A0();
    }

    @Override
    public final void w(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        vg8 vg8Var = this.a;
        Paint paint = vg8Var.O1;
        eq eqVar = vg8Var.q1;
        float f4 = -f2;
        float f5 = -f3;
        eqVar.j(f4, f5, vg8Var.getMeasuredWidth() + f4, vg8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) eqVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        canvas.drawRect(rectF, (Paint) eqVar.a);
        canvas.drawRect(rectF, paint);
    }

    @Override
    public final void y() {
        ((hob) this.a.r1).b(false);
    }
}
