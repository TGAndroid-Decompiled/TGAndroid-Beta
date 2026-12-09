package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class z7a extends gb5 {
    public final byte Q;
    public final m9a R;

    public z7a(m9a m9aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = m9aVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, fg9 fg9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    oy3 oy3Var = new oy3((byte) 3, recyclerView.getContext(), this);
                    oy3Var.a = i;
                    v0(oy3Var);
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            default:
                try {
                    oy3 oy3Var2 = new oy3((byte) 5, recyclerView.getContext(), this);
                    oy3Var2.a = i;
                    v0(oy3Var2);
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
        }
    }
}
