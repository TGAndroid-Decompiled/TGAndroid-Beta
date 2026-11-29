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
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
import org.telegram.ui.LaunchActivity;
public final class zc extends View {
    public final byte a = 1;
    public final Object b;
    public Object c;
    public Object d;

    public zc(an4 an4Var, Activity activity) {
        super(activity);
        this.d = an4Var;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(hm.L(2.0f));
        paint2.setColor(paint.getColor());
        paint2.setAlpha((int) (paint.getAlpha() * 0.3f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(hm.L(2.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                int[] iArr = (int[]) obj;
                tb tbVar = (tb) this.c;
                qa5 qa5Var = (qa5) this.d;
                Matrix matrix = qa5Var.f;
                if (qa5Var.h > 0.0f && qa5Var.d != null) {
                    matrix.reset();
                    float width = getWidth() / qa5Var.c.getWidth();
                    matrix.postScale(width, width);
                    qa5Var.e.setLocalMatrix(matrix);
                    qa5Var.d.setAlpha((int) (qa5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), qa5Var.d);
                } else {
                    canvas2 = canvas;
                }
                if (tbVar.isAttachedToWindow() && tbVar.getAlpha() > 0.5f) {
                    tbVar.getLocationInWindow(iArr);
                } else {
                    qa5Var.dismiss();
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - tbVar.getScaleX()) * tbVar.getMeasuredWidth()), iArr[1] - ((1.0f - tbVar.getScaleY()) * tbVar.getMeasuredHeight()));
                if (((ra5) tbVar.b).a(canvas2, tbVar.getMeasuredWidth(), qa5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                return;
            case 3:
                super.dispatchDraw(canvas);
                int L = hm.L(48.0f);
                le5 le5Var = (le5) this.d;
                int i = L + ((int) le5Var.b.f);
                Paint paint = (Paint) obj;
                paint.setColor(le5Var.getThemedColor(brb.s8));
                RectF rectF = (RectF) this.c;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), le5.f0(le5Var).getMeasuredHeight() + i);
                le5Var.n0(canvas, rectF, paint);
                return;
            case 4:
            default:
                super.dispatchDraw(canvas);
                return;
            case 5:
                h4c h4cVar = (h4c) this.d;
                io ioVar = h4cVar.e;
                float i2 = ioVar.i();
                if (i2 > 0.0f) {
                    float R1 = hm.R1(0.6f, 1.0f, i2);
                    float max = Math.max(hm.L(16.66f), ioVar.c() + hm.L(10.0f));
                    RectF rectF2 = hm.P;
                    rectF2.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(R1, R1, rectF2.centerX(), rectF2.centerY());
                    sn snVar = (sn) obj;
                    snVar.setColor(snVar.b.a(brb.v0(h4cVar.J, snVar.a), false));
                    snVar.setColor(co2.f(h4cVar.G, snVar.getColor(), h4c.a(h4cVar)));
                    snVar.setAlpha((int) (snVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF2, hm.L(8.33f), hm.L(8.33f), snVar);
                    ioVar.p(rectF2);
                    ioVar.C = (int) (i2 * 255.0f);
                    ioVar.u(brb.v0(brb.W8, (wqb) this.c));
                    ioVar.draw(canvas);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 6:
                super.onAttachedToWindow();
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                this.d = viewTreeObserver;
                viewTreeObserver.addOnDrawListener((ms4) this.c);
                return;
            case 7:
                super.onAttachedToWindow();
                if (((g19) this.c) != null) {
                    postDelayed((boc) this.d, 200L);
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
            case 6:
                super.onDetachedFromWindow();
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.d;
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    ((ViewTreeObserver) this.d).removeOnDrawListener((ms4) this.c);
                }
                this.d = null;
                return;
            case 7:
                super.onDetachedFromWindow();
                boc bocVar = (boc) this.d;
                removeCallbacks(bocVar);
                bocVar.run();
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int L;
        Canvas canvas2;
        byte b = this.a;
        float f = 1.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                RectF rectF = (RectF) this.c;
                Paint paint = (Paint) obj;
                paint.setColor(brb.p1((((((float) Math.sin(SystemClock.elapsedRealtime() / 220.0d)) * 0.5f) + 0.5f) * 0.05f) + 0.06f, brb.v0(brb.E8, ((bd) this.d).d)));
                if (nd6.a0) {
                    L = getWidth() - hm.L(16.0f);
                } else {
                    L = hm.L(16.0f);
                }
                float f2 = L;
                if (nd6.a0) {
                    f = -1.0f;
                }
                rectF.set(Math.min(f2, (hm.L(110.0f) * f) + f2), hm.L(11.0f), Math.max(f2, (hm.L(110.0f) * f) + f2), hm.L(23.0f));
                canvas.drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), paint);
                rectF.set(Math.min(f2, (hm.L(170.0f) * f) + f2), hm.L(32.0f), Math.max(f2, (f * hm.L(170.0f)) + f2), hm.L(42.0f));
                canvas.drawRoundRect(rectF, hm.L(5.0f), hm.L(5.0f), paint);
                invalidate();
                return;
            case 1:
                int width = getWidth();
                float L2 = hm.L(10.0f);
                float L3 = (width - L2) - hm.L(10.0f);
                float height = getHeight() - hm.L(8.0f);
                an4 an4Var = (an4) this.d;
                float f3 = an4Var.M;
                if (f3 != 0.0f) {
                    canvas2 = canvas;
                    canvas2.drawLine(L2, height, (f3 * L3) + L2, height, (Paint) this.c);
                } else {
                    canvas2 = canvas;
                }
                canvas2.drawLine(L2, height, (L3 * an4Var.L) + L2, height, (Paint) obj);
                return;
            case 2:
            case 3:
            case 5:
            default:
                super.onDraw(canvas);
                return;
            case 4:
                super.onDraw(canvas);
                float f4 = ((fn0) obj).e;
                is3.b(canvas, (Drawable) this.c, 1.0f - f4);
                is3.b(canvas, (Drawable) this.d, f4);
                return;
            case 6:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((jb9) obj).iterator();
                    while (it.hasNext()) {
                        ((f05) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 7:
                h19 h19Var = (h19) obj;
                h19Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (h19Var.o < 1.0f || h19Var.l > 0) {
                    invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(hm.L(16.66f), ((h4c) this.d).e.d + hm.L(10.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(16.66f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 4:
                super.onSizeChanged(i, i2, i3, i4);
                float f = i / 2.0f;
                float f2 = i2 / 2.0f;
                is3.d((Drawable) this.c, f, f2, 17);
                is3.d((Drawable) this.d, f, f2, 17);
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 5:
                if (((h4c) this.d).e != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public zc(Activity activity) {
        super(activity);
        this.b = new fn0(320L, this, r53.h);
        this.c = activity.getResources().getDrawable(2131232507).mutate();
        this.d = activity.getResources().getDrawable(2131231509).mutate();
    }

    public zc(bd bdVar, Context context) {
        super(context);
        this.d = bdVar;
        this.b = new Paint(1);
        this.c = new RectF();
    }

    public zc(le5 le5Var, Context context) {
        super(context);
        this.d = le5Var;
        this.c = new RectF();
        this.b = new Paint(1);
    }

    public zc(Context context) {
        super(context);
        this.b = new jb9(0, false);
        this.c = new ms4(this, (byte) 1);
    }

    public zc(h4c h4cVar, Context context, wqb wqbVar) {
        super(context);
        this.d = h4cVar;
        this.c = wqbVar;
        this.b = new sn(this, wqbVar);
        h4cVar.e.setCallback(this);
    }

    public zc(Context context, g19 g19Var) {
        super(context);
        h19 h19Var = new h19();
        this.b = h19Var;
        this.d = new boc(this, (byte) 11);
        if (h19Var.y != -16777216 || h19Var.z == null) {
            h19Var.y = -16777216;
            h19Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.c = g19Var;
    }

    public zc(qa5 qa5Var, LaunchActivity launchActivity, tb tbVar) {
        super(launchActivity);
        this.d = qa5Var;
        this.c = tbVar;
        this.b = new int[2];
    }
}
