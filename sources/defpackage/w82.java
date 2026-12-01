package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class w82 extends x12 implements jr7 {
    public static final int[] n0 = {1, 2, 16, 8, 256, 4, 16384, 32768};
    public final int J;
    public final hn9 K;
    public final mn9 L;
    public t2c M;
    public x34 N;
    public boolean O;
    public boolean P;
    public int Q;
    public wk9 R;
    public int S;
    public ix5 T;
    public int U;
    public int V;
    public float W;
    public boolean a0;
    public boolean b0;
    public ValueAnimator c0;
    public int d0;
    public final m82 e0;
    public boolean f0;
    public int g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public float k0;
    public aa7 l0;
    public final m82 m0;

    public w82(int i, j22 j22Var, ysb ysbVar, Context context) {
        super(j22Var, ysbVar, context);
        s82 s82Var = new s82(this);
        this.V = -1;
        this.e0 = new m82(this, (byte) 3);
        this.f0 = true;
        this.m0 = new m82(this, (byte) 4);
        this.J = i;
        this.r = true;
        this.n = true;
        hn9 hn9Var = new hn9(context, i, ysbVar, new u07(this, ysbVar, (byte) 14));
        this.K = hn9Var;
        hn9Var.setAdaptiveLinkDialogs(false);
        hn9Var.setAllowTapAboveContent(false);
        addView(hn9Var, uxe.e(-1, -1, 119));
        addView(hn9Var.getOverlayView(), uxe.e(-1, -1, 119));
        a(hn9Var);
        hn9Var.H4();
        ul9 ul9Var = hn9Var.R3;
        if (ul9Var != null) {
            ul9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        mn9 mn9Var = new mn9(context, s82Var);
        this.L = mn9Var;
        mn9Var.setBackVisible(false);
        mn9Var.setTopGradientVisible(false);
        v0();
        addView(mn9Var, uxe.e(-1, -1, 119));
        mn9Var.setClipChildren(false);
        setClipChildren(false);
        u0();
        w0();
        r0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new q82(this, (byte) 0));
    }

    public static void c0(w82 w82Var) {
        w82Var.setListTopProgress(1.0f);
    }

    private int getEmojiPanelHeight() {
        String str;
        j22 j22Var = this.d;
        int Q = j22Var.y2.Q();
        if (Q <= 0) {
            SharedPreferences d1 = fg7.d1();
            if (j22Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            Q = d1.getInt(str, gl.M(200.0f));
        }
        if (Q <= 0) {
            Q = gl.M(200.0f);
        }
        return Q + j22Var.T.e;
    }

    public static void o0(Context context, final String str, final shc shcVar, ysb ysbVar) {
        String str2;
        yx0 h = mm9.h(1, ysbVar, context, true);
        LinearLayout i = mm9.i(context, 1);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        int M = gl.M(8.0f);
        int i2 = ctb.G6;
        ShapeDrawable b0 = ctb.b0(M, ctb.p1(0.05f, ctb.v0(i2, ysbVar)));
        wtb K = aub.K(0.05f, i2);
        imageView.setBackground(b0);
        aub.j(imageView, b0, K, null, ysbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        i.addView(horizontalScrollView, uxe.t(-1, -2, 49, 12, 2, 12, 0));
        o51 i3 = nsb.i(24, ysbVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        yn0 yn0Var = new yn0(strArr, horizontalScrollView, i3, zArr2, new c(strArr, (byte) 29), imageView, ysbVar, new int[]{6}, (byte) 2);
        final iv3 iv3Var = new iv3(context, ve6.M0(2131753993, null), true, false, -1, ysbVar);
        hv3 hv3Var = iv3Var.d;
        hv3Var.setImeOptions(6);
        hv3Var.setMaxLines(5);
        int M2 = gl.M(24.0f);
        int i4 = ctb.d6;
        ShapeDrawable b02 = ctb.b0(M2, ctb.v0(i4, ysbVar));
        wtb M3 = aub.M(i4);
        iv3Var.setBackground(b02);
        aub.j(iv3Var, b02, M3, null, ysbVar);
        iv3Var.setText(strArr[0]);
        hv3Var.addTextChangedListener(new cz(strArr, yn0Var, false, (byte) 3));
        i.addView(iv3Var, uxe.t(-1, -2, 55, 12, 8, 12, 0));
        i3.setText(ve6.M0(2131751311, null));
        i.addView(i3, uxe.t(-1, 48, 55, 12, 12, 12, 12));
        yn0Var.run();
        h.N = i;
        h.G0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                hv3 hv3Var2 = iv3.this.d;
                hv3Var2.clearFocus();
                gl.u1(hv3Var2);
                boolean[] zArr3 = zArr;
                if (!zArr3[0] && !zArr2[0]) {
                    String[] strArr2 = strArr;
                    if (!TextUtils.equals(str, strArr2[0])) {
                        zArr3[0] = true;
                        shcVar.a(strArr2[0]);
                    }
                }
            }
        };
        h.show();
        int i5 = ctb.a7;
        h.p0(i5);
        h.I(i5);
        i3.setOnClickListener(new mh(i3, zArr, shcVar, strArr, h, (byte) 6));
        gl.e3(new k82(iv3Var, (byte) 0), 200L);
    }

    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.a0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.W;
        }
        hn9 hn9Var = this.K;
        if (hn9Var.getTranslationY() != f2) {
            hn9Var.setTranslationY(f2);
            this.d.q1(this, 0);
            x0();
        }
    }

    @Override
    public final void B() {
        this.K.removeCallbacks(this.e0);
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            this.c0 = null;
            valueAnimator.cancel();
        }
        this.a0 = false;
        setListTopProgress(1.0f);
        this.V = -1;
    }

    @Override
    public final void C() {
        this.V = -1;
        t2c t2cVar = this.M;
        if (t2cVar != null) {
            t2cVar.a();
        }
        if (this.O) {
            h0(false);
        }
    }

    @Override
    public final void F() {
        this.K.removeCallbacks(this.e0);
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            this.c0 = null;
            valueAnimator.cancel();
        }
        this.a0 = false;
        setListTopProgress(1.0f);
        this.V = -1;
    }

    @Override
    public final void G(float f, float f2) {
        this.k0 = f2;
        this.d0++;
        e0(f);
        j0();
    }

    @Override
    public final void H() {
        this.k0 = 0.0f;
        this.K.removeCallbacks(this.e0);
        if (this.c0 == null) {
            if (this.a0 && this.d0 == 0) {
                p0();
            } else {
                this.a0 = false;
                e0(1.0f);
            }
        }
        this.h0 = this.d.x0();
        j0();
        x0();
    }

    @Override
    public final void I(boolean z) {
        float translationY;
        float f;
        boolean z2;
        this.h0 = z;
        j22 j22Var = this.d;
        int i = j22Var.b0;
        if (i < 0) {
            i = j22Var.T.g;
        }
        this.k0 = Math.max(0, i - j22Var.T.e) - j22Var.o3.a;
        int g0 = g0();
        int i2 = this.V;
        hn9 hn9Var = this.K;
        if (i2 >= 0 && !this.a0) {
            translationY = i2;
        } else {
            translationY = g0 + hn9Var.getTranslationY();
        }
        float f2 = 0.0f;
        if (hn9Var.getChildCount() > 0) {
            f = translationY - g0;
        } else {
            f = 0.0f;
        }
        this.W = f;
        this.b0 = z;
        if (f != 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a0 = z2;
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            this.c0 = null;
            valueAnimator.cancel();
        }
        if (!z) {
            f2 = 1.0f;
        }
        e0(f2);
        this.d0 = 0;
        if (this.a0) {
            m82 m82Var = this.e0;
            hn9Var.removeCallbacks(m82Var);
            hn9Var.postOnAnimation(m82Var);
        }
        j0();
        if (z && this.O && !this.P) {
            h0(false);
        }
        x0();
    }

    @Override
    public final void N(int i, int i2) {
        int M;
        int i3;
        int i4;
        int i5;
        ix5 ix5Var;
        boolean z = this.h0;
        j22 j22Var = this.d;
        boolean x0 = j22Var.x0();
        this.h0 = x0;
        if (!x0 && z && (ix5Var = this.T) != null) {
            ix5Var.v();
            this.T = null;
        }
        if (!this.h0 && this.Q <= gl.M(20.0f)) {
            if (j22Var.l()) {
                i5 = (int) (i2 / 3.5f);
            } else {
                i5 = (i2 / 5) << 1;
            }
            M = i5 - gl.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            j22Var.J = true;
        } else {
            M = gl.M(52.0f);
            j22Var.J = false;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + j22Var.T.c + M;
        hn9 hn9Var = this.K;
        if (!hn9Var.m3() && !this.O && j22Var.b2) {
            i3 = gl.M(62.0f);
        } else {
            i3 = 0;
        }
        if (!this.h0 && this.Q <= 0) {
            i4 = j22Var.T.e;
        } else {
            i4 = 0;
        }
        int v = mm9.v(110.0f, i4, i3) + this.Q;
        if (hn9Var.getPaddingTop() != currentActionBarHeight || hn9Var.getPaddingBottom() != v) {
            this.j0 = true;
            hn9Var.w1(0, currentActionBarHeight, 0, v);
            this.j0 = false;
        }
        x0();
    }

    @Override
    public final void S() {
        this.V = -1;
    }

    @Override
    public final void T(x12 x12Var) {
        this.d.g2.setTitle("");
        this.K.g3.O(false);
        r0(false);
        post(new m82(this, (byte) 5));
    }

    @Override
    public final void V() {
        this.K.C0(0);
    }

    @Override
    public final boolean W(boolean z, int i, int i2, long j, boolean z2) {
        a87 a87Var;
        dv1 dv1Var;
        x9a x9aVar;
        long j2;
        a87 a87Var2;
        as1 as1Var;
        mz1 mz1Var;
        as1 as1Var2;
        int i3 = this.J;
        boolean D4 = fg7.s1(i3).D4();
        hn9 hn9Var = this.K;
        if (!D4 && !bgc.h(i3).p() && mo9.d(hn9Var.t3, hn9Var.u3)) {
            ql9.q0(this.c, getContext(), new o82(hn9Var, (byte) 0), new m82(this, (byte) 2));
            return false;
        }
        if (hn9Var.m3() && !hn9Var.o3()) {
            if (!hn9Var.O3()) {
                mn9 mn9Var = this.L;
                if (mn9Var != null) {
                    mn9Var.setSendEnabled(hn9Var.O3());
                    return false;
                }
            } else {
                boolean D42 = fg7.s1(i3).D4();
                j22 j22Var = this.d;
                if (!D42) {
                    e eVar = j22Var.k1;
                    if ((eVar instanceof ov1) && (as1Var2 = ((ov1) eVar).a0) != null) {
                        as1Var2.D1(mo9.g(hn9Var.t3), z, i, i2);
                        j22Var.W(true);
                        return true;
                    }
                } else {
                    ArrayList b3 = hn9Var.b3();
                    if (!b3.isEmpty()) {
                        ArrayList D2 = hn9Var.D2();
                        ArrayList A2 = hn9Var.A2();
                        ArrayList a = lo9.a(i3, b3);
                        e eVar2 = j22Var.k1;
                        if (eVar2 instanceof ov1) {
                            ov1 ov1Var = (ov1) eVar2;
                            a87 a87Var3 = ov1Var.F5;
                            a87 a87Var4 = ov1Var.m4;
                            dv1 dv1Var2 = ov1Var.D5;
                            long i7 = ov1Var.i7();
                            x9aVar = ov1Var.W6();
                            a87Var = a87Var4;
                            dv1Var = dv1Var2;
                            j2 = i7;
                            a87Var2 = a87Var3;
                        } else {
                            a87Var = null;
                            dv1Var = null;
                            x9aVar = null;
                            j2 = 0;
                            a87Var2 = null;
                        }
                        nca.Q(k5.a(j22Var.N2), b3, D2, A2, a, j22Var.k0(), a87Var2, a87Var, dv1Var, z, i, i2, x9aVar, j, j2, 0L);
                        e eVar3 = j22Var.k1;
                        if ((eVar3 instanceof ov1) && (as1Var = ((ov1) eVar3).a0) != null && (mz1Var = as1Var.O3) != null) {
                            mz1Var.w(null, z, i, i2, 0L);
                        }
                        j22Var.W(true);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final boolean X() {
        return !this.K.m3();
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void d0(ix5 ix5Var, xk0 xk0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, ix5 ix5Var2) {
        boolean z;
        if (xk0Var != null && xk0Var.b.getClass() == pageBlock.getClass()) {
            z = true;
        } else {
            z = false;
        }
        ix5Var.i(z, i, null, str, new po1(this, xk0Var, pageBlock, ix5Var2, (byte) 7));
        ix5Var.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        ix5Var.B().a.setTextSize(1, i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.i5) {
            v0();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        hn9 hn9Var = this.K;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.k1 instanceof ov1) && hn9Var.s2() && l0()) {
                et2.u(null, 2131745722, new p31(this.L, this.c), 2131623990, 36);
                return true;
            }
        } else if (!hn9Var.j3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int height;
        x34 x34Var;
        hn9 hn9Var = this.K;
        vm9 vm9Var = hn9Var.v3;
        prb prbVar = hn9Var.w3;
        if (!vm9Var.w() || !prbVar.onTouchEvent(motionEvent)) {
            if (this.P && (x34Var = this.N) != null) {
                height = (int) x34Var.getY();
            } else {
                height = getHeight() - this.Q;
            }
            int M = (height - gl.M(60.0f)) - this.g0;
            if (motionEvent.getAction() == 0 && this.O && motionEvent.getY() < M) {
                h0(false);
            }
            if ((motionEvent.getAction() != 0 || (motionEvent.getY() > gl.M(60.0f) && motionEvent.getY() < M)) && prbVar.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getY() < M && hn9Var.k3(motionEvent)) {
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public final void e0(float f) {
        if (this.c0 != null) {
            return;
        }
        if (!this.b0) {
            f = 1.0f - f;
        }
        setListTopProgress(f);
    }

    public final boolean f0() {
        hn9 hn9Var = this.K;
        if (hn9Var == null || !hn9Var.m3()) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = ve6.M0(2131753978, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.M0(2131753979, null);
        alertDialog$Builder.g(ve6.M0(2131751555, null), new ed(this) {
            public final w82 b;

            {
                this.b = this;
            }

            @Override
            public final void r(hd hdVar2, int i) {
                byte b = r2;
                w82 w82Var = this.b;
                switch (b) {
                    case 0:
                        w82Var.l0();
                        w82Var.d.dismiss();
                        return;
                    default:
                        w82Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.j(ve6.M0(2131745666, null), new ed(this) {
            public final w82 b;

            {
                this.b = this;
            }

            @Override
            public final void r(hd hdVar2, int i) {
                byte b = r2;
                w82 w82Var = this.b;
                switch (b) {
                    case 0:
                        w82Var.l0();
                        w82Var.d.dismiss();
                        return;
                    default:
                        w82Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    public final int g0() {
        hn9 hn9Var = this.K;
        if (hn9Var.getChildCount() <= 0) {
            return hn9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < hn9Var.getChildCount(); i2++) {
            View childAt = hn9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return hn9Var.getPaddingTop();
        }
        return i;
    }

    @Override
    public int getCurrentItemTop() {
        hn9 hn9Var = this.K;
        if (hn9Var.getChildCount() <= 0) {
            int paddingTop = hn9Var.getPaddingTop();
            this.U = paddingTop;
            hn9Var.setTopGlowOffset(paddingTop);
            return Integer.MAX_VALUE;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < hn9Var.getChildCount(); i2++) {
            View childAt = hn9Var.getChildAt(i2);
            int S = RecyclerView.S(childAt);
            if (S == 0) {
                z = true;
            }
            if (S >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        boolean z2 = this.a0;
        j22 j22Var = this.d;
        if (!z2 && hn9Var.getTranslationY() == 0.0f && !j22Var.k() && !j22Var.v3) {
            this.V = i;
        }
        int translationY = i + ((int) hn9Var.getTranslationY());
        hn9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - j22Var.T.c;
        int M = gl.M(7.0f);
        if (i3 < gl.M(7.0f) || !z) {
            i3 = M;
        }
        this.U = i3;
        return i3;
    }

    @Override
    public int getFirstOffset() {
        return gl.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getImeMode() {
        return 1;
    }

    @Override
    public int getListTopPadding() {
        int paddingTop = this.K.getPaddingTop();
        j22 j22Var = this.d;
        j22Var.getClass();
        return (paddingTop - j22Var.T.c) - a.getCurrentActionBarHeight();
    }

    public erb getTextSelectionHelper() {
        return this.K.getTextSelectionHelper();
    }

    public final void h0(boolean z) {
        if (this.P) {
            this.P = false;
            x34 x34Var = this.N;
            if (x34Var != null) {
                x34Var.r(false);
                if (!z) {
                    this.N.z();
                }
            }
        }
        this.R = null;
        x34 x34Var2 = this.N;
        if (x34Var2 != null) {
            x34Var2.setTranslationY(0.0f);
            this.N.setVisibility(8);
        }
        this.O = false;
        this.Q = 0;
        mn9 mn9Var = this.L;
        if (mn9Var != null) {
            mn9Var.setEmojiOpened(false);
        }
        r0(false);
        requestLayout();
    }

    public final void i0(ValueAnimator valueAnimator) {
        if (this.c0 == valueAnimator) {
            setListTopProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        hn9 hn9Var = this.K;
        arrayList.add(hn9Var);
        arrayList.add(hn9Var.getOverlayView());
    }

    public final void j0() {
        int i;
        int i2;
        float f;
        int i3;
        float f2;
        float f3;
        if (this.P) {
            i = gl.M(245.0f);
        } else {
            i = this.Q;
        }
        x34 x34Var = this.N;
        float f4 = 0.0f;
        if (x34Var != null) {
            if (this.O) {
                float f5 = this.Q - i;
                if (this.P) {
                    f3 = this.k0;
                } else {
                    f3 = 0.0f;
                }
                f2 = f5 + f3;
            } else {
                f2 = 0.0f;
            }
            x34Var.setTranslationY(f2);
        }
        mn9 mn9Var = this.L;
        if (mn9Var != null) {
            boolean z = this.O;
            if (z) {
                f = i;
            } else {
                if (!this.h0 && this.Q <= 0) {
                    i2 = this.d.T.e;
                } else {
                    i2 = 0;
                }
                f = i2;
            }
            if (!z || this.P) {
                f -= this.k0;
            }
            mn9Var.getBottomContainer().animate().cancel();
            mn9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.O;
            if (z2) {
                f4 = i;
            }
            if (!z2 || this.P) {
                f4 -= this.k0;
            }
            mn9Var.setBottomGradientTranslationY(-f4);
            if (this.i0 != this.g0) {
                ViewPropertyAnimator animate = mn9Var.getBottomInnerContainer().animate();
                this.i0 = this.g0;
                animate.translationY(-i3).setDuration(320L).setInterpolator(q53.h).start();
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0(int i, int i2) {
        j22 j22Var = this.d;
        if (j22Var.k1 == null) {
            return;
        }
        j22 j22Var2 = new j22(getContext(), j22Var.k1, false, false, true, this.c);
        j22Var2.d3 = new t82(this, j22Var2);
        j22Var2.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        j22Var2.X0(1, true);
        j22Var2.a0(i);
        j22Var2.v4 = new n82(this, j22Var2);
        j22Var2.Z0 = new n82(this, j22Var2);
        j22Var2.Y0 = new u82(this, j22Var2);
        j22Var2.v0();
        if (i2 != 0) {
            j22Var2.I0(i2);
        }
        j22Var2.u(true, false);
        j22Var2.show();
    }

    public final boolean l0() {
        e eVar = this.d.k1;
        if (eVar instanceof ov1) {
            ov1 ov1Var = (ov1) eVar;
            hn9 hn9Var = this.K;
            if (!hn9Var.s2()) {
                return false;
            }
            TL_iv.RichMessage k2 = hn9Var.k2();
            ov6.d0(k5.a(this.J).a).U1(ov1Var.a(), ov1Var.M5(ov1Var.F5), "", null, null, null, null, 0L, false, false, k2);
            as1 as1Var = ov1Var.a0;
            if (as1Var != null) {
                as1Var.setRichDraftPreview(k2);
                return true;
            }
            return true;
        }
        return false;
    }

    public final wk9 m0() {
        hn9 hn9Var = this.K;
        wk9 focusedEditTextOrNull = hn9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.R = focusedEditTextOrNull;
            this.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        wk9 wk9Var = this.R;
        if (wk9Var != null) {
            return wk9Var;
        }
        return hn9Var.R2();
    }

    public final int n0(wk9 wk9Var) {
        if (wk9Var == this.R && this.K.getFocusedEditTextOrNull() != wk9Var) {
            return Math.min(this.S, wk9Var.length());
        }
        return Math.max(0, wk9Var.getSelectionEnd());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.f(this.J).b(this, nr7.i5);
        v0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.J).n(this, nr7.i5);
    }

    public final void p0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ts1(this, (byte) 7));
        ofFloat.addListener(new n81(this, (byte) 21));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(q53.h);
        this.c0 = ofFloat;
        ofFloat.start();
    }

    @Override
    public final int q() {
        return 0;
    }

    public final void q0() {
        boolean z = this.O;
        j22 j22Var = this.d;
        hn9 hn9Var = this.K;
        if (z) {
            wk9 R2 = hn9Var.R2();
            if (R2 != null) {
                R2.O();
                j22Var.w(R2);
            }
            h0(true);
            return;
        }
        if (this.N == null) {
            x34 x34Var = new x34(j22Var.k1, true, false, false, getContext(), true, null, j22Var.y2, true, this.c, false, false);
            this.N = x34Var;
            x34Var.setVisibility(8);
            x34 x34Var2 = this.N;
            x34Var2.x2 = false;
            x34Var2.setBottomInset(j22Var.T.e);
            View view = this.N.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.N.setDelegate(new v82(this));
            addView(this.N, uxe.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.N.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.N.setLayoutParams(layoutParams);
        this.N.setTranslationY(0.0f);
        this.N.setVisibility(0);
        this.O = true;
        this.Q = emojiPanelHeight;
        wk9 R22 = hn9Var.R2();
        if (R22 != null) {
            j22Var.j(R22);
        }
        mn9 mn9Var = this.L;
        if (mn9Var != null) {
            mn9Var.setEmojiOpened(true);
        }
        r0(false);
        requestLayout();
    }

    @Override
    public final boolean r() {
        boolean z = this.P;
        if (z) {
            if (z) {
                this.P = false;
                x34 x34Var = this.N;
                if (x34Var != null) {
                    x34Var.r(false);
                    this.N.z();
                }
                j0();
                return false;
            }
        } else if (this.O) {
            h0(false);
            return false;
        } else if (!this.K.H2() && !f0()) {
            return true;
        }
        return false;
    }

    public final void r0(boolean z) {
        boolean z2;
        int i;
        int i2 = 0;
        if (!this.K.m3() && !this.O) {
            z2 = false;
        } else {
            z2 = true;
        }
        j22 j22Var = this.d;
        d12 d12Var = j22Var.B2;
        if (j22Var.w4 != z2) {
            j22Var.w4 = z2;
            if (j22Var.b2) {
                d12Var.animate().cancel();
                if (!z2) {
                    d12Var.setVisibility(0);
                }
                float f = 1.0f;
                float f2 = 0.0f;
                if (z) {
                    ViewPropertyAnimator animate = d12Var.animate();
                    if (z2) {
                        f = 0.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f);
                    if (z2) {
                        f2 = gl.M(48.0f);
                    }
                    alpha.translationY(f2).setDuration(180L).withEndAction(new t02(j22Var, z2, (byte) 2)).start();
                } else {
                    if (z2) {
                        f = 0.0f;
                    }
                    d12Var.setAlpha(f);
                    if (z2) {
                        f2 = gl.M(48.0f);
                    }
                    d12Var.setTranslationY(f2);
                    if (z2) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    d12Var.setVisibility(i);
                }
            }
        }
        if (!z2 && !j22Var.S0 && j22Var.b2) {
            i2 = gl.M(62.0f);
        }
        this.g0 = i2;
        j0();
        if (this.f0 == z2) {
            this.f0 = !z2;
            requestLayout();
        }
    }

    @Override
    public final void requestLayout() {
        if (this.j0) {
            return;
        }
        super.requestLayout();
    }

    public final void s0() {
        boolean z;
        int i = 0;
        if (!this.K.m3() && !this.O) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            j22 j22Var = this.d;
            if (!j22Var.S0 && j22Var.b2) {
                i = gl.M(62.0f);
            }
        }
        if (this.g0 != i) {
            this.g0 = i;
            j0();
        }
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }

    public final void t0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w82.t0():void");
    }

    public final void u0() {
        boolean z;
        float f;
        mn9 mn9Var = this.L;
        if (mn9Var != null) {
            hn9 hn9Var = this.K;
            boolean s2 = hn9Var.s2();
            ul9 ul9Var = hn9Var.R3;
            if (ul9Var != null && !ul9Var.c.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = mn9Var.r;
            ImageView imageView2 = mn9Var.n;
            imageView2.setEnabled(s2);
            float f2 = 0.35f;
            if (s2) {
                f = 1.0f;
            } else {
                f = 0.35f;
            }
            imageView2.setAlpha(f);
            imageView.setEnabled(z);
            if (z) {
                f2 = 1.0f;
            }
            imageView.setAlpha(f2);
        }
    }

    public final void v0() {
        boolean z;
        mn9 mn9Var = this.L;
        if (mn9Var != null) {
            int i = this.J;
            boolean z2 = false;
            if (!fg7.s1(i).D4() && !bgc.h(i).p()) {
                z = true;
            } else {
                z = false;
            }
            pz1 sendButton = mn9Var.getSendButton();
            if (z) {
                hn9 hn9Var = this.K;
                if (mo9.d(hn9Var.t3, hn9Var.u3)) {
                    z2 = true;
                }
            }
            sendButton.setLocked(z2);
            mn9Var.setPremiumLocked(z);
        }
    }

    @Override
    public final void w() {
        aa7 aa7Var = this.l0;
        if (aa7Var != null) {
            aa7Var.g();
            this.l0 = null;
        }
        t2c t2cVar = this.M;
        if (t2cVar != null) {
            t2cVar.a();
        }
        hn9 hn9Var = this.K;
        if (hn9Var != null) {
            hn9Var.x2();
        }
        x34 x34Var = this.N;
        if (x34Var != null) {
            x34Var.A();
        }
    }

    public final void w0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w82.w0():void");
    }

    @Override
    public final boolean x() {
        hn9 hn9Var = this.K;
        if (hn9Var != null) {
            hn9Var.x2();
            return false;
        }
        return false;
    }

    public final void x0() {
        mn9 mn9Var = this.L;
        if (mn9Var == null) {
            return;
        }
        j22 j22Var = this.d;
        int i = j22Var.T.c;
        j22Var.getClass();
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - gl.M(44.0f)) / 2) + i) - gl.M(8.0f);
        mn9Var.setTopButtonsOffset(currentActionBarHeight);
        mn9Var.setTopButtonsTranslationY(Math.max(0, (g0() + ((int) this.K.getTranslationY())) - currentActionBarHeight));
    }

    @Override
    public final boolean z() {
        if (!f0()) {
            return false;
        }
        return true;
    }
}
