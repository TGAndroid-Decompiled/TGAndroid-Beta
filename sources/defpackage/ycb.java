package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class ycb extends FrameLayout {
    public final Paint a;
    public final mm b;
    public final trb c;
    public final bdb d;

    public ycb(bdb bdbVar, Context context, trb trbVar) {
        super(context);
        this.d = bdbVar;
        this.c = trbVar;
        this.a = new Paint(1);
        this.b = new mm(this, 0L, 350L, v43.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int v0 = xrb.v0(xrb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(v0);
        bdb bdbVar = this.d;
        float max = Math.max(0.0f, bdbVar.E0());
        if (max < hl.m) {
            z = true;
        } else {
            z = false;
        }
        mm mmVar = this.b;
        float S1 = hl.S1(max, 0.0f, mmVar.d(z));
        RectF rectF = hl.P;
        rectF.set(bdbVar.u0, S1, getWidth() - bdbVar.u0, hl.M(14.0f) + getHeight());
        float M = (1.0f - mmVar.c) * hl.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        bdbVar.q1.setTranslationY(Math.max(hl.M(8.0f) + hl.m, hl.M(14.0f) + S1));
        canvas.save();
        canvas.clipRect(bdbVar.u0, hl.M(14.0f) + hl.m, getWidth() - bdbVar.u0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        bdb bdbVar = this.d;
        if (y < bdbVar.E0()) {
            bdbVar.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
