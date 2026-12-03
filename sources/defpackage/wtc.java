package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class wtc extends View {
    public final byte a;
    public final ytc b;

    public wtc(ytc ytcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ytcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        ytc ytcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = ol.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!ytcVar.j0) {
                    i = ytcVar.k0;
                }
                ytcVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = ol.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!ytcVar.j0) {
                    i = ytcVar.k0;
                }
                ytcVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
