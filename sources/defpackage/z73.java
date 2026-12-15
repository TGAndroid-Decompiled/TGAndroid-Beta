package defpackage;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.ui.ActionBar.e;
public final class z73 {
    public rm0 A;
    public boolean D;
    public final y73 a;
    public final WindowManager b;
    public final n7a c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final v73 m;
    public final kd9 n;
    public final ArrayList p;
    public j49 q;
    public boolean r;
    public final e s;
    public final ayb t;
    public float u;
    public float v;
    public boolean w;
    public boolean x;
    public ValueAnimator y;
    public final byte z;
    public final RectF f = new RectF();
    public final RectF i = new RectF();
    private final Path o = new Path();
    public final int[] B = new int[2];
    public final qo C = new qo((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    public z73(int i, e eVar, ArrayList arrayList, HashSet hashSet, kd9 kd9Var, ayb aybVar, boolean z) {
        Context context;
        boolean z2;
        boolean z3;
        int i2;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = aybVar;
        if (eVar != null) {
            context = eVar.getContext();
        } else {
            context = kd9Var.getContext();
        }
        Context context2 = context;
        n7a n7aVar = new n7a(this, context2);
        this.c = n7aVar;
        n7aVar.setOnClickListener(new x81(this, (byte) 25));
        if (i != 2 && i != 4 && i != 5 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.d = z2;
        y73 y73Var = new y73(this, context2);
        this.a = y73Var;
        boolean z4 = z2;
        int windowType = kd9Var.getWindowType();
        if (i != 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        v73 v73Var = new v73(this, eVar, context2, windowType, z3, aybVar, kd9Var, eVar);
        this.m = v73Var;
        v73Var.setOutlineProvider(new w73(this));
        v73Var.setClipToOutline(true);
        boolean z5 = kd9Var.h1;
        boolean z6 = kd9Var.i1;
        if (v73Var.M1 != z5) {
            v73Var.M1 = z5;
            v73Var.N1 = z6;
            j9a j9aVar = v73Var.i0;
            if (j9aVar != null) {
                j9aVar.invalidate();
            }
            z8a z8aVar = v73Var.j0;
            if (z8aVar != null) {
                z8aVar.invalidate();
            }
        }
        v73Var.setOnLongPressedListener(new pv2(kd9Var));
        int i3 = 16;
        v73Var.setOnRecentClearedListener(new glf((byte) 16));
        v73Var.setRecentReactions(arrayList);
        v73Var.setSelectedReactions(hashSet);
        v73Var.setDrawBackground(false);
        v73Var.r(null);
        y73Var.addView(v73Var, j3f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            y73Var.setClipChildren(false);
            y73Var.setClipToPadding(false);
            n7aVar.setClipChildren(false);
            n7aVar.setClipToPadding(false);
            i3 = 2;
        }
        if (i == 5) {
            i2 = 85;
        } else {
            i2 = 48;
        }
        int i4 = i2;
        float f = i3;
        n7aVar.addView(y73Var, j3f.d(-1, -1.0f, i4, f, f, f, 16.0f));
        n7aVar.setClipChildren(false);
        if (i == 1 || (kd9Var.getDelegate() != null && kd9Var.getDelegate().y())) {
            v73Var.setBackgroundDelegate(new l92(this, kd9Var, (byte) 15));
        }
        if (z4) {
            ((ViewGroup) kd9Var.getParent()).addView(n7aVar);
        } else {
            WindowManager.LayoutParams b = b(false);
            WindowManager windowManager = bm.X(context2).getWindowManager();
            this.b = windowManager;
            bm.v3(windowManager, n7aVar, b);
            windowManager.addView(n7aVar, b);
        }
        this.n = kd9Var;
        kd9Var.setOnSwitchedToLoopView(new t73(this, (byte) 0));
        kd9Var.d1 = true;
        kd9Var.invalidate();
        bm.g3(new ty2(this, kd9Var, (byte) 20), 50L);
        if (i != 5) {
            sv7.e().k(sv7.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof v9a) {
            ((v9a) view).setAnimatedScale(f);
        } else if (view instanceof v14) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            bp5.a();
            this.C.e();
            v73 v73Var = this.m;
            v73Var.setEnterAnimationInProgress(false);
            j9a j9aVar = v73Var.i0;
            if (z) {
                v73Var.e0.m(false);
                j9aVar.invalidate();
                j9aVar.m1();
                v73Var.g0.a();
                v73Var.sendAccessibilityEvent(32);
                kd9 kd9Var = this.n;
                kd9Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i < j9aVar.getChildCount()) {
                        if (j9aVar.getChildAt(i) instanceof v9a) {
                            view = j9aVar.getChildAt(i);
                            break;
                        }
                        i++;
                    } else {
                        view = null;
                        break;
                    }
                }
                if (view != null) {
                    view.performAccessibilityAction(64, null);
                } else {
                    v73Var.performAccessibilityAction(64, null);
                }
                if (kd9Var.getPullingLeftProgress() > 0.0f) {
                    kd9Var.P0 = false;
                    ValueAnimator valueAnimator = kd9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    kd9Var.C0 = 0.0f;
                    n7a n7aVar = kd9Var.T;
                    if (n7aVar != null) {
                        n7aVar.invalidate();
                    }
                    kd9Var.invalidate();
                } else {
                    kd9Var.P0 = true;
                    ValueAnimator valueAnimator2 = kd9Var.z0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    kd9Var.C0 = 0.0f;
                    n7a n7aVar2 = kd9Var.T;
                    if (n7aVar2 != null) {
                        n7aVar2.invalidate();
                    }
                    kd9Var.invalidate();
                }
                z8a z8aVar = v73Var.j0;
                for (int i2 = 0; i2 < j9aVar.j3.size(); i2++) {
                    n9a n9aVar = (n9a) j9aVar.j3.get(i2);
                    for (int i3 = 0; i3 < n9aVar.P.size(); i3++) {
                        if (((v9a) n9aVar.P.get(i3)).b) {
                            ((v9a) n9aVar.P.get(i3)).b = false;
                            ((v9a) n9aVar.P.get(i3)).invalidate();
                            n9aVar.k();
                        }
                    }
                }
                j9aVar.invalidate();
                for (int i4 = 0; i4 < z8aVar.j3.size(); i4++) {
                    n9a n9aVar2 = (n9a) z8aVar.j3.get(i4);
                    for (int i5 = 0; i5 < n9aVar2.P.size(); i5++) {
                        if (((v9a) n9aVar2.P.get(i5)).b) {
                            ((v9a) n9aVar2.P.get(i5)).b = false;
                            ((v9a) n9aVar2.P.get(i5)).invalidate();
                            n9aVar2.k();
                        }
                    }
                }
                z8aVar.invalidate();
                i();
                this.a.invalidate();
            }
        }
    }

    public final WindowManager.LayoutParams b(boolean z) {
        int i;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        byte b = this.z;
        if (b != 0 && b != 3) {
            i = 99;
        } else {
            i = 1000;
        }
        layoutParams.type = i;
        layoutParams.softInputMode = 16;
        if (z) {
            layoutParams.flags = 65792;
        } else {
            layoutParams.flags = 65800;
        }
        layoutParams.format = -3;
        return layoutParams;
    }

    public final void c(boolean z) {
        int i;
        ?? r18;
        boolean z2;
        boolean z3;
        boolean z4;
        ValueAnimator valueAnimator;
        boolean z5;
        v73 v73Var = this.m;
        byte b = this.z;
        n7a n7aVar = this.c;
        int[] iArr = this.B;
        y73 y73Var = this.a;
        RectF rectF = this.f;
        kd9 kd9Var = this.n;
        rectF.set(kd9Var.x);
        this.e = kd9Var.E;
        int[] iArr2 = new int[2];
        if (z) {
            kd9Var.getLocationOnScreen(iArr);
        }
        n7aVar.getLocationOnScreen(iArr2);
        int M = ((iArr[1] - iArr2[1]) - bm.M(44.0f)) - bm.M(52.0f);
        if (v73Var.P0) {
            i = bm.M(26.0f);
        } else {
            i = 0;
        }
        float topOffset = kd9Var.getTopOffset() + (M - i);
        if (kd9Var.G0) {
            topOffset = (iArr[1] - iArr2[1]) - bm.M(12.0f);
        }
        if (y73Var.getMeasuredHeight() + topOffset > n7aVar.getMeasuredHeight() - bm.M(32.0f)) {
            topOffset = (n7aVar.getMeasuredHeight() - bm.M(32.0f)) - y73Var.getMeasuredHeight();
        }
        if (topOffset < bm.M(16.0f)) {
            topOffset = bm.M(16.0f);
        }
        float f = 0.0f;
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            y73Var.setTranslationX(((n7aVar.getMeasuredWidth() - y73Var.getMeasuredWidth()) / 2.0f) - bm.M(16.0f));
        } else {
            boolean z6 = true;
            if (b != 2 && b != 4) {
                y73Var.setTranslationX((iArr[0] - iArr2[0]) - bm.M(2.0f));
                r18 = z6;
            } else {
                y73Var.setTranslationX((iArr[0] - iArr2[0]) - bm.M(18.0f));
                r18 = z6;
            }
        }
        if (!z) {
            this.u = y73Var.getTranslationY();
        } else {
            this.u = topOffset;
            y73Var.setTranslationY(topOffset);
        }
        float x = (iArr[0] - iArr2[0]) - y73Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - y73Var.getY();
        this.h = y;
        rectF.offset(x, y);
        kd9Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            if (hoa.o() >= 2 && ze6.e(8200)) {
                z2 = r18;
            } else {
                z2 = false;
            }
            this.x = z2;
            this.k = false;
        } else {
            this.x = false;
            z2 = false;
        }
        if (z2) {
            z3 = r18;
            j(z3, 0.0f);
        } else {
            z3 = r18;
        }
        k();
        v73Var.setEnterAnimationInProgress(z3);
        y14 y14Var = v73Var.e0;
        if (z && this.x) {
            z4 = true;
        } else {
            z4 = false;
        }
        y14Var.m(z4);
        this.C.d();
        ValueAnimator valueAnimator2 = this.y;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.D = true;
        float f2 = this.j;
        if (b == 4) {
            if (z) {
                f = 1.0f;
            }
            valueAnimator = ValueAnimator.ofFloat(f2, f);
        } else {
            if (z) {
                f = 1.0f;
            }
            float[] fArr = {f2, f};
            ?? timeAnimator = new TimeAnimator();
            timeAnimator.a = 0;
            timeAnimator.b = 0;
            timeAnimator.setFloatValues(fArr);
            valueAnimator = timeAnimator;
        }
        this.y = valueAnimator;
        valueAnimator.addUpdateListener(new k30((byte) 3, this, z));
        if (!z) {
            i();
        }
        this.y.addListener(new a8((byte) 27, this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(f73.h);
        } else {
            boolean z7 = this.x;
            ValueAnimator valueAnimator3 = this.y;
            if (z7) {
                valueAnimator3.setDuration(450L);
                o40.p(0.5f, this.y);
            } else {
                valueAnimator3.setDuration(350L);
                this.y.setInterpolator(f73.f);
            }
        }
        y73Var.invalidate();
        h(true);
        if (!z) {
            kd9Var.P0 = true;
            kd9Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        } else {
            kd9Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator4 = this.y;
            Objects.requireNonNull(valueAnimator4);
            pe2 pe2Var = new pe2(valueAnimator4, (byte) 24);
            bp5.f = this.x;
            bp5.e = true;
            bp5.g = false;
            if (bp5.d) {
                bp5.d = false;
            }
            bp5.c = pe2Var;
        }
        HashSet hashSet = bp5.a;
        jz2 jz2Var = st5.z().p;
        if (((CountDownLatch) jz2Var.c) == null) {
            z5 = true;
            jz2Var.c = new CountDownLatch(1);
        } else {
            z5 = true;
        }
        bp5.b = z5;
        bp5.e = false;
        bp5.g = false;
    }

    public final void d() {
        if (!this.r) {
            kd9 kd9Var = this.n;
            if (kd9Var != null) {
                ValueAnimator valueAnimator = kd9Var.z0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                kd9Var.C0 = 0.0f;
                n7a n7aVar = kd9Var.T;
                if (n7aVar != null) {
                    n7aVar.invalidate();
                }
                kd9Var.invalidate();
            }
            e41.e();
            this.r = true;
            bm.w1(this.c);
            c(false);
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof gw1) {
                    ((gw1) eVar).fa(true, true);
                }
            }
        }
    }

    public final void e() {
        if (!this.r) {
            e41.e();
            this.r = true;
            n7a n7aVar = this.c;
            bm.w1(n7aVar);
            n7aVar.animate().alpha(0.0f).setDuration(150L).setListener(new x73(this, (byte) 1));
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof gw1) {
                    ((gw1) eVar).fa(true, true);
                }
            }
        }
    }

    public final void f() {
        if (this.z != 5) {
            sv7.e().k(sv7.m1, 7);
        }
        bm.f3(new t73(this, (byte) 1));
    }

    public final void h(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        v73 v73Var = this.m;
        v73Var.i0.setLayerType(i, null);
        v73Var.g0.setLayerType(i, null);
        if (this.x) {
            for (int i2 = 0; i2 < Math.min(v73Var.e0.b.getChildCount(), 16); i2++) {
                v73Var.e0.b.getChildAt(i2).setLayerType(i, null);
            }
            return;
        }
        v73Var.f0.setLayerType(i, null);
        v73Var.e0.setLayerType(i, null);
    }

    public final void i() {
        int i = 0;
        while (true) {
            v73 v73Var = this.m;
            j9a j9aVar = v73Var.i0;
            j9a j9aVar2 = v73Var.i0;
            if (i < j9aVar.getChildCount()) {
                if (j9aVar2.getChildAt(i) instanceof v9a) {
                    v9a v9aVar = (v9a) j9aVar2.getChildAt(i);
                    if (v9aVar.y != null) {
                        v9aVar.b = false;
                        v9aVar.invalidate();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void j(boolean z, float f) {
        RectF rectF;
        HashSet hashSet;
        v73 v73Var = this.m;
        float y = v73Var.getY();
        g9a g9aVar = v73Var.b0;
        float y2 = g9aVar.getY() + y;
        j9a j9aVar = v73Var.i0;
        int y3 = (int) (j9aVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = j9aVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = j9aVar.getChildAt(i);
            if (!hashSet.contains(childAt)) {
                float measuredHeight = (childAt.getMeasuredHeight() / 2.0f) + childAt.getTop() + y3;
                if (measuredHeight < rectF.bottom && measuredHeight > rectF.top && f != 0.0f) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(childAt);
                    hashSet.add(childAt);
                } else {
                    g(childAt, 0.0f);
                    z2 = true;
                }
            }
            i++;
        }
        int y4 = (int) (v73Var.e0.getY() + g9aVar.getY() + v73Var.getY());
        for (int i2 = 0; i2 < v73Var.e0.b.getChildCount(); i2++) {
            View childAt2 = v73Var.e0.b.getChildAt(i2);
            if (!hashSet.contains(childAt2)) {
                float measuredHeight2 = (childAt2.getMeasuredHeight() / 2.0f) + childAt2.getTop() + y4;
                if (measuredHeight2 < rectF.bottom && measuredHeight2 > rectF.top && f != 0.0f) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(childAt2);
                    hashSet.add(childAt2);
                } else {
                    g(childAt2, 0.0f);
                    z2 = true;
                }
            }
        }
        if (z2) {
            v73Var.l0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new fl(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new nx(this, ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(f73.h);
            } else {
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(new OvershootInterpolator(1.0f));
            }
            ofFloat.start();
        }
    }

    public final void k() {
        if (!this.x) {
            v73 v73Var = this.m;
            v73Var.g0.setAlpha(this.j);
            v73Var.i0.setAlpha(this.j);
            v73Var.j0.setAlpha(this.j);
            v73Var.e0.setAlpha(this.j);
            v73Var.f0.setAlpha(this.j);
        }
    }

    public final void l() {
        float f;
        v73 v73Var = this.m;
        g9a g9aVar = v73Var.b0;
        g9a g9aVar2 = v73Var.b0;
        boolean z = this.x;
        y73 y73Var = this.a;
        if (z) {
            f = 0.0f;
        } else {
            f = y73Var.f;
        }
        g9aVar.setTranslationX(f);
        g9aVar2.setTranslationY(y73Var.h);
        g9aVar2.setPivotX(y73Var.r);
        g9aVar2.setPivotY(y73Var.s);
        g9aVar2.setScaleX(y73Var.n);
        g9aVar2.setScaleY(y73Var.n);
    }
}
