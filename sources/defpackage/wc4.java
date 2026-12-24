package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.PhotoViewer;
public final class wc4 extends mf0 {
    public boolean H;
    public int I;
    public fc7 J;
    public float K;
    public final Paint L;
    public final wt6 M;

    public wc4(Context context) {
        super(context);
        this.K = 1.0f;
        Paint paint = new Paint(1);
        this.L = paint;
        wt6 wt6Var = new wt6();
        this.M = wt6Var;
        paint.setColor(1711276032);
        wt6Var.d(0, false);
        wt6Var.c(-1);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q92.e(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        wc4 wc4Var;
        Canvas canvas2;
        fc7 fc7Var;
        super.onDraw(canvas);
        if (!this.H && (fc7Var = this.J) != null && !PhotoViewer.O0(fc7Var)) {
            fn l = getImageReceiver().l();
            if (l != null) {
                wc4Var = this;
                canvas2 = canvas;
                q92.a(wc4Var, canvas2, this.I, this.J, l, getImageReceiver(), 34);
            } else {
                wc4Var = this;
                canvas2 = canvas;
                q92.e(wc4Var);
            }
        } else {
            wc4Var = this;
            canvas2 = canvas;
            q92.e(wc4Var);
        }
        if (wc4Var.H && wc4Var.K > 0.0f) {
            int width = wc4Var.getWidth() / 2;
            int height = wc4Var.getHeight() / 2;
            int M = bm.M(22.0f);
            float V1 = bm.V1(0.5f, 1.0f, wc4Var.K);
            canvas2.save();
            float f = width;
            float f2 = height;
            canvas2.scale(V1, V1, f, f2);
            int i = (int) (wc4Var.K * 102.0f);
            Paint paint = wc4Var.L;
            paint.setAlpha(i);
            canvas2.drawCircle(f, f2, M, paint);
            float f3 = wc4Var.K;
            wt6 wt6Var = wc4Var.M;
            wt6Var.o = f3;
            wt6Var.setBounds(width - M, height - M, width + M, height + M);
            wt6Var.draw(canvas2);
            canvas2.restore();
        }
    }
}
