package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class x14 extends r85 {
    public final w34 Q;

    public x14(w34 w34Var) {
        super(8);
        this.Q = w34Var;
    }

    @Override
    public final void u0(RecyclerView recyclerView, sc9 sc9Var, int i) {
        try {
            kx3 kx3Var = new kx3((byte) 2, recyclerView.getContext(), this);
            kx3Var.a = i;
            v0(kx3Var);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
