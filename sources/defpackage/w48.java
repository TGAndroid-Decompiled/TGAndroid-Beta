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
public class w48 extends FrameLayout implements rle {
    public static final yva M;
    public static final yva N;
    public static final yva O;
    public boolean H;
    public boolean I;
    public boolean J;
    public final ule K;
    public float L;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final sza e;
    public float f;
    public final sza h;
    public float n;
    public final sza r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        yva yvaVar = new yva(new dn7((byte) 14), new dn7((byte) 15));
        yvaVar.c = 100.0f;
        M = yvaVar;
        yva yvaVar2 = new yva(new dn7((byte) 16), new dn7((byte) 17));
        yvaVar2.c = 100.0f;
        N = yvaVar2;
        yva yvaVar3 = new yva(new dn7((byte) 18), new dn7((byte) 19));
        yvaVar3.c = 100.0f;
        O = yvaVar3;
    }

    public w48(Context context, ule uleVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new sza(this, M);
        this.h = new sza(this, N);
        this.r = new sza(this, O);
        float max = Math.max(2, nm.M(0.5f));
        this.w = max;
        this.x = nm.M(1.6667f);
        this.K = uleVar;
        setWillNotDraw(false);
        textPaint.setTextSize(nm.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, nm.M(6.0f), 0, 0);
    }

    public static void d(sza szaVar, float f) {
        float f2 = f * 100.0f;
        tza tzaVar = szaVar.m;
        if (tzaVar != null && f2 == ((float) tzaVar.i)) {
            return;
        }
        szaVar.d();
        tza tzaVar2 = new tza(f2);
        tzaVar2.b(500.0f);
        tzaVar2.a(1.0f);
        tzaVar2.i = f2;
        szaVar.m = tzaVar2;
        szaVar.h();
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
        hashSet.add(Integer.valueOf(yle.B6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.k7));
        hashSet.add(Integer.valueOf(yle.e6));
        hashSet.add(Integer.valueOf(yle.f6));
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
        int i = yle.B6;
        ule uleVar = this.K;
        int u0 = yle.u0(i, uleVar);
        int u02 = yle.u0(yle.C6, uleVar);
        float f2 = 0.0f;
        if (this.H && !this.J) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f3 = so2.f(f, u0, u02);
        int i2 = yle.k7;
        this.d.setColor(so2.f(this.s, f3, yle.u0(i2, uleVar)));
        int u03 = yle.u0(yle.e6, uleVar);
        int u04 = yle.u0(yle.f6, uleVar);
        if (!this.H || this.J) {
            f2 = this.f;
        }
        setColor(so2.f(this.s, so2.f(f2, u03, u04), yle.u0(i2, uleVar)));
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
        int i = yle.B6;
        ule uleVar = this.K;
        int u0 = yle.u0(i, uleVar);
        int u02 = yle.u0(yle.C6, uleVar);
        if (this.H && !this.J) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f6 = so2.f(f, u0, u02);
        int i2 = yle.k7;
        int f7 = so2.f(this.s, f6, yle.u0(i2, uleVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f7);
        int u03 = yle.u0(yle.e6, uleVar);
        int u04 = yle.u0(yle.f6, uleVar);
        if (this.H && !this.J) {
            f2 = 0.0f;
        } else {
            f2 = this.f;
        }
        int f8 = so2.f(this.s, so2.f(f2, u03, u04), yle.u0(i2, uleVar));
        Paint paint = this.c;
        paint.setColor(f8);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - nm.M(1.75f));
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
            f11 = sh4.z(1.0f, this.n, 0.25f, 0.75f);
        }
        float f12 = f11;
        float measureText = textPaint.measureText(this.b) * f12;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(nm.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - nm.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), paint);
        canvas.restore();
        float M2 = nm.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float width = ((getWidth() - strokeWidth) - getPaddingRight()) - nm.M(6.0f);
        float f13 = (measureText / 2.0f) + M2;
        float M3 = ((M2 + measureText) + nm.M(10.0f)) - f13;
        if (z2) {
            f4 = this.n;
        } else {
            f4 = 1.0f;
        }
        canvas.drawLine((M3 * f4) + f13, paddingTop2, width, paddingTop2, paint);
        float M4 = f13 + nm.M(4.0f);
        float f14 = M2 - M4;
        if (z2) {
            f5 = this.n;
        } else {
            f5 = 1.0f;
        }
        canvas.drawLine(M2, paddingTop2, (f14 * f5) + M4, paddingTop2, paint);
        canvas.save();
        canvas.scale(f12, f12, nm.M(18.0f) + getPaddingLeft(), f10);
        canvas.drawText(this.b, nm.M(14.0f) + getPaddingLeft() + f3, f10, textPaint);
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
            ug4.g(e, true);
        }
    }
}
