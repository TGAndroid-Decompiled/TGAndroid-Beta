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
public class y28 extends FrameLayout implements xxb {
    public static final tva J;
    public static final tva K;
    public static final tva L;
    public boolean E;
    public boolean F;
    public boolean G;
    public final ayb H;
    public float I;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final nza e;
    public float f;
    public final nza h;
    public float n;
    public final nza r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        tva tvaVar = new tva(new qs7((byte) 10), new qs7((byte) 11));
        tvaVar.c = 100.0f;
        J = tvaVar;
        tva tvaVar2 = new tva(new qs7((byte) 12), new qs7((byte) 13));
        tvaVar2.c = 100.0f;
        K = tvaVar2;
        tva tvaVar3 = new tva(new qs7((byte) 14), new qs7((byte) 15));
        tvaVar3.c = 100.0f;
        L = tvaVar3;
    }

    public y28(Context context, ayb aybVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new nza(this, J);
        this.h = new nza(this, K);
        this.r = new nza(this, L);
        float max = Math.max(2, bm.M(0.5f));
        this.w = max;
        this.x = bm.M(1.6667f);
        this.H = aybVar;
        setWillNotDraw(false);
        textPaint.setTextSize(bm.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, bm.M(6.0f), 0, 0);
    }

    public static void d(nza nzaVar, float f) {
        float f2 = f * 100.0f;
        oza ozaVar = nzaVar.m;
        if (ozaVar != null && f2 == ((float) ozaVar.i)) {
            return;
        }
        nzaVar.d();
        oza ozaVar2 = new oza(f2);
        ozaVar2.b(500.0f);
        ozaVar2.a(1.0f);
        ozaVar2.i = f2;
        nzaVar.m = ozaVar2;
        nzaVar.h();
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
        hashSet.add(Integer.valueOf(eyb.B6));
        hashSet.add(Integer.valueOf(eyb.C6));
        hashSet.add(Integer.valueOf(eyb.k7));
        hashSet.add(Integer.valueOf(eyb.e6));
        hashSet.add(Integer.valueOf(eyb.f6));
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
        int i = eyb.B6;
        ayb aybVar = this.H;
        int u0 = eyb.u0(i, aybVar);
        int u02 = eyb.u0(eyb.C6, aybVar);
        float f2 = 0.0f;
        if (this.E && !this.G) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f3 = hp2.f(f, u0, u02);
        int i2 = eyb.k7;
        this.d.setColor(hp2.f(this.s, f3, eyb.u0(i2, aybVar)));
        int u03 = eyb.u0(eyb.e6, aybVar);
        int u04 = eyb.u0(eyb.f6, aybVar);
        if (!this.E || this.G) {
            f2 = this.f;
        }
        setColor(hp2.f(this.s, hp2.f(f2, u03, u04), eyb.u0(i2, aybVar)));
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
        int i = eyb.B6;
        ayb aybVar = this.H;
        int u0 = eyb.u0(i, aybVar);
        int u02 = eyb.u0(eyb.C6, aybVar);
        if (this.E && !this.G) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f6 = hp2.f(f, u0, u02);
        int i2 = eyb.k7;
        int f7 = hp2.f(this.s, f6, eyb.u0(i2, aybVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f7);
        int u03 = eyb.u0(eyb.e6, aybVar);
        int u04 = eyb.u0(eyb.f6, aybVar);
        if (this.E && !this.G) {
            f2 = 0.0f;
        } else {
            f2 = this.f;
        }
        int f8 = hp2.f(this.s, hp2.f(f2, u03, u04), eyb.u0(i2, aybVar));
        Paint paint = this.c;
        paint.setColor(f8);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - bm.M(1.75f));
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
            f11 = jo4.z(1.0f, this.n, 0.25f, 0.75f);
        }
        float f12 = f11;
        float measureText = textPaint.measureText(this.b) * f12;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(bm.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - bm.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), paint);
        canvas.restore();
        float M = bm.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float width = ((getWidth() - strokeWidth) - getPaddingRight()) - bm.M(6.0f);
        float f13 = (measureText / 2.0f) + M;
        float M2 = ((M + measureText) + bm.M(10.0f)) - f13;
        if (z2) {
            f4 = this.n;
        } else {
            f4 = 1.0f;
        }
        canvas.drawLine((M2 * f4) + f13, paddingTop2, width, paddingTop2, paint);
        float M3 = f13 + bm.M(4.0f);
        float f14 = M - M3;
        if (z2) {
            f5 = this.n;
        } else {
            f5 = 1.0f;
        }
        canvas.drawLine(M, paddingTop2, (f14 * f5) + M3, paddingTop2, paint);
        canvas.save();
        canvas.scale(f12, f12, bm.M(18.0f) + getPaddingLeft(), f10);
        canvas.drawText(this.b, bm.M(14.0f) + getPaddingLeft() + f3, f10, textPaint);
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
            cg4.g(e, true);
        }
    }
}
