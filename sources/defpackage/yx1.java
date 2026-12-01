package defpackage;

import android.view.ViewTreeObserver;
public final class yx1 implements ViewTreeObserver.OnDrawListener {
    public final sqa a;
    public final tca b;

    public yx1(sqa sqaVar, tca tcaVar) {
        this.a = sqaVar;
        this.b = tcaVar;
    }

    @Override
    public final void onDraw() {
        sqa sqaVar = this.a;
        sqaVar.post(new co1(this, sqaVar, this.b, (byte) 10));
    }
}
