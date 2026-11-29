package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Point;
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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class y82 extends g22 implements kp7 {
    public static final int[] R = {1, 2, 16, 8, 256, 4, 16384, 32768};
    public boolean E;
    public int F;
    public vi9 G;
    public int H;
    public bw5 I;
    public int J;
    public boolean K;
    public int L;
    public boolean M;
    public int N;
    public boolean O;
    public r87 P;
    public final n82 Q;
    public final int n;
    public final hl9 r;
    public final ml9 s;
    public ds2 w;
    public t34 x;
    public boolean y;

    public y82(int i, o22 o22Var, wqb wqbVar, Context context) {
        super(o22Var, wqbVar, context);
        u82 u82Var = new u82(this);
        this.K = true;
        this.Q = new n82(this, (byte) 3);
        this.n = i;
        this.h = true;
        this.f = true;
        hl9 hl9Var = new hl9(context, i, wqbVar, new nz6(this, wqbVar, false, (byte) 14));
        this.r = hl9Var;
        hl9Var.setAdaptiveLinkDialogs(false);
        hl9Var.setAllowTapAboveContent(false);
        addView(hl9Var, dve.e(-1, -1, 119));
        addView(hl9Var.getOverlayView(), dve.e(-1, -1, 119));
        hl9Var.D4();
        uj9 uj9Var = hl9Var.R3;
        if (uj9Var != null) {
            uj9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        ml9 ml9Var = new ml9(context, u82Var);
        this.s = ml9Var;
        ml9Var.setBackVisible(false);
        ml9Var.setTopGradientVisible(false);
        d0();
        addView(ml9Var, dve.e(-1, -1, 119));
        c0();
        e0();
        Z(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new r82(this, (byte) 0));
    }

    public static void W(Context context, final String str, final rfc rfcVar, wqb wqbVar) {
        String str2;
        my0 h = mk9.h(1, wqbVar, context, true);
        LinearLayout j = mk9.j(context, 1);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
        int L = hm.L(8.0f);
        int i = brb.G6;
        ShapeDrawable b0 = brb.b0(L, brb.p1(0.05f, brb.v0(i, wqbVar)));
        wrb K = asb.K(0.05f, i);
        imageView.setBackground(b0);
        asb.j(imageView, b0, K, null, wqbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        j.addView(horizontalScrollView, dve.t(-1, -2, 49, 12, 2, 12, 0));
        c61 i2 = yqb.i(24, wqbVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        no0 no0Var = new no0(strArr, horizontalScrollView, i2, zArr2, new c(strArr, (byte) 29), imageView, wqbVar, new int[]{6}, (byte) 2);
        final iv3 iv3Var = new iv3(context, nd6.M0(2131753969, null), true, false, -1, wqbVar);
        hv3 hv3Var = iv3Var.d;
        hv3Var.setImeOptions(6);
        hv3Var.setMaxLines(5);
        int L2 = hm.L(24.0f);
        int i3 = brb.d6;
        ShapeDrawable b02 = brb.b0(L2, brb.v0(i3, wqbVar));
        wrb M = asb.M(i3);
        iv3Var.setBackground(b02);
        asb.j(iv3Var, b02, M, null, wqbVar);
        iv3Var.setText(strArr[0]);
        hv3Var.addTextChangedListener(new qz(strArr, no0Var, false, (byte) 3));
        j.addView(iv3Var, dve.t(-1, -2, 55, 12, 8, 12, 0));
        i2.setText(nd6.M0(2131751287, null));
        j.addView(i2, dve.t(-1, 48, 55, 12, 12, 12, 12));
        no0Var.run();
        h.O = j;
        h.I0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                hv3 hv3Var2 = iv3.this.d;
                hv3Var2.clearFocus();
                hm.t1(hv3Var2);
                boolean[] zArr3 = zArr;
                if (!zArr3[0] && !zArr2[0]) {
                    String[] strArr2 = strArr;
                    if (!TextUtils.equals(str, strArr2[0])) {
                        zArr3[0] = true;
                        rfcVar.a(strArr2[0]);
                    }
                }
            }
        };
        h.show();
        int i4 = brb.a7;
        h.u0(i4);
        h.L(i4);
        i2.setOnClickListener(new ni(i2, zArr, rfcVar, strArr, h, (byte) 6));
        hm.d3(new l82(iv3Var, (byte) 0), 200L);
    }

    private int getEmojiPanelHeight() {
        String str;
        int Q = this.b.o3.Q();
        if (Q <= 0) {
            SharedPreferences e1 = ye7.e1();
            Point point = hm.q;
            if (point.x > point.y) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            Q = e1.getInt(str, hm.L(200.0f));
        }
        if (Q <= 0) {
            Q = hm.L(200.0f);
        }
        return Q + hm.n;
    }

    @Override
    public final void C(int r7, int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y82.C(int, int):void");
    }

    @Override
    public final void H(g22 g22Var) {
        this.b.U2.setTitle("");
        this.r.g3.O(false);
        Z(false);
        post(new n82(this, (byte) 4));
    }

    @Override
    public final void J() {
        this.r.A0(0);
    }

    @Override
    public final boolean K(boolean z, int i, int i2, long j, boolean z2) {
        s67 s67Var;
        ov1 ov1Var;
        u7a u7aVar;
        long j2;
        s67 s67Var2;
        ns1 ns1Var;
        xz1 xz1Var;
        ns1 ns1Var2;
        int i3 = this.n;
        boolean E4 = ye7.t1(i3).E4();
        hl9 hl9Var = this.r;
        if (!E4 && !aec.h(i3).p() && mm9.d(hl9Var.t3, hl9Var.u3)) {
            qj9.r0(this.a, getContext(), new p82(hl9Var, (byte) 0), new n82(this, (byte) 2));
            return false;
        }
        if (hl9Var.i3() && !hl9Var.k3()) {
            if (!hl9Var.K3()) {
                ml9 ml9Var = this.s;
                if (ml9Var != null) {
                    ml9Var.setSendEnabled(hl9Var.K3());
                    return false;
                }
            } else {
                boolean E42 = ye7.t1(i3).E4();
                o22 o22Var = this.b;
                if (!E42) {
                    e eVar = o22Var.Z1;
                    if ((eVar instanceof zv1) && (ns1Var2 = ((zv1) eVar).a0) != null) {
                        ns1Var2.F1(mm9.g(hl9Var.t3), z, i, i2);
                        o22Var.a(true);
                        return true;
                    }
                } else {
                    ArrayList X2 = hl9Var.X2();
                    if (!X2.isEmpty()) {
                        ArrayList z22 = hl9Var.z2();
                        ArrayList w2 = hl9Var.w2();
                        ArrayList a = lm9.a(i3, X2);
                        e eVar2 = o22Var.Z1;
                        if (eVar2 instanceof zv1) {
                            zv1 zv1Var = (zv1) eVar2;
                            s67 s67Var3 = zv1Var.F5;
                            s67 s67Var4 = zv1Var.m4;
                            ov1 ov1Var2 = zv1Var.D5;
                            long k7 = zv1Var.k7();
                            u7aVar = zv1Var.X6();
                            s67Var = s67Var4;
                            ov1Var = ov1Var2;
                            j2 = k7;
                            s67Var2 = s67Var3;
                        } else {
                            s67Var = null;
                            ov1Var = null;
                            u7aVar = null;
                            j2 = 0;
                            s67Var2 = null;
                        }
                        jaa.Q(k5.a(o22Var.G3), X2, z22, w2, a, o22Var.W0(), s67Var2, s67Var, ov1Var, z, i, i2, u7aVar, j, j2, 0L);
                        e eVar3 = o22Var.Z1;
                        if ((eVar3 instanceof zv1) && (ns1Var = ((zv1) eVar3).a0) != null && (xz1Var = ns1Var.O3) != null) {
                            xz1Var.w(null, z, i, i2, 0L);
                        }
                        o22Var.a(true);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final boolean M() {
        return !this.r.i3();
    }

    public final void O(bw5 bw5Var, ml0 ml0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, bw5 bw5Var2) {
        boolean z;
        if (ml0Var != null && ml0Var.b.getClass() == pageBlock.getClass()) {
            z = true;
        } else {
            z = false;
        }
        bw5Var.i(z, i, null, str, new bp1(this, ml0Var, pageBlock, bw5Var2, (byte) 7));
        bw5Var.z().a.setTypeface(hm.n1("fonts/mw_bold.ttf"));
        bw5Var.z().a.setTextSize(1, i2);
    }

    public final boolean P() {
        hl9 hl9Var = this.r;
        if (hl9Var == null || !hl9Var.i3()) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
        String M0 = nd6.M0(2131753954, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131753955, null);
        alertDialog$Builder.g(nd6.M0(2131751531, null), new fe(this) {
            public final y82 b;

            {
                this.b = this;
            }

            @Override
            public final void v(ie ieVar2, int i) {
                byte b = r2;
                y82 y82Var = this.b;
                switch (b) {
                    case 0:
                        y82Var.b.dismiss();
                        return;
                    default:
                        y82Var.T();
                        y82Var.b.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.j(nd6.M0(2131745642, null), new fe(this) {
            public final y82 b;

            {
                this.b = this;
            }

            @Override
            public final void v(ie ieVar2, int i) {
                byte b = r2;
                y82 y82Var = this.b;
                switch (b) {
                    case 0:
                        y82Var.b.dismiss();
                        return;
                    default:
                        y82Var.T();
                        y82Var.b.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    public final void Q(boolean z) {
        if (this.E) {
            this.E = false;
            t34 t34Var = this.x;
            if (t34Var != null) {
                t34Var.r(false);
                if (!z) {
                    this.x.y();
                }
            }
        }
        this.G = null;
        t34 t34Var2 = this.x;
        if (t34Var2 != null) {
            t34Var2.setTranslationY(0.0f);
            this.x.setVisibility(8);
        }
        this.y = false;
        this.F = 0;
        ml9 ml9Var = this.s;
        if (ml9Var != null) {
            ml9Var.setEmojiOpened(false);
        }
        Z(false);
        requestLayout();
    }

    public final void R() {
        int i;
        int i2;
        float f;
        int i3;
        float f2;
        float f3;
        if (this.E) {
            i = hm.L(245.0f);
        } else {
            i = this.F;
        }
        t34 t34Var = this.x;
        float f4 = 0.0f;
        o22 o22Var = this.b;
        if (t34Var != null) {
            if (this.y) {
                float f5 = this.F - i;
                if (this.E) {
                    f3 = -o22Var.i4;
                } else {
                    f3 = 0.0f;
                }
                f2 = f5 + f3;
            } else {
                f2 = 0.0f;
            }
            t34Var.setTranslationY(f2);
        }
        ml9 ml9Var = this.s;
        if (ml9Var != null) {
            boolean z = this.y;
            if (z) {
                f = i;
            } else {
                if (!this.M && this.F <= 0) {
                    i2 = hm.n;
                } else {
                    i2 = 0;
                }
                f = i2;
            }
            if (!z || this.E) {
                f += o22Var.i4;
            }
            ml9Var.getBottomContainer().animate().cancel();
            ml9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.y;
            if (z2) {
                f4 = i;
            }
            if (!z2 || this.E) {
                f4 += o22Var.i4;
            }
            ml9Var.setBottomGradientTranslationY(-f4);
            if (this.N != this.L) {
                ViewPropertyAnimator animate = ml9Var.getBottomInnerContainer().animate();
                this.N = this.L;
                animate.translationY(-i3).setDuration(320L).setInterpolator(r53.h).start();
            }
        }
    }

    public final void S(int i, int i2) {
        o22 o22Var = this.b;
        if (o22Var.Z1 == null) {
            return;
        }
        o22 o22Var2 = new o22(getContext(), o22Var.Z1, false, false, true, this.a);
        o22Var2.W3 = new v82(this, o22Var2);
        o22Var2.d2.getClass();
        ChatAttachAlertPhotoLayout.i0();
        o22Var2.u1(1, true);
        o22Var2.Q0(i);
        o22Var2.t4 = new o82(this, o22Var2);
        o22Var2.S1 = new o82(this, o22Var2);
        o22Var2.R1 = new w82(this, o22Var2);
        o22Var2.a1();
        if (i2 != 0) {
            o22Var2.k1(i2);
        }
        o22Var2.w0(true);
        o22Var2.show();
    }

    public final boolean T() {
        e eVar = this.b.Z1;
        if (eVar instanceof zv1) {
            zv1 zv1Var = (zv1) eVar;
            hl9 hl9Var = this.r;
            if (!hl9Var.o2()) {
                return false;
            }
            TL_iv.RichMessage g2 = hl9Var.g2();
            iu6.d0(k5.a(this.n).a).U1(zv1Var.a(), zv1Var.N5(zv1Var.F5), "", null, null, null, null, 0L, false, false, g2);
            ns1 ns1Var = zv1Var.a0;
            if (ns1Var != null) {
                ns1Var.setRichDraftPreview(g2);
                return true;
            }
            return true;
        }
        return false;
    }

    public final vi9 U() {
        hl9 hl9Var = this.r;
        vi9 focusedEditTextOrNull = hl9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.G = focusedEditTextOrNull;
            this.H = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        vi9 vi9Var = this.G;
        if (vi9Var != null) {
            return vi9Var;
        }
        return hl9Var.N2();
    }

    public final int V(vi9 vi9Var) {
        if (vi9Var == this.G && this.r.getFocusedEditTextOrNull() != vi9Var) {
            return Math.min(this.H, vi9Var.length());
        }
        return Math.max(0, vi9Var.getSelectionEnd());
    }

    public final void Y() {
        boolean z = this.y;
        hl9 hl9Var = this.r;
        if (z) {
            vi9 N2 = hl9Var.N2();
            if (N2 != null) {
                N2.O();
                hm.E3(N2);
            }
            Q(true);
            return;
        }
        if (this.x == null) {
            o22 o22Var = this.b;
            t34 t34Var = new t34(o22Var.Z1, true, false, false, getContext(), true, null, o22Var.o3, true, this.a, false, false);
            this.x = t34Var;
            t34Var.setVisibility(8);
            t34 t34Var2 = this.x;
            t34Var2.x2 = false;
            t34Var2.setBottomInset(hm.n);
            View view = this.x.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.x.setDelegate(new x82(this));
            addView(this.x, dve.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.x.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.x.setLayoutParams(layoutParams);
        this.x.setTranslationY(0.0f);
        this.x.setVisibility(0);
        this.y = true;
        this.F = emojiPanelHeight;
        vi9 N22 = hl9Var.N2();
        if (N22 != null) {
            hm.t1(N22);
        }
        ml9 ml9Var = this.s;
        if (ml9Var != null) {
            ml9Var.setEmojiOpened(true);
        }
        Z(false);
        requestLayout();
    }

    public final void Z(boolean z) {
        boolean z2;
        int i;
        int i2 = 0;
        if (!this.r.i3() && !this.y) {
            z2 = false;
        } else {
            z2 = true;
        }
        o22 o22Var = this.b;
        l12 l12Var = o22Var.u3;
        if (o22Var.u4 != z2) {
            o22Var.u4 = z2;
            if (o22Var.P2) {
                l12Var.animate().cancel();
                if (!z2) {
                    l12Var.setVisibility(0);
                }
                float f = 1.0f;
                float f2 = 0.0f;
                if (z) {
                    ViewPropertyAnimator animate = l12Var.animate();
                    if (z2) {
                        f = 0.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f);
                    if (z2) {
                        f2 = hm.L(48.0f);
                    }
                    alpha.translationY(f2).setDuration(180L).withEndAction(new g12(o22Var, z2, (byte) 3)).start();
                } else {
                    if (z2) {
                        f = 0.0f;
                    }
                    l12Var.setAlpha(f);
                    if (z2) {
                        f2 = hm.L(48.0f);
                    }
                    l12Var.setTranslationY(f2);
                    if (z2) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    l12Var.setVisibility(i);
                }
            }
        }
        if (!z2 && !o22Var.L1 && o22Var.P2) {
            i2 = hm.L(62.0f);
        }
        this.L = i2;
        R();
        if (this.K == z2) {
            this.K = !z2;
            requestLayout();
        }
    }

    public final void a0() {
        boolean z;
        int i = 0;
        if (!this.r.i3() && !this.y) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            o22 o22Var = this.b;
            if (!o22Var.L1 && o22Var.P2) {
                i = hm.L(62.0f);
            }
        }
        if (this.L != i) {
            this.L = i;
            R();
        }
    }

    public final void b0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y82.b0():void");
    }

    public final void c0() {
        boolean z;
        float f;
        ml9 ml9Var = this.s;
        if (ml9Var != null) {
            hl9 hl9Var = this.r;
            boolean o2 = hl9Var.o2();
            uj9 uj9Var = hl9Var.R3;
            if (uj9Var != null && !uj9Var.c.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = ml9Var.r;
            ImageView imageView2 = ml9Var.n;
            imageView2.setEnabled(o2);
            float f2 = 0.35f;
            if (o2) {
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

    public final void d0() {
        boolean z;
        ml9 ml9Var = this.s;
        if (ml9Var != null) {
            int i = this.n;
            boolean z2 = false;
            if (!ye7.t1(i).E4() && !aec.h(i).p()) {
                z = true;
            } else {
                z = false;
            }
            a02 sendButton = ml9Var.getSendButton();
            if (z) {
                hl9 hl9Var = this.r;
                if (mm9.d(hl9Var.t3, hl9Var.u3)) {
                    z2 = true;
                }
            }
            sendButton.setLocked(z2);
            ml9Var.setPremiumLocked(z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.i5) {
            d0();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        hl9 hl9Var = this.r;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.b.Z1 instanceof zv1) && hl9Var.o2() && T()) {
                ht2.v(null, 2131745698, new d41(this.s, this.a), 2131623990, 36);
                return true;
            }
        } else if (!hl9Var.f3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int height;
        t34 t34Var;
        hl9 hl9Var = this.r;
        vk9 vk9Var = hl9Var.v3;
        npb npbVar = hl9Var.w3;
        if (!vk9Var.w() || !npbVar.onTouchEvent(motionEvent)) {
            if (this.E && (t34Var = this.x) != null) {
                height = (int) t34Var.getY();
            } else {
                height = getHeight() - this.F;
            }
            int L = (height - hm.L(60.0f)) - this.L;
            if (motionEvent.getAction() == 0 && this.y && motionEvent.getY() < L) {
                Q(false);
            }
            if ((motionEvent.getAction() != 0 || (motionEvent.getY() > hm.L(60.0f) && motionEvent.getY() < L)) && npbVar.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getY() < L && hl9Var.g3(motionEvent)) {
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override
    public final boolean e() {
        return true;
    }

    public final void e0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y82.e0():void");
    }

    public final void f0() {
        int i;
        ml9 ml9Var = this.s;
        if (ml9Var == null) {
            return;
        }
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - hm.L(44.0f)) / 2) + hm.m) - hm.L(8.0f);
        hl9 hl9Var = this.r;
        if (hl9Var.getChildCount() <= 0) {
            i = hl9Var.getPaddingTop();
        } else {
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < hl9Var.getChildCount(); i3++) {
                View childAt = hl9Var.getChildAt(i3);
                if (RecyclerView.S(childAt) >= 0 && childAt.getTop() < i2) {
                    i2 = childAt.getTop();
                }
            }
            if (i2 == Integer.MAX_VALUE) {
                i = hl9Var.getPaddingTop();
            } else {
                i = i2;
            }
        }
        ml9Var.setTopButtonsOffset(Math.max(currentActionBarHeight, i));
    }

    @Override
    public int getCurrentItemTop() {
        hl9 hl9Var = this.r;
        if (hl9Var.getChildCount() <= 0) {
            int paddingTop = hl9Var.getPaddingTop();
            this.J = paddingTop;
            hl9Var.setTopGlowOffset(paddingTop);
            return Integer.MAX_VALUE;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < hl9Var.getChildCount(); i2++) {
            View childAt = hl9Var.getChildAt(i2);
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
        hl9Var.setTopGlowOffset(Math.max(0, i));
        int i3 = i - hm.m;
        int L = hm.L(7.0f);
        if (i3 < hm.L(7.0f) || !z) {
            i3 = L;
        }
        this.J = i3;
        return i3;
    }

    @Override
    public int getFirstOffset() {
        return hm.L(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return (this.r.getPaddingTop() - hm.m) - a.getCurrentActionBarHeight();
    }

    public cpb getTextSelectionHelper() {
        return this.r.getTextSelectionHelper();
    }

    @Override
    public final int j() {
        return 0;
    }

    @Override
    public final boolean k() {
        boolean z = this.E;
        if (z) {
            if (z) {
                this.E = false;
                t34 t34Var = this.x;
                if (t34Var != null) {
                    t34Var.r(false);
                    this.x.y();
                }
                R();
                return false;
            }
        } else if (this.y) {
            Q(false);
            return false;
        } else if (!this.r.D2() && !P()) {
            return true;
        }
        return false;
    }

    @Override
    public final void m(float f) {
        R();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.n).b(this, op7.i5);
        d0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.n).n(this, op7.i5);
    }

    @Override
    public final void p() {
        r87 r87Var = this.P;
        if (r87Var != null) {
            r87Var.g();
            this.P = null;
        }
        ds2 ds2Var = this.w;
        if (ds2Var != null) {
            ds2Var.m();
        }
        hl9 hl9Var = this.r;
        if (hl9Var != null) {
            hl9Var.t2();
        }
        t34 t34Var = this.x;
        if (t34Var != null) {
            t34Var.z();
        }
    }

    @Override
    public final boolean q() {
        hl9 hl9Var = this.r;
        if (hl9Var != null) {
            hl9Var.t2();
            return false;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.O) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final boolean s() {
        if (!P()) {
            return false;
        }
        return true;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
        invalidate();
    }

    @Override
    public final void u() {
        ds2 ds2Var = this.w;
        if (ds2Var != null) {
            ds2Var.m();
        }
        if (this.y) {
            Q(false);
        }
    }

    @Override
    public final void y() {
        boolean z;
        if (this.b.o3.Q() > hm.L(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.M = z;
        R();
        f0();
    }

    @Override
    public final void z(int i, boolean z) {
        this.M = z;
        R();
        if (z && this.y && !this.E) {
            Q(false);
        }
        f0();
    }

    @Override
    public final void t() {
    }
}
