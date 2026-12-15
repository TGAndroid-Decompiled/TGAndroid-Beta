package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class wlc extends mu4 {
    public final n7 L;
    public final xlc M;

    public wlc(xlc xlcVar, Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.M = xlcVar;
        n7 n7Var = this.r;
        this.L = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(fi6.M0(2131742893, null));
        n7Var.addTextChangedListener(new nm6(this, (byte) 24));
        n7Var.setOnEditorActionListener(new vlc(this, (byte) 0));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
