package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class wzb extends FrameLayout {
    public final byte a;
    public final RectF b;
    public final xha c;
    public final w0c d;

    public wzb(w0c w0cVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.d = w0cVar;
                super(context);
                this.b = new RectF();
                this.c = new xha(w0cVar.a);
                return;
            default:
                this.d = w0cVar;
                this.b = new RectF();
                this.c = new xha(w0cVar.a);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        xha xhaVar = this.c;
        w0c w0cVar = this.d;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                cyb.G1(w0cVar.F0, w0cVar.z0, xhaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, xhaVar.b(1.0f, 1));
                return;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                cyb.G1(w0cVar.G0, w0cVar.z0, xhaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, xhaVar.b(1.0f, 1));
                return;
        }
    }
}
