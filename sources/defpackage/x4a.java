package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.Utilities;
public abstract class x4a extends FrameLayout {
    public ValueAnimator H;
    public float I;
    public final w4a a;
    public final File b;
    public long c;
    public long d;
    public final Paint e;
    public final Paint f;
    public final u4a h;
    public pq0 n;
    public zd1 r;
    public float s;
    public d6a w;
    public ValueAnimator x;
    public boolean y;

    public x4a(Context context) {
        super(context);
        this.c = -1L;
        this.d = -1L;
        this.e = new Paint(1);
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new u4a(this, (byte) 0);
        this.s = 1.0f;
        this.y = false;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.b = aqb.w(ztc.w0, "mp4");
        w4a w4aVar = new w4a(this, context);
        this.a = w4aVar;
        w4aVar.setScaleX(0.0f);
        w4aVar.setScaleY(0.0f);
        addView(w4aVar);
        w4aVar.setDelegate(new v4a(this));
        w4aVar.initTexture();
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        zd1 zd1Var = this.r;
        if (zd1Var != null) {
            zd1Var.run();
            this.r = null;
        }
        cm.r(this.h);
        this.a.destroy(true, null);
        try {
            this.b.delete();
        } catch (Exception unused) {
        }
        if (z) {
            if (getParent() instanceof ViewGroup) {
                ((ViewGroup) getParent()).removeView(this);
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, 1.0f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new v79(this, (byte) 18));
        this.H.addListener(new t79(this, (byte) 9));
        this.H.setInterpolator(i83.h);
        this.H.setDuration(280L);
        this.H.start();
    }

    public final long b() {
        if (this.c < 0) {
            return 0L;
        }
        long j = this.d;
        if (j < 0) {
            j = System.currentTimeMillis();
        }
        return Math.min(59500L, j - this.c);
    }

    public abstract void c();

    @Override
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF = cm.P;
        w4a w4aVar = this.a;
        rectF.set(((1.0f - w4aVar.getScaleX()) * (w4aVar.getWidth() / 2.0f)) + w4aVar.getX(), ((1.0f - w4aVar.getScaleY()) * (w4aVar.getHeight() / 2.0f)) + w4aVar.getY(), (w4aVar.getX() + w4aVar.getWidth()) - ((1.0f - w4aVar.getScaleX()) * (w4aVar.getWidth() / 2.0f)), (w4aVar.getY() + w4aVar.getHeight()) - ((1.0f - w4aVar.getScaleY()) * (w4aVar.getHeight() / 2.0f)));
        int p1 = j6c.p1(this.s, 536870912);
        Paint paint = this.e;
        paint.setShadowLayer(cm.M(2.0f), 0.0f, cm.M(0.66f), p1);
        paint.setAlpha((int) (this.s * 255.0f));
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f) - 1.0f, paint);
        super.dispatchDraw(canvas);
        d6a d6aVar = this.w;
        if (d6aVar != null && d6aVar.getWidth() > 0 && this.w.getHeight() > 0) {
            canvas.save();
            canvas.translate(rectF.left, rectF.top);
            canvas.scale(rectF.width() / this.w.getWidth(), rectF.height() / this.w.getHeight());
            float alpha = this.w.getAlpha();
            this.w.setDraw(true);
            this.w.setAlpha(1.0f - this.s);
            this.w.draw(canvas);
            this.w.setAlpha(alpha);
            this.w.setDraw(false);
            canvas.restore();
        }
        if (this.c > 0) {
            float i = Utilities.i(((float) b()) / 59500.0f, 1.0f, 0.0f);
            Paint paint2 = this.f;
            paint2.setStrokeWidth(cm.M(3.33f));
            paint2.setColor(j6c.p1(this.s, -1090519041));
            paint2.setShadowLayer(cm.M(1.0f), 0.0f, cm.M(0.33f), j6c.p1(this.s, 536870912));
            rectF.inset(-cm.M(7.665f), -cm.M(7.665f));
            canvas.drawArc(rectF, -90.0f, i * 360.0f, false, paint2);
            if (this.d <= 0) {
                invalidate();
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        w4a w4aVar = this.a;
        int measuredWidth = ((i3 - i) - w4aVar.getMeasuredWidth()) - cm.M(16.0f);
        int M = cm.M(72.0f);
        w4aVar.layout(measuredWidth, M, w4aVar.getMeasuredWidth() + measuredWidth, w4aVar.getMeasuredHeight() + M);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int min = (int) (Math.min(size, size2) * 0.43f);
        this.a.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(min, 1073741824));
        setMeasuredDimension(size, size2);
    }
}
