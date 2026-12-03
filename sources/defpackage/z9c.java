package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class z9c extends mz0 {
    public ImageView O1;
    public FrameLayout P1;
    public b61 Q1;
    public CharSequence R1;
    public boolean S1;
    public CharSequence T1;
    public vv3 U1;
    public String V1;
    public String W1;
    public int X1;
    public String[] Y1;
    public String[] Z1;
    public lfc a2;
    public boolean b2;
    public int c2;
    public int d2;
    public int e2;

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, true, new s9c(this, (byte) 0), this.H0);
        this.a2 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override
    public final CharSequence E0() {
        return "Translate";
    }

    @Override
    public final void G0(float f) {
        ImageView imageView = this.O1;
        float f2 = 1.0f - f;
        imageView.setAlpha(f2);
        imageView.setScaleX(pl.T1(0.6f, 1.0f, f2));
        imageView.setScaleY(pl.T1(0.6f, 1.0f, f2));
    }

    public final void T0(dy5 dy5Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = wtb.E8;
        int i2 = wtb.F8;
        a8 a8Var = new a8(1, this.H0, getContext(), false, false);
        a8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        a8Var.setText(str);
        a8Var.setChecked(z);
        a8Var.d(wtb.v0(i, this.H0), wtb.v0(i2, this.H0));
        a8Var.setSelectorColor(wtb.p1(0.12f, wtb.v0(i, this.H0)));
        a8Var.setOnClickListener(new q(dy5Var, z, runnable, (byte) 1));
        linearLayout.addView(a8Var, sye.o(-1, -2));
    }

    public final void U0() {
        if (this.c2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.c2, true);
            this.c2 = -1;
        }
    }

    public final void V0() {
        String charSequence;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {this.R1};
        tL_textWithEntities.entities = iw6.d0(this.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        if (this.U1 != null) {
            this.Q1.setLoading(true);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) qf6.M0(2131748522, null));
        spannableStringBuilder.setSpan(new ze6(null, pl.M(120.0f), 0, null), 0, spannableStringBuilder.length(), 33);
        this.T1 = spannableStringBuilder;
        this.S1 = true;
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.to_lang = this.W1;
        tL_messages_translateText.flags |= 2;
        tL_messages_translateText.text.add(tL_textWithEntities);
        int i = this.X1;
        if (i != 1) {
            tL_messages_translateText.flags |= 4;
            tL_messages_translateText.tone = this.Y1[i];
        }
        this.c2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_translateText, new qc((byte) 0), new s9c(this, (byte) 1));
        this.a2.O(true);
    }

    @Override
    public final void b0() {
        super.b0();
        ValueAnimator valueAnimator = this.N0;
        FrameLayout frameLayout = this.P1;
        if (valueAnimator != null) {
            frameLayout.setTranslationY(-((Float) valueAnimator.getAnimatedValue()).floatValue());
        } else {
            frameLayout.setTranslationY(0.0f);
        }
    }

    @Override
    public final void l0() {
        FrameLayout frameLayout = this.P1;
        try {
            super.l0();
            int v0 = wtb.v0(wtb.a7, this.H0);
            if (v0 != this.e2) {
                this.e2 = v0;
                o0(v0);
            }
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && v0 != this.d2) {
                this.d2 = v0;
                ((GradientDrawable) frameLayout.getBackground()).setColors(new int[]{wtb.p1(0.0f, v0), v0, v0});
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void show() {
        b61 b61Var = this.Q1;
        super.show();
        iz0 iz0Var = this.k1;
        if (iz0Var != null) {
            iz0Var.setTitle("Translate");
        }
        this.a2.O(false);
        V0();
        if (this.U1 != null) {
            b61Var.setText("Use This Translation");
            b61Var.setOnClickListener(new r9c(this, (byte) 3));
        }
    }
}
