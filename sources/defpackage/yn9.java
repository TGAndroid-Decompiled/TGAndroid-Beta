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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class yn9 extends e implements ut7 {
    public j5c A0;
    public w44 B0;
    public boolean C0;
    public boolean D0;
    public RectF E;
    public int E0;
    public boolean F;
    public int F0;
    public final int[] G;
    public int G0;
    public int[] H;
    public boolean H0;
    public int[] I;
    public ln9 I0;
    public float J;
    public int J0;
    public gw1 K;
    public boolean K0;
    public Runnable L;
    public int L0;
    public Runnable M;
    public boolean M0;
    public boolean N;
    public final Runnable N0;
    public final ArrayList O;
    public mn9 O0;
    public sn9 P;
    public kb7 P0;
    public op9 Q;
    public ValueAnimator Q0;
    public View R;
    public float R0;
    public View S;
    public en9 S0;
    public FrameLayout T;
    public int T0;
    public ImageView U;
    public int U0;
    public LinearLayout V;
    public int V0;
    public ImageView W;
    public boolean W0;
    public ImageView X;
    public int X0;
    public FrameLayout Y;
    public int Y0;
    public FrameLayout Z;
    public int Z0;
    public final Editable a;
    public FrameLayout a0;
    public boolean a1;
    public final TL_iv.RichMessage b;
    public LinearLayout b0;
    public int c;
    public o02 c0;
    public int d;
    public ImageView d0;
    public boolean e;
    public cc4 e0;
    public final String f;
    public LinearLayout f0;
    public final ArrayList g0;
    public CharSequence h;
    public ImageView h0;
    public gwb i0;
    public LinearLayout j0;
    public tn9 k0;
    public int l0;
    public final ArrayList m0;
    public CharSequence n;
    public LinearLayout n0;
    public LinearLayout o0;
    public LinearLayout p0;
    public un9 q0;
    public k97 r;
    public un9 r0;
    public tb2 s;
    public un9 s0;
    public un9 t0;
    public un9 u0;
    public un9 v0;
    public ts1 w;
    public FrameLayout w0;
    public final Rect x;
    public g99 x0;
    public lm0 y;
    public sy5 y0;
    public hk3 z0;

    public yn9(Editable editable) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.G = new int[2];
        this.J = 1.0f;
        this.O = new ArrayList();
        this.g0 = new ArrayList();
        this.l0 = Integer.MAX_VALUE;
        this.m0 = new ArrayList();
        this.J0 = 0;
        this.L0 = -1;
        this.N0 = new hn9(this, (byte) 0);
        this.a = editable;
    }

    public static String d0(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 7) {
                        if (i != 9) {
                            return null;
                        }
                        return fg6.M0(2131754864, null);
                    }
                    return fg6.M0(2131754859, null);
                }
                return fg6.M0(2131754850, null);
            }
            return fg6.M0(2131754855, null);
        }
        return fg6.M0(2131754849, null);
    }

    public static String f0(int i) {
        if (i == 1) {
            return fg6.M0(2131753657, null);
        }
        if (i == 2) {
            return fg6.M0(2131748834, null);
        }
        if (i == 16) {
            return fg6.M0(2131743486, null);
        }
        if (i == 8) {
            return fg6.M0(2131744032, null);
        }
        if (i == 256) {
            return fg6.M0(2131744861, null);
        }
        if (i == 4) {
            return fg6.M0(2131748094, null);
        }
        if (i == 65536) {
            return fg6.M0(2131749050, null);
        }
        if (i == 16384) {
            return fg6.M0(2131744020, null);
        }
        if (i != 32768) {
            return null;
        }
        return fg6.M0(2131743922, null);
    }

    public static void r0(nvb nvbVar, Context context, final Runnable runnable, final Runnable runnable2) {
        final qy0 h = to9.h(1, nvbVar, context, false);
        LinearLayout j = to9.j(context, 1);
        h.N = j;
        ImageView k = xg4.k(context, 2131231609);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int M = ul.M(80.0f);
        int i = svb.Di;
        ShapeDrawable K = svb.K(M, svb.w0(i, nvbVar));
        mwb M2 = qwb.M(i);
        k.setBackground(K);
        qwb.j(k, K, M2, null, nvbVar);
        j.addView(k, n0f.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131754026, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        int i2 = svb.G6;
        qwb.X(textView, i2, nvbVar);
        TextView m = er8.m(j, textView, n0f.t(-1, -2, 49, 25, 16, 25, 0), context);
        m.setText(ul.U2(fg6.M0(2131754027, null)));
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        qwb.X(m, i2, nvbVar);
        j.addView(m, n0f.t(-1, -2, 49, 25, 11, 25, 0));
        g61 i3 = pvb.i(24, nvbVar, context, true);
        i3.setText(fg6.M0(2131754028, null));
        j.addView(i3, n0f.t(-1, 48, 49, 14, 31, 14, 0));
        g61 i4 = pvb.i(24, nvbVar, context, false);
        i4.setText(fg6.M0(2131754029, null));
        j.addView(i4, n0f.t(-1, 48, 49, 14, 2, 14, 6));
        h.show();
        i3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Runnable runnable3 = runnable2;
                qy0 qy0Var = h;
                switch (b) {
                    case 0:
                        qy0Var.dismiss();
                        runnable3.run();
                        return;
                    default:
                        qy0Var.dismiss();
                        runnable3.run();
                        return;
                }
            }
        });
        i4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Runnable runnable3 = runnable;
                qy0 qy0Var = h;
                switch (b) {
                    case 0:
                        qy0Var.dismiss();
                        runnable3.run();
                        return;
                    default:
                        qy0Var.dismiss();
                        runnable3.run();
                        return;
                }
            }
        });
    }

    public final void A0() {
        tb2 tb2Var = this.s;
        int[] iArr = this.G;
        tb2Var.getLocationInWindow(iArr);
        if (this.E == null) {
            this.E = new RectF();
        }
        RectF rectF = new RectF(this.y.getBounds());
        this.E = rectF;
        rectF.offset(iArr[0], iArr[1]);
        int[] iArr2 = this.H;
        if (iArr2 == null) {
            iArr2 = new int[2];
            this.H = iArr2;
        }
        this.w.getLocationInWindow(iArr2);
        int[] iArr3 = this.I;
        if (iArr3 == null) {
            iArr3 = new int[2];
            this.I = iArr3;
        }
        iArr3[0] = this.Q.getPaddingLeft();
        this.I[1] = this.Q.getPaddingTop();
        int[] iArr4 = this.I;
        iArr4[0] = (int) (iArr4[0] - (this.w.F0.getX() - ul.M(16.0f)));
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yn9.B0():void");
    }

    public final void C0(int i, boolean z) {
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
        if (this.L0 == i) {
            return;
        }
        this.L0 = i;
        LinearLayout linearLayout = this.b0;
        int i4 = 0;
        float f15 = 0.0f;
        float f16 = 0.8f;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator animate = this.b0.animate();
            if (this.L0 == 0) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f8);
            if (this.L0 == 0) {
                f9 = 1.0f;
            } else {
                f9 = 0.8f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f9);
            if (this.L0 == 0) {
                f10 = 1.0f;
            } else {
                f10 = 0.8f;
            }
            ViewPropertyAnimator scaleY = scaleX.scaleY(f10);
            if (this.L0 == 0) {
                M3 = 0.0f;
            } else {
                M3 = ul.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            n63 n63Var = n63.h;
            duration.setInterpolator(n63Var).withEndAction(new hn9(this, (byte) 1)).start();
            this.i0.setVisibility(0);
            ViewPropertyAnimator animate2 = this.i0.animate();
            if (this.L0 == 1) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            ViewPropertyAnimator alpha2 = animate2.alpha(f11);
            if (this.L0 == 1) {
                f12 = 1.0f;
            } else {
                f12 = 0.8f;
            }
            ViewPropertyAnimator scaleX2 = alpha2.scaleX(f12);
            if (this.L0 == 1) {
                f13 = 1.0f;
            } else {
                f13 = 0.8f;
            }
            ViewPropertyAnimator scaleY2 = scaleX2.scaleY(f13);
            if (this.L0 == 1) {
                M4 = 0.0f;
            } else {
                M4 = ul.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(n63Var).withEndAction(new hn9(this, (byte) 2)).start();
            this.w0.setVisibility(0);
            ViewPropertyAnimator animate3 = this.w0.animate();
            if (this.L0 == 2) {
                f15 = 1.0f;
            }
            ViewPropertyAnimator alpha3 = animate3.alpha(f15);
            if (this.L0 == 2) {
                f14 = 1.0f;
            } else {
                f14 = 0.8f;
            }
            ViewPropertyAnimator scaleX3 = alpha3.scaleX(f14);
            if (this.L0 == 2) {
                f16 = 1.0f;
            }
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(n63Var).withEndAction(new hn9(this, (byte) 3)).start();
            return;
        }
        if (i == 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
        LinearLayout linearLayout2 = this.b0;
        if (i == 0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        linearLayout2.setAlpha(f);
        LinearLayout linearLayout3 = this.b0;
        if (i == 0) {
            f2 = 1.0f;
        } else {
            f2 = 0.8f;
        }
        linearLayout3.setScaleX(f2);
        LinearLayout linearLayout4 = this.b0;
        if (i == 0) {
            f3 = 1.0f;
        } else {
            f3 = 0.8f;
        }
        linearLayout4.setScaleY(f3);
        LinearLayout linearLayout5 = this.b0;
        if (i == 0) {
            M = 0.0f;
        } else {
            M = ul.M(30.0f);
        }
        linearLayout5.setTranslationY(M);
        gwb gwbVar = this.i0;
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        gwbVar.setVisibility(i3);
        gwb gwbVar2 = this.i0;
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        gwbVar2.setAlpha(f4);
        gwb gwbVar3 = this.i0;
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        gwbVar3.setScaleX(f5);
        gwb gwbVar4 = this.i0;
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        gwbVar4.setScaleY(f6);
        gwb gwbVar5 = this.i0;
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = ul.M(30.0f);
        }
        gwbVar5.setTranslationY(M2);
        FrameLayout frameLayout = this.w0;
        if (i != 2) {
            i4 = 8;
        }
        frameLayout.setVisibility(i4);
        FrameLayout frameLayout2 = this.w0;
        if (i == 2) {
            f15 = 1.0f;
        }
        frameLayout2.setAlpha(f15);
        FrameLayout frameLayout3 = this.w0;
        if (i == 2) {
            f7 = 1.0f;
        } else {
            f7 = 0.8f;
        }
        frameLayout3.setScaleX(f7);
        FrameLayout frameLayout4 = this.w0;
        if (i == 2) {
            f16 = 1.0f;
        }
        frameLayout4.setScaleY(f16);
    }

    public final void D0() {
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
        en9 en9Var;
        int max3;
        boolean z8;
        boolean z9;
        ttb textSelectionHelper = this.Q.getTextSelectionHelper();
        ArrayList arrayList = this.m0;
        if (!arrayList.isEmpty() && textSelectionHelper != null && textSelectionHelper.w()) {
            un9 un9Var = this.v0;
            boolean z10 = false;
            if (un9Var != null) {
                op9 op9Var = this.Q;
                int[] K4 = op9Var.K4();
                if (K4 != null && op9Var.K3(K4[0], K4[1])) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                un9Var.setSelected(z9);
            }
            boolean O3 = this.Q.O3();
            op9 op9Var2 = this.Q;
            if (O3) {
                ttb textSelectionHelper2 = op9Var2.getTextSelectionHelper();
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
                    un9 un9Var2 = (un9) obj;
                    un9Var2.setSelected(this.Q.N3(((Integer) un9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
                }
                if (i2 == i3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    en9Var = this.Q.X4(i, i2);
                } else {
                    en9Var = null;
                }
                int max4 = Math.max(0, Math.min(i4, i5));
                if (en9Var == null) {
                    max3 = 0;
                } else {
                    max3 = Math.max(0, Math.min(Math.max(i4, i5), en9Var.length()));
                }
                un9 un9Var3 = this.r0;
                if (un9Var3 != null) {
                    if (en9Var != null && max4 < max3 && mt9.h(en9Var.getText(), max4, max3)) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    un9Var3.setSelected(z8);
                }
                un9 un9Var4 = this.t0;
                if (un9Var4 != null) {
                    if (en9Var != null && max4 < max3 && mt9.g(en9Var.getText(), max4, max3)) {
                        z10 = true;
                    }
                    un9Var4.setSelected(z10);
                }
                x0(true);
                y0(z7, this.Q.n2());
            } else if (op9Var2.z3()) {
                ttb textSelectionHelper3 = this.Q.getTextSelectionHelper();
                en9 v2 = this.Q.v2(textSelectionHelper3.p0);
                int i7 = textSelectionHelper3.r0;
                int i8 = textSelectionHelper3.u0;
                if (v2 == null) {
                    max2 = 0;
                    max = 0;
                } else {
                    max = Math.max(0, Math.min(Math.min(i7, i8), v2.length()));
                    max2 = Math.max(0, Math.min(Math.max(i7, i8), v2.length()));
                }
                int size2 = arrayList.size();
                int i9 = 0;
                while (i9 < size2) {
                    Object obj2 = arrayList.get(i9);
                    i9++;
                    un9 un9Var5 = (un9) obj2;
                    int intValue = ((Integer) un9Var5.getTag()).intValue();
                    if (v2 != null && max < max2 && (v2.c(max, max2) & intValue) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    un9Var5.setSelected(z6);
                }
                un9 un9Var6 = this.r0;
                if (un9Var6 != null) {
                    if (v2 != null && max < max2 && mt9.h(v2.getText(), max, max2)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    un9Var6.setSelected(z5);
                }
                un9 un9Var7 = this.t0;
                if (un9Var7 != null) {
                    if (v2 != null && max < max2 && mt9.g(v2.getText(), max, max2)) {
                        z10 = true;
                    }
                    un9Var7.setSelected(z10);
                }
                x0(true);
                y0(true, this.Q.n2());
            } else {
                int i10 = textSelectionHelper.p0;
                int i11 = textSelectionHelper.s0;
                int i12 = textSelectionHelper.r0;
                int i13 = textSelectionHelper.u0;
                if (i10 >= 0 && i11 >= 0 && i11 >= i10 && i11 < this.Q.y4.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int size3 = arrayList.size();
                int i14 = 0;
                while (i14 < size3) {
                    int i15 = i14 + 1;
                    un9 un9Var8 = (un9) arrayList.get(i14);
                    int intValue2 = ((Integer) un9Var8.getTag()).intValue();
                    if (z && this.Q.M3(intValue2, i10, i12, i11, i13)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    un9Var8.setSelected(z4);
                    i14 = i15;
                }
                x0(!this.Q.L3());
                un9 un9Var9 = this.r0;
                if (un9Var9 != null) {
                    if (z) {
                        Editable Q4 = this.Q.Q4(i10, i12, i11, i13);
                        if (Q4 == null) {
                            h = false;
                        } else {
                            h = mt9.h(Q4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (h) {
                            z3 = true;
                            un9Var9.setSelected(z3);
                        }
                    }
                    z3 = false;
                    un9Var9.setSelected(z3);
                }
                un9 un9Var10 = this.t0;
                if (un9Var10 != null) {
                    if (z) {
                        Editable Q42 = this.Q.Q4(i10, i12, i11, i13);
                        if (Q42 == null) {
                            g = false;
                        } else {
                            g = mt9.g(Q42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (g) {
                            z2 = true;
                            un9Var10.setSelected(z2);
                        }
                    }
                    z2 = false;
                    un9Var10.setSelected(z2);
                }
                if (z && i10 == i11) {
                    z10 = true;
                }
                y0(z10, this.Q.n2());
            }
        }
    }

    public final void E0() {
        boolean z;
        float f;
        boolean t2 = this.Q.t2();
        co9 co9Var = this.Q.S3;
        if (co9Var != null && !co9Var.c.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        ImageView imageView = this.W;
        float f2 = 0.35f;
        if (imageView != null) {
            imageView.setEnabled(t2);
            ImageView imageView2 = this.W;
            if (t2) {
                f = 1.0f;
            } else {
                f = 0.35f;
            }
            imageView2.setAlpha(f);
        }
        ImageView imageView3 = this.X;
        if (imageView3 != null) {
            imageView3.setEnabled(z);
            ImageView imageView4 = this.X;
            if (z) {
                f2 = 1.0f;
            }
            imageView4.setAlpha(f2);
        }
    }

    public final void F0() {
        boolean z;
        int i = 0;
        if (!qh7.s1(this.currentAccount).E4() && !uic.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((un9) obj).setPremiumLocked(z);
        }
    }

    public final void G0() {
        float f;
        if (this.z0 == null) {
            return;
        }
        boolean P3 = this.Q.P3();
        this.z0.setEnabled(P3);
        ViewPropertyAnimator animate = this.z0.animate();
        if (P3) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        er8.s(animate, f, 150L);
    }

    public final un9 Z(int i, int i2, boolean z) {
        int i3;
        un9 un9Var = new un9(i, getResourceProvider(), this.f0.getContext());
        if (z) {
            un9Var.d();
            this.O.add(un9Var);
        }
        un9Var.setTag(Integer.valueOf(i2));
        un9Var.setContentDescription(d0(i2));
        this.g0.add(un9Var);
        LinearLayout linearLayout = this.f0;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(un9Var, n0f.t(38, 38, 16, i3, 0, 0, 0));
        return un9Var;
    }

    public final void a0(Context context, int i, int i2, boolean z) {
        int i3;
        un9 un9Var = new un9(i, getResourceProvider(), context);
        if (z) {
            un9Var.d();
            this.O.add(un9Var);
        }
        un9Var.setTag(Integer.valueOf(i2));
        un9Var.setContentDescription(f0(i2));
        un9Var.setOnClickListener(new w0(this, i2, (byte) 24));
        this.m0.add(un9Var);
        LinearLayout linearLayout = this.j0;
        if (linearLayout.getChildCount() > 0) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        linearLayout.addView(un9Var, n0f.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void b0(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.Q0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Q0 = null;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.R0, f);
        this.Q0 = ofFloat;
        ofFloat.addUpdateListener(new jn9(this, (byte) 1));
        this.Q0.setInterpolator(n63.h);
        this.Q0.setDuration(250L);
        this.Q0.start();
    }

    public final void c0() {
        FrameLayout.LayoutParams layoutParams;
        int max;
        w44 w44Var = this.B0;
        if (w44Var != null && (layoutParams = (FrameLayout.LayoutParams) w44Var.getLayoutParams()) != null) {
            int g0 = g0();
            sn9 sn9Var = this.P;
            if (sn9Var == null) {
                max = g0();
            } else {
                max = Math.max(g0(), ((sn9Var.getMeasuredHeight() - this.P.getPaddingTop()) - ul.M(240.0f)) - this.U0);
            }
            int round = Math.round(((max - g0) * this.R0) + g0);
            if (layoutParams.height != round) {
                layoutParams.height = round;
                this.B0.setLayoutParams(layoutParams);
            }
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        ArrayList arrayList = this.O;
        arrayList.clear();
        this.P = new sn9(this, context);
        setHasOwnBackground(true);
        this.P.setFocusable(true);
        this.P.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.P.setDefaultFocusHighlightEnabled(false);
        }
        this.F0 = qh7.d1().getInt("kbd_height", ul.M(200.0f));
        this.G0 = qh7.d1().getInt("kbd_height_land3", ul.M(200.0f));
        ?? obj = new Object();
        this.I0 = obj;
        this.P.r.add(obj);
        op9 op9Var = new op9(context, this.currentAccount, getResourceProvider(), new n59(this, (byte) 6));
        this.Q = op9Var;
        op9Var.setFileRefParentObject(this.r);
        this.P.addView(this.Q, n0f.e(-1, -1, 119));
        this.P.addView(this.Q.getOverlayView(), n0f.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            op9 op9Var2 = this.Q;
            ArrayList arrayList2 = op9Var2.u3;
            op9Var2.t3 = richMessage;
            op9.Z2(arrayList2, richMessage.blocks, op9Var2.v3);
            op9Var2.Z3();
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                op9Var2.D4((ql0) arrayList2.get(i4));
            }
            op9Var2.h3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                op9 op9Var3 = this.Q;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = op9Var3.v3;
                ArrayList arrayList3 = op9Var3.u3;
                if (!TextUtils.isEmpty(charSequence)) {
                    op9.Z2(arrayList3, tq9.b(charSequence), hashMap);
                }
                arrayList3.addAll(op9Var3.E4(vp9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    op9.Z2(arrayList3, tq9.b(charSequence2), hashMap);
                }
                op9Var3.Z3();
                op9Var3.h3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.Q.setInitialText(editable);
                }
            }
        }
        co9 co9Var = this.Q.S3;
        if (co9Var != null) {
            co9Var.j();
        }
        View view = new View(context);
        this.R = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = svb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i5), svb.r1(0.0f, getThemedColor(i5))}));
        this.P.addView(this.R, n0f.e(-1, 68, 55));
        View view2 = new View(context);
        this.S = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{svb.r1(0.0f, getThemedColor(i5)), getThemedColor(i5)}));
        this.P.addView(this.S, n0f.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClipChildren(false);
        this.T.setClipToPadding(false);
        this.P.addView(this.T, n0f.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setImageResource(2131231246);
        ImageView imageView2 = this.U;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.U;
        int themedColor = getThemedColor(i5);
        int themedColor2 = getThemedColor(i5);
        int i6 = svb.i6;
        imageView3.setBackground(new xn9(svb.Z(themedColor, svb.v(themedColor2, getThemedColor(i6)), ul.M(22.0f), ul.M(22.0f))));
        ImageView imageView4 = this.U;
        int i7 = svb.G6;
        nvb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qwb.s(imageView4, i7, resourceProvider, mode);
        b7f.a(this.U);
        this.U.setContentDescription(fg6.M0(2131754874, null));
        this.U.setOnClickListener(new gn9(this, (byte) 2));
        this.T.addView(this.U, n0f.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(0);
        this.V.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i5))));
        this.T.addView(this.V, n0f.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setImageResource(2131231605);
        this.W.setScaleType(scaleType);
        qwb.R(this.W, svb.f0(getThemedColor(i6), 1, -1), null, qwb.M(i6), getResourceProvider());
        qwb.s(this.W, i7, getResourceProvider(), mode);
        b7f.a(this.W);
        this.W.setContentDescription(fg6.M0(2131743484, null));
        this.W.setOnClickListener(new gn9(this, (byte) 3));
        this.V.addView(this.W, n0f.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.X = imageView6;
        imageView6.setImageResource(2131231588);
        this.X.setScaleType(scaleType);
        qwb.R(this.X, svb.f0(getThemedColor(i6), 1, -1), null, qwb.M(i6), getResourceProvider());
        qwb.s(this.X, i7, getResourceProvider(), mode);
        b7f.a(this.X);
        this.X.setContentDescription(fg6.M0(2131746017, null));
        this.X.setOnClickListener(new gn9(this, (byte) 4));
        this.V.addView(this.X, n0f.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.Z.setClipToPadding(false);
        this.P.addView(this.Z, n0f.e(-1, 160, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.a0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.a0.setClipToPadding(false);
        this.Z.addView(this.a0, n0f.e(-1, 160, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.b0.setClipChildren(false);
        this.b0.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        this.a0.addView(this.b0, n0f.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y = frameLayout4;
        this.a0.addView(frameLayout4, n0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.d0 = imageView7;
        imageView7.setImageDrawable(new rc(context));
        this.d0.setScaleType(scaleType);
        qwb.s(this.d0, i7, getResourceProvider(), mode);
        this.d0.setBackground(new xn9(svb.Z(getThemedColor(i5), svb.v(getThemedColor(i5), getThemedColor(i6)), ul.M(22.0f), ul.M(22.0f))));
        this.b0.addView(this.d0, n0f.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        b7f.a(this.d0);
        this.d0.setContentDescription(fg6.M0(2131755003, null));
        this.d0.setOnClickListener(new gn9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i5))));
        frameLayout5.addView(frameLayout6, n0f.e(-2, 44, 81));
        cc4 cc4Var = new cc4(context, (byte) 1);
        this.e0 = cc4Var;
        cc4Var.setClipToOutline(true);
        this.e0.setOutlineProvider(new mj((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.f0 = linearLayout3;
        linearLayout3.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        this.f0.setOrientation(0);
        this.e0.addView(this.f0);
        frameLayout6.addView(this.e0, n0f.c(-1.0f, -1));
        o02 o02Var = new o02(context, 24);
        this.c0 = o02Var;
        o02Var.setPadding(ul.M(7.0f), ul.M(7.0f), ul.M(7.0f), ul.M(7.0f));
        qwb.s(this.c0, i7, getResourceProvider(), mode);
        qwb.R(this.c0, svb.Z(getThemedColor(i5), getThemedColor(i6), ul.M(20.0f), ul.M(20.0f)), qwb.M(i5), qwb.M(i6), getResourceProvider());
        this.c0.j(m02.e, false);
        this.f0.addView(this.c0, n0f.r(38, 38, 16));
        b7f.a(this.c0);
        this.c0.setContentDescription(fg6.M0(2131754880, null));
        this.c0.setOnClickListener(new gn9(this, (byte) 6));
        Z(2131231602, 1, false).setOnClickListener(new x39(this, context, (byte) 7));
        Z(2131231574, 2, true).setOnClickListener(new gn9(this, (byte) 7));
        Z(2131231591, 4, true).setOnClickListener(new gn9(this, (byte) 8));
        Z(2131231576, 7, true).setOnClickListener(new gn9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.h0 = imageView8;
        imageView8.setImageResource(2131232513);
        this.h0.setScaleType(scaleType);
        qwb.s(this.h0, i7, getResourceProvider(), mode);
        qwb.R(this.h0, svb.Z(getThemedColor(i5), getThemedColor(i6), ul.M(20.0f), ul.M(20.0f)), qwb.M(i5), qwb.M(i6), getResourceProvider());
        this.f0.addView(this.h0, n0f.t(38, 38, 16, 2, 0, 0, 0));
        b7f.a(this.h0);
        this.h0.setContentDescription(fg6.M0(2131754917, null));
        this.h0.setOnClickListener(new gn9(this, (byte) 11));
        this.b0.addView(frameLayout5, n0f.l(1.0f, 0, 44));
        gwb gwbVar = new gwb((byte) 13, context, this);
        this.i0 = gwbVar;
        gwbVar.setOrientation(0);
        this.i0.setClipToPadding(false);
        this.i0.setClipChildren(false);
        this.i0.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        this.Z.addView(this.i0, n0f.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.w0.setClipToPadding(false);
        this.w0.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        this.Z.addView(this.w0, n0f.e(80, 60, 81));
        ?? imageView9 = new ImageView(context);
        this.x0 = imageView9;
        imageView9.f(2131624044, ul.M(16.0f), ul.M(16.0f), null);
        d99 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.x0.setScaleType(scaleType);
        qwb.s(this.x0, i7, getResourceProvider(), mode);
        this.x0.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i5))));
        this.w0.addView(this.x0, n0f.e(-1, -1, 119));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i5))));
        this.i0.addView(frameLayout8, n0f.c(44.0f, -2));
        tn9 tn9Var = new tn9(this, context);
        this.k0 = tn9Var;
        tn9Var.setHorizontalScrollBarEnabled(false);
        this.k0.setClipToOutline(true);
        this.k0.setOutlineProvider(new mj((byte) 14));
        frameLayout8.addView(this.k0, n0f.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.j0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.j0.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        this.k0.addView(this.j0, new FrameLayout.LayoutParams(-2, -1));
        a0(context, 2131231205, 1, false);
        a0(context, 2131231207, 2, false);
        a0(context, 2131231213, 16, false);
        a0(context, 2131231212, 8, false);
        a0(context, 2131231211, 256, false);
        a0(context, 2131231558, 4, false);
        a0(context, 2131231208, 65536, true);
        a0(context, 2131231589, 16384, true);
        a0(context, 2131231590, 32768, true);
        un9 un9Var = new un9(2131231587, getResourceProvider(), context);
        this.v0 = un9Var;
        un9Var.setContentDescription(fg6.M0(2131746115, null));
        this.v0.setOnClickListener(new gn9(this, (byte) 12));
        LinearLayout linearLayout5 = this.j0;
        un9 un9Var2 = this.v0;
        if (linearLayout5.getChildCount() > 0) {
            i = 2;
        } else {
            i = 0;
        }
        linearLayout5.addView(un9Var2, n0f.t(38, 38, 16, i, 0, 0, 0));
        un9 un9Var3 = new un9(2131231555, getResourceProvider(), context);
        this.s0 = un9Var3;
        un9Var3.setContentDescription(fg6.M0(2131745683, null));
        this.s0.setOnClickListener(new gn9(this, (byte) 13));
        LinearLayout linearLayout6 = this.j0;
        un9 un9Var4 = this.s0;
        if (linearLayout6.getChildCount() > 0) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        linearLayout6.addView(un9Var4, n0f.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.o0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.o0.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        this.o0.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.o0, n0f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        un9 un9Var5 = new un9(2131231752, getResourceProvider(), context);
        this.r0 = un9Var5;
        un9Var5.setContentDescription(fg6.M0(2131751702, null));
        this.r0.setOnClickListener(new gn9(this, (byte) 14));
        this.o0.addView(this.r0, n0f.r(38, 38, 16));
        un9 un9Var6 = new un9(2131232085, getResourceProvider(), context);
        this.t0 = un9Var6;
        un9Var6.setContentDescription(fg6.M0(2131754857, null));
        this.t0.setOnClickListener(new gn9(this, (byte) 15));
        this.o0.addView(this.t0, n0f.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.p0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.p0.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        this.p0.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.p0, n0f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        un9 un9Var7 = new un9(2131231576, getResourceProvider(), context);
        this.u0 = un9Var7;
        un9Var7.d();
        arrayList.add(this.u0);
        this.u0.setContentDescription(fg6.M0(2131754859, null));
        this.u0.setOnClickListener(new gn9(this, (byte) 16));
        this.p0.addView(this.u0, n0f.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.n0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.n0.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        this.n0.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i5))));
        this.i0.addView(this.n0, 0, n0f.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        un9 un9Var8 = new un9(0, getResourceProvider(), context);
        this.q0 = un9Var8;
        un9Var8.setImageDrawable(new rc(context));
        this.q0.setContentDescription(fg6.M0(2131755003, null));
        this.q0.setOnClickListener(new gn9(this, (byte) 0));
        this.n0.addView(this.q0, n0f.r(38, 38, 16));
        if (this.r != null) {
            i3 = 2131231508;
        } else if (i0()) {
            i3 = 2131231518;
        } else {
            i3 = 2131232718;
        }
        hk3 hk3Var = new hk3(this, context, i3, getResourceProvider());
        this.z0 = hk3Var;
        hk3Var.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(svb.Pe))));
        b7f.a(this.z0);
        this.b0.addView(this.z0, n0f.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.z0.setContentDescription(fg6.M0(2131745313, null));
        this.z0.setOnClickListener(new gn9(this, (byte) 1));
        this.z0.setOnLongClickListener(new rt(this, (byte) 13));
        hk3 hk3Var2 = this.z0;
        if (hk3Var2 != null) {
            hk3Var2.setLocked(j0());
        }
        this.P.setPadding(0, ul.m, 0, 0);
        e0();
        C0(0, false);
        E0();
        this.P.getViewTreeObserver().addOnGlobalFocusChangeListener(new i92(this, (byte) 2));
        F0();
        if (this.e) {
            this.Q.F2();
            this.e = false;
        }
        sn9 sn9Var = this.P;
        this.fragmentView = sn9Var;
        return sn9Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.k5) {
            hk3 hk3Var = this.z0;
            if (hk3Var != null) {
                hk3Var.setLocked(j0());
            }
            F0();
        }
    }

    public final void e0() {
        FrameLayout.LayoutParams layoutParams;
        w44 w44Var = this.B0;
        if (w44Var != null && (layoutParams = (FrameLayout.LayoutParams) w44Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.U0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.B0.setLayoutParams(layoutParams);
            }
        }
        c0();
        int max = Math.max(Math.max(this.E0, this.U0), this.V0);
        this.Q.setPadding(0, ul.M(60.0f), 0, ul.M(110.0f) + max);
        op9 op9Var = this.Q;
        int i3 = this.U0;
        int i4 = this.V0;
        int i5 = this.E0;
        op9Var.X3 = i3;
        op9Var.Y3 = i4;
        op9Var.Z3 = i5;
        int i6 = -max;
        this.Z.setTranslationY(i6);
        this.S.setTranslationY(i6 + this.U0);
    }

    public final int g0() {
        int i;
        Point point = ul.q;
        if (point.x > point.y) {
            i = this.G0;
        } else {
            i = this.F0;
        }
        if (i <= 0) {
            return ul.M(200.0f);
        }
        return i;
    }

    public final void h0(boolean z) {
        if (this.D0) {
            this.D0 = false;
            w44 w44Var = this.B0;
            if (w44Var != null) {
                w44Var.s(false);
                this.B0.z();
            }
        }
        ValueAnimator valueAnimator = this.Q0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Q0 = null;
        }
        this.R0 = 0.0f;
        this.S0 = null;
        w44 w44Var2 = this.B0;
        if (w44Var2 != null) {
            w44Var2.setTranslationY(0.0f);
            this.B0.setVisibility(8);
        }
        if (this.C0 || this.E0 != 0) {
            this.C0 = false;
            this.E0 = 0;
            e0();
        }
        o02 o02Var = this.c0;
        if (o02Var != null) {
            o02Var.j(m02.e, z);
        }
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final boolean i0() {
        gw1 gw1Var;
        if (this.r == null && (gw1Var = this.K) != null && gw1Var.W7()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        op9 op9Var = this.Q;
        if (op9Var != null && op9Var.w3.w()) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final boolean j0() {
        if (!qh7.s1(this.currentAccount).E4() && !uic.h(this.currentAccount).p()) {
            op9 op9Var = this.Q;
            if (tq9.d(op9Var.u3, op9Var.v3)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void k0(Context context, View view) {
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
        sy5 sy5Var = this.y0;
        if (sy5Var != null) {
            sy5Var.v();
            this.y0 = null;
        }
        if (!qh7.s1(this.currentAccount).E4() && !uic.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        final ql0 T2 = this.Q.T2();
        final sy5 L = sy5.L(this, view);
        L.h0 = true;
        sy5 M = L.M();
        M.b(2131231246, fg6.M0(2131753741, null), new uo1(L, (byte) 10), false);
        M.k();
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        M.i(z2, 2131231565, null, fg6.M0(2131754015, null), new Runnable(this) {
            public final yn9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                sy5 sy5Var2 = L;
                ql0 ql0Var = T2;
                yn9 yn9Var = this.b;
                switch (b) {
                    case 0:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading1());
                        sy5Var2.v();
                        return;
                    case 1:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading2());
                        sy5Var2.v();
                        return;
                    case 2:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading3());
                        sy5Var2.v();
                        return;
                    case 3:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading4());
                        sy5Var2.v();
                        return;
                    case 4:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading5());
                        sy5Var2.v();
                        return;
                    default:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading6());
                        sy5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(ul.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, fma.R0 + 2);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading2)) {
            z3 = true;
        } else {
            z3 = false;
        }
        M.i(z3, 2131231566, null, fg6.M0(2131754014, null), new Runnable(this) {
            public final yn9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                sy5 sy5Var2 = L;
                ql0 ql0Var = T2;
                yn9 yn9Var = this.b;
                switch (b) {
                    case 0:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading1());
                        sy5Var2.v();
                        return;
                    case 1:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading2());
                        sy5Var2.v();
                        return;
                    case 2:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading3());
                        sy5Var2.v();
                        return;
                    case 3:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading4());
                        sy5Var2.v();
                        return;
                    case 4:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading5());
                        sy5Var2.v();
                        return;
                    default:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading6());
                        sy5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(ul.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, fma.R0 + 1);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading3)) {
            z4 = true;
        } else {
            z4 = false;
        }
        M.i(z4, 2131231567, null, fg6.M0(2131754013, null), new Runnable(this) {
            public final yn9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                sy5 sy5Var2 = L;
                ql0 ql0Var = T2;
                yn9 yn9Var = this.b;
                switch (b) {
                    case 0:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading1());
                        sy5Var2.v();
                        return;
                    case 1:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading2());
                        sy5Var2.v();
                        return;
                    case 2:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading3());
                        sy5Var2.v();
                        return;
                    case 3:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading4());
                        sy5Var2.v();
                        return;
                    case 4:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading5());
                        sy5Var2.v();
                        return;
                    default:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading6());
                        sy5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(ul.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, fma.R0);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading4)) {
            z5 = true;
        } else {
            z5 = false;
        }
        M.i(z5, 2131231568, null, fg6.M0(2131754012, null), new Runnable(this) {
            public final yn9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                sy5 sy5Var2 = L;
                ql0 ql0Var = T2;
                yn9 yn9Var = this.b;
                switch (b) {
                    case 0:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading1());
                        sy5Var2.v();
                        return;
                    case 1:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading2());
                        sy5Var2.v();
                        return;
                    case 2:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading3());
                        sy5Var2.v();
                        return;
                    case 3:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading4());
                        sy5Var2.v();
                        return;
                    case 4:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading5());
                        sy5Var2.v();
                        return;
                    default:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading6());
                        sy5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(ul.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, fma.R0 - 1);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading5)) {
            z6 = true;
        } else {
            z6 = false;
        }
        M.i(z6, 2131231569, null, fg6.M0(2131754011, null), new Runnable(this) {
            public final yn9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                sy5 sy5Var2 = L;
                ql0 ql0Var = T2;
                yn9 yn9Var = this.b;
                switch (b) {
                    case 0:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading1());
                        sy5Var2.v();
                        return;
                    case 1:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading2());
                        sy5Var2.v();
                        return;
                    case 2:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading3());
                        sy5Var2.v();
                        return;
                    case 3:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading4());
                        sy5Var2.v();
                        return;
                    case 4:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading5());
                        sy5Var2.v();
                        return;
                    default:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading6());
                        sy5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(ul.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, fma.R0 - 2);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading6)) {
            z7 = true;
        } else {
            z7 = false;
        }
        M.i(z7, 2131231570, null, fg6.M0(2131754010, null), new Runnable(this) {
            public final yn9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                sy5 sy5Var2 = L;
                ql0 ql0Var = T2;
                yn9 yn9Var = this.b;
                switch (b) {
                    case 0:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading1());
                        sy5Var2.v();
                        return;
                    case 1:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading2());
                        sy5Var2.v();
                        return;
                    case 2:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading3());
                        sy5Var2.v();
                        return;
                    case 3:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading4());
                        sy5Var2.v();
                        return;
                    case 4:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading5());
                        sy5Var2.v();
                        return;
                    default:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading6());
                        sy5Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(ul.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, fma.R0 - 3);
        if (T2 != null && op9.F3(T2.b)) {
            z8 = true;
        } else {
            z8 = false;
        }
        wn9 wn9Var = new wn9(context, 2131231564);
        wn9Var.a(z);
        int i = svb.G8;
        wn9Var.d = i;
        L.i(z8, 0, wn9Var, fg6.M0(2131754016, null), new f20(L, M, (byte) 10));
        L.B().a.setTypeface(ul.o());
        c8 B = L.B();
        float f6 = 9.0f;
        if (fg6.a0) {
            f = 18.0f;
        } else {
            f = 9.0f;
        }
        int M2 = ul.M(f);
        if (fg6.a0) {
            f2 = 9.0f;
        } else {
            f2 = 18.0f;
        }
        B.setPadding(M2, 0, ul.M(f2), 0);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph)) {
            z9 = true;
        } else {
            z9 = false;
        }
        L.i(z9, 2131231603, null, fg6.M0(2131753973, null), new fn9(this, T2, (byte) 4));
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote)) {
            z10 = true;
        } else {
            z10 = false;
        }
        L.i(z10, 2131231587, null, fg6.M0(2131753981, null), new fn9(this, T2, (byte) 5));
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote)) {
            z11 = true;
        } else {
            z11 = false;
        }
        wn9 wn9Var2 = new wn9(context, 2131231586);
        wn9Var2.a(z);
        wn9Var2.d = i;
        L.i(z11, 0, wn9Var2, fg6.M0(2131753982, null), new fn9(this, T2, (byte) 1));
        c8 B2 = L.B();
        if (fg6.a0) {
            f3 = 18.0f;
        } else {
            f3 = 9.0f;
        }
        int M3 = ul.M(f3);
        if (fg6.a0) {
            f4 = 9.0f;
        } else {
            f4 = 18.0f;
        }
        B2.setPadding(M3, 0, ul.M(f4), 0);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted)) {
            z12 = true;
        } else {
            z12 = false;
        }
        L.i(z12, 2131231558, null, fg6.M0(2131754040, null), new fn9(this, T2, (byte) 2));
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockFooter)) {
            z13 = true;
        } else {
            z13 = false;
        }
        wn9 wn9Var3 = new wn9(context, 2131231561);
        wn9Var3.a(z);
        wn9Var3.d = i;
        L.i(z13, 0, wn9Var3, fg6.M0(2131754017, null), new fn9(this, T2, (byte) 3));
        c8 B3 = L.B();
        if (fg6.a0) {
            f5 = 18.0f;
        } else {
            f5 = 9.0f;
        }
        int M4 = ul.M(f5);
        if (!fg6.a0) {
            f6 = 18.0f;
        }
        B3.setPadding(M4, 0, ul.M(f6), 0);
        L.c0();
        this.y0 = L;
    }

    public final void l0() {
        cp9 cp9Var = this.Q.w3;
        if (cp9Var != null && cp9Var.w()) {
            o0();
            return;
        }
        new xl9(this.currentAccount, getResourceProvider(), new cn7(this, (byte) 28), getParentActivity()).show();
    }

    public final void m0(k97 k97Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, k97 k97Var2, k97 k97Var3, vv1 vv1Var, boolean z, int i, int i2, gca gcaVar, long j2) {
        int i3 = this.currentAccount;
        if (k97Var != null) {
            k5 a = k5.a(i3);
            gw1 gw1Var = this.K;
            ar3 ar3Var = vea.J;
            if (arrayList.isEmpty()) {
                return;
            }
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            int i4 = 0;
            richMessage.rtl = false;
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock != null) {
                    richMessage.blocks.add(pageBlock);
                }
            }
            if (richMessage.blocks.isEmpty()) {
                return;
            }
            if (!arrayList2.isEmpty()) {
                richMessage.photos.addAll(arrayList2);
            }
            if (!arrayList3.isEmpty()) {
                richMessage.documents.addAll(arrayList3);
            }
            IdentityHashMap identityHashMap = new IdentityHashMap();
            ArrayList<TL_iv.PageBlock> arrayList5 = richMessage.blocks;
            int size2 = arrayList5.size();
            while (i4 < size2) {
                TL_iv.PageBlock pageBlock2 = arrayList5.get(i4);
                i4++;
                vea.j(pageBlock2, identityHashMap);
            }
            vea.B(a.a).u(k97Var, richMessage, arrayList4, gw1Var, false);
            return;
        }
        vea.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, k97Var2, k97Var3, vv1Var, z, i, i2, gcaVar, 0L, j2, 0L);
    }

    public final void n0() {
        if (!uic.h(this.currentAccount).p()) {
            showDialog(new tr8((e) this, 43, true));
        }
    }

    public final void o0() {
        fp9 j2 = this.Q.j2();
        if (j2 != null) {
            TL_iv.RichMessage a = j2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            b1 b1Var = new b1(getParentActivity(), getResourceProvider());
            b1Var.j1(a);
            b1Var.b2 = new og2(j2, (byte) 20);
            b1Var.show();
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent != null && intent.getData() != null) {
                    op9 op9Var = this.Q;
                    Uri data = intent.getData();
                    if (data == null) {
                        op9Var.getClass();
                        return;
                    } else if (op9Var.getContext() != null) {
                        Utilities.e.b(new si9(op9Var, data, (byte) 5));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            } else if (i == 1 || i == 14) {
                if (intent != null && intent.getData() != null) {
                    this.Q.g2(intent.getData());
                    return;
                }
                return;
            }
        }
        super.onActivityResultFragment(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        boolean z2 = this.D0;
        if (z2) {
            if (z2) {
                this.D0 = false;
                w44 w44Var = this.B0;
                if (w44Var != null) {
                    w44Var.s(false);
                    this.B0.z();
                }
                b0(false);
                return false;
            }
        } else if (this.C0) {
            h0(true);
            return false;
        } else if (!this.Q.I2()) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        float f;
        if (!z && !this.W0) {
            s0();
            this.W0 = true;
        }
        if (!ul.Q1() && this.s != null && this.w != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            tb2 tb2Var = this.s;
            this.y = tb2Var.r;
            tb2Var.e = false;
            tb2Var.invalidate();
            this.w.setAlpha(0.0f);
            this.w.p2.setVisibility(4);
            A0();
            float f2 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            this.J = f;
            if (!z) {
                f2 = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
            this.F = true;
            this.P.invalidate();
            ofFloat.addUpdateListener(new jn9(this, (byte) 0));
            ofFloat.addListener(new li8(this, runnable, (byte) 10));
            FrameLayout frameLayout = this.T;
            if (!z) {
                Property property = View.ALPHA;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, property, 0.0f);
                FrameLayout frameLayout2 = this.T;
                Property property2 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, property2, -ul.M(16.0f)), ObjectAnimator.ofFloat(this.a0, property, 0.0f), ObjectAnimator.ofFloat(this.a0, property2, ul.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.R, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.S, property, 1.0f, 0.0f));
            } else {
                Property property3 = View.ALPHA;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, property3, 0.0f, 1.0f);
                FrameLayout frameLayout3 = this.T;
                Property property4 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, property4, -ul.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.a0, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.a0, property4, ul.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.R, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.S, property3, 0.0f, 1.0f));
            }
            animatorSet.setDuration(420L);
            animatorSet.setInterpolator(n63.h);
            this.P.post(new st(animatorSet, (byte) 1));
            return animatorSet;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        yt7.f(this.currentAccount).b(this, yt7.k5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ln9 ln9Var;
        yt7.f(this.currentAccount).n(this, yt7.k5);
        if (!this.W0) {
            s0();
            this.W0 = true;
        }
        mn9 mn9Var = this.O0;
        if (mn9Var != null) {
            this.O0 = null;
            ul.e3(mn9Var);
        }
        kb7 kb7Var = this.P0;
        if (kb7Var != null) {
            kb7Var.g();
            this.P0 = null;
        }
        op9 op9Var = this.Q;
        if (op9Var != null) {
            op9Var.J2();
        }
        j5c j5cVar = this.A0;
        if (j5cVar != null) {
            j5cVar.a();
        }
        super.onFragmentDestroy();
        w44 w44Var = this.B0;
        if (w44Var != null) {
            w44Var.A();
        }
        sn9 sn9Var = this.P;
        if (sn9Var != null && (ln9Var = this.I0) != null) {
            sn9Var.r.remove(ln9Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.U0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
        layoutParams.height = ul.M(68.0f) + this.U0;
        this.S.setLayoutParams(layoutParams);
        e0();
    }

    @Override
    public final zad onInsetsInternal(View view, zad zadVar) {
        boolean z;
        sy5 sy5Var;
        uu5 f = zadVar.a.f(3);
        int i = zadVar.a.f(8).d;
        this.V0 = i;
        int i2 = i - f.d;
        boolean z2 = this.H0;
        if (i2 > ul.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.H0 = z;
        if (z && i2 > ul.M(50.0f) && !ul.E && !ul.Q1()) {
            Point point = ul.q;
            if (point.x > point.y) {
                this.G0 = i2;
                qh7.d1().edit().putInt("kbd_height_land3", this.G0).commit();
            } else {
                this.F0 = i2;
                qh7.d1().edit().putInt("kbd_height", this.F0).commit();
            }
        }
        if (this.H0 && !z2 && this.C0 && !this.D0) {
            h0(false);
        }
        if (!this.H0 && z2 && (sy5Var = this.y0) != null) {
            sy5Var.v();
            this.y0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return zad.b;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = svb.d6;
            int themedColor = getThemedColor(i);
            int i2 = svb.i6;
            int themedColor2 = getThemedColor(i2);
            int i3 = svb.Pe;
            int themedColor3 = getThemedColor(i3);
            if (!this.a1 || themedColor != this.X0 || themedColor2 != this.Y0 || themedColor3 != this.Z0) {
                this.a1 = true;
                this.X0 = themedColor;
                this.Y0 = themedColor2;
                this.Z0 = themedColor3;
                View view = this.R;
                if (view != null) {
                    view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), svb.r1(0.0f, getThemedColor(i))}));
                }
                View view2 = this.S;
                if (view2 != null) {
                    view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{svb.r1(0.0f, getThemedColor(i)), getThemedColor(i)}));
                }
                ImageView imageView = this.U;
                if (imageView != null) {
                    imageView.setBackground(new xn9(svb.Z(getThemedColor(i), svb.v(getThemedColor(i), getThemedColor(i2)), ul.M(22.0f), ul.M(22.0f))));
                }
                LinearLayout linearLayout = this.V;
                if (linearLayout != null) {
                    linearLayout.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i))));
                }
                ImageView imageView2 = this.d0;
                if (imageView2 != null) {
                    imageView2.setBackground(new xn9(svb.Z(getThemedColor(i), svb.v(getThemedColor(i), getThemedColor(i2)), ul.M(22.0f), ul.M(22.0f))));
                }
                g99 g99Var = this.x0;
                if (g99Var != null) {
                    g99Var.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout2 = this.o0;
                if (linearLayout2 != null) {
                    linearLayout2.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout3 = this.p0;
                if (linearLayout3 != null) {
                    linearLayout3.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout4 = this.n0;
                if (linearLayout4 != null) {
                    linearLayout4.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i))));
                }
                hk3 hk3Var = this.z0;
                if (hk3Var != null) {
                    hk3Var.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i3))));
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        op9 op9Var;
        int i;
        op9 op9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (op9Var2 = this.Q) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (!op9Var2.b2(i, i2)) {
                op9Var2.post(new mo9(op9Var2, i, i2, (byte) 0));
            }
        } else if (z && !z2) {
            if ((this.b != null || this.f != null) && (op9Var = this.Q) != null && !op9Var.d3()) {
                op9Var.post(new g92(op9Var, (byte) 5));
            }
        }
    }

    public final boolean p0(View view) {
        int i;
        gw1 gw1Var = this.K;
        if (gw1Var != null && this.r == null && !gw1Var.W7() && this.Q.n3() && !this.Q.p3()) {
            if (!this.Q.P3()) {
                G0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> c3 = this.Q.c3();
            if (!c3.isEmpty()) {
                kb7 kb7Var = this.P0;
                if (kb7Var != null) {
                    kb7Var.f(false);
                    this.P0 = null;
                }
                kb7 kb7Var2 = new kb7(getParentActivity(), getResourceProvider());
                this.P0 = kb7Var2;
                kb7Var2.setOnDismissListener(new yg8(this, (byte) 5));
                long a = this.K.a();
                k97 k97Var = this.K.F5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = qh7.s1(this.currentAccount).y1(a);
                tL_message.from_id = qh7.s1(this.currentAccount).y1(uic.h(this.currentAccount).e());
                tL_message.flags2 |= 8192;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = c3;
                richMessage.photos = this.Q.E2();
                tL_message.rich_message.documents = this.Q.B2();
                if (k97Var != null && !k97Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = k97Var.f1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                k97 k97Var2 = new k97(this.currentAccount, tL_message, false, false);
                if (k97Var != null && !k97Var.p) {
                    k97Var2.C = k97Var;
                }
                k97Var2.B0 = true;
                k97Var2.W2 = Boolean.TRUE;
                k97Var2.n0(null);
                k97Var2.w1 = true;
                this.P0.r(xg4.t(k97Var2));
                this.z0.setScaleX(1.0f);
                this.z0.setScaleY(1.0f);
                h02 s = this.P0.s(this.z0, true, new gn9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(svb.Di))));
                    kb7 kb7Var3 = this.P0;
                    int M = ul.M(44.0f);
                    kb7Var3.p0 = true;
                    kb7Var3.Y = M;
                }
                sy5 K = sy5.K(this, this.z0);
                boolean D = ijc.D(this.K.i());
                if (this.K.M4()) {
                    if (D) {
                        i = 2131745187;
                    } else {
                        i = 2131745532;
                    }
                    K.b(2131232085, fg6.M0(i, null), new bu(this, a, (byte) 28), false);
                    if (!D && a > 0) {
                        K.b(2131232272, fg6.M0(2131745259, null), new hn9(this, (byte) 5), false);
                    }
                }
                if (!D) {
                    K.b(2131231515, fg6.M0(2131745256, null), new hn9(this, (byte) 6), false);
                }
                K.b0();
                this.P0.q(K);
                this.P0.show();
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                return true;
            }
        }
        return false;
    }

    public final void q0(int i, int i2) {
        op9 op9Var = this.Q;
        op9Var.l4 = op9Var.T2();
        b32 b32Var = new b32(getParentActivity(), this, false, false, true, getResourceProvider());
        b32Var.d3 = new pn9(this, b32Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.x0();
        b32Var.X0(1, true);
        b32Var.a0(i);
        b32Var.v4 = new on9(this, b32Var);
        b32Var.Z0 = new on9(this, b32Var);
        b32Var.Y0 = new qn9(this, b32Var);
        b32Var.v0();
        if (i2 != 0) {
            b32Var.I0(i2);
        }
        b32Var.v(true, false);
        b32Var.show();
    }

    public final boolean s0() {
        TL_iv.RichMessage l2;
        Runnable runnable;
        if (this.K == null || this.r != null || !this.Q.t2()) {
            return false;
        }
        if (this.N) {
            l2 = null;
        } else {
            l2 = this.Q.l2();
        }
        if (l2 == null && (runnable = this.M) != null) {
            runnable.run();
        }
        ts1 ts1Var = this.K.a0;
        if (l2 != null && !this.N) {
            op9 op9Var = this.Q;
            if (op9Var.n3() && !tq9.d(op9Var.u3, op9Var.v3) && ts1Var != null) {
                SpannableStringBuilder g = tq9.g(this.Q.u3);
                gw1 gw1Var = ts1Var.E3;
                if (ts1Var.F0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                yx3.m(spannableStringBuilder, ts1Var.F0.getPaint().getFontMetricsInt(), false, null, 0);
                um[] umVarArr = (um[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), um.class);
                if (umVarArr != null) {
                    for (um umVar : umVarArr) {
                        umVar.applyFontMetrics(ts1Var.F0.getPaint().getFontMetricsInt(), jm.f());
                    }
                }
                t89.c(spannableStringBuilder);
                if (gw1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    yw6.d0(ts1Var.R).U1(gw1Var.a(), gw1Var.N5(gw1Var.F5), charSequenceArr[0], yw6.d0(ts1Var.R).Y(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                ts1Var.setRichDraftPreview(null);
                if (ts1Var.F0.getText() != null) {
                    ts1Var.F0.getText().clear();
                }
                ts1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        yw6 mediaDataController = getMediaDataController();
        long a = this.K.a();
        gw1 gw1Var2 = this.K;
        mediaDataController.U1(a, gw1Var2.N5(gw1Var2.F5), "", null, null, null, null, 0L, false, false, l2);
        TL_iv.RichMessage richMessage = l2;
        if (ts1Var == null) {
            return true;
        }
        ts1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final en9 t0() {
        en9 focusedEditTextOrNull = this.Q.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.S0 = focusedEditTextOrNull;
            this.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        en9 en9Var = this.S0;
        if (en9Var != null) {
            return en9Var;
        }
        return this.Q.S2();
    }

    public final int u0(en9 en9Var) {
        if (en9Var == this.S0 && this.Q.getFocusedEditTextOrNull() != en9Var) {
            return Math.min(this.T0, en9Var.length());
        }
        return Math.max(0, en9Var.getSelectionEnd());
    }

    public final void v0() {
        if (j0()) {
            Activity parentActivity = getParentActivity();
            op9 op9Var = this.Q;
            Objects.requireNonNull(op9Var);
            r0(getResourceProvider(), parentActivity, new g92(op9Var, (byte) 0), new hn9(this, (byte) 4));
        } else if (i0()) {
            xj.I(getParentActivity(), this.K.a(), new sg9(this, (byte) 2), getResourceProvider());
        } else {
            w0(0, 0, true);
        }
    }

    public final void w0(final int i, final int i2, final boolean z) {
        ts1 ts1Var;
        e02 e02Var;
        if (j0()) {
            Activity parentActivity = getParentActivity();
            op9 op9Var = this.Q;
            Objects.requireNonNull(op9Var);
            r0(getResourceProvider(), parentActivity, new g92(op9Var, (byte) 0), new hn9(this, (byte) 4));
        } else if (this.K != null && this.Q.n3() && !this.Q.p3()) {
            if (!this.Q.P3()) {
                G0();
            } else if (!qh7.s1(this.currentAccount).E4()) {
                ts1 ts1Var2 = this.K.a0;
                if (ts1Var2 != null) {
                    this.N = true;
                    Runnable runnable = this.L;
                    if (runnable != null) {
                        runnable.run();
                    }
                    ts1Var2.C1(tq9.g(this.Q.u3), z, i, i2);
                    finishFragment();
                }
            } else {
                this.N = true;
                final ArrayList c3 = this.Q.c3();
                if (c3.isEmpty()) {
                    return;
                }
                final ArrayList E2 = this.Q.E2();
                final ArrayList B2 = this.Q.B2();
                final ArrayList a = sq9.a(this.currentAccount, c3);
                final long a2 = this.K.a();
                gw1 gw1Var = this.K;
                final k97 k97Var = gw1Var.F5;
                final k97 k97Var2 = gw1Var.m4;
                final vv1 vv1Var = gw1Var.D5;
                final long j7 = gw1Var.j7();
                final gca X6 = this.K.X6();
                final k97 k97Var3 = this.r;
                ?? r0 = new Runnable() {
                    @Override
                    public final void run() {
                        yn9.this.m0(k97Var3, c3, E2, B2, a, a2, k97Var, k97Var2, vv1Var, z, i, i2, X6, j7);
                    }
                };
                Runnable runnable2 = this.L;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (k97Var3 == null && (ts1Var = this.K.a0) != null && (e02Var = ts1Var.O3) != null) {
                    e02Var.v(null, z, i, i2, 0L);
                }
                if (i != 0 && k97Var3 == null) {
                    this.O0 = r0;
                    finishFragment();
                    return;
                }
                r0.run();
                finishFragment();
            }
        }
    }

    public final void x0(boolean z) {
        ArrayList arrayList = this.m0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            un9 un9Var = (un9) obj;
            if (((Integer) un9Var.getTag()).intValue() == 1) {
                un9Var.setEnabled(z);
            }
        }
    }

    public final void y0(boolean z, boolean z2) {
        un9 un9Var = this.r0;
        if (un9Var != null) {
            un9Var.setEnabled(z);
        }
        un9 un9Var2 = this.s0;
        if (un9Var2 != null) {
            un9Var2.setEnabled(z2);
        }
        un9 un9Var3 = this.t0;
        if (un9Var3 != null) {
            un9Var3.setEnabled(z);
        }
        un9 un9Var4 = this.u0;
        if (un9Var4 != null) {
            un9Var4.setEnabled(z);
        }
    }

    public final void z0(boolean z, boolean z2) {
        float f;
        int i;
        if (this.K0 != z || !z2) {
            this.K0 = z;
            if (z) {
                f = 1.15f;
            } else {
                f = 1.0f;
            }
            g99 g99Var = this.x0;
            if (z2) {
                g99Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(n63.h).start();
            } else {
                g99Var.animate().cancel();
                this.x0.setScaleX(f);
                this.x0.setScaleY(f);
            }
            g99 g99Var2 = this.x0;
            if (z) {
                i = svb.q7;
            } else {
                i = svb.G6;
            }
            qwb.s(g99Var2, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            d99 animatedDrawable = this.x0.getAnimatedDrawable();
            if (animatedDrawable != null) {
                if (z) {
                    if (animatedDrawable.b0 > 34) {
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

    public yn9(String str) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.G = new int[2];
        this.J = 1.0f;
        this.O = new ArrayList();
        this.g0 = new ArrayList();
        this.l0 = Integer.MAX_VALUE;
        this.m0 = new ArrayList();
        this.J0 = 0;
        this.L0 = -1;
        this.N0 = new hn9(this, (byte) 0);
        this.f = str;
    }

    public yn9(TL_iv.RichMessage richMessage) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.G = new int[2];
        this.J = 1.0f;
        this.O = new ArrayList();
        this.g0 = new ArrayList();
        this.l0 = Integer.MAX_VALUE;
        this.m0 = new ArrayList();
        this.J0 = 0;
        this.L0 = -1;
        this.N0 = new hn9(this, (byte) 0);
        this.b = richMessage;
    }
}
