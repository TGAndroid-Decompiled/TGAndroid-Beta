package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class xxc extends View {
    public final eyc a;

    public xxc(eyc eycVar, Context context) {
        super(context);
        this.a = eycVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        eyc eycVar = this.a;
        if (eycVar.Z0 > 0.0f) {
            boolean z = eycVar.Y0;
            float f4 = eycVar.V0;
            if (z) {
                pow = ksb.B(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = eycVar.Y0;
            if (!z2 && pow < 1.0f) {
                f = eycVar.Z0 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            dyc dycVar = eycVar.T0;
            if (dycVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                eycVar.t(canvas2, dycVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            dyc dycVar2 = eycVar.U0;
            if (dycVar2 != null) {
                if (eycVar.Y0) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                eycVar.t(canvas2, dycVar2, f2, f5, false);
            }
        }
    }
}
