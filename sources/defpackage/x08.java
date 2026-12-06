package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Region;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public class x08 extends FrameLayout implements kvb {
    public static final qta J;
    public static final qta K;
    public static final qta L;
    public boolean E;
    public boolean F;
    public boolean G;
    public final nvb H;
    public float I;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final jxa e;
    public float f;
    public final jxa h;
    public float n;
    public final jxa r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        qta qtaVar = new qta(new ts7((byte) 9), new ts7((byte) 10));
        qtaVar.c = 100.0f;
        J = qtaVar;
        qta qtaVar2 = new qta(new ts7((byte) 11), new ts7((byte) 12));
        qtaVar2.c = 100.0f;
        K = qtaVar2;
        qta qtaVar3 = new qta(new ts7((byte) 13), new ts7((byte) 14));
        qtaVar3.c = 100.0f;
        L = qtaVar3;
    }

    public x08(Context context, nvb nvbVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new jxa(this, J);
        this.h = new jxa(this, K);
        this.r = new jxa(this, L);
        float max = Math.max(2, ul.M(0.5f));
        this.w = max;
        this.x = ul.M(1.6667f);
        this.H = nvbVar;
        setWillNotDraw(false);
        textPaint.setTextSize(ul.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, ul.M(6.0f), 0, 0);
    }

    public static void d(jxa jxaVar, float f) {
        float f2 = f * 100.0f;
        kxa kxaVar = jxaVar.m;
        if (kxaVar != null && f2 == ((float) kxaVar.i)) {
            return;
        }
        jxaVar.d();
        kxa kxaVar2 = new kxa(f2);
        kxaVar2.b(500.0f);
        kxaVar2.a(1.0f);
        kxaVar2.i = f2;
        jxaVar.m = kxaVar2;
        jxaVar.h();
    }

    private void setColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    public final void a(float f) {
        d(this.r, f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.H6));
        hashSet.add(Integer.valueOf(svb.I6));
        hashSet.add(Integer.valueOf(svb.q7));
        hashSet.add(Integer.valueOf(svb.k6));
        hashSet.add(Integer.valueOf(svb.l6));
    }

    public final void b(float f, float f2, boolean z) {
        if (!z) {
            this.f = f;
            this.n = f2;
            if (!this.E) {
                float f3 = this.x;
                float f4 = this.w;
                this.c.setStrokeWidth(((f3 - f4) * f) + f4);
            }
            f();
            return;
        }
        d(this.e, f);
        d(this.h, f2);
    }

    public final void c(boolean z, boolean z2) {
        float f;
        float f2 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z2) {
            f2 = 1.0f;
        }
        b(f, f2, true);
    }

    public final void e(EditTextBoldCursor editTextBoldCursor) {
        this.y = editTextBoldCursor;
        invalidate();
    }

    public final void f() {
        float f;
        int i = svb.H6;
        nvb nvbVar = this.H;
        int w0 = svb.w0(i, nvbVar);
        int w02 = svb.w0(svb.I6, nvbVar);
        float f2 = 0.0f;
        if (this.E && !this.G) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f3 = qo2.f(f, w0, w02);
        int i2 = svb.q7;
        this.d.setColor(qo2.f(this.s, f3, svb.w0(i2, nvbVar)));
        int w03 = svb.w0(svb.k6, nvbVar);
        int w04 = svb.w0(svb.l6, nvbVar);
        if (!this.E || this.G) {
            f2 = this.f;
        }
        setColor(qo2.f(this.s, qo2.f(f2, w03, w04), svb.w0(i2, nvbVar)));
    }

    public EditText getAttachedEditText() {
        return this.y;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        float f3;
        float f4;
        float f5;
        super.onDraw(canvas);
        int i = svb.H6;
        nvb nvbVar = this.H;
        int w0 = svb.w0(i, nvbVar);
        int w02 = svb.w0(svb.I6, nvbVar);
        if (this.E && !this.G) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f6 = qo2.f(f, w0, w02);
        int i2 = svb.q7;
        int f7 = qo2.f(this.s, f6, svb.w0(i2, nvbVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f7);
        int w03 = svb.w0(svb.k6, nvbVar);
        int w04 = svb.w0(svb.l6, nvbVar);
        if (this.E && !this.G) {
            f2 = 0.0f;
        } else {
            f2 = this.f;
        }
        int f8 = qo2.f(this.s, qo2.f(f2, w03, w04), svb.w0(i2, nvbVar));
        Paint paint = this.c;
        paint.setColor(f8);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - ul.M(1.75f));
        float textSize = (textPaint.getTextSize() / 2.0f) + (getHeight() / 2.0f);
        EditTextBoldCursor editTextBoldCursor = this.y;
        if ((editTextBoldCursor == null || editTextBoldCursor.length() != 0 || !TextUtils.isEmpty(this.y.getHint())) && !this.E && !this.F) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = z;
        if (z2) {
            float f9 = 1.0f - this.n;
            paddingTop += (textSize - paddingTop) * f9;
            f3 = f9 * this.I;
        } else {
            f3 = 0.0f;
        }
        float f10 = paddingTop;
        float strokeWidth = paint.getStrokeWidth();
        float f11 = 0.75f;
        if (z2) {
            f11 = xg4.A(1.0f, this.n, 0.25f, 0.75f);
        }
        float f12 = f11;
        float measureText = textPaint.measureText(this.b) * f12;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(ul.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - ul.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, ul.M(8.0f), ul.M(8.0f), paint);
        canvas.restore();
        float M = ul.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float width = ((getWidth() - strokeWidth) - getPaddingRight()) - ul.M(6.0f);
        float f13 = (measureText / 2.0f) + M;
        float M2 = ((M + measureText) + ul.M(10.0f)) - f13;
        if (z2) {
            f4 = this.n;
        } else {
            f4 = 1.0f;
        }
        canvas.drawLine((M2 * f4) + f13, paddingTop2, width, paddingTop2, paint);
        float M3 = f13 + ul.M(4.0f);
        float f14 = M - M3;
        if (z2) {
            f5 = this.n;
        } else {
            f5 = 1.0f;
        }
        canvas.drawLine(M, paddingTop2, (f14 * f5) + M3, paddingTop2, paint);
        canvas.save();
        canvas.scale(f12, f12, ul.M(18.0f) + getPaddingLeft(), f10);
        canvas.drawText(this.b, ul.M(14.0f) + getPaddingLeft() + f3, f10, textPaint);
        canvas.restore();
    }

    public void setForceForceUseCenter(boolean z) {
        this.E = z;
        this.G = z;
        invalidate();
    }

    public void setForceUseCenter(boolean z) {
        this.E = z;
        invalidate();
    }

    public void setForceUseCenter2(boolean z) {
        this.F = z;
    }

    public void setLeftPadding(float f) {
        this.I = f;
        invalidate();
    }

    public void setText(String str) {
        this.b = str;
        invalidate();
    }

    public void updateColors() {
        try {
            f();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
