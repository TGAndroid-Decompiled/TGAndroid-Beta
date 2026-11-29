package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class yec extends tr4 {
    public final l7 L;
    public final zec M;

    public yec(zec zecVar, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.M = zecVar;
        l7 l7Var = this.r;
        this.L = l7Var;
        l7Var.setImeOptions(268435459);
        l7Var.setHint(nd6.M0(2131742959, null));
        l7Var.addTextChangedListener(new ti6(this, (byte) 23));
        l7Var.setOnEditorActionListener(new j(this, (byte) 29));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.F0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
