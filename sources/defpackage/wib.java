package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class wib extends zf9 {
    public final xib c;

    public wib(xib xibVar) {
        this.c = xibVar;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f == 2) {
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
    public final void t(defpackage.bh9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wib.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        xib xibVar = this.c;
        if (i != 0 && i != 1) {
            view = new qjb(xibVar.getContext(), xibVar.H0);
        } else {
            view = new View(xibVar.getContext());
            if (i == 0) {
                M = (bm.q.y + bm.m) - bm.M(306.0f);
            } else {
                M = bm.M(54.0f);
            }
            view.setLayoutParams(new ng9(-1, M));
        }
        return new bh9(view);
    }
}
