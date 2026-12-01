package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class w4a extends r85 {
    public final byte Q;
    public final i6a R;

    public w4a(i6a i6aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = i6aVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, wc9 wc9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    kx3 kx3Var = new kx3((byte) 3, recyclerView.getContext(), this);
                    kx3Var.a = i;
                    v0(kx3Var);
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            default:
                try {
                    kx3 kx3Var2 = new kx3((byte) 5, recyclerView.getContext(), this);
                    kx3Var2.a = i;
                    v0(kx3Var2);
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
        }
    }
}
