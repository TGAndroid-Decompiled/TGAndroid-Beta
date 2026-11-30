package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class wwc extends View {
    public final dxc a;

    public wwc(dxc dxcVar, Context context) {
        super(context);
        this.a = dxcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        dxc dxcVar = this.a;
        if (dxcVar.Z0 > 0.0f) {
            boolean z = dxcVar.Y0;
            float f4 = dxcVar.V0;
            if (z) {
                pow = irb.B(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = dxcVar.Y0;
            if (!z2 && pow < 1.0f) {
                f = dxcVar.Z0 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            cxc cxcVar = dxcVar.T0;
            if (cxcVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                dxcVar.t(canvas2, cxcVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            cxc cxcVar2 = dxcVar.U0;
            if (cxcVar2 != null) {
                if (dxcVar.Y0) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                dxcVar.t(canvas2, cxcVar2, f2, f5, false);
            }
        }
    }
}
