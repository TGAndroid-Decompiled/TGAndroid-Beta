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
public class wa8 extends FrameLayout implements hrd {
    public static final f5b M;
    public static final f5b N;
    public static final f5b O;
    public boolean H;
    public boolean I;
    public boolean J;
    public final krd K;
    public float L;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final z8b e;
    public float f;
    public final z8b h;
    public float n;
    public final z8b r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        f5b f5bVar = new f5b(new bt7((byte) 15), new bt7((byte) 16));
        f5bVar.c = 100.0f;
        M = f5bVar;
        f5b f5bVar2 = new f5b(new bt7((byte) 17), new bt7((byte) 18));
        f5bVar2.c = 100.0f;
        N = f5bVar2;
        f5b f5bVar3 = new f5b(new bt7((byte) 19), new bt7((byte) 20));
        f5bVar3.c = 100.0f;
        O = f5bVar3;
    }

    public wa8(Context context, krd krdVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new z8b(this, M);
        this.h = new z8b(this, N);
        this.r = new z8b(this, O);
        float max = Math.max(2, an.M(0.5f));
        this.w = max;
        this.x = an.M(1.6667f);
        this.K = krdVar;
        setWillNotDraw(false);
        textPaint.setTextSize(an.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, an.M(6.0f), 0, 0);
    }

    public static void d(z8b z8bVar, float f) {
        float f2 = f * 100.0f;
        a9b a9bVar = z8bVar.m;
        if (a9bVar != null && f2 == ((float) a9bVar.i)) {
            return;
        }
        z8bVar.d();
        a9b a9bVar2 = new a9b(f2);
        a9bVar2.b(500.0f);
        a9bVar2.a(1.0f);
        a9bVar2.i = f2;
        z8bVar.m = a9bVar2;
        z8bVar.h();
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
        hashSet.add(Integer.valueOf(ord.B6));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.k7));
        hashSet.add(Integer.valueOf(ord.e6));
        hashSet.add(Integer.valueOf(ord.f6));
    }

    public final void b(float f, float f2, boolean z) {
        if (!z) {
            this.f = f;
            this.n = f2;
            if (!this.H) {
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
        int i = ord.B6;
        krd krdVar = this.K;
        int u0 = ord.u0(i, krdVar);
        int u02 = ord.u0(ord.C6, krdVar);
        float f2 = 0.0f;
        if (this.H && !this.J) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f3 = gr2.f(f, u0, u02);
        int i2 = ord.k7;
        this.d.setColor(gr2.f(this.s, f3, ord.u0(i2, krdVar)));
        int u03 = ord.u0(ord.e6, krdVar);
        int u04 = ord.u0(ord.f6, krdVar);
        if (!this.H || this.J) {
            f2 = this.f;
        }
        setColor(gr2.f(this.s, gr2.f(f2, u03, u04), ord.u0(i2, krdVar)));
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
        int i = ord.B6;
        krd krdVar = this.K;
        int u0 = ord.u0(i, krdVar);
        int u02 = ord.u0(ord.C6, krdVar);
        if (this.H && !this.J) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f6 = gr2.f(f, u0, u02);
        int i2 = ord.k7;
        int f7 = gr2.f(this.s, f6, ord.u0(i2, krdVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f7);
        int u03 = ord.u0(ord.e6, krdVar);
        int u04 = ord.u0(ord.f6, krdVar);
        if (this.H && !this.J) {
            f2 = 0.0f;
        } else {
            f2 = this.f;
        }
        int f8 = gr2.f(this.s, gr2.f(f2, u03, u04), ord.u0(i2, krdVar));
        Paint paint = this.c;
        paint.setColor(f8);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - an.M(1.75f));
        float textSize = (textPaint.getTextSize() / 2.0f) + (getHeight() / 2.0f);
        EditTextBoldCursor editTextBoldCursor = this.y;
        if ((editTextBoldCursor == null || editTextBoldCursor.length() != 0 || !TextUtils.isEmpty(this.y.getHint())) && !this.H && !this.I) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = z;
        if (z2) {
            float f9 = 1.0f - this.n;
            paddingTop += (textSize - paddingTop) * f9;
            f3 = f9 * this.L;
        } else {
            f3 = 0.0f;
        }
        float f10 = paddingTop;
        float strokeWidth = paint.getStrokeWidth();
        float f11 = 0.75f;
        if (z2) {
            f11 = kl4.z(1.0f, this.n, 0.25f, 0.75f);
        }
        float f12 = f11;
        float measureText = textPaint.measureText(this.b) * f12;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(an.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - an.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, an.M(8.0f), an.M(8.0f), paint);
        canvas.restore();
        float M2 = an.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float width = ((getWidth() - strokeWidth) - getPaddingRight()) - an.M(6.0f);
        float f13 = (measureText / 2.0f) + M2;
        float M3 = ((M2 + measureText) + an.M(10.0f)) - f13;
        if (z2) {
            f4 = this.n;
        } else {
            f4 = 1.0f;
        }
        canvas.drawLine((M3 * f4) + f13, paddingTop2, width, paddingTop2, paint);
        float M4 = f13 + an.M(4.0f);
        float f14 = M2 - M4;
        if (z2) {
            f5 = this.n;
        } else {
            f5 = 1.0f;
        }
        canvas.drawLine(M2, paddingTop2, (f14 * f5) + M4, paddingTop2, paint);
        canvas.save();
        canvas.scale(f12, f12, an.M(18.0f) + getPaddingLeft(), f10);
        canvas.drawText(this.b, an.M(14.0f) + getPaddingLeft() + f3, f10, textPaint);
        canvas.restore();
    }

    public void setForceForceUseCenter(boolean z) {
        this.H = z;
        this.J = z;
        invalidate();
    }

    public void setForceUseCenter(boolean z) {
        this.H = z;
        invalidate();
    }

    public void setForceUseCenter2(boolean z) {
        this.I = z;
    }

    public void setLeftPadding(float f) {
        this.L = f;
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
            mk4.g(e, true);
        }
    }
}
