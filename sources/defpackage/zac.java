package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class zac extends pf4 {
    public final ibc Y;

    public zac(ibc ibcVar, int i, yac yacVar) {
        super(5, i, yacVar);
        this.Y = ibcVar;
    }

    @Override
    public final boolean A1() {
        ibc ibcVar = this.Y;
        if (ibcVar.n.getAdapter() == ibcVar.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X0() {
        return ue6.a0;
    }

    @Override
    public final int n0(int i, qi2 qi2Var, wc9 wc9Var) {
        int i2;
        View m;
        ibc ibcVar = this.Y;
        if (ibcVar.O) {
            return super.n0(i, qi2Var, wc9Var);
        }
        int i3 = 0;
        if (ibcVar.M != null) {
            return 0;
        }
        if (ibcVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                yac yacVar = ibcVar.n;
                View q = q(i3);
                yacVar.getClass();
                int S = RecyclerView.S(q);
                if (S < 1) {
                    i2 = S;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = ibcVar.r.m(i2)) != null && m.getTop() - i > gl.M(58.0f)) {
                i = m.getTop() - gl.M(58.0f);
            }
        }
        return super.n0(i, qi2Var, wc9Var);
    }

    @Override
    public final boolean x0() {
        return false;
    }
}
