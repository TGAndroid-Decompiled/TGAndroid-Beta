package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class xna extends oe9 {
    public final qna a;
    public final oqa b;

    public xna(oqa oqaVar, qna qnaVar) {
        this.b = oqaVar;
        this.a = qnaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, bf9 bf9Var) {
        boolean z;
        boolean z2;
        qna qnaVar = this.a;
        int i = 0;
        if (qnaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            rna rnaVar = qnaVar.x;
            rnaVar.z1();
            if (S <= rnaVar.U) {
                rect.top = 0;
            } else {
                rect.top = ul.M(2.0f);
            }
            if (!qnaVar.x.C1(S)) {
                i = ul.M(2.0f);
            }
            rect.right = i;
        } else if (view instanceof sqa) {
            sqa sqaVar = (sqa) view;
            qnaVar.h.getClass();
            int S2 = RecyclerView.S(sqaVar);
            int i2 = qnaVar.x.J;
            boolean z3 = true;
            if (S2 < i2) {
                z = true;
            } else {
                z = false;
            }
            sqaVar.b0 = z;
            int i3 = S2 % i2;
            if (i3 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            sqaVar.W = z2;
            if (i3 != i2 - 1) {
                z3 = false;
            }
            sqaVar.a0 = z3;
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
        } else {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
        }
    }
}
