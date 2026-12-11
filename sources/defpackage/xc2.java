package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class xc2 extends he3 {
    public static final r63 V = new r63(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final hw1 F;
    public final ye9 G;
    public boolean N;
    public zf9 O;
    public vb2 P;
    public boolean Q;
    public final ewb R;
    public jo1 T;
    public um1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public xc2(hw1 hw1Var, ye9 ye9Var, ewb ewbVar) {
        this.R = ewbVar;
        this.F = hw1Var;
        this.G = ye9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override
    public final void B(fe3 fe3Var) {
        View view;
        xc2 xc2Var;
        fe3 fe3Var2;
        zf9 zf9Var = fe3Var.a;
        View view2 = null;
        if (zf9Var == null) {
            view = null;
        } else {
            view = zf9Var.a;
        }
        zf9 zf9Var2 = fe3Var.b;
        if (zf9Var2 != null) {
            view2 = zf9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(fe3Var.a);
            duration.translationX(fe3Var.e - fe3Var.c);
            duration.translationY(fe3Var.f - fe3Var.d);
            xc2Var = this;
            fe3Var2 = fe3Var;
            duration.alpha(0.0f).setListener(new uc2(xc2Var, fe3Var2, duration, view, (byte) 0)).start();
        } else {
            xc2Var = this;
            fe3Var2 = fe3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(fe3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new uc2(xc2Var, fe3Var2, animate, view3, (byte) 1)).start();
        }
    }

    @Override
    public final void C(zf9 zf9Var, ge3 ge3Var) {
        S(zf9Var, ge3Var, false);
    }

    @Override
    public final boolean J(fe3 fe3Var, zf9 zf9Var) {
        rvb rvbVar;
        if (o21.a) {
            lf4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(zf9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = zf9Var.a;
        if (this.K.contains(view) && (rvbVar = (rvb) this.U.run()) != null) {
            rvbVar.a(view);
        }
        if (fe3Var.b == zf9Var) {
            fe3Var.b = null;
        } else if (fe3Var.a == zf9Var) {
            fe3Var.a = null;
        } else {
            return false;
        }
        W(view);
        d(zf9Var);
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

    public final void S(final defpackage.zf9 r21, defpackage.ge3 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc2.S(zf9, ge3, boolean):void");
    }

    public final void T() {
        rvb rvbVar;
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
        if (!this.K.isEmpty() && (rvbVar = (rvb) this.U.run()) != null) {
            ArrayList arrayList2 = rvbVar.c;
            if (!rvbVar.e) {
                rvbVar.e = true;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    qvb qvbVar = (qvb) obj2;
                    Runnable runnable = qvbVar.d;
                    if (runnable != null) {
                        rvb.b(runnable);
                        qvbVar.d = null;
                    }
                }
                arrayList2.clear();
                pvb pvbVar = rvbVar.a;
                if (pvbVar != null) {
                    pvbVar.g();
                }
                Runnable runnable2 = rvbVar.d;
                if (runnable2 != null) {
                    rvbVar.d = null;
                    rvb.b(runnable2);
                }
            }
        }
    }

    public final void U(x97 x97Var) {
        if (x97Var == null) {
            return;
        }
        ArrayList arrayList = x97Var.d;
        w97 w97Var = x97Var.m;
        if (arrayList.size() == 0) {
            w97Var.i = true;
            return;
        }
        if (w97Var.b == 0 && w97Var.d == 0 && w97Var.a == 0 && w97Var.c == 0) {
            ye9 ye9Var = this.G;
            int childCount = ye9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = ye9Var.getChildAt(i);
                if (childAt instanceof td2) {
                    td2 td2Var = (td2) childAt;
                    ca7 messageObject = td2Var.getMessageObject();
                    if (td2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        w97Var.b = td2Var.getBackgroundDrawableTop() + td2Var.getPaddingTop() + td2Var.getTop();
                        w97Var.d = td2Var.getBackgroundDrawableBottom() + td2Var.getPaddingTop() + td2Var.getTop();
                        w97Var.a = td2Var.getBackgroundDrawableLeft() + td2Var.getLeft();
                        w97Var.c = td2Var.getBackgroundDrawableRight() + td2Var.getLeft();
                        w97Var.o = td2Var.h2();
                        w97Var.k = td2Var.N2();
                        w97Var.l = td2Var.M2();
                        w97Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(x97Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof nr0;
        ye9 ye9Var = this.G;
        if (z) {
            int measuredHeight = (ye9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((nr0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof mjc) {
            int measuredHeight2 = (ye9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((mjc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof td2) {
            td2 td2Var = (td2) view;
            td2Var.getTransitionParams().e();
            td2Var.setAnimationOffsetX(0.0f);
        } else if (view instanceof mm1) {
            lm1 transitionParams = ((mm1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        } else {
            view.setTranslationX(0.0f);
        }
    }

    public final void X(jo1 jo1Var, um1 um1Var) {
        this.T = jo1Var;
        this.U = um1Var;
    }

    public final boolean Y(View view) {
        zf9 U;
        if (!this.N && (U = this.G.U(view)) != null) {
            if (this.q.contains(U) || this.y.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Z(View view) {
        zf9 U = this.G.U(view);
        if (U != null) {
            if (this.p.contains(U) || this.A.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a(zf9 zf9Var, k89 k89Var, k89 k89Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(zf9Var, k89Var, k89Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((zf9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((zf9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((zf9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override
    public final void f(zf9 zf9Var) {
        rvb rvbVar;
        Animator animator = (Animator) this.J.remove(zf9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = zf9Var.a;
        if (this.K.contains(view) && (rvbVar = (rvb) this.U.run()) != null) {
            rvbVar.a(view);
        }
        if (this.A.remove(zf9Var)) {
            view.setVisibility(0);
            d(zf9Var);
        }
        super.f(zf9Var);
        W(view);
    }

    @Override
    public void g() {
        if (o21.a) {
            lf4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((x97) obj).m.p = false;
        }
        arrayList.clear();
        T();
        vb2 vb2Var = this.P;
        if (vb2Var != null) {
            vb2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ge3 ge3Var = (ge3) arrayList2.get(size2);
            W(ge3Var.a.a);
            v(ge3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            zf9 zf9Var = (zf9) arrayList3.get(size3);
            W(zf9Var.a);
            d(zf9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            zf9 zf9Var2 = (zf9) arrayList4.get(size4);
            W(zf9Var2.a);
            u(zf9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((fe3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList6 = this.u;
        for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ge3 ge3Var2 = (ge3) arrayList7.get(size7);
                W(ge3Var2.a.a);
                v(ge3Var2.a);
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
                zf9 zf9Var3 = (zf9) arrayList9.get(size9);
                W(zf9Var3.a);
                u(zf9Var3);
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
                I((fe3) arrayList11.get(size11));
                if (arrayList11.isEmpty()) {
                    arrayList10.remove(arrayList11);
                }
            }
        }
        ArrayList arrayList12 = this.A;
        for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
            zf9 zf9Var4 = (zf9) arrayList12.remove(size12);
            zf9Var4.a.setVisibility(0);
            W(zf9Var4.a);
            d(zf9Var4);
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
    public final k89 l(wf9 wf9Var, zf9 zf9Var, int i, List list) {
        k89 l = super.l(wf9Var, zf9Var, i, list);
        View view = zf9Var.a;
        if (view instanceof td2) {
            ?? k89Var = new k89((byte) 4);
            k89Var.b = l.b;
            k89Var.c = l.c;
            ae2 transitionParams = ((td2) view).getTransitionParams();
            k89Var.e = transitionParams.b;
            k89Var.f = transitionParams.c;
            k89Var.g = transitionParams.d;
            k89Var.h = transitionParams.e;
            return k89Var;
        }
        return l;
    }

    @Override
    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc2.m():void");
    }

    @Override
    public final void p(zf9 zf9Var) {
        R(zf9Var);
        View view = zf9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof td2) {
            ((td2) view).getTransitionParams().i = true;
        }
        this.q.add(zf9Var);
    }

    @Override
    public final boolean q(zf9 zf9Var, zf9 zf9Var2, k89 k89Var, int i, int i2, int i3, int i4) {
        float translationX;
        if (zf9Var == zf9Var2) {
            return r(zf9Var, k89Var, i, i2, i3, i4);
        }
        View view = zf9Var.a;
        if (view instanceof td2) {
            translationX = ((td2) view).getAnimationOffsetX();
        } else {
            translationX = view.getTranslationX();
        }
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(zf9Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof td2) {
            ((td2) view).setAnimationOffsetX(translationX);
        } else {
            view.setTranslationX(translationX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = zf9Var2.a;
        R(zf9Var2);
        if (view2 instanceof td2) {
            ((td2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new fe3(zf9Var, zf9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public final boolean r(defpackage.zf9 r23, defpackage.k89 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc2.r(zf9, k89, int, int, int, int):boolean");
    }

    @Override
    public final void s(zf9 zf9Var, k89 k89Var) {
        if (o21.a) {
            lf4.b("animate remove");
        }
        super.s(zf9Var, k89Var);
        View view = zf9Var.a;
        if (k89Var != null) {
            int i = k89Var.c;
            int top = view.getTop();
            int left = view.getLeft() - k89Var.b;
            int i2 = top - i;
            if (i2 != 0) {
                view.setTranslationY(-i2);
            }
            if (view instanceof td2) {
                td2 td2Var = (td2) view;
                if (left != 0) {
                    td2Var.setAnimationOffsetX(-left);
                }
                if (k89Var instanceof vc2) {
                    vc2 vc2Var = (vc2) k89Var;
                    td2Var.y3(vc2Var.e, vc2Var.f, vc2Var.g, vc2Var.h);
                }
            } else if (left != 0) {
                view.setTranslationX(-left);
            }
        }
    }
}
