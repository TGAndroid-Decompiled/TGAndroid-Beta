package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class yf8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final bh8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public yf8(PhotoViewer photoViewer, View view, bh8 bh8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = bh8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.m9;
        View view = this.b;
        bh8 bh8Var = this.c;
        view.setOutlineProvider(bh8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.A3.setOutlineProvider(bh8Var);
        photoViewer.A3.setClipToOutline(true);
        fi8 fi8Var = photoViewer.I2;
        if (fi8Var != null) {
            fi8Var.setOutlineProvider(bh8Var);
            photoViewer.I2.setClipToOutline(true);
        }
        photoViewer.A3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        fi8 fi8Var2 = photoViewer.I2;
        if (fi8Var2 != null) {
            fi8Var2.setTranslationY(f);
        }
        photoViewer.a6 = 0.0f;
        photoViewer.i0.invalidate();
        this.f.start();
    }
}
