package defpackage;

import android.view.ViewTreeObserver;
public final class x05 extends yi9 {
    public final ViewTreeObserver d0;
    public final p05 e0;

    public x05(long j, String str, long j2, stb stbVar, ViewTreeObserver viewTreeObserver, p05 p05Var) {
        super(j, str, j2, stbVar);
        this.d0 = viewTreeObserver;
        this.e0 = p05Var;
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.d0.removeOnPreDrawListener(this.e0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.d0.addOnPreDrawListener(this.e0);
    }
}
