package defpackage;

import android.view.View;
public final class zl implements View.OnLayoutChangeListener {
    public final kf9 a;
    public final Runnable b;

    public zl(kf9 kf9Var, Runnable runnable) {
        this.a = kf9Var;
        this.b = runnable;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.a.removeOnLayoutChangeListener(this);
        this.b.run();
    }
}
