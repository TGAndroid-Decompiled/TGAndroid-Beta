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
public final class yvf extends LinearLayout {
    public final ule a;
    public final TextView b;
    public final TextView c;
    public final od6 d;
    public final eqf e;

    public yvf(Context context, ule uleVar, eqf eqfVar, eqf eqfVar2) {
        super(context);
        this.a = uleVar;
        this.e = eqfVar2;
        setOrientation(1);
        setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = yle.X5;
        int u0 = yle.u0(i, uleVar);
        int u02 = yle.u0(i, uleVar);
        int i2 = yle.c6;
        Drawable X = yle.X(u0, yle.s(u02, yle.u0(i2, uleVar)), 20, 20);
        wme M = ane.M(i);
        wme p = ane.p(i, i2);
        frameLayout.setBackground(X);
        ane.j(frameLayout, X, M, p, uleVar);
        addView(frameLayout, euh.o(-1, 72));
        frameLayout.addView(awf.g(context, 44), euh.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, euh.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(nm.o());
        ane.X(textView, yle.A6, uleVar);
        linearLayout.addView(textView, euh.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, euh.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230879);
        ane.s(imageView, yle.t6, uleVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, euh.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        od6 od6Var = new od6(context, uleVar);
        this.d = od6Var;
        od6Var.setTextSize(1, 14.0f);
        ane.X(od6Var, yle.v6, uleVar);
        ane.G(od6Var, yle.xi, uleVar);
        addView(od6Var, euh.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new tve(eqfVar, (byte) 10));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = awf.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ule uleVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(fj6.a0(null, null, 2131742384, b));
            nu8.y(textView, yle.t6, uleVar, null, 2131742383);
        } else {
            textView2.setText(fj6.V(null, null, 2131742345, c.z(awf.d(j2))));
            if (z) {
                nu8.y(textView, yle.t6, uleVar, null, 2131742338);
            } else {
                ane.X(textView, yle.dk, uleVar);
                textView.setText(fj6.V(null, null, 2131742385, b, awf.c(awf.l(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = fj6.M0(2131742370, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = fj6.M0(2131742381, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = nm.L2(nm.S2(fj6.M0(2131742371, null), yle.xi, 0, this.e, uleVar), awf.c(awf.l(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        od6 od6Var = this.d;
        od6Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        od6Var.setVisibility(i);
    }
}
