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
public final class x93 {
    public eo0 A;
    public boolean D;
    public final w93 a;
    public final WindowManager b;
    public final pga c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final t93 m;
    public final vl9 n;
    public final ArrayList p;
    public d99 q;
    public boolean r;
    public final e s;
    public final krd t;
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
    public final pp C = new pp((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    public x93(int i, e eVar, ArrayList arrayList, HashSet hashSet, vl9 vl9Var, krd krdVar, boolean z) {
        Context context;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = krdVar;
        if (eVar != null) {
            context = eVar.getContext();
        } else {
            context = vl9Var.getContext();
        }
        Context context2 = context;
        pga pgaVar = new pga(this, context2);
        this.c = pgaVar;
        pgaVar.setOnClickListener(new t91(this, (byte) 26));
        if (i != 2 && i != 4 && i != 5 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.d = z2;
        w93 w93Var = new w93(this, context2);
        this.a = w93Var;
        boolean z4 = z2;
        int windowType = vl9Var.getWindowType();
        if (i != 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        t93 t93Var = new t93(this, eVar, context2, windowType, z3, krdVar, vl9Var, eVar);
        this.m = t93Var;
        t93Var.setOutlineProvider(new u93(this));
        t93Var.setClipToOutline(true);
        boolean z5 = vl9Var.k1;
        boolean z6 = vl9Var.l1;
        if (t93Var.P1 != z5) {
            t93Var.P1 = z5;
            t93Var.Q1 = z6;
            nia niaVar = t93Var.l0;
            if (niaVar != null) {
                niaVar.invalidate();
            }
            dia diaVar = t93Var.m0;
            if (diaVar != null) {
                diaVar.invalidate();
            }
        }
        t93Var.setOnLongPressedListener(new mgf(vl9Var, (byte) 25));
        t93Var.setOnRecentClearedListener(new Object());
        t93Var.setRecentReactions(arrayList);
        t93Var.setSelectedReactions(hashSet);
        t93Var.setDrawBackground(false);
        t93Var.q(null);
        w93Var.addView(t93Var, tzg.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            w93Var.setClipChildren(false);
            w93Var.setClipToPadding(false);
            pgaVar.setClipChildren(false);
            pgaVar.setClipToPadding(false);
            i2 = 2;
        } else {
            i2 = 16;
        }
        if (i == 5) {
            i3 = 85;
        } else {
            i3 = 48;
        }
        int i4 = i3;
        float f = i2;
        pgaVar.addView(w93Var, tzg.d(-1, -1.0f, i4, f, f, f, 16.0f));
        pgaVar.setClipChildren(false);
        if (i == 1 || (vl9Var.getDelegate() != null && vl9Var.getDelegate().F0())) {
            t93Var.setBackgroundDelegate(new eb2(this, vl9Var, (byte) 15));
        }
        if (z4) {
            ((ViewGroup) vl9Var.getParent()).addView(pgaVar);
        } else {
            WindowManager.LayoutParams b = b(false);
            WindowManager windowManager = an.X(context2).getWindowManager();
            this.b = windowManager;
            an.x3(windowManager, pgaVar, b);
            windowManager.addView(pgaVar, b);
        }
        this.n = vl9Var;
        vl9Var.setOnSwitchedToLoopView(new r93(this, (byte) 0));
        vl9Var.g1 = true;
        vl9Var.invalidate();
        an.i3(new sz2(this, vl9Var, (byte) 22), 50L);
        if (i != 5) {
            e38.e().k(e38.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof zia) {
            ((zia) view).setAnimatedScale(f);
        } else if (view instanceof r54) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            tu5.a();
            this.C.e();
            t93 t93Var = this.m;
            t93Var.setEnterAnimationInProgress(false);
            nia niaVar = t93Var.l0;
            if (z) {
                t93Var.h0.m(false);
                niaVar.invalidate();
                niaVar.n1();
                t93Var.j0.a();
                t93Var.sendAccessibilityEvent(32);
                vl9 vl9Var = this.n;
                vl9Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i < niaVar.getChildCount()) {
                        if (niaVar.getChildAt(i) instanceof zia) {
                            view = niaVar.getChildAt(i);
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
                    t93Var.performAccessibilityAction(64, null);
                }
                if (vl9Var.getPullingLeftProgress() > 0.0f) {
                    vl9Var.S0 = false;
                    ValueAnimator valueAnimator = vl9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    vl9Var.F0 = 0.0f;
                    pga pgaVar = vl9Var.W;
                    if (pgaVar != null) {
                        pgaVar.invalidate();
                    }
                    vl9Var.invalidate();
                } else {
                    vl9Var.S0 = true;
                    ValueAnimator valueAnimator2 = vl9Var.C0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    vl9Var.F0 = 0.0f;
                    pga pgaVar2 = vl9Var.W;
                    if (pgaVar2 != null) {
                        pgaVar2.invalidate();
                    }
                    vl9Var.invalidate();
                }
                dia diaVar = t93Var.m0;
                for (int i2 = 0; i2 < niaVar.i3.size(); i2++) {
                    ArrayList arrayList = (ArrayList) niaVar.i3.valueAt(i2);
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (((zia) arrayList.get(i3)).b) {
                            ((zia) arrayList.get(i3)).b = false;
                            ((zia) arrayList.get(i3)).invalidate();
                        }
                    }
                }
                niaVar.invalidate();
                for (int i4 = 0; i4 < diaVar.i3.size(); i4++) {
                    ArrayList arrayList2 = (ArrayList) diaVar.i3.valueAt(i4);
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        if (((zia) arrayList2.get(i5)).b) {
                            ((zia) arrayList2.get(i5)).b = false;
                            ((zia) arrayList2.get(i5)).invalidate();
                        }
                    }
                }
                diaVar.invalidate();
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
        t93 t93Var = this.m;
        byte b = this.z;
        pga pgaVar = this.c;
        int[] iArr = this.B;
        w93 w93Var = this.a;
        RectF rectF = this.f;
        vl9 vl9Var = this.n;
        rectF.set(vl9Var.x);
        this.e = vl9Var.H;
        int[] iArr2 = new int[2];
        if (z) {
            vl9Var.getLocationOnScreen(iArr);
        }
        pgaVar.getLocationOnScreen(iArr2);
        int M = ((iArr[1] - iArr2[1]) - an.M(44.0f)) - an.M(52.0f);
        if (t93Var.S0) {
            i = an.M(26.0f);
        } else {
            i = 0;
        }
        float topOffset = vl9Var.getTopOffset() + (M - i);
        if (vl9Var.J0) {
            topOffset = (iArr[1] - iArr2[1]) - an.M(12.0f);
        }
        if (w93Var.getMeasuredHeight() + topOffset > pgaVar.getMeasuredHeight() - an.M(32.0f)) {
            topOffset = (pgaVar.getMeasuredHeight() - an.M(32.0f)) - w93Var.getMeasuredHeight();
        }
        if (topOffset < an.M(16.0f)) {
            topOffset = an.M(16.0f);
        }
        float f = 0.0f;
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            w93Var.setTranslationX(((pgaVar.getMeasuredWidth() - w93Var.getMeasuredWidth()) / 2.0f) - an.M(16.0f));
        } else {
            boolean z6 = true;
            if (b != 2 && b != 4) {
                w93Var.setTranslationX((iArr[0] - iArr2[0]) - an.M(2.0f));
                r18 = z6;
            } else {
                w93Var.setTranslationX((iArr[0] - iArr2[0]) - an.M(18.0f));
                r18 = z6;
            }
        }
        if (!z) {
            this.u = w93Var.getTranslationY();
        } else {
            this.u = topOffset;
            w93Var.setTranslationY(topOffset);
        }
        float x = (iArr[0] - iArr2[0]) - w93Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - w93Var.getY();
        this.h = y;
        rectF.offset(x, y);
        vl9Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            if (pxa.o() >= 2 && il6.e(8200)) {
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
        t93Var.setEnterAnimationInProgress(z3);
        u54 u54Var = t93Var.h0;
        if (z && this.x) {
            z4 = true;
        } else {
            z4 = false;
        }
        u54Var.m(z4);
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
        valueAnimator.addUpdateListener(new t40((byte) 3, this, z));
        if (!z) {
            i();
        }
        this.y.addListener(new a8((byte) 26, this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(d93.h);
        } else {
            boolean z7 = this.x;
            ValueAnimator valueAnimator3 = this.y;
            if (z7) {
                valueAnimator3.setDuration(450L);
                w50.p(0.5f, this.y);
            } else {
                valueAnimator3.setDuration(350L);
                this.y.setInterpolator(d93.f);
            }
        }
        w93Var.invalidate();
        h(true);
        if (!z) {
            vl9Var.S0 = true;
            vl9Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        } else {
            vl9Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator4 = this.y;
            Objects.requireNonNull(valueAnimator4);
            xc2 xc2Var = new xc2(valueAnimator4, (byte) 26);
            tu5.f = this.x;
            tu5.e = true;
            tu5.g = false;
            if (tu5.d) {
                tu5.d = false;
            }
            tu5.c = xc2Var;
        }
        HashSet hashSet = tu5.a;
        i13 i13Var = nz5.z().p;
        if (((CountDownLatch) i13Var.c) == null) {
            z5 = true;
            i13Var.c = new CountDownLatch(1);
        } else {
            z5 = true;
        }
        tu5.b = z5;
        tu5.e = false;
        tu5.g = false;
    }

    public final void d() {
        if (!this.r) {
            vl9 vl9Var = this.n;
            if (vl9Var != null) {
                ValueAnimator valueAnimator = vl9Var.C0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                vl9Var.F0 = 0.0f;
                pga pgaVar = vl9Var.W;
                if (pgaVar != null) {
                    pgaVar.invalidate();
                }
                vl9Var.invalidate();
            }
            q51.e();
            this.r = true;
            an.x1(this.c);
            c(false);
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof rx1) {
                    ((rx1) eVar).ta(true, true);
                }
            }
        }
    }

    public final void e() {
        if (!this.r) {
            q51.e();
            this.r = true;
            pga pgaVar = this.c;
            an.x1(pgaVar);
            pgaVar.animate().alpha(0.0f).setDuration(150L).setListener(new v93(this, (byte) 1));
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof rx1) {
                    ((rx1) eVar).ta(true, true);
                }
            }
        }
    }

    public final void f() {
        if (this.z != 5) {
            e38.e().k(e38.m1, 7);
        }
        an.h3(new r93(this, (byte) 1));
    }

    public final void h(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        t93 t93Var = this.m;
        t93Var.l0.setLayerType(i, null);
        t93Var.j0.setLayerType(i, null);
        if (this.x) {
            for (int i2 = 0; i2 < Math.min(t93Var.h0.b.getChildCount(), 16); i2++) {
                t93Var.h0.b.getChildAt(i2).setLayerType(i, null);
            }
            return;
        }
        t93Var.i0.setLayerType(i, null);
        t93Var.h0.setLayerType(i, null);
    }

    public final void i() {
        int i = 0;
        while (true) {
            t93 t93Var = this.m;
            nia niaVar = t93Var.l0;
            nia niaVar2 = t93Var.l0;
            if (i < niaVar.getChildCount()) {
                if (niaVar2.getChildAt(i) instanceof zia) {
                    zia ziaVar = (zia) niaVar2.getChildAt(i);
                    if (ziaVar.x != null) {
                        ziaVar.b = false;
                        ziaVar.invalidate();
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
        t93 t93Var = this.m;
        float y = t93Var.getY();
        kia kiaVar = t93Var.e0;
        float y2 = kiaVar.getY() + y;
        nia niaVar = t93Var.l0;
        int y3 = (int) (niaVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = niaVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = niaVar.getChildAt(i);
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
        int y4 = (int) (t93Var.h0.getY() + kiaVar.getY() + t93Var.getY());
        for (int i2 = 0; i2 < t93Var.h0.b.getChildCount(); i2++) {
            View childAt2 = t93Var.h0.b.getChildAt(i2);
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
            t93Var.o0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new em(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new oy(this, ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(d93.h);
            } else {
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(new OvershootInterpolator(1.0f));
            }
            ofFloat.start();
        }
    }

    public final void k() {
        if (!this.x) {
            t93 t93Var = this.m;
            t93Var.j0.setAlpha(this.j);
            t93Var.l0.setAlpha(this.j);
            t93Var.m0.setAlpha(this.j);
            t93Var.h0.setAlpha(this.j);
            t93Var.i0.setAlpha(this.j);
        }
    }

    public final void l() {
        float f;
        t93 t93Var = this.m;
        kia kiaVar = t93Var.e0;
        kia kiaVar2 = t93Var.e0;
        boolean z = this.x;
        w93 w93Var = this.a;
        if (z) {
            f = 0.0f;
        } else {
            f = w93Var.f;
        }
        kiaVar.setTranslationX(f);
        kiaVar2.setTranslationY(w93Var.h);
        kiaVar2.setPivotX(w93Var.r);
        kiaVar2.setPivotY(w93Var.s);
        kiaVar2.setScaleX(w93Var.n);
        kiaVar2.setScaleY(w93Var.n);
    }
}
