package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import java.util.Iterator;
import java.util.Stack;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class z09 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public z09(qqa qqaVar, pg9 pg9Var) {
        this.a = (byte) 22;
        this.b = qqaVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 23:
                rsa rsaVar = (rsa) this.b;
                AnimatorSet animatorSet = rsaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    rsaVar.h = null;
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                a19 a19Var = (a19) obj;
                if (!a19Var.F) {
                    a19Var.setVisibility(8);
                    return;
                }
                return;
            case 1:
                e49 e49Var = (e49) obj;
                if (animator.equals(e49Var.d)) {
                    e49Var.d = null;
                    return;
                }
                return;
            case 2:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                hz8 hz8Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                hz8Var.S = 1.0f;
                hz8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 3:
                ((k79) obj).b();
                return;
            case 4:
                ((qc9) obj).h.setVisibility(8);
                return;
            case 5:
                ((Runnable) obj).run();
                return;
            case 6:
                ((qd9) obj).y.c();
                return;
            case 7:
                dg9 dg9Var = (dg9) obj;
                View view = dg9Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (dg9Var.g1()) {
                    dg9Var.invalidate();
                    return;
                }
                return;
            case 8:
                super.onAnimationEnd(animator);
                ((zs9) obj).w = null;
                return;
            case 9:
                mx9 mx9Var = (mx9) obj;
                if (mx9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) mx9Var.getParent()).removeView(mx9Var);
                    return;
                }
                return;
            case 10:
                u3a u3aVar = (u3a) obj;
                if (u3aVar.s != null) {
                    u3aVar.j();
                    u3aVar.s.invalidate();
                    u3aVar.e.invalidate();
                    u3aVar.invalidate();
                    u3aVar.s = null;
                    return;
                }
                return;
            case 11:
                ((z3a) obj).d = false;
                return;
            case 12:
                ((j6a) obj).P0.setVisibility(8);
                return;
            case 13:
                ((w6a) obj).d.Z.k0 = 1.0f;
                return;
            case 14:
                SecretMediaViewer secretMediaViewer = ((w6a) obj).d;
                secretMediaViewer.Z.setVisibility(4);
                secretMediaViewer.Z.k0 = 1.0f;
                return;
            case 15:
                maa maaVar = ((b9a) obj).e;
                maaVar.T0.H = 0.0f;
                maaVar.T0 = null;
                maaVar.i0.invalidate();
                return;
            case 16:
                ap5.a();
                maa maaVar2 = (maa) obj;
                i9a i9aVar = maaVar2.i0;
                i9a i9aVar2 = maaVar2.i0;
                i9aVar.setLayerType(0, null);
                c9a c9aVar = maaVar2.g0;
                c9aVar.setLayerType(0, null);
                maaVar2.f0.setLayerType(0, null);
                maaVar2.c0.setLayerType(0, null);
                n82 n82Var = maaVar2.o0;
                if (n82Var != null) {
                    n82Var.setLayerType(0, null);
                }
                View view2 = maaVar2.n0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                c9aVar.a();
                maaVar2.e0.m(false);
                rv7.e().k(102, 512);
                maaVar2.Y1.e();
                bm.f3(new iv7(rv7.e(), (byte) 3));
                maaVar2.f();
                maaVar2.E(1.0f);
                for (int i2 = 0; i2 < i9aVar2.getChildCount(); i2++) {
                    View childAt = i9aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = maaVar2.e0.b.getChildCount();
                    x14 x14Var = maaVar2.e0;
                    if (i < childCount) {
                        View childAt2 = x14Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    } else {
                        x14Var.b.invalidate();
                        maaVar2.l0.invalidate();
                        i9aVar2.invalidate();
                        return;
                    }
                }
            case 17:
                ((fca) obj).N = null;
                return;
            case 18:
                pca pcaVar = (pca) obj;
                pcaVar.x = null;
                pcaVar.r = 1.0f;
                pcaVar.invalidate();
                return;
            case 19:
                cha chaVar = (cha) obj;
                if (animator == chaVar.h) {
                    chaVar.h = null;
                    return;
                }
                return;
            case 20:
                ((gna) obj).f = null;
                return;
            case 21:
                j09 j09Var = (j09) obj;
                if (j09Var.getParent() != null) {
                    ((ViewGroup) j09Var.getParent()).removeView(j09Var);
                    return;
                }
                return;
            case 22:
                qqa qqaVar = (qqa) obj;
                qo4 qo4Var = qqaVar.c;
                qo4Var.setAlpha(1.0f);
                pg9.w0(qo4Var);
                qqaVar.a.removeView(qo4Var);
                return;
            case 23:
                rsa rsaVar = (rsa) obj;
                AnimatorSet animatorSet = rsaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    rsaVar.h = null;
                    return;
                }
                return;
            case 24:
                tsa tsaVar = (tsa) obj;
                tsaVar.n.P0 = true;
                tsaVar.invalidate();
                return;
            case 25:
                mva mvaVar = (mva) obj;
                if (mvaVar.f == animator) {
                    mvaVar.f = null;
                    return;
                }
                return;
            case 26:
                cza czaVar = (cza) obj;
                Stack stack = czaVar.c;
                Iterator it = czaVar.h.iterator();
                while (it.hasNext()) {
                    yya yyaVar = (yya) it.next();
                    if (stack.size() < czaVar.d) {
                        stack.push(yyaVar);
                    }
                    it.remove();
                }
                Runnable runnable = czaVar.q;
                if (runnable != null) {
                    runnable.run();
                    czaVar.q = null;
                }
                czaVar.r = null;
                czaVar.invalidateSelf();
                return;
            case 27:
                k3b k3bVar = (k3b) obj;
                k3bVar.F = 1.0f;
                k3bVar.G = -1;
                j3b j3bVar = k3bVar.I;
                if (j3bVar != null && (z = j3bVar.l) && z) {
                    j3bVar.l = false;
                    j3bVar.b();
                }
                k3bVar.H = null;
                return;
            case 28:
                bj2 bj2Var = ((w8b) obj).c;
                bj2Var.setScaleX(1.0f);
                bj2Var.setScaleY(1.0f);
                return;
            default:
                ((sbb) obj).b0.setVisibility(8);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a19) obj).setVisibility(0);
                return;
            case 11:
                z3a z3aVar = (z3a) obj;
                z3aVar.d = true;
                if (z3aVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) z3aVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public z09(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
