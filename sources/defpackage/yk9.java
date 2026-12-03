package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class yk9 implements ml9 {
    public final bl9 a;

    public yk9(bl9 bl9Var) {
        this.a = bl9Var;
    }

    @Override
    public final boolean F(nl9 nl9Var) {
        bl9 bl9Var = this.a;
        if (bl9Var.h != null && bl9Var.f != null && nl9Var.length() == 0) {
            bl9Var.h.a(bl9Var.f);
            return true;
        }
        return false;
    }

    @Override
    public final void G() {
        kl0 kl0Var;
        bl9 bl9Var = this.a;
        gn9 gn9Var = bl9Var.h;
        if (gn9Var != null && (kl0Var = bl9Var.f) != null) {
            gn9Var.a(kl0Var);
        }
    }

    @Override
    public final void M(CharSequence charSequence) {
        gn9 gn9Var = this.a.h;
        if (gn9Var != null && charSequence != null && charSequence.length() > 0) {
            gn9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void O(Editable editable) {
        bl9 bl9Var = this.a;
        kl0 kl0Var = bl9Var.f;
        if (kl0Var != null) {
            kl0Var.s = true;
            kl0Var.r = bl9Var.d.r2;
        }
        if (kl0Var != null) {
            TL_iv.PageBlock pageBlock = kl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = wr9.f(editable);
            }
        }
        gn9 gn9Var = bl9Var.h;
        if (gn9Var != null && bl9Var.f != null) {
            xn9 xn9Var = gn9Var.a;
            lm9 lm9Var = xn9Var.R3;
            if (lm9Var != null) {
                lm9Var.g();
            }
            xn9Var.p3.onContentChanged();
        }
    }

    @Override
    public final void P(nl9 nl9Var) {
        kl0 kl0Var;
        xn9 xn9Var;
        ArrayList arrayList;
        int indexOf;
        bl9 bl9Var = this.a;
        gn9 gn9Var = bl9Var.h;
        if (gn9Var != null && (kl0Var = bl9Var.f) != null && (indexOf = (arrayList = (xn9Var = gn9Var.a).t3).indexOf(kl0Var)) >= 0) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) kl0Var.b;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                xn9Var.g3.O(true);
            }
            int i = indexOf + 1;
            if (i < arrayList.size() && !((kl0) arrayList.get(i)).i && !xn9.A3((kl0) arrayList.get(i))) {
                xn9Var.post(new sm9(xn9Var, (kl0) arrayList.get(i), (byte) 25));
            }
        }
    }

    @Override
    public final boolean S(boolean z) {
        return false;
    }

    @Override
    public final void e(nl9 nl9Var) {
        gn9 gn9Var = this.a.h;
        if (gn9Var != null) {
            xn9 xn9Var = gn9Var.a;
            xn9Var.p4(nl9Var);
            xn9Var.p3.g(nl9Var, true);
        }
    }

    @Override
    public final boolean h() {
        bl9 bl9Var = this.a;
        gn9 gn9Var = bl9Var.h;
        if (gn9Var != null && bl9Var.f != null) {
            return gn9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void s(nl9 nl9Var, int i, int i2) {
        gn9 gn9Var;
        zrb textSelectionHelper;
        bl9 bl9Var = this.a;
        if (!bl9Var.n && i != i2 && (gn9Var = bl9Var.h) != null && (textSelectionHelper = gn9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != bl9Var) {
                bl9Var.post(new g01(this, nl9Var, i2, textSelectionHelper, i, (byte) 3));
            }
        }
    }

    @Override
    public final boolean z(nl9 nl9Var) {
        return false;
    }

    @Override
    public final void p(int i, int i2) {
    }
}
