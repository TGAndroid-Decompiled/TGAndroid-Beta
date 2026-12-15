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
public class x28 extends FrameLayout implements vxb {
    public static final sva J;
    public static final sva K;
    public static final sva L;
    public boolean E;
    public boolean F;
    public boolean G;
    public final yxb H;
    public float I;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final mza e;
    public float f;
    public final mza h;
    public float n;
    public final mza r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        sva svaVar = new sva(new ps7((byte) 10), new ps7((byte) 11));
        svaVar.c = 100.0f;
        J = svaVar;
        sva svaVar2 = new sva(new ps7((byte) 12), new ps7((byte) 13));
        svaVar2.c = 100.0f;
        K = svaVar2;
        sva svaVar3 = new sva(new ps7((byte) 14), new ps7((byte) 15));
        svaVar3.c = 100.0f;
        L = svaVar3;
    }

    public x28(Context context, yxb yxbVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new mza(this, J);
        this.h = new mza(this, K);
        this.r = new mza(this, L);
        float max = Math.max(2, bm.M(0.5f));
        this.w = max;
        this.x = bm.M(1.6667f);
        this.H = yxbVar;
        setWillNotDraw(false);
        textPaint.setTextSize(bm.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, bm.M(6.0f), 0, 0);
    }

    public static void d(mza mzaVar, float f) {
        float f2 = f * 100.0f;
        nza nzaVar = mzaVar.m;
        if (nzaVar != null && f2 == ((float) nzaVar.i)) {
            return;
        }
        mzaVar.d();
        nza nzaVar2 = new nza(f2);
        nzaVar2.b(500.0f);
        nzaVar2.a(1.0f);
        nzaVar2.i = f2;
        mzaVar.m = nzaVar2;
        mzaVar.h();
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
        hashSet.add(Integer.valueOf(cyb.B6));
        hashSet.add(Integer.valueOf(cyb.C6));
        hashSet.add(Integer.valueOf(cyb.k7));
        hashSet.add(Integer.valueOf(cyb.e6));
        hashSet.add(Integer.valueOf(cyb.f6));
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
        int i = cyb.B6;
        yxb yxbVar = this.H;
        int u0 = cyb.u0(i, yxbVar);
        int u02 = cyb.u0(cyb.C6, yxbVar);
        float f2 = 0.0f;
        if (this.E && !this.G) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f3 = hp2.f(f, u0, u02);
        int i2 = cyb.k7;
        this.d.setColor(hp2.f(this.s, f3, cyb.u0(i2, yxbVar)));
        int u03 = cyb.u0(cyb.e6, yxbVar);
        int u04 = cyb.u0(cyb.f6, yxbVar);
        if (!this.E || this.G) {
            f2 = this.f;
        }
        setColor(hp2.f(this.s, hp2.f(f2, u03, u04), cyb.u0(i2, yxbVar)));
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
        int i = cyb.B6;
        yxb yxbVar = this.H;
        int u0 = cyb.u0(i, yxbVar);
        int u02 = cyb.u0(cyb.C6, yxbVar);
        if (this.E && !this.G) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f6 = hp2.f(f, u0, u02);
        int i2 = cyb.k7;
        int f7 = hp2.f(this.s, f6, cyb.u0(i2, yxbVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f7);
        int u03 = cyb.u0(cyb.e6, yxbVar);
        int u04 = cyb.u0(cyb.f6, yxbVar);
        if (this.E && !this.G) {
            f2 = 0.0f;
        } else {
            f2 = this.f;
        }
        int f8 = hp2.f(this.s, hp2.f(f2, u03, u04), cyb.u0(i2, yxbVar));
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
            f11 = io4.z(1.0f, this.n, 0.25f, 0.75f);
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
            bg4.g(e, true);
        }
    }
}
