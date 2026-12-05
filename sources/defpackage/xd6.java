package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class xd6 extends FrameLayout {
    public final ud6 a;
    public final bf0 b;
    public final pc0 c;
    public final ImageView d;
    public final vd6 e;
    public zd6 f;

    public xd6(Context context) {
        super(context);
        x6f.a(this);
        ud6 ud6Var = new ud6(this, context);
        this.a = ud6Var;
        ud6Var.setOrientation(0);
        addView(ud6Var, j0f.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new pc0((hvb) null);
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        bf0Var.setRoundRadius(pl.M(11.0f));
        ud6Var.addView(bf0Var, j0f.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        ud6Var.addView(imageView, j0f.t(18, 18, 19, 0, 0, 3, 0));
        vd6 vd6Var = new vd6(context);
        this.e = vd6Var;
        vd6Var.setLines(1);
        vd6Var.setSingleLine();
        vd6Var.setTextColor(-1);
        vd6Var.setTextSize(1, 14.0f);
        vd6Var.setTypeface(pl.o());
        ud6Var.addView(vd6Var, j0f.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(zd6 zd6Var) {
        this.f = zd6Var;
        int i = (zd6Var.b > 0L ? 1 : (zd6Var.b == 0L ? 0 : -1));
        int i2 = nic.t0;
        bf0 bf0Var = this.b;
        pc0 pc0Var = this.c;
        if (i >= 0) {
            TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(zd6Var.b));
            pc0Var.q(X1);
            bf0Var.g(X1, pc0Var);
        } else {
            TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-zd6Var.b));
            pc0Var.p(M0);
            bf0Var.g(M0, pc0Var);
        }
        int i3 = zd6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new ff1(getContext(), zd6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(uh3.k(nic.t0, zd6Var.b));
        this.a.invalidate();
    }
}
