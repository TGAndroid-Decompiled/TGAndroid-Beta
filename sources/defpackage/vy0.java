package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class vy0 extends Dialog implements ih0 {
    public static final int g1 = 0;
    public ValueAnimator A0;
    public float B0;
    public boolean C0;
    public float D0;
    public FrameLayout E;
    public int E0;
    public boolean F;
    public int F0;
    public p1 G;
    public DialogInterface.OnDismissListener G0;
    public int H;
    public iwb H0;
    public boolean I;
    public boolean I0;
    public final boolean J;
    public boolean J0;
    public DialogInterface.OnClickListener K;
    public final po K0;
    public CharSequence[] L;
    public byte L0;
    public int[] M;
    public boolean M0;
    public ViewGroup N;
    public ValueAnimator N0;
    public CharSequence O;
    public boolean O0;
    public boolean P;
    public boolean P0;
    public boolean Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public int S;
    public byte S0;
    public int T;
    public boolean T0;
    public boolean U;
    public boolean U0;
    public boolean V;
    public final y35 V0;
    public byte W;
    public gua W0;
    public Integer X;
    public nh0 X0;
    public final sc Y;
    public z17 Y0;
    public boolean Z;
    public int Z0;
    public int a;
    public int a0;
    public int a1;
    public ViewGroup b;
    public boolean b0;
    public int b1;
    public final my0 c;
    public boolean c0;
    public PorterDuffColorFilter c1;
    public boolean d;
    public boolean d0;
    public int d1;
    public int e;
    public boolean e0;
    public long e1;
    public WindowInsets f;
    public int f0;
    public e f1;
    public boolean g0;
    public boolean h;
    public final int h0;
    public final short i0;
    public final t63 j0;
    public ny0 k0;
    public boolean l0;
    public final byte m0;
    public boolean n;
    public boolean n0;
    public byte o0;
    public boolean p0;
    public Drawable q0;
    public boolean r;
    public int r0;
    public boolean s;
    public int s0;
    public boolean t0;
    public boolean u0;
    public final ArrayList v0;
    public boolean w;
    public final iy0 w0;
    public boolean x;
    public qy0 x0;
    public boolean y;
    public AnimatorSet y0;
    public byte z0;

    public vy0(int i, iwb iwbVar, Context context, boolean z) {
        super(context, 2131755352);
        this.a = njc.t0;
        this.J = true;
        sc scVar = new sc();
        this.Y = scVar;
        this.Z = true;
        int i2 = nwb.h5;
        this.a0 = i2;
        this.b0 = true;
        this.c0 = true;
        this.f0 = bm.m;
        this.i0 = (short) 400;
        this.j0 = t63.h;
        this.m0 = (byte) 16;
        this.n0 = true;
        this.o0 = (byte) 51;
        this.p0 = true;
        this.t0 = true;
        this.u0 = true;
        this.v0 = new ArrayList();
        this.w0 = new iy0(this, (byte) 1);
        this.B0 = 0.0f;
        this.E0 = nwb.a7;
        this.J0 = true;
        this.K0 = new po((int[]) null);
        this.R0 = true;
        this.S0 = (byte) 51;
        this.V0 = new y35();
        this.Z0 = -1;
        this.b1 = i2;
        this.e1 = -1L;
        this.H0 = nwb.b1(iwbVar);
        if (i == 3) {
            bm.T(getWindow());
            this.h = false;
            this.n = false;
            this.r = false;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            getWindow().addFlags(-2147483392);
            if (i != 1) {
                this.m0 = (byte) 48;
            }
        } else {
            getWindow().addFlags(-2147417856);
        }
        this.h0 = ViewConfiguration.get(context).getScaledTouchSlop();
        Rect rect = new Rect();
        DrawableWrapper drawableWrapper = new DrawableWrapper(k10.e(context, 2131232755));
        this.q0 = drawableWrapper;
        int w0 = nwb.w0(i2, this.H0);
        this.a1 = w0;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
        this.c1 = porterDuffColorFilter;
        drawableWrapper.setColorFilter(porterDuffColorFilter);
        this.q0.getPadding(rect);
        this.s0 = rect.left;
        this.r0 = rect.top;
        my0 my0Var = new my0(this, getContext());
        this.c = my0Var;
        my0Var.setClipChildren(false);
        my0Var.setClipToPadding(false);
        my0Var.setBackground(scVar);
        this.l0 = z;
        if (i == 1) {
            my0Var.setFitsSystemWindows(true);
            my0Var.setOnApplyWindowInsetsListener(new mx0(this, (byte) 1));
        }
        if (i3 >= 30) {
            my0Var.setSystemUiVisibility(1792);
        } else {
            my0Var.setSystemUiVisibility(1280);
        }
        scVar.setAlpha(0);
        if (i == 3) {
            bo0 bo0Var = new bo0(this);
            WeakHashMap weakHashMap = aqc.a;
            spc.i(my0Var, bo0Var);
        }
    }

    public boolean A() {
        return this.b0;
    }

    public boolean B() {
        return this.c0;
    }

    public boolean E(MotionEvent motionEvent) {
        return false;
    }

    public void F() {
        e eVar = this.f1;
        if (eVar != null) {
            eVar.removeSheet(this);
            bm.E2(this.c);
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            mf4.g(e, false);
        }
    }

    public final void G() {
        I(nwb.a7);
    }

    public final void H(int i) {
        this.h = !this.w;
        this.r = true;
        this.s = true;
        this.E0 = -1;
        this.Z0 = -1;
        this.F0 = i;
        t0(i);
    }

    public final void I(int i) {
        H(nwb.w0(i, this.H0));
        this.Z0 = i;
    }

    public final int J() {
        WindowInsets windowInsets;
        int i;
        int i2;
        int i3;
        if (this.g0 && (windowInsets = this.f) != null) {
            Insets systemGestureInsets = windowInsets.getSystemGestureInsets();
            if (!this.d && this.h && systemGestureInsets != null) {
                i = systemGestureInsets.left;
                if (i == 0) {
                    i3 = systemGestureInsets.right;
                    if (i3 == 0) {
                        return 0;
                    }
                }
                i2 = systemGestureInsets.bottom;
                return i2;
            }
            return 0;
        }
        return 0;
    }

    public int K() {
        return (int) (this.R * 1.0f);
    }

    public int L() {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return 0;
        }
        return viewGroup.getMeasuredHeight();
    }

    public final int M() {
        WindowInsets windowInsets = this.f;
        if (windowInsets != null) {
            return (int) (windowInsets.getSystemWindowInsetLeft() * 1.0f);
        }
        return 0;
    }

    public final gua N() {
        if (this.W0 == null) {
            y35 y35Var = new y35();
            my0 my0Var = this.c;
            y35Var.i(my0Var);
            nh0 nh0Var = new nh0(y35Var, new bo0(this));
            this.X0 = nh0Var;
            nh0Var.k(my0Var, null, this.H0);
            this.X0.p = new us0(this, (byte) 1);
            gua guaVar = new gua(getContext());
            this.W0 = guaVar;
            my0Var.addView(guaVar, k1f.c(-1.0f, -1));
        }
        return this.W0;
    }

    public ArrayList P() {
        return null;
    }

    public final int Q(int i) {
        return nwb.w0(i, this.H0);
    }

    public boolean R(float f, float f2) {
        FrameLayout frameLayout = this.E;
        if (frameLayout != null && frameLayout.getChildCount() > 0) {
            View childAt = this.E.getChildAt(0);
            if (f2 >= childAt.getY() + this.E.getY()) {
                if (f2 <= childAt.getY() + this.E.getY() + childAt.getHeight()) {
                    if (f >= childAt.getX() + this.E.getX()) {
                        if (f <= childAt.getX() + this.E.getX() + childAt.getWidth()) {
                            return false;
                        }
                    }
                }
            }
        }
        if (f2 >= this.b.getTop() && f >= this.b.getLeft() && f <= this.b.getRight()) {
            return false;
        }
        return true;
    }

    public final WindowInsets S(WindowInsets windowInsets) {
        m0(windowInsets);
        if (Build.VERSION.SDK_INT >= 30) {
            return WindowInsets.CONSUMED;
        }
        return windowInsets.consumeSystemWindowInsets();
    }

    public final void U(e eVar) {
        if (!bm.R1()) {
            if (eVar == null || !eVar.isSupportEdgeToEdge()) {
                this.f1 = eVar;
                sc scVar = this.Y;
                if (scVar != null) {
                    ((Paint) scVar.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
                }
            }
        }
    }

    public boolean Z(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void a(boolean z) {
        dismiss();
    }

    public void a0(float f) {
        my0 my0Var = this.c;
        if (my0Var != null) {
            my0Var.invalidate();
        }
    }

    public final void c0() {
        Window window;
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        int i3;
        int i4;
        e eVar = this.f1;
        my0 my0Var = this.c;
        if (eVar != null) {
            eVar.addSheet(this);
            if (this.f1.getLayoutContainer() != null) {
                if (((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f1.getLayoutContainer().getWindowToken(), 2)) {
                    bm.g3(new iy0(this, (byte) 0), 80L);
                } else {
                    bm.E2(my0Var);
                    this.f1.getLayoutContainer().addView(my0Var);
                }
                window = null;
            } else {
                return;
            }
        } else {
            window = getWindow();
            window.setWindowAnimations(2131755178);
            setContentView(my0Var, new ViewGroup.LayoutParams(-1, -1));
        }
        if (this.Z && nwb.x0(null, nwb.s8, true) == -1) {
            my0Var.setSystemUiVisibility(my0Var.getSystemUiVisibility() | 8192);
        }
        if (this.b == null) {
            kd kdVar = new kd((byte) 5, getContext(), this);
            this.b = kdVar;
            kdVar.setBackgroundDrawable(this.q0);
            ViewGroup viewGroup = this.b;
            int i5 = this.s0;
            if (this.t0) {
                i3 = bm.M(8.0f);
            } else {
                i3 = 0;
            }
            int i6 = (i3 + this.r0) - 1;
            int i7 = this.s0;
            if (this.u0) {
                i4 = bm.M(8.0f);
            } else {
                i4 = 0;
            }
            viewGroup.setPadding(i5, i6, i7, i4);
        }
        this.b.setVisibility(4);
        my0Var.addView(this.b, 0, k1f.e(-1, -2, 80));
        if (this.E == null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.E = frameLayout;
            my0Var.addView(frameLayout, my0Var.indexOfChild(this.b) + 1, k1f.e(-1, -2, 80));
        }
        if (this.O != null) {
            ny0 ny0Var = new ny0((byte) 0, getContext(), this);
            this.k0 = ny0Var;
            ny0Var.setText(this.O);
            boolean z = this.P;
            ny0 ny0Var2 = this.k0;
            if (z) {
                lxb.X(ny0Var2, nwb.j5, this.H0);
                this.k0.setTextSize(1, 20.0f);
                this.k0.setTypeface(bm.o());
                ny0 ny0Var3 = this.k0;
                int M = bm.M(21.0f);
                if (this.Q) {
                    f3 = 14.0f;
                } else {
                    f3 = 6.0f;
                }
                ny0Var3.setPadding(M, bm.M(f3), bm.M(21.0f), bm.M(8.0f));
            } else {
                lxb.X(ny0Var2, nwb.q5, this.H0);
                this.k0.setTextSize(1, 16.0f);
                ny0 ny0Var4 = this.k0;
                int M2 = bm.M(16.0f);
                if (this.Q) {
                    f = 8.0f;
                } else {
                    f = 0.0f;
                }
                ny0Var4.setPadding(M2, bm.M(f), bm.M(16.0f), bm.M(8.0f));
            }
            boolean z2 = this.Q;
            ny0 ny0Var5 = this.k0;
            if (z2) {
                ny0Var5.setSingleLine(false);
                this.k0.setMaxLines(5);
                this.k0.setEllipsize(TextUtils.TruncateAt.END);
            } else {
                ny0Var5.setLines(1);
                this.k0.setSingleLine(true);
                this.k0.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            }
            this.k0.setGravity(16);
            ViewGroup viewGroup2 = this.b;
            ny0 ny0Var6 = this.k0;
            if (this.Q) {
                f2 = -2.0f;
            } else {
                f2 = 48.0f;
            }
            viewGroup2.addView(ny0Var6, k1f.c(f2, -1));
            this.k0.setOnTouchListener(new r8((byte) 19));
            i = 48;
        } else {
            i = 0;
        }
        ViewGroup viewGroup3 = this.N;
        if (viewGroup3 != null) {
            if (viewGroup3.getParent() != null) {
                ((ViewGroup) this.N.getParent()).removeView(this.N);
            }
            boolean z3 = this.R0;
            ViewGroup viewGroup4 = this.b;
            if (!z3) {
                viewGroup4.setClipToPadding(false);
                this.b.setClipChildren(false);
                my0Var.setClipToPadding(false);
                my0Var.setClipChildren(false);
                float f4 = i;
                this.b.addView(this.N, k1f.d(-1, -2.0f, this.S0, 0.0f, f4, 0.0f, 0.0f));
                ((ViewGroup.MarginLayoutParams) this.N.getLayoutParams()).topMargin = bm.M(f4) + (-this.r0);
            } else {
                viewGroup4.addView(this.N, k1f.d(-1, -2.0f, this.S0, 0.0f, i, 0.0f, 0.0f));
            }
        } else if (this.L != null) {
            int i8 = 0;
            while (true) {
                CharSequence[] charSequenceArr = this.L;
                if (i8 >= charSequenceArr.length) {
                    break;
                }
                if (charSequenceArr[i8] != null) {
                    py0 py0Var = new py0(this.W, this.H0, getContext());
                    CharSequence charSequence = this.L[i8];
                    int[] iArr = this.M;
                    if (iArr != null) {
                        i2 = iArr[i8];
                    } else {
                        i2 = 0;
                    }
                    py0Var.a(charSequence, i2, null, this.P);
                    this.b.addView(py0Var, k1f.d(-1, 48.0f, 51, 0.0f, i, 0.0f, 0.0f));
                    i += 48;
                    py0Var.setTag(Integer.valueOf(i8));
                    py0Var.setOnClickListener(new lh(this, (byte) 1));
                    this.v0.add(py0Var);
                }
                i8++;
            }
        }
        if (this.f1 == null && window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            int i9 = attributes.flags & (-3);
            attributes.flags = i9;
            if (this.l0) {
                attributes.softInputMode = this.m0;
            } else {
                i9 |= 131072;
                attributes.flags = i9;
            }
            if (this.V) {
                attributes.flags = i9 | (-2147416832);
                my0Var.setSystemUiVisibility(1284);
            }
            attributes.height = -1;
            bm.m(attributes);
            window.setAttributes(attributes);
        }
    }

    @Override
    public final View d() {
        return this.c;
    }

    public boolean d0(View view) {
        return false;
    }

    @Override
    public void dismiss() {
        long j;
        qy0 qy0Var = this.x0;
        if ((qy0Var != null && !qy0Var.b()) || this.I) {
            return;
        }
        this.I = true;
        gua guaVar = this.W0;
        if (guaVar != null) {
            guaVar.a(false);
        }
        DialogInterface.OnDismissListener onDismissListener = this.G0;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        AnimatorSet animatorSet = this.y0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.y0 = null;
        }
        this.z0 = (byte) 0;
        g0();
        if (this.M0) {
            bm.f3(new iy0(this, (byte) 2));
            j = 0;
        } else {
            bm.w1(this.c);
            this.z0 = (byte) 2;
            ValueAnimator valueAnimator = this.A0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B0, 0.0f);
            this.A0 = ofFloat;
            ofFloat.addUpdateListener(new jy0(this, (byte) 2));
            this.y0 = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                if (this.T0) {
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(viewGroup, View.TRANSLATION_X, bm.M(48.0f));
                    ofFloat2.addUpdateListener(new jy0(this, (byte) 3));
                    arrayList.add(ofFloat2);
                    arrayList.add(ObjectAnimator.ofFloat(this.b, View.ALPHA, 0.0f));
                } else {
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(viewGroup, View.TRANSLATION_Y, Math.max(0, Math.min(bm.n, K())) + bm.M(10.0f) + L() + this.e);
                    ofFloat3.addUpdateListener(new jy0(this, (byte) 4));
                    arrayList.add(ofFloat3);
                }
            }
            arrayList.add(ObjectAnimator.ofInt(this.Y, so.d, 0));
            arrayList.add(this.A0);
            z(arrayList, false);
            this.y0.playTogether(arrayList);
            boolean z = this.T0;
            AnimatorSet animatorSet2 = this.y0;
            if (z) {
                animatorSet2.setDuration(200L);
                this.y0.setInterpolator(t63.f);
                j = 0;
            } else {
                j = 250;
                animatorSet2.setDuration(250L);
                this.y0.setInterpolator(t63.g);
            }
            this.y0.addListener(new oy0(this, (byte) 1));
            dv7.e().k(dv7.l1, 512);
            this.y0.start();
        }
        e41 e41Var = e41.x;
        if (e41Var != null && e41Var.m && e41Var.s) {
            if (j > 0) {
                e41Var.c(((float) j) * 0.6f, xi7.e1().getBoolean("view_animations", true));
            } else {
                e41Var.b();
            }
        }
        u0(false);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.I) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final int e(int i) {
        float f;
        ViewGroup viewGroup;
        if (x() && (viewGroup = this.b) != null) {
            if (this.T0) {
                f = viewGroup.getAlpha();
            } else {
                int M = bm.M(10.0f) + L() + this.e;
                int i2 = 0;
                if (this.s) {
                    i2 = Math.max(0, Math.min(bm.n, K()));
                }
                f = Utilities.l(1.0f - (this.b.getTranslationY() / (M + i2)));
            }
        } else {
            f = 0.0f;
        }
        return vo2.f(f, i, this.F0);
    }

    public boolean e0(View view) {
        return false;
    }

    @Override
    public boolean f() {
        return this.Z;
    }

    public boolean f0() {
        return false;
    }

    @Override
    public final boolean i() {
        return false;
    }

    public m41 j() {
        return new m41(this.E, this.H0);
    }

    public void j0(float f) {
        my0 my0Var = this.c;
        if (my0Var != null) {
            my0Var.invalidate();
        }
    }

    public void l0() {
        if ((this instanceof fwb) && !this.U0) {
            this.U0 = true;
            try {
                try {
                    ((fwb) this).updateColors();
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            } finally {
                this.U0 = false;
            }
        }
    }

    public final void m0(WindowInsets windowInsets) {
        if (windowInsets == null) {
            return;
        }
        int systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
        if ((systemWindowInsetTop != 0 || bm.E) && this.f0 != systemWindowInsetTop) {
            this.f0 = systemWindowInsetTop;
        }
        this.f = windowInsets;
        this.c.requestLayout();
        h0();
    }

    public void n(Runnable runnable) {
        this.G0 = new pe(runnable, (byte) 1);
    }

    public void n0(boolean z) {
        this.p0 = z;
        if (!z) {
            this.b.setTranslationY(0.0f);
            b0();
        }
    }

    public final void o0(int i) {
        this.q0.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
        if (this.a1 != i) {
            this.a1 = i;
            my0 my0Var = this.c;
            if (my0Var != null) {
                my0Var.invalidate(0, my0Var.getMeasuredHeight() - my0Var.x, my0Var.getMeasuredWidth(), my0Var.getMeasuredHeight());
            }
        }
    }

    @Override
    public void onBackPressed() {
        gua guaVar = this.W0;
        if (guaVar != null && guaVar.I) {
            guaVar.a(true);
        } else if (this.f1 == null) {
            super.onBackPressed();
        } else {
            dismiss();
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c0();
    }

    @Override
    public void onStart() {
        super.onStart();
    }

    @Override
    public final void p() {
        onBackPressed();
    }

    public final void p0(int i) {
        o0(nwb.w0(i, this.H0));
        Drawable drawable = this.q0;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.a1, PorterDuff.Mode.MULTIPLY);
        this.c1 = porterDuffColorFilter;
        drawable.setColorFilter(porterDuffColorFilter);
        this.b1 = i;
    }

    public final void q0(boolean z) {
        this.g0 = z;
        this.h = z;
    }

    public final void r0(boolean z) {
        if (this.l0 == z) {
            return;
        }
        this.l0 = z;
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (this.l0) {
            attributes.softInputMode = this.m0;
            attributes.flags &= -131073;
        } else {
            attributes.softInputMode = 48;
            attributes.flags |= 131072;
        }
        window.setAttributes(attributes);
    }

    @Override
    public final boolean s() {
        return !this.I;
    }

    public final void s0(int i, int i2, int i3) {
        if (i >= 0) {
            ArrayList arrayList = this.v0;
            if (i < arrayList.size()) {
                py0 py0Var = (py0) arrayList.get(i);
                py0Var.a.setTextColor(i2);
                py0Var.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    @Override
    public void setTitle(CharSequence charSequence) {
        this.O = charSequence;
        this.P = false;
    }

    @Override
    public void show() {
        long j;
        if (!bm.N1(getContext())) {
            return;
        }
        if (this.f1 != null) {
            c0();
        } else {
            super.show();
        }
        u0(true);
        if (this.l0) {
            getWindow().setSoftInputMode(this.m0);
        }
        int i = 0;
        this.I = false;
        AnimatorSet animatorSet = this.y0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.y0 = null;
        }
        this.z0 = (byte) 0;
        ViewGroup viewGroup = this.b;
        Point point = bm.q;
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec(point.x + (this.s0 << 1), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
        boolean z = this.d0;
        sc scVar = this.Y;
        if (z) {
            if (this.n0) {
                i = this.o0;
            }
            scVar.setAlpha(i);
            this.b.setTranslationY(0.0f);
            b0();
            return;
        }
        scVar.setAlpha(0);
        this.H = 2;
        ViewGroup viewGroup2 = this.b;
        float measuredHeight = (bm.m * 1.0f) + viewGroup2.getMeasuredHeight();
        if (this.s) {
            i = Math.max(0, Math.min(bm.n, K()));
        }
        viewGroup2.setTranslationY(measuredHeight + i);
        b0();
        if (this.Q0) {
            j = 0;
        } else {
            j = 150;
        }
        if (this.y) {
            j = 500;
        }
        p1 p1Var = new p1(this, (byte) 10);
        this.G = p1Var;
        bm.g3(p1Var, j);
    }

    public void t0(int i) {
        this.d1 = i;
        my0 my0Var = this.c;
        if (my0Var != null) {
            my0Var.invalidate();
        }
        boolean z = false;
        if (this.f1 != null) {
            LaunchActivity.H1.H(true, true, true);
            if (bm.B(e(nwb.w0(nwb.a7, this.H0))) >= 0.721f) {
                z = true;
            }
            bm.m3(my0Var, z);
            return;
        }
        bm.r3(this, this.d1, true, null);
        if (bm.B(this.d1) > 0.721d) {
            z = true;
        }
        bm.l3(this, z);
    }

    public boolean u(Dialog dialog) {
        return false;
    }

    public final void u0(boolean z) {
        if (this.e0 != z) {
            this.e0 = z;
            if (this.L0 > 0) {
                if (z) {
                    dv7.e().k(dv7.l1, Integer.valueOf(this.L0));
                } else {
                    dv7.e().k(dv7.m1, Integer.valueOf(this.L0));
                }
            }
        }
    }

    public final void v0(boolean z) {
        int i;
        this.Z = z;
        int x0 = nwb.x0(null, nwb.s8, true);
        my0 my0Var = this.c;
        int systemUiVisibility = my0Var.getSystemUiVisibility();
        if (this.Z && x0 == -1) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        my0Var.setSystemUiVisibility(i);
        if (this.f1 != null) {
            LaunchActivity.H1.H(true, true, true);
        }
    }

    public final void w0(View view, wz5 wz5Var, boolean z) {
        if ((wz5Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) && view.isAttachedToWindow() && view.getWidth() > 0 && this.c.isAttachedToWindow()) {
            gua N = N();
            if (N.I) {
                return;
            }
            z17 z17Var = this.Y0;
            if (z17Var == null) {
                z17Var = new z17(N, this.X0, this.H0);
                this.Y0 = z17Var;
            }
            if (!z17Var.c) {
                z17Var.r = view;
                z17Var.d = z;
            }
            wz5Var.p = new ky0(N, (byte) 0);
            N.f(z17Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) wz5Var.H);
            return;
        }
        wz5Var.c0();
    }

    @Override
    public final boolean x() {
        my0 my0Var = this.c;
        if (my0Var != null && my0Var.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    public final void x0() {
        int w0;
        boolean z;
        Drawable drawable;
        int w02;
        int i = this.b1;
        my0 my0Var = this.c;
        if (i >= 0 && (drawable = this.q0) != null && this.c1 != null && drawable.getColorFilter() == this.c1 && (w02 = nwb.w0(this.b1, this.H0)) != this.a1) {
            Drawable drawable2 = this.q0;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY);
            this.c1 = porterDuffColorFilter;
            drawable2.setColorFilter(porterDuffColorFilter);
            this.a1 = w02;
            if (my0Var != null) {
                my0Var.invalidate();
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        int i2 = this.Z0;
        if (i2 >= 0 && this.E0 < 0 && this.d1 == this.F0 && (w0 = nwb.w0(i2, this.H0)) != this.F0) {
            this.F0 = w0;
            this.d1 = w0;
            if (my0Var != null) {
                my0Var.invalidate();
            }
            if (bm.B(w0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            if (this.f1 != null) {
                bm.m3(my0Var, z);
                return;
            }
            bm.r3(this, w0, false, null);
            bm.l3(this, z);
        }
    }

    public void T(Canvas canvas) {
    }

    public sbd V(sbd sbdVar) {
        return sbdVar;
    }

    public void W(Configuration configuration) {
    }

    public void X() {
    }

    public void Y() {
    }

    @Override
    public final void b(boolean z) {
    }

    public void b0() {
    }

    @Override
    public final void g(int i) {
    }

    public void g0() {
    }

    public void h0() {
    }

    public void i0() {
    }

    public void k0() {
    }

    public void y(HashSet hashSet) {
    }

    public void z(ArrayList arrayList, boolean z) {
    }

    public vy0(Context context, boolean z) {
        this(1, (iwb) null, context, z);
    }

    public vy0(iwb iwbVar, Context context, boolean z, boolean z2) {
        this(z2 ? 2 : 1, iwbVar, context, z);
    }
}
