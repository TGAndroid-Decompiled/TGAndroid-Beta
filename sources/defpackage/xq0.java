package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.tl.TL_keyboard;
public final class xq0 extends FrameLayout {
    public final oua a;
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
        oua ouaVar = new oua(context);
        this.a = ouaVar;
        ouaVar.r = false;
        ouaVar.setTextSize(1, 14.0f);
        ouaVar.setTypeface(gl.o());
        kr7.i(ouaVar);
        addView(ouaVar, rxe.e(-2, -2, 17));
        kr7.i(ouaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new gm(keyboardButton.style.icon, ouaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(yw3.m(keyboardButton.text, ouaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        xtb.s(imageView, zsb.Pf, zq0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (dmb.b(keyboardButton)) {
            imageView.setImageResource(2131230902);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, rxe.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        ouaVar.setText(spannableStringBuilder);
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
        int i7 = zsb.Qf;
        vsb vsbVar = this.n.a;
        int v0 = zsb.v0(i7, vsbVar);
        int v02 = zsb.v0(zsb.Rf, vsbVar);
        int v03 = zsb.v0(zsb.Pf, vsbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                p1 = zsb.p1(0.8f, zsb.v0(zsb.Ul, vsbVar));
                k = yn2.k(zsb.v0(zsb.i6, vsbVar), p1);
            } else if (keyboardButtonStyle.bg_danger) {
                p1 = zsb.p1(0.8f, zsb.v0(zsb.Vl, vsbVar));
                k = yn2.k(zsb.v0(zsb.i6, vsbVar), p1);
            } else if (keyboardButtonStyle.bg_success) {
                p1 = zsb.p1(0.8f, zsb.v0(zsb.Wl, vsbVar));
                k = yn2.k(zsb.v0(zsb.i6, vsbVar), p1);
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
            setBackground(zsb.i0(i3, i4, i5, i6, i, i2, i2));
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
        setBackground(zsb.i0(i3, i4, i5, i6, i, i2, i2));
    }
}
