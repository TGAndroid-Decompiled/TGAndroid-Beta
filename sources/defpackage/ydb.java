package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class ydb extends FrameLayout {
    public final Paint a;
    public final lm b;
    public final vsb c;
    public final beb d;

    public ydb(beb bebVar, Context context, vsb vsbVar) {
        super(context);
        this.d = bebVar;
        this.c = vsbVar;
        this.a = new Paint(1);
        this.b = new lm(this, 0L, 350L, q53.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int v0 = zsb.v0(zsb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(v0);
        beb bebVar = this.d;
        float max = Math.max(0.0f, bebVar.y0());
        if (max < gl.m) {
            z = true;
        } else {
            z = false;
        }
        lm lmVar = this.b;
        float S1 = gl.S1(max, 0.0f, lmVar.d(z));
        RectF rectF = gl.P;
        rectF.set(bebVar.s0, S1, getWidth() - bebVar.s0, gl.M(14.0f) + getHeight());
        float M = (1.0f - lmVar.c) * gl.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        bebVar.m1.setTranslationY(Math.max(gl.M(8.0f) + gl.m, gl.M(14.0f) + S1));
        canvas.save();
        canvas.clipRect(bebVar.s0, gl.M(14.0f) + gl.m, getWidth() - bebVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        beb bebVar = this.d;
        if (y < bebVar.y0()) {
            bebVar.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
