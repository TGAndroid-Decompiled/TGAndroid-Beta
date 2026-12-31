package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class y1b extends sz0 implements ss7 {
    public final ah2 R1;
    public final FrameLayout S1;
    public final s8d T1;
    public final Runnable U1;
    public kgf V1;
    public boolean W1;

    public y1b(Context context, wue wueVar, s8d s8dVar, Runnable runnable) {
        super(context, (e) null, false, false, wueVar);
        this.T1 = s8dVar;
        this.U1 = runnable;
        this.t1 = 0.2f;
        ws7.f(this.a).b(this, ws7.C3);
        ws7.f(this.a).b(this, ws7.E3);
        D();
        rb9 rb9Var = this.m1;
        int i = this.v0;
        rb9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new t39(this, (byte) 14));
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.m1.setItemAnimator(ad3Var);
        p0(ave.c5);
        ah2 ah2Var = new ah2(context, wueVar, (byte) 6);
        this.R1 = ah2Var;
        ((TextView) ah2Var.c).setText(rf6.M0(2131749278, null));
        aa6 aa6Var = (aa6) ah2Var.d;
        aa6Var.setText(TextUtils.concat(pm.X2(rf6.a0(null, null, 2131749280, iif.l(s8dVar))), " ", pm.I2(pm.U2(rf6.M0(2131749279, null).replace(' ', (char) 160), new Runnable(this) {
            public final y1b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                y1b y1bVar = this.b;
                switch (b) {
                    case 0:
                        zta ztaVar = new zta(y1bVar.getContext());
                        if (!pm.S1() && !pm.w1(y1bVar.i1) && (eVar = y1bVar.i1) != null) {
                            ztaVar.U(eVar);
                        }
                        ztaVar.show();
                        return;
                    default:
                        j4h.u(y1bVar.getContext(), rf6.M0(2131744384, null));
                        return;
                }
            }
        }), true)));
        aa6Var.setMaxWidth(wj5.a(aa6Var.getText(), aa6Var.getPaint()) + 1);
        this.n1.setTitle(E0());
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.p(s8dVar);
        ((wf0) ah2Var.b).g(s8dVar, nd0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        aa6 aa6Var2 = new aa6(context, wueVar);
        frameLayout.setPadding(0, pm.M(11.0f), 0, pm.M(11.0f));
        aa6Var2.setTextSize(1, 12.0f);
        bwe.X(aa6Var2, ave.v6, wueVar);
        bwe.G(aa6Var2, ave.Rc, wueVar);
        aa6Var2.setText(pm.S2(rf6.M0(2131744385, null), -1, 0, new Runnable(this) {
            public final y1b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                y1b y1bVar = this.b;
                switch (b) {
                    case 0:
                        zta ztaVar = new zta(y1bVar.getContext());
                        if (!pm.S1() && !pm.w1(y1bVar.i1) && (eVar = y1bVar.i1) != null) {
                            ztaVar.U(eVar);
                        }
                        ztaVar.show();
                        return;
                    default:
                        j4h.u(y1bVar.getContext(), rf6.M0(2131744384, null));
                        return;
                }
            }
        }, null));
        aa6Var2.setGravity(17);
        aa6Var2.setMaxWidth(wj5.a(aa6Var2.getText(), aa6Var2.getPaint()));
        frameLayout.addView(aa6Var2, g2i.e(-2, -1, 17));
        bwe.h(ave.b5, wueVar, frameLayout);
        this.b.addView(new zl4(getContext()), g2i.c(-1.0f, -1));
        kgf kgfVar = this.V1;
        if (kgfVar != null) {
            kgfVar.O(false);
        }
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(this.m1, getContext(), this.a, 0, true, new un8(this, (byte) 27), this.K0);
        this.V1 = kgfVar;
        return kgfVar;
    }

    @Override
    public final void C() {
        super.C();
        ws7.f(this.a).n(this, ws7.C3);
        ws7.f(this.a).n(this, ws7.E3);
    }

    @Override
    public final CharSequence E0() {
        ah2 ah2Var = this.R1;
        if (ah2Var == null) {
            return null;
        }
        return ((TextView) ah2Var.c).getText();
    }

    public final void U0(aff affVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.U1) != null) {
                runnable.run();
            }
            super.dismiss();
            e T = LaunchActivity.T();
            m56 m56Var = LaunchActivity.N1.z0;
            if (T != null) {
                if (bool.booleanValue()) {
                    c41 L = j41.b0(T).L(2131624237, rf6.M0(2131744518, null), pm.X2(rf6.G((int) affVar.C, "StarsGiftSentPopupInfo", iif.l(this.T1))), rf6.M0(2131742961, null), new ze6((byte) 5, j));
                    L.j = 5000;
                    L.k(true);
                    if (m56Var != null) {
                        m56Var.c(true);
                    }
                    l0b.v(this.a, false).Q(true);
                } else if (str != null) {
                    j41.b0(T).Q(2131624012, 36, rf6.a0(null, null, 2131743291, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kgf kgfVar;
        if ((i == ws7.C3 || i == ws7.E3) && (kgfVar = this.V1) != null) {
            kgfVar.O(true);
        }
    }

    @Override
    public final void show() {
        xr1 xr1Var;
        e R = LaunchActivity.R();
        if (R instanceof wu1) {
            wu1 wu1Var = (wu1) R;
            if (wu1Var.g8() && (xr1Var = wu1Var.e0) != null) {
                xr1Var.W();
            }
        }
        super.show();
    }
}
