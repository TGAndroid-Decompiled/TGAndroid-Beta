package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class yk3 extends qi4 {
    public final jl3 L0;

    public yk3(jl3 jl3Var, Context context, wue wueVar) {
        super(context, wueVar);
        this.L0 = jl3Var;
    }

    @Override
    public final void g() {
        jl3 jl3Var = this.L0;
        if (!jl3Var.getMessagesController().R3()) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            c41 J = j41.b0(jl3Var).J(2131624018, pm.X2(rf6.a0(null, null, 2131748580, rf6.M0(2131750730, null))), rf6.M0(2131746566, null), 5000, false, new qb3(this, (byte) 13));
            J.k(true);
            jl3Var.t3 = J;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.L0.s3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
