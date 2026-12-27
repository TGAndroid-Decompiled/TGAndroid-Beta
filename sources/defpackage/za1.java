package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class za1 extends FrameLayout implements ag4 {
    public final byte a = 6;
    public Object b;
    public Object c;
    public Object d;

    public za1(krd krdVar, Context context, boolean z) {
        super(context);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(23.0f));
        addView(vg0Var, tzg.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new vr2(context, krdVar), tzg.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        g19.w(textView, 1, 16.0f);
        qsd.X(textView, ord.d5, krdVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, tzg.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        qsd.X(textView2, ord.t6, krdVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, tzg.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        invalidate();
    }

    public final void a(TextView textView, boolean z) {
        float f;
        bg4 bg4Var = (bg4) this.c;
        CharSequence text = textView.getText();
        if (text != null) {
            f = textView.getPaint().measureText(text, 0, text.length());
        } else {
            f = 0.0f;
        }
        float M = f + an.M(32.0f);
        if (z && bg4Var.f > 0.0f) {
            bg4Var.a(M);
            return;
        }
        bg4Var.c(M);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        boolean z;
        float f;
        float f2;
        float f3;
        int i2;
        Canvas canvas2;
        float f4;
        float f5;
        switch (this.a) {
            case 3:
                Paint paint = (Paint) this.b;
                vo5 vo5Var = (vo5) this.c;
                paint.setColor(vo5Var.getThemedColor(ord.X5));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF.offset(0.0f, getTop());
                vo5Var.v0(canvas, rectF, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) this.d;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(-1);
                k39 k39Var = (k39) this.c;
                float width = ((getWidth() - (an.O(5.0f) * 2.0f)) - an.O((k39Var.b - 1) << 1)) / k39Var.b;
                float O = an.O(5.0f);
                for (int i3 = 0; i3 < k39Var.b; i3++) {
                    rectF2.set(O, an.O(8.0f), O + width, an.O(10.0f));
                    if (i3 < k39Var.b - 1) {
                        i = 255;
                    } else {
                        i = 133;
                    }
                    paint2.setAlpha(i);
                    canvas.drawRoundRect(rectF2, an.O(1.0f), an.O(1.0f), paint2);
                    O += an.O(2.0f) + width;
                }
                return;
            case 11:
                l5e l5eVar = (l5e) this.d;
                hp hpVar = l5eVar.f;
                float i4 = hpVar.i();
                int i5 = (i4 > 0.0f ? 1 : (i4 == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                float V1 = an.V1(0.5f, 1.0f, i4) * l5eVar.P;
                float M = an.M(10.0f);
                float M2 = an.M(8.33f);
                float width2 = (getWidth() / 2.0f) + an.M(12.0f);
                float M3 = an.M(12.0f);
                float max = Math.max(M2 + M2, hpVar.c() + an.M(10.0f));
                if (z) {
                    f3 = 2.0f;
                    f4 = M2;
                    i2 = i5;
                    f5 = M3;
                    f2 = width2;
                    f = M;
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                } else {
                    f = M;
                    f2 = width2;
                    f3 = 2.0f;
                    i2 = i5;
                    canvas2 = canvas;
                    f4 = M2;
                    f5 = M3;
                }
                super.dispatchDraw(canvas);
                if (z) {
                    RectF rectF3 = an.P;
                    float f6 = max / f3;
                    rectF3.set((f2 - f6) - an.M(1.33f), f5 - f, f6 + f2 + an.M(1.33f), f5 + f);
                    an.j3(rectF3, i4, rectF3.centerX(), rectF3.centerY());
                    float f7 = f * i4;
                    canvas2.drawRoundRect(rectF3, f7, f7, (Paint) this.b);
                    canvas2.restore();
                }
                if (i2 > 0) {
                    canvas2.save();
                    canvas2.scale(V1, V1, f2, f5);
                    RectF rectF4 = an.P;
                    float f8 = max / f3;
                    rectF4.set(f2 - f8, f5 - f4, f2 + f8, f5 + f4);
                    ro roVar = (ro) this.c;
                    roVar.setColor(ord.q1(i4, roVar.b.a(ord.u0(l5eVar.J, roVar.a), false)));
                    canvas2.drawRoundRect(rectF4, f4, f4, roVar);
                    hpVar.p(rectF4);
                    hpVar.C = (int) (i4 * 255.0f);
                    hpVar.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                if (motionEvent.getAction() == 0 && !((RectF) this.d).contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 2:
                cd5 cd5Var = (cd5) this.b;
                cd5 cd5Var2 = (cd5) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                is2 is2Var = (is2) this.d;
                if (view == is2Var.e) {
                    int i = ord.U6;
                    cd5Var.b(is2Var.getThemedColor(i));
                    cd5Var.setBounds(0, 0, getWidth(), an.m);
                    cd5Var.draw(canvas);
                    float T0 = an.T0(an.n);
                    if (T0 > 0.0f) {
                        cd5Var2.setAlpha((int) (T0 * 255.0f));
                        cd5Var2.b(is2Var.getThemedColor(i));
                        cd5Var2.setBounds(0, getHeight() - an.n, getWidth(), getHeight());
                        cd5Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 7:
                Paint paint = (Paint) this.b;
                if (((qib) this.d).e > 1) {
                    paint.setColor(ord.u0(ord.X5, (krd) this.c));
                    RectF rectF = an.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-an.M(1.66f), -an.M(1.66f));
                    canvas.drawRoundRect(rectF, an.M(13.0f), an.M(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 9:
                csb csbVar = ((esb) this.d).f;
                if (view == csbVar) {
                    canvas.save();
                    canvas.translate(((go) this.b).f(false, view.getX()), ((go) this.c).f(false, view.getY()));
                    csbVar.a(canvas);
                    canvas.restore();
                    return true;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                float min = Math.min(((bg4) this.c).f, getWidth() - an.M(24.0f));
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                RectF rectF = (RectF) this.d;
                float f = min / 2.0f;
                rectF.set(width - f, height - (an.M(38.0f) / 2.0f), width + f, (an.M(38.0f) / 2.0f) + height);
                int M = an.M(6.0f);
                eo0 eo0Var = (eo0) this.b;
                eo0Var.setBounds(((int) rectF.left) - M, ((int) rectF.top) - M, ((int) rectF.right) + M, ((int) rectF.bottom) + M);
                eo0Var.draw(canvas);
                return;
            case 10:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(ord.v0(null, ord.j7, false));
                canvas.save();
                TextPaint textPaint = (TextPaint) this.c;
                canvas.translate((getMeasuredWidth() - textPaint.measureText("500")) - an.M(8.0f), an.O(7.0f));
                RectF rectF2 = (RectF) this.d;
                rectF2.set(0.0f, 0.0f, textPaint.measureText("500"), textPaint.getTextSize());
                rectF2.inset(-an.M(6.0f), -an.M(3.0f));
                float textSize = (textPaint.getTextSize() / 2.0f) + an.M(3.0f);
                canvas.drawRoundRect(rectF2, textSize, textSize, paint);
                canvas.drawText("500", 0.0f, textPaint.getTextSize() - an.O(2.0f), textPaint);
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 11:
                if (((l5e) this.d).f != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void e0(float f, int i) {
    }

    public za1(Context context) {
        super(context);
    }

    public za1(k39 k39Var, Context context) {
        super(context);
        this.c = k39Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public za1(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.b = paint;
        this.c = textPaint;
        this.d = new RectF();
    }

    public za1(esb esbVar, Context context) {
        super(context);
        this.d = esbVar;
        d93 d93Var = d93.h;
        this.b = new go(this, 0L, 350L, d93Var);
        this.c = new go(this, 0L, 350L, d93Var);
    }

    public za1(is2 is2Var, Context context) {
        super(context);
        this.d = is2Var;
        this.b = new cd5(2);
        this.c = new cd5(8);
    }

    public za1(olb olbVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        qsd.s(imageView, ord.xi, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, tzg.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(an.o());
        qsd.X(textView, ord.A6, olbVar.K0);
        textView.setTextSize(1, 14.0f);
        addView(textView, tzg.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        qsd.X(textView2, ord.s6, olbVar.K0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, tzg.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    public za1(ib1 ib1Var, Context context) {
        super(context);
        krd krdVar;
        this.c = new bg4(0, this, d93.h, 350L, 0.0f);
        this.d = new RectF();
        setWillNotDraw(false);
        eo0 c = ib1Var.getBaseSimpleGlass().c.c(this, null, false);
        krdVar = ((e) ib1Var).resourceProvider;
        c.q(r1g.m(krdVar));
        c.r(an.M(6.0f));
        c.s(an.M(19.0f));
        this.b = c;
    }

    public za1(ji6 ji6Var, Context context) {
        super(context);
        this.d = ji6Var;
        hi6 hi6Var = new hi6(this, context);
        this.c = hi6Var;
        LinearLayout j = de9.j(context, 0);
        addView(j, tzg.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        j.addView(hi6Var, tzg.o(-2, -1));
        j.addView(textView, tzg.r(-2, -2, 16));
        setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        hi6Var.a(false);
    }

    public za1(vo5 vo5Var, Context context) {
        super(context);
        this.c = vo5Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public za1(l5e l5eVar, Context context, krd krdVar) {
        super(context);
        this.d = l5eVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new ro(this, krdVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        l5eVar.f.setCallback(this);
    }

    public za1(qib qibVar, Context context, krd krdVar) {
        super(context);
        this.d = qibVar;
        this.c = krdVar;
        this.b = new Paint(1);
    }
}
