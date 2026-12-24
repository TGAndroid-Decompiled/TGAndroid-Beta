package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
public final class y4b extends View implements hg4 {
    public final fp0 H;
    public int I;
    public int J;
    public int K;
    public final v4b a;
    public final int b;
    public final x4b c;
    public final w4b d;
    public final Drawable e;
    public final tm2 f;
    public final TextPaint h;
    public final Paint n;
    public final RectF r;
    public CharSequence s;
    public float w;
    public final fp0 x;
    public final fp0 y;

    public y4b(Context context, v4b v4bVar, int i, String str, x4b x4bVar, w4b w4bVar) {
        super(context);
        float f;
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.n = new Paint(1);
        this.r = new RectF();
        m93 m93Var = m93.h;
        this.x = new fp0(0, this, m93Var, 380L, true);
        this.y = new fp0(1, this, m93Var, 250L, false);
        this.H = new fp0(2, this, m93Var, 380L, true);
        this.a = v4bVar;
        this.b = i;
        this.c = x4bVar;
        this.d = w4bVar;
        this.s = str;
        this.e = context.getDrawable(2131231251).mutate();
        tm2 tm2Var = new tm2(cn.M(18.0f), cn.M(2.0f), -1);
        this.f = tm2Var;
        tm2Var.setCallback(this);
        textPaint.setTypeface(cn.o());
        textPaint.setTextSize(cn.M(15.0f));
        d();
        CharSequence charSequence = this.s;
        if (charSequence != null) {
            f = textPaint.measureText(charSequence, 0, charSequence.length());
        } else {
            f = 0.0f;
        }
        this.w = f;
        setContentDescription(str);
        setOnClickListener(new rxa(this, (byte) 5));
    }

    public final void a(boolean z, boolean z2) {
        boolean z3;
        ig4 ig4Var;
        fp0 fp0Var = this.x;
        if (fp0Var.f == z && (z2 || (ig4Var = fp0Var.h) == null || !ig4Var.h)) {
            return;
        }
        v4b v4bVar = this.a;
        if (z2 && v4bVar.N()) {
            z3 = true;
        } else {
            z3 = false;
        }
        fp0Var.a(z, z3);
        w(0, fp0Var.e, 0.0f, null);
        v4bVar.requestLayout();
    }

    public final void b(boolean z) {
        this.y.a(z, this.a.N());
        invalidate();
    }

    public final void c(boolean z, boolean z2) {
        boolean z3;
        ig4 ig4Var;
        fp0 fp0Var = this.H;
        if (fp0Var.f == z && (z2 || (ig4Var = fp0Var.h) == null || !ig4Var.h)) {
            return;
        }
        v4b v4bVar = this.a;
        if (z2 && v4bVar.N()) {
            z3 = true;
        } else {
            z3 = false;
        }
        fp0Var.a(z, z3);
        w(2, fp0Var.e, 0.0f, null);
        v4bVar.requestLayout();
    }

    public final void d() {
        int i;
        v4b v4bVar = this.a;
        h8c h8cVar = v4bVar.a;
        this.I = l8c.u0(l8c.xi, h8cVar);
        this.J = or2.f(0.5f, l8c.u0(l8c.U6, h8cVar), this.I);
        int u0 = l8c.u0(l8c.Bi, h8cVar);
        this.K = u0;
        int i2 = v4bVar.u0;
        x4b x4bVar = this.c;
        x4b x4bVar2 = x4b.b;
        if (x4bVar != x4bVar2) {
            u0 = i2;
        }
        this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        this.f.b(u0);
        this.h.setColor(u0);
        if (x4bVar == x4bVar2) {
            i = l8c.q1(0.2f, this.K);
        } else {
            i = v4bVar.w0;
        }
        setBackground(l8c.W(i, cn.M(23.0f), cn.M(23.0f)));
        invalidate();
    }

    public int getButtonId() {
        return this.b;
    }

    public int getButtonWidth() {
        if (this.d != w4b.a && !TextUtils.isEmpty(this.s)) {
            return yz6.c(32.0f, (int) Math.ceil(this.w), cn.M(46.0f));
        }
        return cn.M(46.0f);
    }

    public w4b getShape() {
        return this.d;
    }

    public float getShownFactor() {
        return this.H.e;
    }

    public x4b getStyle() {
        return this.c;
    }

    public float getTargetVisibleFactor() {
        if (this.H.f) {
            if (this.c == x4b.b || this.x.f) {
                return 1.0f;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public float getVisibleFactor() {
        float f;
        float f2 = this.H.e;
        if (this.c == x4b.b) {
            f = 1.0f;
        } else {
            f = this.x.e;
        }
        return f2 * f;
    }

    @Override
    public final boolean isShown() {
        return this.H.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float width = getWidth();
        float height = getHeight();
        if (this.c == x4b.b) {
            int f2 = or2.f(this.x.e, this.J, this.I);
            Paint paint = this.n;
            paint.setColor(f2);
            RectF rectF = this.r;
            rectF.set(0.0f, 0.0f, width, height);
            float f3 = height / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        float f4 = this.y.e;
        if (f4 < 1.0f) {
            float V1 = cn.V1(1.0f, 0.6f, f4);
            canvas.save();
            canvas.scale(V1, V1, width / 2.0f, height / 2.0f);
            float f5 = 1.0f - f4;
            int i = (int) (f5 * 255.0f);
            if (this.d != w4b.a && !TextUtils.isEmpty(this.s)) {
                TextPaint textPaint = this.h;
                int alpha = textPaint.getAlpha();
                textPaint.setAlpha((int) (alpha * f5));
                float descent = ((height - textPaint.descent()) - textPaint.ascent()) / 2.0f;
                CharSequence charSequence = this.s;
                f = 0.0f;
                canvas.drawText(charSequence, 0, charSequence.length(), (width - this.w) / 2.0f, descent, textPaint);
                textPaint.setAlpha(alpha);
            } else {
                f = 0.0f;
                Drawable drawable = this.e;
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = drawable.getIntrinsicHeight();
                drawable.setBounds((int) ((width - intrinsicWidth) / 2.0f), (int) ((height - intrinsicHeight) / 2.0f), (int) ((intrinsicWidth + width) / 2.0f), (int) ((intrinsicHeight + height) / 2.0f));
                drawable.setAlpha(i);
                drawable.draw(canvas);
            }
            canvas.restore();
        } else {
            f = 0.0f;
        }
        if (f4 > f) {
            float V12 = cn.V1(0.6f, 1.0f, f4);
            canvas.save();
            canvas.scale(V12, V12, width / 2.0f, height / 2.0f);
            tm2 tm2Var = this.f;
            tm2Var.setBounds(0, 0, (int) width, (int) height);
            tm2Var.setAlpha((int) (f4 * 255.0f));
            tm2Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(getButtonWidth(), cn.M(46.0f));
    }

    public void setText(CharSequence charSequence) {
        float f;
        if (TextUtils.equals(this.s, charSequence)) {
            return;
        }
        this.s = charSequence;
        setContentDescription(charSequence);
        CharSequence charSequence2 = this.s;
        if (charSequence2 != null) {
            f = this.h.measureText(charSequence2, 0, charSequence2.length());
        } else {
            f = 0.0f;
        }
        this.w = f;
        requestLayout();
        this.a.requestLayout();
    }

    @Override
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        this.a.invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.f && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 0 || i == 2) {
            this.a.s();
        }
        invalidate();
    }

    @Override
    public final void v0(float f, int i) {
    }
}
