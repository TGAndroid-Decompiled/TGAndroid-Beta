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
public final class yg8 extends AnimatorListenerAdapter {
    public final byte a;
    public final PhotoViewer b;

    public yg8(PhotoViewer photoViewer, byte b) {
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
                jd8 jd8Var = photoViewer.D1;
                if (jd8Var != null) {
                    boolean j = jd8Var.b.j();
                    ImageView imageView = photoViewer.b1;
                    if (j) {
                        uub.s(imageView, wtb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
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
                jh8 jh8Var = photoViewer.M1;
                jh8Var.o1.setTypeface(zb8.e(jh8Var.J1).j);
                jh8Var.T0.setVisibility(0);
                jh8Var.Q0.setVisibility(0);
                jh8Var.R0.setVisibility(0);
                o28 o28Var = photoViewer.x4;
                o28Var.f = true;
                int childCount = o28Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    o28Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.o6 = null;
                photoViewer.t4 = (byte) 3;
                m16 m16Var = photoViewer.d0().M;
                if (photoViewer.t4 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                m16Var.b(z);
                m16 m16Var2 = photoViewer.L1;
                if (m16Var2 != null) {
                    if (photoViewer.t4 != 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    m16Var2.b(z2);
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
                gi8 gi8Var = photoViewer.d;
                if (gi8Var == null || !gi8Var.P()) {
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
                ol.d3(new u58(this, (byte) 21));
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
                        c78 c78Var = new c78(this, runnable, (byte) 18);
                        bw1Var.z6(c78Var);
                        ol.e3(c78Var, 1000L);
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
