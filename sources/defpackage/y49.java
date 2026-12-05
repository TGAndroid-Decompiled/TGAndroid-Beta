package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
public final class y49 extends Drawable {
    private Path a = new Path();
    public final Paint b = new Paint(1);
    public float c;

    public y49() {
        a();
    }

    public final void a() {
        int M = pl.M(18.0f);
        this.a.reset();
        float f = M >> 1;
        this.a.moveTo(f, pl.O(4.98f));
        this.a.lineTo(pl.O(4.95f), pl.O(9.0f));
        this.a.lineTo(M - pl.O(4.95f), pl.O(9.0f));
        this.a.lineTo(f, pl.O(4.98f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        Paint paint = this.b;
        paint.setStyle(style);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(pl.O(1.0f));
        this.c = pl.p;
    }

    @Override
    public final void draw(Canvas canvas) {
        if (this.c != pl.p) {
            a();
        }
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        Path path = this.a;
        Paint paint = this.b;
        canvas.drawPath(path, paint);
        canvas.drawRect(pl.O(7.56f), pl.O(8.0f), pl.M(18.0f) - pl.O(7.56f), pl.O(11.1f), paint);
        canvas.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return pl.M(18.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return pl.M(18.0f);
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
