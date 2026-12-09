package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yt8 extends lt8 {
    public static yt8 J2;
    public final p8 H2;
    public final String I2;

    public yt8(e eVar, int i, TLRPC.User user, r15 r15Var, String str, boolean z, iwb iwbVar) {
        super(eVar, i, user, r15Var, null, iwbVar);
        this.I2 = str;
        e41.a((FrameLayout) this.b, new zz((byte) 12));
        if (!z) {
            hf9 hf9Var = this.j1;
            int i2 = this.s0;
            hf9Var.setPadding(i2, 0, i2, bm.M(68.0f));
            p8 p8Var = new p8(getContext(), this.H0);
            this.H2 = p8Var;
            p8Var.setOnClickListener(new sc7(this, (byte) 29));
            p8 p8Var2 = this.H2;
            p8Var2.e = true;
            l61 l61Var = p8Var2.a;
            l61Var.setEnabled(true);
            l61Var.i(kh6.M0(2131749448, null), false, true);
            lxb.h(nwb.h5, p8Var2.c, p8Var2.b);
            this.b.addView(this.H2, k1f.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        G();
    }

    @Override
    public final void F() {
        super.F();
        J2 = null;
    }

    @Override
    public final int V0() {
        return 6;
    }

    @Override
    public final void W0(View view) {
        ((eb6) view).setSlug(this.I2);
    }

    @Override
    public final View X0(Context context, int i) {
        if (i == 6) {
            eb6 eb6Var = new eb6(context, this.H0);
            eb6Var.setPadding(0, 0, 0, bm.M(8.0f));
            return eb6Var;
        }
        return null;
    }

    @Override
    public final void Z0(boolean z) {
        super.Z0(z);
        this.G2.setLineSpacing(bm.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).bottomMargin = bm.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).topMargin = bm.M(12.0f);
        this.G2.setText(bm.J2(bm.Q2(kh6.M0(2131749452, "GiftPremiumAboutThisLink"), nwb.Xc, 0, new wt8(this, (byte) 0), null), bm.V2(kh6.M0(2131749451, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
    }

    @Override
    public final void a1() {
        int i = this.W1;
        this.X1 = i;
        this.Y1 = i + 1;
        int i2 = i + 2;
        this.W1 = i2;
        this.Z1 = i2;
        this.a2 = i2;
        int size = this.O1.size() + i2;
        this.b2 = size;
        this.W1 = size + 1;
        this.c2 = size;
    }
}
