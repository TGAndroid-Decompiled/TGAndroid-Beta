package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class zg8 extends AnimatorListenerAdapter {
    public final byte a;
    public final PhotoViewer b;

    public zg8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        boolean z2;
        w22 w22Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.o6 = null;
                kd8 kd8Var = photoViewer.D1;
                if (kd8Var != null) {
                    boolean j = kd8Var.b.j();
                    ImageView imageView = photoViewer.b1;
                    if (j) {
                        vub.s(imageView, xtb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                    photoViewer.f6 = 0.0f;
                    photoViewer.f0.invalidate();
                    return;
                }
                return;
            case 1:
                photoViewer.t3 = null;
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.q2();
                return;
            case 3:
                photoViewer.M1.q0(false);
                kh8 kh8Var = photoViewer.M1;
                kh8Var.o1.setTypeface(ac8.e(kh8Var.J1).j);
                kh8Var.T0.setVisibility(0);
                kh8Var.Q0.setVisibility(0);
                kh8Var.R0.setVisibility(0);
                p28 p28Var = photoViewer.x4;
                p28Var.f = true;
                int childCount = p28Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    p28Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.o6 = null;
                photoViewer.t4 = (byte) 3;
                n16 n16Var = photoViewer.d0().M;
                if (photoViewer.t4 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                n16Var.b(z);
                n16 n16Var2 = photoViewer.L1;
                if (n16Var2 != null) {
                    if (photoViewer.t4 != 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    n16Var2.b(z2);
                }
                photoViewer.n6 = -1;
                float z1 = photoViewer.z1(false);
                photoViewer.Z5 = z1;
                photoViewer.d6 = z1;
                photoViewer.b6 = 0.0f;
                photoViewer.c6 = 0.0f;
                photoViewer.I2(z1);
                photoViewer.u2 = true;
                photoViewer.f0.invalidate();
                hi8 hi8Var = photoViewer.d;
                if (hi8Var == null || !hi8Var.P()) {
                    photoViewer.W0();
                    return;
                }
                return;
            case 4:
                AnimatorSet animatorSet = photoViewer.C1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    photoViewer.p1.setVisibility(8);
                    photoViewer.C1 = null;
                    return;
                }
                return;
            case 5:
                ol.d3(new v58(this, (byte) 21));
                return;
            case 6:
                photoViewer.l6 = 1.0f;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    bw1 bw1Var = photoViewer.k4;
                    if (bw1Var == null && (w22Var = photoViewer.b2) != null) {
                        e eVar = w22Var.k1;
                        if (eVar instanceof bw1) {
                            bw1Var = (bw1) eVar;
                        }
                    }
                    if (bw1Var != null) {
                        d78 d78Var = new d78(this, runnable, (byte) 18);
                        bw1Var.z6(d78Var);
                        ol.e3(d78Var, 1000L);
                        return;
                    }
                    runnable.run();
                    photoViewer.o4 = null;
                    return;
                }
                return;
            case 7:
                photoViewer.o6 = null;
                photoViewer.f0.invalidate();
                return;
            case 8:
                photoViewer.y3[0].setTag(null);
                return;
            default:
                photoViewer.y3[0].setTag(null);
                return;
        }
    }
}
