package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class zqb extends an9 {
    public final arb c;

    public zqb(arb arbVar) {
        this.c = arbVar;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.l1.size() + 2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.co9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zqb.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        arb arbVar = this.c;
        if (i != 0 && i != 1) {
            view = new trb(arbVar.getContext(), arbVar.K0);
        } else {
            view = new View(arbVar.getContext());
            if (i == 0) {
                M = (cm.q.y + cm.m) - cm.M(306.0f);
            } else {
                M = cm.M(54.0f);
            }
            view.setLayoutParams(new on9(-1, M));
        }
        return new co9(view);
    }
}
