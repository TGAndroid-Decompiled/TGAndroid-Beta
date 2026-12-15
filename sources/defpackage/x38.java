package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.t;
import org.telegram.ui.u;
public final class x38 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public x38(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                ((PhotoViewer) ((w88) obj).c).B2 = null;
                return;
            case 22:
                ((mr8) obj).m1 = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        boolean z2;
        boolean z3;
        float f = 0.0f;
        boolean z4 = false;
        switch (this.a) {
            case 0:
                z38 z38Var = (z38) this.b;
                if (animator == z38Var.r) {
                    z38Var.f = z38Var.h;
                    z38Var.h = -1;
                    z38Var.r = null;
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                m58 m58Var = (m58) this.b;
                ImageView imageView = m58Var.c;
                m58Var.c = m58Var.d;
                m58Var.d = imageView;
                imageView.bringToFront();
                m58Var.d.setVisibility(8);
                m58Var.h = null;
                return;
            case 2:
                q78 q78Var = (q78) this.b;
                q78Var.T = null;
                q78Var.r.setText("");
                l78 l78Var = q78Var.s;
                int i = l78.n;
                l78Var.b(false);
                q78Var.setVisibility(8);
                q78Var.b0 = 0.0f;
                q78Var.h(0.0f);
                q78Var.setAlpha(0.0f);
                q78Var.j();
                return;
            case 3:
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            case 4:
                l78 l78Var2 = (l78) ((pg0) this.b).c;
                AnimatorSet animatorSet2 = (AnimatorSet) l78Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    l78Var2.e = null;
                    return;
                }
                return;
            case 5:
                uc8 uc8Var = (uc8) this.b;
                si1 si1Var = uc8Var.Y;
                if (si1Var != null) {
                    if (si1Var.getParent() != null) {
                        ((ViewGroup) uc8Var.Y.getParent()).removeView(uc8Var.Y);
                    }
                    uc8Var.Y = null;
                }
                uc8Var.a0 = null;
                super.onAnimationEnd(animator);
                return;
            case 6:
                ud8 ud8Var = (ud8) this.b;
                bf8 bf8Var = ud8Var.Z7;
                bf8Var.invalidate();
                ud8Var.setAnimatedTop(0);
                bf8Var.w2 = true;
                View view = ud8Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    ud8Var.v2.setTranslationY(((1.0f - ud8Var.getTopViewEnterProgress()) * ud8Var.v2.getLayoutParams().height) + ud8Var.I2);
                }
                bf8Var.F1 = null;
                return;
            case 7:
                TextView[] textViewArr = ((ye8) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                return;
            case 8:
                qg8 qg8Var = (qg8) this.b;
                if (animator.equals(qg8Var.n)) {
                    qg8Var.n = null;
                    return;
                }
                return;
            case 9:
                zg8 zg8Var = (zg8) ((dd7) this.b).b;
                if (animator.equals(zg8Var.d)) {
                    zg8Var.d = null;
                    return;
                }
                return;
            case 10:
                bm.g3(((zg8) this.b).e, 1000L);
                return;
            case 11:
                ci8 ci8Var = (ci8) this.b;
                ei8 ei8Var = ci8Var.e0;
                ei8Var.r = null;
                boolean z5 = ei8Var.x;
                di8[] di8VarArr = ei8Var.n;
                if (z5) {
                    di8VarArr[1].setVisibility(8);
                } else {
                    di8 di8Var = di8VarArr[0];
                    di8VarArr[0] = di8VarArr[1];
                    di8VarArr[1] = di8Var;
                    di8Var.setVisibility(8);
                    if (ei8Var.n[0].e == ei8Var.h.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ei8Var.e = z;
                    ei8Var.h.j(1.0f, ei8Var.n[0].e);
                }
                ei8Var.s = false;
                ci8Var.W = false;
                ci8Var.V = false;
                ei8.m0(ei8Var).setEnabled(true);
                ei8Var.h.setEnabled(true);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) ((w88) this.b).c;
                if (photoViewer.B2 != null) {
                    e38 e38Var = new e38(this, (byte) 27);
                    photoViewer.I2 = e38Var;
                    bm.g3(e38Var, 860L);
                    return;
                }
                return;
            case 13:
                t tVar = (t) this.b;
                PhotoViewer photoViewer2 = tVar.b;
                w63 w63Var = photoViewer2.D1.b;
                w63Var.q();
                CropAreaView cropAreaView = w63Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.D1.b.K = true;
                photoViewer2.o6 = null;
                photoViewer2.t4 = tVar.a;
                b46 b46Var = photoViewer2.d0().M;
                if (photoViewer2.t4 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                b46Var.b(z2);
                b46 b46Var2 = photoViewer2.L1;
                if (b46Var2 != null) {
                    if (photoViewer2.t4 != 3) {
                        z4 = true;
                    }
                    b46Var2.b(z4);
                }
                if (photoViewer2.t4 != 3) {
                    photoViewer2.Y5 = 0.0f;
                }
                photoViewer2.n6 = -1;
                photoViewer2.d6 = 1.0f;
                photoViewer2.Z5 = 1.0f;
                photoViewer2.b6 = 0.0f;
                photoViewer2.c6 = 0.0f;
                photoViewer2.I2(1.0f);
                photoViewer2.u2 = true;
                photoViewer2.f0.invalidate();
                return;
            case 14:
                u uVar = (u) this.b;
                PhotoViewer photoViewer3 = uVar.b;
                photoViewer3.J1.j0.setVisibility(0);
                photoViewer3.o6 = null;
                photoViewer3.t4 = uVar.a;
                b46 b46Var3 = photoViewer3.d0().M;
                if (photoViewer3.t4 != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                b46Var3.b(z3);
                b46 b46Var4 = photoViewer3.L1;
                if (b46Var4 != null) {
                    if (photoViewer3.t4 != 3) {
                        z4 = true;
                    }
                    b46Var4.b(z4);
                }
                if (photoViewer3.t4 != 3) {
                    photoViewer3.Y5 = 0.0f;
                }
                photoViewer3.n6 = -1;
                photoViewer3.d6 = 1.0f;
                photoViewer3.Z5 = 1.0f;
                photoViewer3.b6 = 0.0f;
                photoViewer3.c6 = 0.0f;
                photoViewer3.I2(1.0f);
                photoViewer3.u2 = true;
                photoViewer3.f0.invalidate();
                return;
            case 15:
                ((PhotoViewer) ((wk8) this.b).q0).y3[0].setTag(null);
                return;
            case 16:
                ((xk8) this.b).d.U1.k0 = 1.0f;
                return;
            case 17:
                PhotoViewer photoViewer4 = ((xk8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                return;
            case 18:
                bm.f3(new e38(this, (byte) 29));
                return;
            case 19:
                PhotoViewer photoViewer5 = ((sk8) this.b).c;
                if (animator.equals(photoViewer5.b8)) {
                    photoViewer5.b8 = null;
                    return;
                }
                return;
            case 20:
                tl8 tl8Var = (tl8) this.b;
                if (tl8Var.e == animator) {
                    tl8Var.c[1].setVisibility(8);
                    tl8Var.e = null;
                    return;
                }
                return;
            case 21:
                um8 um8Var = (um8) this.b;
                if (um8Var.C != null) {
                    um8Var.C = null;
                    um8Var.c();
                    return;
                }
                return;
            case 22:
                return;
            case 23:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
                Runnable runnable = popupNotificationActivity.Z;
                if (runnable != null) {
                    runnable.run();
                    popupNotificationActivity.Z = null;
                    return;
                }
                return;
            case 24:
                xr8 xr8Var = (xr8) this.b;
                xr8Var.f = false;
                xr8Var.G = null;
                return;
            case 25:
                ft8 ft8Var = (ft8) this.b;
                if (ft8Var.r) {
                    f = 1.0f;
                }
                ft8Var.s = f;
                ft8Var.e();
                return;
            case 26:
                super.onAnimationEnd(animator);
                ((av8) this.b).x = null;
                return;
            case 27:
                super.onAnimationEnd(animator);
                rw8 rw8Var = (rw8) this.b;
                if (rw8Var.getParent() != null) {
                    ((ViewGroup) rw8Var.getParent()).removeView(rw8Var);
                    return;
                }
                return;
            case 28:
                iuc iucVar = (iuc) this.b;
                if (!iucVar.a) {
                    iucVar.W.w.T = true;
                    iucVar.W.w.invalidate();
                    return;
                }
                return;
            default:
                ((iz8) this.b).b.m6 = null;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 13:
                PhotoViewer photoViewer = ((t) this.b).b;
                photoViewer.V0.setVisibility(0);
                photoViewer.D1.setVisibility(0);
                return;
            case 14:
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
