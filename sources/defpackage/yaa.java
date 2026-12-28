package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
public final class yaa extends gh0 {
    public final ji2 s;
    public t8d w;
    public final TextPaint x;
    public final i7a y;

    public yaa(Context context, wie wieVar) {
        super(context, wieVar);
        int i;
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new i7a(this, (byte) 4);
        textPaint.setTextSize(nm.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        ji2 ji2Var = new ji2(21, wieVar, context);
        this.s = ji2Var;
        ji2Var.b(aje.v5, aje.d7, aje.w5);
        ji2Var.setDrawUnchecked(true);
        ji2Var.setDrawBackgroundAsArc(10);
        addView(ji2Var);
        ji2Var.a(false, false);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ji2Var.setLayoutParams(nqh.d(24, 24.0f, i | 16, 13.0f, 0.0f, 14.0f, 0.0f));
    }

    @Override
    public final int a() {
        return 22;
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final void c(boolean z, boolean z2) {
        ji2 ji2Var = this.s;
        if (ji2Var.getVisibility() == 0) {
            ji2Var.a(z, z2);
        }
    }

    @Override
    public final void d() {
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z = ki6.a0;
        int i3 = 3;
        if (z) {
            i = 5;
        } else {
            i = 3;
        }
        int i4 = i | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = 52.0f;
        }
        if (z) {
            f2 = 52.0f;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(nqh.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = ki6.a0;
        if (z2) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i5 = i2 | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = 52.0f;
        }
        if (z2) {
            f4 = 52.0f;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(nqh.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        boolean z3 = ki6.a0;
        if (z3) {
            i3 = 5;
        }
        int i6 = i3 | 16;
        if (z3) {
            f5 = 15.0f;
        } else {
            f5 = 20.0f;
        }
        if (z3) {
            f6 = 20.0f;
        } else {
            f6 = 15.0f;
        }
        this.f.setLayoutParams(nqh.d(22, 22.0f, i6, f5, 0.0f, f6, 0.0f));
    }

    public final void f() {
        t8d t8dVar = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence p = nz3.p(ki6.E0(t8dVar.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (p != null) {
            spannableStringBuilder.append(p).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new xaa(16), p.length(), p.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new xaa(34), 0, 1, 0);
        }
        String i0 = ki6.i0(2131750439, t8dVar.iso2);
        if (TextUtils.isEmpty(i0)) {
            i0 = t8dVar.default_name;
        }
        spannableStringBuilder.append((CharSequence) i0);
        this.d.k(spannableStringBuilder);
    }

    public t8d getCountry() {
        return this.w;
    }

    @Override
    public int getFullHeight() {
        return 44;
    }
}
