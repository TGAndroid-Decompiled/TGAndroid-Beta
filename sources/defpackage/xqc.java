package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class xqc extends View {
    public final byte a;
    public final zqc b;

    public xqc(zqc zqcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = zqcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        zqc zqcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = hm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!zqcVar.h0) {
                    i = zqcVar.i0;
                }
                zqcVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = hm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!zqcVar.h0) {
                    i = zqcVar.i0;
                }
                zqcVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
