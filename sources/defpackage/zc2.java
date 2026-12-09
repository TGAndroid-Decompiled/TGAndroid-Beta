package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class zc2 extends je3 {
    public static final t63 V = new t63(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final kw1 F;
    public final hf9 G;
    public boolean N;
    public ig9 O;
    public xb2 P;
    public boolean Q;
    public final iwb R;
    public mo1 T;
    public xm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public zc2(kw1 kw1Var, hf9 hf9Var, iwb iwbVar) {
        this.R = iwbVar;
        this.F = kw1Var;
        this.G = hf9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override
    public final void B(he3 he3Var) {
        View view;
        zc2 zc2Var;
        he3 he3Var2;
        ig9 ig9Var = he3Var.a;
        View view2 = null;
        if (ig9Var == null) {
            view = null;
        } else {
            view = ig9Var.a;
        }
        ig9 ig9Var2 = he3Var.b;
        if (ig9Var2 != null) {
            view2 = ig9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(he3Var.a);
            duration.translationX(he3Var.e - he3Var.c);
            duration.translationY(he3Var.f - he3Var.d);
            zc2Var = this;
            he3Var2 = he3Var;
            duration.alpha(0.0f).setListener(new wc2(zc2Var, he3Var2, duration, view, (byte) 0)).start();
        } else {
            zc2Var = this;
            he3Var2 = he3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(he3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new wc2(zc2Var, he3Var2, animate, view3, (byte) 1)).start();
        }
    }

    @Override
    public final void C(ig9 ig9Var, ie3 ie3Var) {
        S(ig9Var, ie3Var, false);
    }

    @Override
    public final boolean J(he3 he3Var, ig9 ig9Var) {
        vvb vvbVar;
        if (o21.a) {
            mf4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(ig9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = ig9Var.a;
        if (this.K.contains(view) && (vvbVar = (vvb) this.U.run()) != null) {
            vvbVar.a(view);
        }
        if (he3Var.b == ig9Var) {
            he3Var.b = null;
        } else if (he3Var.a == ig9Var) {
            he3Var.a = null;
        } else {
            return false;
        }
        W(view);
        d(ig9Var);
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

    public final void S(final defpackage.ig9 r21, defpackage.ie3 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc2.S(ig9, ie3, boolean):void");
    }

    public final void T() {
        vvb vvbVar;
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
        if (!this.K.isEmpty() && (vvbVar = (vvb) this.U.run()) != null) {
            ArrayList arrayList2 = vvbVar.c;
            if (!vvbVar.e) {
                vvbVar.e = true;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    uvb uvbVar = (uvb) obj2;
                    Runnable runnable = uvbVar.d;
                    if (runnable != null) {
                        vvb.b(runnable);
                        uvbVar.d = null;
                    }
                }
                arrayList2.clear();
                tvb tvbVar = vvbVar.a;
                if (tvbVar != null) {
                    tvbVar.g();
                }
                Runnable runnable2 = vvbVar.d;
                if (runnable2 != null) {
                    vvbVar.d = null;
                    vvb.b(runnable2);
                }
            }
        }
    }

    public final void U(ka7 ka7Var) {
        if (ka7Var == null) {
            return;
        }
        ArrayList arrayList = ka7Var.d;
        ja7 ja7Var = ka7Var.m;
        if (arrayList.size() == 0) {
            ja7Var.i = true;
            return;
        }
        if (ja7Var.b == 0 && ja7Var.d == 0 && ja7Var.a == 0 && ja7Var.c == 0) {
            hf9 hf9Var = this.G;
            int childCount = hf9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = hf9Var.getChildAt(i);
                if (childAt instanceof vd2) {
                    vd2 vd2Var = (vd2) childAt;
                    pa7 messageObject = vd2Var.getMessageObject();
                    if (vd2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        ja7Var.b = vd2Var.getBackgroundDrawableTop() + vd2Var.getPaddingTop() + vd2Var.getTop();
                        ja7Var.d = vd2Var.getBackgroundDrawableBottom() + vd2Var.getPaddingTop() + vd2Var.getTop();
                        ja7Var.a = vd2Var.getBackgroundDrawableLeft() + vd2Var.getLeft();
                        ja7Var.c = vd2Var.getBackgroundDrawableRight() + vd2Var.getLeft();
                        ja7Var.o = vd2Var.e2();
                        ja7Var.k = vd2Var.J2();
                        ja7Var.l = vd2Var.I2();
                        ja7Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(ka7Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof mr0;
        hf9 hf9Var = this.G;
        if (z) {
            int measuredHeight = (hf9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((mr0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof wjc) {
            int measuredHeight2 = (hf9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((wjc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof vd2) {
            vd2 vd2Var = (vd2) view;
            vd2Var.getTransitionParams().e();
            vd2Var.setAnimationOffsetX(0.0f);
        } else if (view instanceof pm1) {
            om1 transitionParams = ((pm1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        } else {
            view.setTranslationX(0.0f);
        }
    }

    public final void X(mo1 mo1Var, xm1 xm1Var) {
        this.T = mo1Var;
        this.U = xm1Var;
    }

    public final boolean Y(View view) {
        ig9 U;
        if (!this.N && (U = this.G.U(view)) != null) {
            if (this.q.contains(U) || this.y.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Z(View view) {
        ig9 U = this.G.U(view);
        if (U != null) {
            if (this.p.contains(U) || this.A.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a(ig9 ig9Var, t89 t89Var, t89 t89Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(ig9Var, t89Var, t89Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((ig9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((ig9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((ig9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override
    public final void f(ig9 ig9Var) {
        vvb vvbVar;
        Animator animator = (Animator) this.J.remove(ig9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = ig9Var.a;
        if (this.K.contains(view) && (vvbVar = (vvb) this.U.run()) != null) {
            vvbVar.a(view);
        }
        if (this.A.remove(ig9Var)) {
            view.setVisibility(0);
            d(ig9Var);
        }
        super.f(ig9Var);
        W(view);
    }

    @Override
    public void g() {
        if (o21.a) {
            mf4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ka7) obj).m.p = false;
        }
        arrayList.clear();
        T();
        xb2 xb2Var = this.P;
        if (xb2Var != null) {
            xb2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ie3 ie3Var = (ie3) arrayList2.get(size2);
            W(ie3Var.a.a);
            v(ie3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            ig9 ig9Var = (ig9) arrayList3.get(size3);
            W(ig9Var.a);
            d(ig9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            ig9 ig9Var2 = (ig9) arrayList4.get(size4);
            W(ig9Var2.a);
            u(ig9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((he3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList6 = this.u;
        for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ie3 ie3Var2 = (ie3) arrayList7.get(size7);
                W(ie3Var2.a.a);
                v(ie3Var2.a);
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
                ig9 ig9Var3 = (ig9) arrayList9.get(size9);
                W(ig9Var3.a);
                u(ig9Var3);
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
                I((he3) arrayList11.get(size11));
                if (arrayList11.isEmpty()) {
                    arrayList10.remove(arrayList11);
                }
            }
        }
        ArrayList arrayList12 = this.A;
        for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
            ig9 ig9Var4 = (ig9) arrayList12.remove(size12);
            ig9Var4.a.setVisibility(0);
            W(ig9Var4.a);
            d(ig9Var4);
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
    public final t89 l(fg9 fg9Var, ig9 ig9Var, int i, List list) {
        t89 l = super.l(fg9Var, ig9Var, i, list);
        View view = ig9Var.a;
        if (view instanceof vd2) {
            ?? t89Var = new t89((byte) 4);
            t89Var.b = l.b;
            t89Var.c = l.c;
            ce2 transitionParams = ((vd2) view).getTransitionParams();
            t89Var.e = transitionParams.b;
            t89Var.f = transitionParams.c;
            t89Var.g = transitionParams.d;
            t89Var.h = transitionParams.e;
            return t89Var;
        }
        return l;
    }

    @Override
    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc2.m():void");
    }

    @Override
    public final void p(ig9 ig9Var) {
        R(ig9Var);
        View view = ig9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof vd2) {
            ((vd2) view).getTransitionParams().i = true;
        }
        this.q.add(ig9Var);
    }

    @Override
    public final boolean q(ig9 ig9Var, ig9 ig9Var2, t89 t89Var, int i, int i2, int i3, int i4) {
        float translationX;
        if (ig9Var == ig9Var2) {
            return r(ig9Var, t89Var, i, i2, i3, i4);
        }
        View view = ig9Var.a;
        if (view instanceof vd2) {
            translationX = ((vd2) view).getAnimationOffsetX();
        } else {
            translationX = view.getTranslationX();
        }
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(ig9Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof vd2) {
            ((vd2) view).setAnimationOffsetX(translationX);
        } else {
            view.setTranslationX(translationX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = ig9Var2.a;
        R(ig9Var2);
        if (view2 instanceof vd2) {
            ((vd2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new he3(ig9Var, ig9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public final boolean r(defpackage.ig9 r23, defpackage.t89 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc2.r(ig9, t89, int, int, int, int):boolean");
    }

    @Override
    public final void s(ig9 ig9Var, t89 t89Var) {
        if (o21.a) {
            mf4.b("animate remove");
        }
        super.s(ig9Var, t89Var);
        View view = ig9Var.a;
        if (t89Var != null) {
            int i = t89Var.c;
            int top = view.getTop();
            int left = view.getLeft() - t89Var.b;
            int i2 = top - i;
            if (i2 != 0) {
                view.setTranslationY(-i2);
            }
            if (view instanceof vd2) {
                vd2 vd2Var = (vd2) view;
                if (left != 0) {
                    vd2Var.setAnimationOffsetX(-left);
                }
                if (t89Var instanceof xc2) {
                    xc2 xc2Var = (xc2) t89Var;
                    vd2Var.u3(xc2Var.e, xc2Var.f, xc2Var.g, xc2Var.h);
                }
            } else if (left != 0) {
                view.setTranslationX(-left);
            }
        }
    }
}
