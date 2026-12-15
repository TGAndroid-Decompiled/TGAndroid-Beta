package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class xi4 extends gj4 {
    public final yi4 F;

    public xi4(yi4 yi4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = yi4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        zi4 zi4Var = this.F.d;
        zi4Var.Q1.remove(tL_exportedChatlistInvite);
        zi4Var.W0();
        zi4Var.X0(true);
    }

    @Override
    public final void c() {
        s06 I = s06.I(this.F.d.c, null, this);
        I.b(2131232113, hi6.M0(2131751721, null), new Runnable(this) {
            public final xi4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                xi4 xi4Var = this.b;
                switch (b) {
                    case 0:
                        String str = xi4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(xi4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        xi4Var.d();
                        return;
                    default:
                        xi4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232330, hi6.M0(2131750423, null), new Runnable(this) {
            public final xi4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                xi4 xi4Var = this.b;
                switch (b) {
                    case 0:
                        String str = xi4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(xi4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        xi4Var.d();
                        return;
                    default:
                        xi4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232118, hi6.M0(2131751493, null), new Runnable(this) {
            public final xi4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                xi4 xi4Var = this.b;
                switch (b) {
                    case 0:
                        String str = xi4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(xi4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        xi4Var.d();
                        return;
                    default:
                        xi4Var.a();
                        return;
                }
            }
        }, true);
        if (hi6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
