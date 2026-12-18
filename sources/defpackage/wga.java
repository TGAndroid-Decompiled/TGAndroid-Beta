package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class wga extends tg5 {
    public final byte Q;
    public final iia R;

    public wga(iia iiaVar, byte b) {
        super(40);
        this.Q = b;
        this.R = iiaVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, zn9 zn9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    x14 x14Var = new x14((byte) 3, recyclerView.getContext(), this);
                    x14Var.a = i;
                    v0(x14Var);
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            default:
                try {
                    x14 x14Var2 = new x14((byte) 5, recyclerView.getContext(), this);
                    x14Var2.a = i;
                    v0(x14Var2);
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
        }
    }
}
