package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class zs extends v66 {
    public final byte I;

    public zs(wg1 wg1Var) {
        this.I = (byte) 2;
    }

    @Override
    public final int V0(ua9 ua9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return hm.L(4000.0f);
            default:
                return super.V0(ua9Var);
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
    public final void u0(RecyclerView recyclerView, ua9 ua9Var, int i) {
        switch (this.I) {
            case 2:
                x66 x66Var = new x66(recyclerView.getContext(), 0);
                x66Var.a = i;
                v0(x66Var);
                return;
            case 11:
                be8 be8Var = new be8(recyclerView.getContext());
                be8Var.a = i;
                v0(be8Var);
                return;
            default:
                super.u0(recyclerView, ua9Var, i);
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

    public zs(byte b, int i, boolean z) {
        super(i, z);
        this.I = b;
    }

    public zs(byte b) {
        this.I = b;
    }
}
