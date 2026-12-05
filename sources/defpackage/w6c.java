package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class w6c extends la {
    public final f7c d;

    public w6c(f7c f7cVar) {
        this.d = f7cVar;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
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
        return ((x6c) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.ue9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w6c.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        f7c f7cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                v6c v6cVar = new v6c(this, f7cVar.getParentActivity());
                f7cVar.F0 = v6cVar;
                return new ue9(v6cVar);
            }
            vn4 vn4Var = new vn4(viewGroup.getContext(), null);
            vn4Var.setViewType(24);
            vn4Var.setIsSingleCell(true);
            vn4Var.x = true;
            return new ue9(vn4Var);
        }
        c7c c7cVar = new c7c(f7cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) f7cVar).currentAccount;
            boolean x = bjc.x(kh7.s1(i2).X1(Long.valueOf(-f7cVar.a)));
            c7cVar.setForumIcon(tr4.e(qr4.k[0], ""));
            if (!x) {
                i3 = 2131753051;
            } else {
                i3 = 2131753053;
            }
            c7cVar.setTitleOverride(ag6.M0(i3, null));
            if (!x) {
                i4 = 2131753052;
            } else {
                i4 = 2131753054;
            }
            c7cVar.setCustomMessage(ag6.M0(i4, null));
        }
        z = ((e) f7cVar).inPreviewMode;
        c7cVar.l0 = z;
        c7cVar.setArchivedPullAnimation(f7cVar.x);
        return new ue9(c7cVar);
    }
}
