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
public final class w2d extends LinearLayout {
    public final nvb a;
    public final TextView b;
    public final TextView c;
    public final db6 d;
    public final dxc e;

    public w2d(Context context, nvb nvbVar, dxc dxcVar, dxc dxcVar2) {
        super(context);
        this.a = nvbVar;
        this.e = dxcVar2;
        setOrientation(1);
        setPadding(ul.M(16.0f), 0, ul.M(16.0f), ul.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = svb.d6;
        int w0 = svb.w0(i, nvbVar);
        int w02 = svb.w0(i, nvbVar);
        int i2 = svb.i6;
        Drawable Z = svb.Z(w0, svb.v(w02, svb.w0(i2, nvbVar)), 20, 20);
        mwb M = qwb.M(i);
        mwb p = qwb.p(i, i2);
        frameLayout.setBackground(Z);
        qwb.j(frameLayout, Z, M, p, nvbVar);
        addView(frameLayout, n0f.o(-1, 72));
        frameLayout.addView(y2d.f(context, 44), n0f.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, n0f.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(ul.o());
        qwb.X(textView, svb.G6, nvbVar);
        linearLayout.addView(textView, n0f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, n0f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        qwb.s(imageView, svb.z6, nvbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, n0f.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        db6 db6Var = new db6(context, nvbVar);
        this.d = db6Var;
        db6Var.setTextSize(1, 14.0f);
        qwb.X(db6Var, svb.B6, nvbVar);
        qwb.G(db6Var, svb.Di, nvbVar);
        addView(db6Var, n0f.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new v2d(dxcVar, (byte) 0));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = y2d.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        nvb nvbVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(fg6.a0(null, null, 2131742570, b));
            er8.x(textView, svb.z6, nvbVar, null, 2131742569);
        } else {
            textView2.setText(fg6.V(null, null, 2131742534, c.x(y2d.d(j2))));
            if (z) {
                er8.x(textView, svb.z6, nvbVar, null, 2131742527);
            } else {
                qwb.X(textView, svb.jk, nvbVar);
                textView.setText(fg6.V(null, null, 2131742571, b, y2d.c(y2d.j(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = fg6.M0(2131742556, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = fg6.M0(2131742567, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = ul.I2(ul.P2(fg6.M0(2131742557, null), svb.Di, 0, this.e, nvbVar), y2d.c(y2d.j(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        db6 db6Var = this.d;
        db6Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        db6Var.setVisibility(i);
    }
}
