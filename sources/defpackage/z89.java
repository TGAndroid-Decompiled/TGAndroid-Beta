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
public final class z89 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public z89(bka bkaVar, ia9 ia9Var) {
        this.a = (byte) 15;
        this.b = bkaVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 16:
                bma bmaVar = (bma) this.b;
                AnimatorSet animatorSet = bmaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    bmaVar.h = null;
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
                u99 u99Var = (u99) obj;
                View view = u99Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (u99Var.e1()) {
                    u99Var.invalidate();
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                ((wm9) obj).w = null;
                return;
            case 2:
                ir9 ir9Var = (ir9) obj;
                if (ir9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ir9Var.getParent()).removeView(ir9Var);
                    return;
                }
                return;
            case 3:
                px9 px9Var = (px9) obj;
                if (px9Var.s != null) {
                    px9Var.j();
                    px9Var.s.invalidate();
                    px9Var.e.invalidate();
                    px9Var.invalidate();
                    px9Var.s = null;
                    return;
                }
                return;
            case 4:
                ((ux9) obj).d = false;
                return;
            case 5:
                ((h0a) obj).P0.setVisibility(8);
                return;
            case 6:
                ((t0a) obj).d.Z.k0 = 1.0f;
                return;
            case 7:
                SecretMediaViewer secretMediaViewer = ((t0a) obj).d;
                secretMediaViewer.Z.setVisibility(4);
                secretMediaViewer.Z.k0 = 1.0f;
                return;
            case 8:
                g4a g4aVar = ((w2a) obj).e;
                g4aVar.T0.H = 0.0f;
                g4aVar.T0 = null;
                g4aVar.i0.invalidate();
                return;
            case 9:
                lk5.a();
                g4a g4aVar2 = (g4a) obj;
                d3a d3aVar = g4aVar2.i0;
                d3a d3aVar2 = g4aVar2.i0;
                d3aVar.setLayerType(0, null);
                x2a x2aVar = g4aVar2.g0;
                x2aVar.setLayerType(0, null);
                g4aVar2.f0.setLayerType(0, null);
                g4aVar2.c0.setLayerType(0, null);
                w72 w72Var = g4aVar2.o0;
                if (w72Var != null) {
                    w72Var.setLayerType(0, null);
                }
                View view2 = g4aVar2.n0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                x2aVar.a();
                g4aVar2.e0.m(false);
                op7.e().k(100, 512);
                g4aVar2.Y1.e();
                hm.c3(new fp7(op7.e(), (byte) 3));
                g4aVar2.f();
                g4aVar2.E(1.0f);
                for (int i2 = 0; i2 < d3aVar2.getChildCount(); i2++) {
                    View childAt = d3aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = g4aVar2.e0.b.getChildCount();
                    c04 c04Var = g4aVar2.e0;
                    if (i < childCount) {
                        View childAt2 = c04Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    } else {
                        c04Var.b.invalidate();
                        g4aVar2.l0.invalidate();
                        d3aVar2.invalidate();
                        return;
                    }
                }
            case 10:
                ((z5a) obj).N = null;
                return;
            case 11:
                j6a j6aVar = (j6a) obj;
                j6aVar.x = null;
                j6aVar.r = 1.0f;
                j6aVar.invalidate();
                return;
            case 12:
                vaa vaaVar = (vaa) obj;
                if (animator == vaaVar.h) {
                    vaaVar.h = null;
                    return;
                }
                return;
            case 13:
                ((rga) obj).f = null;
                return;
            case 14:
                xt8 xt8Var = (xt8) obj;
                if (xt8Var.getParent() != null) {
                    ((ViewGroup) xt8Var.getParent()).removeView(xt8Var);
                    return;
                }
                return;
            case 15:
                bka bkaVar = (bka) obj;
                xl4 xl4Var = bkaVar.c;
                xl4Var.setAlpha(1.0f);
                ia9.w0(xl4Var);
                bkaVar.a.removeView(xl4Var);
                return;
            case 16:
                bma bmaVar = (bma) obj;
                AnimatorSet animatorSet = bmaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    bmaVar.h = null;
                    return;
                }
                return;
            case 17:
                dma dmaVar = (dma) obj;
                dmaVar.n.P0 = true;
                dmaVar.invalidate();
                return;
            case 18:
                qoa qoaVar = (qoa) obj;
                if (qoaVar.f == animator) {
                    qoaVar.f = null;
                    return;
                }
                return;
            case 19:
                isa isaVar = (isa) obj;
                Stack stack = isaVar.c;
                Iterator it = isaVar.h.iterator();
                while (it.hasNext()) {
                    esa esaVar = (esa) it.next();
                    if (stack.size() < isaVar.d) {
                        stack.push(esaVar);
                    }
                    it.remove();
                }
                Runnable runnable = isaVar.q;
                if (runnable != null) {
                    runnable.run();
                    isaVar.q = null;
                }
                isaVar.r = null;
                isaVar.invalidateSelf();
                return;
            case 20:
                lwa lwaVar = (lwa) obj;
                lwaVar.F = 1.0f;
                lwaVar.G = -1;
                kwa kwaVar = lwaVar.I;
                if (kwaVar != null && (z = kwaVar.l) && z) {
                    kwaVar.l = false;
                    kwaVar.b();
                }
                lwaVar.H = null;
                return;
            case 21:
                yh2 yh2Var = ((w1b) obj).c;
                yh2Var.setScaleX(1.0f);
                yh2Var.setScaleY(1.0f);
                return;
            case 22:
                ((q4b) obj).b0.setVisibility(8);
                return;
            case 23:
                p5b p5bVar = (p5b) obj;
                p5b.B1(p5bVar, ((Float) p5bVar.x3.getAnimatedValue()).floatValue());
                p5bVar.x3 = null;
                return;
            case 24:
                p7b p7bVar = (p7b) obj;
                p7bVar.w1.setVisibility(8);
                p7bVar.z1.setImageDrawable(null);
                return;
            case 25:
                int i3 = 0;
                while (true) {
                    c55[] c55VarArr = (c55[]) obj;
                    if (i3 < c55VarArr.length) {
                        c55 c55Var = c55VarArr[i3];
                        if (c55Var != null) {
                            c55Var.c = false;
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
            case 26:
                super.onAnimationEnd(animator);
                ((y7b) obj).I = null;
                return;
            case 27:
            default:
                super.onAnimationEnd(animator);
                return;
            case 28:
                dab dabVar = (dab) obj;
                dabVar.J = false;
                dabVar.I = 0.0f;
                dabVar.invalidate();
                dabVar.requestLayout();
                dabVar.L.requestLayout();
                return;
            case 29:
                ((rcb) obj).O = false;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ux9 ux9Var = (ux9) obj;
                ux9Var.d = true;
                if (ux9Var.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) ux9Var.getParent()).requestDisallowInterceptTouchEvent(false);
                    return;
                }
                return;
            case 27:
                super.onAnimationStart(animator);
                d9b d9bVar = (d9b) obj;
                q49 q49Var = ((c9b) d9bVar.a.get(d9bVar.d)).c;
                q49Var.M = 2;
                q49Var.start();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public z89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
