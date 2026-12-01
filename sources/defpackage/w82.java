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
public final class w82 extends x12 implements gr7 {
    public static final int[] n0 = {1, 2, 16, 8, 256, 4, 16384, 32768};
    public final int J;
    public final en9 K;
    public final jn9 L;
    public q2c M;
    public w34 N;
    public boolean O;
    public boolean P;
    public int Q;
    public tk9 R;
    public int S;
    public hx5 T;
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
    public z97 l0;
    public final m82 m0;

    public w82(int i, j22 j22Var, vsb vsbVar, Context context) {
        super(j22Var, vsbVar, context);
        s82 s82Var = new s82(this);
        this.V = -1;
        this.e0 = new m82(this, (byte) 3);
        this.f0 = true;
        this.m0 = new m82(this, (byte) 4);
        this.J = i;
        this.r = true;
        this.n = true;
        en9 en9Var = new en9(context, i, vsbVar, new t07(this, vsbVar, (byte) 14));
        this.K = en9Var;
        en9Var.setAdaptiveLinkDialogs(false);
        en9Var.setAllowTapAboveContent(false);
        addView(en9Var, rxe.e(-1, -1, 119));
        addView(en9Var.getOverlayView(), rxe.e(-1, -1, 119));
        a(en9Var);
        en9Var.H4();
        rl9 rl9Var = en9Var.R3;
        if (rl9Var != null) {
            rl9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        jn9 jn9Var = new jn9(context, s82Var);
        this.L = jn9Var;
        jn9Var.setBackVisible(false);
        jn9Var.setTopGradientVisible(false);
        v0();
        addView(jn9Var, rxe.e(-1, -1, 119));
        jn9Var.setClipChildren(false);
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

    public static void o0(Context context, final String str, final phc phcVar, vsb vsbVar) {
        String str2;
        yx0 h = jm9.h(1, vsbVar, context, true);
        LinearLayout i = jm9.i(context, 1);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        int M = gl.M(8.0f);
        int i2 = zsb.G6;
        ShapeDrawable b0 = zsb.b0(M, zsb.p1(0.05f, zsb.v0(i2, vsbVar)));
        ttb K = xtb.K(0.05f, i2);
        imageView.setBackground(b0);
        xtb.j(imageView, b0, K, null, vsbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        i.addView(horizontalScrollView, rxe.t(-1, -2, 49, 12, 2, 12, 0));
        o51 i3 = ksb.i(24, vsbVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        yn0 yn0Var = new yn0(strArr, horizontalScrollView, i3, zArr2, new c(strArr, (byte) 29), imageView, vsbVar, new int[]{6}, (byte) 2);
        final hv3 hv3Var = new hv3(context, ue6.M0(2131753993, null), true, false, -1, vsbVar);
        gv3 gv3Var = hv3Var.d;
        gv3Var.setImeOptions(6);
        gv3Var.setMaxLines(5);
        int M2 = gl.M(24.0f);
        int i4 = zsb.d6;
        ShapeDrawable b02 = zsb.b0(M2, zsb.v0(i4, vsbVar));
        ttb M3 = xtb.M(i4);
        hv3Var.setBackground(b02);
        xtb.j(hv3Var, b02, M3, null, vsbVar);
        hv3Var.setText(strArr[0]);
        gv3Var.addTextChangedListener(new cz(strArr, yn0Var, false, (byte) 3));
        i.addView(hv3Var, rxe.t(-1, -2, 55, 12, 8, 12, 0));
        i3.setText(ue6.M0(2131751311, null));
        i.addView(i3, rxe.t(-1, 48, 55, 12, 12, 12, 12));
        yn0Var.run();
        h.N = i;
        h.G0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                gv3 gv3Var2 = hv3.this.d;
                gv3Var2.clearFocus();
                gl.u1(gv3Var2);
                boolean[] zArr3 = zArr;
                if (!zArr3[0] && !zArr2[0]) {
                    String[] strArr2 = strArr;
                    if (!TextUtils.equals(str, strArr2[0])) {
                        zArr3[0] = true;
                        phcVar.a(strArr2[0]);
                    }
                }
            }
        };
        h.show();
        int i5 = zsb.a7;
        h.p0(i5);
        h.I(i5);
        i3.setOnClickListener(new mh(i3, zArr, phcVar, strArr, h, (byte) 6));
        gl.e3(new k82(hv3Var, (byte) 0), 200L);
    }

    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.a0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.W;
        }
        en9 en9Var = this.K;
        if (en9Var.getTranslationY() != f2) {
            en9Var.setTranslationY(f2);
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
        q2c q2cVar = this.M;
        if (q2cVar != null) {
            q2cVar.a();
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
        en9 en9Var = this.K;
        if (i2 >= 0 && !this.a0) {
            translationY = i2;
        } else {
            translationY = g0 + en9Var.getTranslationY();
        }
        float f2 = 0.0f;
        if (en9Var.getChildCount() > 0) {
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
            en9Var.removeCallbacks(m82Var);
            en9Var.postOnAnimation(m82Var);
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
        hx5 hx5Var;
        boolean z = this.h0;
        j22 j22Var = this.d;
        boolean x0 = j22Var.x0();
        this.h0 = x0;
        if (!x0 && z && (hx5Var = this.T) != null) {
            hx5Var.v();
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
        en9 en9Var = this.K;
        if (!en9Var.m3() && !this.O && j22Var.b2) {
            i3 = gl.M(62.0f);
        } else {
            i3 = 0;
        }
        if (!this.h0 && this.Q <= 0) {
            i4 = j22Var.T.e;
        } else {
            i4 = 0;
        }
        int v = jm9.v(110.0f, i4, i3) + this.Q;
        if (en9Var.getPaddingTop() != currentActionBarHeight || en9Var.getPaddingBottom() != v) {
            this.j0 = true;
            en9Var.w1(0, currentActionBarHeight, 0, v);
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
        z77 z77Var;
        dv1 dv1Var;
        u9a u9aVar;
        long j2;
        z77 z77Var2;
        as1 as1Var;
        mz1 mz1Var;
        as1 as1Var2;
        int i3 = this.J;
        boolean D4 = fg7.s1(i3).D4();
        en9 en9Var = this.K;
        if (!D4 && !yfc.h(i3).p() && jo9.d(en9Var.t3, en9Var.u3)) {
            nl9.q0(this.c, getContext(), new o82(en9Var, (byte) 0), new m82(this, (byte) 2));
            return false;
        }
        if (en9Var.m3() && !en9Var.o3()) {
            if (!en9Var.O3()) {
                jn9 jn9Var = this.L;
                if (jn9Var != null) {
                    jn9Var.setSendEnabled(en9Var.O3());
                    return false;
                }
            } else {
                boolean D42 = fg7.s1(i3).D4();
                j22 j22Var = this.d;
                if (!D42) {
                    e eVar = j22Var.k1;
                    if ((eVar instanceof ov1) && (as1Var2 = ((ov1) eVar).a0) != null) {
                        as1Var2.D1(jo9.g(en9Var.t3), z, i, i2);
                        j22Var.W(true);
                        return true;
                    }
                } else {
                    ArrayList b3 = en9Var.b3();
                    if (!b3.isEmpty()) {
                        ArrayList D2 = en9Var.D2();
                        ArrayList A2 = en9Var.A2();
                        ArrayList a = io9.a(i3, b3);
                        e eVar2 = j22Var.k1;
                        if (eVar2 instanceof ov1) {
                            ov1 ov1Var = (ov1) eVar2;
                            z77 z77Var3 = ov1Var.F5;
                            z77 z77Var4 = ov1Var.m4;
                            dv1 dv1Var2 = ov1Var.D5;
                            long i7 = ov1Var.i7();
                            u9aVar = ov1Var.W6();
                            z77Var = z77Var4;
                            dv1Var = dv1Var2;
                            j2 = i7;
                            z77Var2 = z77Var3;
                        } else {
                            z77Var = null;
                            dv1Var = null;
                            u9aVar = null;
                            j2 = 0;
                            z77Var2 = null;
                        }
                        kca.Q(k5.a(j22Var.N2), b3, D2, A2, a, j22Var.k0(), z77Var2, z77Var, dv1Var, z, i, i2, u9aVar, j, j2, 0L);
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

    public final void d0(hx5 hx5Var, xk0 xk0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, hx5 hx5Var2) {
        boolean z;
        if (xk0Var != null && xk0Var.b.getClass() == pageBlock.getClass()) {
            z = true;
        } else {
            z = false;
        }
        hx5Var.i(z, i, null, str, new po1(this, xk0Var, pageBlock, hx5Var2, (byte) 7));
        hx5Var.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        hx5Var.B().a.setTextSize(1, i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == kr7.i5) {
            v0();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        en9 en9Var = this.K;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.k1 instanceof ov1) && en9Var.s2() && l0()) {
                et2.u(null, 2131745722, new p31(this.L, this.c), 2131623990, 36);
                return true;
            }
        } else if (!en9Var.j3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int height;
        w34 w34Var;
        en9 en9Var = this.K;
        sm9 sm9Var = en9Var.v3;
        mrb mrbVar = en9Var.w3;
        if (!sm9Var.w() || !mrbVar.onTouchEvent(motionEvent)) {
            if (this.P && (w34Var = this.N) != null) {
                height = (int) w34Var.getY();
            } else {
                height = getHeight() - this.Q;
            }
            int M = (height - gl.M(60.0f)) - this.g0;
            if (motionEvent.getAction() == 0 && this.O && motionEvent.getY() < M) {
                h0(false);
            }
            if ((motionEvent.getAction() != 0 || (motionEvent.getY() > gl.M(60.0f) && motionEvent.getY() < M)) && mrbVar.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getY() < M && en9Var.k3(motionEvent)) {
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
        en9 en9Var = this.K;
        if (en9Var == null || !en9Var.m3()) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = ue6.M0(2131753978, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131753979, null);
        alertDialog$Builder.g(ue6.M0(2131751555, null), new ed(this) {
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
        alertDialog$Builder.j(ue6.M0(2131745666, null), new ed(this) {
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
        en9 en9Var = this.K;
        if (en9Var.getChildCount() <= 0) {
            return en9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < en9Var.getChildCount(); i2++) {
            View childAt = en9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return en9Var.getPaddingTop();
        }
        return i;
    }

    @Override
    public int getCurrentItemTop() {
        en9 en9Var = this.K;
        if (en9Var.getChildCount() <= 0) {
            int paddingTop = en9Var.getPaddingTop();
            this.U = paddingTop;
            en9Var.setTopGlowOffset(paddingTop);
            return Integer.MAX_VALUE;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < en9Var.getChildCount(); i2++) {
            View childAt = en9Var.getChildAt(i2);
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
        if (!z2 && en9Var.getTranslationY() == 0.0f && !j22Var.k() && !j22Var.v3) {
            this.V = i;
        }
        int translationY = i + ((int) en9Var.getTranslationY());
        en9Var.setTopGlowOffset(Math.max(0, translationY));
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

    public brb getTextSelectionHelper() {
        return this.K.getTextSelectionHelper();
    }

    public final void h0(boolean z) {
        if (this.P) {
            this.P = false;
            w34 w34Var = this.N;
            if (w34Var != null) {
                w34Var.r(false);
                if (!z) {
                    this.N.z();
                }
            }
        }
        this.R = null;
        w34 w34Var2 = this.N;
        if (w34Var2 != null) {
            w34Var2.setTranslationY(0.0f);
            this.N.setVisibility(8);
        }
        this.O = false;
        this.Q = 0;
        jn9 jn9Var = this.L;
        if (jn9Var != null) {
            jn9Var.setEmojiOpened(false);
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
        en9 en9Var = this.K;
        arrayList.add(en9Var);
        arrayList.add(en9Var.getOverlayView());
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
        w34 w34Var = this.N;
        float f4 = 0.0f;
        if (w34Var != null) {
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
            w34Var.setTranslationY(f2);
        }
        jn9 jn9Var = this.L;
        if (jn9Var != null) {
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
            jn9Var.getBottomContainer().animate().cancel();
            jn9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.O;
            if (z2) {
                f4 = i;
            }
            if (!z2 || this.P) {
                f4 -= this.k0;
            }
            jn9Var.setBottomGradientTranslationY(-f4);
            if (this.i0 != this.g0) {
                ViewPropertyAnimator animate = jn9Var.getBottomInnerContainer().animate();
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
            en9 en9Var = this.K;
            if (!en9Var.s2()) {
                return false;
            }
            TL_iv.RichMessage k2 = en9Var.k2();
            nv6.d0(k5.a(this.J).a).U1(ov1Var.a(), ov1Var.M5(ov1Var.F5), "", null, null, null, null, 0L, false, false, k2);
            as1 as1Var = ov1Var.a0;
            if (as1Var != null) {
                as1Var.setRichDraftPreview(k2);
                return true;
            }
            return true;
        }
        return false;
    }

    public final tk9 m0() {
        en9 en9Var = this.K;
        tk9 focusedEditTextOrNull = en9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.R = focusedEditTextOrNull;
            this.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        tk9 tk9Var = this.R;
        if (tk9Var != null) {
            return tk9Var;
        }
        return en9Var.R2();
    }

    public final int n0(tk9 tk9Var) {
        if (tk9Var == this.R && this.K.getFocusedEditTextOrNull() != tk9Var) {
            return Math.min(this.S, tk9Var.length());
        }
        return Math.max(0, tk9Var.getSelectionEnd());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kr7.f(this.J).b(this, kr7.i5);
        v0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kr7.f(this.J).n(this, kr7.i5);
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
        en9 en9Var = this.K;
        if (z) {
            tk9 R2 = en9Var.R2();
            if (R2 != null) {
                R2.O();
                j22Var.w(R2);
            }
            h0(true);
            return;
        }
        if (this.N == null) {
            w34 w34Var = new w34(j22Var.k1, true, false, false, getContext(), true, null, j22Var.y2, true, this.c, false, false);
            this.N = w34Var;
            w34Var.setVisibility(8);
            w34 w34Var2 = this.N;
            w34Var2.x2 = false;
            w34Var2.setBottomInset(j22Var.T.e);
            View view = this.N.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.N.setDelegate(new v82(this));
            addView(this.N, rxe.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.N.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.N.setLayoutParams(layoutParams);
        this.N.setTranslationY(0.0f);
        this.N.setVisibility(0);
        this.O = true;
        this.Q = emojiPanelHeight;
        tk9 R22 = en9Var.R2();
        if (R22 != null) {
            j22Var.j(R22);
        }
        jn9 jn9Var = this.L;
        if (jn9Var != null) {
            jn9Var.setEmojiOpened(true);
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
                w34 w34Var = this.N;
                if (w34Var != null) {
                    w34Var.r(false);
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
        jn9 jn9Var = this.L;
        if (jn9Var != null) {
            en9 en9Var = this.K;
            boolean s2 = en9Var.s2();
            rl9 rl9Var = en9Var.R3;
            if (rl9Var != null && !rl9Var.c.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = jn9Var.r;
            ImageView imageView2 = jn9Var.n;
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
        jn9 jn9Var = this.L;
        if (jn9Var != null) {
            int i = this.J;
            boolean z2 = false;
            if (!fg7.s1(i).D4() && !yfc.h(i).p()) {
                z = true;
            } else {
                z = false;
            }
            pz1 sendButton = jn9Var.getSendButton();
            if (z) {
                en9 en9Var = this.K;
                if (jo9.d(en9Var.t3, en9Var.u3)) {
                    z2 = true;
                }
            }
            sendButton.setLocked(z2);
            jn9Var.setPremiumLocked(z);
        }
    }

    @Override
    public final void w() {
        z97 z97Var = this.l0;
        if (z97Var != null) {
            z97Var.g();
            this.l0 = null;
        }
        q2c q2cVar = this.M;
        if (q2cVar != null) {
            q2cVar.a();
        }
        en9 en9Var = this.K;
        if (en9Var != null) {
            en9Var.x2();
        }
        w34 w34Var = this.N;
        if (w34Var != null) {
            w34Var.A();
        }
    }

    public final void w0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w82.w0():void");
    }

    @Override
    public final boolean x() {
        en9 en9Var = this.K;
        if (en9Var != null) {
            en9Var.x2();
            return false;
        }
        return false;
    }

    public final void x0() {
        jn9 jn9Var = this.L;
        if (jn9Var == null) {
            return;
        }
        j22 j22Var = this.d;
        int i = j22Var.T.c;
        j22Var.getClass();
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - gl.M(44.0f)) / 2) + i) - gl.M(8.0f);
        jn9Var.setTopButtonsOffset(currentActionBarHeight);
        jn9Var.setTopButtonsTranslationY(Math.max(0, (g0() + ((int) this.K.getTranslationY())) - currentActionBarHeight));
    }

    @Override
    public final boolean z() {
        if (!f0()) {
            return false;
        }
        return true;
    }
}
