package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class zr extends e76 {
    public final byte I;

    public zr(yf1 yf1Var) {
        this.I = (byte) 2;
    }

    @Override
    public final int V0(rb9 rb9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return hl.M(4000.0f);
            default:
                return super.V0(rb9Var);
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
    public final void u0(RecyclerView recyclerView, rb9 rb9Var, int i) {
        switch (this.I) {
            case 2:
                g76 g76Var = new g76(recyclerView.getContext(), 0);
                g76Var.a = i;
                v0(g76Var);
                return;
            case 11:
                ze8 ze8Var = new ze8(recyclerView.getContext());
                ze8Var.a = i;
                v0(ze8Var);
                return;
            default:
                super.u0(recyclerView, rb9Var, i);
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
