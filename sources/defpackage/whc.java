package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class whc extends it4 {
    public final l7 L;
    public final xhc M;

    public whc(xhc xhcVar, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.M = xhcVar;
        l7 l7Var = this.r;
        this.L = l7Var;
        l7Var.setImeOptions(268435459);
        l7Var.setHint(of6.M0(2131742977, null));
        l7Var.addTextChangedListener(new ol6(this, (byte) 22));
        l7Var.setOnEditorActionListener(new j(this, (byte) 28));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
