package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class xyc extends View {
    public final ezc a;

    public xyc(ezc ezcVar, Context context) {
        super(context);
        this.a = ezcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        ezc ezcVar = this.a;
        if (ezcVar.Z0 > 0.0f) {
            boolean z = ezcVar.Y0;
            float f4 = ezcVar.V0;
            if (z) {
                pow = zzb.z(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = ezcVar.Y0;
            if (!z2 && pow < 1.0f) {
                f = ezcVar.Z0 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            dzc dzcVar = ezcVar.T0;
            if (dzcVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                ezcVar.t(canvas2, dzcVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            dzc dzcVar2 = ezcVar.U0;
            if (dzcVar2 != null) {
                if (ezcVar.Y0) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                ezcVar.t(canvas2, dzcVar2, f2, f5, false);
            }
        }
    }
}
