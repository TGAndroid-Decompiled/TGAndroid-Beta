package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.ProfileActivity;
public final class y56 {
    public boolean A;
    public final int[] A0;
    public boolean B;
    public Integer B0;
    public int C;
    public Integer C0;
    public float D;
    public Integer D0;
    public u56 E;
    public Integer E0;
    public od F;
    public ValueAnimator F0;
    public final Rect G;
    public boolean G0;
    public ViewGroup H;
    public c7 H0;
    public final LinearLayout I;
    public View I0;
    public int J;
    public final int[] J0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout K;
    public hn0 K0;
    public final boolean L;
    public final RectF L0;
    public final boolean M;
    public final boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public int R;
    public boolean S;
    public byte T;
    public int U;
    public int V;
    public int W;
    public int X;
    public ArrayList Y;
    public ArrayList Z;
    public final ViewGroup a;
    public boolean a0;
    public ViewGroup b;
    public float b0;
    public final e c;
    public boolean c0;
    public final f6c d;
    public float d0;
    public final Context e;
    public float e0;
    public final View f;
    public float f0;
    public Drawable g;
    public boolean g0;
    public int h;
    public boolean h0;
    public byte i;
    public boolean i0;
    public boolean j;
    public int j0;
    public int k;
    public short k0;
    public int l;
    public boolean l0;
    public r56 m;
    public boolean m0;
    public x95 n;
    public boolean n0;
    public final float[] o;
    public boolean o0;
    public Runnable p;
    public int p0;
    public float q;
    public boolean q0;
    public float r;
    public boolean r0;
    public short s;
    public float s0;
    public boolean t;
    public float t0;
    public boolean u;
    public boolean u0;
    public boolean v;
    public hn0 v0;
    public boolean w;
    public boolean w0;
    public zm0 x;
    public View x0;
    public boolean y;
    public pd y0;
    public boolean z;
    public xm1 z0;

    public y56(e eVar, View view, boolean z) {
        short s;
        aw5 parentLayout;
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.D = -1.0f;
        this.G = new Rect();
        this.Q = true;
        this.R = -4;
        this.b0 = 1.0f;
        this.A0 = new int[2];
        this.J0 = new int[2];
        this.L0 = new RectF();
        if (eVar.getContext() != null) {
            zm0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
            if ((((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).M0) || (((eVar instanceof bp3) && ((bp3) eVar).a0) || (((eVar instanceof ContactsActivity) && ((ContactsActivity) eVar).K) || ((eVar instanceof ata) && ((ata) eVar).R)))) && (parentLayout = eVar.getParentLayout()) != null) {
                e safeLastFragment = parentLayout.getSafeLastFragment();
                if (safeLastFragment instanceof iv6) {
                    eVar = safeLastFragment;
                }
            }
            this.c = eVar;
            f6c resourceProvider = eVar.getResourceProvider();
            this.d = resourceProvider;
            this.e = eVar.getContext();
            this.f = view;
            if (cm.B(j6c.u0(j6c.X5, resourceProvider)) > 0.705d) {
                s = 102;
            } else {
                s = 51;
            }
            this.s = s;
            this.L = z;
            this.N = true;
            this.M = false;
            E();
            if (itemOptionsGlassColors != null) {
                this.x = itemOptionsGlassColors;
                this.v = true;
                this.s = (short) 26;
            }
        }
    }

    public static void D(View view, ViewGroup viewGroup, float[] fArr) {
        if (view != null && viewGroup != null) {
            float f = 0.0f;
            float f2 = 0.0f;
            while (view != viewGroup) {
                float y = view.getY() + f;
                float x = view.getX() + f2;
                if ((view instanceof ScrollView) || (view instanceof HorizontalScrollView)) {
                    x -= view.getScrollX();
                    y -= view.getScrollY();
                }
                f2 = x;
                f = y;
                if (!(view.getParent() instanceof View)) {
                    break;
                }
                view = (View) view.getParent();
                if (!(view instanceof ViewGroup)) {
                    return;
                }
            }
            fArr[0] = f2 - viewGroup.getPaddingLeft();
            fArr[1] = f - viewGroup.getPaddingTop();
        }
    }

    public static y56 I(ViewGroup viewGroup, f6c f6cVar, View view) {
        return new y56(viewGroup, f6cVar, view, false, false, false);
    }

    public static y56 J(ViewGroup viewGroup, f6c f6cVar, View view, boolean z) {
        return new y56(viewGroup, f6cVar, view, z, false, false);
    }

    public static y56 K(e eVar, View view) {
        return new y56(eVar, view, false);
    }

    public static y56 L(e eVar, View view) {
        return new y56(eVar, view, true);
    }

    public static void X(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt instanceof l8) {
                    ((l8) childAt).setColor(i);
                } else if (childAt instanceof ViewGroup) {
                    X((ViewGroup) childAt, i);
                }
            }
        }
    }

    public static void e(y56 y56Var, knb knbVar, final HashSet hashSet, boolean z, Runnable runnable, final yvc yvcVar) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        Context context = y56Var.e;
        bo3 bo3Var = new bo3(context, (byte) 3);
        LinearLayout linearLayout = new LinearLayout(context);
        bo3Var.addView(linearLayout);
        linearLayout.setOrientation(1);
        y56Var.r(bo3Var, zdf.o(-1, -2));
        float f = 0.12f;
        float f2 = 18.0f;
        if (z && runnable != null) {
            c8 c8Var = new c8(2, y56Var.d, y56Var.e, false, false);
            c8Var.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
            int i = j6c.y8;
            c8Var.c(i, j6c.z8);
            c8Var.i(0.12f, i);
            c8Var.k(on6.M0(2131744309, null), 2131231777, null);
            c8Var.setOnClickListener(new lq3(runnable, (byte) 5));
            linearLayout.addView(c8Var, zdf.o(-1, -2));
        }
        ArrayList arrayList2 = knbVar.h;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            final pnb pnbVar = (pnb) obj;
            final int i3 = pnbVar.a;
            final boolean contains = hashSet.contains(Integer.valueOf(i3));
            float f3 = f2;
            c8 c8Var2 = new c8(2, y56Var.d, y56Var.e, false, false);
            c8Var2.setChecked(contains);
            c8Var2.setPadding(cm.M(f3), 0, cm.M(f3), 0);
            int i4 = j6c.y8;
            c8Var2.c(i4, j6c.z8);
            c8Var2.i(f, i4);
            TLRPC.Photo photo = pnbVar.c;
            if (photo != null && (arrayList = photo.sizes) != null) {
                c8Var2.l(pnbVar.b, qy5.f(kj4.x(pnbVar.c.sizes, cm.M(24.0f), false, kj4.x(arrayList, 50, false, null, false), true), pnbVar.c), "50_50", null, null);
            } else {
                c8Var2.k(pnbVar.b, 2131232170, null);
            }
            c8Var2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    boolean z2 = contains;
                    HashSet hashSet2 = hashSet;
                    int i5 = i3;
                    if (z2) {
                        hashSet2.remove(Integer.valueOf(i5));
                    } else {
                        hashSet2.add(Integer.valueOf(i5));
                    }
                    yvcVar.a(pnbVar);
                }
            });
            linearLayout.addView(c8Var2, zdf.o(-1, -2));
            f2 = f3;
            f = 0.12f;
        }
    }

    public static void t(View view, ArrayList arrayList, ArrayList arrayList2) {
        if (view.getVisibility() == 0) {
            if (view instanceof v56) {
                arrayList.add(view);
            }
            if (view instanceof w56) {
                arrayList2.add(view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    t(viewGroup.getChildAt(i), arrayList, arrayList2);
                }
            }
        }
    }

    public static View x(View view, int i, int i2) {
        if (view != null && view.getVisibility() == 0) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i3 = iArr[0];
            int i4 = iArr[1];
            int width = view.getWidth() + i3;
            int height = view.getHeight() + i4;
            if (i >= i3 && i < width && i2 >= i4 && i2 < height) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View x = x(viewGroup.getChildAt(childCount), i, i2);
                        if (x != null) {
                            return x;
                        }
                    }
                }
                if (view.isClickable() && view.isEnabled() && !(view instanceof l8)) {
                    return view;
                }
            }
        }
        return null;
    }

    public final int A() {
        View childAt;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null && this.H == null) {
            return 0;
        }
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.H) {
            return actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        }
        int i = 0;
        for (int i2 = 0; i2 < this.H.getChildCount() - 1; i2++) {
            if (i2 == this.H.getChildCount() - 1) {
                childAt = this.K;
            } else {
                childAt = this.H.getChildAt(i2);
            }
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                i = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt).getItemsCount() + i;
            }
        }
        return i;
    }

    public final c8 B() {
        LinearLayout linearLayout = this.I;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() > 0) {
                View childAt = linearLayout.getChildAt(linearLayout.getChildCount() - 1);
                if (childAt instanceof c8) {
                    return (c8) childAt;
                }
                return null;
            }
            return null;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K;
            View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout2.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount() - 1);
            if (childAt2 instanceof c8) {
                return (c8) childAt2;
            }
            return null;
        }
        return null;
    }

    public final View C() {
        LinearLayout linearLayout = this.I;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() > 0) {
                return linearLayout.getChildAt(linearLayout.getChildCount() - 1);
            }
            return null;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K;
            return actionBarPopupWindow$ActionBarPopupWindowLayout2.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount() - 1);
        }
        return null;
    }

    public final void E() {
        int i;
        int i2 = 0;
        if (this.M) {
            i = 2;
        } else {
            i = 0;
        }
        int i3 = (this.L ? 1 : 0) | i;
        if (!this.N) {
            i2 = 4;
        }
        q56 q56Var = new q56(this, this.e, this.d, i3 | i2);
        this.K = q56Var;
        q56Var.setDispatchKeyEventListener(new m56(this, (byte) 0));
        this.H = this.K;
    }

    public final void F() {
        Q();
        View view = this.f;
        if (view == null) {
            return;
        }
        this.x0 = view;
        view.getLocationOnScreen(this.A0);
        this.y0 = new pd(this, (byte) 2);
        this.x0.getViewTreeObserver().addOnScrollChangedListener(this.y0);
        xm1 xm1Var = new xm1(this, (byte) 6);
        this.z0 = xm1Var;
        this.x0.addOnLayoutChangeListener(xm1Var);
    }

    public final boolean G() {
        r56 r56Var = this.m;
        if (r56Var != null && r56Var.isShowing()) {
            return true;
        }
        return false;
    }

    public final void H() {
        if (this.e != null && this.K.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof c8) {
                ((c8) childAt).setMultiline(false);
            }
        }
    }

    public final y56 M() {
        y56 y56Var = new y56(this.K, this.d);
        y56Var.J = this.K.b(y56Var.I);
        return y56Var;
    }

    public final void N(y56 y56Var) {
        this.G0 = true;
        this.K.getSwipeBack().e(y56Var.J);
    }

    public final void O() {
        if (this.e != null && this.K.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof c8) {
                c8 c8Var = (c8) childAt;
                c8Var.setRightIcon(2131232412);
                c8Var.getRightIcon().setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
                c8Var.getRightIcon().setScaleX(0.85f);
                c8Var.getRightIcon().setScaleY(0.85f);
            }
        }
    }

    public final void P(Runnable runnable) {
        if (runnable != null && this.e != null && this.K.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof c8) {
                c8 c8Var = (c8) childAt;
                c8Var.setRightIcon(2131232257);
                c8Var.getRightIcon().setAlpha(0.4f);
                c8Var.setOnClickListener(new n56(this, runnable, (byte) 2));
            }
        }
    }

    public final void Q() {
        View view = this.x0;
        if (view != null) {
            if (this.y0 != null) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this.y0);
                }
            }
            xm1 xm1Var = this.z0;
            if (xm1Var != null) {
                this.x0.removeOnLayoutChangeListener(xm1Var);
            }
        }
        this.y0 = null;
        this.z0 = null;
        this.x0 = null;
    }

    public final void R() {
        View view;
        ViewGroup viewGroup;
        int i;
        int x;
        float width;
        float f;
        float height;
        int y;
        int[] iArr;
        r56 r56Var = this.m;
        if (r56Var != null && r56Var.isShowing() && (view = this.f) != null && (viewGroup = this.b) != null && this.H != null && this.K != null) {
            float[] fArr = this.o;
            D(view, viewGroup, fArr);
            float f2 = fArr[1];
            float f3 = fArr[0];
            if (this.u0) {
                viewGroup.getLocationOnScreen(new int[2]);
                f3 += iArr[0];
                f2 += iArr[1];
            }
            RectF rectF = new RectF();
            if (view instanceof x56) {
                ((x56) view).d(rectF);
            } else {
                int i2 = this.U;
                if (i2 != 0 && (i = this.V) != 0) {
                    rectF.set(0.0f, 0.0f, i2, i);
                } else {
                    rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
                }
            }
            float f4 = f3 + rectF.left;
            float f5 = f2 + rectF.top;
            if (this.j) {
                fArr[0] = 0.0f;
                f4 = 0.0f;
            }
            this.H.measure(View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredHeight(), Integer.MIN_VALUE));
            RectF rectF2 = new RectF();
            Rect padding = this.K.getPadding();
            rectF2.set(padding.left, padding.top, this.H.getMeasuredWidth() - padding.right, this.H.getMeasuredHeight() - padding.bottom);
            if (cm.R1()) {
                f5 += viewGroup.getPaddingTop();
                f4 -= viewGroup.getPaddingLeft();
            }
            byte b = this.i;
            if (b == 3) {
                x = (int) (viewGroup.getX() + f4);
            } else {
                if (b == 5) {
                    width = rectF.width() + viewGroup.getX() + f4;
                    f = rectF2.right;
                } else if (b == 1) {
                    width = (rectF.width() / 2.0f) + viewGroup.getX() + f4;
                    f = this.H.getMeasuredWidth() / 2.0f;
                } else if (rectF2.width() + f4 > viewGroup.getWidth()) {
                    width = rectF.width() + viewGroup.getX() + f4;
                    f = rectF2.right;
                } else {
                    x = (int) ((viewGroup.getX() + f4) - rectF2.left);
                }
                x = (int) (width - f);
            }
            if (this.q0) {
                height = 0.0f;
            } else {
                height = rectF.height();
            }
            if (this.o0) {
                y = (int) (viewGroup.getY() + (Math.min(f5 + height, cm.q.y) - this.H.getMeasuredHeight()));
            } else {
                if (this.l0 || f5 + height + this.H.getMeasuredHeight() + cm.M(16.0f) > cm.q.y - cm.n) {
                    f5 = (f5 - height) - this.H.getMeasuredHeight();
                    if (this.m0 && Math.max(0.0f, f5 + height) + this.H.getMeasuredHeight() > fArr[1] + rectF.top && rectF.height() == view.getHeight()) {
                        f5 = (((viewGroup.getHeight() - this.H.getMeasuredHeight()) / 2.0f) - height) - viewGroup.getY();
                    }
                }
                y = (int) (viewGroup.getY() + f5 + height);
            }
            float f6 = x + this.q;
            this.s0 = f6;
            float f7 = y + this.r;
            this.t0 = f7;
            this.m.update((int) f6, (int) f7, -1, -1);
        }
    }

    public final void S(int i) {
        View childAt;
        for (int i2 = 0; i2 < this.H.getChildCount(); i2++) {
            if (i2 == this.H.getChildCount() - 1) {
                childAt = this.K;
            } else {
                childAt = this.H.getChildAt(i2);
            }
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackgroundColor(i);
            }
        }
    }

    public final void T(jn0 jn0Var, nn0 nn0Var, boolean z) {
        View view = this.H;
        if (view instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            hn0 c = jn0Var.c(view, null, z);
            c.q(nn0Var);
            c.r(cm.M(8.0f));
            c.W.e = true;
            c.s(cm.M(12.0f));
            view.setBackground(c);
        }
    }

    public final void U(tn0 tn0Var, float f, float f2) {
        Drawable e = y40.e(this.e, 2131232597);
        ViewGroup viewGroup = this.H;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            viewGroup.setBackground(new wn0(new xn0(tn0Var, viewGroup, 5, false), this.H.getX() + this.s0 + f, this.H.getY() + this.t0 + f2, e, cm.M(12.0f)));
            return;
        }
        for (int i = 0; i < this.H.getChildCount(); i++) {
            View childAt = this.H.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackground(new wn0(new xn0(tn0Var, childAt, 5, false), this.H.getX() + this.s0 + f + childAt.getX(), this.H.getY() + this.t0 + f2 + childAt.getY(), e, cm.M(12.0f)));
            }
        }
    }

    public final void V(int i, int i2) {
        View childAt;
        this.C0 = Integer.valueOf(i);
        this.D0 = Integer.valueOf(i2);
        for (int i3 = 0; i3 < this.H.getChildCount(); i3++) {
            if (i3 == this.H.getChildCount() - 1) {
                childAt = this.K;
            } else {
                childAt = this.H.getChildAt(i3);
            }
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                for (int i4 = 0; i4 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i4++) {
                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i4);
                    if (childAt2 instanceof c8) {
                        ((c8) childAt2).d(i, i2);
                    }
                }
            } else if (childAt instanceof c8) {
                ((c8) childAt).d(i, i2);
            }
        }
    }

    public final void W(int i) {
        View childAt;
        this.B0 = Integer.valueOf(i);
        if (this.H != null) {
            for (int i2 = 0; i2 < this.H.getChildCount(); i2++) {
                if (i2 == this.H.getChildCount() - 1) {
                    childAt = this.K;
                } else {
                    childAt = this.H.getChildAt(i2);
                }
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    for (int i3 = 0; i3 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i3++) {
                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i3);
                        if (childAt2 instanceof l8) {
                            ((l8) childAt2).setColor(i);
                        }
                    }
                } else if (childAt instanceof l8) {
                    ((l8) childAt).setColor(i);
                }
            }
        }
    }

    public final void Y(int i) {
        this.i = i;
        if (i == 5 && this.L) {
            ViewGroup viewGroup = this.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).c = true;
            }
        }
    }

    public final void Z(Drawable drawable) {
        this.g = drawable;
        this.h = 0;
        if ((drawable instanceof ShapeDrawable) && Build.VERSION.SDK_INT >= 29) {
            this.h = ((ShapeDrawable) drawable).getPaint().getShadowLayerColor();
        }
    }

    public final void a(int r8, android.graphics.drawable.Drawable r9, java.lang.CharSequence r10, java.lang.String r11, int r12, int r13, java.lang.Runnable r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y56.a(int, android.graphics.drawable.Drawable, java.lang.CharSequence, java.lang.String, int, int, java.lang.Runnable):void");
    }

    public final void a0(float f) {
        r56 r56Var = this.m;
        if (r56Var != null) {
            r56Var.update((int) this.s0, (int) (this.t0 + f), -1, -1);
            hn0 hn0Var = this.v0;
            if (hn0Var != null) {
                hn0Var.i(this.s0, this.t0 + f);
                this.v0.invalidateSelf();
            }
        }
    }

    public final void b(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        int i2;
        int i3;
        if (z) {
            i2 = j6c.j7;
            i3 = i2;
        } else {
            i2 = j6c.z8;
            i3 = j6c.y8;
        }
        a(i, null, charSequence, null, i2, i3, runnable);
    }

    public final void b0() {
        int i;
        View childAt;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        boolean z2;
        if (this.H != null) {
            int i6 = this.C;
            if (i6 > 0) {
                i = Math.round(i6 / cm.p);
            } else {
                i = 12;
            }
            for (int i7 = 0; i7 < this.H.getChildCount(); i7++) {
                if (i7 == this.H.getChildCount() - 1) {
                    childAt = this.K;
                } else {
                    childAt = this.H.getChildAt(i7);
                }
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    y6c y6cVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
                    if (actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
                        View childAt2 = y6cVar.getChildAt(0);
                        View childAt3 = y6cVar.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                        boolean z3 = childAt2 instanceof c8;
                        f6c f6cVar = this.d;
                        if (z3) {
                            c8 c8Var = (c8) childAt2;
                            if (childAt2 == childAt3) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c8Var.n(i, true, z2);
                        } else if (!(childAt2 instanceof uh7) && !(childAt2 instanceof FrameLayout)) {
                            if (childAt2 != null && (childAt2.getBackground() instanceof RippleDrawable)) {
                                int i8 = j6c.C5;
                                int u0 = j6c.u0(i8, f6cVar);
                                if (childAt2 == childAt3) {
                                    i3 = i;
                                } else {
                                    i3 = 0;
                                }
                                w2a V = j6c.V(u0, i, i3);
                                i7c M = m7c.M(i8);
                                childAt2.setBackground(V);
                                m7c.j(childAt2, V, null, M, f6cVar);
                            }
                        } else {
                            int i9 = j6c.C5;
                            int u02 = j6c.u0(i9, f6cVar);
                            if (childAt2 == childAt3) {
                                i2 = i;
                            } else {
                                i2 = 0;
                            }
                            m7c.R(childAt2, j6c.V(u02, i, i2), null, m7c.M(i9), f6cVar);
                        }
                        if (childAt3 instanceof c8) {
                            c8 c8Var2 = (c8) childAt3;
                            if (childAt3 == childAt2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c8Var2.n(i, z, true);
                        } else if (!(childAt3 instanceof uh7) && !(childAt3 instanceof FrameLayout)) {
                            if (childAt3 != null && (childAt3.getBackground() instanceof RippleDrawable)) {
                                int i10 = j6c.C5;
                                int u03 = j6c.u0(i10, f6cVar);
                                if (childAt2 == childAt3) {
                                    i5 = i;
                                } else {
                                    i5 = 0;
                                }
                                w2a V2 = j6c.V(u03, i5, i);
                                i7c M2 = m7c.M(i10);
                                childAt3.setBackground(V2);
                                m7c.j(childAt3, V2, null, M2, f6cVar);
                            }
                        } else {
                            int i11 = j6c.C5;
                            int u04 = j6c.u0(i11, f6cVar);
                            if (childAt2 == childAt3) {
                                i4 = i;
                            } else {
                                i4 = 0;
                            }
                            m7c.R(childAt3, j6c.V(u04, i4, i), null, m7c.M(i11), f6cVar);
                        }
                    }
                }
            }
        }
    }

    public final void c(defpackage.c8 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y56.c(c8):void");
    }

    public final void c0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y56.c0():void");
    }

    public final void d(int r19, boolean r20, java.lang.Runnable r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y56.d(int, boolean, java.lang.Runnable):void");
    }

    public final void d0(float f, float f2) {
        this.q += f;
        this.r += f2;
    }

    public final void e0(int i, int i2) {
        View x = x(this.H, i, i2);
        View view = this.I0;
        if (x != view) {
            if (view != null) {
                view.setPressed(false);
            }
            this.I0 = x;
            if (x != null) {
                x.setPressed(true);
            }
        }
        View view2 = this.I0;
        if (view2 != null) {
            int[] iArr = this.J0;
            view2.getLocationOnScreen(iArr);
            this.I0.drawableHotspotChanged(i - iArr[0], i2 - iArr[1]);
        }
    }

    public final void f(org.telegram.tgnet.TLObject r18, boolean r19, java.lang.Runnable r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y56.f(org.telegram.tgnet.TLObject, boolean, java.lang.Runnable):void");
    }

    public final defpackage.c8 g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y56.g():c8");
    }

    public final void h(Runnable runnable, String str, boolean z) {
        i(z, 0, null, str, runnable);
    }

    public final void i(boolean r9, int r10, defpackage.rw9 r11, java.lang.String r12, java.lang.Runnable r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y56.i(boolean, int, rw9, java.lang.String, java.lang.Runnable):void");
    }

    public final void j(int i, long j, Runnable runnable) {
        boolean z;
        int i2;
        TLObject b2 = ep7.s1(i).b2(j);
        boolean z2 = b2 instanceof TLRPC.User;
        if ((b2 instanceof TLRPC.Chat) && dg2.V((TLRPC.Chat) b2)) {
            z = true;
        } else {
            z = false;
        }
        if (z2) {
            i2 = 2131743065;
        } else if (z) {
            i2 = 2131743079;
        } else {
            i2 = 2131743072;
        }
        n(b2, on6.M0(i2, null), runnable);
    }

    public final void k() {
        l8 l8Var = new l8(this.e, this.d);
        l8Var.setTag(2131296439, 1);
        Integer num = this.B0;
        if (num != null) {
            l8Var.setColor(num.intValue());
        }
        r(l8Var, zdf.o(-1, 8));
    }

    public final void l(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        if (!z) {
            return;
        }
        a(i, null, charSequence, null, j6c.z8, j6c.y8, runnable);
    }

    public final void m(int i, Runnable runnable, String str, boolean z, boolean z2) {
        if (!z) {
            return;
        }
        b(i, str, runnable, z2);
    }

    public final void n(TLObject tLObject, String str, Runnable runnable) {
        Context context = this.e;
        FrameLayout frameLayout = new FrameLayout(context);
        int i = j6c.c6;
        f6c f6cVar = this.d;
        w2a V = j6c.V(j6c.u0(i, f6cVar), 0, 12);
        i7c M = m7c.M(i);
        frameLayout.setBackground(V);
        m7c.j(frameLayout, V, null, M, f6cVar);
        xf0 xf0Var = new xf0(context);
        xf0Var.setRoundRadius(cm.M(17.0f));
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.k(tLObject);
        xf0Var.g(tLObject, ld0Var);
        frameLayout.addView(xf0Var, zdf.d(34, 34.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        m7c.X(textView, j6c.d5, f6cVar);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        if (tLObject instanceof TLRPC.User) {
            textView.setText(muc.r((TLRPC.User) tLObject));
        } else if (tLObject instanceof TLRPC.Chat) {
            textView.setText(((TLRPC.Chat) tLObject).title);
        }
        TextView l = wz8.l(frameLayout, textView, zdf.d(-2, -2.0f, 55, 59.0f, 6.0f, 16.0f, 0.0f), context);
        m7c.X(l, j6c.k5, f6cVar);
        l.setTextSize(1, 13.0f);
        l.setText(cm.H2(str, false, cm.M(1.0f), cm.M(0.66f)));
        frameLayout.addView(l, zdf.d(-2, -2.0f, 55, 59.0f, 27.0f, 16.0f, 0.0f));
        frameLayout.setOnClickListener(new n56(this, runnable, (byte) 1));
        r(frameLayout, zdf.o(-1, 52));
    }

    public final void o(boolean z) {
        int i;
        int i2;
        int i3;
        float f;
        boolean z2 = this.H instanceof LinearLayout;
        Context context = this.e;
        if (!z2) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.H = linearLayout;
            linearLayout.setOrientation(z ? 1 : 0);
            ViewGroup viewGroup = this.H;
            View view = this.K;
            int i4 = this.p0;
            if (i4 > 0) {
                f = i4 / cm.p;
            } else {
                f = -2.0f;
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(zdf.z(-1.0f), zdf.z(f));
            layoutParams.gravity = 48;
            viewGroup.addView(view, layoutParams);
        }
        if (!z) {
            i = 4;
        } else {
            i = 0;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232597, i, this.d, context);
        this.K = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new m56(this, (byte) 1));
        ViewGroup viewGroup2 = this.H;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K;
        if (!z) {
            i3 = -8;
            i2 = 0;
        } else {
            i2 = -8;
            i3 = 0;
        }
        viewGroup2.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, zdf.t(-1, -2, 48, i3, i2, 0, 0));
    }

    public final void p(int i, int i2, CharSequence charSequence) {
        ac acVar = new ac(this.e, (byte) 22);
        acVar.setTextSize(1, i);
        m7c.X(acVar, j6c.d5, this.d);
        acVar.setPadding(cm.M(13.0f), cm.M(8.0f), cm.M(13.0f), cm.M(8.0f));
        acVar.setText(m14.m(charSequence, acVar.getPaint().getFontMetricsInt(), false, null, 0));
        acVar.setTag(2131296439, 1);
        acVar.setTypeface(null);
        v18.i(acVar);
        if (i2 > 0) {
            acVar.setMaxWidth(i2);
        }
        r(acVar, zdf.o(-1, -2));
    }

    public final void q(View view) {
        if (view == null) {
            return;
        }
        view.setTag(2131296439, 1);
        r(view, zdf.o(-1, -2));
    }

    public final void r(View view, LinearLayout.LayoutParams layoutParams) {
        if (view == null) {
            return;
        }
        LinearLayout linearLayout = this.I;
        if (linearLayout != null) {
            linearLayout.addView(view, layoutParams);
        } else {
            this.K.a(view, layoutParams);
        }
    }

    public final void s() {
        this.G0 = true;
        this.K.getSwipeBack().b(true);
    }

    public final void u() {
        if (this.e != null && this.K.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof c8) {
                bn textView = ((c8) childAt).getTextView();
                textView.setMaxWidth(textView.getPaddingRight() + textView.getPaddingLeft() + pr5.a(textView.getText(), textView.getPaint()));
            }
        }
    }

    public final void v() {
        if (this.G0) {
            this.G0 = false;
            return;
        }
        r56 r56Var = this.m;
        if (r56Var != null) {
            r56Var.dismiss();
            return;
        }
        Runnable runnable = this.p;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void w(ViewGroup viewGroup) {
        boolean z;
        u56 u56Var = this.E;
        if (u56Var == null) {
            return;
        }
        this.E = null;
        if (this.B && this.S) {
            z = true;
        } else {
            z = false;
        }
        u56Var.a = z;
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(u56Var.y, 0.0f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new kg4(u56Var, (byte) 25));
        this.F0.addListener(new k8(this, u56Var, viewGroup, (byte) 8));
        if (u56Var.a) {
            this.F0.setDuration(220L);
            this.F0.setInterpolator(i83.g);
        } else {
            boolean z2 = this.S;
            if (z2 && this.y) {
                this.F0.setDuration(250L);
                this.F0.setInterpolator(i83.g);
            } else {
                ValueAnimator valueAnimator2 = this.F0;
                if (z2) {
                    valueAnimator2.setDuration(380L);
                    this.F0.setInterpolator(i83.h);
                } else {
                    valueAnimator2.setDuration(150L);
                }
            }
        }
        this.F0.start();
    }

    public final void y(float f) {
        r56 r56Var;
        View contentView;
        if (this.y && this.S && (r56Var = this.m) != null && (contentView = r56Var.getContentView()) != null) {
            float f2 = 0.0f;
            float j = xv2.j(f, 0.35f, 0.45f, 1.0f, 0.0f);
            contentView.setPivotX(0.0f);
            if (this.A) {
                f2 = contentView.getHeight();
            }
            contentView.setPivotY(f2);
            contentView.setAlpha(j);
            float U1 = cm.U1(0.94f, 1.0f, j);
            contentView.setScaleX(U1);
            contentView.setScaleY(U1);
        }
    }

    public final View z(int i) {
        View childAt;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null || this.H != null) {
            if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.H) {
                return actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i);
            }
            for (int i2 = 0; i2 < this.H.getChildCount() - 1; i2++) {
                if (i2 == this.H.getChildCount() - 1) {
                    childAt = this.K;
                } else {
                    childAt = this.H.getChildAt(i2);
                }
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout2.P.getChildAt(i);
                    if (childAt2 != null) {
                        return childAt2;
                    }
                    i -= actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount();
                }
            }
            return null;
        }
        return null;
    }

    public y56(ViewGroup viewGroup, f6c f6cVar, View view, boolean z, boolean z2, boolean z3) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.D = -1.0f;
        this.G = new Rect();
        this.Q = true;
        this.R = -4;
        this.b0 = 1.0f;
        this.A0 = new int[2];
        this.J0 = new int[2];
        this.L0 = new RectF();
        if (viewGroup == null || viewGroup.getContext() == null) {
            return;
        }
        this.a = viewGroup;
        this.d = j6c.a1(f6cVar);
        this.e = viewGroup.getContext();
        this.f = view;
        this.s = ((double) cm.B(j6c.u0(j6c.X5, f6cVar))) > 0.705d ? (short) 102 : (short) 51;
        this.L = z;
        this.M = z2;
        this.N = z3;
        E();
    }

    public y56(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, f6c f6cVar) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.D = -1.0f;
        this.G = new Rect();
        this.Q = true;
        this.R = -4;
        this.b0 = 1.0f;
        this.A0 = new int[2];
        this.J0 = new int[2];
        this.L0 = new RectF();
        Context context = actionBarPopupWindow$ActionBarPopupWindowLayout.getContext();
        this.e = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setOrientation(1);
        this.d = j6c.a1(f6cVar);
    }
}
