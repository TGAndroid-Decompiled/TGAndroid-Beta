package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class ws0 extends hw7 {
    public final byte M;
    public final Object N;

    public ws0(byte b, Context context, Object obj) {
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
                at0 at0Var = (at0) obj;
                xs0 xs0Var = at0Var.a0;
                if (xs0Var != null && !xs0Var.isFocusable()) {
                    at0Var.a0.setFocusable(true);
                    at0Var.a0.setFocusableInTouchMode(true);
                    int D1 = at0Var.e.D1(1);
                    if (D1 >= 0 && D1 < at0Var.e.g3.E.size()) {
                        at0Var.e.F0();
                        at0Var.e.B0(D1);
                    }
                    at0Var.a0.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                kj1 kj1Var = (kj1) obj;
                hcc hccVar = kj1Var.X0;
                xs0 xs0Var2 = kj1Var.O0;
                if (xs0Var2 != null && !xs0Var2.isFocusable()) {
                    xs0Var2.setFocusable(true);
                    xs0Var2.setFocusableInTouchMode(true);
                    int D12 = hccVar.D1(3);
                    if (D12 >= 0 && D12 < hccVar.g3.E.size()) {
                        hccVar.F0();
                        hccVar.B0(D12);
                    }
                    xs0Var2.requestFocus();
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
