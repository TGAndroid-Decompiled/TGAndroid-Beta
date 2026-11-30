package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
import org.telegram.ui.LaunchActivity;
public final class xm4 extends View {
    public final byte a = 3;
    public final Object b;
    public Object c;
    public Object d;

    public xm4(zm4 zm4Var, Activity activity) {
        super(activity);
        this.d = zm4Var;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(hl.M(2.0f));
        paint2.setColor(paint.getColor());
        paint2.setAlpha((int) (paint.getAlpha() * 0.3f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(hl.M(2.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                int[] iArr = (int[]) obj;
                tb tbVar = (tb) this.c;
                ya5 ya5Var = (ya5) this.d;
                Matrix matrix = ya5Var.f;
                if (ya5Var.h > 0.0f && ya5Var.d != null) {
                    matrix.reset();
                    float width = getWidth() / ya5Var.c.getWidth();
                    matrix.postScale(width, width);
                    ya5Var.e.setLocalMatrix(matrix);
                    ya5Var.d.setAlpha((int) (ya5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ya5Var.d);
                } else {
                    canvas2 = canvas;
                }
                if (tbVar.isAttachedToWindow() && tbVar.getAlpha() > 0.5f) {
                    tbVar.getLocationInWindow(iArr);
                } else {
                    ya5Var.dismiss();
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - tbVar.getScaleX()) * tbVar.getMeasuredWidth()), iArr[1] - ((1.0f - tbVar.getScaleY()) * tbVar.getMeasuredHeight()));
                if (((za5) tbVar.b).a(canvas2, tbVar.getMeasuredWidth(), ya5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                return;
            case 2:
                super.dispatchDraw(canvas);
                int M = hl.M(48.0f);
                te5 te5Var = (te5) this.d;
                int i = M + ((int) te5Var.b.f);
                Paint paint = (Paint) obj;
                paint.setColor(te5Var.getThemedColor(xrb.s8));
                RectF rectF = (RectF) this.c;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), te5.e0(te5Var).getMeasuredHeight() + i);
                te5Var.m0(canvas, rectF, paint);
                return;
            case 3:
            default:
                super.dispatchDraw(canvas);
                return;
            case 4:
                e5c e5cVar = (e5c) this.d;
                hn hnVar = e5cVar.e;
                float i2 = hnVar.i();
                if (i2 > 0.0f) {
                    float S1 = hl.S1(0.6f, 1.0f, i2);
                    float max = Math.max(hl.M(16.66f), hnVar.c() + hl.M(10.0f));
                    RectF rectF2 = hl.P;
                    rectF2.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(S1, S1, rectF2.centerX(), rectF2.centerY());
                    sm smVar = (sm) obj;
                    smVar.setColor(smVar.b.a(xrb.v0(e5cVar.J, smVar.a), false));
                    smVar.setColor(fn2.f(e5cVar.G, smVar.getColor(), e5c.a(e5cVar)));
                    smVar.setAlpha((int) (smVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF2, hl.M(8.33f), hl.M(8.33f), smVar);
                    hnVar.p(rectF2);
                    hnVar.C = (int) (i2 * 255.0f);
                    hnVar.u(xrb.v0(xrb.W8, (trb) this.c));
                    hnVar.draw(canvas);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 5:
                super.onAttachedToWindow();
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                this.d = viewTreeObserver;
                viewTreeObserver.addOnDrawListener((ms4) this.c);
                return;
            case 6:
                super.onAttachedToWindow();
                if (((f29) this.c) != null) {
                    postDelayed((zoc) this.d, 200L);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 5:
                super.onDetachedFromWindow();
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.d;
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    ((ViewTreeObserver) this.d).removeOnDrawListener((ms4) this.c);
                }
                this.d = null;
                return;
            case 6:
                super.onDetachedFromWindow();
                zoc zocVar = (zoc) this.d;
                removeCallbacks(zocVar);
                zocVar.run();
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                int width = getWidth();
                float M = hl.M(10.0f);
                float M2 = (width - M) - hl.M(10.0f);
                float height = getHeight() - hl.M(8.0f);
                zm4 zm4Var = (zm4) this.d;
                float f = zm4Var.M;
                if (f != 0.0f) {
                    canvas2 = canvas;
                    canvas2.drawLine(M, height, (f * M2) + M, height, (Paint) this.c);
                } else {
                    canvas2 = canvas;
                }
                canvas2.drawLine(M, height, (M2 * zm4Var.L) + M, height, (Paint) obj);
                return;
            case 1:
            case 2:
            case 4:
            default:
                super.onDraw(canvas);
                return;
            case 3:
                super.onDraw(canvas);
                float f2 = ((fm0) obj).e;
                or3.b(canvas, (Drawable) this.c, 1.0f - f2);
                or3.b(canvas, (Drawable) this.d, f2);
                return;
            case 5:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((gc9) obj).iterator();
                    while (it.hasNext()) {
                        ((e05) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 6:
                g29 g29Var = (g29) obj;
                g29Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (g29Var.o < 1.0f || g29Var.l > 0) {
                    invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 4:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(hl.M(16.66f), ((e5c) this.d).e.d + hl.M(10.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(16.66f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 3:
                super.onSizeChanged(i, i2, i3, i4);
                float f = i / 2.0f;
                float f2 = i2 / 2.0f;
                or3.d((Drawable) this.c, f, f2, 17);
                or3.d((Drawable) this.d, f, f2, 17);
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 4:
                if (((e5c) this.d).e != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public xm4(Activity activity) {
        super(activity);
        this.b = new fm0(320L, this, v43.h);
        this.c = activity.getResources().getDrawable(2131232509).mutate();
        this.d = activity.getResources().getDrawable(2131231511).mutate();
    }

    public xm4(te5 te5Var, Context context) {
        super(context);
        this.d = te5Var;
        this.c = new RectF();
        this.b = new Paint(1);
    }

    public xm4(Context context) {
        super(context);
        this.b = new gc9(0, false);
        this.c = new ms4(this, (byte) 1);
    }

    public xm4(e5c e5cVar, Context context, trb trbVar) {
        super(context);
        this.d = e5cVar;
        this.c = trbVar;
        this.b = new sm(this, trbVar);
        e5cVar.e.setCallback(this);
    }

    public xm4(Context context, f29 f29Var) {
        super(context);
        g29 g29Var = new g29();
        this.b = g29Var;
        this.d = new zoc(this, (byte) 12);
        if (g29Var.y != -16777216 || g29Var.z == null) {
            g29Var.y = -16777216;
            g29Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.c = f29Var;
    }

    public xm4(ya5 ya5Var, LaunchActivity launchActivity, tb tbVar) {
        super(launchActivity);
        this.d = ya5Var;
        this.c = tbVar;
        this.b = new int[2];
    }
}
