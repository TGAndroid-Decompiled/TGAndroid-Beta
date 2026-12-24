package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class wi4 extends ej4 {
    public final xi4 F;

    public wi4(xi4 xi4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = xi4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        yi4 yi4Var = this.F.d;
        yi4Var.Q1.remove(tL_exportedChatlistInvite);
        yi4Var.X0();
        yi4Var.Y0(true);
    }

    @Override
    public final void c() {
        g16 I = g16.I(this.F.d.c, null, this);
        I.b(2131232117, wi6.M0(2131751718, null), new Runnable(this) {
            public final wi4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                wi4 wi4Var = this.b;
                switch (b) {
                    case 0:
                        String str = wi4Var.y;
                        if (str != null && bm.g(str)) {
                            new j41(wi4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        wi4Var.d();
                        return;
                    default:
                        wi4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232334, wi6.M0(2131750386, null), new Runnable(this) {
            public final wi4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                wi4 wi4Var = this.b;
                switch (b) {
                    case 0:
                        String str = wi4Var.y;
                        if (str != null && bm.g(str)) {
                            new j41(wi4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        wi4Var.d();
                        return;
                    default:
                        wi4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232122, wi6.M0(2131751490, null), new Runnable(this) {
            public final wi4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                wi4 wi4Var = this.b;
                switch (b) {
                    case 0:
                        String str = wi4Var.y;
                        if (str != null && bm.g(str)) {
                            new j41(wi4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        wi4Var.d();
                        return;
                    default:
                        wi4Var.a();
                        return;
                }
            }
        }, true);
        if (wi6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
