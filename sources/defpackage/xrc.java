package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class xrc extends View {
    public final byte a;
    public final zrc b;

    public xrc(zrc zrcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = zrcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        zrc zrcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = hl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!zrcVar.h0) {
                    i = zrcVar.i0;
                }
                zrcVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = hl.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!zrcVar.h0) {
                    i = zrcVar.i0;
                }
                zrcVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
