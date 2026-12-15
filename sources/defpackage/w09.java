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
public final class w09 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public w09(nqa nqaVar, mg9 mg9Var) {
        this.a = (byte) 22;
        this.b = nqaVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 23:
                osa osaVar = (osa) this.b;
                AnimatorSet animatorSet = osaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    osaVar.h = null;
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
                x09 x09Var = (x09) obj;
                if (!x09Var.F) {
                    x09Var.setVisibility(8);
                    return;
                }
                return;
            case 1:
                b49 b49Var = (b49) obj;
                if (animator.equals(b49Var.d)) {
                    b49Var.d = null;
                    return;
                }
                return;
            case 2:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                dz8 dz8Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                dz8Var.S = 1.0f;
                dz8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 3:
                ((h79) obj).b();
                return;
            case 4:
                ((nc9) obj).h.setVisibility(8);
                return;
            case 5:
                ((Runnable) obj).run();
                return;
            case 6:
                ((nd9) obj).y.c();
                return;
            case 7:
                ag9 ag9Var = (ag9) obj;
                View view = ag9Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (ag9Var.g1()) {
                    ag9Var.invalidate();
                    return;
                }
                return;
            case 8:
                super.onAnimationEnd(animator);
                ((ws9) obj).w = null;
                return;
            case 9:
                jx9 jx9Var = (jx9) obj;
                if (jx9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) jx9Var.getParent()).removeView(jx9Var);
                    return;
                }
                return;
            case 10:
                r3a r3aVar = (r3a) obj;
                if (r3aVar.s != null) {
                    r3aVar.j();
                    r3aVar.s.invalidate();
                    r3aVar.e.invalidate();
                    r3aVar.invalidate();
                    r3aVar.s = null;
                    return;
                }
                return;
            case 11:
                ((w3a) obj).d = false;
                return;
            case 12:
                ((g6a) obj).P0.setVisibility(8);
                return;
            case 13:
                ((t6a) obj).d.Z.k0 = 1.0f;
                return;
            case 14:
                SecretMediaViewer secretMediaViewer = ((t6a) obj).d;
                secretMediaViewer.Z.setVisibility(4);
                secretMediaViewer.Z.k0 = 1.0f;
                return;
            case 15:
                jaa jaaVar = ((y8a) obj).e;
                jaaVar.T0.H = 0.0f;
                jaaVar.T0 = null;
                jaaVar.i0.invalidate();
                return;
            case 16:
                yo5.a();
                jaa jaaVar2 = (jaa) obj;
                f9a f9aVar = jaaVar2.i0;
                f9a f9aVar2 = jaaVar2.i0;
                f9aVar.setLayerType(0, null);
                z8a z8aVar = jaaVar2.g0;
                z8aVar.setLayerType(0, null);
                jaaVar2.f0.setLayerType(0, null);
                jaaVar2.c0.setLayerType(0, null);
                n82 n82Var = jaaVar2.o0;
                if (n82Var != null) {
                    n82Var.setLayerType(0, null);
                }
                View view2 = jaaVar2.n0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                z8aVar.a();
                jaaVar2.e0.m(false);
                ov7.e().k(102, 512);
                jaaVar2.Y1.e();
                bm.f3(new fv7(ov7.e(), (byte) 3));
                jaaVar2.f();
                jaaVar2.E(1.0f);
                for (int i2 = 0; i2 < f9aVar2.getChildCount(); i2++) {
                    View childAt = f9aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = jaaVar2.e0.b.getChildCount();
                    v14 v14Var = jaaVar2.e0;
                    if (i < childCount) {
                        View childAt2 = v14Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    } else {
                        v14Var.b.invalidate();
                        jaaVar2.l0.invalidate();
                        f9aVar2.invalidate();
                        return;
                    }
                }
            case 17:
                ((cca) obj).N = null;
                return;
            case 18:
                mca mcaVar = (mca) obj;
                mcaVar.x = null;
                mcaVar.r = 1.0f;
                mcaVar.invalidate();
                return;
            case 19:
                zga zgaVar = (zga) obj;
                if (animator == zgaVar.h) {
                    zgaVar.h = null;
                    return;
                }
                return;
            case 20:
                ((dna) obj).f = null;
                return;
            case 21:
                e09 e09Var = (e09) obj;
                if (e09Var.getParent() != null) {
                    ((ViewGroup) e09Var.getParent()).removeView(e09Var);
                    return;
                }
                return;
            case 22:
                nqa nqaVar = (nqa) obj;
                oo4 oo4Var = nqaVar.c;
                oo4Var.setAlpha(1.0f);
                mg9.w0(oo4Var);
                nqaVar.a.removeView(oo4Var);
                return;
            case 23:
                osa osaVar = (osa) obj;
                AnimatorSet animatorSet = osaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    osaVar.h = null;
                    return;
                }
                return;
            case 24:
                qsa qsaVar = (qsa) obj;
                qsaVar.n.P0 = true;
                qsaVar.invalidate();
                return;
            case 25:
                jva jvaVar = (jva) obj;
                if (jvaVar.f == animator) {
                    jvaVar.f = null;
                    return;
                }
                return;
            case 26:
                zya zyaVar = (zya) obj;
                Stack stack = zyaVar.c;
                Iterator it = zyaVar.h.iterator();
                while (it.hasNext()) {
                    vya vyaVar = (vya) it.next();
                    if (stack.size() < zyaVar.d) {
                        stack.push(vyaVar);
                    }
                    it.remove();
                }
                Runnable runnable = zyaVar.q;
                if (runnable != null) {
                    runnable.run();
                    zyaVar.q = null;
                }
                zyaVar.r = null;
                zyaVar.invalidateSelf();
                return;
            case 27:
                h3b h3bVar = (h3b) obj;
                h3bVar.F = 1.0f;
                h3bVar.G = -1;
                g3b g3bVar = h3bVar.I;
                if (g3bVar != null && (z = g3bVar.l) && z) {
                    g3bVar.l = false;
                    g3bVar.b();
                }
                h3bVar.H = null;
                return;
            case 28:
                bj2 bj2Var = ((t8b) obj).c;
                bj2Var.setScaleX(1.0f);
                bj2Var.setScaleY(1.0f);
                return;
            default:
                ((pbb) obj).b0.setVisibility(8);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((x09) obj).setVisibility(0);
                return;
            case 11:
                w3a w3aVar = (w3a) obj;
                w3aVar.d = true;
                if (w3aVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) w3aVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public w09(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
