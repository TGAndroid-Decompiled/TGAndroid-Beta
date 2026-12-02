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
        jl0 jl0Var;
        bl9 bl9Var = this.a;
        hn9 hn9Var = bl9Var.h;
        if (hn9Var != null && (jl0Var = bl9Var.f) != null) {
            hn9Var.a(jl0Var);
        }
    }

    @Override
    public final void M(CharSequence charSequence) {
        hn9 hn9Var = this.a.h;
        if (hn9Var != null && charSequence != null && charSequence.length() > 0) {
            hn9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void O(Editable editable) {
        bl9 bl9Var = this.a;
        jl0 jl0Var = bl9Var.f;
        if (jl0Var != null) {
            jl0Var.s = true;
            jl0Var.r = bl9Var.d.r2;
        }
        if (jl0Var != null) {
            TL_iv.PageBlock pageBlock = jl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = wr9.f(editable);
            }
        }
        hn9 hn9Var = bl9Var.h;
        if (hn9Var != null && bl9Var.f != null) {
            yn9 yn9Var = hn9Var.a;
            lm9 lm9Var = yn9Var.R3;
            if (lm9Var != null) {
                lm9Var.g();
            }
            yn9Var.p3.onContentChanged();
        }
    }

    @Override
    public final void P(nl9 nl9Var) {
        jl0 jl0Var;
        yn9 yn9Var;
        ArrayList arrayList;
        int indexOf;
        bl9 bl9Var = this.a;
        hn9 hn9Var = bl9Var.h;
        if (hn9Var != null && (jl0Var = bl9Var.f) != null && (indexOf = (arrayList = (yn9Var = hn9Var.a).t3).indexOf(jl0Var)) >= 0) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) jl0Var.b;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                yn9Var.g3.O(true);
            }
            int i = indexOf + 1;
            if (i < arrayList.size() && !((jl0) arrayList.get(i)).i && !yn9.A3((jl0) arrayList.get(i))) {
                yn9Var.post(new sm9(yn9Var, (jl0) arrayList.get(i), (byte) 25));
            }
        }
    }

    @Override
    public final boolean S(boolean z) {
        return false;
    }

    @Override
    public final void e(nl9 nl9Var) {
        hn9 hn9Var = this.a.h;
        if (hn9Var != null) {
            yn9 yn9Var = hn9Var.a;
            yn9Var.p4(nl9Var);
            yn9Var.p3.g(nl9Var, true);
        }
    }

    @Override
    public final boolean h() {
        bl9 bl9Var = this.a;
        hn9 hn9Var = bl9Var.h;
        if (hn9Var != null && bl9Var.f != null) {
            return hn9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void s(nl9 nl9Var, int i, int i2) {
        hn9 hn9Var;
        zrb textSelectionHelper;
        bl9 bl9Var = this.a;
        if (!bl9Var.n && i != i2 && (hn9Var = bl9Var.h) != null && (textSelectionHelper = hn9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != bl9Var) {
                bl9Var.post(new f01(this, nl9Var, i2, textSelectionHelper, i, (byte) 3));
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
