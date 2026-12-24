package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.WindowManager;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class s extends AnimatorListenerAdapter {
    public final byte a;
    public final PhotoViewer b;

    public s(PhotoViewer photoViewer, int i) {
        this.b = photoViewer;
        this.a = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        int i;
        cu8 cu8Var;
        int i2;
        boolean z2;
        PhotoViewer photoViewer = this.b;
        byte b = photoViewer.w4;
        int i3 = 8;
        if (b == 1) {
            photoViewer.G1.a();
            d93 d93Var = photoViewer.G1.b;
            d93Var.d = null;
            d93Var.N = false;
            photoViewer.Y0.setVisibility(8);
            photoViewer.G1.setVisibility(8);
            CropAreaView cropAreaView = photoViewer.G1.b.a;
            cropAreaView.r0 = 0.0f;
            cropAreaView.s0 = 1.0f;
            cropAreaView.t0 = 0.0f;
            cropAreaView.u0 = 0.0f;
            cropAreaView.invalidate();
        } else if (b == 2) {
            try {
                photoViewer.i0.removeView(photoViewer.M1);
            } catch (Exception e) {
                tk4.g(e, true);
            }
            photoViewer.M1 = null;
        } else if (b == 3) {
            photoViewer.P1.i0(false);
            try {
                photoViewer.i0.removeView(photoViewer.P1.getView());
            } catch (Exception e2) {
                tk4.g(e2, true);
            }
            photoViewer.P1 = null;
        } else if (b == 4) {
            photoViewer.S1 = true;
            photoViewer.i0.invalidate();
            photoViewer.i0.post(new bj8(this, photoViewer.R1, (byte) 14));
            photoViewer.R1 = null;
            photoViewer.x5.m(false, true);
            photoViewer.y5.m(false, true);
        } else if (b == 5) {
            photoViewer.s5.setVisibility(8);
            ju8 ju8Var = photoViewer.s5;
            ju8Var.d = null;
            ju8Var.a.u(false, null, 0L, 0.0f);
        }
        photoViewer.r6 = null;
        byte b2 = photoViewer.w4;
        photoViewer.w4 = this.a;
        sa6 sa6Var = photoViewer.d0().P;
        if (photoViewer.w4 != 0) {
            z = true;
        } else {
            z = false;
        }
        sa6Var.b(z);
        sa6 sa6Var2 = photoViewer.O1;
        if (sa6Var2 != null) {
            if (photoViewer.w4 != 3) {
                z2 = true;
            } else {
                z2 = false;
            }
            sa6Var2.b(z2);
        }
        if (photoViewer.w4 != 3) {
            photoViewer.b6 = 0.0f;
        }
        if (photoViewer.g2 == 1) {
            photoViewer.G1.setVisibility(0);
        }
        if (photoViewer.g2 == 11 && (b2 == 3 || b2 == 2 || b2 == 1 || b2 == 4)) {
            photoViewer.e6 = photoViewer.j6;
            photoViewer.f6 = photoViewer.k6;
            photoViewer.g6 = photoViewer.l6;
            photoViewer.h6 = photoViewer.m6;
        } else {
            float A1 = photoViewer.A1(false);
            photoViewer.g6 = A1;
            photoViewer.c6 = A1;
            photoViewer.J2(A1);
            photoViewer.e6 = 0.0f;
            photoViewer.f6 = 0.0f;
        }
        photoViewer.q6 = -1;
        photoViewer.i0.invalidate();
        a0 a0Var = photoViewer.l7;
        if (a0Var != null) {
            PhotoViewer photoViewer2 = a0Var.d;
            photoViewer2.d = a0Var.c;
            WindowManager.LayoutParams layoutParams = photoViewer2.h0;
            layoutParams.flags = -2147286784;
            layoutParams.softInputMode = 272;
            photoViewer2.k0.setFocusable(false);
            photoViewer2.i0.setFocusable(false);
            photoViewer2.P0.setAlpha(255);
            photoViewer2.i0.setAlpha(1.0f);
            PhotoViewer photoViewer3 = a0Var.d;
            ArrayList arrayList = a0Var.b;
            int i4 = a0Var.a;
            photoViewer3.e1(null, null, null, null, arrayList, null, null, i4, a0Var.c.M((fi7) arrayList.get(i4), null, a0Var.a, true, false));
            photoViewer.l7 = null;
            pt8 pt8Var = new pt8();
            pt8Var.c = false;
            photoViewer.v2(false, false, pt8Var);
            photoViewer.v2(true, true, pt8Var);
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList2 = new ArrayList();
        ir0 ir0Var = photoViewer.T0;
        Property property = View.TRANSLATION_Y;
        arrayList2.add(ObjectAnimator.ofFloat(ir0Var, property, 0.0f));
        ir0 ir0Var2 = photoViewer.T0;
        Property property2 = View.ALPHA;
        arrayList2.add(ObjectAnimator.ofFloat(ir0Var2, property2, 1.0f));
        bnb bnbVar = photoViewer.r5;
        if (bnbVar != null) {
            arrayList2.add(ObjectAnimator.ofFloat(bnbVar, property2, 1.0f));
        }
        os8 os8Var = photoViewer.u5;
        if (os8Var != null) {
            arrayList2.add(ObjectAnimator.ofFloat(os8Var, property2, 1.0f));
        }
        arrayList2.add(ObjectAnimator.ofFloat(photoViewer.W0, property, 0.0f));
        if (photoViewer.g2 != 1) {
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.J, property, 0.0f));
        }
        if (photoViewer.m2) {
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.U1, property, 0.0f));
        }
        int i5 = photoViewer.g2;
        if (i5 != 0 && i5 != 4) {
            if (i5 == 1) {
                arrayList2.add(ObjectAnimator.ofFloat(photoViewer.G1, property2, 1.0f));
            }
        } else {
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.R0, property2, 1.0f));
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.S0, property2, 1.0f));
        }
        if (photoViewer.i1.getTag() != null) {
            e7 e7Var = photoViewer.i1;
            if (photoViewer.h2) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            e7Var.setVisibility(i2);
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.i1, property2, 1.0f));
        }
        if (photoViewer.j1.getTag() != null) {
            bn6 bn6Var = photoViewer.j1;
            if (!photoViewer.h2 && photoViewer.L4 && ((cu8Var = photoViewer.d) == null || cu8Var.O())) {
                i = 0;
            } else {
                i = 8;
            }
            bn6Var.setVisibility(i);
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.j1, property2, 1.0f));
        }
        if (photoViewer.k1.getTag() != null) {
            ks8 ks8Var = photoViewer.k1;
            if (!photoViewer.h2) {
                i3 = 0;
            }
            ks8Var.setVisibility(i3);
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.k1, property2, 1.0f));
        }
        View view = photoViewer.n0;
        if (view != null) {
            view.setVisibility(0);
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.n0, property2, 1.0f));
        }
        animatorSet.playTogether(arrayList2);
        animatorSet.setDuration(200L);
        animatorSet.addListener(new r(this, b2));
        animatorSet.start();
    }
}
