package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class x7c extends oa {
    public final f8c d;

    public x7c(f8c f8cVar) {
        this.d = f8cVar;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i != 0 && i != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((y7c) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.ig9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x7c.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        f8c f8cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                w7c w7cVar = new w7c(this, f8cVar.getParentActivity());
                f8cVar.F0 = w7cVar;
                return new ig9(w7cVar);
            }
            bo4 bo4Var = new bo4(viewGroup.getContext(), null);
            bo4Var.setViewType(24);
            bo4Var.setIsSingleCell(true);
            bo4Var.x = true;
            return new ig9(bo4Var);
        }
        c8c c8cVar = new c8c(f8cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) f8cVar).currentAccount;
            boolean x = bkc.x(xi7.s1(i2).X1(Long.valueOf(-f8cVar.a)));
            c8cVar.setForumIcon(bs4.e(yr4.k[0], ""));
            if (!x) {
                i3 = 2131753052;
            } else {
                i3 = 2131753054;
            }
            c8cVar.setTitleOverride(kh6.M0(i3, null));
            if (!x) {
                i4 = 2131753053;
            } else {
                i4 = 2131753055;
            }
            c8cVar.setCustomMessage(kh6.M0(i4, null));
        }
        z = ((e) f8cVar).inPreviewMode;
        c8cVar.k0 = z;
        c8cVar.setArchivedPullAnimation(f8cVar.x);
        return new ig9(c8cVar);
    }
}
