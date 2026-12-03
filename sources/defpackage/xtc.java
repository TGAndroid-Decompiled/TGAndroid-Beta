package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class xtc extends View {
    public final byte a;
    public final ztc b;

    public xtc(ztc ztcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ztcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        ztc ztcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = pl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!ztcVar.j0) {
                    i = ztcVar.k0;
                }
                ztcVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = pl.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!ztcVar.j0) {
                    i = ztcVar.k0;
                }
                ztcVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
