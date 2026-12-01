package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class xsc extends View {
    public final byte a;
    public final zsc b;

    public xsc(zsc zscVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = zscVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        zsc zscVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!zscVar.h0) {
                    i = zscVar.i0;
                }
                zscVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = gl.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!zscVar.h0) {
                    i = zscVar.i0;
                }
                zscVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
