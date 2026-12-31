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
public class ActionBarLayout extends FrameLayout implements fo5, kn4 {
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
    public dz0 I;
    public Runnable I0;
    public zy0 J;
    public Runnable J0;
    public m6 K;
    public boolean K0;
    public e L;
    public View L0;
    public e M;
    public boolean M0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout N;
    public n6 N0;
    public AnimatorSet O;
    public float O0;
    public final DecelerateInterpolator P;
    public long P0;
    public final OvershootInterpolator Q;
    public String Q0;
    public final AccelerateDecelerateInterpolator R;
    public int R0;
    public float S;
    public i36 S0;
    public boolean T;
    public bo5 T0;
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
    public final do5 h0;
    public boolean h1;
    public c77 i0;
    public final int[] i1;
    public c77 j0;
    public boolean j1;
    public dig k0;
    public int k1;
    public final ArrayList l0;
    public final un l1;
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
    public uu1 t0;
    public final k6 t1;
    public AnimatorSet u0;
    public boolean u1;
    public final ep v0;
    public int v1;
    public b w;
    public float w0;
    public qbg w1;
    public b x;
    public boolean x0;
    public ut5 x1;
    public ft3 y;
    public zue y0;
    public ut5 y1;
    public boolean z0;

    public ActionBarLayout(Context context, boolean z) {
        super(context);
        this.P = new DecelerateInterpolator(1.5f);
        this.Q = new OvershootInterpolator(1.02f);
        this.R = new AccelerateDecelerateInterpolator();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        do5 do5Var = new do5();
        do5Var.b = new SparseIntArray();
        do5Var.c = new int[]{ave.lb, ave.ob, ave.pb, ave.qb, ave.Lc, ave.nb};
        this.h0 = do5Var;
        this.l0 = new ArrayList();
        this.n0 = new ArrayList();
        this.v0 = new ep((int[]) null);
        this.a1 = new Rect();
        this.d1 = -1;
        this.f1 = new Path();
        this.g1 = new float[8];
        this.i1 = new int[2];
        this.l1 = new un(280L, this, t43.h);
        this.s1 = new ArrayList();
        this.t1 = new k6(this, (byte) 2);
        ut5 ut5Var = ut5.e;
        this.x1 = ut5Var;
        this.y1 = ut5Var;
        this.U0 = (Activity) context;
        this.V0 = z;
        if (A1 == null) {
            A1 = getResources().getDrawable(2131231629);
            z1 = getResources().getDrawable(2131231246).mutate();
            B1 = new Paint();
        }
        l0 l0Var = new l0(this, (byte) 1);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(this, l0Var);
    }

    public static void D(ArrayList arrayList, View view) {
        if (view instanceof kn4) {
            arrayList.addAll(((kn4) view).I());
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                D(arrayList, viewGroup.getChildAt(i));
            }
        }
    }

    public static int f(float f, int i, int i2) {
        int alpha = Color.alpha(i);
        int alpha2 = Color.alpha(i2);
        float f2 = ((alpha2 - alpha) * f) + alpha;
        if (alpha != alpha2 && f2 > 0.0f) {
            return en2.p(en2.f(Utilities.i((alpha2 * f) / f2, 1.0f, 0.0f), i, i2), Utilities.j(Math.round(f2), 255, 0));
        }
        return en2.f(f, i, i2);
    }

    public static View s(ViewGroup viewGroup, float f, float f2) {
        View s;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                Rect rect = pm.Q;
                childAt.getHitRect(rect);
                if (!rect.contains((int) f, (int) f2)) {
                    continue;
                } else if (childAt.canScrollHorizontally(-1)) {
                    return childAt;
                } else {
                    if ((childAt instanceof ViewGroup) && (s = s((ViewGroup) childAt, f - rect.left, f2 - rect.top)) != null) {
                        return s;
                    }
                }
            }
        }
        return null;
    }

    public static boolean x(int i, int i2, int i3) {
        if (i != ave.a5 && i != ave.Lc && i != ave.Ce) {
            if (i != ave.ob && i != ave.pb && i != ave.qb && i != ave.ye && i != ave.ze && i != ave.Ae && i != ave.Be) {
                return true;
            }
            if (i2 != 0 && i3 != 0) {
                return true;
            }
        }
        return false;
    }

    public final int A() {
        int i;
        View rootView = getRootView();
        Rect rect = this.a1;
        getWindowVisibleDisplayFrame(rect);
        if (rect.bottom == 0 && rect.top == 0) {
            return 0;
        }
        int height = rootView.getHeight();
        if (rect.top != 0) {
            i = pm.m;
        } else {
            i = 0;
        }
        return Math.max(0, ((height - i) - pm.s1(rootView)) - (rect.bottom - rect.top));
    }

    public final boolean B() {
        if (this.n1 && this.o1) {
            return true;
        }
        return false;
    }

    public final void C() {
        for (int i = 0; i < this.Y0.size(); i++) {
            if (((e) this.Y0.get(i)).getFragmentView() != null) {
                try {
                    ((e) this.Y0.get(i)).onThemeColorsChanged();
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        }
    }

    public final void E(boolean z) {
        H();
        L();
        Runnable runnable = this.d;
        if (runnable != null) {
            pm.r(runnable);
            this.d = null;
        }
        AnimatorSet animatorSet = this.O;
        if (animatorSet != null) {
            if (z) {
                animatorSet.cancel();
            }
            this.O = null;
        }
        n6 n6Var = this.N0;
        if (n6Var != null) {
            pm.r(n6Var);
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

    public final void F() {
        poa poaVar;
        a aVar;
        if (!this.e0 && !this.U && !i() && !this.Y0.isEmpty()) {
            we5 we5Var = we5.i0;
            if (we5Var != null && we5Var.y) {
                we5Var.f(false);
                return;
            }
            if (!h0() && (aVar = this.H) != null && !aVar.D()) {
                a aVar2 = this.H;
                if (aVar2.r0) {
                    aVar2.t(true);
                    return;
                }
            }
            e eVar = (e) vp1.n(1, this.Y0);
            if (h0() || (poaVar = eVar.simpleActionBar) == null || !poaVar.S()) {
                m6 m6Var = this.K;
                if ((m6Var == null || m6Var.onBackPressed(true)) && ((e) vp1.n(1, this.Y0)).onBackPressed(true) && !this.Y0.isEmpty()) {
                    k(true, false);
                }
            }
        }
    }

    public final boolean G(float r6, float r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ActionBar.ActionBarLayout.G(float, float):boolean");
    }

    public final void H() {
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
            h();
            h();
        }
    }

    @Override
    public final List I() {
        e lastFragment = getLastFragment();
        if (lastFragment != null) {
            ArrayList arrayList = new ArrayList();
            if (lastFragment instanceof kn4) {
                arrayList.addAll(((kn4) lastFragment).I());
            }
            D(arrayList, lastFragment.getFragmentView());
            return arrayList;
        }
        return Collections.EMPTY_LIST;
    }

    public final void J(String str) {
        Runnable runnable = this.c1;
        if (runnable != null) {
            runnable.run();
        }
        ArrayList arrayList = sq5.z().f;
        for (int i = 0; i < arrayList.size(); i++) {
            ((tn) arrayList.get(i)).A0 = 0;
        }
        g(str);
    }

    public final void K() {
        for (e eVar : this.Y0) {
            eVar.onLowMemory();
        }
    }

    public final void L() {
        Runnable runnable;
        if (this.d0 && (runnable = this.J0) != null) {
            this.d0 = false;
            this.e0 = false;
            this.F0 = 0L;
            this.L = null;
            this.M = null;
            this.J0 = null;
            runnable.run();
            h();
        }
    }

    public final void M() {
        if (!this.Y0.isEmpty()) {
            ((e) vp1.n(1, this.Y0)).onPause();
        }
        m6 m6Var = this.K;
        if (m6Var != null) {
            m6Var.onPause();
        }
    }

    public final void N() {
        if (!this.Y0.isEmpty()) {
            ((e) vp1.n(1, this.Y0)).onResume();
        }
        m6 m6Var = this.K;
        if (m6Var != null) {
            m6Var.onResume();
        }
    }

    public final void O(boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        List list = this.Y0;
        if (!z) {
            if (list.size() < 2) {
                g("onSlideAnimationEnd exit");
                return;
            }
            e eVar = (e) vp1.n(1, this.Y0);
            eVar.prepareFragmentToSlide(true, false);
            eVar.onPause();
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
            List list2 = this.Y0;
            list2.remove(list2.size() - 1);
            J("onSlideAnimationEnd");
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
                e eVar2 = (e) vp1.n(1, this.Y0);
                this.H = eVar2.actionBar;
                eVar2.onResume();
                eVar2.onBecomeFullyVisible();
                eVar2.prepareFragmentToSlide(false, false);
            }
        } else if (list.size() >= 2) {
            ((e) vp1.n(1, this.Y0)).prepareFragmentToSlide(true, false);
            e eVar3 = (e) vp1.n(2, this.Y0);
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

    public final void P(Canvas canvas, ViewGroup viewGroup) {
        if (this.I != null && getHeight() < viewGroup.getHeight()) {
            canvas.save();
            canvas.translate(this.I.getX() + getX(), this.I.getY() + getY());
            this.I.draw(canvas);
            canvas.restore();
        }
    }

    public final void Q() {
        this.T = false;
        this.U = true;
        this.w.setVisibility(0);
        this.c0 = false;
        e eVar = (e) vp1.n(2, this.Y0);
        View view = eVar.fragmentView;
        if (view == null && (view = eVar.performCreateView(this.U0)) != null && eVar.isSupportEdgeToEdge() && eVar.drawEdgeNavigationBar()) {
            j6 j6Var = new j6(eVar, (byte) 0);
            WeakHashMap weakHashMap = fqf.a;
            xpf.i(view, j6Var);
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
            pm.F2(aVar);
            if (this.M0) {
                eVar.actionBar.setOccupyStatusBar(false);
            }
            this.w.addView(eVar.actionBar);
        }
        eVar.setTitleOverlayTextIfActionBarAttached(this.Q0, this.R0, this.S0);
        eVar.attachSheets(this.w);
        if (!eVar.hasOwnBackground && view.getBackground() == null) {
            bwe.h(ave.X5, null, view);
        }
        eVar.onResume();
        if (this.u0 != null) {
            this.m0 = eVar.getThemeDescriptions();
        }
        this.s.setLayerType(2, null);
        ((e) vp1.n(1, this.Y0)).prepareFragmentToSlide(true, true);
        eVar.prepareFragmentToSlide(false, true);
    }

    public final boolean R(defpackage.co5 r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ActionBar.ActionBarLayout.R(co5):boolean");
    }

    public final boolean S(e eVar) {
        return R(new co5(eVar));
    }

    public final boolean T(e eVar, boolean z) {
        co5 co5Var = new co5(eVar);
        co5Var.b = z;
        return R(co5Var);
    }

    public final boolean U(e eVar, boolean z, boolean z2) {
        co5 co5Var = new co5(eVar);
        co5Var.b = z;
        co5Var.c = z2;
        co5Var.d = true;
        co5Var.e = false;
        return R(co5Var);
    }

    public final void V(e eVar, boolean z) {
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
            J("presentFragmentInternalRemoveOld");
        } else {
            View view = eVar.fragmentView;
            if (view != null && (viewGroup2 = (ViewGroup) view.getParent()) != null) {
                eVar.onRemoveFromParent();
                try {
                    viewGroup2.removeViewInLayout(eVar.fragmentView);
                } catch (Exception e) {
                    qe4.g(e, true);
                    try {
                        viewGroup2.removeView(eVar.fragmentView);
                    } catch (Exception e2) {
                        qe4.g(e2, true);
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

    public final void W(boolean z, boolean z2) {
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
            bo5 bo5Var = this.T0;
            if (bo5Var != null) {
                bo5Var.b(this, z);
            }
            if (z2) {
                e0();
                return;
            }
            return;
        }
        this.C0 = true;
        this.D0 = z;
        this.E0 = z2;
    }

    public final void X() {
        W(true, true);
    }

    public final void Y() {
        this.s.removeAllViews();
        this.w.removeAllViews();
        this.H = null;
        this.L = null;
        this.M = null;
    }

    public final void Z() {
        while (this.Y0.size() > 0) {
            d0((e) this.Y0.get(0), false);
        }
        View view = this.L0;
        if (view != null) {
            view.animate().alpha(0.0f).setDuration(180L).withEndAction(new k6(this, (byte) 5)).start();
        }
    }

    public final void a(ArrayList arrayList) {
        if (arrayList != null) {
            int[] iArr = new int[arrayList.size()];
            this.g0.add(iArr);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                iArr[i] = ((dwe) arrayList.get(i)).c();
            }
        }
    }

    public final void a0(int i) {
        if (i >= 0 && i < getFragmentStack().size()) {
            c0((e) getFragmentStack().get(i), false);
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        qbg qbgVar = this.w1;
        if (qbgVar != null) {
            n(view, qbgVar);
        }
    }

    public final boolean b(int i, e eVar) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        e j0 = wv0.j0(eVar);
        bo5 bo5Var = this.T0;
        if ((bo5Var != null && !bo5Var.h(j0, this)) || !j0.onFragmentCreate() || this.Y0.contains(j0)) {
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
                        j6 j6Var = new j6(j0, (byte) 0);
                        WeakHashMap weakHashMap = fqf.a;
                        xpf.i(view, j6Var);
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
                    bwe.h(ave.X5, null, view);
                }
                b bVar = this.s;
                bVar.addView(view, Utilities.j(0, bVar.getChildCount(), 0), g2i.c(-1.0f, -1));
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
            J("addFragmentToStack");
        } else {
            if (!this.Y0.isEmpty()) {
                e eVar2 = (e) vp1.n(1, this.Y0);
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
                        j6 j6Var2 = new j6(j0, (byte) 0);
                        WeakHashMap weakHashMap2 = fqf.a;
                        xpf.i(view3, j6Var2);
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
                    bwe.h(ave.X5, null, view3);
                }
                this.s.addView(view3, g2i.c(-1.0f, -1));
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
            J("addFragmentToStack " + i);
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

    public final void b0(e eVar) {
        c0(eVar, false);
    }

    public final void c(ArrayList arrayList) {
        if (arrayList != null) {
            this.l0.add(arrayList);
            int[] iArr = new int[arrayList.size()];
            this.f0.add(iArr);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                dwe dweVar = (dwe) arrayList.get(i);
                iArr[i] = dweVar.c();
                cwe cweVar = dweVar.g;
                dweVar.g = null;
                if (cweVar != null) {
                    ArrayList arrayList2 = this.n0;
                    if (!arrayList2.contains(cweVar)) {
                        arrayList2.add(cweVar);
                    }
                }
            }
        }
    }

    public final void c0(e eVar, boolean z) {
        boolean z2 = true;
        if ((this.Y0.size() > 0 && vp1.n(1, this.Y0) == eVar) || (this.Y0.size() > 1 && vp1.n(2, this.Y0) == eVar)) {
            L();
            H();
        }
        g("removeFragmentFromStack " + z);
        if (this.K0 && this.Y0.size() == 1 && pm.S1()) {
            k(true, false);
            return;
        }
        if (this.T0 != null && this.Y0.size() == 1 && pm.S1()) {
            this.T0.k(this);
        }
        if (!eVar.allowFinishFragmentInsteadOfRemoveFromStack() || z) {
            z2 = false;
        }
        d0(eVar, z2);
    }

    public final void d(boolean z) {
        e eVar;
        int i;
        Animator customSlideTransition;
        int i2;
        int i3;
        if (!this.Y0.isEmpty()) {
            eVar = (e) vp1.n(1, this.Y0);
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
            if (B()) {
                i2 = 380;
            } else {
                i2 = 50;
            }
            int max = Math.max(measuredWidth, i2);
            if (!shouldOverrideSlideTransition) {
                b bVar2 = this.s;
                int measuredWidth2 = bVar2.getMeasuredWidth();
                if (this.n1) {
                    i3 = pm.M(56.0f);
                } else {
                    i3 = 0;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(bVar2, property, measuredWidth2 + i3);
                long j = max;
                animatorSet.playTogether(ofFloat.setDuration(j), ObjectAnimator.ofFloat(this, "innerTranslationX", this.s.getMeasuredWidth()).setDuration(j));
                if (B()) {
                    animatorSet.setInterpolator(t43.h);
                }
            }
        } else {
            int measuredWidth3 = (int) ((320.0f / bVar.getMeasuredWidth()) * x);
            if (B()) {
                i = 320;
            } else {
                i = 120;
            }
            int max2 = Math.max(measuredWidth3, i);
            if (!shouldOverrideSlideTransition) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.s, property, 0.0f);
                long j2 = max2;
                animatorSet.playTogether(ofFloat2.setDuration(j2), ObjectAnimator.ofFloat(this, "innerTranslationX", 0.0f).setDuration(j2));
                if (B()) {
                    animatorSet.setInterpolator(t43.h);
                }
            }
        }
        Animator customSlideTransition2 = eVar.getCustomSlideTransition(false, z, x);
        if (customSlideTransition2 != null) {
            animatorSet.playTogether(customSlideTransition2);
        }
        e eVar2 = (e) vp1.n(2, this.Y0);
        if (eVar2 != null && (customSlideTransition = eVar2.getCustomSlideTransition(false, z, x)) != null) {
            animatorSet.playTogether(customSlideTransition);
        }
        animatorSet.addListener(new z5(this, z));
        this.r1 = animatorSet;
        animatorSet.start();
        this.a0 = true;
    }

    public final void d0(e eVar, boolean z) {
        if (!this.Y0.contains(eVar)) {
            return;
        }
        if (z && vp1.n(1, this.Y0) == eVar) {
            eVar.finishFragment();
        } else if (vp1.n(1, this.Y0) == eVar && this.Y0.size() > 1) {
            eVar.finishFragment(false);
        } else {
            eVar.onPause();
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
            this.Y0.remove(eVar);
            J("removeFragmentFromStackInternal " + z);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.I != null && u(true) > 0) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, getHeight() - (this.I.getMeasuredHeight() + this.x1.d), getWidth(), getHeight(), this.I.getBackgroundPaint());
        } else {
            canvas2 = canvas;
        }
        this.e1 = true;
        if (this.W0) {
            canvas2.save();
            float M = pm.M(24.0f);
            RectF rectF = pm.P;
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
            bo5 bo5Var = this.T0;
            if ((bo5Var != null && bo5Var.j()) || super.dispatchKeyEventPreIme(keyEvent)) {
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

    public final void e(eo5 eo5Var, Runnable runnable) {
        int size;
        boolean z;
        zue zueVar;
        if (!this.d0 && !this.U) {
            AnimatorSet animatorSet = this.u0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.u0 = null;
            }
            if (eo5Var.e) {
                size = 1;
            } else {
                size = this.Y0.size();
            }
            jt6 jt6Var = new jt6(this, size, eo5Var, runnable, (byte) 2);
            if (size >= 1 && eo5Var.f && eo5Var.g) {
                if (eo5Var.m == null) {
                    f0(null);
                }
                int i = eo5Var.b;
                if (i != -1 && (zueVar = eo5Var.a) != null) {
                    zueVar.u(i);
                    ave.y1(eo5Var.a, true, false, true, false, false);
                }
                zue zueVar2 = eo5Var.a;
                boolean z2 = eo5Var.c;
                if (runnable == null) {
                    ave.q(zueVar2, true, z2);
                    jt6Var.run();
                    return;
                }
                b1 b1Var = new b1(jt6Var, (byte) 3);
                int i2 = ave.a;
                if (zueVar2 == null) {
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
                if (zueVar2.b == null && zueVar2.d == null) {
                    if (!z2) {
                        SharedPreferences.Editor edit = gg7.g1().edit();
                        edit.remove("theme");
                        edit.apply();
                    }
                    ave.cm.clear();
                    ave.d0 = 0;
                    ave.e0 = null;
                    ave.b0 = null;
                    ave.c0 = null;
                    if (!z2 && ave.M == null) {
                        ave.K = zueVar2;
                        if (ave.I == ave.J) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            ave.T = 2000;
                            ave.U = SystemClock.elapsedRealtime();
                            pm.i3(new uj6((byte) 7), 2100L);
                        }
                    }
                    ave.I = zueVar2;
                    ave.s1(false, false);
                    if (ave.M == null && !ave.Q) {
                        gg7.w1(zueVar2.I).N4(zueVar2, zueVar2.i(false), z2, false);
                    }
                    b1Var.run();
                    return;
                }
                if (!z2) {
                    SharedPreferences.Editor edit2 = gg7.g1().edit();
                    edit2.putString("theme", zueVar2.k());
                    edit2.apply();
                }
                String[] strArr = new String[1];
                try {
                    jf7 jf7Var = new jf7(strArr, zueVar2, z2, b1Var, (byte) 18);
                    int i3 = ave.om + 1;
                    ave.om = i3;
                    p71 p71Var = new p71(i3, b1Var, jf7Var);
                    String str = zueVar2.d;
                    if (str != null) {
                        Utilities.i.b(new cva((Object) p71Var, (Object) null, str, (Object) null, (byte) 16));
                        return;
                    } else {
                        Utilities.i.b(new cva((Object) p71Var, (Object) new File(zueVar2.b), (String) null, (Object) strArr, (byte) 16));
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    zueVar2 = zueVar2;
                    z2 = z2;
                    b1Var = b1Var;
                    qe4.g(e, true);
                    if (ave.M == null) {
                        gg7.w1(zueVar2.I).N4(zueVar2, zueVar2.i(false), z2, false);
                    }
                    b1Var.run();
                    return;
                }
            }
            jt6Var.run();
            return;
        }
        this.x0 = true;
        this.y0 = eo5Var.a;
        this.A0 = eo5Var.c;
        this.B0 = eo5Var.b;
        this.z0 = eo5Var.g;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void e0() {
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
                            j6 j6Var = new j6(eVar2, (byte) 0);
                            WeakHashMap weakHashMap = fqf.a;
                            xpf.i(view2, j6Var);
                            this.s.invalidate();
                        }
                    } else {
                        ViewGroup viewGroup3 = (ViewGroup) view2.getParent();
                        if (viewGroup3 != null) {
                            eVar2.onRemoveFromParent();
                            viewGroup3.removeView(view2);
                        }
                    }
                    this.s.addView(view2, g2i.c(-1.0f, -1));
                    this.s.setShouldHandleBottomInsets(eVar2.getEdgeToEdgeSupportMode());
                    this.s.setDrawNavigationBar(eVar2.drawEdgeNavigationBar());
                    a aVar2 = eVar2.actionBar;
                    if (aVar2 != null && aVar2.O) {
                        if (this.M0) {
                            aVar2.setOccupyStatusBar(false);
                        }
                        pm.F2(eVar2.actionBar);
                        this.s.addView(eVar2.actionBar);
                    }
                    eVar2.setTitleOverlayTextIfActionBarAttached(this.Q0, this.R0, this.S0);
                    eVar2.attachSheets(this.s);
                    eVar2.onResume();
                    eVar2.onBecomeFullyVisible();
                    this.H = eVar2.actionBar;
                    if (!eVar2.hasOwnBackground && view2.getBackground() == null) {
                        bwe.h(ave.X5, null, view2);
                    }
                }
            }
        }
    }

    public final void f0(uu1 uu1Var) {
        int v0;
        try {
            int i = ave.Z4;
            this.o0 = new int[i];
            for (int i2 = 0; i2 < i; i2++) {
                int[] iArr = this.o0;
                if (uu1Var != null) {
                    v0 = uu1Var.h(i2);
                } else {
                    v0 = ave.v0(null, i2, false);
                }
                iArr[i2] = v0;
            }
        } catch (Exception e) {
            qe4.g(e, true);
            this.o0 = null;
        }
    }

    public final void g(String str) {
        boolean z = n21.a;
        ArrayList arrayList = this.s1;
        StringBuilder l = c50.l(str, " ");
        l.append(this.Y0.size());
        arrayList.add(0, l.toString());
        if (this.s1.size() > 20) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < 10; i++) {
                arrayList2.add((String) this.s1.get(i));
            }
            this.s1 = arrayList2;
        }
        k6 k6Var = this.t1;
        pm.r(k6Var);
        pm.i3(k6Var, 500L);
    }

    public final void g0(boolean z, boolean z2, boolean z3) {
        if (z2) {
            this.O0 = 0.0f;
            this.P0 = System.nanoTime() / 1000000;
        }
        n6 n6Var = new n6(this, z2, z3, z);
        this.N0 = n6Var;
        pm.h3(n6Var);
    }

    @Override
    public e getBackgroundFragment() {
        if (getFragmentStack().size() <= 1) {
            return null;
        }
        return (e) getFragmentStack().get(getFragmentStack().size() - 2);
    }

    @Override
    public sy0 getBottomSheet() {
        return null;
    }

    public dz0 getBottomSheetTabs() {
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

    public ft3 getDrawerLayoutContainer() {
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
        return (e) vp1.n(1, this.Y0);
    }

    public e getLastFragmentIncludeMainTabs() {
        e lastFragment = getLastFragment();
        if (lastFragment instanceof hn6) {
            return ((hn6) lastFragment).j0();
        }
        return lastFragment;
    }

    @Override
    public c77 getMessageDrawableOutMediaStart() {
        return this.j0;
    }

    @Override
    public c77 getMessageDrawableOutStart() {
        return this.i0;
    }

    @Override
    public Activity getParentActivity() {
        Context context = getView().getContext();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        qf6.j("NavigationLayout added in non-activity context!");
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

    public a44 getSheetFragment() {
        return v();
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

    public final void h() {
        if (this.C0) {
            W(this.D0, this.E0);
            this.C0 = false;
        } else if (this.x0) {
            eo5 eo5Var = new eo5(this.y0, this.B0, this.A0, true);
            boolean z = this.z0;
            if (!z) {
                eo5Var.g = z;
                eo5Var.f = z;
            }
            e(eo5Var, null);
            this.y0 = null;
            this.x0 = false;
        }
    }

    public final boolean h0() {
        e eVar;
        if (!this.Y0.isEmpty()) {
            eVar = (e) vp1.n(1, this.Y0);
        } else {
            eVar = null;
        }
        if (eVar != null && eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().w()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final boolean i() {
        if (this.e0) {
            return false;
        }
        if (this.d0 && (this.F0 < System.currentTimeMillis() - 1500 || this.h)) {
            E(true);
        }
        return this.d0;
    }

    public final void j() {
        k(false, false);
    }

    public final void k(boolean z, boolean z2) {
        boolean z3;
        e eVar;
        boolean z4;
        boolean z5;
        e lastFragment = getLastFragment();
        if (lastFragment == null || !lastFragment.closeLastFragment()) {
            bo5 bo5Var = this.T0;
            if ((bo5Var == null || bo5Var.k(this)) && !i() && !this.Y0.isEmpty()) {
                Activity activity = this.U0;
                if (activity.getCurrentFocus() != null) {
                    pm.x1(activity.getCurrentFocus());
                }
                setInnerTranslationX(0.0f);
                if (!z2 && (this.h || this.e0 || (z && gg7.g1().getBoolean("view_animations", true)))) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                e eVar2 = (e) vp1.n(1, this.Y0);
                AnimatorSet animatorSet = null;
                if (this.Y0.size() > 1) {
                    eVar = (e) vp1.n(2, this.Y0);
                } else {
                    eVar = null;
                }
                if (eVar != null) {
                    if (ave.v0(null, ave.m8, false) != -1 && (!eVar.hasForceLightStatusBar() || ave.B0().o())) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    pm.p3(activity, z4);
                    b bVar = this.s;
                    this.s = this.w;
                    this.w = bVar;
                    eVar.setParentLayout(this);
                    View view = eVar.fragmentView;
                    if (view == null && (view = eVar.performCreateView(activity)) != null && eVar.isSupportEdgeToEdge() && eVar.drawEdgeNavigationBar()) {
                        j6 j6Var = new j6(eVar, (byte) 0);
                        WeakHashMap weakHashMap = fqf.a;
                        xpf.i(view, j6Var);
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
                                qe4.g(e, true);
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
                            pm.F2(eVar.actionBar);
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
                        bwe.h(ave.X5, null, view);
                    }
                    if (z3) {
                        this.F0 = System.currentTimeMillis();
                        this.d0 = true;
                        eVar2.setRemovingFromStack(true);
                        this.I0 = new ft6(this, eVar2, eVar, (byte) 8);
                        if (!this.h && !this.e0) {
                            animatorSet = eVar2.onCustomTransitionAnimation(false, new k6(this, (byte) 3));
                        }
                        if (animatorSet == null) {
                            if (!this.h) {
                                if (!this.s.b && !this.w.b) {
                                    if (!this.e0) {
                                        z5 = false;
                                        g0(false, true, z5);
                                    }
                                } else {
                                    o1 o1Var = new o1(this, (byte) 1);
                                    this.d = o1Var;
                                    pm.i3(o1Var, 200L);
                                }
                            }
                            z5 = true;
                            g0(false, true, z5);
                        } else {
                            this.O = animatorSet;
                            c41 c41Var = c41.x;
                            if (c41Var != null && c41Var.m) {
                                c41Var.b();
                            }
                        }
                        J("closeLastFragment");
                    } else {
                        l(eVar2);
                        eVar2.onTransitionAnimationEnd(false, true);
                        eVar.onTransitionAnimationEnd(true, true);
                        eVar.onBecomeFullyVisible();
                    }
                } else if (this.K0 && !z2) {
                    this.F0 = System.currentTimeMillis();
                    this.d0 = true;
                    this.I0 = new cf2(this, eVar2, (byte) 20);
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
                    this.O.addListener(new l6(this, (byte) 0));
                    this.O.start();
                } else {
                    d0(eVar2, false);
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

    public final void l(e eVar) {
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
        J("closeLastFragmentInternalRemoveOld");
    }

    public final void m() {
        List fragmentStack = getFragmentStack();
        if (!fragmentStack.isEmpty()) {
            ((e) vp1.n(1, fragmentStack)).dismissCurrentDialog();
        }
    }

    public final void n(View view, qbg qbgVar) {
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
        gbg cbgVar;
        boolean z2 = this.W0;
        if (z2) {
            if ((view instanceof b) && ((b) view).y) {
                int i9 = qbgVar.a.f(8).d;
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
                qbg qbgVar2 = qbg.b;
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 34) {
                    cbgVar = new fbg(qbgVar2);
                } else if (i10 >= 30) {
                    cbgVar = new ebg(qbgVar2);
                } else if (i10 >= 29) {
                    cbgVar = new dbg(qbgVar2);
                } else {
                    cbgVar = new cbg(qbgVar2);
                }
                cbgVar.c(8, ut5.b(0, 0, 0, max));
                fqf.b(view, cbgVar.b());
                return;
            }
            fqf.b(view, qbg.b);
            return;
        }
        boolean z3 = this.X0;
        boolean z4 = true;
        if (!z2 && !z3 && (getParent() instanceof RelativeLayout)) {
            z = true;
        } else {
            z = false;
        }
        ut5 ut5Var = this.x1;
        ut5 ut5Var2 = this.y1;
        if (view instanceof dz0) {
            if (z3) {
                i6 = 0;
            } else {
                i6 = ut5Var.a;
            }
            if (z) {
                i7 = 0;
            } else {
                i7 = ut5Var.c;
            }
            pm.A3(view, i6, 0, i7, ut5Var.d);
        } else if (view instanceof b) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            b bVar = (b) view;
            int u = u(false);
            if (u > 0) {
                i = ut5Var.d + u;
            } else {
                i = 0;
            }
            jv3 jv3Var = bVar.x;
            if (jv3Var != jv3.c) {
                z4 = false;
            }
            if (!z4 && !z3) {
                i2 = ut5Var2.a;
            } else {
                i2 = 0;
            }
            if (!z4 && !z) {
                i3 = ut5Var2.c;
            } else {
                i3 = 0;
            }
            if (z4 && !z3) {
                i4 = 0;
            } else {
                i4 = ut5Var2.a;
            }
            if (z4 && !z) {
                i5 = 0;
            } else {
                i5 = ut5Var2.c;
            }
            if (jv3Var == jv3.a) {
                i = Math.max(i, ut5Var2.d);
                fqf.b(view, qbg.b);
            } else {
                fqf.b(view, qbgVar.a.m(i4, 0, i5, i));
            }
            view.setPadding(i2, 0, i3, i);
        }
    }

    public final void o(Canvas canvas, int i, int i2) {
        if (z1 != null && oia.z1) {
            int i3 = i / 2;
            if (z1.getAlpha() != i3) {
                z1.setAlpha(i3);
            }
            z1.setBounds(0, i2, getMeasuredWidth(), z1.getIntrinsicHeight() + i2);
            z1.draw(canvas);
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
                if (dialog instanceof sy0) {
                    ((sy0) dialog).W(configuration);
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
        if (!this.a0 && !i() && !onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        a aVar;
        t6 t6Var;
        if (i == 82 && !i() && !this.U && (aVar = this.H) != null && !aVar.D() && (t6Var = aVar.I) != null) {
            int childCount = t6Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    break;
                }
                View childAt = t6Var.getChildAt(i2);
                if (childAt instanceof t7) {
                    t7 t7Var = (t7) childAt;
                    if (t7Var.getVisibility() != 0) {
                        continue;
                    } else if (t7Var.t()) {
                        t7Var.V(null, null);
                        break;
                    } else if (t7Var.W) {
                        t6Var.n(((Integer) t7Var.getTag()).intValue());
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
            eVar = (e) vp1.n(1, this.Y0);
        } else {
            eVar = null;
        }
        if (eVar != null && !eVar.isSupportEdgeToEdge() && h0()) {
            int A = A();
            eVar.setKeyboardHeightFromParent(A);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) + A, 1073741824));
            return;
        }
        bo5 bo5Var = this.T0;
        if (bo5Var != null) {
            int[] iArr = this.i1;
            iArr[0] = i;
            iArr[1] = i2;
            bo5Var.e(iArr);
            i = iArr[0];
            i2 = iArr[1];
        }
        if (A() <= pm.M(20.0f)) {
            z = false;
        }
        this.h1 = z;
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        m6 m6Var;
        boolean z = false;
        if (!i() && !this.G0 && !this.a0 && !this.n1) {
            if (this.Y0.size() > 1 && ((m6Var = this.K) == null || m6Var.getLastSheet() == null || !this.K.getLastSheet().s())) {
                if (motionEvent != null) {
                    if (motionEvent.getAction() == 0) {
                        if (!((e) vp1.n(1, this.Y0)).isSwipeBackEnabled(motionEvent)) {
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
                        if (!this.d0 && !this.h && this.T && !this.U && max >= pm.d1(true, 0.4f) && Math.abs(max) / 3 > abs) {
                            if (((e) vp1.n(1, this.Y0)).canBeginSlide() && s(this, motionEvent.getX(), motionEvent.getY()) == null) {
                                this.V = (int) motionEvent.getX();
                                Q();
                            } else {
                                this.T = false;
                            }
                        } else if (this.U) {
                            if (!this.c0) {
                                Activity activity = this.U0;
                                if (activity.getCurrentFocus() != null) {
                                    pm.x1(activity.getCurrentFocus());
                                }
                                ((e) vp1.n(1, this.Y0)).onBeginSlide();
                                this.c0 = true;
                            }
                            boolean B = B();
                            b bVar2 = this.s;
                            if (B) {
                                float f = max;
                                bVar2.setTranslationX((f / getWidth()) * pm.M(56.0f) * 5);
                                setInnerTranslationX((f / getWidth()) * pm.M(56.0f) * 5);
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
                    e eVar = (e) vp1.n(1, this.Y0);
                    if (!this.h && !this.e0 && !this.U && eVar.isSwipeBackEnabled(motionEvent)) {
                        float xVelocity = this.b0.getXVelocity();
                        float yVelocity = this.b0.getYVelocity();
                        if (xVelocity >= 3500.0f && xVelocity > Math.abs(yVelocity) && eVar.canBeginSlide()) {
                            this.V = (int) motionEvent.getX();
                            Q();
                            if (!this.c0) {
                                if (((Activity) getContext()).getCurrentFocus() != null) {
                                    pm.x1(((Activity) getContext()).getCurrentFocus());
                                }
                                this.c0 = true;
                            }
                        }
                    }
                    if (this.U) {
                        float x = this.s.getX();
                        float xVelocity2 = this.b0.getXVelocity();
                        float yVelocity2 = this.b0.getYVelocity();
                        if (!B() ? x < this.s.getMeasuredWidth() / 3.0f : !(x >= pm.M(56.0f) / 2 && xVelocity2 >= -1000.0f)) {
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

    public final void p() {
        boolean z = true;
        this.n = true;
        this.h = false;
        e eVar = (e) vp1.n(1, this.Y0);
        eVar.fragmentView.setOutlineProvider(null);
        eVar.fragmentView.setClipToOutline(false);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) eVar.fragmentView.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = 0;
        layoutParams.topMargin = 0;
        layoutParams.height = -1;
        eVar.fragmentView.setLayoutParams(layoutParams);
        V((e) vp1.n(2, this.Y0), false);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(eVar.fragmentView, View.SCALE_X, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(eVar.fragmentView, View.SCALE_Y, 1.0f, 1.05f, 1.0f));
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(new t43(0.42d, 0.0d, 0.58d, 1.0d));
        animatorSet.addListener(new w5(this, eVar, (byte) 2));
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
            if (ave.v0(null, ave.m8, false) != -1 && (!eVar.hasForceLightStatusBar() || ave.B0().o())) {
                z = false;
            }
            pm.p3(activity, z);
        } catch (Exception unused2) {
        }
    }

    public final boolean q(Menu menu) {
        if (!this.Y0.isEmpty() && ((e) vp1.n(1, this.Y0)).extendActionMode(menu)) {
            return true;
        }
        return false;
    }

    public final e r() {
        if (!getFragmentStack().isEmpty()) {
            for (int size = getFragmentStack().size() - 1; size >= 0; size--) {
                e eVar = (e) getFragmentStack().get(size);
                if (eVar != null && !eVar.isFinishing() && !eVar.isRemovingFromStack() && tl6.class.isInstance(eVar)) {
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

    @Override
    public void setBackgroundView(View view) {
        this.L0 = view;
    }

    @Override
    public void setDelegate(bo5 bo5Var) {
        this.T0 = bo5Var;
    }

    @Override
    public void setDrawerLayoutContainer(ft3 ft3Var) {
        this.y = ft3Var;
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
        dz0 dz0Var = this.I;
        if (dz0Var != null) {
            k6 k6Var = new k6(this, (byte) 0);
            k6 k6Var2 = new k6(this, (byte) 1);
            dz0Var.M.remove(k6Var);
            dz0Var.N.remove(k6Var2);
            pm.F2(this.I);
            this.I = null;
        }
        boolean z = this.V0;
        Activity activity = this.U0;
        if (z) {
            dz0 dz0Var2 = new dz0(activity, this);
            this.I = dz0Var2;
            this.J = new zy0(dz0Var2);
            dz0 dz0Var3 = this.I;
            k6 k6Var3 = new k6(this, (byte) 0);
            k6 k6Var4 = new k6(this, (byte) 1);
            dz0Var3.M.add(k6Var3);
            dz0Var3.N.add(k6Var4);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.M(76.0f));
            layoutParams.gravity = 87;
            addView(this.I, layoutParams);
            mz0 mz0Var = LaunchActivity.N1.A0;
            if (mz0Var != null) {
                mz0Var.setTabsView(this.I);
            }
        }
        b bVar = this.w;
        if (bVar != null) {
            pm.F2(bVar);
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
            pm.F2(bVar3);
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
            pm.F2(bVar5);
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
        m6 m6Var = this.K;
        if (m6Var != null) {
            m6Var.setParentLayout(this);
            m6 m6Var2 = this.K;
            View view = m6Var2.fragmentView;
            if (view == null) {
                view = m6Var2.performCreateView(activity);
            }
            if (view.getParent() != this.x) {
                pm.F2(view);
                this.x.addView(view, g2i.c(-1.0f, -1));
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
            if (B()) {
                measuredWidth = Utilities.l(f / (pm.M(56.0f) * 6));
            } else {
                measuredWidth = f / this.s.getMeasuredWidth();
            }
            e eVar = (e) vp1.n(2, this.Y0);
            eVar.onSlideProgress(false, measuredWidth);
            e eVar2 = (e) vp1.n(1, this.Y0);
            float a = o3i.a(measuredWidth * 2.0f, 0.0f, 1.0f);
            if (eVar2.isBeginToShow() && (navigationBarColor = eVar2.getNavigationBarColor()) != (navigationBarColor2 = eVar.getNavigationBarColor())) {
                eVar2.setNavigationBarColor(en2.f(a, navigationBarColor, navigationBarColor2));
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
        ft3 ft3Var = this.y;
        if (ft3Var != null) {
            ft3Var.setInternalNavigationBarColor(i);
        }
        dz0 dz0Var = this.I;
        if (dz0Var != null) {
            if (!this.U && !this.a0) {
                z = true;
            } else {
                z = false;
            }
            dz0Var.i(i, z);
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
        this.w0 = f;
        boolean z = false;
        for (int i = 0; i < this.s0; i++) {
            int f2 = f(f, this.q0[i], this.r0[i]);
            uu1 uu1Var = this.t0;
            int[] iArr = this.p0;
            if (uu1Var != null) {
                uu1Var.i(iArr[i], f2);
            } else {
                int i2 = iArr[i];
                SparseIntArray sparseIntArray = ave.em;
                if (sparseIntArray != null) {
                    sparseIntArray.put(i2, f2);
                }
            }
        }
        ArrayList arrayList = this.l0;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ArrayList arrayList2 = (ArrayList) arrayList.get(i3);
            int[] iArr2 = (int[]) this.f0.get(i3);
            int[] iArr3 = (int[]) this.g0.get(i3);
            int size2 = arrayList2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                int f3 = f(f, iArr2[i4], iArr3[i4]);
                dwe dweVar = (dwe) arrayList2.get(i4);
                wue wueVar = dweVar.n;
                int i5 = dweVar.e;
                if (wueVar != null) {
                    wueVar.i(i5, f3);
                } else {
                    SparseIntArray sparseIntArray2 = ave.em;
                    if (sparseIntArray2 != null) {
                        sparseIntArray2.put(i5, f3);
                    }
                }
                dweVar.e(f3, false, false);
            }
        }
        ArrayList arrayList3 = this.n0;
        int size3 = arrayList3.size();
        for (int i6 = 0; i6 < size3; i6++) {
            cwe cweVar = (cwe) arrayList3.get(i6);
            if (cweVar != null) {
                cweVar.b();
                cweVar.a(f);
            }
        }
        ArrayList arrayList4 = this.m0;
        if (arrayList4 != null) {
            int size4 = arrayList4.size();
            for (int i7 = 0; i7 < size4; i7++) {
                dwe dweVar2 = (dwe) this.m0.get(i7);
                dweVar2.e(ave.u0(dweVar2.e, dweVar2.n), false, false);
            }
        }
        dig digVar = this.k0;
        if (digVar != null) {
            uu1 uu1Var2 = (uu1) digVar.a;
            uu1Var2.B.E0.invalidate();
            uu1Var2.o.K = f;
            uu1Var2.p.K = f;
            uu1Var2.v(f);
        }
        bo5 bo5Var = this.T0;
        if (bo5Var != null) {
            bo5Var.a(f);
        }
        awe aweVar = bwe.a;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (f < 1.0f && currentAnimationTimeMillis == bwe.c && f == bwe.d) {
            if (getWindowToken() == null) {
                bwe.c0(this, false);
            }
        } else {
            bwe.c = currentAnimationTimeMillis;
            bwe.d = f;
            if (f >= 1.0f) {
                z = true;
            }
            bwe.b0(this, z);
        }
        C();
    }

    @Override
    public void setUseAlphaAnimations(boolean z) {
        this.K0 = z;
    }

    @Override
    public void setWindow(Window window) {
        this.c = window;
    }

    public final void t() {
        if (this.h || this.e0) {
            if (this.d0 && this.I0 != null) {
                return;
            }
            Runnable runnable = this.e;
            if (runnable != null) {
                pm.r(runnable);
                this.e = null;
            }
            k(true, false);
        }
    }

    public final int u(boolean z) {
        dz0 dz0Var;
        if (this.V0 && (dz0Var = this.I) != null) {
            if (z) {
                return (int) dz0Var.K;
            }
            return dz0Var.L;
        }
        return 0;
    }

    public final a44 v() {
        Activity activity = this.U0;
        if (activity == null) {
            return null;
        }
        if (this.K == null) {
            m6 m6Var = new m6(this);
            this.K = m6Var;
            m6Var.setParentLayout(this);
            m6 m6Var2 = this.K;
            View view = m6Var2.fragmentView;
            if (view == null) {
                view = m6Var2.performCreateView(activity);
            }
            if (view.getParent() != this.x) {
                pm.F2(view);
                this.x.addView(view, g2i.c(-1.0f, -1));
                this.x.setShouldHandleBottomInsets(this.K.getEdgeToEdgeSupportMode());
                this.x.setDrawNavigationBar(this.K.drawEdgeNavigationBar());
            }
            this.K.onResume();
            this.K.onBecomeFullyVisible();
        }
        return this.K;
    }

    public final boolean w() {
        if (!this.h && !this.e0) {
            return false;
        }
        return true;
    }

    public final boolean y() {
        return this.W0;
    }

    public final boolean z() {
        if (!this.d0 && !this.a0) {
            return false;
        }
        return true;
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
