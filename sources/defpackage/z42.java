package defpackage;

import android.view.KeyEvent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class z42 extends tg5 {
    public final byte Q;
    public final KeyEvent.Callback R;

    public z42(e25 e25Var) {
        super(3);
        this.Q = (byte) 2;
        this.R = e25Var;
    }

    @Override
    public final boolean X0() {
        switch (this.Q) {
            case 3:
                if (((lmb) this.R).P1 != null && on6.a0) {
                    return true;
                }
                return false;
            default:
                return super.X0();
        }
    }

    @Override
    public final void a0(bl2 bl2Var, zn9 zn9Var) {
        switch (this.Q) {
            case 2:
                super.a0(bl2Var, zn9Var);
                e25 e25Var = (e25) this.R;
                if (e25Var.b0) {
                    e25Var.b0 = false;
                    e25Var.a();
                    return;
                }
                return;
            default:
                super.a0(bl2Var, zn9Var);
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
    public final void u0(RecyclerView recyclerView, zn9 zn9Var, int i) {
        switch (this.Q) {
            case 0:
                y42 y42Var = new y42(this, recyclerView.getContext());
                y42Var.a = i;
                v0(y42Var);
                return;
            case 1:
                i82 i82Var = new i82(this, recyclerView.getContext());
                i82Var.a = i;
                v0(i82Var);
                return;
            default:
                super.u0(recyclerView, zn9Var, i);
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
    public final void y0(zn9 zn9Var, int[] iArr) {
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
                super.y0(zn9Var, iArr);
                return;
            default:
                super.y0(zn9Var, iArr);
                return;
        }
    }

    public z42(r32 r32Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = r32Var;
    }

    public z42(lmb lmbVar) {
        super(5);
        this.Q = (byte) 3;
        this.R = lmbVar;
    }
}
