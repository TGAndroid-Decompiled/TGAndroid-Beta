package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class yt extends xh6 {
    public final byte I;

    public yt(ui1 ui1Var) {
        this.I = (byte) 2;
    }

    @Override
    public final int V0(mp9 mp9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return an.M(4000.0f);
            default:
                return super.V0(mp9Var);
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
    public final void u0(RecyclerView recyclerView, mp9 mp9Var, int i) {
        switch (this.I) {
            case 2:
                zh6 zh6Var = new zh6(recyclerView.getContext(), 0);
                zh6Var.a = i;
                v0(zh6Var);
                return;
            case 11:
                ks8 ks8Var = new ks8(recyclerView.getContext());
                ks8Var.a = i;
                v0(ks8Var);
                return;
            default:
                super.u0(recyclerView, mp9Var, i);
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

    public yt(byte b, int i, boolean z) {
        super(i, z);
        this.I = b;
    }

    public yt(byte b) {
        this.I = b;
    }
}
