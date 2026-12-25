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
public final class y3b extends View implements fg4 {
    public final ep0 H;
    public int I;
    public int J;
    public int K;
    public final v3b a;
    public final int b;
    public final x3b c;
    public final w3b d;
    public final Drawable e;
    public final rm2 f;
    public final TextPaint h;
    public final Paint n;
    public final RectF r;
    public CharSequence s;
    public float w;
    public final ep0 x;
    public final ep0 y;

    public y3b(Context context, v3b v3bVar, int i, String str, x3b x3bVar, w3b w3bVar) {
        super(context);
        float f;
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.n = new Paint(1);
        this.r = new RectF();
        k93 k93Var = k93.h;
        this.x = new ep0(0, this, k93Var, 380L, true);
        this.y = new ep0(1, this, k93Var, 250L, false);
        this.H = new ep0(2, this, k93Var, 380L, true);
        this.a = v3bVar;
        this.b = i;
        this.c = x3bVar;
        this.d = w3bVar;
        this.s = str;
        this.e = context.getDrawable(2131231251).mutate();
        rm2 rm2Var = new rm2(cn.M(18.0f), cn.M(2.0f), -1);
        this.f = rm2Var;
        rm2Var.setCallback(this);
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
        setOnClickListener(new usa(this, (byte) 6));
    }

    public final void a(boolean z, boolean z2) {
        boolean z3;
        gg4 gg4Var;
        ep0 ep0Var = this.x;
        if (ep0Var.f == z && (z2 || (gg4Var = ep0Var.h) == null || !gg4Var.h)) {
            return;
        }
        v3b v3bVar = this.a;
        if (z2 && v3bVar.O()) {
            z3 = true;
        } else {
            z3 = false;
        }
        ep0Var.a(z, z3);
        w(0, ep0Var.e, 0.0f, null);
        v3bVar.requestLayout();
    }

    public final void b(boolean z) {
        this.y.a(z, this.a.O());
        invalidate();
    }

    public final void c(boolean z, boolean z2) {
        boolean z3;
        gg4 gg4Var;
        ep0 ep0Var = this.H;
        if (ep0Var.f == z && (z2 || (gg4Var = ep0Var.h) == null || !gg4Var.h)) {
            return;
        }
        v3b v3bVar = this.a;
        if (z2 && v3bVar.O()) {
            z3 = true;
        } else {
            z3 = false;
        }
        ep0Var.a(z, z3);
        w(2, ep0Var.e, 0.0f, null);
        v3bVar.requestLayout();
    }

    public final void d() {
        int i;
        v3b v3bVar = this.a;
        z6c z6cVar = v3bVar.a;
        this.I = d7c.u0(d7c.xi, z6cVar);
        this.J = mr2.f(0.5f, d7c.u0(d7c.U6, z6cVar), this.I);
        int u0 = d7c.u0(d7c.Bi, z6cVar);
        this.K = u0;
        int i2 = v3bVar.u0;
        x3b x3bVar = this.c;
        x3b x3bVar2 = x3b.b;
        if (x3bVar != x3bVar2) {
            u0 = i2;
        }
        this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        this.f.b(u0);
        this.h.setColor(u0);
        if (x3bVar == x3bVar2) {
            i = d7c.q1(0.2f, this.K);
        } else {
            i = v3bVar.w0;
        }
        setBackground(d7c.W(i, cn.M(23.0f), cn.M(23.0f)));
        invalidate();
    }

    public int getButtonId() {
        return this.b;
    }

    public int getButtonWidth() {
        if (this.d != w3b.a && !TextUtils.isEmpty(this.s)) {
            return jz6.d(32.0f, (int) Math.ceil(this.w), cn.M(46.0f));
        }
        return cn.M(46.0f);
    }

    public w3b getShape() {
        return this.d;
    }

    public float getShownFactor() {
        return this.H.e;
    }

    public x3b getStyle() {
        return this.c;
    }

    public float getTargetVisibleFactor() {
        if (this.H.f) {
            if (this.c == x3b.b || this.x.f) {
                return 1.0f;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public float getVisibleFactor() {
        float f;
        float f2 = this.H.e;
        if (this.c == x3b.b) {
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
        if (this.c == x3b.b) {
            int f2 = mr2.f(this.x.e, this.J, this.I);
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
            if (this.d != w3b.a && !TextUtils.isEmpty(this.s)) {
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
            rm2 rm2Var = this.f;
            rm2Var.setBounds(0, 0, (int) width, (int) height);
            rm2Var.setAlpha((int) (f4 * 255.0f));
            rm2Var.draw(canvas);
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
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 0 || i == 2) {
            this.a.t();
        }
        invalidate();
    }

    @Override
    public final void u0(float f, int i) {
    }
}
