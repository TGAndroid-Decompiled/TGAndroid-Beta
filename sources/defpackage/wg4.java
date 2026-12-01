package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class wg4 extends gh4 {
    public final xg4 F;

    public wg4(xg4 xg4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = xg4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        yg4 yg4Var = this.F.d;
        yg4Var.Q1.remove(tL_exportedChatlistInvite);
        yg4Var.W0();
        yg4Var.X0(true);
    }

    @Override
    public final void c() {
        ix5 I = ix5.I(this.F.d.c, null, this);
        I.b(2131232111, ve6.M0(2131751719, null), new Runnable(this) {
            public final wg4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                wg4 wg4Var = this.b;
                switch (b) {
                    case 0:
                        String str = wg4Var.y;
                        if (str != null && gl.g(str)) {
                            new p31(wg4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        wg4Var.d();
                        return;
                    default:
                        wg4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232328, ve6.M0(2131750425, null), new Runnable(this) {
            public final wg4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                wg4 wg4Var = this.b;
                switch (b) {
                    case 0:
                        String str = wg4Var.y;
                        if (str != null && gl.g(str)) {
                            new p31(wg4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        wg4Var.d();
                        return;
                    default:
                        wg4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232116, ve6.M0(2131751491, null), new Runnable(this) {
            public final wg4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                wg4 wg4Var = this.b;
                switch (b) {
                    case 0:
                        String str = wg4Var.y;
                        if (str != null && gl.g(str)) {
                            new p31(wg4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        wg4Var.d();
                        return;
                    default:
                        wg4Var.a();
                        return;
                }
            }
        }, true);
        if (ve6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
