package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class wyc extends View {
    public final dzc a;

    public wyc(dzc dzcVar, Context context) {
        super(context);
        this.a = dzcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        dzc dzcVar = this.a;
        if (dzcVar.Z0 > 0.0f) {
            boolean z = dzcVar.Y0;
            float f4 = dzcVar.V0;
            if (z) {
                pow = ttb.B(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = dzcVar.Y0;
            if (!z2 && pow < 1.0f) {
                f = dzcVar.Z0 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            czc czcVar = dzcVar.T0;
            if (czcVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                dzcVar.t(canvas2, czcVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            czc czcVar2 = dzcVar.U0;
            if (czcVar2 != null) {
                if (dzcVar.Y0) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                dzcVar.t(canvas2, czcVar2, f2, f5, false);
            }
        }
    }
}
