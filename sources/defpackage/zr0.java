package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.tl.TL_keyboard;
public final class zr0 extends FrameLayout {
    public final ysa a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final bs0 n;

    public zr0(bs0 bs0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = bs0Var;
        this.c = keyboardButton;
        ysa ysaVar = new ysa(context);
        this.a = ysaVar;
        ysaVar.r = false;
        ysaVar.setTextSize(1, 14.0f);
        ysaVar.setTypeface(pm.o());
        ws7.i(ysaVar);
        addView(ysaVar, g2i.e(-2, -2, 17));
        ws7.i(ysaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        h9c h9cVar = keyboardButton.style;
        if (h9cVar != null && h9cVar.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new pn(keyboardButton.style.icon, ysaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(wx3.m(keyboardButton.text, ysaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        bwe.s(imageView, ave.Jf, bs0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (jvd.b(keyboardButton)) {
            imageView.setImageResource(2131230903);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, g2i.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        ysaVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        int i4;
        int i5;
        int i6;
        int q1;
        int l;
        int M = pm.M(21.0f);
        int M2 = pm.M(11.0f);
        int i7 = ave.Kf;
        wue wueVar = this.n.a;
        int u0 = ave.u0(i7, wueVar);
        int u02 = ave.u0(ave.Lf, wueVar);
        int u03 = ave.u0(ave.Jf, wueVar);
        h9c h9cVar = this.c.style;
        if (h9cVar != null) {
            if (h9cVar.bg_primary) {
                q1 = ave.q1(0.8f, ave.u0(ave.Ml, wueVar));
                l = en2.l(ave.u0(ave.c6, wueVar), q1);
            } else if (h9cVar.bg_danger) {
                q1 = ave.q1(0.8f, ave.u0(ave.Nl, wueVar));
                l = en2.l(ave.u0(ave.c6, wueVar), q1);
            } else if (h9cVar.bg_success) {
                q1 = ave.q1(0.8f, ave.u0(ave.Ol, wueVar));
                l = en2.l(ave.u0(ave.c6, wueVar), q1);
            }
            i = q1;
            i2 = l;
            u03 = -1;
            this.b.setColorFilter(u03);
            this.a.setTextColor(u03);
            z = this.d;
            if (!z && this.e) {
                i3 = M;
            } else {
                i3 = M2;
            }
            z2 = this.f;
            if (!z2 && this.e) {
                i4 = M;
            } else {
                i4 = M2;
            }
            if (!z2 && this.h) {
                i5 = M;
            } else {
                i5 = M2;
            }
            if (!z && this.h) {
                i6 = M;
            } else {
                i6 = M2;
            }
            setBackground(ave.h0(i3, i4, i5, i6, i, i2, i2));
        }
        i = u0;
        i2 = u02;
        this.b.setColorFilter(u03);
        this.a.setTextColor(u03);
        z = this.d;
        if (!z) {
        }
        i3 = M2;
        z2 = this.f;
        if (!z2) {
        }
        i4 = M2;
        if (!z2) {
        }
        i5 = M2;
        if (!z) {
        }
        i6 = M2;
        setBackground(ave.h0(i3, i4, i5, i6, i, i2, i2));
    }
}
