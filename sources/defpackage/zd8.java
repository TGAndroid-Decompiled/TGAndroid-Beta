package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class zd8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final cf8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public zd8(PhotoViewer photoViewer, View view, cf8 cf8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = cf8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.e9;
        View view = this.b;
        cf8 cf8Var = this.c;
        view.setOutlineProvider(cf8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.x3.setOutlineProvider(cf8Var);
        photoViewer.x3.setClipToOutline(true);
        hg8 hg8Var = photoViewer.F2;
        if (hg8Var != null) {
            hg8Var.setOutlineProvider(cf8Var);
            photoViewer.F2.setClipToOutline(true);
        }
        photoViewer.x3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        hg8 hg8Var2 = photoViewer.F2;
        if (hg8Var2 != null) {
            hg8Var2.setTranslationY(f);
        }
        photoViewer.X5 = 0.0f;
        photoViewer.f0.invalidate();
        this.f.start();
    }
}
