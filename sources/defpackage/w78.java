package defpackage;

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.m;
public final class w78 implements OnCompleteListener, te, ry2 {
    public final byte a;
    public final m b;

    public w78(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override
    public final void onComplete(Task task) {
        if (task.isSuccessful()) {
            FrameLayout frameLayout = this.b.S;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
                return;
            }
            return;
        }
        qe4.e("isReadyToPay failed", task.getException());
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        m mVar = this.b;
        switch (b) {
            case 1:
                mVar.W0(mVar.V0[0]);
                return;
            case 2:
            default:
                mVar.R0(true);
                mVar.M0();
                return;
            case 3:
                mVar.O0(true);
                return;
        }
    }

    @Override
    public final void v(oy2 oy2Var) {
        byte b = this.a;
        m mVar = this.b;
        switch (b) {
            case 2:
                mVar.E0 = oy2Var;
                mVar.f[4].setText(oy2Var.a);
                return;
            default:
                mVar.E0 = oy2Var;
                mVar.f[4].setText(oy2Var.a);
                mVar.F0 = oy2Var.d;
                return;
        }
    }
}
