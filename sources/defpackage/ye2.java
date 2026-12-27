package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class ye2 extends lh3 {
    public static final d93 V = new d93(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final rx1 F;
    public final oo9 G;
    public boolean N;
    public pp9 O;
    public vd2 P;
    public boolean Q;
    public final krd R;
    public vp1 T;
    public go1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public ye2(rx1 rx1Var, oo9 oo9Var, krd krdVar) {
        this.R = krdVar;
        this.F = rx1Var;
        this.G = oo9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    public static boolean V(pp9 pp9Var) {
        View view = pp9Var.a;
        if (!(view instanceof wf2)) {
            return false;
        }
        wf2 wf2Var = (wf2) view;
        if (wf2Var.getAdditionalPaddingHeight() <= 0 || wf2Var.getMessageObject() == null || wf2Var.getMessageObject().a4()) {
            return false;
        }
        return true;
    }

    @Override
    public final void B(jh3 jh3Var) {
        View view;
        ye2 ye2Var;
        jh3 jh3Var2;
        pp9 pp9Var = jh3Var.a;
        View view2 = null;
        if (pp9Var == null) {
            view = null;
        } else {
            view = pp9Var.a;
        }
        pp9 pp9Var2 = jh3Var.b;
        if (pp9Var2 != null) {
            view2 = pp9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(jh3Var.a);
            duration.translationX(jh3Var.e - jh3Var.c);
            duration.translationY(jh3Var.f - jh3Var.d);
            ye2Var = this;
            jh3Var2 = jh3Var;
            duration.alpha(0.0f).setListener(new ve2(ye2Var, jh3Var2, duration, view, (byte) 0)).start();
        } else {
            ye2Var = this;
            jh3Var2 = jh3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(jh3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new ve2(ye2Var, jh3Var2, animate, view3, (byte) 1)).start();
        }
    }

    @Override
    public final void C(pp9 pp9Var, kh3 kh3Var) {
        S(pp9Var, kh3Var, false);
    }

    @Override
    public final boolean J(jh3 jh3Var, pp9 pp9Var) {
        xqd xqdVar;
        if (a41.a) {
            mk4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(pp9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = pp9Var.a;
        if (this.K.contains(view) && (xqdVar = (xqd) this.U.run()) != null) {
            xqdVar.a(view);
        }
        if (jh3Var.b == pp9Var) {
            jh3Var.b = null;
        } else if (jh3Var.a == pp9Var) {
            jh3Var.a = null;
        } else {
            return false;
        }
        X(view);
        d(pp9Var);
        return true;
    }

    @Override
    public final long L() {
        return 0L;
    }

    @Override
    public void N() {
        this.G.setClipChildren(true);
        while (true) {
            ArrayList arrayList = this.L;
            if (!arrayList.isEmpty()) {
                ((Runnable) arrayList.remove(0)).run();
            } else {
                T();
                return;
            }
        }
    }

    public final void S(final defpackage.pp9 r21, defpackage.kh3 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye2.S(pp9, kh3, boolean):void");
    }

    public final void T() {
        xqd xqdVar;
        HashMap hashMap = this.J;
        ArrayList arrayList = new ArrayList(hashMap.values());
        hashMap.clear();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Animator animator = (Animator) obj;
            if (animator != null) {
                animator.cancel();
            }
        }
        if (!this.K.isEmpty() && (xqdVar = (xqd) this.U.run()) != null) {
            ArrayList arrayList2 = xqdVar.c;
            if (!xqdVar.e) {
                xqdVar.e = true;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    wqd wqdVar = (wqd) obj2;
                    Runnable runnable = wqdVar.d;
                    if (runnable != null) {
                        xqd.b(runnable);
                        wqdVar.d = null;
                    }
                }
                arrayList2.clear();
                vqd vqdVar = xqdVar.a;
                if (vqdVar != null) {
                    vqdVar.g();
                }
                Runnable runnable2 = xqdVar.d;
                if (runnable2 != null) {
                    xqdVar.d = null;
                    xqd.b(runnable2);
                }
            }
        }
    }

    public final void U(qh7 qh7Var) {
        if (qh7Var == null) {
            return;
        }
        ArrayList arrayList = qh7Var.d;
        ph7 ph7Var = qh7Var.m;
        if (arrayList.size() == 0) {
            ph7Var.i = true;
            return;
        }
        if (ph7Var.b == 0 && ph7Var.d == 0 && ph7Var.a == 0 && ph7Var.c == 0) {
            oo9 oo9Var = this.G;
            int childCount = oo9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = oo9Var.getChildAt(i);
                if (childAt instanceof wf2) {
                    wf2 wf2Var = (wf2) childAt;
                    vh7 messageObject = wf2Var.getMessageObject();
                    if (wf2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        ph7Var.b = wf2Var.getBackgroundDrawableTop() + wf2Var.getPaddingTop() + wf2Var.getTop();
                        ph7Var.d = wf2Var.getBackgroundDrawableBottom() + wf2Var.getPaddingTop() + wf2Var.getTop();
                        ph7Var.a = wf2Var.getBackgroundDrawableLeft() + wf2Var.getLeft();
                        ph7Var.c = wf2Var.getBackgroundDrawableRight() + wf2Var.getLeft();
                        ph7Var.o = wf2Var.m2();
                        ph7Var.k = wf2Var.W2();
                        ph7Var.l = wf2Var.V2();
                        ph7Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(qh7Var);
    }

    public abstract void W();

    public final void X(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof ys0;
        oo9 oo9Var = this.G;
        if (z) {
            int measuredHeight = (oo9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((ys0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof ufe) {
            int measuredHeight2 = (oo9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((ufe) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof wf2) {
            wf2 wf2Var = (wf2) view;
            wf2Var.getTransitionParams().e();
            wf2Var.setAnimationOffsetX(0.0f);
        } else if (view instanceof zn1) {
            yn1 transitionParams = ((zn1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        } else {
            view.setTranslationX(0.0f);
        }
    }

    public final void Y(vp1 vp1Var, go1 go1Var) {
        this.T = vp1Var;
        this.U = go1Var;
    }

    public final boolean Z(View view) {
        pp9 W;
        if (!this.N && (W = this.G.W(view)) != null) {
            if (this.q.contains(W) || this.y.contains(W)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a(defpackage.pp9 r4, defpackage.ai9 r5, defpackage.ai9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye2.a(pp9, ai9, ai9):boolean");
    }

    public final boolean a0(View view) {
        pp9 W = this.G.W(view);
        if (W != null) {
            if (this.p.contains(W) || this.A.contains(W)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean c(pp9 pp9Var, List list) {
        if (!(pp9Var.a instanceof ys0) && !super.c(pp9Var, list)) {
            return false;
        }
        return true;
    }

    @Override
    public final void f(pp9 pp9Var) {
        xqd xqdVar;
        Animator animator = (Animator) this.J.remove(pp9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = pp9Var.a;
        if (this.K.contains(view) && (xqdVar = (xqd) this.U.run()) != null) {
            xqdVar.a(view);
        }
        if (this.A.remove(pp9Var)) {
            view.setVisibility(0);
            d(pp9Var);
        }
        super.f(pp9Var);
        X(view);
    }

    @Override
    public void g() {
        if (a41.a) {
            mk4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qh7) obj).m.p = false;
        }
        arrayList.clear();
        T();
        vd2 vd2Var = this.P;
        if (vd2Var != null) {
            vd2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            kh3 kh3Var = (kh3) arrayList2.get(size2);
            X(kh3Var.a.a);
            v(kh3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            pp9 pp9Var = (pp9) arrayList3.get(size3);
            X(pp9Var.a);
            d(pp9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            pp9 pp9Var2 = (pp9) arrayList4.get(size4);
            X(pp9Var2.a);
            u(pp9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((jh3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList6 = this.u;
        for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                kh3 kh3Var2 = (kh3) arrayList7.get(size7);
                X(kh3Var2.a.a);
                v(kh3Var2.a);
                arrayList7.remove(size7);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(arrayList7);
                }
            }
        }
        ArrayList arrayList8 = this.t;
        for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
            ArrayList arrayList9 = (ArrayList) arrayList8.get(size8);
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                pp9 pp9Var3 = (pp9) arrayList9.get(size9);
                X(pp9Var3.a);
                u(pp9Var3);
                arrayList9.remove(size9);
                if (arrayList9.isEmpty()) {
                    arrayList8.remove(arrayList9);
                }
            }
        }
        ArrayList arrayList10 = this.v;
        for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
            ArrayList arrayList11 = (ArrayList) arrayList10.get(size10);
            for (int size11 = arrayList11.size() - 1; size11 >= 0; size11--) {
                I((jh3) arrayList11.get(size11));
                if (arrayList11.isEmpty()) {
                    arrayList10.remove(arrayList11);
                }
            }
        }
        ArrayList arrayList12 = this.A;
        for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
            pp9 pp9Var4 = (pp9) arrayList12.remove(size12);
            pp9Var4.a.setVisibility(0);
            X(pp9Var4.a);
            d(pp9Var4);
        }
        E(arrayList12);
        E(this.z);
        E(this.y);
        E(this.B);
        e();
    }

    @Override
    public final long i() {
        return 250L;
    }

    @Override
    public final long j() {
        return 250L;
    }

    @Override
    public final ai9 l(mp9 mp9Var, pp9 pp9Var, int i, List list) {
        ai9 l = super.l(mp9Var, pp9Var, i, list);
        View view = pp9Var.a;
        if (view instanceof wf2) {
            ?? ai9Var = new ai9((byte) 4);
            ai9Var.b = l.b;
            ai9Var.c = l.c;
            dg2 transitionParams = ((wf2) view).getTransitionParams();
            ai9Var.e = transitionParams.b;
            ai9Var.f = transitionParams.c;
            ai9Var.g = transitionParams.d;
            ai9Var.h = transitionParams.e;
            return ai9Var;
        }
        return l;
    }

    @Override
    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye2.m():void");
    }

    @Override
    public final void p(pp9 pp9Var) {
        R(pp9Var);
        View view = pp9Var.a;
        view.setAlpha(0.0f);
        if (V(pp9Var)) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        } else if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof wf2) {
            ((wf2) view).getTransitionParams().i = true;
        }
        this.q.add(pp9Var);
    }

    @Override
    public final boolean q(pp9 pp9Var, pp9 pp9Var2, ai9 ai9Var, int i, int i2, int i3, int i4) {
        float translationX;
        if (pp9Var == pp9Var2) {
            return r(pp9Var, ai9Var, i, i2, i3, i4);
        }
        View view = pp9Var.a;
        if (view instanceof wf2) {
            translationX = ((wf2) view).getAnimationOffsetX();
        } else {
            translationX = view.getTranslationX();
        }
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(pp9Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof wf2) {
            ((wf2) view).setAnimationOffsetX(translationX);
        } else {
            view.setTranslationX(translationX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = pp9Var2.a;
        R(pp9Var2);
        if (view2 instanceof wf2) {
            ((wf2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new jh3(pp9Var, pp9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public final boolean r(defpackage.pp9 r23, defpackage.ai9 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye2.r(pp9, ai9, int, int, int, int):boolean");
    }

    @Override
    public final void s(pp9 pp9Var, ai9 ai9Var) {
        if (a41.a) {
            mk4.b("animate remove");
        }
        super.s(pp9Var, ai9Var);
        View view = pp9Var.a;
        if (ai9Var != null) {
            int i = ai9Var.c;
            int top = view.getTop();
            int left = view.getLeft() - ai9Var.b;
            int i2 = top - i;
            if (i2 != 0) {
                view.setTranslationY(-i2);
            }
            if (view instanceof wf2) {
                wf2 wf2Var = (wf2) view;
                if (left != 0) {
                    wf2Var.setAnimationOffsetX(-left);
                }
                if (ai9Var instanceof we2) {
                    we2 we2Var = (we2) ai9Var;
                    wf2Var.K3(we2Var.e, we2Var.f, we2Var.g, we2Var.h);
                }
            } else if (left != 0) {
                view.setTranslationX(-left);
            }
        }
    }
}
