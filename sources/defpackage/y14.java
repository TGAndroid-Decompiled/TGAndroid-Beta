package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class y14 extends s85 {
    public final x34 Q;

    public y14(x34 x34Var) {
        super(8);
        this.Q = x34Var;
    }

    @Override
    public final void u0(RecyclerView recyclerView, vc9 vc9Var, int i) {
        try {
            kx3 kx3Var = new kx3((byte) 2, recyclerView.getContext(), this);
            kx3Var.a = i;
            v0(kx3Var);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
