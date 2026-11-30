package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class y04 extends r65 {
    public final x24 Q;

    public y04(x24 x24Var) {
        super(8);
        this.Q = x24Var;
    }

    @Override
    public final void u0(RecyclerView recyclerView, ka9 ka9Var, int i) {
        try {
            jw3 jw3Var = new jw3((byte) 2, recyclerView.getContext(), this);
            jw3Var.a = i;
            v0(jw3Var);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
