package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class wge extends iz4 {
    public final n7 O;
    public final xge P;

    public wge(xge xgeVar, Context context, krd krdVar) {
        super(context, krdVar);
        this.P = xgeVar;
        n7 n7Var = this.r;
        this.O = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(qo6.M0(2131742784, null));
        n7Var.addTextChangedListener(new is6(this, (byte) 26));
        n7Var.setOnEditorActionListener(new vbe(this, (byte) 1));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.P.A0(motionEvent, this.O);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
