package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class zr extends a66 {
    public final byte I;

    public zr(yf1 yf1Var) {
        this.I = (byte) 2;
    }

    @Override
    public final int V0(ka9 ka9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return gl.M(4000.0f);
            default:
                return super.V0(ka9Var);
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
    public final void u0(RecyclerView recyclerView, ka9 ka9Var, int i) {
        switch (this.I) {
            case 2:
                c66 c66Var = new c66(recyclerView.getContext(), 0);
                c66Var.a = i;
                v0(c66Var);
                return;
            case 11:
                rd8 rd8Var = new rd8(recyclerView.getContext());
                rd8Var.a = i;
                v0(rd8Var);
                return;
            default:
                super.u0(recyclerView, ka9Var, i);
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

    public zr(byte b, int i, boolean z) {
        super(i, z);
        this.I = b;
    }

    public zr(byte b) {
        this.I = b;
    }
}
