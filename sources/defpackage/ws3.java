package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
public final class ws3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final StaticLayout c;
    public final float d;
    public final float e;
    private final Path f;
    public bf3 h;
    public boolean n;
    public final tm r;

    public ws3(Context context) {
        super(context);
        Point point;
        float f;
        float f2;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        this.f = new Path();
        tm tmVar = new tm(this);
        this.r = tmVar;
        paint.setColor(-869783512);
        paint.setPathEffect(new CornerPathEffect(ol.M(6.0f)));
        textPaint.setTextSize(ol.M(14.0f));
        textPaint.setColor(-1);
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(of6.N0("StoryDraftSaved"), textPaint, point.x, TextUtils.TruncateAt.END), textPaint, ol.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.c = staticLayout;
        if (staticLayout.getLineCount() > 0) {
            f = staticLayout.getLineWidth(0);
        } else {
            f = 0.0f;
        }
        this.d = f;
        if (staticLayout.getLineCount() > 0) {
            f2 = staticLayout.getLineLeft(0);
        } else {
            f2 = 0.0f;
        }
        this.e = f2;
        tmVar.e(true, 0.0f);
    }

    public final void a(boolean z) {
        bf3 bf3Var;
        if (!z && (bf3Var = this.h) != null) {
            ol.r(bf3Var);
            this.h = null;
        }
        this.n = z;
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float d = this.r.d(this.n);
        if (d <= 0.0f) {
            return;
        }
        canvas.save();
        if (this.n) {
            f = j63.k.getInterpolation(d);
        } else {
            f = 1.0f;
        }
        canvas.translate(0.0f, f * ol.M(12.0f));
        float interpolation = j63.h.getInterpolation(d);
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float M = ol.M(22.0f) + this.d;
        float min = (measuredWidth / 2.0f) - Math.min(ol.M(135.0f), 0.35f * measuredWidth);
        float x = cq1.x(M, 2.0f, min, ol.M(8.0f));
        this.f.rewind();
        this.f.moveTo(x, 0.0f);
        float f2 = M + x;
        this.f.lineTo(f2, 0.0f);
        this.f.lineTo(f2, measuredHeight - ol.M(18.0f));
        this.f.lineTo(ol.M(7.0f) + min, measuredHeight - ol.M(18.0f));
        this.f.lineTo(ol.M(1.0f) + min, measuredHeight - ol.M(12.0f));
        this.f.lineTo(min - ol.M(1.0f), measuredHeight - ol.M(12.0f));
        this.f.lineTo(min - ol.M(7.0f), measuredHeight - ol.M(18.0f));
        this.f.lineTo(x, measuredHeight - ol.M(18.0f));
        this.f.close();
        Paint paint = this.a;
        paint.setAlpha((int) (204.0f * interpolation));
        canvas.drawPath(this.f, paint);
        canvas.save();
        StaticLayout staticLayout = this.c;
        canvas.translate((x + ol.M(11.0f)) - this.e, ((measuredHeight - ol.M(18.0f)) - staticLayout.getHeight()) / 2.0f);
        this.b.setAlpha((int) (interpolation * 255.0f));
        staticLayout.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ol.M(50.0f));
    }
}
