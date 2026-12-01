package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.tl.TL_keyboard;
public final class xq0 extends FrameLayout {
    public final rua a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final zq0 n;

    public xq0(zq0 zq0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = zq0Var;
        this.c = keyboardButton;
        rua ruaVar = new rua(context);
        this.a = ruaVar;
        ruaVar.r = false;
        ruaVar.setTextSize(1, 14.0f);
        ruaVar.setTypeface(gl.o());
        nr7.i(ruaVar);
        addView(ruaVar, uxe.e(-2, -2, 17));
        nr7.i(ruaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new gm(keyboardButton.style.icon, ruaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(zw3.m(keyboardButton.text, ruaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        aub.s(imageView, ctb.Pf, zq0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (gmb.b(keyboardButton)) {
            imageView.setImageResource(2131230902);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, uxe.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        ruaVar.setText(spannableStringBuilder);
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
        int p1;
        int k;
        int M = gl.M(21.0f);
        int M2 = gl.M(11.0f);
        int i7 = ctb.Qf;
        ysb ysbVar = this.n.a;
        int v0 = ctb.v0(i7, ysbVar);
        int v02 = ctb.v0(ctb.Rf, ysbVar);
        int v03 = ctb.v0(ctb.Pf, ysbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                p1 = ctb.p1(0.8f, ctb.v0(ctb.Ul, ysbVar));
                k = yn2.k(ctb.v0(ctb.i6, ysbVar), p1);
            } else if (keyboardButtonStyle.bg_danger) {
                p1 = ctb.p1(0.8f, ctb.v0(ctb.Vl, ysbVar));
                k = yn2.k(ctb.v0(ctb.i6, ysbVar), p1);
            } else if (keyboardButtonStyle.bg_success) {
                p1 = ctb.p1(0.8f, ctb.v0(ctb.Wl, ysbVar));
                k = yn2.k(ctb.v0(ctb.i6, ysbVar), p1);
            }
            i = p1;
            i2 = k;
            v03 = -1;
            this.b.setColorFilter(v03);
            this.a.setTextColor(v03);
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
            setBackground(ctb.i0(i3, i4, i5, i6, i, i2, i2));
        }
        i = v0;
        i2 = v02;
        this.b.setColorFilter(v03);
        this.a.setTextColor(v03);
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
        setBackground(ctb.i0(i3, i4, i5, i6, i, i2, i2));
    }
}
