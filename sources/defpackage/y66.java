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
public final class y66 {
    public boolean A;
    public final int[] A0;
    public boolean B;
    public Integer B0;
    public int C;
    public Integer C0;
    public float D;
    public Integer D0;
    public u66 E;
    public Integer E0;
    public gc F;
    public ValueAnimator F0;
    public final Rect G;
    public w4b G0;
    public ViewGroup H;
    public a5b H0;
    public final LinearLayout I;
    public boolean I0;
    public int J;
    public boolean J0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout K;
    public c7 K0;
    public final boolean L;
    public View L0;
    public final boolean M;
    public final int[] M0;
    public final boolean N;
    public eo0 N0;
    public boolean O;
    public final RectF O0;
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
    public final krd d;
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
    public r66 m;
    public boolean m0;
    public ab5 n;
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
    public eo0 v0;
    public boolean w;
    public boolean w0;
    public wn0 x;
    public View x0;
    public boolean y;
    public pe y0;
    public boolean z;
    public pn1 z0;

    public y66(e eVar, View view, boolean z) {
        short s;
        yw5 parentLayout;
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
        this.M0 = new int[2];
        this.O0 = new RectF();
        if (eVar.getContext() != null) {
            wn0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
            if ((((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).M0) || (((eVar instanceof zp3) && ((zp3) eVar).a0) || (((eVar instanceof ContactsActivity) && ((ContactsActivity) eVar).K) || ((eVar instanceof jua) && ((jua) eVar).R)))) && (parentLayout = eVar.getParentLayout()) != null) {
                e safeLastFragment = parentLayout.getSafeLastFragment();
                if (safeLastFragment instanceof lw6) {
                    eVar = safeLastFragment;
                }
            }
            this.c = eVar;
            krd resourceProvider = eVar.getResourceProvider();
            this.d = resourceProvider;
            this.e = eVar.getContext();
            this.f = view;
            if (an.B(ord.u0(ord.X5, resourceProvider)) > 0.705d) {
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

    public static y66 I(ViewGroup viewGroup, krd krdVar, View view) {
        return new y66(viewGroup, krdVar, view, false, false, false);
    }

    public static y66 J(ViewGroup viewGroup, krd krdVar, View view, boolean z) {
        return new y66(viewGroup, krdVar, view, z, false, false);
    }

    public static y66 K(e eVar, View view) {
        return new y66(eVar, view, false);
    }

    public static y66 L(e eVar, View view) {
        return new y66(eVar, view, true);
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

    public static void e(y66 y66Var, bpb bpbVar, final HashSet hashSet, boolean z, Runnable runnable, final qhe qheVar) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        Context context = y66Var.e;
        zo3 zo3Var = new zo3(context, (byte) 3);
        LinearLayout linearLayout = new LinearLayout(context);
        zo3Var.addView(linearLayout);
        linearLayout.setOrientation(1);
        y66Var.r(zo3Var, tzg.o(-1, -2));
        float f = 0.12f;
        float f2 = 18.0f;
        if (z && runnable != null) {
            c8 c8Var = new c8(2, y66Var.d, y66Var.e, false, false);
            c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
            int i = ord.y8;
            c8Var.c(i, ord.z8);
            c8Var.i(0.12f, i);
            c8Var.k(qo6.M0(2131744238, null), 2131231778, null);
            c8Var.setOnClickListener(new jr3(runnable, (byte) 5));
            linearLayout.addView(c8Var, tzg.o(-1, -2));
        }
        ArrayList arrayList2 = bpbVar.h;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            final gpb gpbVar = (gpb) obj;
            final int i3 = gpbVar.a;
            final boolean contains = hashSet.contains(Integer.valueOf(i3));
            float f3 = f2;
            c8 c8Var2 = new c8(2, y66Var.d, y66Var.e, false, false);
            c8Var2.setChecked(contains);
            c8Var2.setPadding(an.M(f3), 0, an.M(f3), 0);
            int i4 = ord.y8;
            c8Var2.c(i4, ord.z8);
            c8Var2.i(f, i4);
            TLRPC.Photo photo = gpbVar.c;
            if (photo != null && (arrayList = photo.sizes) != null) {
                c8Var2.l(gpbVar.b, oz5.f(hk4.y(gpbVar.c.sizes, an.M(24.0f), false, hk4.y(arrayList, 50, false, null, false), true), gpbVar.c), "50_50", null, null);
            } else {
                c8Var2.k(gpbVar.b, 2131232171, null);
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
                    qheVar.a(gpbVar);
                }
            });
            linearLayout.addView(c8Var2, tzg.o(-1, -2));
            f2 = f3;
            f = 0.12f;
        }
    }

    public static void t(View view, ArrayList arrayList, ArrayList arrayList2) {
        if (view.getVisibility() == 0) {
            if (view instanceof v66) {
                arrayList.add(view);
            }
            if (view instanceof w66) {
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
        q66 q66Var = new q66(this, this.e, this.d, i3 | i2);
        this.K = q66Var;
        q66Var.setDispatchKeyEventListener(new m66(this, (byte) 0));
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
        this.y0 = new pe(this, (byte) 2);
        this.x0.getViewTreeObserver().addOnScrollChangedListener(this.y0);
        pn1 pn1Var = new pn1(this, (byte) 6);
        this.z0 = pn1Var;
        this.x0.addOnLayoutChangeListener(pn1Var);
    }

    public final boolean G() {
        r66 r66Var = this.m;
        if ((r66Var != null && r66Var.isShowing()) || this.I0) {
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

    public final y66 M() {
        y66 y66Var = new y66(this.K, this.d);
        y66Var.J = this.K.b(y66Var.I);
        return y66Var;
    }

    public final void N(y66 y66Var) {
        this.J0 = true;
        this.K.getSwipeBack().e(y66Var.J);
    }

    public final void O() {
        if (this.e != null && this.K.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof c8) {
                c8 c8Var = (c8) childAt;
                c8Var.setRightIcon(2131232413);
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
                c8Var.setRightIcon(2131232258);
                c8Var.getRightIcon().setAlpha(0.4f);
                c8Var.setOnClickListener(new n66(this, runnable, (byte) 2));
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
            pn1 pn1Var = this.z0;
            if (pn1Var != null) {
                this.x0.removeOnLayoutChangeListener(pn1Var);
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
        r66 r66Var = this.m;
        if (r66Var != null && r66Var.isShowing() && (view = this.f) != null && (viewGroup = this.b) != null && this.H != null && this.K != null) {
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
            if (view instanceof x66) {
                ((x66) view).d(rectF);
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
            if (an.S1()) {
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
                y = (int) (viewGroup.getY() + (Math.min(f5 + height, an.q.y) - this.H.getMeasuredHeight()));
            } else {
                if (this.l0 || f5 + height + this.H.getMeasuredHeight() + an.M(16.0f) > an.q.y - an.n) {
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

    public final void T(go0 go0Var, jo0 jo0Var, boolean z) {
        View view = this.H;
        if (view instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            eo0 c = go0Var.c(view, null, z);
            c.q(jo0Var);
            c.r(an.M(8.0f));
            c.V.e = true;
            c.s(an.M(12.0f));
            view.setBackground(c);
        }
    }

    public final void U(po0 po0Var, float f, float f2) {
        Drawable e = w50.e(this.e, 2131232598);
        ViewGroup viewGroup = this.H;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            viewGroup.setBackground(new so0(new to0(po0Var, viewGroup, 5, false), this.H.getX() + this.s0 + f, this.H.getY() + this.t0 + f2, e, an.M(12.0f)));
            return;
        }
        for (int i = 0; i < this.H.getChildCount(); i++) {
            View childAt = this.H.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackground(new so0(new to0(po0Var, childAt, 5, false), this.H.getX() + this.s0 + f + childAt.getX(), this.H.getY() + this.t0 + f2 + childAt.getY(), e, an.M(12.0f)));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y66.a(int, android.graphics.drawable.Drawable, java.lang.CharSequence, java.lang.String, int, int, java.lang.Runnable):void");
    }

    public final void a0(float f) {
        r66 r66Var = this.m;
        if (r66Var != null) {
            r66Var.update((int) this.s0, (int) (this.t0 + f), -1, -1);
            eo0 eo0Var = this.v0;
            if (eo0Var != null) {
                eo0Var.i(this.s0, this.t0 + f);
                this.v0.invalidateSelf();
            }
        }
    }

    public final void b(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        int i2;
        int i3;
        if (z) {
            i2 = ord.j7;
            i3 = i2;
        } else {
            i2 = ord.z8;
            i3 = ord.y8;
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
                i = Math.round(i6 / an.p);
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
                    csd csdVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
                    if (actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
                        View childAt2 = csdVar.getChildAt(0);
                        View childAt3 = csdVar.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                        boolean z3 = childAt2 instanceof c8;
                        krd krdVar = this.d;
                        if (z3) {
                            c8 c8Var = (c8) childAt2;
                            if (childAt2 == childAt3) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c8Var.n(i, true, z2);
                        } else if (!(childAt2 instanceof wi7) && !(childAt2 instanceof FrameLayout)) {
                            if (childAt2 != null && (childAt2.getBackground() instanceof RippleDrawable)) {
                                int i8 = ord.C5;
                                int u0 = ord.u0(i8, krdVar);
                                if (childAt2 == childAt3) {
                                    i3 = i;
                                } else {
                                    i3 = 0;
                                }
                                e4a W = ord.W(u0, i, i3);
                                msd M = qsd.M(i8);
                                childAt2.setBackground(W);
                                qsd.j(childAt2, W, null, M, krdVar);
                            }
                        } else {
                            int i9 = ord.C5;
                            int u02 = ord.u0(i9, krdVar);
                            if (childAt2 == childAt3) {
                                i2 = i;
                            } else {
                                i2 = 0;
                            }
                            qsd.R(childAt2, ord.W(u02, i, i2), null, qsd.M(i9), krdVar);
                        }
                        if (childAt3 instanceof c8) {
                            c8 c8Var2 = (c8) childAt3;
                            if (childAt3 == childAt2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c8Var2.n(i, z, true);
                        } else if (!(childAt3 instanceof wi7) && !(childAt3 instanceof FrameLayout)) {
                            if (childAt3 != null && (childAt3.getBackground() instanceof RippleDrawable)) {
                                int i10 = ord.C5;
                                int u03 = ord.u0(i10, krdVar);
                                if (childAt2 == childAt3) {
                                    i5 = i;
                                } else {
                                    i5 = 0;
                                }
                                e4a W2 = ord.W(u03, i5, i);
                                msd M2 = qsd.M(i10);
                                childAt3.setBackground(W2);
                                qsd.j(childAt3, W2, null, M2, krdVar);
                            }
                        } else {
                            int i11 = ord.C5;
                            int u04 = ord.u0(i11, krdVar);
                            if (childAt2 == childAt3) {
                                i4 = i;
                            } else {
                                i4 = 0;
                            }
                            qsd.R(childAt3, ord.W(u04, i4, i), null, qsd.M(i11), krdVar);
                        }
                    }
                }
            }
        }
    }

    public final void c(defpackage.c8 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y66.c(c8):void");
    }

    public final void c0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y66.c0():void");
    }

    public final void d(int r19, boolean r20, java.lang.Runnable r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y66.d(int, boolean, java.lang.Runnable):void");
    }

    public final void d0(float f, float f2) {
        this.q += f;
        this.r += f2;
    }

    public final void e0(int i, int i2) {
        View x = x(this.H, i, i2);
        View view = this.L0;
        if (x != view) {
            if (view != null) {
                view.setPressed(false);
            }
            this.L0 = x;
            if (x != null) {
                x.setPressed(true);
            }
        }
        View view2 = this.L0;
        if (view2 != null) {
            int[] iArr = this.M0;
            view2.getLocationOnScreen(iArr);
            this.L0.drawableHotspotChanged(i - iArr[0], i2 - iArr[1]);
        }
    }

    public final void f(org.telegram.tgnet.TLObject r18, boolean r19, java.lang.Runnable r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y66.f(org.telegram.tgnet.TLObject, boolean, java.lang.Runnable):void");
    }

    public final defpackage.c8 g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y66.g():c8");
    }

    public final void h(Runnable runnable, String str, boolean z) {
        i(z, 0, null, str, runnable);
    }

    public final void i(boolean r9, int r10, defpackage.cy9 r11, java.lang.String r12, java.lang.Runnable r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y66.i(boolean, int, cy9, java.lang.String, java.lang.Runnable):void");
    }

    public final void j(int i, long j, Runnable runnable) {
        boolean z;
        int i2;
        TLObject f2 = kq7.w1(i).f2(j);
        boolean z2 = f2 instanceof TLRPC.User;
        if ((f2 instanceof TLRPC.Chat) && yg2.V((TLRPC.Chat) f2)) {
            z = true;
        } else {
            z = false;
        }
        if (z2) {
            i2 = 2131742992;
        } else if (z) {
            i2 = 2131743006;
        } else {
            i2 = 2131742999;
        }
        n(f2, qo6.M0(i2, null), runnable);
    }

    public final void k() {
        l8 l8Var = new l8(this.e, this.d);
        l8Var.setTag(2131296439, 1);
        Integer num = this.B0;
        if (num != null) {
            l8Var.setColor(num.intValue());
        }
        r(l8Var, tzg.o(-1, 8));
    }

    public final void l(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        if (!z) {
            return;
        }
        a(i, null, charSequence, null, ord.z8, ord.y8, runnable);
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
        int i = ord.c6;
        krd krdVar = this.d;
        e4a W = ord.W(ord.u0(i, krdVar), 0, 12);
        msd M = qsd.M(i);
        frameLayout.setBackground(W);
        qsd.j(frameLayout, W, null, M, krdVar);
        vg0 vg0Var = new vg0(context);
        vg0Var.setRoundRadius(an.M(17.0f));
        je0 je0Var = new je0((krd) null);
        je0Var.k(tLObject);
        vg0Var.g(tLObject, je0Var);
        frameLayout.addView(vg0Var, tzg.d(34, 34.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        qsd.X(textView, ord.d5, krdVar);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        if (tLObject instanceof TLRPC.User) {
            textView.setText(zfe.r((TLRPC.User) tLObject));
        } else if (tLObject instanceof TLRPC.Chat) {
            textView.setText(((TLRPC.Chat) tLObject).title);
        }
        TextView m = g19.m(frameLayout, textView, tzg.d(-2, -2.0f, 55, 59.0f, 6.0f, 16.0f, 0.0f), context);
        qsd.X(m, ord.k5, krdVar);
        m.setTextSize(1, 13.0f);
        m.setText(an.J2(str, false, an.M(1.0f), an.M(0.66f)));
        frameLayout.addView(m, tzg.d(-2, -2.0f, 55, 59.0f, 27.0f, 16.0f, 0.0f));
        frameLayout.setOnClickListener(new n66(this, runnable, (byte) 1));
        r(frameLayout, tzg.o(-1, 52));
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
                f = i4 / an.p;
            } else {
                f = -2.0f;
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(tzg.z(-1.0f), tzg.z(f));
            layoutParams.gravity = 48;
            viewGroup.addView(view, layoutParams);
        }
        if (!z) {
            i = 4;
        } else {
            i = 0;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, i, this.d, context);
        this.K = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new m66(this, (byte) 1));
        ViewGroup viewGroup2 = this.H;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K;
        if (!z) {
            i3 = -8;
            i2 = 0;
        } else {
            i2 = -8;
            i3 = 0;
        }
        viewGroup2.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, tzg.t(-1, -2, 48, i3, i2, 0, 0));
    }

    public final void p(int i, int i2, CharSequence charSequence) {
        ac acVar = new ac(this.e, (byte) 22);
        acVar.setTextSize(1, i);
        qsd.X(acVar, ord.d5, this.d);
        acVar.setPadding(an.M(13.0f), an.M(8.0f), an.M(13.0f), an.M(8.0f));
        acVar.setText(p24.m(charSequence, acVar.getPaint().getFontMetricsInt(), false, null, 0));
        acVar.setTag(2131296439, 1);
        acVar.setTypeface(null);
        e38.i(acVar);
        if (i2 > 0) {
            acVar.setMaxWidth(i2);
        }
        r(acVar, tzg.o(-1, -2));
    }

    public final void q(View view) {
        if (view == null) {
            return;
        }
        view.setTag(2131296439, 1);
        r(view, tzg.o(-1, -2));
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
        this.J0 = true;
        this.K.getSwipeBack().b(true);
    }

    public final void u() {
        if (this.e != null && this.K.getItemsCount() > 0) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
            if (childAt instanceof c8) {
                zn textView = ((c8) childAt).getTextView();
                textView.setMaxWidth(textView.getPaddingRight() + textView.getPaddingLeft() + ns5.a(textView.getText(), textView.getPaint()));
            }
        }
    }

    public final void v() {
        w4b w4bVar;
        if (this.J0) {
            this.J0 = false;
        } else if (this.I0 && (w4bVar = this.G0) != null) {
            w4bVar.a(true);
        } else {
            r66 r66Var = this.m;
            if (r66Var != null) {
                r66Var.dismiss();
                return;
            }
            Runnable runnable = this.p;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void w(ViewGroup viewGroup) {
        boolean z;
        u66 u66Var = this.E;
        if (u66Var == null) {
            return;
        }
        this.E = null;
        if (this.B && this.S) {
            z = true;
        } else {
            z = false;
        }
        u66Var.a = z;
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(u66Var.y, 0.0f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new gh4(u66Var, (byte) 27));
        this.F0.addListener(new k8(this, u66Var, viewGroup, (byte) 8));
        if (u66Var.a) {
            this.F0.setDuration(220L);
            this.F0.setInterpolator(d93.g);
        } else {
            boolean z2 = this.S;
            if (z2 && this.y) {
                this.F0.setDuration(250L);
                this.F0.setInterpolator(d93.g);
            } else {
                ValueAnimator valueAnimator2 = this.F0;
                if (z2) {
                    valueAnimator2.setDuration(380L);
                    this.F0.setInterpolator(d93.h);
                } else {
                    valueAnimator2.setDuration(150L);
                }
            }
        }
        this.F0.start();
    }

    public final void y(float f) {
        r66 r66Var;
        View contentView;
        if (this.y && this.S && (r66Var = this.m) != null && (contentView = r66Var.getContentView()) != null) {
            float f2 = 0.0f;
            float j = sw2.j(f, 0.35f, 0.45f, 1.0f, 0.0f);
            contentView.setPivotX(0.0f);
            if (this.A) {
                f2 = contentView.getHeight();
            }
            contentView.setPivotY(f2);
            contentView.setAlpha(j);
            float V1 = an.V1(0.94f, 1.0f, j);
            contentView.setScaleX(V1);
            contentView.setScaleY(V1);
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

    public y66(ViewGroup viewGroup, krd krdVar, View view, boolean z, boolean z2, boolean z3) {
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
        this.M0 = new int[2];
        this.O0 = new RectF();
        if (viewGroup == null || viewGroup.getContext() == null) {
            return;
        }
        this.a = viewGroup;
        this.d = krdVar;
        this.e = viewGroup.getContext();
        this.f = view;
        this.s = ((double) an.B(ord.u0(ord.X5, krdVar))) > 0.705d ? (short) 102 : (short) 51;
        this.L = z;
        this.M = z2;
        this.N = z3;
        E();
    }

    public y66(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, krd krdVar) {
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
        this.M0 = new int[2];
        this.O0 = new RectF();
        Context context = actionBarPopupWindow$ActionBarPopupWindowLayout.getContext();
        this.e = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setOrientation(1);
        this.d = krdVar;
    }
}
