package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class yic extends oa {
    public final gjc d;

    public yic(gjc gjcVar) {
        this.d = gjcVar;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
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
        return ((zic) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.vo9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yic.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        gjc gjcVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                xic xicVar = new xic(this, gjcVar.getParentActivity());
                gjcVar.I0 = xicVar;
                return new vo9(xicVar);
            }
            nt4 nt4Var = new nt4(viewGroup.getContext(), null);
            nt4Var.setViewType(24);
            nt4Var.setIsSingleCell(true);
            nt4Var.x = true;
            return new vo9(nt4Var);
        }
        djc djcVar = new djc(gjcVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) gjcVar).currentAccount;
            boolean x = lvc.x(cq7.w1(i2).b2(Long.valueOf(-gjcVar.a)));
            djcVar.setForumIcon(nx4.d(kx4.k[0], ""));
            if (!x) {
                i3 = 2131753021;
            } else {
                i3 = 2131753023;
            }
            djcVar.setTitleOverride(uo6.M0(i3, null));
            if (!x) {
                i4 = 2131753022;
            } else {
                i4 = 2131753024;
            }
            djcVar.setCustomMessage(uo6.M0(i4, null));
        }
        z = ((e) gjcVar).inPreviewMode;
        djcVar.n0 = z;
        djcVar.setArchivedPullAnimation(gjcVar.x);
        return new vo9(djcVar);
    }
}
