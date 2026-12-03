package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class web extends kc9 {
    public final xeb c;

    public web(xeb xebVar) {
        this.c = xebVar;
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f == 2) {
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
    public final void t(defpackage.od9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.web.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        xeb xebVar = this.c;
        if (i != 0 && i != 1) {
            view = new qfb(xebVar.getContext(), xebVar.H0);
        } else {
            view = new View(xebVar.getContext());
            if (i == 0) {
                M = (ol.q.y + ol.m) - ol.M(306.0f);
            } else {
                M = ol.M(54.0f);
            }
            view.setLayoutParams(new ad9(-1, M));
        }
        return new od9(view);
    }
}
