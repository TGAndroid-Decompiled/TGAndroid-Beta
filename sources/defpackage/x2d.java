package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class x2d extends View {
    public final e3d a;

    public x2d(e3d e3dVar, Context context) {
        super(context);
        this.a = e3dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        e3d e3dVar = this.a;
        if (e3dVar.Z0 > 0.0f) {
            boolean z = e3dVar.Y0;
            float f4 = e3dVar.V0;
            if (z) {
                pow = c4c.z(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = e3dVar.Y0;
            if (!z2 && pow < 1.0f) {
                f = e3dVar.Z0 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            d3d d3dVar = e3dVar.T0;
            if (d3dVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                e3dVar.t(canvas2, d3dVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            d3d d3dVar2 = e3dVar.U0;
            if (d3dVar2 != null) {
                if (e3dVar.Y0) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                e3dVar.t(canvas2, d3dVar2, f2, f5, false);
            }
        }
    }
}
