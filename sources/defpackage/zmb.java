package defpackage;

import android.content.Context;
import android.os.Build;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class zmb extends View {
    public final TextPaint a;
    public final ymb b;
    public CharSequence c;
    public Runnable d;
    public boolean e;
    public boolean f;
    public CharSequence h;
    public StaticLayout n;

    public zmb(Context context) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        this.b = new ymb(this, textPaint);
    }

    public final int a() {
        int i;
        if (this.e) {
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            if (getWidth() > 0) {
                i = b().getHeight();
            } else {
                i = 0;
            }
            return paddingBottom + i;
        }
        return getPaddingBottom() + getPaddingTop() + ((int) Math.ceil(this.b.B.a()));
    }

    public final StaticLayout b() {
        int max = Math.max(1, (getWidth() - getPaddingLeft()) - getPaddingRight());
        CharSequence charSequence = this.h;
        if (charSequence == null) {
            charSequence = "";
        }
        StaticLayout staticLayout = this.n;
        if (staticLayout == null || staticLayout.getText() != charSequence || this.n.getWidth() != max) {
            this.n = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.a, max).build();
        }
        return this.n;
    }

    public final void c(CharSequence charSequence, int i, int i2, int i3, int i4, boolean z) {
        boolean z2;
        int i5;
        this.h = charSequence;
        CharSequence charSequence2 = this.c;
        if (charSequence2 != null && i2 >= 0 && i4 > i2 && i4 <= charSequence2.length()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f = !z2;
        if (!this.e) {
            try {
                if (z2) {
                    this.b.j(charSequence, i, this.c.subSequence(i2, i4), Math.max(i2, Math.min(i3, i4)) - i2, z);
                } else {
                    ymb ymbVar = this.b;
                    ymbVar.getClass();
                    ymbVar.j(charSequence, charSequence.length(), null, 0, z);
                }
            } catch (Exception e) {
                ug4.g(e, true);
                this.e = true;
                this.n = null;
            }
        }
        try {
            i5 = a();
        } catch (Exception unused) {
            i5 = -1;
        }
        if (getMeasuredHeight() == 0 || i5 != getMeasuredHeight()) {
            requestLayout();
        }
        invalidate();
    }

    public final void d(od6 od6Var) {
        float lineSpacingExtra = od6Var.getLineSpacingExtra();
        float lineSpacingMultiplier = od6Var.getLineSpacingMultiplier();
        ymb ymbVar = this.b;
        ymbVar.m = lineSpacingExtra;
        ymbVar.n = lineSpacingMultiplier;
        if (Build.VERSION.SDK_INT >= 28) {
            ymbVar.o = od6Var.isFallbackLineSpacing();
        }
        this.a.setLetterSpacing(od6Var.getLetterSpacing());
    }

    public TextPaint getPaint() {
        return this.a;
    }

    public CharSequence getText() {
        return this.b.q;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            ymb ymbVar = this.b;
            View view = ymbVar.a;
            StaticLayout staticLayout = ymbVar.r;
            if (staticLayout != null) {
                ymbVar.C = nn.update(0, view, ymbVar.C, staticLayout);
            }
            StaticLayout staticLayout2 = ymbVar.u;
            if (staticLayout2 != null) {
                ymbVar.D = nn.update(0, view, ymbVar.D, staticLayout2);
            }
        } catch (Exception e) {
            ug4.g(e, true);
            this.e = true;
            this.n = null;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            ymb ymbVar = this.b;
            ymbVar.e.b = -1L;
            View view = ymbVar.a;
            nn.release(view, ymbVar.C);
            nn.release(view, ymbVar.D);
            ymbVar.D = null;
            ymbVar.C = null;
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zmb.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int paddingTop;
        int size = View.MeasureSpec.getSize(i);
        if (!this.e) {
            try {
                this.b.k((size - getPaddingLeft()) - getPaddingRight());
            } catch (Exception e) {
                ug4.g(e, true);
                this.e = true;
                this.n = null;
            }
        }
        try {
            paddingTop = a();
        } catch (Exception e2) {
            ug4.g(e2, true);
            paddingTop = getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(size, paddingTop);
    }

    public void setLinkColor(int i) {
        this.a.linkColor = i;
    }

    public void setOnSettled(Runnable runnable) {
        this.d = runnable;
    }

    public void setOriginal(CharSequence charSequence) {
        this.c = charSequence;
    }

    public void setTextColor(int i) {
        TextPaint textPaint = this.a;
        textPaint.setColor(i);
        textPaint.linkColor = i;
        this.b.e.g(yle.q1(0.03f, i), yle.q1(0.175f, i), yle.q1(0.2f, i), yle.q1(0.45f, i));
        invalidate();
    }

    public void setUntranslatedAlpha(float f) {
        this.b.k = f;
    }
}
