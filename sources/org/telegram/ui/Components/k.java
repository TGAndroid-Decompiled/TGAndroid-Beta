package org.telegram.ui.Components;

import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
public final class k extends ve4 {
    public final l o;

    public k(l lVar, l lVar2) {
        super(lVar2);
        this.o = lVar;
    }

    @Override
    public final int g(float f, float f2) {
        l lVar = this.o;
        ChatActivityEnterView chatActivityEnterView = lVar.n1;
        if (chatActivityEnterView.m5 && chatActivityEnterView.F2 != null && chatActivityEnterView.J4.contains(f, f2)) {
            return 2;
        }
        if (chatActivityEnterView.T && chatActivityEnterView.F2 != null && chatActivityEnterView.e5 > 0.1f && lVar.O.contains(f, f2)) {
            return 4;
        }
        return -1;
    }

    @Override
    public final void h(ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.o.n1;
        if (chatActivityEnterView.m5) {
            arrayList.add(2);
        }
        if (chatActivityEnterView.T && chatActivityEnterView.F2 != null && chatActivityEnterView.e5 > 0.1f) {
            arrayList.add(4);
        }
    }

    @Override
    public final boolean k(int i, int i2) {
        return true;
    }

    @Override
    public final void l(int i, v4 v4Var) {
        int i2;
        int i3;
        l lVar = this.o;
        ChatActivityEnterView chatActivityEnterView = lVar.n1;
        if (i == 2) {
            Rect rect = chatActivityEnterView.L4;
            RectF rectF = chatActivityEnterView.J4;
            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            v4Var.h(chatActivityEnterView.L4);
            if (chatActivityEnterView.g5 > 0.5f) {
                i3 = 2131754923;
            } else {
                i3 = 2131754926;
            }
            v4Var.o(xo6.M0(i3, null));
        } else if (i == 4) {
            Rect rect2 = chatActivityEnterView.L4;
            RectF rectF2 = lVar.O;
            rect2.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            v4Var.h(chatActivityEnterView.L4);
            if (chatActivityEnterView.S) {
                i2 = 2131754930;
            } else {
                i2 = 2131754931;
            }
            v4Var.o(xo6.M0(i2, null));
        }
    }
}
