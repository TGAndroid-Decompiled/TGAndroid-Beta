package defpackage;

import android.view.ViewTreeObserver;
public final class yx1 implements ViewTreeObserver.OnDrawListener {
    public final vqa a;
    public final wca b;

    public yx1(vqa vqaVar, wca wcaVar) {
        this.a = vqaVar;
        this.b = wcaVar;
    }

    @Override
    public final void onDraw() {
        vqa vqaVar = this.a;
        vqaVar.post(new co1(this, vqaVar, this.b, (byte) 10));
    }
}
