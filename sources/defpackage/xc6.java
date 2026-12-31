package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class xc6 extends FrameLayout {
    public final uc6 a;
    public final wf0 b;
    public final nd0 c;
    public final ImageView d;
    public final vc6 e;
    public zc6 f;

    public xc6(Context context) {
        super(context);
        u8i.a(this);
        uc6 uc6Var = new uc6(this, context);
        this.a = uc6Var;
        uc6Var.setOrientation(0);
        addView(uc6Var, g2i.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new nd0((wue) null);
        wf0 wf0Var = new wf0(context);
        this.b = wf0Var;
        wf0Var.setRoundRadius(pm.M(11.0f));
        uc6Var.addView(wf0Var, g2i.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        uc6Var.addView(imageView, g2i.t(18, 18, 19, 0, 0, 3, 0));
        vc6 vc6Var = new vc6(context);
        this.e = vc6Var;
        vc6Var.setLines(1);
        vc6Var.setSingleLine();
        vc6Var.setTextColor(-1);
        vc6Var.setTextSize(1, 14.0f);
        vc6Var.setTypeface(pm.o());
        uc6Var.addView(vc6Var, g2i.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(zc6 zc6Var) {
        this.f = zc6Var;
        int i = (zc6Var.b > 0L ? 1 : (zc6Var.b == 0L ? 0 : -1));
        int i2 = zhf.w0;
        wf0 wf0Var = this.b;
        nd0 nd0Var = this.c;
        if (i >= 0) {
            s8d b2 = gg7.w1(i2).b2(Long.valueOf(zc6Var.b));
            nd0Var.p(b2);
            wf0Var.g(b2, nd0Var);
        } else {
            iqb O0 = gg7.w1(i2).O0(Long.valueOf(-zc6Var.b));
            nd0Var.o(O0);
            wf0Var.g(O0, nd0Var);
        }
        int i3 = zc6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new ff1(getContext(), zc6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(nth.k(zhf.w0, zc6Var.b));
        this.a.invalidate();
    }
}
