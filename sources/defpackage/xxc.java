package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class xxc extends View {
    public final byte a;
    public final zxc b;

    public xxc(zxc zxcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = zxcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = -1;
        zxc zxcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!zxcVar.j0) {
                    i = zxcVar.k0;
                }
                zxcVar.j(canvas, rectF, i, 1.0f);
                return;
            default:
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                if (!zxcVar.j0) {
                    i = zxcVar.k0;
                }
                zxcVar.e(canvas, rectF2, i, 1.0f);
                return;
        }
    }
}
