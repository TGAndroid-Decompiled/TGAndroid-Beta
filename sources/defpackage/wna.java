package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class wna extends oe9 {
    public final qna a;

    public wna(qna qnaVar) {
        this.a = qnaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, bf9 bf9Var) {
        boolean z;
        boolean z2;
        if (view instanceof sqa) {
            sqa sqaVar = (sqa) view;
            qna qnaVar = this.a;
            qnaVar.n.getClass();
            int S = RecyclerView.S(sqaVar);
            int i = qnaVar.r.J;
            boolean z3 = true;
            if (S < i) {
                z = true;
            } else {
                z = false;
            }
            sqaVar.b0 = z;
            int i2 = S % i;
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            sqaVar.W = z2;
            if (i2 != i - 1) {
                z3 = false;
            }
            sqaVar.a0 = z3;
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
