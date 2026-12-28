package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class zpf extends View {
    public final hqf a;

    public zpf(hqf hqfVar, Context context) {
        super(context);
        this.a = hqfVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        hqf hqfVar = this.a;
        if (hqfVar.c1 > 0.0f) {
            boolean z = hqfVar.b1;
            float f4 = hqfVar.Y0;
            if (z) {
                pow = emb.B(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = hqfVar.b1;
            if (!z2 && pow < 1.0f) {
                f = hqfVar.c1 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            gqf gqfVar = hqfVar.W0;
            if (gqfVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                hqfVar.t(canvas2, gqfVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            gqf gqfVar2 = hqfVar.X0;
            if (gqfVar2 != null) {
                if (hqfVar.b1) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                hqfVar.t(canvas2, gqfVar2, f2, f5, false);
            }
        }
    }
}
