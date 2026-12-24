package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class xaa extends jc5 {
    public final byte Q;
    public final jca R;

    public xaa(jca jcaVar, byte b) {
        super(40);
        this.Q = b;
        this.R = jcaVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, zi9 zi9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    dz3 dz3Var = new dz3((byte) 3, recyclerView.getContext(), this);
                    dz3Var.a = i;
                    v0(dz3Var);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                try {
                    dz3 dz3Var2 = new dz3((byte) 5, recyclerView.getContext(), this);
                    dz3Var2.a = i;
                    v0(dz3Var2);
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }
}
