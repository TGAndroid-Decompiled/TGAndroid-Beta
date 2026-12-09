package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class xs extends ra6 {
    public final byte I;

    public xs(hh1 hh1Var) {
        this.I = (byte) 2;
    }

    @Override
    public final int V0(fg9 fg9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return bm.M(4000.0f);
            default:
                return super.V0(fg9Var);
        }
    }

    @Override
    public final boolean e() {
        switch (this.I) {
            case 7:
                return false;
            default:
                return super.e();
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, fg9 fg9Var, int i) {
        switch (this.I) {
            case 2:
                ta6 ta6Var = new ta6(recyclerView.getContext(), 0);
                ta6Var.a = i;
                v0(ta6Var);
                return;
            case 11:
                nj8 nj8Var = new nj8(recyclerView.getContext());
                nj8Var.a = i;
                v0(nj8Var);
                return;
            default:
                super.u0(recyclerView, fg9Var, i);
                return;
        }
    }

    @Override
    public final boolean x0() {
        switch (this.I) {
            case 0:
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 13:
            case 14:
            case 17:
            case 18:
            case 19:
            case 20:
                return false;
            case 1:
            case 4:
            case 7:
            case 11:
            case 12:
            default:
                return super.x0();
            case 2:
            case 15:
            case 16:
                return true;
        }
    }

    public xs(byte b, int i, boolean z) {
        super(i, z);
        this.I = b;
    }

    public xs(byte b) {
        this.I = b;
    }
}
