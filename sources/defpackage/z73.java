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
    public final j7a c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final v73 m;
    public final gd9 n;
    public final ArrayList p;
    public f49 q;
    public boolean r;
    public final e s;
    public final rxb t;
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

    public z73(int i, e eVar, ArrayList arrayList, HashSet hashSet, gd9 gd9Var, rxb rxbVar, boolean z) {
        Context context;
        boolean z2;
        boolean z3;
        int i2;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = rxbVar;
        if (eVar != null) {
            context = eVar.getContext();
        } else {
            context = gd9Var.getContext();
        }
        Context context2 = context;
        j7a j7aVar = new j7a(this, context2);
        this.c = j7aVar;
        j7aVar.setOnClickListener(new x81(this, (byte) 25));
        if (i != 2 && i != 4 && i != 5 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.d = z2;
        y73 y73Var = new y73(this, context2);
        this.a = y73Var;
        boolean z4 = z2;
        int windowType = gd9Var.getWindowType();
        if (i != 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        v73 v73Var = new v73(this, eVar, context2, windowType, z3, rxbVar, gd9Var, eVar);
        this.m = v73Var;
        v73Var.setOutlineProvider(new w73(this));
        v73Var.setClipToOutline(true);
        boolean z5 = gd9Var.h1;
        boolean z6 = gd9Var.i1;
        if (v73Var.M1 != z5) {
            v73Var.M1 = z5;
            v73Var.N1 = z6;
            f9a f9aVar = v73Var.i0;
            if (f9aVar != null) {
                f9aVar.invalidate();
            }
            v8a v8aVar = v73Var.j0;
            if (v8aVar != null) {
                v8aVar.invalidate();
            }
        }
        v73Var.setOnLongPressedListener(new pv2(gd9Var));
        int i3 = 16;
        v73Var.setOnRecentClearedListener(new ukf((byte) 16));
        v73Var.setRecentReactions(arrayList);
        v73Var.setSelectedReactions(hashSet);
        v73Var.setDrawBackground(false);
        v73Var.r(null);
        y73Var.addView(v73Var, x2f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            y73Var.setClipChildren(false);
            y73Var.setClipToPadding(false);
            j7aVar.setClipChildren(false);
            j7aVar.setClipToPadding(false);
            i3 = 2;
        }
        if (i == 5) {
            i2 = 85;
        } else {
            i2 = 48;
        }
        int i4 = i2;
        float f = i3;
        j7aVar.addView(y73Var, x2f.d(-1, -1.0f, i4, f, f, f, 16.0f));
        j7aVar.setClipChildren(false);
        if (i == 1 || (gd9Var.getDelegate() != null && gd9Var.getDelegate().x())) {
            v73Var.setBackgroundDelegate(new l92(this, gd9Var, (byte) 15));
        }
        if (z4) {
            ((ViewGroup) gd9Var.getParent()).addView(j7aVar);
        } else {
            WindowManager.LayoutParams b = b(false);
            WindowManager windowManager = bm.X(context2).getWindowManager();
            this.b = windowManager;
            bm.v3(windowManager, j7aVar, b);
            windowManager.addView(j7aVar, b);
        }
        this.n = gd9Var;
        gd9Var.setOnSwitchedToLoopView(new t73(this, (byte) 0));
        gd9Var.d1 = true;
        gd9Var.invalidate();
        bm.g3(new ty2(this, gd9Var, (byte) 20), 50L);
        if (i != 5) {
            ov7.e().k(ov7.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof r9a) {
            ((r9a) view).setAnimatedScale(f);
        } else if (view instanceof s14) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            yo5.a();
            this.C.e();
            v73 v73Var = this.m;
            v73Var.setEnterAnimationInProgress(false);
            f9a f9aVar = v73Var.i0;
            if (z) {
                v73Var.e0.m(false);
                f9aVar.invalidate();
                f9aVar.m1();
                v73Var.g0.a();
                v73Var.sendAccessibilityEvent(32);
                gd9 gd9Var = this.n;
                gd9Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i < f9aVar.getChildCount()) {
                        if (f9aVar.getChildAt(i) instanceof r9a) {
                            view = f9aVar.getChildAt(i);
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
                if (gd9Var.getPullingLeftProgress() > 0.0f) {
                    gd9Var.P0 = false;
                    ValueAnimator valueAnimator = gd9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    gd9Var.C0 = 0.0f;
                    j7a j7aVar = gd9Var.T;
                    if (j7aVar != null) {
                        j7aVar.invalidate();
                    }
                    gd9Var.invalidate();
                } else {
                    gd9Var.P0 = true;
                    ValueAnimator valueAnimator2 = gd9Var.z0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    gd9Var.C0 = 0.0f;
                    j7a j7aVar2 = gd9Var.T;
                    if (j7aVar2 != null) {
                        j7aVar2.invalidate();
                    }
                    gd9Var.invalidate();
                }
                v8a v8aVar = v73Var.j0;
                for (int i2 = 0; i2 < f9aVar.j3.size(); i2++) {
                    j9a j9aVar = (j9a) f9aVar.j3.get(i2);
                    for (int i3 = 0; i3 < j9aVar.P.size(); i3++) {
                        if (((r9a) j9aVar.P.get(i3)).b) {
                            ((r9a) j9aVar.P.get(i3)).b = false;
                            ((r9a) j9aVar.P.get(i3)).invalidate();
                            j9aVar.k();
                        }
                    }
                }
                f9aVar.invalidate();
                for (int i4 = 0; i4 < v8aVar.j3.size(); i4++) {
                    j9a j9aVar2 = (j9a) v8aVar.j3.get(i4);
                    for (int i5 = 0; i5 < j9aVar2.P.size(); i5++) {
                        if (((r9a) j9aVar2.P.get(i5)).b) {
                            ((r9a) j9aVar2.P.get(i5)).b = false;
                            ((r9a) j9aVar2.P.get(i5)).invalidate();
                            j9aVar2.k();
                        }
                    }
                }
                v8aVar.invalidate();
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
        j7a j7aVar = this.c;
        int[] iArr = this.B;
        y73 y73Var = this.a;
        RectF rectF = this.f;
        gd9 gd9Var = this.n;
        rectF.set(gd9Var.x);
        this.e = gd9Var.E;
        int[] iArr2 = new int[2];
        if (z) {
            gd9Var.getLocationOnScreen(iArr);
        }
        j7aVar.getLocationOnScreen(iArr2);
        int M = ((iArr[1] - iArr2[1]) - bm.M(44.0f)) - bm.M(52.0f);
        if (v73Var.P0) {
            i = bm.M(26.0f);
        } else {
            i = 0;
        }
        float topOffset = gd9Var.getTopOffset() + (M - i);
        if (gd9Var.G0) {
            topOffset = (iArr[1] - iArr2[1]) - bm.M(12.0f);
        }
        if (y73Var.getMeasuredHeight() + topOffset > j7aVar.getMeasuredHeight() - bm.M(32.0f)) {
            topOffset = (j7aVar.getMeasuredHeight() - bm.M(32.0f)) - y73Var.getMeasuredHeight();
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
            y73Var.setTranslationX(((j7aVar.getMeasuredWidth() - y73Var.getMeasuredWidth()) / 2.0f) - bm.M(16.0f));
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
        gd9Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            if (doa.o() >= 2 && we6.e(8200)) {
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
        v14 v14Var = v73Var.e0;
        if (z && this.x) {
            z4 = true;
        } else {
            z4 = false;
        }
        v14Var.m(z4);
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
            gd9Var.P0 = true;
            gd9Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        } else {
            gd9Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator4 = this.y;
            Objects.requireNonNull(valueAnimator4);
            pe2 pe2Var = new pe2(valueAnimator4, (byte) 24);
            yo5.f = this.x;
            yo5.e = true;
            yo5.g = false;
            if (yo5.d) {
                yo5.d = false;
            }
            yo5.c = pe2Var;
        }
        HashSet hashSet = yo5.a;
        jz2 jz2Var = pt5.z().p;
        if (((CountDownLatch) jz2Var.c) == null) {
            z5 = true;
            jz2Var.c = new CountDownLatch(1);
        } else {
            z5 = true;
        }
        yo5.b = z5;
        yo5.e = false;
        yo5.g = false;
    }

    public final void d() {
        if (!this.r) {
            gd9 gd9Var = this.n;
            if (gd9Var != null) {
                ValueAnimator valueAnimator = gd9Var.z0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                gd9Var.C0 = 0.0f;
                j7a j7aVar = gd9Var.T;
                if (j7aVar != null) {
                    j7aVar.invalidate();
                }
                gd9Var.invalidate();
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
            j7a j7aVar = this.c;
            bm.w1(j7aVar);
            j7aVar.animate().alpha(0.0f).setDuration(150L).setListener(new x73(this, (byte) 1));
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
            ov7.e().k(ov7.m1, 7);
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
            f9a f9aVar = v73Var.i0;
            f9a f9aVar2 = v73Var.i0;
            if (i < f9aVar.getChildCount()) {
                if (f9aVar2.getChildAt(i) instanceof r9a) {
                    r9a r9aVar = (r9a) f9aVar2.getChildAt(i);
                    if (r9aVar.y != null) {
                        r9aVar.b = false;
                        r9aVar.invalidate();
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
        c9a c9aVar = v73Var.b0;
        float y2 = c9aVar.getY() + y;
        f9a f9aVar = v73Var.i0;
        int y3 = (int) (f9aVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = f9aVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = f9aVar.getChildAt(i);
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
        int y4 = (int) (v73Var.e0.getY() + c9aVar.getY() + v73Var.getY());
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
        c9a c9aVar = v73Var.b0;
        c9a c9aVar2 = v73Var.b0;
        boolean z = this.x;
        y73 y73Var = this.a;
        if (z) {
            f = 0.0f;
        } else {
            f = y73Var.f;
        }
        c9aVar.setTranslationX(f);
        c9aVar2.setTranslationY(y73Var.h);
        c9aVar2.setPivotX(y73Var.r);
        c9aVar2.setPivotY(y73Var.s);
        c9aVar2.setScaleX(y73Var.n);
        c9aVar2.setScaleY(y73Var.n);
    }
}
