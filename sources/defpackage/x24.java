package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class x24 extends ba5 {
    public final w44 Q;

    public x24(w44 w44Var) {
        super(8);
        this.Q = w44Var;
    }

    @Override
    public final void u0(RecyclerView recyclerView, bf9 bf9Var, int i) {
        try {
            ky3 ky3Var = new ky3((byte) 2, recyclerView.getContext(), this);
            ky3Var.a = i;
            v0(ky3Var);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
