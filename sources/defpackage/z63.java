package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class z63 extends g8a {
    public final za9 f2;
    public final e g2;
    public final d73 h2;

    public z63(d73 d73Var, e eVar, Context context, int i, boolean z, hvb hvbVar, za9 za9Var, e eVar2) {
        super(eVar, context, false, null, i, z, hvbVar, 16);
        this.h2 = d73Var;
        this.f2 = za9Var;
        this.g2 = eVar2;
    }

    @Override
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        fu fuVar = this.h2.c;
        za9 za9Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !za9Var.B0 && za9Var.getWindowType() != 13 && !nic.h(eVar.getCurrentAccount()).p()) {
            try {
                fuVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new c41(fuVar, null).r(document, pl.U2(ag6.M0(2131743457, null)), ag6.M0(2131746709, null), new be2(this, (byte) 25)).j();
        } else if (l == null && document == null) {
        } else {
            if (document != null) {
                em.g(nic.t0).e(document);
            }
            if (l == null) {
                longValue = document.id;
            } else {
                longValue = l.longValue();
            }
            ?? obj = new Object();
            obj.g = longValue;
            obj.h = longValue;
            za9Var.i(view, obj, false);
            pl.v1(fuVar);
        }
    }

    @Override
    public final void p() {
        d73 d73Var = this.h2;
        if (!d73Var.w) {
            d73Var.w = true;
            if (!d73Var.d) {
                d73Var.b.updateViewLayout(d73Var.c, d73Var.b(true));
            }
            e eVar = this.g2;
            if (eVar instanceof bw1) {
                ((bw1) eVar).ea();
            }
            za9 za9Var = this.f2;
            if (za9Var.getDelegate() != null) {
                za9Var.getDelegate().m();
            }
        }
    }

    @Override
    public final void q(p7a p7aVar, nb9 nb9Var) {
        this.f2.i(p7aVar, nb9Var, false);
        pl.v1(this.h2.c);
    }

    @Override
    public final boolean t() {
        za9 za9Var = this.f2;
        if (za9Var.getDelegate() != null) {
            return za9Var.getDelegate().m();
        }
        return false;
    }
}
