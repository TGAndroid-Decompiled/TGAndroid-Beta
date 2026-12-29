package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class y63 extends qba {
    public final ne9 i2;
    public final e j2;
    public final c73 k2;

    public y63(c73 c73Var, e eVar, Context context, int i, boolean z, ule uleVar, ne9 ne9Var, e eVar2) {
        super(eVar, context, false, null, i, z, uleVar, 16);
        this.k2 = c73Var;
        this.i2 = ne9Var;
        this.j2 = eVar2;
    }

    @Override
    public final void k() {
        this.k2.a.invalidate();
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        p8a p8aVar = this.k2.c;
        ne9 ne9Var = this.i2;
        e eVar = this.j2;
        if (eVar != null && !ne9Var.E0 && ne9Var.getWindowType() != 13 && !t9f.h(eVar.getCurrentAccount()).p()) {
            try {
                p8aVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new v41(p8aVar, null).r(document, nm.X2(fj6.M0(2131743276, null)), fj6.M0(2131746566, null), new wa2(this, (byte) 27)).j();
        } else if (l == null && document == null) {
        } else {
            if (document != null) {
                cn.g(t9f.w0).e(document);
            }
            if (l == null) {
                longValue = document.id;
            } else {
                longValue = l.longValue();
            }
            ?? obj = new Object();
            obj.g = longValue;
            obj.h = longValue;
            ne9Var.i(view, obj, false);
            nm.x1(p8aVar);
        }
    }

    @Override
    public final void o() {
        c73 c73Var = this.k2;
        if (!c73Var.w) {
            c73Var.w = true;
            if (!c73Var.d) {
                c73Var.b.updateViewLayout(c73Var.c, c73Var.b(true));
            }
            e eVar = this.j2;
            if (eVar instanceof yv1) {
                ((yv1) eVar).pa();
            }
            ne9 ne9Var = this.i2;
            if (ne9Var.getDelegate() != null) {
                ne9Var.getDelegate().L();
            }
        }
    }

    @Override
    public final void p(aba abaVar, af9 af9Var) {
        this.i2.i(abaVar, af9Var, false);
        nm.x1(this.k2.c);
    }

    @Override
    public final boolean s() {
        ne9 ne9Var = this.i2;
        if (ne9Var.getDelegate() != null) {
            return ne9Var.getDelegate().L();
        }
        return false;
    }
}
