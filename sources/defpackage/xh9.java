package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class xh9 implements li9 {
    public final ai9 a;

    public xh9(ai9 ai9Var) {
        this.a = ai9Var;
    }

    @Override
    public final boolean F(mi9 mi9Var) {
        ai9 ai9Var = this.a;
        if (ai9Var.h != null && ai9Var.f != null && mi9Var.length() == 0) {
            ai9Var.h.a(ai9Var.f);
            return true;
        }
        return false;
    }

    @Override
    public final void G() {
        mk0 mk0Var;
        ai9 ai9Var = this.a;
        gk9 gk9Var = ai9Var.h;
        if (gk9Var != null && (mk0Var = ai9Var.f) != null) {
            gk9Var.a(mk0Var);
        }
    }

    @Override
    public final void M(CharSequence charSequence) {
        gk9 gk9Var = this.a.h;
        if (gk9Var != null && charSequence != null && charSequence.length() > 0) {
            gk9Var.a.x4(charSequence.toString());
        }
    }

    @Override
    public final void Q(Editable editable) {
        ai9 ai9Var = this.a;
        mk0 mk0Var = ai9Var.f;
        if (mk0Var != null) {
            mk0Var.s = true;
            mk0Var.r = ai9Var.d.r2;
        }
        if (mk0Var != null) {
            TL_iv.PageBlock pageBlock = mk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = uo9.f(editable);
            }
        }
        gk9 gk9Var = ai9Var.h;
        if (gk9Var != null && ai9Var.f != null) {
            xk9 xk9Var = gk9Var.a;
            kj9 kj9Var = xk9Var.R3;
            if (kj9Var != null) {
                kj9Var.g();
            }
            xk9Var.p3.onContentChanged();
        }
    }

    @Override
    public final void U(mi9 mi9Var) {
        mk0 mk0Var;
        xk9 xk9Var;
        ArrayList arrayList;
        int indexOf;
        ai9 ai9Var = this.a;
        gk9 gk9Var = ai9Var.h;
        if (gk9Var != null && (mk0Var = ai9Var.f) != null && (indexOf = (arrayList = (xk9Var = gk9Var.a).t3).indexOf(mk0Var)) >= 0) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) mk0Var.b;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                xk9Var.g3.O(true);
            }
            int i = indexOf + 1;
            if (i < arrayList.size() && !((mk0) arrayList.get(i)).i && !xk9.w3((mk0) arrayList.get(i))) {
                xk9Var.post(new rj9(xk9Var, (mk0) arrayList.get(i), (byte) 25));
            }
        }
    }

    @Override
    public final boolean W(boolean z) {
        return false;
    }

    @Override
    public final void e(mi9 mi9Var) {
        gk9 gk9Var = this.a.h;
        if (gk9Var != null) {
            xk9 xk9Var = gk9Var.a;
            xk9Var.l4(mi9Var);
            xk9Var.p3.j(mi9Var, true);
        }
    }

    @Override
    public final boolean i() {
        ai9 ai9Var = this.a;
        gk9 gk9Var = ai9Var.h;
        if (gk9Var != null && ai9Var.f != null) {
            return gk9Var.a.Y4();
        }
        return false;
    }

    @Override
    public final void s(mi9 mi9Var, int i, int i2) {
        gk9 gk9Var;
        qob textSelectionHelper;
        ai9 ai9Var = this.a;
        if (!ai9Var.n && i != i2 && (gk9Var = ai9Var.h) != null && (textSelectionHelper = gk9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != ai9Var) {
                ai9Var.post(new iz0(this, mi9Var, i2, textSelectionHelper, i, (byte) 3));
            }
        }
    }

    @Override
    public final boolean w(mi9 mi9Var) {
        return false;
    }

    @Override
    public final void l(int i, int i2) {
    }
}
