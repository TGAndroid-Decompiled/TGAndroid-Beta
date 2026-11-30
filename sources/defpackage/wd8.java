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
public final class wd8 extends AnimatorListenerAdapter {
    public final byte a;
    public final PhotoViewer b;

    public wd8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        boolean z2;
        s12 s12Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.o6 = null;
                ia8 ia8Var = photoViewer.D1;
                if (ia8Var != null) {
                    boolean j = ia8Var.b.j();
                    ImageView imageView = photoViewer.b1;
                    if (j) {
                        nrb.s(imageView, pqb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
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
                Drawable[] drawableArr = PhotoViewer.d9;
                photoViewer.q2();
                return;
            case 3:
                photoViewer.M1.o0(false);
                he8 he8Var = photoViewer.M1;
                he8Var.e1.setTypeface(y88.e(he8Var.z1).j);
                he8Var.J0.setVisibility(0);
                he8Var.G0.setVisibility(0);
                he8Var.H0.setVisibility(0);
                nz7 nz7Var = photoViewer.x4;
                nz7Var.f = true;
                int childCount = nz7Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    nz7Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.o6 = null;
                photoViewer.t4 = (byte) 3;
                sy5 sy5Var = photoViewer.c0().M;
                if (photoViewer.t4 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                sy5Var.b(z);
                sy5 sy5Var2 = photoViewer.L1;
                if (sy5Var2 != null) {
                    if (photoViewer.t4 != 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sy5Var2.b(z2);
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
                ef8 ef8Var = photoViewer.d;
                if (ef8Var == null || !ef8Var.P()) {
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
                gl.d3(new h58(this, (byte) 17));
                return;
            case 6:
                photoViewer.l6 = 1.0f;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    cv1 cv1Var = photoViewer.k4;
                    if (cv1Var == null && (s12Var = photoViewer.b2) != null) {
                        e eVar = s12Var.Z1;
                        if (eVar instanceof cv1) {
                            cv1Var = (cv1) eVar;
                        }
                    }
                    if (cv1Var != null) {
                        cv1Var.y6(runnable);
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
