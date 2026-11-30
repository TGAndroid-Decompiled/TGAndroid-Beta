package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import org.telegram.ui.SecretMediaViewer;
public final class zq9 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public zq9(uja ujaVar, y99 y99Var) {
        this.a = (byte) 13;
        this.b = ujaVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 14:
                tla tlaVar = (tla) this.b;
                AnimatorSet animatorSet = tlaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    tlaVar.h = null;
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
                ar9 ar9Var = (ar9) obj;
                if (ar9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ar9Var.getParent()).removeView(ar9Var);
                    return;
                }
                return;
            case 1:
                hx9 hx9Var = (hx9) obj;
                if (hx9Var.s != null) {
                    hx9Var.j();
                    hx9Var.s.invalidate();
                    hx9Var.e.invalidate();
                    hx9Var.invalidate();
                    hx9Var.s = null;
                    return;
                }
                return;
            case 2:
                ((mx9) obj).d = false;
                return;
            case 3:
                ((zz9) obj).P0.setVisibility(8);
                return;
            case 4:
                ((l0a) obj).d.Z.k0 = 1.0f;
                return;
            case 5:
                SecretMediaViewer secretMediaViewer = ((l0a) obj).d;
                secretMediaViewer.Z.setVisibility(4);
                secretMediaViewer.Z.k0 = 1.0f;
                return;
            case 6:
                y3a y3aVar = ((o2a) obj).e;
                y3aVar.T0.H = 0.0f;
                y3aVar.T0 = null;
                y3aVar.i0.invalidate();
                return;
            case 7:
                qj5.a();
                y3a y3aVar2 = (y3a) obj;
                v2a v2aVar = y3aVar2.i0;
                v2a v2aVar2 = y3aVar2.i0;
                v2aVar.setLayerType(0, null);
                p2a p2aVar = y3aVar2.g0;
                p2aVar.setLayerType(0, null);
                y3aVar2.f0.setLayerType(0, null);
                y3aVar2.c0.setLayerType(0, null);
                z62 z62Var = y3aVar2.o0;
                if (z62Var != null) {
                    z62Var.setLayerType(0, null);
                }
                View view = y3aVar2.n0;
                if (view != null) {
                    view.setLayerType(0, null);
                }
                p2aVar.a();
                y3aVar2.e0.m(false);
                ep7.e().k(100, 512);
                y3aVar2.Y1.e();
                gl.d3(new vo7(ep7.e(), (byte) 3));
                y3aVar2.f();
                y3aVar2.E(1.0f);
                for (int i2 = 0; i2 < v2aVar2.getChildCount(); i2++) {
                    View childAt = v2aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = y3aVar2.e0.b.getChildCount();
                    gz3 gz3Var = y3aVar2.e0;
                    if (i < childCount) {
                        View childAt2 = gz3Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    } else {
                        gz3Var.b.invalidate();
                        y3aVar2.l0.invalidate();
                        v2aVar2.invalidate();
                        return;
                    }
                }
            case 8:
                ((s5a) obj).N = null;
                return;
            case 9:
                c6a c6aVar = (c6a) obj;
                c6aVar.x = null;
                c6aVar.r = 1.0f;
                c6aVar.invalidate();
                return;
            case 10:
                paa paaVar = (paa) obj;
                if (animator == paaVar.h) {
                    paaVar.h = null;
                    return;
                }
                return;
            case 11:
                ((lga) obj).f = null;
                return;
            case 12:
                ot8 ot8Var = (ot8) obj;
                if (ot8Var.getParent() != null) {
                    ((ViewGroup) ot8Var.getParent()).removeView(ot8Var);
                    return;
                }
                return;
            case 13:
                uja ujaVar = (uja) obj;
                pl4 pl4Var = ujaVar.c;
                pl4Var.setAlpha(1.0f);
                y99.w0(pl4Var);
                ujaVar.a.removeView(pl4Var);
                return;
            case 14:
                tla tlaVar = (tla) obj;
                AnimatorSet animatorSet = tlaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    tlaVar.h = null;
                    return;
                }
                return;
            case 15:
                vla vlaVar = (vla) obj;
                vlaVar.n.P0 = true;
                vlaVar.invalidate();
                return;
            case 16:
                ioa ioaVar = (ioa) obj;
                if (ioaVar.f == animator) {
                    ioaVar.f = null;
                    return;
                }
                return;
            case 17:
                zra zraVar = (zra) obj;
                Stack stack = zraVar.c;
                Iterator it = zraVar.h.iterator();
                while (it.hasNext()) {
                    vra vraVar = (vra) it.next();
                    if (stack.size() < zraVar.d) {
                        stack.push(vraVar);
                    }
                    it.remove();
                }
                Runnable runnable = zraVar.q;
                if (runnable != null) {
                    runnable.run();
                    zraVar.q = null;
                }
                zraVar.r = null;
                zraVar.invalidateSelf();
                return;
            case 18:
                dwa dwaVar = (dwa) obj;
                dwaVar.F = 1.0f;
                dwaVar.G = -1;
                cwa cwaVar = dwaVar.I;
                if (cwaVar != null && (z = cwaVar.l) && z) {
                    cwaVar.l = false;
                    cwaVar.b();
                }
                dwaVar.H = null;
                return;
            case 19:
                zg2 zg2Var = ((q1b) obj).c;
                zg2Var.setScaleX(1.0f);
                zg2Var.setScaleY(1.0f);
                return;
            case 20:
                ((k4b) obj).b0.setVisibility(8);
                return;
            case 21:
                i5b i5bVar = (i5b) obj;
                i5b.C1(i5bVar, ((Float) i5bVar.x3.getAnimatedValue()).floatValue());
                i5bVar.x3 = null;
                return;
            case 22:
                i7b i7bVar = (i7b) obj;
                i7bVar.w1.setVisibility(8);
                i7bVar.z1.setImageDrawable(null);
                return;
            case 23:
                int i3 = 0;
                while (true) {
                    g45[] g45VarArr = (g45[]) obj;
                    if (i3 < g45VarArr.length) {
                        g45 g45Var = g45VarArr[i3];
                        if (g45Var != null) {
                            g45Var.c = false;
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
            case 24:
                super.onAnimationEnd(animator);
                ((r7b) obj).I = null;
                return;
            case 25:
            default:
                super.onAnimationEnd(animator);
                return;
            case 26:
                u9b u9bVar = (u9b) obj;
                u9bVar.J = false;
                u9bVar.I = 0.0f;
                u9bVar.invalidate();
                u9bVar.requestLayout();
                u9bVar.L.requestLayout();
                return;
            case 27:
                ((jcb) obj).O = false;
                return;
            case 28:
                hcb hcbVar = (hcb) obj;
                hcbVar.setTranslationY(0.0f);
                hcbVar.d = null;
                return;
            case 29:
                ((xgb) obj).e = false;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                mx9 mx9Var = (mx9) obj;
                mx9Var.d = true;
                if (mx9Var.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) mx9Var.getParent()).requestDisallowInterceptTouchEvent(false);
                    return;
                }
                return;
            case 25:
                super.onAnimationStart(animator);
                bh9 bh9Var = (bh9) obj;
                j49 j49Var = ((v8b) ((ArrayList) bh9Var.d).get(bh9Var.c)).c;
                j49Var.M = 2;
                j49Var.start();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public zq9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
