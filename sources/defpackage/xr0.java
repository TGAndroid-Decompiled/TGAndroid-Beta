package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class xr0 extends l95 {
    public final byte Q;
    public final KeyEvent.Callback R;

    public xr0(mab mabVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = mabVar;
    }

    @Override
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                if (((mab) this.R).M1 != null && of6.a0) {
                    return true;
                }
                return false;
            default:
                return super.X0();
        }
    }

    @Override
    public final void a0(dj2 dj2Var, ld9 ld9Var) {
        switch (this.Q) {
            case 3:
                super.a0(dj2Var, ld9Var);
                rw4 rw4Var = (rw4) this.R;
                if (rw4Var.V) {
                    rw4Var.V = false;
                    rw4Var.a();
                    return;
                }
                return;
            default:
                super.a0(dj2Var, ld9Var);
                return;
        }
    }

    @Override
    public final boolean e() {
        switch (this.Q) {
            case 2:
                if (!((ChatAttachAlertPhotoLayout) this.R).b1 && super.e()) {
                    return true;
                }
                return false;
            default:
                return super.e();
        }
    }

    @Override
    public final int n0(int i, dj2 dj2Var, ld9 ld9Var) {
        switch (this.Q) {
            case 0:
                if (((ds0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, dj2Var, ld9Var);
            default:
                return super.n0(i, dj2Var, ld9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, ld9 ld9Var, int i) {
        switch (this.Q) {
            case 1:
                s32 s32Var = new s32(this, recyclerView.getContext());
                s32Var.a = i;
                v0(s32Var);
                return;
            case 2:
                z62 z62Var = new z62(this, recyclerView.getContext());
                z62Var.a = i;
                v0(z62Var);
                return;
            default:
                super.u0(recyclerView, ld9Var, i);
                return;
        }
    }

    @Override
    public final boolean x0() {
        switch (this.Q) {
            case 0:
            case 1:
            case 2:
                return false;
            default:
                return super.x0();
        }
    }

    public xr0(FrameLayout frameLayout, byte b) {
        super(3);
        this.Q = b;
        this.R = frameLayout;
    }

    public xr0(k22 k22Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = k22Var;
    }
}
