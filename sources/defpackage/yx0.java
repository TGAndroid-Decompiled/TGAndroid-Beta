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
public class yx0 extends Dialog implements kg0 {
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
    public atb H0;
    public boolean I;
    public boolean I0;
    public final boolean J;
    public boolean J0;
    public DialogInterface.OnClickListener K;
    public final on K0;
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
    public final j15 V0;
    public byte W;
    public uqa W0;
    public Integer X;
    public pg0 X0;
    public final gc Y;
    public kz6 Y0;
    public boolean Z;
    public int Z0;
    public int a;
    public int a0;
    public int a1;
    public ViewGroup b;
    public boolean b0;
    public int b1;
    public final px0 c;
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
    public final q53 j0;
    public qx0 k0;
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
    public final lx0 w0;
    public boolean x;
    public tx0 x0;
    public boolean y;
    public AnimatorSet y0;
    public byte z0;

    public yx0(int i, atb atbVar, Context context, boolean z) {
        super(context, 2131755352);
        this.a = dgc.t0;
        this.J = true;
        gc gcVar = new gc();
        this.Y = gcVar;
        this.Z = true;
        int i2 = etb.h5;
        this.a0 = i2;
        this.b0 = true;
        this.c0 = true;
        this.f0 = gl.m;
        this.i0 = (short) 400;
        this.j0 = q53.h;
        this.m0 = (byte) 16;
        this.n0 = true;
        this.o0 = (byte) 51;
        this.p0 = true;
        this.t0 = true;
        this.u0 = true;
        this.v0 = new ArrayList();
        this.w0 = new lx0(this, (byte) 1);
        this.B0 = 0.0f;
        this.E0 = etb.a7;
        this.J0 = true;
        this.K0 = new on((int[]) null);
        this.R0 = true;
        this.S0 = (byte) 51;
        this.V0 = new j15();
        this.Z0 = -1;
        this.b1 = i2;
        this.e1 = -1L;
        this.H0 = atbVar;
        if (i == 3) {
            gl.T(getWindow());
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
        DrawableWrapper drawableWrapper = new DrawableWrapper(m00.e(context, 2131232748));
        this.q0 = drawableWrapper;
        int v0 = etb.v0(i2, this.H0);
        this.a1 = v0;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
        this.c1 = porterDuffColorFilter;
        drawableWrapper.setColorFilter(porterDuffColorFilter);
        this.q0.getPadding(rect);
        this.s0 = rect.left;
        this.r0 = rect.top;
        px0 px0Var = new px0(this, getContext());
        this.c = px0Var;
        px0Var.setClipChildren(false);
        px0Var.setClipToPadding(false);
        px0Var.setBackground(gcVar);
        this.l0 = z;
        if (i == 1) {
            px0Var.setFitsSystemWindows(true);
            px0Var.setOnApplyWindowInsetsListener(new pw0(this, (byte) 1));
        }
        if (i3 >= 30) {
            px0Var.setSystemUiVisibility(1792);
        } else {
            px0Var.setSystemUiVisibility(1280);
        }
        gcVar.setAlpha(0);
        if (i == 3) {
            en0 en0Var = new en0(this);
            WeakHashMap weakHashMap = pmc.a;
            hmc.i(px0Var, en0Var);
        }
    }

    public boolean A() {
        return this.b0;
    }

    public boolean C() {
        return this.c0;
    }

    public boolean E(MotionEvent motionEvent) {
        return false;
    }

    public void F() {
        e eVar = this.f1;
        if (eVar != null) {
            eVar.removeSheet(this);
            gl.C2(this.c);
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            zd4.g(e, false);
        }
    }

    public final void G() {
        I(etb.a7);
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
        H(etb.v0(i, this.H0));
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

    public final uqa N() {
        if (this.W0 == null) {
            j15 j15Var = new j15();
            px0 px0Var = this.c;
            j15Var.i(px0Var);
            pg0 pg0Var = new pg0(j15Var, new en0(this));
            this.X0 = pg0Var;
            pg0Var.k(px0Var, null, this.H0);
            this.X0.o = new xr0(this, (byte) 1);
            uqa uqaVar = new uqa(getContext());
            this.W0 = uqaVar;
            px0Var.addView(uqaVar, vxe.c(-1.0f, -1));
        }
        return this.W0;
    }

    public ArrayList P() {
        return null;
    }

    public final int Q(int i) {
        return etb.v0(i, this.H0);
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
        if (!gl.P1()) {
            if (eVar == null || !eVar.isSupportEdgeToEdge()) {
                this.f1 = eVar;
                gc gcVar = this.Y;
                if (gcVar != null) {
                    ((Paint) gcVar.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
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
        px0 px0Var = this.c;
        if (px0Var != null) {
            px0Var.invalidate();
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
        px0 px0Var = this.c;
        if (eVar != null) {
            eVar.addSheet(this);
            if (this.f1.getLayoutContainer() != null) {
                if (((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f1.getLayoutContainer().getWindowToken(), 2)) {
                    gl.e3(new lx0(this, (byte) 0), 80L);
                } else {
                    gl.C2(px0Var);
                    this.f1.getLayoutContainer().addView(px0Var);
                }
                window = null;
            } else {
                return;
            }
        } else {
            window = getWindow();
            window.setWindowAnimations(2131755178);
            setContentView(px0Var, new ViewGroup.LayoutParams(-1, -1));
        }
        if (this.Z && etb.w0(null, etb.s8, true) == -1) {
            px0Var.setSystemUiVisibility(px0Var.getSystemUiVisibility() | 8192);
        }
        if (this.b == null) {
            yc ycVar = new yc((byte) 5, getContext(), this);
            this.b = ycVar;
            ycVar.setBackgroundDrawable(this.q0);
            ViewGroup viewGroup = this.b;
            int i5 = this.s0;
            if (this.t0) {
                i3 = gl.M(8.0f);
            } else {
                i3 = 0;
            }
            int i6 = (i3 + this.r0) - 1;
            int i7 = this.s0;
            if (this.u0) {
                i4 = gl.M(8.0f);
            } else {
                i4 = 0;
            }
            viewGroup.setPadding(i5, i6, i7, i4);
        }
        this.b.setVisibility(4);
        px0Var.addView(this.b, 0, vxe.e(-1, -2, 80));
        if (this.E == null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.E = frameLayout;
            px0Var.addView(frameLayout, px0Var.indexOfChild(this.b) + 1, vxe.e(-1, -2, 80));
        }
        if (this.O != null) {
            qx0 qx0Var = new qx0((byte) 0, getContext(), this);
            this.k0 = qx0Var;
            qx0Var.setText(this.O);
            boolean z = this.P;
            qx0 qx0Var2 = this.k0;
            if (z) {
                cub.X(qx0Var2, etb.j5, this.H0);
                this.k0.setTextSize(1, 20.0f);
                this.k0.setTypeface(gl.o());
                qx0 qx0Var3 = this.k0;
                int M = gl.M(21.0f);
                if (this.Q) {
                    f3 = 14.0f;
                } else {
                    f3 = 6.0f;
                }
                qx0Var3.setPadding(M, gl.M(f3), gl.M(21.0f), gl.M(8.0f));
            } else {
                cub.X(qx0Var2, etb.q5, this.H0);
                this.k0.setTextSize(1, 16.0f);
                qx0 qx0Var4 = this.k0;
                int M2 = gl.M(16.0f);
                if (this.Q) {
                    f = 8.0f;
                } else {
                    f = 0.0f;
                }
                qx0Var4.setPadding(M2, gl.M(f), gl.M(16.0f), gl.M(8.0f));
            }
            boolean z2 = this.Q;
            qx0 qx0Var5 = this.k0;
            if (z2) {
                qx0Var5.setSingleLine(false);
                this.k0.setMaxLines(5);
                this.k0.setEllipsize(TextUtils.TruncateAt.END);
            } else {
                qx0Var5.setLines(1);
                this.k0.setSingleLine(true);
                this.k0.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            }
            this.k0.setGravity(16);
            ViewGroup viewGroup2 = this.b;
            qx0 qx0Var6 = this.k0;
            if (this.Q) {
                f2 = -2.0f;
            } else {
                f2 = 48.0f;
            }
            viewGroup2.addView(qx0Var6, vxe.c(f2, -1));
            this.k0.setOnTouchListener(new p8((byte) 19));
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
                px0Var.setClipToPadding(false);
                px0Var.setClipChildren(false);
                float f4 = i;
                this.b.addView(this.N, vxe.d(-1, -2.0f, this.S0, 0.0f, f4, 0.0f, 0.0f));
                ((ViewGroup.MarginLayoutParams) this.N.getLayoutParams()).topMargin = gl.M(f4) + (-this.r0);
            } else {
                viewGroup4.addView(this.N, vxe.d(-1, -2.0f, this.S0, 0.0f, i, 0.0f, 0.0f));
            }
        } else if (this.L != null) {
            int i8 = 0;
            while (true) {
                CharSequence[] charSequenceArr = this.L;
                if (i8 >= charSequenceArr.length) {
                    break;
                }
                if (charSequenceArr[i8] != null) {
                    sx0 sx0Var = new sx0(this.W, this.H0, getContext());
                    CharSequence charSequence = this.L[i8];
                    int[] iArr = this.M;
                    if (iArr != null) {
                        i2 = iArr[i8];
                    } else {
                        i2 = 0;
                    }
                    sx0Var.a(charSequence, i2, null, this.P);
                    this.b.addView(sx0Var, vxe.d(-1, 48.0f, 51, 0.0f, i, 0.0f, 0.0f));
                    i += 48;
                    sx0Var.setTag(Integer.valueOf(i8));
                    sx0Var.setOnClickListener(new qg(this, (byte) 1));
                    this.v0.add(sx0Var);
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
                px0Var.setSystemUiVisibility(1284);
            }
            attributes.height = -1;
            gl.m(attributes);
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
        tx0 tx0Var = this.x0;
        if ((tx0Var != null && !tx0Var.b()) || this.I) {
            return;
        }
        this.I = true;
        uqa uqaVar = this.W0;
        if (uqaVar != null) {
            uqaVar.a(false);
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
            gl.d3(new lx0(this, (byte) 2));
            j = 0;
        } else {
            gl.u1(this.c);
            this.z0 = (byte) 2;
            ValueAnimator valueAnimator = this.A0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B0, 0.0f);
            this.A0 = ofFloat;
            ofFloat.addUpdateListener(new mx0(this, (byte) 2));
            this.y0 = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                if (this.T0) {
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(viewGroup, View.TRANSLATION_X, gl.M(48.0f));
                    ofFloat2.addUpdateListener(new mx0(this, (byte) 3));
                    arrayList.add(ofFloat2);
                    arrayList.add(ObjectAnimator.ofFloat(this.b, View.ALPHA, 0.0f));
                } else {
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(viewGroup, View.TRANSLATION_Y, Math.max(0, Math.min(gl.n, K())) + gl.M(10.0f) + L() + this.e);
                    ofFloat3.addUpdateListener(new mx0(this, (byte) 4));
                    arrayList.add(ofFloat3);
                }
            }
            arrayList.add(ObjectAnimator.ofInt(this.Y, rn.d, 0));
            arrayList.add(this.A0);
            z(arrayList, false);
            this.y0.playTogether(arrayList);
            boolean z = this.T0;
            AnimatorSet animatorSet2 = this.y0;
            if (z) {
                animatorSet2.setDuration(200L);
                this.y0.setInterpolator(q53.f);
                j = 0;
            } else {
                j = 250;
                animatorSet2.setDuration(250L);
                this.y0.setInterpolator(q53.g);
            }
            this.y0.addListener(new rx0(this, (byte) 1));
            or7.e().k(or7.j1, 512);
            this.y0.start();
        }
        h31 h31Var = h31.x;
        if (h31Var != null && h31Var.m && h31Var.s) {
            if (j > 0) {
                h31Var.c(((float) j) * 0.6f, fg7.e1().getBoolean("view_animations", true));
            } else {
                h31Var.b();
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
                int M = gl.M(10.0f) + L() + this.e;
                int i2 = 0;
                if (this.s) {
                    i2 = Math.max(0, Math.min(gl.n, K()));
                }
                f = Utilities.l(1.0f - (this.b.getTranslationY() / (M + i2)));
            }
        } else {
            f = 0.0f;
        }
        return yn2.f(f, i, this.F0);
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

    public p31 j() {
        return new p31(this.E, this.H0);
    }

    public void j0(float f) {
        px0 px0Var = this.c;
        if (px0Var != null) {
            px0Var.invalidate();
        }
    }

    public void l0() {
        if ((this instanceof xsb) && !this.U0) {
            this.U0 = true;
            try {
                try {
                    ((xsb) this).updateColors();
                } catch (Exception e) {
                    zd4.g(e, true);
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
        if ((systemWindowInsetTop != 0 || gl.E) && this.f0 != systemWindowInsetTop) {
            this.f0 = systemWindowInsetTop;
        }
        this.f = windowInsets;
        this.c.requestLayout();
        h0();
    }

    public void n(Runnable runnable) {
        this.G0 = new td(runnable, (byte) 1);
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
            px0 px0Var = this.c;
            if (px0Var != null) {
                px0Var.invalidate(0, px0Var.getMeasuredHeight() - px0Var.x, px0Var.getMeasuredWidth(), px0Var.getMeasuredHeight());
            }
        }
    }

    @Override
    public void onBackPressed() {
        uqa uqaVar = this.W0;
        if (uqaVar != null && uqaVar.I) {
            uqaVar.a(true);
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
        o0(etb.v0(i, this.H0));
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
                sx0 sx0Var = (sx0) arrayList.get(i);
                sx0Var.a.setTextColor(i2);
                sx0Var.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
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
        if (!gl.L1(getContext())) {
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
        Point point = gl.q;
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec(point.x + (this.s0 << 1), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
        boolean z = this.d0;
        gc gcVar = this.Y;
        if (z) {
            if (this.n0) {
                i = this.o0;
            }
            gcVar.setAlpha(i);
            this.b.setTranslationY(0.0f);
            b0();
            return;
        }
        gcVar.setAlpha(0);
        this.H = 2;
        ViewGroup viewGroup2 = this.b;
        float measuredHeight = (gl.m * 1.0f) + viewGroup2.getMeasuredHeight();
        if (this.s) {
            i = Math.max(0, Math.min(gl.n, K()));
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
        gl.e3(p1Var, j);
    }

    public boolean t(Dialog dialog) {
        return false;
    }

    public void t0(int i) {
        this.d1 = i;
        px0 px0Var = this.c;
        if (px0Var != null) {
            px0Var.invalidate();
        }
        boolean z = false;
        if (this.f1 != null) {
            LaunchActivity.H1.H(true, true, true);
            if (gl.B(e(etb.v0(etb.a7, this.H0))) >= 0.721f) {
                z = true;
            }
            gl.k3(px0Var, z);
            return;
        }
        gl.p3(this, this.d1, true, null);
        if (gl.B(this.d1) > 0.721d) {
            z = true;
        }
        gl.j3(this, z);
    }

    public final void u0(boolean z) {
        if (this.e0 != z) {
            this.e0 = z;
            if (this.L0 > 0) {
                if (z) {
                    or7.e().k(or7.j1, Integer.valueOf(this.L0));
                } else {
                    or7.e().k(or7.k1, Integer.valueOf(this.L0));
                }
            }
        }
    }

    public final void v0(boolean z) {
        int i;
        this.Z = z;
        int w0 = etb.w0(null, etb.s8, true);
        px0 px0Var = this.c;
        int systemUiVisibility = px0Var.getSystemUiVisibility();
        if (this.Z && w0 == -1) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        px0Var.setSystemUiVisibility(i);
        if (this.f1 != null) {
            LaunchActivity.H1.H(true, true, true);
        }
    }

    public final void w0(View view, hx5 hx5Var, boolean z) {
        if ((hx5Var.F instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) && view.isAttachedToWindow() && view.getWidth() > 0 && this.c.isAttachedToWindow()) {
            uqa N = N();
            if (N.I) {
                return;
            }
            kz6 kz6Var = this.Y0;
            if (kz6Var == null) {
                kz6Var = new kz6(N, this.X0, this.H0);
                this.Y0 = kz6Var;
            }
            if (!kz6Var.c) {
                kz6Var.r = view;
                kz6Var.d = z;
            }
            hx5Var.p = new nx0(N, (byte) 0);
            N.f(kz6Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) hx5Var.F);
            return;
        }
        hx5Var.c0();
    }

    @Override
    public final boolean x() {
        px0 px0Var = this.c;
        if (px0Var != null && px0Var.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    public final void x0() {
        int v0;
        boolean z;
        Drawable drawable;
        int v02;
        int i = this.b1;
        px0 px0Var = this.c;
        if (i >= 0 && (drawable = this.q0) != null && this.c1 != null && drawable.getColorFilter() == this.c1 && (v02 = etb.v0(this.b1, this.H0)) != this.a1) {
            Drawable drawable2 = this.q0;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
            this.c1 = porterDuffColorFilter;
            drawable2.setColorFilter(porterDuffColorFilter);
            this.a1 = v02;
            if (px0Var != null) {
                px0Var.invalidate();
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        int i2 = this.Z0;
        if (i2 >= 0 && this.E0 < 0 && this.d1 == this.F0 && (v0 = etb.v0(i2, this.H0)) != this.F0) {
            this.F0 = v0;
            this.d1 = v0;
            if (px0Var != null) {
                px0Var.invalidate();
            }
            if (gl.B(v0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            if (this.f1 != null) {
                gl.k3(px0Var, z);
                return;
            }
            gl.p3(this, v0, false, null);
            gl.j3(this, z);
        }
    }

    public void X() {
    }

    public void Y() {
    }

    public void b0() {
    }

    public void g0() {
    }

    public void h0() {
    }

    public void i0() {
    }

    public void k0() {
    }

    public void T(Canvas canvas) {
    }

    public f8d V(f8d f8dVar) {
        return f8dVar;
    }

    public void W(Configuration configuration) {
    }

    @Override
    public final void b(boolean z) {
    }

    @Override
    public final void g(int i) {
    }

    public void y(HashSet hashSet) {
    }

    public void z(ArrayList arrayList, boolean z) {
    }

    public yx0(Context context, boolean z) {
        this(1, (atb) null, context, z);
    }

    public yx0(atb atbVar, Context context, boolean z, boolean z2) {
        this(z2 ? 2 : 1, atbVar, context, z);
    }
}
