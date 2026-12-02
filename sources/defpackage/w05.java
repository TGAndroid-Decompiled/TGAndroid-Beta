package defpackage;

import android.view.ViewTreeObserver;
public final class w05 extends yi9 {
    public final ViewTreeObserver d0;
    public final o05 e0;

    public w05(long j, String str, long j2, stb stbVar, ViewTreeObserver viewTreeObserver, o05 o05Var) {
        super(j, str, j2, stbVar);
        this.d0 = viewTreeObserver;
        this.e0 = o05Var;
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
