package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class x63 extends v9a {
    public final vc9 i2;
    public final e j2;
    public final b73 k2;

    public x63(b73 b73Var, e eVar, Context context, int i, boolean z, wie wieVar, vc9 vc9Var, e eVar2) {
        super(eVar, context, false, null, i, z, wieVar, 16);
        this.k2 = b73Var;
        this.i2 = vc9Var;
        this.j2 = eVar2;
    }

    @Override
    public final void k() {
        this.k2.a.invalidate();
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        u6a u6aVar = this.k2.c;
        vc9 vc9Var = this.i2;
        e eVar = this.j2;
        if (eVar != null && !vc9Var.E0 && vc9Var.getWindowType() != 13 && !b6f.h(eVar.getCurrentAccount()).p()) {
            try {
                u6aVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new u41(u6aVar, null).r(document, nm.X2(ki6.M0(2131743310, null)), ki6.M0(2131746599, null), new va2(this, (byte) 27)).j();
        } else if (l == null && document == null) {
        } else {
            if (document != null) {
                cn.g(b6f.w0).e(document);
            }
            if (l == null) {
                longValue = document.id;
            } else {
                longValue = l.longValue();
            }
            ?? obj = new Object();
            obj.g = longValue;
            obj.h = longValue;
            vc9Var.i(view, obj, false);
            nm.x1(u6aVar);
        }
    }

    @Override
    public final void o() {
        b73 b73Var = this.k2;
        if (!b73Var.w) {
            b73Var.w = true;
            if (!b73Var.d) {
                b73Var.b.updateViewLayout(b73Var.c, b73Var.b(true));
            }
            e eVar = this.j2;
            if (eVar instanceof yv1) {
                ((yv1) eVar).pa();
            }
            vc9 vc9Var = this.i2;
            if (vc9Var.getDelegate() != null) {
                vc9Var.getDelegate().L();
            }
        }
    }

    @Override
    public final void p(f9a f9aVar, id9 id9Var) {
        this.i2.i(f9aVar, id9Var, false);
        nm.x1(this.k2.c);
    }

    @Override
    public final boolean s() {
        vc9 vc9Var = this.i2;
        if (vc9Var.getDelegate() != null) {
            return vc9Var.getDelegate().L();
        }
        return false;
    }
}
