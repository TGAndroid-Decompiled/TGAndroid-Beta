package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class xt0 extends qw7 {
    public final byte M;
    public final Object N;

    public xt0(byte b, Context context, Object obj) {
        super(context, null);
        this.M = b;
        this.N = obj;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                au0 au0Var = (au0) obj;
                wc wcVar = au0Var.a0;
                if (wcVar != null && !wcVar.isFocusable()) {
                    au0Var.a0.setFocusable(true);
                    au0Var.a0.setFocusableInTouchMode(true);
                    int C1 = au0Var.e.C1(1);
                    if (C1 >= 0 && C1 < au0Var.e.g3.E.size()) {
                        au0Var.e.E0();
                        au0Var.e.A0(C1);
                    }
                    au0Var.a0.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                jk1 jk1Var = (jk1) obj;
                scc sccVar = jk1Var.X0;
                wc wcVar2 = jk1Var.O0;
                if (wcVar2 != null && !wcVar2.isFocusable()) {
                    wcVar2.setFocusable(true);
                    wcVar2.setFocusableInTouchMode(true);
                    int C12 = sccVar.C1(3);
                    if (C12 >= 0 && C12 < sccVar.g3.E.size()) {
                        sccVar.E0();
                        sccVar.A0(C12);
                    }
                    wcVar2.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
