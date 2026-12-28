package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class z45 extends y5f {
    public final xz2 f0;
    public gkc g0;

    public z45(Context context) {
        super(context, 0, 0, false);
        this.f0 = new xz2(context);
    }

    public gkc getPrepaidGiveaway() {
        return this.g0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.W) {
            if (ki6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ki6.a0) {
                i = nm.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, aje.h0);
        }
    }

    public void setImage(gkc gkcVar) {
        this.g0 = gkcVar;
        boolean z = gkcVar instanceof ikc;
        xz2 xz2Var = this.f0;
        sd0 sd0Var = this.I;
        if (z) {
            sd0Var.f(26);
            String valueOf = String.valueOf(((ikc) gkcVar).stars / 500);
            xz2Var.c = valueOf;
            xz2Var.e = xz2Var.b.measureText(valueOf);
            xz2Var.invalidateSelf();
        } else if (gkcVar instanceof hkc) {
            sd0Var.f(16);
            int i = ((hkc) gkcVar).months;
            if (i == 12) {
                sd0Var.h(-31392, -2796986);
            } else if (i == 6) {
                sd0Var.h(-10703110, -12481584);
            } else {
                sd0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(mp0.h() * gkcVar.quantity);
            xz2Var.c = valueOf2;
            xz2Var.e = xz2Var.b.measureText(valueOf2);
            xz2Var.invalidateSelf();
        }
        this.b.i(xz2Var);
    }
}
