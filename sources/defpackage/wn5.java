package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class wn5 extends no9 {
    public wg2 c;
    public final int d;
    public ArrayList f;
    public kj5 h;
    public final pl5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public wn5(wg2 wg2Var, int i, pl5 pl5Var) {
        this.c = wg2Var;
        this.d = i;
        this.n = pl5Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    public final void E(wl5 wl5Var, boolean z) {
        if (z) {
            if (wl5Var.getRenderer() == null) {
                wl5Var.setRenderer(pm5.c(this.f, this.h, null, null, wl5Var, wl5Var.getParticipant(), this.c, this.n));
            }
        } else if (wl5Var.getRenderer() != null) {
            wl5Var.getRenderer().setTabletGridView(null);
            wl5Var.setRenderer(null);
        }
    }

    public final int F() {
        oo9 oo9Var = this.n.e4;
        int size = this.e.size();
        if (size <= 1) {
            return oo9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return oo9Var.getMeasuredHeight() / 2;
        }
        return (int) (oo9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, kj5 kj5Var) {
        this.f = arrayList;
        this.h = kj5Var;
    }

    public final void H(oo9 oo9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < oo9Var.getChildCount(); i++) {
                View childAt = oo9Var.getChildAt(i);
                if (childAt instanceof wl5) {
                    wl5 wl5Var = (wl5) childAt;
                    if (wl5Var.getParticipant() != null) {
                        E(wl5Var, z);
                    }
                }
            }
        }
    }

    public final void I(oo9 oo9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            re8.a(new s82(this, arrayList2, (byte) 3), true).c(this);
            an.a4(oo9Var);
            return;
        }
        arrayList.clear();
        arrayList.addAll(this.c.f);
        f();
    }

    @Override
    public final int b() {
        return this.e.size();
    }

    @Override
    public final void t(defpackage.pp9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wn5.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        return new pp9(new jl5(this, viewGroup.getContext()));
    }
}
