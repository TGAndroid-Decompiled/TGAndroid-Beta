package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class y32 extends mg4 {
    public final byte U;
    public final k22 V;

    public y32(c62 c62Var, ru ruVar) {
        super(0, 0, ruVar);
        this.U = (byte) 2;
        this.V = c62Var;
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
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        switch (this.U) {
            case 0:
                x32 x32Var = new x32(this, recyclerView.getContext());
                x32Var.a = i;
                v0(x32Var);
                return;
            case 1:
                r42 r42Var = new r42(this, recyclerView.getContext());
                r42Var.a = i;
                v0(r42Var);
                return;
            case 2:
                x52 x52Var = new x52(this, recyclerView.getContext());
                x52Var.a = i;
                v0(x52Var);
                return;
            case 3:
                f82 f82Var = new f82(this, recyclerView.getContext());
                f82Var.a = i;
                v0(f82Var);
                return;
            default:
                p82 p82Var = new p82(this, recyclerView.getContext());
                p82Var.a = i;
                v0(p82Var);
                return;
        }
    }

    @Override
    public final void y0(md9 md9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(md9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((c62) this.V).g0.getHeight());
                return;
            default:
                super.y0(md9Var, iArr);
                return;
        }
    }

    public y32(k22 k22Var, int i, mc9 mc9Var, byte b) {
        super(i, 0, mc9Var);
        this.U = b;
        this.V = k22Var;
    }
}
