package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class wwf extends View {
    public final byte a;
    public final ywf b;

    public wwf(ywf ywfVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ywfVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        ywf ywfVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = pm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!ywfVar.m0) {
                    i = ywfVar.n0;
                }
                ywfVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = pm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!ywfVar.m0) {
                    i = ywfVar.n0;
                }
                ywfVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
