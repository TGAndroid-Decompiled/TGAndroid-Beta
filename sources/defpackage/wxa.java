package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
public final class wxa extends yp2 {
    public final k61 c;
    public final Paint d;
    private final Path e;
    public final long f;
    public float h;

    public wxa(k61 k61Var, int i) {
        super(k61Var);
        Paint paint = new Paint(1);
        this.d = paint;
        Path path = new Path();
        this.e = path;
        this.f = System.currentTimeMillis();
        this.h = 1.0f;
        this.c = k61Var;
        ((Paint) this.b).setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(i);
        path.rewind();
        path.moveTo(-pm.O(2.91f), pm.O(1.08f));
        path.lineTo(0.0f, -pm.O(1.08f));
        path.lineTo(pm.O(2.91f), pm.O(1.08f));
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        Paint paint = (Paint) this.b;
        paint.setAlpha((int) (this.h * 255.0f));
        canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), getBounds().width() / 2.0f, paint);
        float currentTimeMillis = ((float) ((System.currentTimeMillis() - this.f) % 400)) / 400.0f;
        Paint paint2 = this.d;
        int alpha = paint2.getAlpha();
        paint2.setAlpha((int) (alpha * this.h));
        paint2.setStrokeWidth(pm.O(1.33f));
        canvas.save();
        loa.r(vp1.e(1.166f, 2.0f, pm.O(2.16f) * 3.0f), 2.0f, getBounds().centerY(), getBounds().centerX(), canvas);
        for (int i = 0; i < 4; i++) {
            if (i == 0) {
                f = 1.0f - currentTimeMillis;
            } else if (i == 3) {
                f = currentTimeMillis;
            } else {
                f = 1.0f;
            }
            paint2.setAlpha((int) (f * 255.0f * this.h));
            canvas.save();
            float V1 = pm.V1(0.5f, 1.0f, f);
            canvas.scale(V1, V1);
            canvas.drawPath(this.e, paint2);
            canvas.restore();
            canvas.translate(0.0f, pm.O(3.3260002f) * f);
        }
        canvas.restore();
        paint2.setAlpha(alpha);
        k61 k61Var = this.c;
        if (k61Var != null) {
            k61Var.invalidate();
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return pm.M(18.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return pm.M(18.0f);
    }

    @Override
    public final void setAlpha(int i) {
        this.h = i / 255.0f;
    }
}
