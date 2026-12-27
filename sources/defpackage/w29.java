package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class w29 extends j29 {
    public static w29 M2;
    public final p8 K2;
    public final String L2;

    public w29(e eVar, int i, TLRPC.User user, p75 p75Var, String str, boolean z, krd krdVar) {
        super(eVar, i, user, p75Var, null, krdVar);
        this.L2 = str;
        q51.a((FrameLayout) this.b, new d10((byte) 11));
        if (!z) {
            oo9 oo9Var = this.m1;
            int i2 = this.v0;
            oo9Var.setPadding(i2, 0, i2, an.M(68.0f));
            p8 p8Var = new p8(getContext(), this.K0);
            this.K2 = p8Var;
            p8Var.setOnClickListener(new pz8(this, (byte) 3));
            p8 p8Var2 = this.K2;
            p8Var2.e = true;
            z71 z71Var = p8Var2.a;
            z71Var.setEnabled(true);
            z71Var.i(qo6.M0(2131749364, null), false, true);
            qsd.h(ord.b5, p8Var2.c, p8Var2.b);
            this.b.addView(this.K2, tzg.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        D();
    }

    @Override
    public final void C() {
        super.C();
        M2 = null;
    }

    @Override
    public final int W0() {
        return 6;
    }

    @Override
    public final void X0(View view) {
        ((li6) view).setSlug(this.L2);
    }

    @Override
    public final View Y0(Context context, int i) {
        if (i == 6) {
            li6 li6Var = new li6(context, this.K0);
            li6Var.setPadding(0, 0, 0, an.M(8.0f));
            return li6Var;
        }
        return null;
    }

    @Override
    public final void a1(boolean z) {
        super.a1(z);
        this.J2.setLineSpacing(an.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).bottomMargin = an.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).topMargin = an.M(12.0f);
        this.J2.setText(an.L2(an.S2(qo6.M0(2131749368, "GiftPremiumAboutThisLink"), ord.Rc, 0, new u29(this, (byte) 0), null), an.X2(qo6.M0(2131749367, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
    }

    @Override
    public final void b1() {
        int i = this.Z1;
        this.a2 = i;
        this.b2 = i + 1;
        int i2 = i + 2;
        this.Z1 = i2;
        this.c2 = i2;
        this.d2 = i2;
        int size = this.R1.size() + i2;
        this.e2 = size;
        this.Z1 = size + 1;
        this.f2 = size;
    }
}
