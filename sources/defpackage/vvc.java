package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class vvc extends View {
    public final cwc a;

    public vvc(cwc cwcVar, Context context) {
        super(context);
        this.a = cwcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        cwc cwcVar = this.a;
        if (cwcVar.Z0 > 0.0f) {
            boolean z = cwcVar.Y0;
            float f4 = cwcVar.V0;
            if (z) {
                pow = yqb.B(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = cwcVar.Y0;
            if (!z2 && pow < 1.0f) {
                f = cwcVar.Z0 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            bwc bwcVar = cwcVar.T0;
            if (bwcVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                cwcVar.t(canvas2, bwcVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            bwc bwcVar2 = cwcVar.U0;
            if (bwcVar2 != null) {
                if (cwcVar.Y0) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                cwcVar.t(canvas2, bwcVar2, f2, f5, false);
            }
        }
    }
}
