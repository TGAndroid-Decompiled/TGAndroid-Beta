package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class z0d extends LinearLayout {
    public final rtb a;
    public final TextView b;
    public final TextView c;
    public final ma6 d;
    public final fvc e;

    public z0d(Context context, rtb rtbVar, fvc fvcVar, fvc fvcVar2) {
        super(context);
        this.a = rtbVar;
        this.e = fvcVar2;
        setOrientation(1);
        setPadding(ol.M(16.0f), 0, ol.M(16.0f), ol.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = wtb.d6;
        int v0 = wtb.v0(i, rtbVar);
        int v02 = wtb.v0(i, rtbVar);
        int i2 = wtb.i6;
        Drawable Z = wtb.Z(v0, wtb.v(v02, wtb.v0(i2, rtbVar)), 20, 20);
        qub M = uub.M(i);
        qub p = uub.p(i, i2);
        frameLayout.setBackground(Z);
        uub.j(frameLayout, Z, M, p, rtbVar);
        addView(frameLayout, sye.o(-1, 72));
        frameLayout.addView(b1d.f(context, 44), sye.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, sye.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(ol.o());
        uub.X(textView, wtb.G6, rtbVar);
        linearLayout.addView(textView, sye.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, sye.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        uub.s(imageView, wtb.z6, rtbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, sye.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        ma6 ma6Var = new ma6(context, rtbVar);
        this.d = ma6Var;
        ma6Var.setTextSize(1, 14.0f);
        uub.X(ma6Var, wtb.B6, rtbVar);
        uub.G(ma6Var, wtb.Fi, rtbVar);
        addView(ma6Var, sye.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new fya(fvcVar, (byte) 29));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = b1d.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        rtb rtbVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(of6.a0(null, null, 2131742614, b));
            np8.x(textView, wtb.z6, rtbVar, null, 2131742613);
        } else {
            textView2.setText(of6.V(null, null, 2131742578, c.x(b1d.d(j2))));
            if (z) {
                np8.x(textView, wtb.z6, rtbVar, null, 2131742571);
            } else {
                uub.X(textView, wtb.lk, rtbVar);
                textView.setText(of6.V(null, null, 2131742615, b, b1d.c(b1d.j(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = of6.M0(2131742600, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = of6.M0(2131742611, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = ol.H2(ol.O2(of6.M0(2131742601, null), wtb.Fi, 0, this.e, rtbVar), b1d.c(b1d.j(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        ma6 ma6Var = this.d;
        ma6Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        ma6Var.setVisibility(i);
    }
}
