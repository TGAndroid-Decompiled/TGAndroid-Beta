package defpackage;

import android.view.ViewTreeObserver;
public final class vy1 implements ViewTreeObserver.OnDrawListener {
    public final iua a;
    public final zfa b;

    public vy1(iua iuaVar, zfa zfaVar) {
        this.a = iuaVar;
        this.b = zfaVar;
    }

    @Override
    public final void onDraw() {
        iua iuaVar = this.a;
        iuaVar.post(new yo1(this, iuaVar, this.b, (byte) 10));
    }
}
