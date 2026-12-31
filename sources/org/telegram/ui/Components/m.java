package org.telegram.ui.Components;

import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class m extends z84 {
    public final int[] o;
    public final ChatActivityEnterView.RecordCircle p;

    public m(ChatActivityEnterView.RecordCircle recordCircle, ChatActivityEnterView.RecordCircle recordCircle2) {
        super(recordCircle2);
        this.p = recordCircle;
        this.o = new int[2];
    }

    @Override
    public final int g(float f, float f2) {
        Rect rect;
        ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
        if (chatActivityEnterView.m5 && chatActivityEnterView.F2 != null) {
            if (chatActivityEnterView.K4.contains((int) f, (int) f2)) {
                return 1;
            }
            if (chatActivityEnterView.J4.contains(f, f2)) {
                return 2;
            }
            ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView.c2;
            if (slideTextView != null && (rect = slideTextView.L) != null) {
                RectF rectF = pm.P;
                rectF.set(rect);
                ChatActivityEnterView.SlideTextView slideTextView2 = chatActivityEnterView.c2;
                int[] iArr = this.o;
                slideTextView2.getLocationOnScreen(iArr);
                rectF.offset(iArr[0], iArr[1]);
                chatActivityEnterView.F2.getLocationOnScreen(iArr);
                rectF.offset(-iArr[0], -iArr[1]);
                if (rectF.contains(f, f2)) {
                    return 3;
                }
                return -1;
            }
            return -1;
        }
        return -1;
    }

    @Override
    public final void h(ArrayList arrayList) {
        if (ChatActivityEnterView.this.m5) {
            arrayList.add(1);
            arrayList.add(3);
        }
    }

    @Override
    public final boolean k(int i, int i2) {
        return true;
    }

    @Override
    public final void l(int i, x4 x4Var) {
        Rect rect;
        ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
        if (i == 1) {
            x4Var.h(chatActivityEnterView.K4);
            x4Var.o(rf6.M0(2131745163, "Send"));
        } else if (i == 2) {
            Rect rect2 = chatActivityEnterView.L4;
            RectF rectF = chatActivityEnterView.J4;
            rect2.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            x4Var.h(chatActivityEnterView.L4);
            x4Var.o(rf6.M0(2131744259, null));
        } else if (i == 3 && chatActivityEnterView.F2 != null) {
            ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView.c2;
            if (slideTextView != null && (rect = slideTextView.L) != null) {
                Rect rect3 = pm.Q;
                rect3.set(rect);
                ChatActivityEnterView.SlideTextView slideTextView2 = chatActivityEnterView.c2;
                int[] iArr = this.o;
                slideTextView2.getLocationOnScreen(iArr);
                rect3.offset(iArr[0], iArr[1]);
                chatActivityEnterView.F2.getLocationOnScreen(iArr);
                rect3.offset(-iArr[0], -iArr[1]);
                x4Var.h(rect3);
            }
            x4Var.o(rf6.M0(2131752532, "Cancel"));
        }
    }
}
