package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import android.view.View;
public final class xh6 extends ReplacementSpan {
    public final int a;
    public View b;
    public final uh6 c;
    public final int d;
    public float e;
    public float f;
    public float h;
    public boolean n;
    public boolean r;

    public xh6(View view, int i, int i2, ule uleVar) {
        this.e = 1.0f;
        this.f = -1.0f;
        this.h = 1.0f;
        this.n = false;
        this.b = view;
        this.a = i;
        this.d = i2;
        uh6 uh6Var = new uh6(uleVar);
        this.c = uh6Var;
        uh6Var.j(4.0f);
    }

    public final void a(int i, int i2) {
        this.r = false;
        Integer valueOf = Integer.valueOf(i);
        uh6 uh6Var = this.c;
        uh6Var.o = valueOf;
        uh6Var.p = Integer.valueOf(i2);
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int alpha;
        View view;
        boolean z = this.n;
        int i6 = this.a;
        if (z && (view = this.b) != null && view.getMeasuredWidth() > 0) {
            i6 = ((this.b.getMeasuredWidth() - this.b.getPaddingLeft()) - this.b.getPaddingRight()) - i6;
        }
        float f2 = this.f;
        int i7 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        uh6 uh6Var = this.c;
        if (i7 > 0) {
            float f3 = (i3 + i5) / 2.0f;
            int i8 = (int) f;
            float f4 = f2 / 2.0f;
            uh6Var.setBounds(i8, (int) (f3 - f4), i6 + i8, (int) (f4 + f3));
        } else {
            int i9 = (int) f;
            float z2 = sh4.z(1.0f, this.e, zt6.A(2.0f, i5, i3) / 2.0f, i3);
            float f5 = this.d;
            uh6Var.setBounds(i9, (int) (z2 + f5), i6 + i9, (int) (((i5 - nm.M(2.0f)) - ((1.0f - this.e) * (zt6.A(2.0f, i5, i3) / 2.0f))) + f5));
        }
        if (this.r && paint != null) {
            int color = paint.getColor();
            uh6Var.f(yle.q1(0.1f, color), yle.q1(0.25f, color));
        }
        if (paint == null) {
            alpha = 255;
        } else {
            alpha = paint.getAlpha();
        }
        uh6Var.setAlpha((int) (alpha * this.h));
        uh6Var.draw(canvas);
        View view2 = this.b;
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        View view;
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = (int) fontMetrics.ascent;
            fontMetricsInt.bottom = (int) fontMetrics.bottom;
            fontMetricsInt.descent = (int) fontMetrics.descent;
            fontMetricsInt.leading = (int) fontMetrics.leading;
            fontMetricsInt.top = (int) fontMetrics.top;
        }
        boolean z = this.r;
        uh6 uh6Var = this.c;
        if (z || (uh6Var.o == null && uh6Var.p == null)) {
            this.r = true;
            int color = paint.getColor();
            uh6Var.f(yle.q1(0.1f, color), yle.q1(0.25f, color));
        }
        boolean z2 = this.n;
        int i3 = this.a;
        if (z2 && (view = this.b) != null && view.getMeasuredWidth() > 0) {
            return ((this.b.getMeasuredWidth() - this.b.getPaddingLeft()) - this.b.getPaddingRight()) - i3;
        }
        return i3;
    }

    public xh6(int i, View view) {
        this(view, i, nm.M(2.0f), null);
    }
}
