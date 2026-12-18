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
public final class wfd extends LinearLayout {
    public final f6c a;
    public final TextView b;
    public final TextView c;
    public final mi6 d;
    public final dad e;

    public wfd(Context context, f6c f6cVar, dad dadVar, dad dadVar2) {
        super(context);
        this.a = f6cVar;
        this.e = dadVar2;
        setOrientation(1);
        setPadding(cm.M(16.0f), 0, cm.M(16.0f), cm.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = j6c.X5;
        int u0 = j6c.u0(i, f6cVar);
        int u02 = j6c.u0(i, f6cVar);
        int i2 = j6c.c6;
        Drawable W = j6c.W(u0, j6c.s(u02, j6c.u0(i2, f6cVar)), 20, 20);
        i7c M = m7c.M(i);
        i7c p = m7c.p(i, i2);
        frameLayout.setBackground(W);
        m7c.j(frameLayout, W, M, p, f6cVar);
        addView(frameLayout, zdf.o(-1, 72));
        frameLayout.addView(yfd.g(context, 44), zdf.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, zdf.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(cm.o());
        m7c.X(textView, j6c.A6, f6cVar);
        linearLayout.addView(textView, zdf.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, zdf.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        m7c.s(imageView, j6c.t6, f6cVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, zdf.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        mi6 mi6Var = new mi6(context, f6cVar);
        this.d = mi6Var;
        mi6Var.setTextSize(1, 14.0f);
        m7c.X(mi6Var, j6c.v6, f6cVar);
        m7c.G(mi6Var, j6c.xi, f6cVar);
        addView(mi6Var, zdf.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new avc(dadVar, (byte) 6));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = yfd.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        f6c f6cVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(on6.a0(null, null, 2131742492, b));
            wz8.y(textView, j6c.t6, f6cVar, null, 2131742491);
        } else {
            textView2.setText(on6.V(null, null, 2131742453, c.x(yfd.d(j2))));
            if (z) {
                wz8.y(textView, j6c.t6, f6cVar, null, 2131742446);
            } else {
                m7c.X(textView, j6c.dk, f6cVar);
                textView.setText(on6.V(null, null, 2131742493, b, yfd.c(yfd.l(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = on6.M0(2131742478, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = on6.M0(2131742489, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = cm.J2(cm.Q2(on6.M0(2131742479, null), j6c.xi, 0, this.e, f6cVar), yfd.c(yfd.l(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        mi6 mi6Var = this.d;
        mi6Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        mi6Var.setVisibility(i);
    }
}
