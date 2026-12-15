package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class w8a extends yb5 {
    public final byte Q;
    public final jaa R;

    public w8a(jaa jaaVar, byte b) {
        super(40);
        this.Q = b;
        this.R = jaaVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, yg9 yg9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    az3 az3Var = new az3((byte) 3, recyclerView.getContext(), this);
                    az3Var.a = i;
                    v0(az3Var);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                try {
                    az3 az3Var2 = new az3((byte) 5, recyclerView.getContext(), this);
                    az3Var2.a = i;
                    v0(az3Var2);
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }
}
