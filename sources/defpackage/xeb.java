package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class xeb extends lc9 {
    public final yeb c;

    public xeb(yeb yebVar) {
        this.c = yebVar;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.i1.size() + 2;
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
    public final void t(defpackage.pd9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xeb.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        yeb yebVar = this.c;
        if (i != 0 && i != 1) {
            view = new rfb(yebVar.getContext(), yebVar.H0);
        } else {
            view = new View(yebVar.getContext());
            if (i == 0) {
                M = (pl.q.y + pl.m) - pl.M(306.0f);
            } else {
                M = pl.M(54.0f);
            }
            view.setLayoutParams(new bd9(-1, M));
        }
        return new pd9(view);
    }
}
