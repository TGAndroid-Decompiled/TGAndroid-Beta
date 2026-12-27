package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class xc5 extends z71 {
    public final RectF p0;
    public boolean q0;
    public float r0;
    public final dh1 s0;

    public xc5(Context context, krd krdVar) {
        super(krdVar, context, true);
        this.p0 = new RectF();
        dh1 dh1Var = new dh1();
        this.s0 = dh1Var;
        dh1Var.n = 1.2f;
        dh1Var.k = false;
        dh1Var.m = 4.0f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.q0;
        float f = this.r0;
        if (z) {
            float f2 = f + 0.016f;
            this.r0 = f2;
            if (f2 > 3.0f) {
                this.q0 = false;
            }
        } else {
            float f3 = f - 0.016f;
            this.r0 = f3;
            if (f3 < 1.0f) {
                this.q0 = true;
            }
        }
        RectF rectF = this.p0;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        a29.d().f((-getMeasuredWidth()) * 0.1f * this.r0, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, an.M(8.0f), an.M(8.0f), a29.d().e());
        int measuredWidth = getMeasuredWidth();
        dh1 dh1Var = this.s0;
        dh1Var.f = measuredWidth;
        dh1Var.a(an.M(8.0f), canvas, rectF, null);
        super.onDraw(canvas);
        invalidate();
    }
}
