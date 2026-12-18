package org.telegram.ui.ActionBar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.Property;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
public class ActionBarLayout extends FrameLayout implements aw5, us4 {
    public static Drawable A1;
    public static Paint B1;
    public static Drawable z1;
    public boolean A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public boolean E0;
    public long F0;
    public boolean G0;
    public a H;
    public int H0;
    public vz0 I;
    public Runnable I0;
    public rz0 J;
    public Runnable J0;
    public l6 K;
    public boolean K0;
    public e L;
    public View L0;
    public e M;
    public boolean M0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout N;
    public m6 N0;
    public AnimatorSet O;
    public float O0;
    public final DecelerateInterpolator P;
    public long P0;
    public final OvershootInterpolator Q;
    public String Q0;
    public final AccelerateDecelerateInterpolator R;
    public int R0;
    public float S;
    public sb6 S0;
    public boolean T;
    public wv5 T0;
    public boolean U;
    public final Activity U0;
    public int V;
    public final boolean V0;
    public int W;
    public boolean W0;
    public boolean X0;
    public List Y0;
    public List Z0;
    public boolean a;
    public boolean a0;
    public final Rect a1;
    public boolean b;
    public VelocityTracker b0;
    public boolean b1;
    public Window c;
    public boolean c0;
    public Runnable c1;
    public Runnable d;
    public boolean d0;
    public int d1;
    public Runnable e;
    public boolean e0;
    public boolean e1;
    public boolean f;
    public final ArrayList f0;
    private final Path f1;
    public final ArrayList g0;
    public final float[] g1;
    public boolean h;
    public final yv5 h0;
    public boolean h1;
    public sf7 i0;
    public final int[] i1;
    public sf7 j0;
    public boolean j1;
    public uw1 k0;
    public int k1;
    public final ArrayList l0;
    public final hn l1;
    public ArrayList m0;
    public boolean m1;
    public boolean n;
    public final ArrayList n0;
    public boolean n1;
    public int[] o0;
    public boolean o1;
    public int[] p0;
    public float p1;
    public int[] q0;
    public boolean q1;
    public ColorDrawable r;
    public int[] r0;
    public AnimatorSet r1;
    public b s;
    public int s0;
    public ArrayList s1;
    public xw1 t0;
    public final j6 t1;
    public AnimatorSet u0;
    public boolean u1;
    public final ro v0;
    public int v1;
    public b w;
    public float w0;
    public cod w1;
    public b x;
    public boolean x0;
    public u16 x1;
    public tw3 y;
    public i6c y0;
    public u16 y1;
    public boolean z0;

    public ActionBarLayout(Context context, boolean z) {
        super(context);
        this.P = new DecelerateInterpolator(1.5f);
        this.Q = new OvershootInterpolator(1.02f);
        this.R = new AccelerateDecelerateInterpolator();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        yv5 yv5Var = new yv5();
        yv5Var.b = new SparseIntArray();
        yv5Var.c = new int[]{j6c.lb, j6c.ob, j6c.pb, j6c.qb, j6c.Lc, j6c.nb};
        this.h0 = yv5Var;
        this.l0 = new ArrayList();
        this.n0 = new ArrayList();
        this.v0 = new ro((int[]) null);
        this.a1 = new Rect();
        this.d1 = -1;
        this.f1 = new Path();
        this.g1 = new float[8];
        this.i1 = new int[2];
        this.l1 = new hn(280L, this, i83.h);
        this.s1 = new ArrayList();
        this.t1 = new j6(this, (byte) 2);
        u16 u16Var = u16.e;
        this.x1 = u16Var;
        this.y1 = u16Var;
        this.U0 = (Activity) context;
        this.V0 = z;
        if (A1 == null) {
            A1 = getResources().getDrawable(2131231628);
            z1 = getResources().getDrawable(2131231245).mutate();
            B1 = new Paint();
        }
        l0 l0Var = new l0(this, (byte) 1);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(this, l0Var);
    }

    public static void C(ArrayList arrayList, View view) {
        if (view instanceof us4) {
            arrayList.addAll(((us4) view).H());
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                C(arrayList, viewGroup.getChildAt(i));
            }
        }
    }

    public static View r(ViewGroup viewGroup, float f, float f2) {
        View r;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                Rect rect = cm.Q;
                childAt.getHitRect(rect);
                if (!rect.contains((int) f, (int) f2)) {
                    continue;
                } else if (childAt.canScrollHorizontally(-1)) {
                    return childAt;
                } else {
                    if ((childAt instanceof ViewGroup) && (r = r((ViewGroup) childAt, f - rect.left, f2 - rect.top)) != null) {
                        return r;
                    }
                }
            }
        }
        return null;
    }

    public static boolean w(int i, int i2, int i3) {
        if (i != j6c.a5 && i != j6c.Lc && i != j6c.Ce) {
            if (i != j6c.ob && i != j6c.pb && i != j6c.qb && i != j6c.ye && i != j6c.ze && i != j6c.Ae && i != j6c.Be) {
                return true;
            }
            if (i2 != 0 && i3 != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean A() {
        if (this.n1 && this.o1) {
            return true;
        }
        return false;
    }

    public final void B() {
        for (int i = 0; i < this.Y0.size(); i++) {
            if (((e) this.Y0.get(i)).getFragmentView() != null) {
                try {
                    ((e) this.Y0.get(i)).onThemeColorsChanged();
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
    }

    public final void D(boolean z) {
        G();
        K();
        Runnable runnable = this.d;
        if (runnable != null) {
            cm.r(runnable);
            this.d = null;
        }
        AnimatorSet animatorSet = this.O;
        if (animatorSet != null) {
            if (z) {
                animatorSet.cancel();
            }
            this.O = null;
        }
        m6 m6Var = this.N0;
        if (m6Var != null) {
            cm.r(m6Var);
            this.N0 = null;
        }
        setAlpha(1.0f);
        this.s.setAlpha(1.0f);
        this.s.setScaleX(1.0f);
        this.s.setScaleY(1.0f);
        this.w.setAlpha(1.0f);
        this.w.setScaleX(1.0f);
        this.w.setScaleY(1.0f);
    }

    public final void E() {
        z2b z2bVar;
        a aVar;
        if (!this.e0 && !this.U && !h() && !this.Y0.isEmpty()) {
            yl5 yl5Var = yl5.i0;
            if (yl5Var != null && yl5Var.y) {
                yl5Var.f(false);
                return;
            }
            if (!g0() && (aVar = this.H) != null && !aVar.B()) {
                a aVar2 = this.H;
                if (aVar2.r0) {
                    aVar2.r(true);
                    return;
                }
            }
            e eVar = (e) fr1.n(1, this.Y0);
            if (g0() || (z2bVar = eVar.simpleActionBar) == null || !z2bVar.Q()) {
                l6 l6Var = this.K;
                if ((l6Var == null || l6Var.onBackPressed(true)) && ((e) fr1.n(1, this.Y0)).onBackPressed(true) && !this.Y0.isEmpty()) {
                    j(true, false);
                }
            }
        }
    }

    public final boolean F(float r6, float r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ActionBar.ActionBarLayout.F(float, float):boolean");
    }

    public final void G() {
        if (this.d0 && this.I0 != null) {
            AnimatorSet animatorSet = this.O;
            if (animatorSet != null) {
                this.O = null;
                animatorSet.cancel();
            }
            this.d0 = false;
            this.e0 = false;
            this.F0 = 0L;
            this.L = null;
            this.M = null;
            Runnable runnable = this.I0;
            this.I0 = null;
            if (runnable != null) {
                runnable.run();
            }
            g();
            g();
        }
    }

    @Override
    public final List H() {
        e lastFragment = getLastFragment();
        if (lastFragment != null) {
            ArrayList arrayList = new ArrayList();
            if (lastFragment instanceof us4) {
                arrayList.addAll(((us4) lastFragment).H());
            }
            C(arrayList, lastFragment.getFragmentView());
            return arrayList;
        }
        return Collections.EMPTY_LIST;
    }

    public final void I(String str) {
        Runnable runnable = this.c1;
        if (runnable != null) {
            runnable.run();
        }
        ArrayList arrayList = py5.z().f;
        for (int i = 0; i < arrayList.size(); i++) {
            ((gn) arrayList.get(i)).A0 = 0;
        }
        f(str);
    }

    public final void J() {
        for (e eVar : this.Y0) {
            eVar.onLowMemory();
        }
    }

    public final void K() {
        Runnable runnable;
        if (this.d0 && (runnable = this.J0) != null) {
            this.d0 = false;
            this.e0 = false;
            this.F0 = 0L;
            this.L = null;
            this.M = null;
            this.J0 = null;
            runnable.run();
            g();
        }
    }

    public final void L() {
        if (!this.Y0.isEmpty()) {
            ((e) fr1.n(1, this.Y0)).onPause();
        }
        l6 l6Var = this.K;
        if (l6Var != null) {
            l6Var.onPause();
        }
    }

    public final void M() {
        if (!this.Y0.isEmpty()) {
            ((e) fr1.n(1, this.Y0)).onResume();
        }
        l6 l6Var = this.K;
        if (l6Var != null) {
            l6Var.onResume();
        }
    }

    public final void N(boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        List list = this.Y0;
        if (!z) {
            if (list.size() < 2) {
                f("onSlideAnimationEnd exit");
                return;
            }
            e eVar = (e) fr1.n(1, this.Y0);
            eVar.prepareFragmentToSlide(true, false);
            eVar.onPause();
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
            List list2 = this.Y0;
            list2.remove(list2.size() - 1);
            I("onSlideAnimationEnd");
            b bVar = this.s;
            bVar.setAlpha(1.0f);
            b bVar2 = this.w;
            this.s = bVar2;
            this.w = bVar;
            bringChildToFront(bVar2);
            View view = this.x;
            if (view != null) {
                bringChildToFront(view);
            }
            if (this.Y0.size() > 0) {
                e eVar2 = (e) fr1.n(1, this.Y0);
                this.H = eVar2.actionBar;
                eVar2.onResume();
                eVar2.onBecomeFullyVisible();
                eVar2.prepareFragmentToSlide(false, false);
            }
        } else if (list.size() >= 2) {
            ((e) fr1.n(1, this.Y0)).prepareFragmentToSlide(true, false);
            e eVar3 = (e) fr1.n(2, this.Y0);
            eVar3.prepareFragmentToSlide(false, false);
            eVar3.onPause();
            View view2 = eVar3.fragmentView;
            if (view2 != null && (viewGroup2 = (ViewGroup) view2.getParent()) != null) {
                eVar3.onRemoveFromParent();
                viewGroup2.removeViewInLayout(eVar3.fragmentView);
            }
            a aVar = eVar3.actionBar;
            if (aVar != null && aVar.O && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                viewGroup.removeViewInLayout(eVar3.actionBar);
            }
            eVar3.detachSheets();
        }
        this.w.setVisibility(4);
        this.U = false;
        this.a0 = false;
        this.s.setTranslationX(0.0f);
        this.w.setTranslationX(0.0f);
        this.s.setLayerType(0, null);
        setInnerTranslationX(0.0f);
    }

    public final void O(Canvas canvas, ViewGroup viewGroup) {
        if (this.I != null && getHeight() < viewGroup.getHeight()) {
            canvas.save();
            canvas.translate(this.I.getX() + getX(), this.I.getY() + getY());
            this.I.draw(canvas);
            canvas.restore();
        }
    }

    public final void P() {
        this.T = false;
        this.U = true;
        this.w.setVisibility(0);
        this.c0 = false;
        e eVar = (e) fr1.n(2, this.Y0);
        View view = eVar.fragmentView;
        if (view == null && (view = eVar.performCreateView(this.U0)) != null && eVar.isSupportEdgeToEdge() && eVar.drawEdgeNavigationBar()) {
            i6 i6Var = new i6(eVar, (byte) 0);
            WeakHashMap weakHashMap = c2d.a;
            u1d.i(view, i6Var);
            this.w.invalidate();
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            eVar.onRemoveFromParent();
            viewGroup.removeView(view);
        }
        this.w.addView(view);
        this.w.setShouldHandleBottomInsets(eVar.getEdgeToEdgeSupportMode());
        this.w.setDrawNavigationBar(eVar.drawEdgeNavigationBar());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = 0;
        layoutParams.topMargin = 0;
        view.setLayoutParams(layoutParams);
        a aVar = eVar.actionBar;
        if (aVar != null && aVar.O) {
            cm.E2(aVar);
            if (this.M0) {
                eVar.actionBar.setOccupyStatusBar(false);
            }
            this.w.addView(eVar.actionBar);
        }
        eVar.setTitleOverlayTextIfActionBarAttached(this.Q0, this.R0, this.S0);
        eVar.attachSheets(this.w);
        if (!eVar.hasOwnBackground && view.getBackground() == null) {
            m7c.h(j6c.X5, null, view);
        }
        eVar.onResume();
        if (this.u0 != null) {
            this.m0 = eVar.getThemeDescriptions();
        }
        this.s.setLayerType(2, null);
        ((e) fr1.n(1, this.Y0)).prepareFragmentToSlide(true, true);
        eVar.prepareFragmentToSlide(false, true);
    }

    public final boolean Q(defpackage.xv5 r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ActionBar.ActionBarLayout.Q(xv5):boolean");
    }

    public final boolean R(e eVar) {
        return Q(new xv5(eVar));
    }

    public final boolean S(e eVar, boolean z) {
        xv5 xv5Var = new xv5(eVar);
        xv5Var.b = z;
        return Q(xv5Var);
    }

    public final boolean T(e eVar, boolean z, boolean z2) {
        xv5 xv5Var = new xv5(eVar);
        xv5Var.b = z;
        xv5Var.c = z2;
        xv5Var.d = true;
        xv5Var.e = false;
        return Q(xv5Var);
    }

    public final void U(e eVar, boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (eVar == null) {
            return;
        }
        eVar.onBecomeFullyHidden();
        eVar.onPause();
        if (z) {
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
            this.Y0.remove(eVar);
            I("presentFragmentInternalRemoveOld");
        } else {
            View view = eVar.fragmentView;
            if (view != null && (viewGroup2 = (ViewGroup) view.getParent()) != null) {
                eVar.onRemoveFromParent();
                try {
                    viewGroup2.removeViewInLayout(eVar.fragmentView);
                } catch (Exception e) {
                    pj4.g(e, true);
                    try {
                        viewGroup2.removeView(eVar.fragmentView);
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                    }
                }
            }
            a aVar = eVar.actionBar;
            if (aVar != null && aVar.O && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                viewGroup.removeViewInLayout(eVar.actionBar);
            }
            eVar.detachSheets();
        }
        this.w.setVisibility(4);
    }

    public final void V(boolean z, boolean z2) {
        if (!this.d0 && !this.U) {
            int size = this.Y0.size();
            if (!z) {
                size--;
            }
            if (this.h) {
                size--;
            }
            for (int i = 0; i < size; i++) {
                ((e) this.Y0.get(i)).clearViews();
                ((e) this.Y0.get(i)).setParentLayout(this);
            }
            wv5 wv5Var = this.T0;
            if (wv5Var != null) {
                wv5Var.b(this, z);
            }
            if (z2) {
                d0();
                return;
            }
            return;
        }
        this.C0 = true;
        this.D0 = z;
        this.E0 = z2;
    }

    public final void W() {
        V(true, true);
    }

    public final void X() {
        this.s.removeAllViews();
        this.w.removeAllViews();
        this.H = null;
        this.L = null;
        this.M = null;
    }

    public final void Y() {
        while (this.Y0.size() > 0) {
            c0((e) this.Y0.get(0), false);
        }
        View view = this.L0;
        if (view != null) {
            view.animate().alpha(0.0f).setDuration(180L).withEndAction(new j6(this, (byte) 5)).start();
        }
    }

    public final void Z(int i) {
        if (i >= 0 && i < getFragmentStack().size()) {
            b0((e) getFragmentStack().get(i), false);
        }
    }

    public final void a(ArrayList arrayList) {
        if (arrayList != null) {
            int[] iArr = new int[arrayList.size()];
            this.g0.add(iArr);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                iArr[i] = ((o7c) arrayList.get(i)).c();
            }
        }
    }

    public final void a0(e eVar) {
        b0(eVar, false);
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        cod codVar = this.w1;
        if (codVar != null) {
            m(view, codVar);
        }
    }

    public final boolean b(int i, e eVar) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        e j0 = nw0.j0(eVar);
        wv5 wv5Var = this.T0;
        if ((wv5Var != null && !wv5Var.h(j0, this)) || !j0.onFragmentCreate() || this.Y0.contains(j0)) {
            return false;
        }
        j0.setParentLayout(this);
        Activity activity = this.U0;
        if (i != -1 && i != -2) {
            if (i == -3) {
                View view = j0.fragmentView;
                if (view == null) {
                    view = j0.performCreateView(activity);
                    if (view != null && j0.isSupportEdgeToEdge() && j0.drawEdgeNavigationBar()) {
                        i6 i6Var = new i6(j0, (byte) 0);
                        WeakHashMap weakHashMap = c2d.a;
                        u1d.i(view, i6Var);
                        this.s.invalidate();
                    }
                } else {
                    ViewGroup viewGroup3 = (ViewGroup) view.getParent();
                    if (viewGroup3 != null) {
                        j0.onRemoveFromParent();
                        viewGroup3.removeView(view);
                    }
                }
                if (!j0.hasOwnBackground && view.getBackground() == null) {
                    m7c.h(j6c.X5, null, view);
                }
                b bVar = this.s;
                bVar.addView(view, Utilities.j(0, bVar.getChildCount(), 0), zdf.c(-1.0f, -1));
                this.s.setShouldHandleBottomInsets(j0.getEdgeToEdgeSupportMode());
                this.s.setDrawNavigationBar(j0.drawEdgeNavigationBar());
                a aVar = j0.actionBar;
                if (aVar != null && aVar.O) {
                    if (this.M0) {
                        aVar.setOccupyStatusBar(false);
                    }
                    ViewGroup viewGroup4 = (ViewGroup) j0.actionBar.getParent();
                    if (viewGroup4 != null) {
                        viewGroup4.removeView(j0.actionBar);
                    }
                    this.s.addView(j0.actionBar);
                }
                j0.setTitleOverlayTextIfActionBarAttached(this.Q0, this.R0, this.S0);
                j0.attachSheets(this.s);
                i = 0;
            }
            this.Y0.add(i, j0);
            I("addFragmentToStack");
        } else {
            if (!this.Y0.isEmpty()) {
                e eVar2 = (e) fr1.n(1, this.Y0);
                eVar2.onPause();
                a aVar2 = eVar2.actionBar;
                if (aVar2 != null && aVar2.O && (viewGroup2 = (ViewGroup) aVar2.getParent()) != null) {
                    viewGroup2.removeView(eVar2.actionBar);
                }
                View view2 = eVar2.fragmentView;
                if (view2 != null && (viewGroup = (ViewGroup) view2.getParent()) != null) {
                    eVar2.onRemoveFromParent();
                    viewGroup.removeView(eVar2.fragmentView);
                }
                eVar2.detachSheets();
            }
            this.Y0.add(j0);
            if (i != -2) {
                View view3 = j0.fragmentView;
                if (view3 == null) {
                    view3 = j0.performCreateView(activity);
                    if (view3 != null && j0.isSupportEdgeToEdge() && j0.drawEdgeNavigationBar()) {
                        i6 i6Var2 = new i6(j0, (byte) 0);
                        WeakHashMap weakHashMap2 = c2d.a;
                        u1d.i(view3, i6Var2);
                        this.s.invalidate();
                    }
                } else {
                    ViewGroup viewGroup5 = (ViewGroup) view3.getParent();
                    if (viewGroup5 != null) {
                        j0.onRemoveFromParent();
                        viewGroup5.removeView(view3);
                    }
                }
                if (!j0.hasOwnBackground && view3.getBackground() == null) {
                    m7c.h(j6c.X5, null, view3);
                }
                this.s.addView(view3, zdf.c(-1.0f, -1));
                this.s.setShouldHandleBottomInsets(j0.getEdgeToEdgeSupportMode());
                this.s.setDrawNavigationBar(j0.drawEdgeNavigationBar());
                a aVar3 = j0.actionBar;
                if (aVar3 != null && aVar3.O) {
                    if (this.M0) {
                        aVar3.setOccupyStatusBar(false);
                    }
                    ViewGroup viewGroup6 = (ViewGroup) j0.actionBar.getParent();
                    if (viewGroup6 != null) {
                        viewGroup6.removeView(j0.actionBar);
                    }
                    this.s.addView(j0.actionBar);
                }
                j0.setTitleOverlayTextIfActionBarAttached(this.Q0, this.R0, this.S0);
                j0.attachSheets(this.s);
                j0.onResume();
                j0.onTransitionAnimationEnd(false, true);
                j0.onTransitionAnimationEnd(true, true);
                j0.onBecomeFullyVisible();
            }
            I("addFragmentToStack " + i);
        }
        if (!this.K0) {
            setVisibility(0);
            View view4 = this.L0;
            if (view4 != null) {
                view4.setVisibility(0);
            }
        }
        return true;
    }

    public final void b0(e eVar, boolean z) {
        boolean z2 = true;
        if ((this.Y0.size() > 0 && fr1.n(1, this.Y0) == eVar) || (this.Y0.size() > 1 && fr1.n(2, this.Y0) == eVar)) {
            K();
            G();
        }
        f("removeFragmentFromStack " + z);
        if (this.K0 && this.Y0.size() == 1 && cm.R1()) {
            j(true, false);
            return;
        }
        if (this.T0 != null && this.Y0.size() == 1 && cm.R1()) {
            this.T0.k(this);
        }
        if (!eVar.allowFinishFragmentInsteadOfRemoveFromStack() || z) {
            z2 = false;
        }
        c0(eVar, z2);
    }

    public final void c(ArrayList arrayList) {
        if (arrayList != null) {
            this.l0.add(arrayList);
            int[] iArr = new int[arrayList.size()];
            this.f0.add(iArr);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                o7c o7cVar = (o7c) arrayList.get(i);
                iArr[i] = o7cVar.c();
                n7c n7cVar = o7cVar.g;
                o7cVar.g = null;
                if (n7cVar != null) {
                    ArrayList arrayList2 = this.n0;
                    if (!arrayList2.contains(n7cVar)) {
                        arrayList2.add(n7cVar);
                    }
                }
            }
        }
    }

    public final void c0(e eVar, boolean z) {
        if (!this.Y0.contains(eVar)) {
            return;
        }
        if (z && fr1.n(1, this.Y0) == eVar) {
            eVar.finishFragment();
        } else if (fr1.n(1, this.Y0) == eVar && this.Y0.size() > 1) {
            eVar.finishFragment(false);
        } else {
            eVar.onPause();
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
            this.Y0.remove(eVar);
            I("removeFragmentFromStackInternal " + z);
        }
    }

    public final void d(boolean z) {
        e eVar;
        int i;
        Animator customSlideTransition;
        int i2;
        int i3;
        if (!this.Y0.isEmpty()) {
            eVar = (e) fr1.n(1, this.Y0);
        } else {
            eVar = null;
        }
        if (eVar == null) {
            return;
        }
        float x = this.s.getX();
        AnimatorSet animatorSet = new AnimatorSet();
        boolean shouldOverrideSlideTransition = eVar.shouldOverrideSlideTransition(false, z);
        b bVar = this.s;
        Property property = View.TRANSLATION_X;
        if (!z) {
            x = Math.abs(bVar.getMeasuredWidth() - x);
            int measuredWidth = (int) ((200.0f / this.s.getMeasuredWidth()) * x);
            if (A()) {
                i2 = 380;
            } else {
                i2 = 50;
            }
            int max = Math.max(measuredWidth, i2);
            if (!shouldOverrideSlideTransition) {
                b bVar2 = this.s;
                int measuredWidth2 = bVar2.getMeasuredWidth();
                if (this.n1) {
                    i3 = cm.M(56.0f);
                } else {
                    i3 = 0;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(bVar2, property, measuredWidth2 + i3);
                long j = max;
                animatorSet.playTogether(ofFloat.setDuration(j), ObjectAnimator.ofFloat(this, "innerTranslationX", this.s.getMeasuredWidth()).setDuration(j));
                if (A()) {
                    animatorSet.setInterpolator(i83.h);
                }
            }
        } else {
            int measuredWidth3 = (int) ((320.0f / bVar.getMeasuredWidth()) * x);
            if (A()) {
                i = 320;
            } else {
                i = 120;
            }
            int max2 = Math.max(measuredWidth3, i);
            if (!shouldOverrideSlideTransition) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.s, property, 0.0f);
                long j2 = max2;
                animatorSet.playTogether(ofFloat2.setDuration(j2), ObjectAnimator.ofFloat(this, "innerTranslationX", 0.0f).setDuration(j2));
                if (A()) {
                    animatorSet.setInterpolator(i83.h);
                }
            }
        }
        Animator customSlideTransition2 = eVar.getCustomSlideTransition(false, z, x);
        if (customSlideTransition2 != null) {
            animatorSet.playTogether(customSlideTransition2);
        }
        e eVar2 = (e) fr1.n(2, this.Y0);
        if (eVar2 != null && (customSlideTransition = eVar2.getCustomSlideTransition(false, z, x)) != null) {
            animatorSet.playTogether(customSlideTransition);
        }
        animatorSet.addListener(new y5(this, z));
        this.r1 = animatorSet;
        animatorSet.start();
        this.a0 = true;
    }

    public final void d0() {
        List list;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (!this.Y0.isEmpty()) {
            int size = this.Y0.size() - 1;
            if (!this.Y0.isEmpty()) {
                if (this.Y0.isEmpty() || this.Y0.size() - 1 != size || ((e) this.Y0.get(size)).fragmentView == null) {
                    int i = 0;
                    while (true) {
                        list = this.Y0;
                        if (i >= size) {
                            break;
                        }
                        e eVar = (e) list.get(i);
                        a aVar = eVar.actionBar;
                        if (aVar != null && aVar.O && (viewGroup2 = (ViewGroup) aVar.getParent()) != null) {
                            viewGroup2.removeView(eVar.actionBar);
                        }
                        View view = eVar.fragmentView;
                        if (view != null && (viewGroup = (ViewGroup) view.getParent()) != null) {
                            eVar.onPause();
                            eVar.onRemoveFromParent();
                            viewGroup.removeView(eVar.fragmentView);
                        }
                        i++;
                    }
                    e eVar2 = (e) list.get(size);
                    eVar2.setParentLayout(this);
                    View view2 = eVar2.fragmentView;
                    if (view2 == null) {
                        view2 = eVar2.performCreateView(this.U0);
                        if (view2 != null && eVar2.isSupportEdgeToEdge() && eVar2.drawEdgeNavigationBar()) {
                            i6 i6Var = new i6(eVar2, (byte) 0);
                            WeakHashMap weakHashMap = c2d.a;
                            u1d.i(view2, i6Var);
                            this.s.invalidate();
                        }
                    } else {
                        ViewGroup viewGroup3 = (ViewGroup) view2.getParent();
                        if (viewGroup3 != null) {
                            eVar2.onRemoveFromParent();
                            viewGroup3.removeView(view2);
                        }
                    }
                    this.s.addView(view2, zdf.c(-1.0f, -1));
                    this.s.setShouldHandleBottomInsets(eVar2.getEdgeToEdgeSupportMode());
                    this.s.setDrawNavigationBar(eVar2.drawEdgeNavigationBar());
                    a aVar2 = eVar2.actionBar;
                    if (aVar2 != null && aVar2.O) {
                        if (this.M0) {
                            aVar2.setOccupyStatusBar(false);
                        }
                        cm.E2(eVar2.actionBar);
                        this.s.addView(eVar2.actionBar);
                    }
                    eVar2.setTitleOverlayTextIfActionBarAttached(this.Q0, this.R0, this.S0);
                    eVar2.attachSheets(this.s);
                    eVar2.onResume();
                    eVar2.onBecomeFullyVisible();
                    this.H = eVar2.actionBar;
                    if (!eVar2.hasOwnBackground && view2.getBackground() == null) {
                        m7c.h(j6c.X5, null, view2);
                    }
                }
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.I != null && t(true) > 0) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, getHeight() - (this.I.getMeasuredHeight() + this.x1.d), getWidth(), getHeight(), this.I.getBackgroundPaint());
        } else {
            canvas2 = canvas;
        }
        this.e1 = true;
        if (this.W0) {
            canvas2.save();
            float M = cm.M(24.0f);
            RectF rectF = cm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f1.rewind();
            this.f1.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas2.clipPath(this.f1);
        }
        super.dispatchDraw(canvas2);
        if (this.W0) {
            canvas2.restore();
        }
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            wv5 wv5Var = this.T0;
            if ((wv5Var != null && wv5Var.j()) || super.dispatchKeyEventPreIme(keyEvent)) {
                return true;
            }
            return false;
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ActionBar.ActionBarLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r22, android.view.View r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ActionBar.ActionBarLayout.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final void e(zv5 zv5Var, Runnable runnable) {
        int size;
        boolean z;
        i6c i6cVar;
        if (!this.d0 && !this.U) {
            AnimatorSet animatorSet = this.u0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.u0 = null;
            }
            if (zv5Var.e) {
                size = 1;
            } else {
                size = this.Y0.size();
            }
            i17 i17Var = new i17(this, size, zv5Var, runnable, (byte) 2);
            if (size >= 1 && zv5Var.f && zv5Var.g) {
                if (zv5Var.m == null) {
                    e0(null);
                }
                int i = zv5Var.b;
                if (i != -1 && (i6cVar = zv5Var.a) != null) {
                    i6cVar.u(i);
                    j6c.x1(zv5Var.a, true, false, true, false, false);
                }
                i6c i6cVar2 = zv5Var.a;
                boolean z2 = zv5Var.c;
                if (runnable == null) {
                    j6c.q(i6cVar2, true, z2);
                    i17Var.run();
                    return;
                }
                b1 b1Var = new b1(i17Var, (byte) 3);
                int i2 = j6c.a;
                if (i6cVar2 == null) {
                    b1Var.run();
                    return;
                }
                ThemeEditorView themeEditorView = ThemeEditorView.p;
                if (themeEditorView != null) {
                    themeEditorView.a();
                }
                try {
                } catch (Exception e) {
                    e = e;
                }
                if (i6cVar2.b == null && i6cVar2.d == null) {
                    if (!z2) {
                        SharedPreferences.Editor edit = ep7.e1().edit();
                        edit.remove("theme");
                        edit.apply();
                    }
                    j6c.cm.clear();
                    j6c.d0 = 0;
                    j6c.e0 = null;
                    j6c.b0 = null;
                    j6c.c0 = null;
                    if (!z2 && j6c.M == null) {
                        j6c.K = i6cVar2;
                        if (j6c.I == j6c.J) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            j6c.T = 2000;
                            j6c.U = SystemClock.elapsedRealtime();
                            cm.g3(new us6((byte) 4), 2100L);
                        }
                    }
                    j6c.I = i6cVar2;
                    j6c.r1(false, false);
                    if (j6c.M == null && !j6c.Q) {
                        ep7.s1(i6cVar2.I).J4(i6cVar2, i6cVar2.i(false), z2, false);
                    }
                    b1Var.run();
                    return;
                }
                if (!z2) {
                    SharedPreferences.Editor edit2 = ep7.e1().edit();
                    edit2.putString("theme", i6cVar2.k());
                    edit2.apply();
                }
                String[] strArr = new String[1];
                try {
                    ho7 ho7Var = new ho7(strArr, i6cVar2, z2, b1Var, (byte) 18);
                    int i3 = j6c.om + 1;
                    j6c.om = i3;
                    l81 l81Var = new l81(i3, b1Var, ho7Var);
                    String str = i6cVar2.d;
                    if (str != null) {
                        Utilities.i.b(new r9b(l81Var, (Object) null, str, (Object) null, (byte) 15));
                        return;
                    } else {
                        Utilities.i.b(new r9b(l81Var, new File(i6cVar2.b), (Object) null, strArr, (byte) 15));
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    i6cVar2 = i6cVar2;
                    z2 = z2;
                    b1Var = b1Var;
                    pj4.g(e, true);
                    if (j6c.M == null) {
                        ep7.s1(i6cVar2.I).J4(i6cVar2, i6cVar2.i(false), z2, false);
                    }
                    b1Var.run();
                    return;
                }
            }
            i17Var.run();
            return;
        }
        this.x0 = true;
        this.y0 = zv5Var.a;
        this.A0 = zv5Var.c;
        this.B0 = zv5Var.b;
        this.z0 = zv5Var.g;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void e0(xw1 xw1Var) {
        int v0;
        try {
            int i = j6c.Z4;
            this.o0 = new int[i];
            for (int i2 = 0; i2 < i; i2++) {
                int[] iArr = this.o0;
                if (xw1Var != null) {
                    v0 = xw1Var.i(i2);
                } else {
                    v0 = j6c.v0(null, i2, false);
                }
                iArr[i2] = v0;
            }
        } catch (Exception e) {
            pj4.g(e, true);
            this.o0 = null;
        }
    }

    public final void f(String str) {
        boolean z = g31.a;
        ArrayList arrayList = this.s1;
        StringBuilder l = y40.l(str, " ");
        l.append(this.Y0.size());
        arrayList.add(0, l.toString());
        if (this.s1.size() > 20) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < 10; i++) {
                arrayList2.add((String) this.s1.get(i));
            }
            this.s1 = arrayList2;
        }
        j6 j6Var = this.t1;
        cm.r(j6Var);
        cm.g3(j6Var, 500L);
    }

    public final void f0(boolean z, boolean z2, boolean z3) {
        if (z2) {
            this.O0 = 0.0f;
            this.P0 = System.nanoTime() / 1000000;
        }
        m6 m6Var = new m6(this, z2, z3, z);
        this.N0 = m6Var;
        cm.f3(m6Var);
    }

    public final void g() {
        if (this.C0) {
            V(this.D0, this.E0);
            this.C0 = false;
        } else if (this.x0) {
            zv5 zv5Var = new zv5(this.y0, this.B0, this.A0, true);
            boolean z = this.z0;
            if (!z) {
                zv5Var.g = z;
                zv5Var.f = z;
            }
            e(zv5Var, null);
            this.y0 = null;
            this.x0 = false;
        }
    }

    public final boolean g0() {
        e eVar;
        if (!this.Y0.isEmpty()) {
            eVar = (e) fr1.n(1, this.Y0);
        } else {
            eVar = null;
        }
        if (eVar != null && eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().w()) {
            return true;
        }
        return false;
    }

    @Override
    public e getBackgroundFragment() {
        if (getFragmentStack().size() <= 1) {
            return null;
        }
        return (e) getFragmentStack().get(getFragmentStack().size() - 2);
    }

    @Override
    public jz0 getBottomSheet() {
        return null;
    }

    public vz0 getBottomSheetTabs() {
        return this.I;
    }

    public float getCurrentPreviewFragmentAlpha() {
        b bVar;
        if (!this.h && !this.e0 && !this.n) {
            return 0.0f;
        }
        e eVar = this.M;
        if (eVar != null && eVar.inPreviewMode) {
            bVar = this.w;
        } else {
            bVar = this.s;
        }
        return bVar.getAlpha();
    }

    public tw3 getDrawerLayoutContainer() {
        return this.y;
    }

    @Override
    public List<e> getFragmentStack() {
        return this.Y0;
    }

    public float getInnerTranslationX() {
        return this.S;
    }

    @Override
    public e getLastFragment() {
        if (this.Y0.isEmpty()) {
            return null;
        }
        return (e) fr1.n(1, this.Y0);
    }

    public e getLastFragmentIncludeMainTabs() {
        e lastFragment = getLastFragment();
        if (lastFragment instanceof iv6) {
            return ((iv6) lastFragment).j0();
        }
        return lastFragment;
    }

    @Override
    public sf7 getMessageDrawableOutMediaStart() {
        return this.j0;
    }

    @Override
    public sf7 getMessageDrawableOutStart() {
        return this.i0;
    }

    @Override
    public Activity getParentActivity() {
        Context context = getView().getContext();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        nn6.k("NavigationLayout added in non-activity context!");
        return null;
    }

    @Override
    public List<ye0> getPulledDialogs() {
        return this.Z0;
    }

    @Override
    public e getSafeLastFragment() {
        if (!getFragmentStack().isEmpty()) {
            for (int size = getFragmentStack().size() - 1; size >= 0; size--) {
                e eVar = (e) getFragmentStack().get(size);
                if (eVar != null && eVar.getContext() != null && !eVar.isFinishing() && !eVar.isRemovingFromStack()) {
                    return eVar;
                }
            }
            return null;
        }
        return null;
    }

    public m84 getSheetFragment() {
        return u();
    }

    @Override
    public float getThemeAnimationValue() {
        return this.w0;
    }

    @Override
    public Window getWindow() {
        Window window = this.c;
        if (window != null) {
            return window;
        }
        if (getParentActivity() != null) {
            return getParentActivity().getWindow();
        }
        return null;
    }

    public final boolean h() {
        if (this.e0) {
            return false;
        }
        if (this.d0 && (this.F0 < System.currentTimeMillis() - 1500 || this.h)) {
            D(true);
        }
        return this.d0;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i(boolean z) {
        j(z, false);
    }

    public final void j(boolean z, boolean z2) {
        boolean z3;
        e eVar;
        boolean z4;
        boolean z5;
        e lastFragment = getLastFragment();
        if (lastFragment == null || !lastFragment.closeLastFragment()) {
            wv5 wv5Var = this.T0;
            if ((wv5Var == null || wv5Var.k(this)) && !h() && !this.Y0.isEmpty()) {
                Activity activity = this.U0;
                if (activity.getCurrentFocus() != null) {
                    cm.w1(activity.getCurrentFocus());
                }
                setInnerTranslationX(0.0f);
                if (!z2 && (this.h || this.e0 || (z && ep7.e1().getBoolean("view_animations", true)))) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                e eVar2 = (e) fr1.n(1, this.Y0);
                AnimatorSet animatorSet = null;
                if (this.Y0.size() > 1) {
                    eVar = (e) fr1.n(2, this.Y0);
                } else {
                    eVar = null;
                }
                if (eVar != null) {
                    if (j6c.v0(null, j6c.m8, false) != -1 && (!eVar.hasForceLightStatusBar() || j6c.A0().o())) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    cm.n3(activity, z4);
                    b bVar = this.s;
                    this.s = this.w;
                    this.w = bVar;
                    eVar.setParentLayout(this);
                    View view = eVar.fragmentView;
                    if (view == null && (view = eVar.performCreateView(activity)) != null && eVar.isSupportEdgeToEdge() && eVar.drawEdgeNavigationBar()) {
                        i6 i6Var = new i6(eVar, (byte) 0);
                        WeakHashMap weakHashMap = c2d.a;
                        u1d.i(view, i6Var);
                        this.s.invalidate();
                    }
                    if (!this.h) {
                        this.s.setVisibility(0);
                        ViewGroup viewGroup = (ViewGroup) view.getParent();
                        if (viewGroup != null) {
                            eVar.onRemoveFromParent();
                            try {
                                viewGroup.removeView(view);
                            } catch (Exception e) {
                                pj4.g(e, true);
                            }
                        }
                        this.s.addView(view);
                        this.s.setShouldHandleBottomInsets(eVar.getEdgeToEdgeSupportMode());
                        this.s.setDrawNavigationBar(eVar.drawEdgeNavigationBar());
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                        layoutParams.width = -1;
                        layoutParams.height = -1;
                        layoutParams.leftMargin = 0;
                        layoutParams.rightMargin = 0;
                        layoutParams.bottomMargin = 0;
                        layoutParams.topMargin = 0;
                        view.setLayoutParams(layoutParams);
                        a aVar = eVar.actionBar;
                        if (aVar != null && aVar.O) {
                            if (this.M0) {
                                aVar.setOccupyStatusBar(false);
                            }
                            cm.E2(eVar.actionBar);
                            this.s.addView(eVar.actionBar);
                        }
                        eVar.setTitleOverlayTextIfActionBarAttached(this.Q0, this.R0, this.S0);
                        eVar.attachSheets(this.s);
                    }
                    this.L = eVar;
                    this.M = eVar2;
                    eVar.onTransitionAnimationStart(true, true);
                    eVar2.onTransitionAnimationStart(false, true);
                    eVar.onResume();
                    if (this.u0 != null) {
                        this.m0 = eVar.getThemeDescriptions();
                    }
                    this.H = eVar.actionBar;
                    if (!eVar.hasOwnBackground && view.getBackground() == null) {
                        m7c.h(j6c.X5, null, view);
                    }
                    if (z3) {
                        this.F0 = System.currentTimeMillis();
                        this.d0 = true;
                        eVar2.setRemovingFromStack(true);
                        this.I0 = new e47(this, eVar2, eVar, (byte) 7);
                        if (!this.h && !this.e0) {
                            animatorSet = eVar2.onCustomTransitionAnimation(false, new j6(this, (byte) 3));
                        }
                        if (animatorSet == null) {
                            if (!this.h) {
                                if (!this.s.b && !this.w.b) {
                                    if (!this.e0) {
                                        z5 = false;
                                        f0(false, true, z5);
                                    }
                                } else {
                                    o1 o1Var = new o1(this, (byte) 1);
                                    this.d = o1Var;
                                    cm.g3(o1Var, 200L);
                                }
                            }
                            z5 = true;
                            f0(false, true, z5);
                        } else {
                            this.O = animatorSet;
                            w41 w41Var = w41.x;
                            if (w41Var != null && w41Var.m) {
                                w41Var.b();
                            }
                        }
                        I("closeLastFragment");
                    } else {
                        k(eVar2);
                        eVar2.onTransitionAnimationEnd(false, true);
                        eVar.onTransitionAnimationEnd(true, true);
                        eVar.onBecomeFullyVisible();
                    }
                } else if (this.K0 && !z2) {
                    this.F0 = System.currentTimeMillis();
                    this.d0 = true;
                    this.I0 = new fi2(this, eVar2, (byte) 20);
                    ArrayList arrayList = new ArrayList();
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(this, property, 1.0f, 0.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this, View.SCALE_X, 1.0f, 0.9f));
                    arrayList.add(ObjectAnimator.ofFloat(this, View.SCALE_Y, 1.0f, 0.9f));
                    View view2 = this.L0;
                    if (view2 != null) {
                        arrayList.add(ObjectAnimator.ofFloat(view2, property, 1.0f, 0.0f));
                    }
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.O = animatorSet2;
                    animatorSet2.playTogether(arrayList);
                    this.O.setInterpolator(this.R);
                    this.O.setDuration(200L);
                    this.O.addListener(new k6(this, (byte) 0));
                    this.O.start();
                } else {
                    c0(eVar2, false);
                    setVisibility(8);
                    View view3 = this.L0;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                }
                eVar2.onFragmentClosed();
            }
        }
    }

    public final void k(e eVar) {
        eVar.finishing = true;
        eVar.onPause();
        eVar.onFragmentDestroy();
        eVar.setParentLayout(null);
        this.Y0.remove(eVar);
        this.w.setVisibility(4);
        this.w.setTranslationY(0.0f);
        bringChildToFront(this.s);
        b bVar = this.x;
        if (bVar != null) {
            bringChildToFront(bVar);
        }
        I("closeLastFragmentInternalRemoveOld");
    }

    public final void l() {
        List fragmentStack = getFragmentStack();
        if (!fragmentStack.isEmpty()) {
            ((e) fr1.n(1, fragmentStack)).dismissCurrentDialog();
        }
    }

    public final void m(View view, cod codVar) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        View view2;
        int i8;
        snd ondVar;
        boolean z2 = this.W0;
        if (z2) {
            if ((view instanceof b) && ((b) view).y) {
                int i9 = codVar.a.f(8).d;
                if (getParent() instanceof View) {
                    view2 = (View) getParent();
                } else {
                    view2 = null;
                }
                if (view2 != null) {
                    i8 = Math.max(0, view2.getHeight() - getBottom());
                } else {
                    i8 = 0;
                }
                int max = Math.max(0, i9 - i8);
                cod codVar2 = cod.b;
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 34) {
                    ondVar = new rnd(codVar2);
                } else if (i10 >= 30) {
                    ondVar = new qnd(codVar2);
                } else if (i10 >= 29) {
                    ondVar = new pnd(codVar2);
                } else {
                    ondVar = new ond(codVar2);
                }
                ondVar.c(8, u16.b(0, 0, 0, max));
                c2d.b(view, ondVar.b());
                return;
            }
            c2d.b(view, cod.b);
            return;
        }
        boolean z3 = this.X0;
        boolean z4 = true;
        if (!z2 && !z3 && (getParent() instanceof RelativeLayout)) {
            z = true;
        } else {
            z = false;
        }
        u16 u16Var = this.x1;
        u16 u16Var2 = this.y1;
        if (view instanceof vz0) {
            if (z3) {
                i6 = 0;
            } else {
                i6 = u16Var.a;
            }
            if (z) {
                i7 = 0;
            } else {
                i7 = u16Var.c;
            }
            cm.y3(view, i6, 0, i7, u16Var.d);
        } else if (view instanceof b) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            b bVar = (b) view;
            int t = t(false);
            if (t > 0) {
                i = u16Var.d + t;
            } else {
                i = 0;
            }
            xy3 xy3Var = bVar.x;
            if (xy3Var != xy3.c) {
                z4 = false;
            }
            if (!z4 && !z3) {
                i2 = u16Var2.a;
            } else {
                i2 = 0;
            }
            if (!z4 && !z) {
                i3 = u16Var2.c;
            } else {
                i3 = 0;
            }
            if (z4 && !z3) {
                i4 = 0;
            } else {
                i4 = u16Var2.a;
            }
            if (z4 && !z) {
                i5 = 0;
            } else {
                i5 = u16Var2.c;
            }
            if (xy3Var == xy3.a) {
                i = Math.max(i, u16Var2.d);
                c2d.b(view, cod.b);
            } else {
                c2d.b(view, codVar.a.m(i4, 0, i5, i));
            }
            view.setPadding(i2, 0, i3, i);
        }
    }

    public final void n(Canvas canvas, int i, int i2) {
        if (z1 != null && hwa.z1) {
            int i3 = i / 2;
            if (z1.getAlpha() != i3) {
                z1.setAlpha(i3);
            }
            z1.setBounds(0, i2, getMeasuredWidth(), z1.getIntrinsicHeight() + i2);
            z1.draw(canvas);
        }
    }

    public final void o() {
        boolean z = true;
        this.n = true;
        this.h = false;
        e eVar = (e) fr1.n(1, this.Y0);
        eVar.fragmentView.setOutlineProvider(null);
        eVar.fragmentView.setClipToOutline(false);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) eVar.fragmentView.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = 0;
        layoutParams.topMargin = 0;
        layoutParams.height = -1;
        eVar.fragmentView.setLayoutParams(layoutParams);
        U((e) fr1.n(2, this.Y0), false);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(eVar.fragmentView, View.SCALE_X, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(eVar.fragmentView, View.SCALE_Y, 1.0f, 1.05f, 1.0f));
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(new i83(0.42d, 0.0d, 0.58d, 1.0d));
        animatorSet.addListener(new v5(this, eVar, (byte) 2));
        animatorSet.start();
        try {
            performHapticFeedback(3);
        } catch (Exception unused) {
        }
        this.s.setShouldHandleBottomInsets(eVar.getEdgeToEdgeSupportMode());
        this.s.setDrawNavigationBar(eVar.drawEdgeNavigationBar());
        eVar.setInPreviewMode(false);
        eVar.setInMenuMode(false);
        try {
            Activity activity = this.U0;
            if (j6c.v0(null, j6c.m8, false) != -1 && (!eVar.hasForceLightStatusBar() || j6c.A0().o())) {
                z = false;
            }
            cm.n3(activity, z);
        } catch (Exception unused2) {
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a = true;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!this.Y0.isEmpty()) {
            int size = this.Y0.size();
            for (int i = 0; i < size; i++) {
                e eVar = (e) this.Y0.get(i);
                eVar.onConfigurationChanged(configuration);
                Dialog dialog = eVar.visibleDialog;
                if (dialog instanceof jz0) {
                    ((jz0) dialog).V(configuration);
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a = false;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.a0 && !h() && !onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        a aVar;
        s6 s6Var;
        if (i == 82 && !h() && !this.U && (aVar = this.H) != null && !aVar.B() && (s6Var = aVar.I) != null) {
            int childCount = s6Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    break;
                }
                View childAt = s6Var.getChildAt(i2);
                if (childAt instanceof t7) {
                    t7 t7Var = (t7) childAt;
                    if (t7Var.getVisibility() != 0) {
                        continue;
                    } else if (t7Var.t()) {
                        t7Var.U(null, null);
                        break;
                    } else if (t7Var.W) {
                        s6Var.n(((Integer) t7Var.getTag()).intValue());
                        break;
                    }
                }
                i2++;
            }
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ActionBar.ActionBarLayout.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        e eVar;
        boolean z = true;
        if (!this.Y0.isEmpty()) {
            eVar = (e) fr1.n(1, this.Y0);
        } else {
            eVar = null;
        }
        if (eVar != null && !eVar.isSupportEdgeToEdge() && g0()) {
            int z2 = z();
            eVar.setKeyboardHeightFromParent(z2);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) + z2, 1073741824));
            return;
        }
        wv5 wv5Var = this.T0;
        if (wv5Var != null) {
            int[] iArr = this.i1;
            iArr[0] = i;
            iArr[1] = i2;
            wv5Var.e(iArr);
            i = iArr[0];
            i2 = iArr[1];
        }
        if (z() <= cm.M(20.0f)) {
            z = false;
        }
        this.h1 = z;
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        l6 l6Var;
        boolean z = false;
        if (!h() && !this.G0 && !this.a0 && !this.n1) {
            if (this.Y0.size() > 1 && ((l6Var = this.K) == null || l6Var.getLastSheet() == null || !this.K.getLastSheet().s())) {
                if (motionEvent != null) {
                    if (motionEvent.getAction() == 0) {
                        if (!((e) fr1.n(1, this.Y0)).isSwipeBackEnabled(motionEvent)) {
                            this.T = false;
                            this.U = false;
                            b bVar = this.s;
                            if (bVar != null) {
                                bVar.setLayerType(0, null);
                                return false;
                            }
                        } else {
                            this.H0 = motionEvent.getPointerId(0);
                            this.T = true;
                            this.V = (int) motionEvent.getX();
                            this.W = (int) motionEvent.getY();
                            VelocityTracker velocityTracker = this.b0;
                            if (velocityTracker != null) {
                                velocityTracker.clear();
                            }
                        }
                    } else if (motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.H0) {
                        if (this.b0 == null) {
                            this.b0 = VelocityTracker.obtain();
                        }
                        int max = Math.max(0, (int) (motionEvent.getX() - this.V));
                        int abs = Math.abs(((int) motionEvent.getY()) - this.W);
                        this.b0.addMovement(motionEvent);
                        if (!this.d0 && !this.h && this.T && !this.U && max >= cm.c1(true, 0.4f) && Math.abs(max) / 3 > abs) {
                            if (((e) fr1.n(1, this.Y0)).canBeginSlide() && r(this, motionEvent.getX(), motionEvent.getY()) == null) {
                                this.V = (int) motionEvent.getX();
                                P();
                            } else {
                                this.T = false;
                            }
                        } else if (this.U) {
                            if (!this.c0) {
                                Activity activity = this.U0;
                                if (activity.getCurrentFocus() != null) {
                                    cm.w1(activity.getCurrentFocus());
                                }
                                ((e) fr1.n(1, this.Y0)).onBeginSlide();
                                this.c0 = true;
                            }
                            boolean A = A();
                            b bVar2 = this.s;
                            if (A) {
                                float f = max;
                                bVar2.setTranslationX((f / getWidth()) * cm.M(56.0f) * 5);
                                setInnerTranslationX((f / getWidth()) * cm.M(56.0f) * 5);
                            } else {
                                float f2 = max;
                                bVar2.setTranslationX(f2);
                                setInnerTranslationX(f2);
                            }
                        }
                    }
                }
                if (motionEvent != null && motionEvent.getPointerId(0) == this.H0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6)) {
                    VelocityTracker velocityTracker2 = this.b0;
                    if (velocityTracker2 == null) {
                        velocityTracker2 = VelocityTracker.obtain();
                        this.b0 = velocityTracker2;
                    }
                    velocityTracker2.addMovement(motionEvent);
                    this.b0.computeCurrentVelocity(1000);
                    e eVar = (e) fr1.n(1, this.Y0);
                    if (!this.h && !this.e0 && !this.U && eVar.isSwipeBackEnabled(motionEvent)) {
                        float xVelocity = this.b0.getXVelocity();
                        float yVelocity = this.b0.getYVelocity();
                        if (xVelocity >= 3500.0f && xVelocity > Math.abs(yVelocity) && eVar.canBeginSlide()) {
                            this.V = (int) motionEvent.getX();
                            P();
                            if (!this.c0) {
                                if (((Activity) getContext()).getCurrentFocus() != null) {
                                    cm.w1(((Activity) getContext()).getCurrentFocus());
                                }
                                this.c0 = true;
                            }
                        }
                    }
                    if (this.U) {
                        float x = this.s.getX();
                        float xVelocity2 = this.b0.getXVelocity();
                        float yVelocity2 = this.b0.getYVelocity();
                        if (!A() ? x < this.s.getMeasuredWidth() / 3.0f : !(x >= cm.M(56.0f) / 2 && xVelocity2 >= -1000.0f)) {
                            if (xVelocity2 < 3500.0f || Math.abs(xVelocity2) < Math.abs(yVelocity2)) {
                                z = true;
                            }
                        }
                        d(z);
                    } else {
                        this.T = false;
                        this.U = false;
                        b bVar3 = this.s;
                        if (bVar3 != null) {
                            bVar3.setLayerType(0, null);
                        }
                    }
                    VelocityTracker velocityTracker3 = this.b0;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                        this.b0 = null;
                    }
                } else if (motionEvent == null) {
                    this.T = false;
                    this.U = false;
                    b bVar4 = this.s;
                    if (bVar4 != null) {
                        bVar4.setLayerType(0, null);
                    }
                    VelocityTracker velocityTracker4 = this.b0;
                    if (velocityTracker4 != null) {
                        velocityTracker4.recycle();
                        this.b0 = null;
                    }
                }
            }
            return this.U;
        }
        return false;
    }

    public final boolean p(Menu menu) {
        if (!this.Y0.isEmpty() && ((e) fr1.n(1, this.Y0)).extendActionMode(menu)) {
            return true;
        }
        return false;
    }

    public final e q() {
        if (!getFragmentStack().isEmpty()) {
            for (int size = getFragmentStack().size() - 1; size >= 0; size--) {
                e eVar = (e) getFragmentStack().get(size);
                if (eVar != null && !eVar.isFinishing() && !eVar.isRemovingFromStack() && ut6.class.isInstance(eVar)) {
                    return eVar;
                }
            }
            return null;
        }
        return null;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        onTouchEvent(null);
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void s() {
        if (this.h || this.e0) {
            if (this.d0 && this.I0 != null) {
                return;
            }
            Runnable runnable = this.e;
            if (runnable != null) {
                cm.r(runnable);
                this.e = null;
            }
            j(true, false);
        }
    }

    @Override
    public void setBackgroundView(View view) {
        this.L0 = view;
    }

    @Override
    public void setDelegate(wv5 wv5Var) {
        this.T0 = wv5Var;
    }

    @Override
    public void setDrawerLayoutContainer(tw3 tw3Var) {
        this.y = tw3Var;
    }

    @Override
    public void setFragmentPanTranslationOffset(int i) {
        b bVar = this.s;
        if (bVar != null) {
            bVar.setFragmentPanTranslationOffset(i);
        }
    }

    @Override
    public void setFragmentStack(List<e> list) {
        this.Y0 = list;
        vz0 vz0Var = this.I;
        if (vz0Var != null) {
            j6 j6Var = new j6(this, (byte) 0);
            j6 j6Var2 = new j6(this, (byte) 1);
            vz0Var.M.remove(j6Var);
            vz0Var.N.remove(j6Var2);
            cm.E2(this.I);
            this.I = null;
        }
        boolean z = this.V0;
        Activity activity = this.U0;
        if (z) {
            vz0 vz0Var2 = new vz0(activity, this);
            this.I = vz0Var2;
            this.J = new rz0(vz0Var2);
            vz0 vz0Var3 = this.I;
            j6 j6Var3 = new j6(this, (byte) 0);
            j6 j6Var4 = new j6(this, (byte) 1);
            vz0Var3.M.add(j6Var3);
            vz0Var3.N.add(j6Var4);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cm.M(76.0f));
            layoutParams.gravity = 87;
            addView(this.I, layoutParams);
            d01 d01Var = LaunchActivity.L1.A0;
            if (d01Var != null) {
                d01Var.setTabsView(this.I);
            }
        }
        b bVar = this.w;
        if (bVar != null) {
            cm.E2(bVar);
        }
        b bVar2 = new b(activity, this);
        this.w = bVar2;
        addView(bVar2);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.w.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = -1;
        layoutParams2.gravity = 51;
        this.w.setLayoutParams(layoutParams2);
        b bVar3 = this.s;
        if (bVar3 != null) {
            cm.E2(bVar3);
        }
        b bVar4 = new b(activity, this);
        this.s = bVar4;
        addView(bVar4);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        layoutParams3.width = -1;
        layoutParams3.height = -1;
        layoutParams3.gravity = 51;
        this.s.setLayoutParams(layoutParams3);
        b bVar5 = this.x;
        if (bVar5 != null) {
            cm.E2(bVar5);
        }
        b bVar6 = new b(activity, this);
        this.x = bVar6;
        this.l1.a = bVar6;
        addView(bVar6);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.x.getLayoutParams();
        layoutParams4.width = -1;
        layoutParams4.height = -1;
        layoutParams4.gravity = 51;
        this.x.setLayoutParams(layoutParams4);
        l6 l6Var = this.K;
        if (l6Var != null) {
            l6Var.setParentLayout(this);
            l6 l6Var2 = this.K;
            View view = l6Var2.fragmentView;
            if (view == null) {
                view = l6Var2.performCreateView(activity);
            }
            if (view.getParent() != this.x) {
                cm.E2(view);
                this.x.addView(view, zdf.c(-1.0f, -1));
                this.x.setShouldHandleBottomInsets(this.K.getEdgeToEdgeSupportMode());
            }
            this.K.onResume();
            this.K.onBecomeFullyVisible();
        }
        for (e eVar : this.Y0) {
            eVar.setParentLayout(this);
        }
    }

    public void setFragmentStackChangedListener(Runnable runnable) {
        this.c1 = runnable;
    }

    @Override
    public void setInBubbleMode(boolean z) {
        this.f = z;
    }

    public void setInnerTranslationX(float f) {
        float measuredWidth;
        int navigationBarColor;
        int navigationBarColor2;
        this.S = f;
        invalidate();
        if (this.Y0.size() >= 2 && this.s.getMeasuredWidth() > 0) {
            if (A()) {
                measuredWidth = Utilities.l(f / (cm.M(56.0f) * 6));
            } else {
                measuredWidth = f / this.s.getMeasuredWidth();
            }
            e eVar = (e) fr1.n(2, this.Y0);
            eVar.onSlideProgress(false, measuredWidth);
            e eVar2 = (e) fr1.n(1, this.Y0);
            float a = dff.a(measuredWidth * 2.0f, 0.0f, 1.0f);
            if (eVar2.isBeginToShow() && (navigationBarColor = eVar2.getNavigationBarColor()) != (navigationBarColor2 = eVar.getNavigationBarColor())) {
                eVar2.setNavigationBarColor(lq2.f(a, navigationBarColor, navigationBarColor2));
            }
        }
    }

    @Override
    public void setIsSheet(boolean z) {
        this.b = z;
    }

    @Override
    public void setNavigationBarColor(int i) {
        boolean z;
        if (this.v1 != i) {
            this.v1 = i;
            invalidate();
        }
        tw3 tw3Var = this.y;
        if (tw3Var != null) {
            tw3Var.setInternalNavigationBarColor(i);
        }
        vz0 vz0Var = this.I;
        if (vz0Var != null) {
            if (!this.U && !this.a0) {
                z = true;
            } else {
                z = false;
            }
            vz0Var.i(i, z);
        }
    }

    public void setOverrideWidthOffset(int i) {
        this.d1 = i;
        invalidate();
    }

    @Override
    public void setPulledDialogs(List<ye0> list) {
        this.Z0 = list;
    }

    @Override
    public void setRemoveActionBarExtraHeight(boolean z) {
        this.M0 = z;
    }

    public void setThemeAnimationValue(float f) {
        boolean z;
        int alpha;
        this.w0 = f;
        for (int i = 0; i < this.s0; i++) {
            int f2 = lq2.f(f, this.q0[i], this.r0[i]);
            xw1 xw1Var = this.t0;
            int[] iArr = this.p0;
            if (xw1Var != null) {
                xw1Var.j(iArr[i], f2);
            } else {
                int i2 = iArr[i];
                SparseIntArray sparseIntArray = j6c.em;
                if (sparseIntArray != null) {
                    sparseIntArray.put(i2, f2);
                }
            }
        }
        ArrayList arrayList = this.l0;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            ArrayList arrayList2 = (ArrayList) arrayList.get(i3);
            int[] iArr2 = (int[]) this.f0.get(i3);
            int[] iArr3 = (int[]) this.g0.get(i3);
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                int red = Color.red(iArr3[i4]);
                int green = Color.green(iArr3[i4]);
                int blue = Color.blue(iArr3[i4]);
                int alpha2 = Color.alpha(iArr3[i4]);
                int red2 = Color.red(iArr2[i4]);
                int green2 = Color.green(iArr2[i4]);
                ArrayList arrayList3 = arrayList;
                int blue2 = Color.blue(iArr2[i4]);
                int i5 = size;
                int i6 = i3;
                int argb = Color.argb(Math.min(255, (int) (((alpha2 - alpha) * f) + Color.alpha(iArr2[i4]))), Math.min(255, (int) (((red - red2) * f) + red2)), Math.min(255, (int) (((green - green2) * f) + green2)), Math.min(255, (int) (((blue - blue2) * f) + blue2)));
                o7c o7cVar = (o7c) arrayList2.get(i4);
                f6c f6cVar = o7cVar.n;
                int i7 = o7cVar.e;
                if (f6cVar != null) {
                    f6cVar.j(i7, argb);
                } else {
                    SparseIntArray sparseIntArray2 = j6c.em;
                    if (sparseIntArray2 != null) {
                        sparseIntArray2.put(i7, argb);
                    }
                }
                o7cVar.e(argb, false, false);
                i4++;
                i3 = i6;
                arrayList = arrayList3;
                size = i5;
            }
            i3++;
        }
        ArrayList arrayList4 = this.n0;
        int size3 = arrayList4.size();
        for (int i8 = 0; i8 < size3; i8++) {
            n7c n7cVar = (n7c) arrayList4.get(i8);
            if (n7cVar != null) {
                n7cVar.b();
                n7cVar.a(f);
            }
        }
        ArrayList arrayList5 = this.m0;
        if (arrayList5 != null) {
            int size4 = arrayList5.size();
            for (int i9 = 0; i9 < size4; i9++) {
                o7c o7cVar2 = (o7c) this.m0.get(i9);
                o7cVar2.e(j6c.u0(o7cVar2.e, o7cVar2.n), false, false);
            }
        }
        uw1 uw1Var = this.k0;
        if (uw1Var != null) {
            xw1 xw1Var2 = uw1Var.a;
            xw1Var2.z.D0.invalidate();
            xw1Var2.m.K = f;
            xw1Var2.n.K = f;
            xw1Var2.u(f);
        }
        wv5 wv5Var = this.T0;
        if (wv5Var != null) {
            wv5Var.a(f);
        }
        l7c l7cVar = m7c.a;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (f < 1.0f && currentAnimationTimeMillis == m7c.c && f == m7c.d) {
            if (getWindowToken() == null) {
                m7c.c0(this, false);
            }
        } else {
            m7c.c = currentAnimationTimeMillis;
            m7c.d = f;
            if (f >= 1.0f) {
                z = true;
            } else {
                z = false;
            }
            m7c.b0(this, z);
        }
        B();
    }

    @Override
    public void setUseAlphaAnimations(boolean z) {
        this.K0 = z;
    }

    @Override
    public void setWindow(Window window) {
        this.c = window;
    }

    public final int t(boolean z) {
        vz0 vz0Var;
        if (this.V0 && (vz0Var = this.I) != null) {
            if (z) {
                return (int) vz0Var.K;
            }
            return vz0Var.L;
        }
        return 0;
    }

    public final m84 u() {
        Activity activity = this.U0;
        if (activity == null) {
            return null;
        }
        if (this.K == null) {
            l6 l6Var = new l6(this);
            this.K = l6Var;
            l6Var.setParentLayout(this);
            l6 l6Var2 = this.K;
            View view = l6Var2.fragmentView;
            if (view == null) {
                view = l6Var2.performCreateView(activity);
            }
            if (view.getParent() != this.x) {
                cm.E2(view);
                this.x.addView(view, zdf.c(-1.0f, -1));
                this.x.setShouldHandleBottomInsets(this.K.getEdgeToEdgeSupportMode());
                this.x.setDrawNavigationBar(this.K.drawEdgeNavigationBar());
            }
            this.K.onResume();
            this.K.onBecomeFullyVisible();
        }
        return this.K;
    }

    public final boolean v() {
        if (!this.h && !this.e0) {
            return false;
        }
        return true;
    }

    public final boolean x() {
        return this.W0;
    }

    public final boolean y() {
        if (!this.d0 && !this.a0) {
            return false;
        }
        return true;
    }

    public final int z() {
        int i;
        View rootView = getRootView();
        Rect rect = this.a1;
        getWindowVisibleDisplayFrame(rect);
        if (rect.bottom == 0 && rect.top == 0) {
            return 0;
        }
        int height = rootView.getHeight();
        if (rect.top != 0) {
            i = cm.m;
        } else {
            i = 0;
        }
        return Math.max(0, ((height - i) - cm.r1(rootView)) - (rect.bottom - rect.top));
    }

    @Override
    public FrameLayout getOverlayContainerView() {
        return this;
    }

    @Override
    public ViewGroup getView() {
        return this;
    }

    @Override
    public void setHighlightActionButtons(boolean z) {
    }
}
