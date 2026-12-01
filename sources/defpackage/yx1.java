package defpackage;

import android.view.ViewTreeObserver;
public final class yx1 implements ViewTreeObserver.OnDrawListener {
    public final wqa a;
    public final xca b;

    public yx1(wqa wqaVar, xca xcaVar) {
        this.a = wqaVar;
        this.b = xcaVar;
    }

    @Override
    public final void onDraw() {
        wqa wqaVar = this.a;
        wqaVar.post(new co1(this, wqaVar, this.b, (byte) 10));
    }
}
