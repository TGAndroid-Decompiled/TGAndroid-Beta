package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class zgc extends qs4 {
    public final l7 L;
    public final ahc M;

    public zgc(ahc ahcVar, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.M = ahcVar;
        l7 l7Var = this.r;
        this.L = l7Var;
        l7Var.setImeOptions(268435459);
        l7Var.setHint(ve6.M0(2131742983, null));
        l7Var.addTextChangedListener(new vk6(this, (byte) 22));
        l7Var.setOnEditorActionListener(new j(this, (byte) 28));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
