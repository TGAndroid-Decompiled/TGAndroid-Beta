package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class xqf extends FrameLayout {
    public boolean H;
    public boolean I;
    public final View a;
    public final EditTextBoldCursor b;
    public final View c;
    public final wie d;
    public final omf e;
    public final omf f;
    public final Paint h;
    public final TextPaint n;
    public final RectF r;
    public ValueAnimator s;
    public float w;
    public float x;
    public in0 y;

    public xqf(Context context, View view, wie wieVar, omf omfVar, omf omfVar2, omf omfVar3) {
        super(context);
        this.h = new Paint(1);
        this.n = new TextPaint(1);
        this.r = new RectF();
        this.x = 1.0f;
        this.a = view;
        this.d = wieVar;
        this.e = omfVar;
        this.f = omfVar3;
        setWillNotDraw(false);
        addView(view, nqh.e(-2, 40, 51));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setTextSize(15.0f);
        int i = aje.A6;
        cke.X(editTextBoldCursor, i, wieVar);
        cke.D(editTextBoldCursor, aje.B6, wieVar);
        cke.l(editTextBoldCursor, 30, i, wieVar);
        editTextBoldCursor.setHint(ki6.M0(2131742448, null));
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setGravity(16);
        editTextBoldCursor.setImeOptions(3);
        editTextBoldCursor.setVisibility(4);
        editTextBoldCursor.setEnabled(false);
        editTextBoldCursor.setOnEditorActionListener(new o2f(this, (byte) 2));
        editTextBoldCursor.addTextChangedListener(new e2f(omfVar2, (byte) 4));
        addView(editTextBoldCursor, nqh.d(-1, 40.0f, 48, 40.0f, 0.0f, 44.0f, 0.0f));
        View view2 = new View(context);
        this.c = view2;
        view2.setContentDescription(ki6.M0(2131745398, null));
        int i2 = aje.c6;
        Drawable d0 = aje.d0(aje.u0(i2, wieVar), 1, -1);
        yje M = cke.M(i2);
        view2.setBackground(d0);
        cke.j(view2, d0, null, M, wieVar);
        view2.setOnClickListener(new kye(this, (byte) 6));
        addView(view2, nqh.e(40, 40, 53));
    }

    public static float c(float f, float f2, float f3) {
        float max = Math.max(0.0f, Math.min(1.0f, (f3 - f) / (f2 - f)));
        return emb.B(max, 2.0f, 3.0f, max * max);
    }

    public final void a() {
        if (!this.H) {
            return;
        }
        this.I = true;
        EditTextBoldCursor editTextBoldCursor = this.b;
        nm.x1(editTextBoldCursor);
        editTextBoldCursor.clearFocus();
    }

    public final void b(boolean z) {
        int i;
        float f;
        long j;
        if (this.H == z) {
            return;
        }
        this.H = z;
        this.I = false;
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            this.s = null;
            valueAnimator.cancel();
        }
        EditTextBoldCursor editTextBoldCursor = this.b;
        editTextBoldCursor.setEnabled(z);
        editTextBoldCursor.setVisibility(0);
        if (z) {
            i = 2131751964;
        } else {
            i = 2131745398;
        }
        this.c.setContentDescription(ki6.M0(i, null));
        if (!z) {
            nm.x1(editTextBoldCursor);
            editTextBoldCursor.clearFocus();
            editTextBoldCursor.setText("");
        }
        this.e.a(Boolean.valueOf(z));
        float f2 = this.w;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.s = ofFloat;
        if (z) {
            j = 380;
        } else {
            j = 300;
        }
        ofFloat.setDuration(j);
        this.s.setInterpolator(h63.h);
        this.a.setVisibility(0);
        this.s.addUpdateListener(new spf(this, (byte) 2));
        this.s.addListener(new igf(this, (byte) 13));
        this.s.start();
    }

    @Override
    public final void onDetachedFromWindow() {
        float f;
        float f2;
        float f3;
        int i;
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            this.s = null;
            valueAnimator.cancel();
        }
        float f4 = 1.0f;
        if (this.H) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.w = f;
        this.f.a(Float.valueOf(f));
        if (this.H) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        View view = this.a;
        view.setAlpha(f2);
        if (this.H) {
            f3 = 0.94f;
        } else {
            f3 = 1.0f;
        }
        view.setScaleX(f3);
        int i2 = 0;
        if (this.H) {
            i = 4;
        } else {
            i = 0;
        }
        view.setVisibility(i);
        if (!this.H) {
            f4 = 0.0f;
        }
        EditTextBoldCursor editTextBoldCursor = this.b;
        editTextBoldCursor.setAlpha(f4);
        editTextBoldCursor.setTranslationX(0.0f);
        if (!this.H) {
            i2 = 4;
        }
        editTextBoldCursor.setVisibility(i2);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float max = Math.max(this.x, this.w);
        if (max > 0.0f) {
            int i = (max > 1.0f ? 1 : (max == 1.0f ? 0 : -1));
            if (i < 0) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), Math.round(max * 255.0f));
                float f = (max * 0.2f) + 0.8f;
                float M = nm.M(40.0f) / 2.0f;
                canvas.scale(f, f, getWidth() - M, M);
            }
            float M2 = nm.M(40.0f);
            float f2 = M2 / 2.0f;
            float width = getWidth() - f2;
            float f3 = 1.0f - this.w;
            RectF rectF = this.r;
            rectF.set(f3 * (getWidth() - M2), 0.0f, getWidth(), M2);
            in0 in0Var = this.y;
            wie wieVar = this.d;
            Paint paint = this.h;
            if (in0Var != null) {
                in0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.y.draw(canvas);
            } else {
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(aje.u0(aje.X5, wieVar));
                canvas.drawRoundRect(rectF, f2, f2, paint);
            }
            paint.setColor(aje.u0(aje.A6, wieVar));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(nm.M(1.9f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            float c = c(0.08f, 0.85f, this.w);
            float f4 = 1.0f - c;
            float M3 = nm.M(6.0f) * f4;
            if (M3 > 0.3f) {
                canvas.drawCircle(width - (nm.M(1.5f) * f4), f2 - (nm.M(1.5f) * f4), M3, paint);
            }
            float M4 = (nm.M(2.6f) * f4) - (nm.M(5.0f) * c);
            float M5 = (nm.M(5.0f) * c) + (nm.M(6.5f) * f4);
            canvas.drawLine(width + M4, M4 + f2, width + M5, M5 + f2, paint);
            float M6 = nm.M(5.0f) * c;
            if (M6 > 0.3f) {
                canvas.drawLine(width + M6, f2 - M6, width - M6, f2 + M6, paint);
            }
            paint.setAlpha(Math.round(c(0.3f, 0.9f, this.w) * 255.0f));
            float d = ((1.0f - this.w) * h50.d(80.0f, getWidth(), 0)) + nm.M(22.0f);
            canvas.drawCircle(d - nm.M(1.0f), f2 - nm.M(1.0f), nm.M(5.0f), paint);
            canvas.drawLine(nm.M(3.0f) + d, nm.M(3.0f) + f2, d + nm.M(7.0f), f2 + nm.M(7.0f), paint);
            paint.setAlpha(255);
            if (i < 0) {
                canvas.restore();
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextPaint textPaint = this.n;
        textPaint.setTextSize(nm.M(14.0f));
        textPaint.setTypeface(nm.o());
        int M = nm.M(62.0f) + ((int) Math.ceil(textPaint.measureText(ki6.M0(2131742342, null)))) + ((int) Math.ceil(textPaint.measureText(ki6.M0(2131742613, null))));
        int size = View.MeasureSpec.getSize(i);
        int min = Math.min(M, Math.max(0, size - nm.M(48.0f)));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.a.getLayoutParams();
        layoutParams.width = min;
        layoutParams.leftMargin = Math.max(0, Math.min((size - min) / 2, (size - nm.M(48.0f)) - min));
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.y && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
