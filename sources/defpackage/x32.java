package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class x32 extends qh4 {
    public final byte U;
    public final i22 V;

    public x32(c62 c62Var, cv cvVar) {
        super(0, 0, cvVar);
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
    public final void u0(RecyclerView recyclerView, zi9 zi9Var, int i) {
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
                x52 x52Var = new x52(this, recyclerView.getContext());
                x52Var.a = i;
                v0(x52Var);
                return;
            case 3:
                g82 g82Var = new g82(this, recyclerView.getContext());
                g82Var.a = i;
                v0(g82Var);
                return;
            default:
                r82 r82Var = new r82(this, recyclerView.getContext());
                r82Var.a = i;
                v0(r82Var);
                return;
        }
    }

    @Override
    public final void y0(zi9 zi9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(zi9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((c62) this.V).g0.getHeight());
                return;
            default:
                super.y0(zi9Var, iArr);
                return;
        }
    }

    public x32(i22 i22Var, int i, bi9 bi9Var, byte b) {
        super(i, 0, bi9Var);
        this.U = b;
        this.V = i22Var;
    }
}
