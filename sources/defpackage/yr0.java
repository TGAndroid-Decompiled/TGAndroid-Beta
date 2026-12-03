package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class yr0 extends n95 {
    public final byte Q;
    public final KeyEvent.Callback R;

    public yr0(nab nabVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = nabVar;
    }

    @Override
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                if (((nab) this.R).M1 != null && qf6.a0) {
                    return true;
                }
                return false;
            default:
                return super.X0();
        }
    }

    @Override
    public final void a0(ej2 ej2Var, md9 md9Var) {
        switch (this.Q) {
            case 3:
                super.a0(ej2Var, md9Var);
                tw4 tw4Var = (tw4) this.R;
                if (tw4Var.V) {
                    tw4Var.V = false;
                    tw4Var.a();
                    return;
                }
                return;
            default:
                super.a0(ej2Var, md9Var);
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
    public final int n0(int i, ej2 ej2Var, md9 md9Var) {
        switch (this.Q) {
            case 0:
                if (((es0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, ej2Var, md9Var);
            default:
                return super.n0(i, ej2Var, md9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        switch (this.Q) {
            case 1:
                t32 t32Var = new t32(this, recyclerView.getContext());
                t32Var.a = i;
                v0(t32Var);
                return;
            case 2:
                a72 a72Var = new a72(this, recyclerView.getContext());
                a72Var.a = i;
                v0(a72Var);
                return;
            default:
                super.u0(recyclerView, md9Var, i);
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

    public yr0(FrameLayout frameLayout, byte b) {
        super(3);
        this.Q = b;
        this.R = frameLayout;
    }

    public yr0(l22 l22Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = l22Var;
    }
}
