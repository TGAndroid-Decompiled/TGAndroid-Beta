package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class yi4 extends hj4 {
    public final zi4 F;

    public yi4(zi4 zi4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = zi4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        aj4 aj4Var = this.F.d;
        aj4Var.Q1.remove(tL_exportedChatlistInvite);
        aj4Var.W0();
        aj4Var.X0(true);
    }

    @Override
    public final void c() {
        t06 I = t06.I(this.F.d.c, null, this);
        I.b(2131232113, ii6.M0(2131751721, null), new Runnable(this) {
            public final yi4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                yi4 yi4Var = this.b;
                switch (b) {
                    case 0:
                        String str = yi4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(yi4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        yi4Var.d();
                        return;
                    default:
                        yi4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232330, ii6.M0(2131750423, null), new Runnable(this) {
            public final yi4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                yi4 yi4Var = this.b;
                switch (b) {
                    case 0:
                        String str = yi4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(yi4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        yi4Var.d();
                        return;
                    default:
                        yi4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232118, ii6.M0(2131751493, null), new Runnable(this) {
            public final yi4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                yi4 yi4Var = this.b;
                switch (b) {
                    case 0:
                        String str = yi4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(yi4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        yi4Var.d();
                        return;
                    default:
                        yi4Var.a();
                        return;
                }
            }
        }, true);
        if (ii6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
