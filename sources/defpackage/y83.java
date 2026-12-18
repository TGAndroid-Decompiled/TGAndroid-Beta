package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class y83 extends iia {
    public final hk9 i2;
    public final e j2;
    public final c93 k2;

    public y83(c93 c93Var, e eVar, Context context, int i, boolean z, f6c f6cVar, hk9 hk9Var, e eVar2) {
        super(eVar, context, false, null, i, z, f6cVar, 16);
        this.k2 = c93Var;
        this.i2 = hk9Var;
        this.j2 = eVar2;
    }

    @Override
    public final void k() {
        this.k2.a.invalidate();
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        gfa gfaVar = this.k2.c;
        hk9 hk9Var = this.i2;
        e eVar = this.j2;
        if (eVar != null && !hk9Var.E0 && hk9Var.getWindowType() != 13 && !ztc.h(eVar.getCurrentAccount()).p()) {
            try {
                gfaVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new d51(gfaVar, null).r(document, cm.V2(on6.M0(2131743383, null)), on6.M0(2131746641, null), new og2(this, (byte) 24)).j();
        } else if (l == null && document == null) {
        } else {
            if (document != null) {
                rm.g(ztc.w0).e(document);
            }
            if (l == null) {
                longValue = document.id;
            } else {
                longValue = l.longValue();
            }
            ?? obj = new Object();
            obj.g = longValue;
            obj.h = longValue;
            hk9Var.i(view, obj, false);
            cm.w1(gfaVar);
        }
    }

    @Override
    public final void o() {
        c93 c93Var = this.k2;
        if (!c93Var.w) {
            c93Var.w = true;
            if (!c93Var.d) {
                c93Var.b.updateViewLayout(c93Var.c, c93Var.b(true));
            }
            e eVar = this.j2;
            if (eVar instanceof zw1) {
                ((zw1) eVar).ia();
            }
            hk9 hk9Var = this.i2;
            if (hk9Var.getDelegate() != null) {
                hk9Var.getDelegate().E();
            }
        }
    }

    @Override
    public final void p(rha rhaVar, vk9 vk9Var) {
        this.i2.i(rhaVar, vk9Var, false);
        cm.w1(this.k2.c);
    }

    @Override
    public final boolean s() {
        hk9 hk9Var = this.i2;
        if (hk9Var.getDelegate() != null) {
            return hk9Var.getDelegate().E();
        }
        return false;
    }
}
