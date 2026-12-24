package defpackage;

import android.view.KeyEvent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class w52 extends ai5 {
    public final byte Q;
    public final KeyEvent.Callback R;

    public w52(i35 i35Var) {
        super(3);
        this.Q = (byte) 2;
        this.R = i35Var;
    }

    @Override
    public final boolean X0() {
        switch (this.Q) {
            case 3:
                if (((iob) this.R).P1 != null && xo6.a0) {
                    return true;
                }
                return false;
            default:
                return super.X0();
        }
    }

    @Override
    public final void a0(em2 em2Var, sp9 sp9Var) {
        switch (this.Q) {
            case 2:
                super.a0(em2Var, sp9Var);
                i35 i35Var = (i35) this.R;
                if (i35Var.b0) {
                    i35Var.b0 = false;
                    i35Var.a();
                    return;
                }
                return;
            default:
                super.a0(em2Var, sp9Var);
                return;
        }
    }

    @Override
    public final boolean e() {
        switch (this.Q) {
            case 1:
                if (!((ChatAttachAlertPhotoLayout) this.R).k1 && super.e()) {
                    return true;
                }
                return false;
            default:
                return super.e();
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, sp9 sp9Var, int i) {
        switch (this.Q) {
            case 0:
                v52 v52Var = new v52(this, recyclerView.getContext());
                v52Var.a = i;
                v0(v52Var);
                return;
            case 1:
                f92 f92Var = new f92(this, recyclerView.getContext());
                f92Var.a = i;
                v0(f92Var);
                return;
            default:
                super.u0(recyclerView, sp9Var, i);
                return;
        }
    }

    @Override
    public final boolean x0() {
        switch (this.Q) {
            case 0:
            case 1:
                return false;
            default:
                return super.x0();
        }
    }

    @Override
    public final void y0(sp9 sp9Var, int[] iArr) {
        switch (this.Q) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.R;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (chatAttachAlertPhotoLayout.C0()) {
                    int height = chatAttachAlertPhotoLayout.T.getHeight() / 4;
                    iArr[1] = height;
                    iArr[0] = height;
                    return;
                }
                super.y0(sp9Var, iArr);
                return;
            default:
                super.y0(sp9Var, iArr);
                return;
        }
    }

    public w52(o42 o42Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = o42Var;
    }

    public w52(iob iobVar) {
        super(5);
        this.Q = (byte) 3;
        this.R = iobVar;
    }
}
