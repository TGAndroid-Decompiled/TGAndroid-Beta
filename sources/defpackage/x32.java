package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class x32 extends mi4 {
    public final byte U;
    public final j22 V;

    public x32(a62 a62Var, ov ovVar) {
        super(0, 0, ovVar);
        this.U = (byte) 2;
        this.V = a62Var;
    }

    @Override
    public final int[] t(View view, Rect rect) {
        switch (this.U) {
            case 3:
                int B = this.n - B();
                int top = (view.getTop() + rect.top) - view.getScrollY();
                int min = Math.min(0, top);
                int max = Math.max(0, (rect.height() + top) - B);
                if (min == 0) {
                    min = Math.min(top, max);
                }
                return new int[]{0, min};
            default:
                return super.t(view, rect);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, hg9 hg9Var, int i) {
        switch (this.U) {
            case 0:
                w32 w32Var = new w32(this, recyclerView.getContext());
                w32Var.a = i;
                v0(w32Var);
                return;
            case 1:
                q42 q42Var = new q42(this, recyclerView.getContext());
                q42Var.a = i;
                v0(q42Var);
                return;
            case 2:
                v52 v52Var = new v52(this, recyclerView.getContext());
                v52Var.a = i;
                v0(v52Var);
                return;
            case 3:
                e82 e82Var = new e82(this, recyclerView.getContext());
                e82Var.a = i;
                v0(e82Var);
                return;
            default:
                p82 p82Var = new p82(this, recyclerView.getContext());
                p82Var.a = i;
                v0(p82Var);
                return;
        }
    }

    @Override
    public final void y0(hg9 hg9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(hg9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((a62) this.V).j0.getHeight());
                return;
            default:
                super.y0(hg9Var, iArr);
                return;
        }
    }

    public x32(j22 j22Var, int i, kf9 kf9Var, byte b) {
        super(i, 0, kf9Var);
        this.U = b;
        this.V = j22Var;
    }
}
