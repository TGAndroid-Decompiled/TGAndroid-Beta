package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class z24 extends gb5 {
    public final y44 Q;

    public z24(y44 y44Var) {
        super(8);
        this.Q = y44Var;
    }

    @Override
    public final void u0(RecyclerView recyclerView, wf9 wf9Var, int i) {
        try {
            my3 my3Var = new my3((byte) 2, recyclerView.getContext(), this);
            my3Var.a = i;
            v0(my3Var);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
