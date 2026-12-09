package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class xi1 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    private final Path e;
    private final Path f;
    public boolean h;
    public boolean n;
    public final e61 r;
    public boolean s;
    public final gn w;
    public final yi1 x;

    public xi1(yi1 yi1Var, Activity activity) {
        super(activity);
        this.x = yi1Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Path();
        this.f = new Path();
        this.r = new e61(this);
        this.w = new gn(this, 0L, 320L, t63.h);
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void a(ni7 ni7Var) {
        boolean o;
        boolean z;
        iwb iwbVar = this.x.a;
        if (iwbVar != null) {
            o = iwbVar.b();
        } else {
            o = nwb.I.o();
        }
        boolean z2 = false;
        Paint paint = this.c;
        Paint paint2 = this.b;
        if (o && ni7Var.g() != ni7Var.f() && ni7Var.i() == ni7Var.f()) {
            paint2.setColor(ni7Var.e(1, iwbVar));
            paint.setColor(ni7Var.e(0, iwbVar));
        } else {
            paint2.setColor(ni7Var.e(0, iwbVar));
            paint.setColor(ni7Var.e(1, iwbVar));
        }
        this.d.setColor(ni7Var.e(2, iwbVar));
        if (ni7Var.g() != ni7Var.f()) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (ni7Var.i() != ni7Var.f()) {
            z2 = true;
        }
        this.n = z2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float a = this.r.a(0.05f);
        canvas.scale(a, a, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        canvas.save();
        canvas.clipPath(this.e);
        canvas.drawPaint(this.b);
        if (this.h) {
            canvas.drawPath(this.f, this.c);
        }
        canvas.restore();
        if (this.n) {
            canvas.save();
            RectF rectF = bm.P;
            rectF.set((getMeasuredWidth() - bm.M(12.4f)) / 2.0f, (getMeasuredHeight() - bm.M(12.4f)) / 2.0f, (bm.M(12.4f) + getMeasuredWidth()) / 2.0f, (bm.M(12.4f) + getMeasuredHeight()) / 2.0f);
            canvas.rotate(45.0f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
            canvas.drawRoundRect(rectF, bm.M(2.33f), bm.M(2.33f), this.d);
            canvas.restore();
        }
        float d = this.w.d(this.s);
        if (d > 0.0f) {
            float O = bm.O(2.0f);
            Paint paint = this.a;
            paint.setStrokeWidth(O);
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, bm.U1((paint.getStrokeWidth() * 0.5f) + bm.M(20.0f), bm.M(20.0f) - (paint.getStrokeWidth() * 2.0f), d), paint);
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(bm.M(56.0f), bm.M(56.0f));
        this.e.rewind();
        this.e.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, bm.M(20.0f), Path.Direction.CW);
        this.f.rewind();
        this.f.moveTo(getMeasuredWidth(), 0.0f);
        this.f.lineTo(getMeasuredWidth(), getMeasuredHeight());
        this.f.lineTo(0.0f, getMeasuredHeight());
        this.f.close();
    }

    @Override
    public final void setBackgroundColor(int i) {
        this.a.setColor(i);
    }

    @Override
    public final void setPressed(boolean z) {
        super.setPressed(z);
        this.r.c(z);
    }
}
