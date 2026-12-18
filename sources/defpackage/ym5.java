package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ym5 extends an9 {
    public bg2 c;
    public final int d;
    public ArrayList f;
    public mi5 h;
    public final rk5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public ym5(bg2 bg2Var, int i, rk5 rk5Var) {
        this.c = bg2Var;
        this.d = i;
        this.n = rk5Var;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return false;
    }

    public final void E(yk5 yk5Var, boolean z) {
        if (z) {
            if (yk5Var.getRenderer() == null) {
                yk5Var.setRenderer(rl5.c(this.f, this.h, null, null, yk5Var, yk5Var.getParticipant(), this.c, this.n));
            }
        } else if (yk5Var.getRenderer() != null) {
            yk5Var.getRenderer().setTabletGridView(null);
            yk5Var.setRenderer(null);
        }
    }

    public final int F() {
        bn9 bn9Var = this.n.e4;
        int size = this.e.size();
        if (size <= 1) {
            return bn9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return bn9Var.getMeasuredHeight() / 2;
        }
        return (int) (bn9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, mi5 mi5Var) {
        this.f = arrayList;
        this.h = mi5Var;
    }

    public final void H(bn9 bn9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < bn9Var.getChildCount(); i++) {
                View childAt = bn9Var.getChildAt(i);
                if (childAt instanceof yk5) {
                    yk5 yk5Var = (yk5) childAt;
                    if (yk5Var.getParticipant() != null) {
                        E(yk5Var, z);
                    }
                }
            }
        }
    }

    public final void I(bn9 bn9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            h18.a(new c82(this, arrayList2, (byte) 4), true).c(this);
            cm.Y3(bn9Var);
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
    public final void t(defpackage.co9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym5.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        return new co9(new lk5(this, viewGroup.getContext()));
    }
}
