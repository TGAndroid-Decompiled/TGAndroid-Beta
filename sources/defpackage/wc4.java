package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class wc4 extends mf0 {
    public boolean H;
    public float I;
    public final Paint J;
    public final os6 K;

    public wc4(Context context) {
        super(context);
        this.I = 1.0f;
        Paint paint = new Paint(1);
        this.J = paint;
        os6 os6Var = new os6();
        this.K = os6Var;
        paint.setColor(1711276032);
        os6Var.d(0, false);
        os6Var.c(-1);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.H && this.I > 0.0f) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int M = bm.M(22.0f);
            float U1 = bm.U1(0.5f, 1.0f, this.I);
            canvas.save();
            float f = width;
            float f2 = height;
            canvas.scale(U1, U1, f, f2);
            int i = (int) (this.I * 102.0f);
            Paint paint = this.J;
            paint.setAlpha(i);
            canvas.drawCircle(f, f2, M, paint);
            float f3 = this.I;
            os6 os6Var = this.K;
            os6Var.o = f3;
            os6Var.setBounds(width - M, height - M, width + M, height + M);
            os6Var.draw(canvas);
            canvas.restore();
        }
    }
}
