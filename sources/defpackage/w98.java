package defpackage;

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;
public final class w98 implements OnCompleteListener, vd, q03 {
    public final byte a;
    public final p b;

    public w98(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override
    public final void G(n03 n03Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.B0 = n03Var;
                pVar.f[4].setText(n03Var.a);
                return;
            default:
                pVar.B0 = n03Var;
                pVar.f[4].setText(n03Var.a);
                pVar.C0 = n03Var.d;
                return;
        }
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 1:
                pVar.O0(pVar.S0[0]);
                return;
            case 2:
            default:
                pVar.J0(true);
                pVar.E0();
                return;
            case 3:
                pVar.G0(true);
                return;
        }
    }

    @Override
    public final void onComplete(Task task) {
        if (task.isSuccessful()) {
            FrameLayout frameLayout = this.b.P;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
                return;
            }
            return;
        }
        mf4.e("isReadyToPay failed", task.getException());
    }
}
