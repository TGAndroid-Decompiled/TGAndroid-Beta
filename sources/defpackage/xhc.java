package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class xhc extends kt4 {
    public final l7 L;
    public final yhc M;

    public xhc(yhc yhcVar, Context context, stb stbVar) {
        super(context, stbVar);
        this.M = yhcVar;
        l7 l7Var = this.r;
        this.L = l7Var;
        l7Var.setImeOptions(268435459);
        l7Var.setHint(qf6.M0(2131742974, null));
        l7Var.addTextChangedListener(new ql6(this, (byte) 22));
        l7Var.setOnEditorActionListener(new j(this, (byte) 28));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
