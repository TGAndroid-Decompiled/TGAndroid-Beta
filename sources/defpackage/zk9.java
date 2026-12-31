package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class zk9 extends e implements ss7 {
    public d79 A0;
    public wx5 B0;
    public wj3 C0;
    public o4f D0;
    public w34 E0;
    public boolean F0;
    public boolean G0;
    public RectF H;
    public int H0;
    public boolean I;
    public int I0;
    public final int[] J;
    public int J0;
    public int[] K;
    public boolean K0;
    public int[] L;
    public nk9 L0;
    public float M;
    public int M0;
    public wu1 N;
    public boolean N0;
    public Runnable O;
    public int O0;
    public Runnable P;
    public boolean P0;
    public boolean Q;
    public final Runnable Q0;
    public final ArrayList R;
    public ok9 R0;
    public tk9 S;
    public w97 S0;
    public om9 T;
    public ValueAnimator T0;
    public View U;
    public float U0;
    public View V;
    public gk9 V0;
    public FrameLayout W;
    public int W0;
    public ImageView X;
    public int X0;
    public LinearLayout Y;
    public int Y0;
    public ImageView Z;
    public boolean Z0;
    public final Editable a;
    public ImageView a0;
    public int a1;
    public final trc b;
    public FrameLayout b0;
    public int b1;
    public int c;
    public FrameLayout c0;
    public int c1;
    public int d;
    public FrameLayout d0;
    public boolean d1;
    public boolean e;
    public LinearLayout e0;
    public final String f;
    public jz1 f0;
    public ImageView g0;
    public CharSequence h;
    public ob4 h0;
    public LinearLayout i0;
    public final ArrayList j0;
    public ImageView k0;
    public nve l0;
    public LinearLayout m0;
    public CharSequence n;
    public uk9 n0;
    public int o0;
    public final ArrayList p0;
    public LinearLayout q0;
    public z77 r;
    public LinearLayout r0;
    public ma2 s;
    public LinearLayout s0;
    public vk9 t0;
    public vk9 u0;
    public vk9 v0;
    public xr1 w;
    public vk9 w0;
    public final Rect x;
    public vk9 x0;
    public cn0 y;
    public vk9 y0;
    public FrameLayout z0;

    public zk9(trc trcVar) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.J = new int[2];
        this.M = 1.0f;
        this.R = new ArrayList();
        this.j0 = new ArrayList();
        this.o0 = Integer.MAX_VALUE;
        this.p0 = new ArrayList();
        this.M0 = 0;
        this.O0 = -1;
        this.Q0 = new jk9(this, (byte) 0);
        this.b = trcVar;
    }

    public static String k0(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 7) {
                        if (i != 9) {
                            return null;
                        }
                        return rf6.M0(2131754864, null);
                    }
                    return rf6.M0(2131754859, null);
                }
                return rf6.M0(2131754850, null);
            }
            return rf6.M0(2131754855, null);
        }
        return rf6.M0(2131754849, null);
    }

    public static String m0(int i) {
        if (i == 1) {
            return rf6.M0(2131753626, null);
        }
        if (i == 2) {
            return rf6.M0(2131748729, null);
        }
        if (i == 16) {
            return rf6.M0(2131743302, null);
        }
        if (i == 8) {
            return rf6.M0(2131743850, null);
        }
        if (i == 256) {
            return rf6.M0(2131744680, null);
        }
        if (i == 4) {
            return rf6.M0(2131747951, null);
        }
        if (i == 65536) {
            return rf6.M0(2131748945, null);
        }
        if (i == 16384) {
            return rf6.M0(2131743838, null);
        }
        if (i != 32768) {
            return null;
        }
        return rf6.M0(2131743740, null);
    }

    public static void y0(wue wueVar, Context context, Runnable runnable, Runnable runnable2) {
        sy0 g = dd8.g(1, wueVar, context, false);
        LinearLayout j = dd8.j(context, 1);
        g.Q = j;
        ImageView m = of4.m(context, 2131231612);
        m.setScaleType(ImageView.ScaleType.CENTER);
        int M = pm.M(80.0f);
        int i = ave.xi;
        ShapeDrawable I = ave.I(M, ave.u0(i, wueVar));
        xve M2 = bwe.M(i);
        m.setBackground(I);
        bwe.j(m, I, M2, null, wueVar);
        j.addView(m, g2i.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(2131753994, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        int i2 = ave.A6;
        bwe.X(textView, i2, wueVar);
        TextView l = dd8.l(j, textView, g2i.t(-1, -2, 49, 25, 16, 25, 0), context);
        l.setText(pm.X2(rf6.M0(2131753995, null)));
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        bwe.X(l, i2, wueVar);
        j.addView(l, g2i.t(-1, -2, 49, 25, 11, 25, 0));
        k61 i3 = loa.i(24, wueVar, context, true);
        i3.setText(rf6.M0(2131753996, null));
        j.addView(i3, g2i.t(-1, 48, 49, 14, 31, 14, 0));
        k61 i4 = loa.i(24, wueVar, context, false);
        i4.setText(rf6.M0(2131753997, null));
        j.addView(i4, g2i.t(-1, 48, 49, 14, 2, 14, 6));
        g.show();
        i3.setOnClickListener(new kk9(g, runnable2, (byte) 0));
        i4.setOnClickListener(new kk9(g, runnable, (byte) 1));
    }

    public final gk9 A0() {
        gk9 focusedEditTextOrNull = this.T.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.V0 = focusedEditTextOrNull;
            this.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        gk9 gk9Var = this.V0;
        if (gk9Var != null) {
            return gk9Var;
        }
        return this.T.U2();
    }

    public final int B0(gk9 gk9Var) {
        if (gk9Var == this.V0 && this.T.getFocusedEditTextOrNull() != gk9Var) {
            return Math.min(this.W0, gk9Var.length());
        }
        return Math.max(0, gk9Var.getSelectionEnd());
    }

    public final void C0() {
        if (q0()) {
            Activity parentActivity = getParentActivity();
            om9 om9Var = this.T;
            Objects.requireNonNull(om9Var);
            y0(getResourceProvider(), parentActivity, new v72(om9Var, (byte) 0), new jk9(this, (byte) 4));
        } else if (p0()) {
            sk.I(getParentActivity(), this.N.a(), new fx6(this, (byte) 21), getResourceProvider());
        } else {
            D0(0, 0, true);
        }
    }

    public final void D0(final int i, final int i2, final boolean z) {
        xr1 xr1Var;
        vy1 vy1Var;
        if (q0()) {
            Activity parentActivity = getParentActivity();
            om9 om9Var = this.T;
            Objects.requireNonNull(om9Var);
            y0(getResourceProvider(), parentActivity, new v72(om9Var, (byte) 0), new jk9(this, (byte) 4));
        } else if (this.N != null && this.T.p3() && !this.T.r3()) {
            if (!this.T.R3()) {
                O0();
            } else if (!gg7.w1(this.currentAccount).I4()) {
                xr1 xr1Var2 = this.N.e0;
                if (xr1Var2 != null) {
                    this.Q = true;
                    Runnable runnable = this.O;
                    if (runnable != null) {
                        runnable.run();
                    }
                    xr1Var2.K1(tn9.g(this.T.w3), z, i, i2);
                    finishFragment();
                }
            } else {
                this.Q = true;
                final ArrayList e3 = this.T.e3();
                if (e3.isEmpty()) {
                    return;
                }
                final ArrayList G2 = this.T.G2();
                final ArrayList D2 = this.T.D2();
                final ArrayList a = sn9.a(this.currentAccount, e3);
                final long a2 = this.N.a();
                wu1 wu1Var = this.N;
                final z77 z77Var = wu1Var.K5;
                final z77 z77Var2 = wu1Var.q4;
                final nu1 nu1Var = wu1Var.I5;
                final long t7 = wu1Var.t7();
                final v8a h7 = this.N.h7();
                final z77 z77Var3 = this.r;
                ?? r0 = new Runnable() {
                    @Override
                    public final void run() {
                        zk9.this.t0(z77Var3, e3, G2, D2, a, a2, z77Var, z77Var2, nu1Var, z, i, i2, h7, t7);
                    }
                };
                Runnable runnable2 = this.O;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (z77Var3 == null && (xr1Var = this.N.e0) != null && (vy1Var = xr1Var.R3) != null) {
                    vy1Var.K(null, z, i, i2, 0L);
                }
                if (i != 0 && z77Var3 == null) {
                    this.R0 = r0;
                    finishFragment();
                    return;
                }
                r0.run();
                finishFragment();
            }
        }
    }

    public final void E0(boolean z) {
        ArrayList arrayList = this.p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vk9 vk9Var = (vk9) obj;
            if (((Integer) vk9Var.getTag()).intValue() == 1) {
                vk9Var.setEnabled(z);
            }
        }
    }

    public final void F0(boolean z, boolean z2) {
        vk9 vk9Var = this.u0;
        if (vk9Var != null) {
            vk9Var.setEnabled(z);
        }
        vk9 vk9Var2 = this.v0;
        if (vk9Var2 != null) {
            vk9Var2.setEnabled(z2);
        }
        vk9 vk9Var3 = this.w0;
        if (vk9Var3 != null) {
            vk9Var3.setEnabled(z);
        }
        vk9 vk9Var4 = this.x0;
        if (vk9Var4 != null) {
            vk9Var4.setEnabled(z);
        }
    }

    public final void H0(boolean z, boolean z2) {
        float f;
        int i;
        if (this.N0 != z || !z2) {
            this.N0 = z;
            if (z) {
                f = 1.15f;
            } else {
                f = 1.0f;
            }
            d79 d79Var = this.A0;
            if (z2) {
                d79Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(t43.h).start();
            } else {
                d79Var.animate().cancel();
                this.A0.setScaleX(f);
                this.A0.setScaleY(f);
            }
            d79 d79Var2 = this.A0;
            if (z) {
                i = ave.k7;
            } else {
                i = ave.A6;
            }
            bwe.s(d79Var2, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            a79 animatedDrawable = this.A0.getAnimatedDrawable();
            if (animatedDrawable != null) {
                if (z) {
                    if (animatedDrawable.e0 > 34) {
                        animatedDrawable.J(0, false, false);
                    }
                    animatedDrawable.L(33);
                } else {
                    animatedDrawable.L(0);
                }
                animatedDrawable.start();
            }
        }
    }

    public final void I0() {
        ma2 ma2Var = this.s;
        int[] iArr = this.J;
        ma2Var.getLocationInWindow(iArr);
        if (this.H == null) {
            this.H = new RectF();
        }
        RectF rectF = new RectF(this.y.getBounds());
        this.H = rectF;
        rectF.offset(iArr[0], iArr[1]);
        int[] iArr2 = this.K;
        if (iArr2 == null) {
            iArr2 = new int[2];
            this.K = iArr2;
        }
        this.w.getLocationInWindow(iArr2);
        int[] iArr3 = this.L;
        if (iArr3 == null) {
            iArr3 = new int[2];
            this.L = iArr3;
        }
        iArr3[0] = this.T.getPaddingLeft();
        this.L[1] = this.T.getPaddingTop();
        int[] iArr4 = this.L;
        iArr4[0] = (int) (iArr4[0] - (this.w.I0.getX() - pm.M(16.0f)));
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk9.J0():void");
    }

    public final void K0(int i, boolean z) {
        int i2;
        float f;
        float f2;
        float f3;
        float M;
        int i3;
        float f4;
        float f5;
        float f6;
        float M2;
        float f7;
        float f8;
        float f9;
        float f10;
        float M3;
        float f11;
        float f12;
        float f13;
        float M4;
        float f14;
        if (this.O0 == i) {
            return;
        }
        this.O0 = i;
        LinearLayout linearLayout = this.e0;
        int i4 = 0;
        float f15 = 0.0f;
        float f16 = 0.8f;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator animate = this.e0.animate();
            if (this.O0 == 0) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f8);
            if (this.O0 == 0) {
                f9 = 1.0f;
            } else {
                f9 = 0.8f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f9);
            if (this.O0 == 0) {
                f10 = 1.0f;
            } else {
                f10 = 0.8f;
            }
            ViewPropertyAnimator scaleY = scaleX.scaleY(f10);
            if (this.O0 == 0) {
                M3 = 0.0f;
            } else {
                M3 = pm.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).withEndAction(new jk9(this, (byte) 1)).start();
            this.l0.setVisibility(0);
            ViewPropertyAnimator animate2 = this.l0.animate();
            if (this.O0 == 1) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            ViewPropertyAnimator alpha2 = animate2.alpha(f11);
            if (this.O0 == 1) {
                f12 = 1.0f;
            } else {
                f12 = 0.8f;
            }
            ViewPropertyAnimator scaleX2 = alpha2.scaleX(f12);
            if (this.O0 == 1) {
                f13 = 1.0f;
            } else {
                f13 = 0.8f;
            }
            ViewPropertyAnimator scaleY2 = scaleX2.scaleY(f13);
            if (this.O0 == 1) {
                M4 = 0.0f;
            } else {
                M4 = pm.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(t43Var).withEndAction(new jk9(this, (byte) 2)).start();
            this.z0.setVisibility(0);
            ViewPropertyAnimator animate3 = this.z0.animate();
            if (this.O0 == 2) {
                f15 = 1.0f;
            }
            ViewPropertyAnimator alpha3 = animate3.alpha(f15);
            if (this.O0 == 2) {
                f14 = 1.0f;
            } else {
                f14 = 0.8f;
            }
            ViewPropertyAnimator scaleX3 = alpha3.scaleX(f14);
            if (this.O0 == 2) {
                f16 = 1.0f;
            }
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(t43Var).withEndAction(new jk9(this, (byte) 3)).start();
            return;
        }
        if (i == 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
        LinearLayout linearLayout2 = this.e0;
        if (i == 0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        linearLayout2.setAlpha(f);
        LinearLayout linearLayout3 = this.e0;
        if (i == 0) {
            f2 = 1.0f;
        } else {
            f2 = 0.8f;
        }
        linearLayout3.setScaleX(f2);
        LinearLayout linearLayout4 = this.e0;
        if (i == 0) {
            f3 = 1.0f;
        } else {
            f3 = 0.8f;
        }
        linearLayout4.setScaleY(f3);
        LinearLayout linearLayout5 = this.e0;
        if (i == 0) {
            M = 0.0f;
        } else {
            M = pm.M(30.0f);
        }
        linearLayout5.setTranslationY(M);
        nve nveVar = this.l0;
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        nveVar.setVisibility(i3);
        nve nveVar2 = this.l0;
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        nveVar2.setAlpha(f4);
        nve nveVar3 = this.l0;
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        nveVar3.setScaleX(f5);
        nve nveVar4 = this.l0;
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        nveVar4.setScaleY(f6);
        nve nveVar5 = this.l0;
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = pm.M(30.0f);
        }
        nveVar5.setTranslationY(M2);
        FrameLayout frameLayout = this.z0;
        if (i != 2) {
            i4 = 8;
        }
        frameLayout.setVisibility(i4);
        FrameLayout frameLayout2 = this.z0;
        if (i == 2) {
            f15 = 1.0f;
        }
        frameLayout2.setAlpha(f15);
        FrameLayout frameLayout3 = this.z0;
        if (i == 2) {
            f7 = 1.0f;
        } else {
            f7 = 0.8f;
        }
        frameLayout3.setScaleX(f7);
        FrameLayout frameLayout4 = this.z0;
        if (i == 2) {
            f16 = 1.0f;
        }
        frameLayout4.setScaleY(f16);
    }

    public final void L0() {
        boolean z;
        boolean z2;
        boolean g;
        boolean z3;
        boolean h;
        boolean z4;
        int max;
        int max2;
        boolean z5;
        boolean z6;
        boolean z7;
        gk9 gk9Var;
        int max3;
        boolean z8;
        boolean z9;
        ate textSelectionHelper = this.T.getTextSelectionHelper();
        ArrayList arrayList = this.p0;
        if (!arrayList.isEmpty() && textSelectionHelper != null && textSelectionHelper.w()) {
            vk9 vk9Var = this.y0;
            boolean z10 = false;
            if (vk9Var != null) {
                om9 om9Var = this.T;
                int[] M4 = om9Var.M4();
                if (M4 != null && om9Var.M3(M4[0], M4[1])) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                vk9Var.setSelected(z9);
            }
            boolean Q3 = this.T.Q3();
            om9 om9Var2 = this.T;
            if (Q3) {
                ate textSelectionHelper2 = om9Var2.getTextSelectionHelper();
                int i = textSelectionHelper2.p0;
                int i2 = textSelectionHelper2.q0;
                int i3 = textSelectionHelper2.t0;
                int i4 = textSelectionHelper2.r0;
                int i5 = textSelectionHelper2.u0;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    vk9 vk9Var2 = (vk9) obj;
                    vk9Var2.setSelected(this.T.P3(((Integer) vk9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
                }
                if (i2 == i3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    gk9Var = this.T.Z4(i, i2);
                } else {
                    gk9Var = null;
                }
                int max4 = Math.max(0, Math.min(i4, i5));
                if (gk9Var == null) {
                    max3 = 0;
                } else {
                    max3 = Math.max(0, Math.min(Math.max(i4, i5), gk9Var.length()));
                }
                vk9 vk9Var3 = this.u0;
                if (vk9Var3 != null) {
                    if (gk9Var != null && max4 < max3 && eq9.h(gk9Var.getText(), max4, max3)) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    vk9Var3.setSelected(z8);
                }
                vk9 vk9Var4 = this.w0;
                if (vk9Var4 != null) {
                    if (gk9Var != null && max4 < max3 && eq9.g(gk9Var.getText(), max4, max3)) {
                        z10 = true;
                    }
                    vk9Var4.setSelected(z10);
                }
                E0(true);
                F0(z7, this.T.p2());
            } else if (om9Var2.B3()) {
                ate textSelectionHelper3 = this.T.getTextSelectionHelper();
                gk9 x2 = this.T.x2(textSelectionHelper3.p0);
                int i7 = textSelectionHelper3.r0;
                int i8 = textSelectionHelper3.u0;
                if (x2 == null) {
                    max2 = 0;
                    max = 0;
                } else {
                    max = Math.max(0, Math.min(Math.min(i7, i8), x2.length()));
                    max2 = Math.max(0, Math.min(Math.max(i7, i8), x2.length()));
                }
                int size2 = arrayList.size();
                int i9 = 0;
                while (i9 < size2) {
                    Object obj2 = arrayList.get(i9);
                    i9++;
                    vk9 vk9Var5 = (vk9) obj2;
                    int intValue = ((Integer) vk9Var5.getTag()).intValue();
                    if (x2 != null && max < max2 && (x2.c(max, max2) & intValue) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    vk9Var5.setSelected(z6);
                }
                vk9 vk9Var6 = this.u0;
                if (vk9Var6 != null) {
                    if (x2 != null && max < max2 && eq9.h(x2.getText(), max, max2)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    vk9Var6.setSelected(z5);
                }
                vk9 vk9Var7 = this.w0;
                if (vk9Var7 != null) {
                    if (x2 != null && max < max2 && eq9.g(x2.getText(), max, max2)) {
                        z10 = true;
                    }
                    vk9Var7.setSelected(z10);
                }
                E0(true);
                F0(true, this.T.p2());
            } else {
                int i10 = textSelectionHelper.p0;
                int i11 = textSelectionHelper.s0;
                int i12 = textSelectionHelper.r0;
                int i13 = textSelectionHelper.u0;
                if (i10 >= 0 && i11 >= 0 && i11 >= i10 && i11 < this.T.A4.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int size3 = arrayList.size();
                int i14 = 0;
                while (i14 < size3) {
                    int i15 = i14 + 1;
                    vk9 vk9Var8 = (vk9) arrayList.get(i14);
                    int intValue2 = ((Integer) vk9Var8.getTag()).intValue();
                    if (z && this.T.O3(intValue2, i10, i12, i11, i13)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    vk9Var8.setSelected(z4);
                    i14 = i15;
                }
                E0(!this.T.N3());
                vk9 vk9Var9 = this.u0;
                if (vk9Var9 != null) {
                    if (z) {
                        Editable S4 = this.T.S4(i10, i12, i11, i13);
                        if (S4 == null) {
                            h = false;
                        } else {
                            h = eq9.h(S4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (h) {
                            z3 = true;
                            vk9Var9.setSelected(z3);
                        }
                    }
                    z3 = false;
                    vk9Var9.setSelected(z3);
                }
                vk9 vk9Var10 = this.w0;
                if (vk9Var10 != null) {
                    if (z) {
                        Editable S42 = this.T.S4(i10, i12, i11, i13);
                        if (S42 == null) {
                            g = false;
                        } else {
                            g = eq9.g(S42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (g) {
                            z2 = true;
                            vk9Var10.setSelected(z2);
                        }
                    }
                    z2 = false;
                    vk9Var10.setSelected(z2);
                }
                if (z && i10 == i11) {
                    z10 = true;
                }
                F0(z10, this.T.p2());
            }
        }
    }

    public final void M0() {
        boolean z;
        float f;
        boolean v2 = this.T.v2();
        dl9 dl9Var = this.T.U3;
        if (dl9Var != null && !dl9Var.c.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        ImageView imageView = this.Z;
        float f2 = 0.35f;
        if (imageView != null) {
            imageView.setEnabled(v2);
            ImageView imageView2 = this.Z;
            if (v2) {
                f = 1.0f;
            } else {
                f = 0.35f;
            }
            imageView2.setAlpha(f);
        }
        ImageView imageView3 = this.a0;
        if (imageView3 != null) {
            imageView3.setEnabled(z);
            ImageView imageView4 = this.a0;
            if (z) {
                f2 = 1.0f;
            }
            imageView4.setAlpha(f2);
        }
    }

    public final void N0() {
        boolean z;
        int i = 0;
        if (!gg7.w1(this.currentAccount).I4() && !zhf.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((vk9) obj).setPremiumLocked(z);
        }
    }

    public final void O0() {
        float f;
        if (this.C0 == null) {
            return;
        }
        boolean R3 = this.T.R3();
        this.C0.setEnabled(R3);
        ViewPropertyAnimator animate = this.C0.animate();
        if (R3) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        qp8.t(animate, f, 150L);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        ArrayList arrayList = this.R;
        arrayList.clear();
        this.S = new tk9(this, context);
        setHasOwnBackground(true);
        this.S.setFocusable(true);
        this.S.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.S.setDefaultFocusHighlightEnabled(false);
        }
        this.I0 = gg7.f1().getInt("kbd_height", pm.M(200.0f));
        this.J0 = gg7.f1().getInt("kbd_height_land3", pm.M(200.0f));
        ?? obj = new Object();
        this.L0 = obj;
        this.S.r.add(obj);
        om9 om9Var = new om9(context, this.currentAccount, getResourceProvider(), new je8(this, (byte) 12));
        this.T = om9Var;
        om9Var.setFileRefParentObject(this.r);
        this.S.addView(this.T, g2i.e(-1, -1, 119));
        this.S.addView(this.T.getOverlayView(), g2i.c(-1.0f, -1));
        trc trcVar = this.b;
        if (trcVar != null) {
            om9 om9Var2 = this.T;
            ArrayList arrayList2 = om9Var2.w3;
            om9Var2.v3 = trcVar;
            om9.b3(arrayList2, trcVar.blocks, om9Var2.x3);
            om9Var2.b4();
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                om9Var2.F4((hm0) arrayList2.get(i4));
            }
            om9Var2.j3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                om9 om9Var3 = this.T;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = om9Var3.x3;
                ArrayList arrayList3 = om9Var3.w3;
                if (!TextUtils.isEmpty(charSequence)) {
                    om9.b3(arrayList3, tn9.b(charSequence), hashMap);
                }
                arrayList3.addAll(om9Var3.G4(vm9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    om9.b3(arrayList3, tn9.b(charSequence2), hashMap);
                }
                om9Var3.b4();
                om9Var3.j3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.T.setInitialText(editable);
                }
            }
        }
        dl9 dl9Var = this.T.U3;
        if (dl9Var != null) {
            dl9Var.j();
        }
        View view = new View(context);
        this.U = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = ave.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i5), ave.q1(0.0f, getThemedColor(i5))}));
        this.S.addView(this.U, g2i.e(-1, 68, 55));
        View view2 = new View(context);
        this.V = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{ave.q1(0.0f, getThemedColor(i5)), getThemedColor(i5)}));
        this.S.addView(this.V, g2i.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setClipChildren(false);
        this.W.setClipToPadding(false);
        this.S.addView(this.W, g2i.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.X = imageView;
        imageView.setImageResource(2131231249);
        ImageView imageView2 = this.X;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.X;
        int themedColor = getThemedColor(i5);
        int themedColor2 = getThemedColor(i5);
        int i6 = ave.c6;
        imageView3.setBackground(new yk9(ave.X(themedColor, ave.s(themedColor2, getThemedColor(i6)), pm.M(22.0f), pm.M(22.0f))));
        ImageView imageView4 = this.X;
        int i7 = ave.A6;
        wue resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.s(imageView4, i7, resourceProvider, mode);
        u8i.a(this.X);
        this.X.setContentDescription(rf6.M0(2131754874, null));
        this.X.setOnClickListener(new ik9(this, (byte) 2));
        this.W.addView(this.X, g2i.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y = linearLayout;
        linearLayout.setOrientation(0);
        this.Y.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i5))));
        this.W.addView(this.Y, g2i.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.Z = imageView5;
        imageView5.setImageResource(2131231608);
        this.Z.setScaleType(scaleType);
        bwe.R(this.Z, ave.d0(getThemedColor(i6), 1, -1), null, bwe.M(i6), getResourceProvider());
        bwe.s(this.Z, i7, getResourceProvider(), mode);
        u8i.a(this.Z);
        this.Z.setContentDescription(rf6.M0(2131743300, null));
        this.Z.setOnClickListener(new ik9(this, (byte) 3));
        this.Y.addView(this.Z, g2i.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.a0 = imageView6;
        imageView6.setImageResource(2131231591);
        this.a0.setScaleType(scaleType);
        bwe.R(this.a0, ave.d0(getThemedColor(i6), 1, -1), null, bwe.M(i6), getResourceProvider());
        bwe.s(this.a0, i7, getResourceProvider(), mode);
        u8i.a(this.a0);
        this.a0.setContentDescription(rf6.M0(2131745873, null));
        this.a0.setOnClickListener(new ik9(this, (byte) 4));
        this.Y.addView(this.a0, g2i.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.c0 = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.c0.setClipToPadding(false);
        this.S.addView(this.c0, g2i.e(-1, 160, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.d0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.d0.setClipToPadding(false);
        this.c0.addView(this.d0, g2i.e(-1, 160, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.e0.setClipChildren(false);
        this.e0.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        this.d0.addView(this.e0, g2i.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.b0 = frameLayout4;
        this.d0.addView(frameLayout4, g2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.g0 = imageView7;
        imageView7.setImageDrawable(new sd(context));
        this.g0.setScaleType(scaleType);
        bwe.s(this.g0, i7, getResourceProvider(), mode);
        this.g0.setBackground(new yk9(ave.X(getThemedColor(i5), ave.s(getThemedColor(i5), getThemedColor(i6)), pm.M(22.0f), pm.M(22.0f))));
        this.e0.addView(this.g0, g2i.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        u8i.a(this.g0);
        this.g0.setContentDescription(rf6.M0(2131755003, null));
        this.g0.setOnClickListener(new ik9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i5))));
        frameLayout5.addView(frameLayout6, g2i.e(-2, 44, 81));
        ob4 ob4Var = new ob4(context, (byte) 1);
        this.h0 = ob4Var;
        ob4Var.setClipToOutline(true);
        this.h0.setOutlineProvider(new jk((byte) 12));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.i0 = linearLayout3;
        linearLayout3.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        this.i0.setOrientation(0);
        this.h0.addView(this.i0);
        frameLayout6.addView(this.h0, g2i.c(-1.0f, -1));
        jz1 jz1Var = new jz1(context, 24);
        this.f0 = jz1Var;
        jz1Var.setPadding(pm.M(7.0f), pm.M(7.0f), pm.M(7.0f), pm.M(7.0f));
        bwe.s(this.f0, i7, getResourceProvider(), mode);
        bwe.R(this.f0, ave.X(getThemedColor(i5), getThemedColor(i6), pm.M(20.0f), pm.M(20.0f)), bwe.M(i5), bwe.M(i6), getResourceProvider());
        this.f0.j(hz1.e, false);
        this.i0.addView(this.f0, g2i.r(38, 38, 16));
        u8i.a(this.f0);
        this.f0.setContentDescription(rf6.M0(2131754880, null));
        this.f0.setOnClickListener(new ik9(this, (byte) 6));
        e0(2131231605, 1, false).setOnClickListener(new su8(this, context, (byte) 7));
        e0(2131231577, 2, true).setOnClickListener(new ik9(this, (byte) 7));
        e0(2131231594, 4, true).setOnClickListener(new ik9(this, (byte) 8));
        e0(2131231579, 7, true).setOnClickListener(new ik9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.k0 = imageView8;
        imageView8.setImageResource(2131232520);
        this.k0.setScaleType(scaleType);
        bwe.s(this.k0, i7, getResourceProvider(), mode);
        bwe.R(this.k0, ave.X(getThemedColor(i5), getThemedColor(i6), pm.M(20.0f), pm.M(20.0f)), bwe.M(i5), bwe.M(i6), getResourceProvider());
        this.i0.addView(this.k0, g2i.t(38, 38, 16, 2, 0, 0, 0));
        u8i.a(this.k0);
        this.k0.setContentDescription(rf6.M0(2131754917, null));
        this.k0.setOnClickListener(new ik9(this, (byte) 11));
        this.e0.addView(frameLayout5, g2i.l(1.0f, 0, 44));
        nve nveVar = new nve((byte) 14, context, this);
        this.l0 = nveVar;
        nveVar.setOrientation(0);
        this.l0.setClipToPadding(false);
        this.l0.setClipChildren(false);
        this.l0.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        this.c0.addView(this.l0, g2i.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.z0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.z0.setClipToPadding(false);
        this.z0.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        this.c0.addView(this.z0, g2i.e(80, 60, 81));
        ?? imageView9 = new ImageView(context);
        this.A0 = imageView9;
        imageView9.f(2131624059, pm.M(16.0f), pm.M(16.0f), null);
        a79 animatedDrawable = this.A0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.A0.setScaleType(scaleType);
        bwe.s(this.A0, i7, getResourceProvider(), mode);
        this.A0.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i5))));
        this.z0.addView(this.A0, g2i.e(-1, -1, 119));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i5))));
        this.l0.addView(frameLayout8, g2i.c(44.0f, -2));
        uk9 uk9Var = new uk9(this, context);
        this.n0 = uk9Var;
        uk9Var.setHorizontalScrollBarEnabled(false);
        this.n0.setClipToOutline(true);
        this.n0.setOutlineProvider(new jk((byte) 13));
        frameLayout8.addView(this.n0, g2i.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.m0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.m0.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        this.n0.addView(this.m0, new FrameLayout.LayoutParams(-2, -1));
        f0(context, 2131231208, 1, false);
        f0(context, 2131231210, 2, false);
        f0(context, 2131231216, 16, false);
        f0(context, 2131231215, 8, false);
        f0(context, 2131231214, 256, false);
        f0(context, 2131231561, 4, false);
        f0(context, 2131231211, 65536, true);
        f0(context, 2131231592, 16384, true);
        f0(context, 2131231593, 32768, true);
        vk9 vk9Var = new vk9(2131231590, getResourceProvider(), context);
        this.y0 = vk9Var;
        vk9Var.setContentDescription(rf6.M0(2131745971, null));
        this.y0.setOnClickListener(new ik9(this, (byte) 12));
        LinearLayout linearLayout5 = this.m0;
        vk9 vk9Var2 = this.y0;
        if (linearLayout5.getChildCount() > 0) {
            i = 2;
        } else {
            i = 0;
        }
        linearLayout5.addView(vk9Var2, g2i.t(38, 38, 16, i, 0, 0, 0));
        vk9 vk9Var3 = new vk9(2131231558, getResourceProvider(), context);
        this.v0 = vk9Var3;
        vk9Var3.setContentDescription(rf6.M0(2131745539, null));
        this.v0.setOnClickListener(new ik9(this, (byte) 13));
        LinearLayout linearLayout6 = this.m0;
        vk9 vk9Var4 = this.v0;
        if (linearLayout6.getChildCount() > 0) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        linearLayout6.addView(vk9Var4, g2i.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.r0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.r0.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        this.r0.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i5))));
        this.l0.addView(this.r0, g2i.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        vk9 vk9Var5 = new vk9(2131231758, getResourceProvider(), context);
        this.u0 = vk9Var5;
        vk9Var5.setContentDescription(rf6.M0(2131751667, null));
        this.u0.setOnClickListener(new ik9(this, (byte) 14));
        this.r0.addView(this.u0, g2i.r(38, 38, 16));
        vk9 vk9Var6 = new vk9(2131232092, getResourceProvider(), context);
        this.w0 = vk9Var6;
        vk9Var6.setContentDescription(rf6.M0(2131754857, null));
        this.w0.setOnClickListener(new ik9(this, (byte) 15));
        this.r0.addView(this.w0, g2i.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.s0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.s0.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        this.s0.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i5))));
        this.l0.addView(this.s0, g2i.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        vk9 vk9Var7 = new vk9(2131231579, getResourceProvider(), context);
        this.x0 = vk9Var7;
        vk9Var7.d();
        arrayList.add(this.x0);
        this.x0.setContentDescription(rf6.M0(2131754859, null));
        this.x0.setOnClickListener(new ik9(this, (byte) 16));
        this.s0.addView(this.x0, g2i.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.q0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.q0.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        this.q0.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i5))));
        this.l0.addView(this.q0, 0, g2i.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        vk9 vk9Var8 = new vk9(0, getResourceProvider(), context);
        this.t0 = vk9Var8;
        vk9Var8.setImageDrawable(new sd(context));
        this.t0.setContentDescription(rf6.M0(2131755003, null));
        this.t0.setOnClickListener(new ik9(this, (byte) 0));
        this.q0.addView(this.t0, g2i.r(38, 38, 16));
        if (this.r != null) {
            i3 = 2131231511;
        } else if (p0()) {
            i3 = 2131231521;
        } else {
            i3 = 2131232725;
        }
        wj3 wj3Var = new wj3(this, context, i3, getResourceProvider());
        this.C0 = wj3Var;
        wj3Var.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(ave.Je))));
        u8i.a(this.C0);
        this.e0.addView(this.C0, g2i.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.C0.setContentDescription(rf6.M0(2131745163, null));
        this.C0.setOnClickListener(new ik9(this, (byte) 1));
        this.C0.setOnLongClickListener(new lu(this, (byte) 14));
        wj3 wj3Var2 = this.C0;
        if (wj3Var2 != null) {
            wj3Var2.setLocked(q0());
        }
        this.S.setPadding(0, pm.m, 0, 0);
        l0();
        K0(0, false);
        M0();
        this.S.getViewTreeObserver().addOnGlobalFocusChangeListener(new x72(this, (byte) 2));
        N0();
        if (this.e) {
            this.T.H2();
            this.e = false;
        }
        tk9 tk9Var = this.S;
        this.fragmentView = tk9Var;
        return tk9Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.o5) {
            wj3 wj3Var = this.C0;
            if (wj3Var != null) {
                wj3Var.setLocked(q0());
            }
            N0();
        }
    }

    public final vk9 e0(int i, int i2, boolean z) {
        int i3;
        vk9 vk9Var = new vk9(i, getResourceProvider(), this.i0.getContext());
        if (z) {
            vk9Var.d();
            this.R.add(vk9Var);
        }
        vk9Var.setTag(Integer.valueOf(i2));
        vk9Var.setContentDescription(k0(i2));
        this.j0.add(vk9Var);
        LinearLayout linearLayout = this.i0;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(vk9Var, g2i.t(38, 38, 16, i3, 0, 0, 0));
        return vk9Var;
    }

    public final void f0(Context context, int i, int i2, boolean z) {
        int i3;
        vk9 vk9Var = new vk9(i, getResourceProvider(), context);
        if (z) {
            vk9Var.d();
            this.R.add(vk9Var);
        }
        vk9Var.setTag(Integer.valueOf(i2));
        vk9Var.setContentDescription(m0(i2));
        vk9Var.setOnClickListener(new v0(this, i2, (byte) 24));
        this.p0.add(vk9Var);
        LinearLayout linearLayout = this.m0;
        if (linearLayout.getChildCount() > 0) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        linearLayout.addView(vk9Var, g2i.t(38, 38, 16, i3, 0, 0, 0));
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final void i0(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.T0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.T0 = null;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U0, f);
        this.T0 = ofFloat;
        ofFloat.addUpdateListener(new lk9(this, (byte) 1));
        this.T0.setInterpolator(t43.h);
        this.T0.setDuration(250L);
        this.T0.start();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        om9 om9Var = this.T;
        if (om9Var != null && om9Var.y3.w()) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0() {
        FrameLayout.LayoutParams layoutParams;
        int max;
        w34 w34Var = this.E0;
        if (w34Var != null && (layoutParams = (FrameLayout.LayoutParams) w34Var.getLayoutParams()) != null) {
            int n0 = n0();
            tk9 tk9Var = this.S;
            if (tk9Var == null) {
                max = n0();
            } else {
                max = Math.max(n0(), ((tk9Var.getMeasuredHeight() - this.S.getPaddingTop()) - pm.M(240.0f)) - this.X0);
            }
            int round = Math.round(((max - n0) * this.U0) + n0);
            if (layoutParams.height != round) {
                layoutParams.height = round;
                this.E0.setLayoutParams(layoutParams);
            }
        }
    }

    public final void l0() {
        FrameLayout.LayoutParams layoutParams;
        w34 w34Var = this.E0;
        if (w34Var != null && (layoutParams = (FrameLayout.LayoutParams) w34Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.X0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.E0.setLayoutParams(layoutParams);
            }
        }
        j0();
        int max = Math.max(Math.max(this.H0, this.X0), this.Y0);
        this.T.setPadding(0, pm.M(60.0f), 0, pm.M(110.0f) + max);
        om9 om9Var = this.T;
        int i3 = this.X0;
        int i4 = this.Y0;
        int i5 = this.H0;
        om9Var.Z3 = i3;
        om9Var.a4 = i4;
        om9Var.b4 = i5;
        int i6 = -max;
        this.c0.setTranslationY(i6);
        this.V.setTranslationY(i6 + this.X0);
    }

    public final int n0() {
        int i;
        Point point = pm.q;
        if (point.x > point.y) {
            i = this.J0;
        } else {
            i = this.I0;
        }
        if (i <= 0) {
            return pm.M(200.0f);
        }
        return i;
    }

    public final void o0(boolean z) {
        if (this.G0) {
            this.G0 = false;
            w34 w34Var = this.E0;
            if (w34Var != null) {
                w34Var.r(false);
                this.E0.y();
            }
        }
        ValueAnimator valueAnimator = this.T0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.T0 = null;
        }
        this.U0 = 0.0f;
        this.V0 = null;
        w34 w34Var2 = this.E0;
        if (w34Var2 != null) {
            w34Var2.setTranslationY(0.0f);
            this.E0.setVisibility(8);
        }
        if (this.F0 || this.H0 != 0) {
            this.F0 = false;
            this.H0 = 0;
            l0();
        }
        jz1 jz1Var = this.f0;
        if (jz1Var != null) {
            jz1Var.j(hz1.e, z);
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent != null && intent.getData() != null) {
                    om9 om9Var = this.T;
                    Uri data = intent.getData();
                    if (data == null) {
                        om9Var.getClass();
                        return;
                    } else if (om9Var.getContext() != null) {
                        Utilities.e.b(new cj9(om9Var, data, (byte) 1));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            } else if (i == 1 || i == 14) {
                if (intent != null && intent.getData() != null) {
                    this.T.i2(intent.getData());
                    return;
                }
                return;
            }
        }
        super.onActivityResultFragment(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        boolean z2 = this.G0;
        if (z2) {
            if (z2) {
                this.G0 = false;
                w34 w34Var = this.E0;
                if (w34Var != null) {
                    w34Var.r(false);
                    this.E0.y();
                }
                i0(false);
                return false;
            }
        } else if (this.F0) {
            o0(true);
            return false;
        } else if (!this.T.K2()) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        float f;
        if (!z && !this.Z0) {
            z0();
            this.Z0 = true;
        }
        if (!pm.S1() && this.s != null && this.w != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            ma2 ma2Var = this.s;
            this.y = ma2Var.r;
            ma2Var.e = false;
            ma2Var.invalidate();
            this.w.setAlpha(0.0f);
            this.w.s2.setVisibility(4);
            I0();
            float f2 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            this.M = f;
            if (!z) {
                f2 = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
            this.I = true;
            this.S.invalidate();
            ofFloat.addUpdateListener(new lk9(this, (byte) 0));
            ofFloat.addListener(new j68(this, runnable, (byte) 12));
            FrameLayout frameLayout = this.W;
            if (!z) {
                Property property = View.ALPHA;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, property, 0.0f);
                FrameLayout frameLayout2 = this.W;
                Property property2 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, property2, -pm.M(16.0f)), ObjectAnimator.ofFloat(this.d0, property, 0.0f), ObjectAnimator.ofFloat(this.d0, property2, pm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.U, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.V, property, 1.0f, 0.0f));
            } else {
                Property property3 = View.ALPHA;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, property3, 0.0f, 1.0f);
                FrameLayout frameLayout3 = this.W;
                Property property4 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, property4, -pm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.d0, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.d0, property4, pm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.U, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.V, property3, 0.0f, 1.0f));
            }
            animatorSet.setDuration(420L);
            animatorSet.setInterpolator(t43.h);
            this.S.post(new mu(animatorSet, (byte) 1));
            return animatorSet;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.o5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        nk9 nk9Var;
        ws7.f(this.currentAccount).n(this, ws7.o5);
        if (!this.Z0) {
            z0();
            this.Z0 = true;
        }
        ok9 ok9Var = this.R0;
        if (ok9Var != null) {
            this.R0 = null;
            pm.h3(ok9Var);
        }
        w97 w97Var = this.S0;
        if (w97Var != null) {
            w97Var.g();
            this.S0 = null;
        }
        om9 om9Var = this.T;
        if (om9Var != null) {
            om9Var.L2();
        }
        o4f o4fVar = this.D0;
        if (o4fVar != null) {
            o4fVar.b();
        }
        super.onFragmentDestroy();
        w34 w34Var = this.E0;
        if (w34Var != null) {
            w34Var.z();
        }
        tk9 tk9Var = this.S;
        if (tk9Var != null && (nk9Var = this.L0) != null) {
            tk9Var.r.remove(nk9Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.X0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
        layoutParams.height = pm.M(68.0f) + this.X0;
        this.V.setLayoutParams(layoutParams);
        l0();
    }

    @Override
    public final qbg onInsetsInternal(View view, qbg qbgVar) {
        boolean z;
        wx5 wx5Var;
        ut5 f = qbgVar.a.f(3);
        int i = qbgVar.a.f(8).d;
        this.Y0 = i;
        int i2 = i - f.d;
        boolean z2 = this.K0;
        if (i2 > pm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.K0 = z;
        if (z && i2 > pm.M(50.0f) && !pm.E && !pm.S1()) {
            Point point = pm.q;
            if (point.x > point.y) {
                this.J0 = i2;
                gg7.f1().edit().putInt("kbd_height_land3", this.J0).commit();
            } else {
                this.I0 = i2;
                gg7.f1().edit().putInt("kbd_height", this.I0).commit();
            }
        }
        if (this.K0 && !z2 && this.F0 && !this.G0) {
            o0(false);
        }
        if (!this.K0 && z2 && (wx5Var = this.B0) != null) {
            wx5Var.v();
            this.B0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return qbg.b;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = ave.X5;
            int themedColor = getThemedColor(i);
            int i2 = ave.c6;
            int themedColor2 = getThemedColor(i2);
            int i3 = ave.Je;
            int themedColor3 = getThemedColor(i3);
            if (!this.d1 || themedColor != this.a1 || themedColor2 != this.b1 || themedColor3 != this.c1) {
                this.d1 = true;
                this.a1 = themedColor;
                this.b1 = themedColor2;
                this.c1 = themedColor3;
                View view = this.U;
                if (view != null) {
                    view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), ave.q1(0.0f, getThemedColor(i))}));
                }
                View view2 = this.V;
                if (view2 != null) {
                    view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ave.q1(0.0f, getThemedColor(i)), getThemedColor(i)}));
                }
                ImageView imageView = this.X;
                if (imageView != null) {
                    imageView.setBackground(new yk9(ave.X(getThemedColor(i), ave.s(getThemedColor(i), getThemedColor(i2)), pm.M(22.0f), pm.M(22.0f))));
                }
                LinearLayout linearLayout = this.Y;
                if (linearLayout != null) {
                    linearLayout.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i))));
                }
                ImageView imageView2 = this.g0;
                if (imageView2 != null) {
                    imageView2.setBackground(new yk9(ave.X(getThemedColor(i), ave.s(getThemedColor(i), getThemedColor(i2)), pm.M(22.0f), pm.M(22.0f))));
                }
                d79 d79Var = this.A0;
                if (d79Var != null) {
                    d79Var.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout2 = this.r0;
                if (linearLayout2 != null) {
                    linearLayout2.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout3 = this.s0;
                if (linearLayout3 != null) {
                    linearLayout3.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout4 = this.q0;
                if (linearLayout4 != null) {
                    linearLayout4.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i))));
                }
                wj3 wj3Var = this.C0;
                if (wj3Var != null) {
                    wj3Var.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i3))));
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        om9 om9Var;
        int i;
        om9 om9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (om9Var2 = this.T) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (!om9Var2.d2(i, i2)) {
                om9Var2.post(new nl9(om9Var2, i, i2, (byte) 0));
            }
        } else if (z && !z2) {
            if ((this.b != null || this.f != null) && (om9Var = this.T) != null && !om9Var.f3()) {
                om9Var.post(new v72(om9Var, (byte) 5));
            }
        }
    }

    public final boolean p0() {
        wu1 wu1Var;
        if (this.r == null && (wu1Var = this.N) != null && wu1Var.f8()) {
            return true;
        }
        return false;
    }

    public final boolean q0() {
        if (!gg7.w1(this.currentAccount).I4() && !zhf.h(this.currentAccount).p()) {
            om9 om9Var = this.T;
            if (tn9.d(om9Var.w3, om9Var.x3)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r0(Context context, View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        float f;
        float f2;
        boolean z9;
        boolean z10;
        boolean z11;
        float f3;
        float f4;
        boolean z12;
        boolean z13;
        float f5;
        wx5 wx5Var = this.B0;
        if (wx5Var != null) {
            wx5Var.v();
            this.B0 = null;
        }
        if (!gg7.w1(this.currentAccount).I4() && !zhf.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        final hm0 V2 = this.T.V2();
        final wx5 L = wx5.L(this, view);
        L.h0 = true;
        wx5 M = L.M();
        M.b(2131231249, rf6.M0(2131753710, null), new po1(L, (byte) 7), false);
        M.k();
        if (V2 != null && (V2.b instanceof wkc)) {
            z2 = true;
        } else {
            z2 = false;
        }
        M.i(z2, 2131231568, null, rf6.M0(2131753983, null), new Runnable(this) {
            public final zk9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                wx5 wx5Var2 = L;
                hm0 hm0Var = V2;
                zk9 zk9Var = this.b;
                switch (b) {
                    case 0:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 1:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 2:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 3:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 4:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    default:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, oia.S0 + 2);
        if (V2 != null && (V2.b instanceof xkc)) {
            z3 = true;
        } else {
            z3 = false;
        }
        M.i(z3, 2131231569, null, rf6.M0(2131753982, null), new Runnable(this) {
            public final zk9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                wx5 wx5Var2 = L;
                hm0 hm0Var = V2;
                zk9 zk9Var = this.b;
                switch (b) {
                    case 0:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 1:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 2:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 3:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 4:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    default:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, oia.S0 + 1);
        if (V2 != null && (V2.b instanceof ykc)) {
            z4 = true;
        } else {
            z4 = false;
        }
        M.i(z4, 2131231570, null, rf6.M0(2131753981, null), new Runnable(this) {
            public final zk9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                wx5 wx5Var2 = L;
                hm0 hm0Var = V2;
                zk9 zk9Var = this.b;
                switch (b) {
                    case 0:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 1:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 2:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 3:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 4:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    default:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, oia.S0);
        if (V2 != null && (V2.b instanceof zkc)) {
            z5 = true;
        } else {
            z5 = false;
        }
        M.i(z5, 2131231571, null, rf6.M0(2131753980, null), new Runnable(this) {
            public final zk9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                wx5 wx5Var2 = L;
                hm0 hm0Var = V2;
                zk9 zk9Var = this.b;
                switch (b) {
                    case 0:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 1:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 2:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 3:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 4:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    default:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, oia.S0 - 1);
        if (V2 != null && (V2.b instanceof alc)) {
            z6 = true;
        } else {
            z6 = false;
        }
        M.i(z6, 2131231572, null, rf6.M0(2131753979, null), new Runnable(this) {
            public final zk9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                wx5 wx5Var2 = L;
                hm0 hm0Var = V2;
                zk9 zk9Var = this.b;
                switch (b) {
                    case 0:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 1:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 2:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 3:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 4:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    default:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, oia.S0 - 2);
        if (V2 != null && (V2.b instanceof blc)) {
            z7 = true;
        } else {
            z7 = false;
        }
        M.i(z7, 2131231573, null, rf6.M0(2131753978, null), new Runnable(this) {
            public final zk9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                wx5 wx5Var2 = L;
                hm0 hm0Var = V2;
                zk9 zk9Var = this.b;
                switch (b) {
                    case 0:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 1:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 2:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 3:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    case 4:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                    default:
                        zk9Var.T.h5(hm0Var, new TLObject());
                        wx5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, oia.S0 - 3);
        if (V2 != null && om9.H3(V2.b)) {
            z8 = true;
        } else {
            z8 = false;
        }
        xk9 xk9Var = new xk9(context, 2131231567);
        xk9Var.a(z);
        int i = ave.A8;
        xk9Var.d = i;
        L.i(z8, 0, xk9Var, rf6.M0(2131753984, null), new y20(L, M, (byte) 10));
        L.B().a.setTypeface(pm.o());
        c8 B = L.B();
        float f6 = 9.0f;
        if (rf6.a0) {
            f = 18.0f;
        } else {
            f = 9.0f;
        }
        int M2 = pm.M(f);
        if (rf6.a0) {
            f2 = 9.0f;
        } else {
            f2 = 18.0f;
        }
        B.setPadding(M2, 0, pm.M(f2), 0);
        if (V2 != null && (V2.b instanceof ilc)) {
            z9 = true;
        } else {
            z9 = false;
        }
        L.i(z9, 2131231606, null, rf6.M0(2131753941, null), new hk9(this, V2, (byte) 4));
        if (V2 != null && (V2.b instanceof dkc)) {
            z10 = true;
        } else {
            z10 = false;
        }
        L.i(z10, 2131231590, null, rf6.M0(2131753949, null), new hk9(this, V2, (byte) 5));
        if (V2 != null && (V2.b instanceof mlc)) {
            z11 = true;
        } else {
            z11 = false;
        }
        xk9 xk9Var2 = new xk9(context, 2131231589);
        xk9Var2.a(z);
        xk9Var2.d = i;
        L.i(z11, 0, xk9Var2, rf6.M0(2131753950, null), new hk9(this, V2, (byte) 1));
        c8 B2 = L.B();
        if (rf6.a0) {
            f3 = 18.0f;
        } else {
            f3 = 9.0f;
        }
        int M3 = pm.M(f3);
        if (rf6.a0) {
            f4 = 9.0f;
        } else {
            f4 = 18.0f;
        }
        B2.setPadding(M3, 0, pm.M(f4), 0);
        if (V2 != null && (V2.b instanceof llc)) {
            z12 = true;
        } else {
            z12 = false;
        }
        L.i(z12, 2131231561, null, rf6.M0(2131754008, null), new hk9(this, V2, (byte) 2));
        if (V2 != null && (V2.b instanceof tkc)) {
            z13 = true;
        } else {
            z13 = false;
        }
        xk9 xk9Var3 = new xk9(context, 2131231564);
        xk9Var3.a(z);
        xk9Var3.d = i;
        L.i(z13, 0, xk9Var3, rf6.M0(2131753985, null), new hk9(this, V2, (byte) 3));
        c8 B3 = L.B();
        if (rf6.a0) {
            f5 = 18.0f;
        } else {
            f5 = 9.0f;
        }
        int M4 = pm.M(f5);
        if (!rf6.a0) {
            f6 = 18.0f;
        }
        B3.setPadding(M4, 0, pm.M(f6), 0);
        L.c0();
        this.B0 = L;
    }

    public final void s0() {
        cm9 cm9Var = this.T.y3;
        if (cm9Var != null && cm9Var.w()) {
            v0();
            return;
        }
        new dj9(this.currentAccount, getResourceProvider(), new pk9(this, (byte) 0), getParentActivity()).show();
    }

    public final void t0(z77 z77Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, z77 z77Var2, z77 z77Var3, nu1 nu1Var, boolean z, int i, int i2, v8a v8aVar, long j2) {
        int i3 = this.currentAccount;
        if (z77Var != null) {
            l5 a = l5.a(i3);
            wu1 wu1Var = this.N;
            tq3 tq3Var = hba.M;
            if (arrayList.isEmpty()) {
                return;
            }
            trc trcVar = new trc();
            int i4 = 0;
            trcVar.rtl = false;
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                wjc wjcVar = (wjc) obj;
                if (wjcVar != null) {
                    trcVar.blocks.add(wjcVar);
                }
            }
            if (trcVar.blocks.isEmpty()) {
                return;
            }
            if (!arrayList2.isEmpty()) {
                trcVar.photos.addAll(arrayList2);
            }
            if (!arrayList3.isEmpty()) {
                trcVar.documents.addAll(arrayList3);
            }
            IdentityHashMap identityHashMap = new IdentityHashMap();
            ArrayList<wjc> arrayList5 = trcVar.blocks;
            int size2 = arrayList5.size();
            while (i4 < size2) {
                wjc wjcVar2 = arrayList5.get(i4);
                i4++;
                hba.j(wjcVar2, identityHashMap);
            }
            hba.B(a.a).u(z77Var, trcVar, arrayList4, wu1Var, false);
            return;
        }
        hba.Q(l5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, z77Var2, z77Var3, nu1Var, z, i, i2, v8aVar, 0L, j2, 0L);
    }

    public final void u0() {
        if (!zhf.h(this.currentAccount).p()) {
            showDialog(new gq8((e) this, 43, true));
        }
    }

    public final void v0() {
        fm9 l2 = this.T.l2();
        if (l2 != null) {
            trc a = l2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            a1 a1Var = new a1(getParentActivity(), getResourceProvider());
            a1Var.k1(a);
            a1Var.e2 = new af2(l2, (byte) 20);
            a1Var.show();
        }
    }

    public final boolean w0(View view) {
        int i;
        wu1 wu1Var = this.N;
        if (wu1Var != null && this.r == null && !wu1Var.f8() && this.T.p3() && !this.T.r3()) {
            if (!this.T.R3()) {
                O0();
                return false;
            }
            ArrayList<wjc> e3 = this.T.e3();
            if (!e3.isEmpty()) {
                w97 w97Var = this.S0;
                if (w97Var != null) {
                    w97Var.f(false);
                    this.S0 = null;
                }
                w97 w97Var2 = new w97(getParentActivity(), getResourceProvider());
                this.S0 = w97Var2;
                w97Var2.setOnDismissListener(new of8(this, (byte) 5));
                long a = this.N.a();
                z77 z77Var = this.N.K5;
                fac facVar = new fac();
                facVar.id = 0;
                facVar.out = true;
                facVar.peer_id = gg7.w1(this.currentAccount).C1(a);
                facVar.from_id = gg7.w1(this.currentAccount).C1(zhf.h(this.currentAccount).e());
                facVar.flags2 |= 8192;
                trc trcVar = new trc();
                facVar.rich_message = trcVar;
                trcVar.blocks = e3;
                trcVar.photos = this.T.G2();
                facVar.rich_message.documents = this.T.D2();
                if (z77Var != null && !z77Var.p) {
                    ihc ihcVar = new ihc();
                    ihcVar.flags |= 16;
                    ihcVar.reply_to_msg_id = z77Var.j1();
                    facVar.reply_to = ihcVar;
                }
                z77 z77Var2 = new z77(this.currentAccount, facVar, false, false);
                if (z77Var != null && !z77Var.p) {
                    z77Var2.C = z77Var;
                }
                z77Var2.B0 = true;
                z77Var2.d3 = Boolean.TRUE;
                z77Var2.o0(null);
                z77Var2.w1 = true;
                this.S0.r(zo6.t(z77Var2));
                this.C0.setScaleX(1.0f);
                this.C0.setScaleY(1.0f);
                bz1 s = this.S0.s(this.C0, true, new ik9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(ave.xi))));
                    w97 w97Var3 = this.S0;
                    int M = pm.M(44.0f);
                    w97Var3.s0 = true;
                    w97Var3.b0 = M;
                }
                wx5 K = wx5.K(this, this.C0);
                boolean D = iif.D(this.N.h());
                if (this.N.T4()) {
                    if (D) {
                        i = 2131745037;
                    } else {
                        i = 2131745388;
                    }
                    K.b(2131232092, rf6.M0(i, null), new uu(this, a, (byte) 29), false);
                    if (!D && a > 0) {
                        K.b(2131232279, rf6.M0(2131745109, null), new jk9(this, (byte) 5), false);
                    }
                }
                if (!D) {
                    K.b(2131231518, rf6.M0(2131745106, null), new jk9(this, (byte) 6), false);
                }
                K.b0();
                this.S0.q(K);
                this.S0.show();
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                return true;
            }
        }
        return false;
    }

    public final void x0(int i, int i2) {
        om9 om9Var = this.T;
        om9Var.n4 = om9Var.V2();
        s12 s12Var = new s12(getParentActivity(), this, false, false, true, getResourceProvider());
        s12Var.g3 = new k49(this, s12Var, false, (byte) 4);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.s1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.C0();
        s12Var.X0(1, true);
        s12Var.Z(i);
        s12Var.y4 = new rk9(this, s12Var);
        s12Var.c1 = new rk9(this, s12Var);
        s12Var.b1 = new z72(this, s12Var, (byte) 1);
        s12Var.u0();
        if (i2 != 0) {
            s12Var.I0(i2);
        }
        s12Var.u(true, false);
        s12Var.show();
    }

    public final boolean z0() {
        trc n2;
        Runnable runnable;
        if (this.N == null || this.r != null || !this.T.v2()) {
            return false;
        }
        if (this.Q) {
            n2 = null;
        } else {
            n2 = this.T.n2();
        }
        if (n2 == null && (runnable = this.P) != null) {
            runnable.run();
        }
        xr1 xr1Var = this.N.e0;
        if (n2 != null && !this.Q) {
            om9 om9Var = this.T;
            if (om9Var.p3() && !tn9.d(om9Var.w3, om9Var.x3) && xr1Var != null) {
                SpannableStringBuilder g = tn9.g(this.T.w3);
                wu1 wu1Var = xr1Var.H3;
                if (xr1Var.I0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                wx3.m(spannableStringBuilder, xr1Var.I0.getPaint().getFontMetricsInt(), false, null, 0);
                pn[] pnVarArr = (pn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pn.class);
                if (pnVarArr != null) {
                    for (pn pnVar : pnVarArr) {
                        pnVar.applyFontMetrics(xr1Var.I0.getPaint().getFontMetricsInt(), en.f());
                    }
                }
                q69.c(spannableStringBuilder);
                if (wu1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    cw6.e0(xr1Var.U).W1(wu1Var.a(), wu1Var.U5(wu1Var.K5), charSequenceArr[0], cw6.e0(xr1Var.U).Z(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                xr1Var.setRichDraftPreview(null);
                if (xr1Var.I0.getText() != null) {
                    xr1Var.I0.getText().clear();
                }
                xr1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        cw6 mediaDataController = getMediaDataController();
        long a = this.N.a();
        wu1 wu1Var2 = this.N;
        mediaDataController.W1(a, wu1Var2.U5(wu1Var2.K5), "", null, null, null, null, 0L, false, false, n2);
        trc trcVar = n2;
        if (xr1Var == null) {
            return true;
        }
        xr1Var.setRichDraftPreview(trcVar);
        return true;
    }

    public zk9(Editable editable) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.J = new int[2];
        this.M = 1.0f;
        this.R = new ArrayList();
        this.j0 = new ArrayList();
        this.o0 = Integer.MAX_VALUE;
        this.p0 = new ArrayList();
        this.M0 = 0;
        this.O0 = -1;
        this.Q0 = new jk9(this, (byte) 0);
        this.a = editable;
    }

    public zk9(String str) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.J = new int[2];
        this.M = 1.0f;
        this.R = new ArrayList();
        this.j0 = new ArrayList();
        this.o0 = Integer.MAX_VALUE;
        this.p0 = new ArrayList();
        this.M0 = 0;
        this.O0 = -1;
        this.Q0 = new jk9(this, (byte) 0);
        this.f = str;
    }
}
