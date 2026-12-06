package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
public final class wj3 extends rta {
    public static final DecelerateInterpolator F = new DecelerateInterpolator();
    public boolean A;
    public int B;
    public int C;
    public final tl3 D;
    public final wl3 E;
    public final ArrayList o = new ArrayList();
    public final ArrayList p = new ArrayList();
    public final ArrayList q = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final ArrayList u = new ArrayList();
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public sh3 z;

    public wj3(tl3 tl3Var, wl3 wl3Var) {
        this.E = wl3Var;
        this.m = false;
        this.D = tl3Var;
    }

    public final void A() {
        if (!k()) {
            e();
        }
    }

    public final void B(ArrayList arrayList, ef9 ef9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            bn3 bn3Var = (bn3) arrayList.get(size);
            if (C(bn3Var, ef9Var) && bn3Var.a == null && bn3Var.b == null) {
                arrayList.remove(bn3Var);
            }
        }
    }

    public final boolean C(bn3 bn3Var, ef9 ef9Var) {
        if (bn3Var.b == ef9Var) {
            bn3Var.b = null;
        } else if (bn3Var.a == ef9Var) {
            bn3Var.a = null;
        } else {
            return false;
        }
        View view = ef9Var.a;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        d(ef9Var);
        return true;
    }

    public final void D() {
        this.B = Integer.MAX_VALUE;
        this.C = Integer.MAX_VALUE;
        this.z = null;
        this.A = false;
    }

    public final void E(ef9 ef9Var) {
        ef9Var.a.animate().setInterpolator(F);
        f(ef9Var);
    }

    @Override
    public final void f(ef9 ef9Var) {
        View view = ef9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (((cn3) arrayList.get(size)).a == ef9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(ef9Var);
                arrayList.remove(size);
            }
        }
        B(this.r, ef9Var);
        if (this.o.remove(ef9Var)) {
            if (view instanceof sh3) {
                ((sh3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            d(ef9Var);
        }
        if (this.p.remove(ef9Var)) {
            if (view instanceof sh3) {
                ((sh3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            u(ef9Var);
        }
        ArrayList arrayList2 = this.u;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            B(arrayList3, ef9Var);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.t;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (((cn3) arrayList5.get(size4)).a == ef9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(ef9Var);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList6 = this.s;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(ef9Var)) {
                if (view instanceof sh3) {
                    ((sh3) view).setClipProgress(1.0f);
                } else {
                    view.setAlpha(1.0f);
                }
                u(ef9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.x.remove(ef9Var);
        this.v.remove(ef9Var);
        this.y.remove(ef9Var);
        this.w.remove(ef9Var);
        A();
    }

    @Override
    public final void g() {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            cn3 cn3Var = (cn3) arrayList.get(size);
            View view = cn3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(cn3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.o;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ef9 ef9Var = (ef9) arrayList2.get(size2);
            View view2 = ef9Var.a;
            view2.setTranslationY(0.0f);
            view2.setTranslationX(0.0f);
            d(ef9Var);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            ef9 ef9Var2 = (ef9) arrayList3.get(size3);
            View view3 = ef9Var2.a;
            if (view3 instanceof sh3) {
                ((sh3) view3).setClipProgress(0.0f);
            } else {
                view3.setAlpha(1.0f);
            }
            u(ef9Var2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.r;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            bn3 bn3Var = (bn3) arrayList4.get(size4);
            ef9 ef9Var3 = bn3Var.a;
            if (ef9Var3 != null) {
                C(bn3Var, ef9Var3);
            }
            ef9 ef9Var4 = bn3Var.b;
            if (ef9Var4 != null) {
                C(bn3Var, ef9Var4);
            }
        }
        arrayList4.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList5 = this.t;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                cn3 cn3Var2 = (cn3) arrayList6.get(size6);
                View view4 = cn3Var2.a.a;
                view4.setTranslationY(0.0f);
                view4.setTranslationX(0.0f);
                v(cn3Var2.a);
                arrayList6.remove(size6);
                if (arrayList6.isEmpty()) {
                    arrayList5.remove(arrayList6);
                }
            }
        }
        ArrayList arrayList7 = this.s;
        for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
            ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
            for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                ef9 ef9Var5 = (ef9) arrayList8.get(size8);
                View view5 = ef9Var5.a;
                if (view5 instanceof sh3) {
                    ((sh3) view5).setClipProgress(0.0f);
                } else {
                    view5.setAlpha(1.0f);
                }
                u(ef9Var5);
                arrayList8.remove(size8);
                if (arrayList8.isEmpty()) {
                    arrayList7.remove(arrayList8);
                }
            }
        }
        ArrayList arrayList9 = this.u;
        for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
            ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
            for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                bn3 bn3Var2 = (bn3) arrayList10.get(size10);
                ef9 ef9Var6 = bn3Var2.a;
                if (ef9Var6 != null) {
                    C(bn3Var2, ef9Var6);
                }
                ef9 ef9Var7 = bn3Var2.b;
                if (ef9Var7 != null) {
                    C(bn3Var2, ef9Var7);
                }
                if (arrayList10.isEmpty()) {
                    arrayList9.remove(arrayList10);
                }
            }
        }
        z(this.x);
        z(this.w);
        z(this.v);
        z(this.y);
        e();
    }

    @Override
    public final boolean k() {
        if (this.p.isEmpty()) {
            ArrayList arrayList = this.r;
            if (arrayList.isEmpty() && this.q.isEmpty() && arrayList.isEmpty() && this.w.isEmpty() && this.x.isEmpty() && this.v.isEmpty() && this.y.isEmpty() && this.t.isEmpty() && this.s.isEmpty() && this.u.isEmpty()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void m() {
        long j;
        ArrayList arrayList;
        int i;
        long j2;
        ArrayList arrayList2 = this.o;
        boolean isEmpty = arrayList2.isEmpty();
        ArrayList arrayList3 = this.q;
        boolean isEmpty2 = arrayList3.isEmpty();
        ArrayList arrayList4 = this.r;
        boolean isEmpty3 = arrayList4.isEmpty();
        ArrayList arrayList5 = this.p;
        boolean isEmpty4 = arrayList5.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        if (this.A && !isEmpty) {
            j = 180;
        } else {
            j = 0;
        }
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ef9 ef9Var = (ef9) obj;
            View view = ef9Var.a;
            this.x.add(ef9Var);
            if ((view instanceof sh3) && !this.A) {
                sh3 sh3Var = (sh3) view;
                sh3 sh3Var2 = this.z;
                arrayList = arrayList2;
                DecelerateInterpolator decelerateInterpolator = F;
                if (view == sh3Var2) {
                    i = size;
                    if (this.B != Integer.MAX_VALUE) {
                        int measuredHeight = sh3Var2.getMeasuredHeight();
                        int i3 = this.B;
                        this.C = measuredHeight - i3;
                        this.z.setTopClip(i3);
                        this.z.setBottomClip(this.C);
                    } else if (this.C != Integer.MAX_VALUE) {
                        int measuredHeight2 = sh3Var2.getMeasuredHeight() - this.C;
                        this.B = measuredHeight2;
                        this.z.setTopClip(measuredHeight2);
                        this.z.setBottomClip(this.C);
                    }
                    sh3Var.setElevation(-1.0f);
                    sh3Var.setOutlineProvider(null);
                    ObjectAnimator duration = ObjectAnimator.ofFloat(sh3Var, lo.h, 1.0f).setDuration(180L);
                    duration.setInterpolator(decelerateInterpolator);
                    duration.addListener(new zm3(this, ef9Var, sh3Var, (byte) 0));
                    duration.start();
                    j2 = j;
                } else {
                    i = size;
                    j2 = j;
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(sh3Var, View.ALPHA, 1.0f).setDuration(180L);
                    duration2.setInterpolator(decelerateInterpolator);
                    duration2.addListener(new zm3(this, ef9Var, sh3Var, (byte) 1));
                    duration2.start();
                }
            } else {
                arrayList = arrayList2;
                i = size;
                j2 = j;
                ViewPropertyAnimator animate = view.animate();
                animate.setDuration(180L).setStartDelay(0L).alpha(0.0f).setListener(new an3(this, ef9Var, animate, view)).start();
            }
            arrayList2 = arrayList;
            size = i;
            j = j2;
        }
        final long j3 = j;
        arrayList2.clear();
        if (!isEmpty2) {
            final ArrayList arrayList6 = new ArrayList(arrayList3);
            this.t.add(arrayList6);
            arrayList3.clear();
            new Runnable(this) {
                public final wj3 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    long j4 = 180;
                    ArrayList arrayList7 = arrayList6;
                    switch (b) {
                        case 0:
                            int size2 = arrayList7.size();
                            int i4 = 0;
                            while (true) {
                                wj3 wj3Var = this.b;
                                if (i4 < size2) {
                                    Object obj2 = arrayList7.get(i4);
                                    i4++;
                                    cn3 cn3Var = (cn3) obj2;
                                    ef9 ef9Var2 = cn3Var.a;
                                    int i5 = cn3Var.b;
                                    int i6 = cn3Var.c;
                                    int i7 = cn3Var.d;
                                    int i8 = cn3Var.e;
                                    View view2 = ef9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        wj3Var.C = i6 - i8;
                                    } else {
                                        wj3Var.B = i10;
                                    }
                                    sh3 sh3Var3 = wj3Var.z;
                                    if (sh3Var3 != null) {
                                        if (wj3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = sh3Var3.getMeasuredHeight();
                                            int i11 = wj3Var.B;
                                            wj3Var.C = measuredHeight3 - i11;
                                            wj3Var.z.setTopClip(i11);
                                            wj3Var.z.setBottomClip(wj3Var.C);
                                        } else if (wj3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = sh3Var3.getMeasuredHeight() - wj3Var.C;
                                            wj3Var.B = measuredHeight4;
                                            wj3Var.z.setTopClip(measuredHeight4);
                                            wj3Var.z.setBottomClip(wj3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    wj3Var.w.add(ef9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new ae3(wj3Var, ef9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                } else {
                                    arrayList7.clear();
                                    wj3Var.t.remove(arrayList7);
                                    return;
                                }
                            }
                        default:
                            int size3 = arrayList7.size();
                            int i12 = 0;
                            while (true) {
                                wj3 wj3Var2 = this.b;
                                if (i12 < size3) {
                                    Object obj3 = arrayList7.get(i12);
                                    i12++;
                                    bn3 bn3Var = (bn3) obj3;
                                    ArrayList arrayList8 = wj3Var2.y;
                                    ef9 ef9Var3 = bn3Var.a;
                                    ef9 ef9Var4 = bn3Var.b;
                                    if (ef9Var3 != null && ef9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = ef9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, property, 0.0f), ObjectAnimator.ofFloat(ef9Var4.a, property, 1.0f));
                                        arrayList8.add(bn3Var.a);
                                        arrayList8.add(bn3Var.b);
                                        animatorSet.addListener(new g22(wj3Var2, bn3Var, ef9Var3, animatorSet, (byte) 2));
                                        animatorSet.start();
                                    }
                                    j4 = 180;
                                } else {
                                    arrayList7.clear();
                                    wj3Var2.u.remove(arrayList7);
                                    return;
                                }
                            }
                            break;
                    }
                }
            }.run();
        }
        if (!isEmpty3) {
            final ArrayList arrayList7 = new ArrayList(arrayList4);
            this.u.add(arrayList7);
            arrayList4.clear();
            new Runnable(this) {
                public final wj3 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    long j4 = 180;
                    ArrayList arrayList72 = arrayList7;
                    switch (b) {
                        case 0:
                            int size2 = arrayList72.size();
                            int i4 = 0;
                            while (true) {
                                wj3 wj3Var = this.b;
                                if (i4 < size2) {
                                    Object obj2 = arrayList72.get(i4);
                                    i4++;
                                    cn3 cn3Var = (cn3) obj2;
                                    ef9 ef9Var2 = cn3Var.a;
                                    int i5 = cn3Var.b;
                                    int i6 = cn3Var.c;
                                    int i7 = cn3Var.d;
                                    int i8 = cn3Var.e;
                                    View view2 = ef9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        wj3Var.C = i6 - i8;
                                    } else {
                                        wj3Var.B = i10;
                                    }
                                    sh3 sh3Var3 = wj3Var.z;
                                    if (sh3Var3 != null) {
                                        if (wj3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = sh3Var3.getMeasuredHeight();
                                            int i11 = wj3Var.B;
                                            wj3Var.C = measuredHeight3 - i11;
                                            wj3Var.z.setTopClip(i11);
                                            wj3Var.z.setBottomClip(wj3Var.C);
                                        } else if (wj3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = sh3Var3.getMeasuredHeight() - wj3Var.C;
                                            wj3Var.B = measuredHeight4;
                                            wj3Var.z.setTopClip(measuredHeight4);
                                            wj3Var.z.setBottomClip(wj3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    wj3Var.w.add(ef9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new ae3(wj3Var, ef9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                } else {
                                    arrayList72.clear();
                                    wj3Var.t.remove(arrayList72);
                                    return;
                                }
                            }
                        default:
                            int size3 = arrayList72.size();
                            int i12 = 0;
                            while (true) {
                                wj3 wj3Var2 = this.b;
                                if (i12 < size3) {
                                    Object obj3 = arrayList72.get(i12);
                                    i12++;
                                    bn3 bn3Var = (bn3) obj3;
                                    ArrayList arrayList8 = wj3Var2.y;
                                    ef9 ef9Var3 = bn3Var.a;
                                    ef9 ef9Var4 = bn3Var.b;
                                    if (ef9Var3 != null && ef9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = ef9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, property, 0.0f), ObjectAnimator.ofFloat(ef9Var4.a, property, 1.0f));
                                        arrayList8.add(bn3Var.a);
                                        arrayList8.add(bn3Var.b);
                                        animatorSet.addListener(new g22(wj3Var2, bn3Var, ef9Var3, animatorSet, (byte) 2));
                                        animatorSet.start();
                                    }
                                    j4 = 180;
                                } else {
                                    arrayList72.clear();
                                    wj3Var2.u.remove(arrayList72);
                                    return;
                                }
                            }
                            break;
                    }
                }
            }.run();
        }
        if (!isEmpty4) {
            final ArrayList arrayList8 = new ArrayList(arrayList5);
            this.s.add(arrayList8);
            arrayList5.clear();
            new Runnable(arrayList8, j3) {
                public final ArrayList b;
                public final short c;

                {
                    this.c = (int) j3;
                }

                @Override
                public final void run() {
                    long j4 = this.c;
                    ArrayList arrayList9 = this.b;
                    int size2 = arrayList9.size();
                    int i4 = 0;
                    while (true) {
                        wj3 wj3Var = wj3.this;
                        if (i4 < size2) {
                            Object obj2 = arrayList9.get(i4);
                            i4++;
                            ef9 ef9Var2 = (ef9) obj2;
                            View view2 = ef9Var2.a;
                            wj3Var.v.add(ef9Var2);
                            ViewPropertyAnimator animate2 = view2.animate();
                            animate2.alpha(1.0f).setDuration(180L).setStartDelay(j4).setListener(new an3(wj3Var, ef9Var2, view2, animate2)).start();
                        } else {
                            arrayList9.clear();
                            wj3Var.s.remove(arrayList9);
                            return;
                        }
                    }
                }
            }.run();
        }
        this.A = false;
    }

    @Override
    public final void p(ef9 ef9Var) {
        E(ef9Var);
        View view = ef9Var.a;
        if (!(view instanceof sh3)) {
            view.setAlpha(0.0f);
        }
        ArrayList arrayList = this.p;
        arrayList.add(ef9Var);
        if (arrayList.size() > 2) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((ef9) arrayList.get(i)).a.setAlpha(0.0f);
                if (((ef9) arrayList.get(i)).a instanceof sh3) {
                    ((sh3) ((ef9) arrayList.get(i)).a).setMoving(true);
                }
            }
        }
    }

    @Override
    public final boolean q(ef9 ef9Var, ef9 ef9Var2, n79 n79Var, int i, int i2, int i3, int i4) {
        View view = ef9Var.a;
        if (view instanceof sh3) {
            E(ef9Var);
            E(ef9Var2);
            View view2 = ef9Var2.a;
            view.setAlpha(1.0f);
            view2.setAlpha(0.0f);
            view2.setTranslationX(0.0f);
            ?? obj = new Object();
            obj.a = ef9Var;
            obj.b = ef9Var2;
            obj.c = i;
            obj.d = i2;
            obj.e = i3;
            obj.f = i4;
            this.r.add(obj);
            return true;
        }
        return false;
    }

    @Override
    public final boolean r(ef9 ef9Var, n79 n79Var, int i, int i2, int i3, int i4) {
        View view = ef9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        View view2 = ef9Var.a;
        int translationY = i2 + ((int) view2.getTranslationY());
        E(ef9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(ef9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        if (view2 instanceof sh3) {
            ((sh3) view2).setMoving(true);
        } else if (view2 instanceof hm3) {
            ((hm3) view2).a = true;
        }
        ?? obj = new Object();
        obj.a = ef9Var;
        obj.b = translationX;
        obj.c = translationY;
        obj.d = i3;
        obj.e = i4;
        this.q.add(obj);
        return true;
    }

    @Override
    public final void s(ef9 ef9Var, n79 n79Var) {
        E(ef9Var);
        this.o.add(ef9Var);
        if (!this.A) {
            sh3 sh3Var = null;
            int i = 0;
            while (true) {
                tl3 tl3Var = this.D;
                if (i >= tl3Var.getChildCount()) {
                    break;
                }
                View childAt = tl3Var.getChildAt(i);
                if (childAt.getTop() > Integer.MIN_VALUE && (childAt instanceof sh3)) {
                    sh3Var = (sh3) childAt;
                }
                i++;
            }
            if (ef9Var.a == sh3Var) {
                this.z = sh3Var;
            }
        }
    }

    @Override
    public final void y() {
        wl3 wl3Var = this.E;
        if (wl3Var.c.K0() == 0) {
            View m = wl3Var.c.m(0);
            if (m != null) {
                m.invalidate();
            }
            if (wl3Var.w == 2) {
                wl3Var.w = (byte) 1;
            }
            bk3 bk3Var = wl3Var.n;
            if (bk3Var != null) {
                bk3Var.b();
            }
        }
    }

    public final void z(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((ef9) arrayList.get(size)).a.animate().cancel();
        }
    }
}
