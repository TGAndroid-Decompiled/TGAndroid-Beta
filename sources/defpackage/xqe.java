package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class xqe extends View {
    public final Paint a;
    public final af0 b;
    public eod c;

    public xqe(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(-14538189);
        af0 af0Var = new af0(this, false);
        this.b = af0Var;
        af0Var.p = an.M(100.0f);
        af0Var.o = an.M(30.0f);
        af0Var.x = false;
        af0Var.s = an.M(24.0f);
        af0Var.h(an.M(18.0f));
        af0Var.t = 0.58f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.c == null) {
            return;
        }
        af0 af0Var = this.b;
        float c = af0Var.c() + an.M(4.0f) + an.M(7.0f) + this.c.c + an.M(13.0f);
        RectF rectF = an.P;
        rectF.set((getWidth() - c) / 2.0f, 0.0f, (getWidth() + c) / 2.0f, getHeight());
        float M = an.M(30.0f) / 2.0f;
        canvas.drawRoundRect(rectF, M, M, this.a);
        canvas.save();
        canvas.translate(rectF.left + an.M(4.0f), 0.0f);
        af0Var.g(canvas);
        canvas.translate(af0Var.A + an.M(7.0f), 0.0f);
        this.c.c(0.0f, M, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(30.0f));
    }
}
