package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_translateText;
public final class ync extends j11 {
    public ImageView R1;
    public FrameLayout S1;
    public d81 T1;
    public CharSequence U1;
    public boolean V1;
    public CharSequence W1;
    public m04 X1;
    public String Y1;
    public String Z1;
    public int a2;
    public String[] b2;
    public String[] c2;
    public jtc d2;
    public boolean e2;
    public int f2;
    public int g2;
    public int h2;

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(un9Var, getContext(), this.a, 0, true, new rnc(this, (byte) 0), this.K0);
        this.d2 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        return "Translate";
    }

    @Override
    public final void H0(float f) {
        ImageView imageView = this.R1;
        float f2 = 1.0f - f;
        imageView.setAlpha(f2);
        imageView.setScaleX(cn.V1(0.6f, 1.0f, f2));
        imageView.setScaleY(cn.V1(0.6f, 1.0f, f2));
    }

    public final void U0(d76 d76Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = d7c.y8;
        int i2 = d7c.z8;
        c8 c8Var = new c8(1, this.K0, getContext(), false, false);
        c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        c8Var.setText(str);
        c8Var.setChecked(z);
        c8Var.d(d7c.u0(i, this.K0), d7c.u0(i2, this.K0));
        c8Var.setSelectorColor(d7c.q1(0.12f, d7c.u0(i, this.K0)));
        c8Var.setOnClickListener(new p(d76Var, z, runnable, (byte) 1));
        linearLayout.addView(c8Var, eff.o(-1, -2));
    }

    public final void V0() {
        if (this.f2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.f2, true);
            this.f2 = -1;
        }
    }

    public final void W0() {
        String charSequence;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {this.U1};
        tL_textWithEntities.entities = i57.e0(this.a).Z(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        if (this.X1 != null) {
            this.T1.setLoading(true);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) uo6.M0(2131748418, null));
        spannableStringBuilder.setSpan(new do6(null, cn.M(120.0f), 0, null), 0, spannableStringBuilder.length(), 33);
        this.W1 = spannableStringBuilder;
        this.V1 = true;
        TLMethod_messages_translateText tLMethod_messages_translateText = new TLMethod_messages_translateText();
        tLMethod_messages_translateText.to_lang = this.Z1;
        tLMethod_messages_translateText.flags |= 2;
        tLMethod_messages_translateText.text.add(tL_textWithEntities);
        int i = this.a2;
        if (i != 1) {
            tLMethod_messages_translateText.tone = this.b2[i];
        }
        this.f2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_messages_translateText, new oc((byte) 0), new rnc(this, (byte) 1));
        this.d2.O(true);
    }

    @Override
    public final void b0() {
        super.b0();
        ValueAnimator valueAnimator = this.Q0;
        FrameLayout frameLayout = this.S1;
        if (valueAnimator != null) {
            frameLayout.setTranslationY(-((Float) valueAnimator.getAnimatedValue()).floatValue());
        } else {
            frameLayout.setTranslationY(0.0f);
        }
    }

    @Override
    public final void l0() {
        FrameLayout frameLayout = this.S1;
        try {
            super.l0();
            int u0 = d7c.u0(d7c.U6, this.K0);
            if (u0 != this.h2) {
                this.h2 = u0;
                o0(u0);
            }
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && u0 != this.g2) {
                this.g2 = u0;
                ((GradientDrawable) frameLayout.getBackground()).setColors(new int[]{d7c.q1(0.0f, u0), u0, u0});
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void show() {
        d81 d81Var = this.T1;
        super.show();
        f11 f11Var = this.n1;
        if (f11Var != null) {
            f11Var.setTitle("Translate");
        }
        this.d2.O(false);
        W0();
        if (this.X1 != null) {
            d81Var.setText("Use This Translation");
            d81Var.setOnClickListener(new qnc(this, (byte) 3));
        }
    }
}
