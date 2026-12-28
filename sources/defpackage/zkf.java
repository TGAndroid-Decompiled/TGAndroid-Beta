package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class zkf extends View {
    public final byte a;
    public final blf b;

    public zkf(blf blfVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = blfVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        blf blfVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = nm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!blfVar.m0) {
                    i = blfVar.n0;
                }
                blfVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = nm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!blfVar.m0) {
                    i = blfVar.n0;
                }
                blfVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
