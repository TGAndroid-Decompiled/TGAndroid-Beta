package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class z8a extends ac5 {
    public final byte Q;
    public final maa R;

    public z8a(maa maaVar, byte b) {
        super(40);
        this.Q = b;
        this.R = maaVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, bh9 bh9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    cz3 cz3Var = new cz3((byte) 3, recyclerView.getContext(), this);
                    cz3Var.a = i;
                    v0(cz3Var);
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            default:
                try {
                    cz3 cz3Var2 = new cz3((byte) 5, recyclerView.getContext(), this);
                    cz3Var2.a = i;
                    v0(cz3Var2);
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
        }
    }
}
