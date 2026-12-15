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
public final class wp9 extends e implements qv7 {
    public b8c A0;
    public p54 B0;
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
    public ip9 I0;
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
    public jp9 O0;
    public qp9 P;
    public ed7 P0;
    public mr9 Q;
    public ValueAnimator Q0;
    public View R;
    public float R0;
    public View S;
    public bp9 S0;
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
    public p02 c0;
    public int d;
    public ImageView d0;
    public boolean e;
    public wc4 e0;
    public final String f;
    public LinearLayout f0;
    public final ArrayList g0;
    public CharSequence h;
    public ImageView h0;
    public uyb i0;
    public LinearLayout j0;
    public rp9 k0;
    public int l0;
    public final ArrayList m0;
    public CharSequence n;
    public LinearLayout n0;
    public LinearLayout o0;
    public LinearLayout p0;
    public sp9 q0;
    public db7 r;
    public sp9 r0;
    public ac2 s;
    public sp9 s0;
    public sp9 t0;
    public sp9 u0;
    public sp9 v0;
    public ws1 w;
    public FrameLayout w0;
    public final Rect x;
    public jb9 x0;
    public rm0 y;
    public v06 y0;
    public yk3 z0;

    public wp9(Editable editable) {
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
        this.N0 = new ep9(this, (byte) 0);
        this.a = editable;
    }

    public static String e0(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 7) {
                        if (i != 9) {
                            return null;
                        }
                        return ki6.M0(2131754864, null);
                    }
                    return ki6.M0(2131754859, null);
                }
                return ki6.M0(2131754850, null);
            }
            return ki6.M0(2131754855, null);
        }
        return ki6.M0(2131754849, null);
    }

    public static String g0(int i) {
        if (i == 1) {
            return ki6.M0(2131753658, null);
        }
        if (i == 2) {
            return ki6.M0(2131748808, null);
        }
        if (i == 16) {
            return ki6.M0(2131743447, null);
        }
        if (i == 8) {
            return ki6.M0(2131743993, null);
        }
        if (i == 256) {
            return ki6.M0(2131744822, null);
        }
        if (i == 4) {
            return ki6.M0(2131748061, null);
        }
        if (i == 65536) {
            return ki6.M0(2131749024, null);
        }
        if (i == 16384) {
            return ki6.M0(2131743981, null);
        }
        if (i != 32768) {
            return null;
        }
        return ki6.M0(2131743883, null);
    }

    public static void s0(cyb cybVar, Context context, Runnable runnable, Runnable runnable2) {
        vy0 g = ss9.g(1, cybVar, context, false);
        LinearLayout i = ss9.i(context, 1);
        g.N = i;
        ImageView k = jo4.k(context, 2131231609);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int M = bm.M(80.0f);
        int i2 = gyb.xi;
        ShapeDrawable H = gyb.H(M, gyb.u0(i2, cybVar));
        ezb M2 = izb.M(i2);
        k.setBackground(H);
        izb.j(k, H, M2, null, cybVar);
        i.addView(k, l3f.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131754026, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        int i3 = gyb.A6;
        izb.X(textView, i3, cybVar);
        TextView m = ft8.m(i, textView, l3f.t(-1, -2, 49, 25, 16, 25, 0), context);
        m.setText(bm.V2(ki6.M0(2131754027, null)));
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        izb.X(m, i3, cybVar);
        i.addView(m, l3f.t(-1, -2, 49, 25, 11, 25, 0));
        o61 i4 = n4c.i(24, cybVar, context, true);
        i4.setText(ki6.M0(2131754028, null));
        i.addView(i4, l3f.t(-1, 48, 49, 14, 31, 14, 0));
        o61 i5 = n4c.i(24, cybVar, context, false);
        i5.setText(ki6.M0(2131754029, null));
        i.addView(i5, l3f.t(-1, 48, 49, 14, 2, 14, 6));
        g.show();
        i4.setOnClickListener(new fp9(g, runnable2, (byte) 0));
        i5.setOnClickListener(new fp9(g, runnable, (byte) 1));
    }

    public final void A0(boolean z, boolean z2) {
        float f;
        int i;
        if (this.K0 != z || !z2) {
            this.K0 = z;
            if (z) {
                f = 1.15f;
            } else {
                f = 1.0f;
            }
            jb9 jb9Var = this.x0;
            if (z2) {
                jb9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(f73.h).start();
            } else {
                jb9Var.animate().cancel();
                this.x0.setScaleX(f);
                this.x0.setScaleY(f);
            }
            jb9 jb9Var2 = this.x0;
            if (z) {
                i = gyb.k7;
            } else {
                i = gyb.A6;
            }
            izb.s(jb9Var2, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            gb9 animatedDrawable = this.x0.getAnimatedDrawable();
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

    public final void B0() {
        ac2 ac2Var = this.s;
        int[] iArr = this.G;
        ac2Var.getLocationInWindow(iArr);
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
        iArr4[0] = (int) (iArr4[0] - (this.w.F0.getX() - bm.M(16.0f)));
    }

    public final void C0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wp9.C0():void");
    }

    public final void D0(int i, boolean z) {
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
                M3 = bm.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            f73 f73Var = f73.h;
            duration.setInterpolator(f73Var).withEndAction(new ep9(this, (byte) 1)).start();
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
                M4 = bm.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(f73Var).withEndAction(new ep9(this, (byte) 2)).start();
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(f73Var).withEndAction(new ep9(this, (byte) 3)).start();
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
            M = bm.M(30.0f);
        }
        linearLayout5.setTranslationY(M);
        uyb uybVar = this.i0;
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        uybVar.setVisibility(i3);
        uyb uybVar2 = this.i0;
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        uybVar2.setAlpha(f4);
        uyb uybVar3 = this.i0;
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        uybVar3.setScaleX(f5);
        uyb uybVar4 = this.i0;
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        uybVar4.setScaleY(f6);
        uyb uybVar5 = this.i0;
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = bm.M(30.0f);
        }
        uybVar5.setTranslationY(M2);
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

    public final void E0() {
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
        bp9 bp9Var;
        int max3;
        boolean z8;
        boolean z9;
        jwb textSelectionHelper = this.Q.getTextSelectionHelper();
        ArrayList arrayList = this.m0;
        if (!arrayList.isEmpty() && textSelectionHelper != null && textSelectionHelper.w()) {
            sp9 sp9Var = this.v0;
            boolean z10 = false;
            if (sp9Var != null) {
                mr9 mr9Var = this.Q;
                int[] K4 = mr9Var.K4();
                if (K4 != null && mr9Var.K3(K4[0], K4[1])) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                sp9Var.setSelected(z9);
            }
            boolean O3 = this.Q.O3();
            mr9 mr9Var2 = this.Q;
            if (O3) {
                jwb textSelectionHelper2 = mr9Var2.getTextSelectionHelper();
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
                    sp9 sp9Var2 = (sp9) obj;
                    sp9Var2.setSelected(this.Q.N3(((Integer) sp9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
                }
                if (i2 == i3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    bp9Var = this.Q.X4(i, i2);
                } else {
                    bp9Var = null;
                }
                int max4 = Math.max(0, Math.min(i4, i5));
                if (bp9Var == null) {
                    max3 = 0;
                } else {
                    max3 = Math.max(0, Math.min(Math.max(i4, i5), bp9Var.length()));
                }
                sp9 sp9Var3 = this.r0;
                if (sp9Var3 != null) {
                    if (bp9Var != null && max4 < max3 && lv9.h(bp9Var.getText(), max4, max3)) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    sp9Var3.setSelected(z8);
                }
                sp9 sp9Var4 = this.t0;
                if (sp9Var4 != null) {
                    if (bp9Var != null && max4 < max3 && lv9.g(bp9Var.getText(), max4, max3)) {
                        z10 = true;
                    }
                    sp9Var4.setSelected(z10);
                }
                y0(true);
                z0(z7, this.Q.n2());
            } else if (mr9Var2.z3()) {
                jwb textSelectionHelper3 = this.Q.getTextSelectionHelper();
                bp9 v2 = this.Q.v2(textSelectionHelper3.p0);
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
                    sp9 sp9Var5 = (sp9) obj2;
                    int intValue = ((Integer) sp9Var5.getTag()).intValue();
                    if (v2 != null && max < max2 && (v2.c(max, max2) & intValue) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    sp9Var5.setSelected(z6);
                }
                sp9 sp9Var6 = this.r0;
                if (sp9Var6 != null) {
                    if (v2 != null && max < max2 && lv9.h(v2.getText(), max, max2)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    sp9Var6.setSelected(z5);
                }
                sp9 sp9Var7 = this.t0;
                if (sp9Var7 != null) {
                    if (v2 != null && max < max2 && lv9.g(v2.getText(), max, max2)) {
                        z10 = true;
                    }
                    sp9Var7.setSelected(z10);
                }
                y0(true);
                z0(true, this.Q.n2());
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
                    sp9 sp9Var8 = (sp9) arrayList.get(i14);
                    int intValue2 = ((Integer) sp9Var8.getTag()).intValue();
                    if (z && this.Q.M3(intValue2, i10, i12, i11, i13)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    sp9Var8.setSelected(z4);
                    i14 = i15;
                }
                y0(!this.Q.L3());
                sp9 sp9Var9 = this.r0;
                if (sp9Var9 != null) {
                    if (z) {
                        Editable Q4 = this.Q.Q4(i10, i12, i11, i13);
                        if (Q4 == null) {
                            h = false;
                        } else {
                            h = lv9.h(Q4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (h) {
                            z3 = true;
                            sp9Var9.setSelected(z3);
                        }
                    }
                    z3 = false;
                    sp9Var9.setSelected(z3);
                }
                sp9 sp9Var10 = this.t0;
                if (sp9Var10 != null) {
                    if (z) {
                        Editable Q42 = this.Q.Q4(i10, i12, i11, i13);
                        if (Q42 == null) {
                            g = false;
                        } else {
                            g = lv9.g(Q42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (g) {
                            z2 = true;
                            sp9Var10.setSelected(z2);
                        }
                    }
                    z2 = false;
                    sp9Var10.setSelected(z2);
                }
                if (z && i10 == i11) {
                    z10 = true;
                }
                z0(z10, this.Q.n2());
            }
        }
    }

    public final void F0() {
        boolean z;
        float f;
        boolean t2 = this.Q.t2();
        aq9 aq9Var = this.Q.S3;
        if (aq9Var != null && !aq9Var.c.isEmpty()) {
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

    public final void G0() {
        boolean z;
        int i = 0;
        if (!oj7.s1(this.currentAccount).E4() && !ilc.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((sp9) obj).setPremiumLocked(z);
        }
    }

    public final void H0() {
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
        ft8.t(animate, f, 150L);
    }

    public final sp9 a0(int i, int i2, boolean z) {
        int i3;
        sp9 sp9Var = new sp9(i, getResourceProvider(), this.f0.getContext());
        if (z) {
            sp9Var.d();
            this.O.add(sp9Var);
        }
        sp9Var.setTag(Integer.valueOf(i2));
        sp9Var.setContentDescription(e0(i2));
        this.g0.add(sp9Var);
        LinearLayout linearLayout = this.f0;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(sp9Var, l3f.t(38, 38, 16, i3, 0, 0, 0));
        return sp9Var;
    }

    public final void b0(Context context, int i, int i2, boolean z) {
        int i3;
        sp9 sp9Var = new sp9(i, getResourceProvider(), context);
        if (z) {
            sp9Var.d();
            this.O.add(sp9Var);
        }
        sp9Var.setTag(Integer.valueOf(i2));
        sp9Var.setContentDescription(g0(i2));
        sp9Var.setOnClickListener(new w0(this, i2, (byte) 24));
        this.m0.add(sp9Var);
        LinearLayout linearLayout = this.j0;
        if (linearLayout.getChildCount() > 0) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        linearLayout.addView(sp9Var, l3f.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void c0(boolean z) {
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
        ofFloat.addUpdateListener(new gp9(this, (byte) 1));
        this.Q0.setInterpolator(f73.h);
        this.Q0.setDuration(250L);
        this.Q0.start();
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        ArrayList arrayList = this.O;
        arrayList.clear();
        this.P = new qp9(this, context);
        setHasOwnBackground(true);
        this.P.setFocusable(true);
        this.P.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.P.setDefaultFocusHighlightEnabled(false);
        }
        this.F0 = oj7.d1().getInt("kbd_height", bm.M(200.0f));
        this.G0 = oj7.d1().getInt("kbd_height_land3", bm.M(200.0f));
        ?? obj = new Object();
        this.I0 = obj;
        this.P.r.add(obj);
        mr9 mr9Var = new mr9(context, this.currentAccount, getResourceProvider(), new nx8(this, (byte) 9));
        this.Q = mr9Var;
        mr9Var.setFileRefParentObject(this.r);
        this.P.addView(this.Q, l3f.e(-1, -1, 119));
        this.P.addView(this.Q.getOverlayView(), l3f.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            mr9 mr9Var2 = this.Q;
            ArrayList arrayList2 = mr9Var2.u3;
            mr9Var2.t3 = richMessage;
            mr9.Z2(arrayList2, richMessage.blocks, mr9Var2.v3);
            mr9Var2.Z3();
            for (int i = 0; i < arrayList2.size(); i++) {
                mr9Var2.D4((wl0) arrayList2.get(i));
            }
            mr9Var2.h3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                mr9 mr9Var3 = this.Q;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = mr9Var3.v3;
                ArrayList arrayList3 = mr9Var3.u3;
                if (!TextUtils.isEmpty(charSequence)) {
                    mr9.Z2(arrayList3, rs9.b(charSequence), hashMap);
                }
                arrayList3.addAll(mr9Var3.E4(tr9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    mr9.Z2(arrayList3, rs9.b(charSequence2), hashMap);
                }
                mr9Var3.Z3();
                mr9Var3.h3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.Q.setInitialText(editable);
                }
            }
        }
        aq9 aq9Var = this.Q.S3;
        if (aq9Var != null) {
            aq9Var.j();
        }
        View view = new View(context);
        this.R = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i2 = gyb.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i2), gyb.p1(0.0f, getThemedColor(i2))}));
        this.P.addView(this.R, l3f.e(-1, 68, 55));
        View view2 = new View(context);
        this.S = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{gyb.p1(0.0f, getThemedColor(i2)), getThemedColor(i2)}));
        this.P.addView(this.S, l3f.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClipChildren(false);
        this.T.setClipToPadding(false);
        this.P.addView(this.T, l3f.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setImageResource(2131231246);
        ImageView imageView2 = this.U;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.U;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = gyb.c6;
        imageView3.setBackground(new vp9(gyb.W(themedColor, gyb.s(themedColor2, getThemedColor(i3)), bm.M(22.0f), bm.M(22.0f))));
        ImageView imageView4 = this.U;
        int i4 = gyb.A6;
        cyb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        izb.s(imageView4, i4, resourceProvider, mode);
        v9f.a(this.U);
        this.U.setContentDescription(ki6.M0(2131754874, null));
        this.U.setOnClickListener(new dp9(this, (byte) 2));
        this.T.addView(this.U, l3f.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(0);
        this.V.setBackground(new vp9(gyb.Y(bm.M(22.0f), getThemedColor(i2))));
        this.T.addView(this.V, l3f.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setImageResource(2131231605);
        this.W.setScaleType(scaleType);
        izb.R(this.W, gyb.c0(getThemedColor(i3), 1, -1), null, izb.M(i3), getResourceProvider());
        izb.s(this.W, i4, getResourceProvider(), mode);
        v9f.a(this.W);
        this.W.setContentDescription(ki6.M0(2131743445, null));
        this.W.setOnClickListener(new dp9(this, (byte) 3));
        this.V.addView(this.W, l3f.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.X = imageView6;
        imageView6.setImageResource(2131231588);
        this.X.setScaleType(scaleType);
        izb.R(this.X, gyb.c0(getThemedColor(i3), 1, -1), null, izb.M(i3), getResourceProvider());
        izb.s(this.X, i4, getResourceProvider(), mode);
        v9f.a(this.X);
        this.X.setContentDescription(ki6.M0(2131745984, null));
        this.X.setOnClickListener(new dp9(this, (byte) 4));
        this.V.addView(this.X, l3f.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.Z.setClipToPadding(false);
        this.P.addView(this.Z, l3f.e(-1, 160, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.a0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.a0.setClipToPadding(false);
        this.Z.addView(this.a0, l3f.e(-1, 160, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.b0.setClipChildren(false);
        this.b0.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.a0.addView(this.b0, l3f.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y = frameLayout4;
        this.a0.addView(frameLayout4, l3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.d0 = imageView7;
        imageView7.setImageDrawable(new sc(context));
        this.d0.setScaleType(scaleType);
        izb.s(this.d0, i4, getResourceProvider(), mode);
        this.d0.setBackground(new vp9(gyb.W(getThemedColor(i2), gyb.s(getThemedColor(i2), getThemedColor(i3)), bm.M(22.0f), bm.M(22.0f))));
        this.b0.addView(this.d0, l3f.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        v9f.a(this.d0);
        this.d0.setContentDescription(ki6.M0(2131755003, null));
        this.d0.setOnClickListener(new dp9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new vp9(gyb.Y(bm.M(22.0f), getThemedColor(i2))));
        frameLayout5.addView(frameLayout6, l3f.e(-2, 44, 81));
        wc4 wc4Var = new wc4(context, (byte) 1);
        this.e0 = wc4Var;
        wc4Var.setClipToOutline(true);
        this.e0.setOutlineProvider(new sj((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.f0 = linearLayout3;
        linearLayout3.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        this.f0.setOrientation(0);
        this.e0.addView(this.f0);
        frameLayout6.addView(this.e0, l3f.c(-1.0f, -1));
        p02 p02Var = new p02(context, 24);
        this.c0 = p02Var;
        p02Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        izb.s(this.c0, i4, getResourceProvider(), mode);
        izb.R(this.c0, gyb.W(getThemedColor(i2), getThemedColor(i3), bm.M(20.0f), bm.M(20.0f)), izb.M(i2), izb.M(i3), getResourceProvider());
        this.c0.j(n02.e, false);
        this.f0.addView(this.c0, l3f.r(38, 38, 16));
        v9f.a(this.c0);
        this.c0.setContentDescription(ki6.M0(2131754880, null));
        this.c0.setOnClickListener(new dp9(this, (byte) 6));
        a0(2131231602, 1, false).setOnClickListener(new ny8(this, context, (byte) 8));
        a0(2131231574, 2, true).setOnClickListener(new dp9(this, (byte) 7));
        a0(2131231591, 4, true).setOnClickListener(new dp9(this, (byte) 8));
        a0(2131231576, 7, true).setOnClickListener(new dp9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.h0 = imageView8;
        imageView8.setImageResource(2131232515);
        this.h0.setScaleType(scaleType);
        izb.s(this.h0, i4, getResourceProvider(), mode);
        izb.R(this.h0, gyb.W(getThemedColor(i2), getThemedColor(i3), bm.M(20.0f), bm.M(20.0f)), izb.M(i2), izb.M(i3), getResourceProvider());
        this.f0.addView(this.h0, l3f.t(38, 38, 16, 2, 0, 0, 0));
        v9f.a(this.h0);
        this.h0.setContentDescription(ki6.M0(2131754917, null));
        this.h0.setOnClickListener(new dp9(this, (byte) 11));
        this.b0.addView(frameLayout5, l3f.l(1.0f, 0, 44));
        uyb uybVar = new uyb((byte) 12, context, this);
        this.i0 = uybVar;
        uybVar.setOrientation(0);
        this.i0.setClipToPadding(false);
        this.i0.setClipChildren(false);
        this.i0.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.Z.addView(this.i0, l3f.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.w0.setClipToPadding(false);
        this.w0.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.Z.addView(this.w0, l3f.e(80, 60, 81));
        ?? imageView9 = new ImageView(context);
        this.x0 = imageView9;
        imageView9.f(2131624044, bm.M(16.0f), bm.M(16.0f), null);
        gb9 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.x0.setScaleType(scaleType);
        izb.s(this.x0, i4, getResourceProvider(), mode);
        this.x0.setBackground(new vp9(gyb.Y(bm.M(22.0f), getThemedColor(i2))));
        this.w0.addView(this.x0, l3f.e(-1, -1, 119));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new vp9(gyb.Y(bm.M(22.0f), getThemedColor(i2))));
        this.i0.addView(frameLayout8, l3f.c(44.0f, -2));
        rp9 rp9Var = new rp9(this, context);
        this.k0 = rp9Var;
        rp9Var.setHorizontalScrollBarEnabled(false);
        this.k0.setClipToOutline(true);
        this.k0.setOutlineProvider(new sj((byte) 14));
        frameLayout8.addView(this.k0, l3f.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.j0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.j0.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        this.k0.addView(this.j0, new FrameLayout.LayoutParams(-2, -1));
        b0(context, 2131231205, 1, false);
        b0(context, 2131231207, 2, false);
        b0(context, 2131231213, 16, false);
        b0(context, 2131231212, 8, false);
        b0(context, 2131231211, 256, false);
        b0(context, 2131231558, 4, false);
        b0(context, 2131231208, 65536, true);
        b0(context, 2131231589, 16384, true);
        b0(context, 2131231590, 32768, true);
        sp9 sp9Var = new sp9(2131231587, getResourceProvider(), context);
        this.v0 = sp9Var;
        sp9Var.setContentDescription(ki6.M0(2131746082, null));
        this.v0.setOnClickListener(new dp9(this, (byte) 12));
        LinearLayout linearLayout5 = this.j0;
        linearLayout5.addView(this.v0, l3f.t(38, 38, 16, linearLayout5.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        sp9 sp9Var2 = new sp9(2131231555, getResourceProvider(), context);
        this.s0 = sp9Var2;
        sp9Var2.setContentDescription(ki6.M0(2131745650, null));
        this.s0.setOnClickListener(new dp9(this, (byte) 13));
        LinearLayout linearLayout6 = this.j0;
        linearLayout6.addView(this.s0, l3f.t(38, 38, 16, linearLayout6.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.o0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.o0.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        this.o0.setBackground(new vp9(gyb.Y(bm.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.o0, l3f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        sp9 sp9Var3 = new sp9(2131231753, getResourceProvider(), context);
        this.r0 = sp9Var3;
        sp9Var3.setContentDescription(ki6.M0(2131751703, null));
        this.r0.setOnClickListener(new dp9(this, (byte) 14));
        this.o0.addView(this.r0, l3f.r(38, 38, 16));
        sp9 sp9Var4 = new sp9(2131232087, getResourceProvider(), context);
        this.t0 = sp9Var4;
        sp9Var4.setContentDescription(ki6.M0(2131754857, null));
        this.t0.setOnClickListener(new dp9(this, (byte) 15));
        this.o0.addView(this.t0, l3f.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.p0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.p0.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        this.p0.setBackground(new vp9(gyb.Y(bm.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.p0, l3f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        sp9 sp9Var5 = new sp9(2131231576, getResourceProvider(), context);
        this.u0 = sp9Var5;
        sp9Var5.d();
        arrayList.add(this.u0);
        this.u0.setContentDescription(ki6.M0(2131754859, null));
        this.u0.setOnClickListener(new dp9(this, (byte) 16));
        this.p0.addView(this.u0, l3f.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.n0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.n0.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        this.n0.setBackground(new vp9(gyb.Y(bm.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.n0, 0, l3f.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        sp9 sp9Var6 = new sp9(0, getResourceProvider(), context);
        this.q0 = sp9Var6;
        sp9Var6.setImageDrawable(new sc(context));
        this.q0.setContentDescription(ki6.M0(2131755003, null));
        this.q0.setOnClickListener(new dp9(this, (byte) 0));
        this.n0.addView(this.q0, l3f.r(38, 38, 16));
        yk3 yk3Var = new yk3(this, context, this.r != null ? 2131231508 : j0() ? 2131231518 : 2131232720, getResourceProvider());
        this.z0 = yk3Var;
        yk3Var.setBackground(new vp9(gyb.Y(bm.M(22.0f), getThemedColor(gyb.Je))));
        v9f.a(this.z0);
        this.b0.addView(this.z0, l3f.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.z0.setContentDescription(ki6.M0(2131745274, null));
        this.z0.setOnClickListener(new dp9(this, (byte) 1));
        this.z0.setOnLongClickListener(new yt(this, (byte) 13));
        yk3 yk3Var2 = this.z0;
        if (yk3Var2 != null) {
            yk3Var2.setLocked(k0());
        }
        this.P.setPadding(0, bm.m, 0, 0);
        f0();
        D0(0, false);
        F0();
        this.P.getViewTreeObserver().addOnGlobalFocusChangeListener(new k92(this, (byte) 2));
        G0();
        if (this.e) {
            this.Q.F2();
            this.e = false;
        }
        qp9 qp9Var = this.P;
        this.fragmentView = qp9Var;
        return qp9Var;
    }

    public final void d0() {
        FrameLayout.LayoutParams layoutParams;
        int max;
        p54 p54Var = this.B0;
        if (p54Var != null && (layoutParams = (FrameLayout.LayoutParams) p54Var.getLayoutParams()) != null) {
            int h0 = h0();
            qp9 qp9Var = this.P;
            if (qp9Var == null) {
                max = h0();
            } else {
                max = Math.max(h0(), ((qp9Var.getMeasuredHeight() - this.P.getPaddingTop()) - bm.M(240.0f)) - this.U0);
            }
            int round = Math.round(((max - h0) * this.R0) + h0);
            if (layoutParams.height != round) {
                layoutParams.height = round;
                this.B0.setLayoutParams(layoutParams);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.k5) {
            yk3 yk3Var = this.z0;
            if (yk3Var != null) {
                yk3Var.setLocked(k0());
            }
            G0();
        }
    }

    public final void f0() {
        FrameLayout.LayoutParams layoutParams;
        p54 p54Var = this.B0;
        if (p54Var != null && (layoutParams = (FrameLayout.LayoutParams) p54Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.U0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.B0.setLayoutParams(layoutParams);
            }
        }
        d0();
        int max = Math.max(Math.max(this.E0, this.U0), this.V0);
        this.Q.setPadding(0, bm.M(60.0f), 0, bm.M(110.0f) + max);
        mr9 mr9Var = this.Q;
        int i3 = this.U0;
        int i4 = this.V0;
        int i5 = this.E0;
        mr9Var.X3 = i3;
        mr9Var.Y3 = i4;
        mr9Var.Z3 = i5;
        int i6 = -max;
        this.Z.setTranslationY(i6);
        this.S.setTranslationY(i6 + this.U0);
    }

    public final int h0() {
        int i;
        Point point = bm.q;
        if (point.x > point.y) {
            i = this.G0;
        } else {
            i = this.F0;
        }
        if (i <= 0) {
            return bm.M(200.0f);
        }
        return i;
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final void i0(boolean z) {
        if (this.D0) {
            this.D0 = false;
            p54 p54Var = this.B0;
            if (p54Var != null) {
                p54Var.r(false);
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
        p54 p54Var2 = this.B0;
        if (p54Var2 != null) {
            p54Var2.setTranslationY(0.0f);
            this.B0.setVisibility(8);
        }
        if (this.C0 || this.E0 != 0) {
            this.C0 = false;
            this.E0 = 0;
            f0();
        }
        p02 p02Var = this.c0;
        if (p02Var != null) {
            p02Var.j(n02.e, z);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        mr9 mr9Var = this.Q;
        if (mr9Var != null && mr9Var.w3.w()) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final boolean j0() {
        gw1 gw1Var;
        if (this.r == null && (gw1Var = this.K) != null && gw1Var.T7()) {
            return true;
        }
        return false;
    }

    public final boolean k0() {
        if (!oj7.s1(this.currentAccount).E4() && !ilc.h(this.currentAccount).p()) {
            mr9 mr9Var = this.Q;
            if (rs9.d(mr9Var.u3, mr9Var.v3)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void l0(Context context, View view) {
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
        v06 v06Var = this.y0;
        if (v06Var != null) {
            v06Var.v();
            this.y0 = null;
        }
        if (!oj7.s1(this.currentAccount).E4() && !ilc.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        final wl0 T2 = this.Q.T2();
        final v06 L = v06.L(this, view);
        L.h0 = true;
        v06 M = L.M();
        M.b(2131231246, ki6.M0(2131753742, null), new uo1(L, (byte) 6), false);
        M.k();
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        M.i(z2, 2131231565, null, ki6.M0(2131754015, null), new Runnable(this) {
            public final wp9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                v06 v06Var2 = L;
                wl0 wl0Var = T2;
                wp9 wp9Var = this.b;
                switch (b) {
                    case 0:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading1());
                        v06Var2.v();
                        return;
                    case 1:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading2());
                        v06Var2.v();
                        return;
                    case 2:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading3());
                        v06Var2.v();
                        return;
                    case 3:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading4());
                        v06Var2.v();
                        return;
                    case 4:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading5());
                        v06Var2.v();
                        return;
                    default:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading6());
                        v06Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, joa.S0 + 2);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading2)) {
            z3 = true;
        } else {
            z3 = false;
        }
        M.i(z3, 2131231566, null, ki6.M0(2131754014, null), new Runnable(this) {
            public final wp9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                v06 v06Var2 = L;
                wl0 wl0Var = T2;
                wp9 wp9Var = this.b;
                switch (b) {
                    case 0:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading1());
                        v06Var2.v();
                        return;
                    case 1:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading2());
                        v06Var2.v();
                        return;
                    case 2:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading3());
                        v06Var2.v();
                        return;
                    case 3:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading4());
                        v06Var2.v();
                        return;
                    case 4:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading5());
                        v06Var2.v();
                        return;
                    default:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading6());
                        v06Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, joa.S0 + 1);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading3)) {
            z4 = true;
        } else {
            z4 = false;
        }
        M.i(z4, 2131231567, null, ki6.M0(2131754013, null), new Runnable(this) {
            public final wp9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                v06 v06Var2 = L;
                wl0 wl0Var = T2;
                wp9 wp9Var = this.b;
                switch (b) {
                    case 0:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading1());
                        v06Var2.v();
                        return;
                    case 1:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading2());
                        v06Var2.v();
                        return;
                    case 2:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading3());
                        v06Var2.v();
                        return;
                    case 3:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading4());
                        v06Var2.v();
                        return;
                    case 4:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading5());
                        v06Var2.v();
                        return;
                    default:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading6());
                        v06Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, joa.S0);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading4)) {
            z5 = true;
        } else {
            z5 = false;
        }
        M.i(z5, 2131231568, null, ki6.M0(2131754012, null), new Runnable(this) {
            public final wp9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                v06 v06Var2 = L;
                wl0 wl0Var = T2;
                wp9 wp9Var = this.b;
                switch (b) {
                    case 0:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading1());
                        v06Var2.v();
                        return;
                    case 1:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading2());
                        v06Var2.v();
                        return;
                    case 2:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading3());
                        v06Var2.v();
                        return;
                    case 3:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading4());
                        v06Var2.v();
                        return;
                    case 4:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading5());
                        v06Var2.v();
                        return;
                    default:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading6());
                        v06Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, joa.S0 - 1);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading5)) {
            z6 = true;
        } else {
            z6 = false;
        }
        M.i(z6, 2131231569, null, ki6.M0(2131754011, null), new Runnable(this) {
            public final wp9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                v06 v06Var2 = L;
                wl0 wl0Var = T2;
                wp9 wp9Var = this.b;
                switch (b) {
                    case 0:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading1());
                        v06Var2.v();
                        return;
                    case 1:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading2());
                        v06Var2.v();
                        return;
                    case 2:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading3());
                        v06Var2.v();
                        return;
                    case 3:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading4());
                        v06Var2.v();
                        return;
                    case 4:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading5());
                        v06Var2.v();
                        return;
                    default:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading6());
                        v06Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, joa.S0 - 2);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading6)) {
            z7 = true;
        } else {
            z7 = false;
        }
        M.i(z7, 2131231570, null, ki6.M0(2131754010, null), new Runnable(this) {
            public final wp9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                v06 v06Var2 = L;
                wl0 wl0Var = T2;
                wp9 wp9Var = this.b;
                switch (b) {
                    case 0:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading1());
                        v06Var2.v();
                        return;
                    case 1:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading2());
                        v06Var2.v();
                        return;
                    case 2:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading3());
                        v06Var2.v();
                        return;
                    case 3:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading4());
                        v06Var2.v();
                        return;
                    case 4:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading5());
                        v06Var2.v();
                        return;
                    default:
                        wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading6());
                        v06Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, joa.S0 - 3);
        if (T2 != null && mr9.F3(T2.b)) {
            z8 = true;
        } else {
            z8 = false;
        }
        up9 up9Var = new up9(context, 2131231564);
        up9Var.a(z);
        int i = gyb.A8;
        up9Var.d = i;
        L.i(z8, 0, up9Var, ki6.M0(2131754016, null), new j20(L, M, (byte) 10));
        L.B().a.setTypeface(bm.o());
        c8 B = L.B();
        float f6 = 9.0f;
        if (ki6.a0) {
            f = 18.0f;
        } else {
            f = 9.0f;
        }
        int M2 = bm.M(f);
        if (ki6.a0) {
            f2 = 9.0f;
        } else {
            f2 = 18.0f;
        }
        B.setPadding(M2, 0, bm.M(f2), 0);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph)) {
            z9 = true;
        } else {
            z9 = false;
        }
        L.i(z9, 2131231603, null, ki6.M0(2131753973, null), new cp9(this, T2, (byte) 4));
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote)) {
            z10 = true;
        } else {
            z10 = false;
        }
        L.i(z10, 2131231587, null, ki6.M0(2131753981, null), new cp9(this, T2, (byte) 5));
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote)) {
            z11 = true;
        } else {
            z11 = false;
        }
        up9 up9Var2 = new up9(context, 2131231586);
        up9Var2.a(z);
        up9Var2.d = i;
        L.i(z11, 0, up9Var2, ki6.M0(2131753982, null), new cp9(this, T2, (byte) 1));
        c8 B2 = L.B();
        if (ki6.a0) {
            f3 = 18.0f;
        } else {
            f3 = 9.0f;
        }
        int M3 = bm.M(f3);
        if (ki6.a0) {
            f4 = 9.0f;
        } else {
            f4 = 18.0f;
        }
        B2.setPadding(M3, 0, bm.M(f4), 0);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted)) {
            z12 = true;
        } else {
            z12 = false;
        }
        L.i(z12, 2131231558, null, ki6.M0(2131754040, null), new cp9(this, T2, (byte) 2));
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockFooter)) {
            z13 = true;
        } else {
            z13 = false;
        }
        up9 up9Var3 = new up9(context, 2131231561);
        up9Var3.a(z);
        up9Var3.d = i;
        L.i(z13, 0, up9Var3, ki6.M0(2131754017, null), new cp9(this, T2, (byte) 3));
        c8 B3 = L.B();
        if (ki6.a0) {
            f5 = 18.0f;
        } else {
            f5 = 9.0f;
        }
        int M4 = bm.M(f5);
        if (!ki6.a0) {
            f6 = 18.0f;
        }
        B3.setPadding(M4, 0, bm.M(f6), 0);
        L.c0();
        this.y0 = L;
    }

    public final void m0() {
        ar9 ar9Var = this.Q.w3;
        if (ar9Var != null && ar9Var.w()) {
            p0();
            return;
        }
        new tn9(this.currentAccount, getResourceProvider(), new kp9(this, (byte) 0), getParentActivity()).show();
    }

    public final void n0(db7 db7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, db7 db7Var2, db7 db7Var3, vv1 vv1Var, boolean z, int i, int i2, dea deaVar, long j2) {
        int i3 = this.currentAccount;
        if (db7Var != null) {
            k5 a = k5.a(i3);
            gw1 gw1Var = this.K;
            tr3 tr3Var = tga.J;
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
                tga.j(pageBlock2, identityHashMap);
            }
            tga.B(a.a).u(db7Var, richMessage, arrayList4, gw1Var, false);
            return;
        }
        tga.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, db7Var2, db7Var3, vv1Var, z, i, i2, deaVar, 0L, j2, 0L);
    }

    public final void o0() {
        if (!ilc.h(this.currentAccount).p()) {
            showDialog(new ut8((e) this, 43, true));
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent != null && intent.getData() != null) {
                    mr9 mr9Var = this.Q;
                    Uri data = intent.getData();
                    if (data == null) {
                        mr9Var.getClass();
                        return;
                    } else if (mr9Var.getContext() != null) {
                        Utilities.e.b(new gk9(mr9Var, data, (byte) 14));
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
                p54 p54Var = this.B0;
                if (p54Var != null) {
                    p54Var.r(false);
                    this.B0.z();
                }
                c0(false);
                return false;
            }
        } else if (this.C0) {
            i0(true);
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
            t0();
            this.W0 = true;
        }
        if (!bm.R1() && this.s != null && this.w != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            ac2 ac2Var = this.s;
            this.y = ac2Var.r;
            ac2Var.e = false;
            ac2Var.invalidate();
            this.w.setAlpha(0.0f);
            this.w.p2.setVisibility(4);
            B0();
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
            ofFloat.addUpdateListener(new gp9(this, (byte) 0));
            ofFloat.addListener(new c98(this, runnable, (byte) 11));
            FrameLayout frameLayout = this.T;
            if (!z) {
                Property property = View.ALPHA;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, property, 0.0f);
                FrameLayout frameLayout2 = this.T;
                Property property2 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, property2, -bm.M(16.0f)), ObjectAnimator.ofFloat(this.a0, property, 0.0f), ObjectAnimator.ofFloat(this.a0, property2, bm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.R, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.S, property, 1.0f, 0.0f));
            } else {
                Property property3 = View.ALPHA;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, property3, 0.0f, 1.0f);
                FrameLayout frameLayout3 = this.T;
                Property property4 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, property4, -bm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.a0, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.a0, property4, bm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.R, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.S, property3, 0.0f, 1.0f));
            }
            animatorSet.setDuration(420L);
            animatorSet.setInterpolator(f73.h);
            this.P.post(new zt(animatorSet, (byte) 1));
            return animatorSet;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        uv7.f(this.currentAccount).b(this, uv7.k5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ip9 ip9Var;
        uv7.f(this.currentAccount).n(this, uv7.k5);
        if (!this.W0) {
            t0();
            this.W0 = true;
        }
        jp9 jp9Var = this.O0;
        if (jp9Var != null) {
            this.O0 = null;
            bm.f3(jp9Var);
        }
        ed7 ed7Var = this.P0;
        if (ed7Var != null) {
            ed7Var.g();
            this.P0 = null;
        }
        mr9 mr9Var = this.Q;
        if (mr9Var != null) {
            mr9Var.J2();
        }
        b8c b8cVar = this.A0;
        if (b8cVar != null) {
            b8cVar.a();
        }
        super.onFragmentDestroy();
        p54 p54Var = this.B0;
        if (p54Var != null) {
            p54Var.A();
        }
        qp9 qp9Var = this.P;
        if (qp9Var != null && (ip9Var = this.I0) != null) {
            qp9Var.r.remove(ip9Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.U0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
        layoutParams.height = bm.M(68.0f) + this.U0;
        this.S.setLayoutParams(layoutParams);
        f0();
    }

    @Override
    public final rdd onInsetsInternal(View view, rdd rddVar) {
        boolean z;
        v06 v06Var;
        xw5 f = rddVar.a.f(3);
        int i = rddVar.a.f(8).d;
        this.V0 = i;
        int i2 = i - f.d;
        boolean z2 = this.H0;
        if (i2 > bm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.H0 = z;
        if (z && i2 > bm.M(50.0f) && !bm.E && !bm.R1()) {
            Point point = bm.q;
            if (point.x > point.y) {
                this.G0 = i2;
                oj7.d1().edit().putInt("kbd_height_land3", this.G0).commit();
            } else {
                this.F0 = i2;
                oj7.d1().edit().putInt("kbd_height", this.F0).commit();
            }
        }
        if (this.H0 && !z2 && this.C0 && !this.D0) {
            i0(false);
        }
        if (!this.H0 && z2 && (v06Var = this.y0) != null) {
            v06Var.v();
            this.y0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return rdd.b;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = gyb.X5;
            int themedColor = getThemedColor(i);
            int i2 = gyb.c6;
            int themedColor2 = getThemedColor(i2);
            int i3 = gyb.Je;
            int themedColor3 = getThemedColor(i3);
            if (!this.a1 || themedColor != this.X0 || themedColor2 != this.Y0 || themedColor3 != this.Z0) {
                this.a1 = true;
                this.X0 = themedColor;
                this.Y0 = themedColor2;
                this.Z0 = themedColor3;
                View view = this.R;
                if (view != null) {
                    view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), gyb.p1(0.0f, getThemedColor(i))}));
                }
                View view2 = this.S;
                if (view2 != null) {
                    view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{gyb.p1(0.0f, getThemedColor(i)), getThemedColor(i)}));
                }
                ImageView imageView = this.U;
                if (imageView != null) {
                    imageView.setBackground(new vp9(gyb.W(getThemedColor(i), gyb.s(getThemedColor(i), getThemedColor(i2)), bm.M(22.0f), bm.M(22.0f))));
                }
                LinearLayout linearLayout = this.V;
                if (linearLayout != null) {
                    linearLayout.setBackground(new vp9(gyb.Y(bm.M(22.0f), getThemedColor(i))));
                }
                ImageView imageView2 = this.d0;
                if (imageView2 != null) {
                    imageView2.setBackground(new vp9(gyb.W(getThemedColor(i), gyb.s(getThemedColor(i), getThemedColor(i2)), bm.M(22.0f), bm.M(22.0f))));
                }
                jb9 jb9Var = this.x0;
                if (jb9Var != null) {
                    jb9Var.setBackground(new vp9(gyb.Y(bm.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout2 = this.o0;
                if (linearLayout2 != null) {
                    linearLayout2.setBackground(new vp9(gyb.Y(bm.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout3 = this.p0;
                if (linearLayout3 != null) {
                    linearLayout3.setBackground(new vp9(gyb.Y(bm.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout4 = this.n0;
                if (linearLayout4 != null) {
                    linearLayout4.setBackground(new vp9(gyb.Y(bm.M(22.0f), getThemedColor(i))));
                }
                yk3 yk3Var = this.z0;
                if (yk3Var != null) {
                    yk3Var.setBackground(new vp9(gyb.Y(bm.M(22.0f), getThemedColor(i3))));
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        mr9 mr9Var;
        int i;
        mr9 mr9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (mr9Var2 = this.Q) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (!mr9Var2.b2(i, i2)) {
                mr9Var2.post(new lq9(mr9Var2, i, i2, (byte) 0));
            }
        } else if (z && !z2) {
            if ((this.b != null || this.f != null) && (mr9Var = this.Q) != null && !mr9Var.d3()) {
                mr9Var.post(new i92(mr9Var, (byte) 5));
            }
        }
    }

    public final void p0() {
        dr9 j2 = this.Q.j2();
        if (j2 != null) {
            TL_iv.RichMessage a = j2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            b1 b1Var = new b1(getParentActivity(), getResourceProvider());
            b1Var.j1(a);
            b1Var.b2 = new ah2(j2, (byte) 21);
            b1Var.show();
        }
    }

    public final boolean q0(View view) {
        int i;
        gw1 gw1Var = this.K;
        if (gw1Var != null && this.r == null && !gw1Var.T7() && this.Q.n3() && !this.Q.p3()) {
            if (!this.Q.P3()) {
                H0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> c3 = this.Q.c3();
            if (!c3.isEmpty()) {
                ed7 ed7Var = this.P0;
                if (ed7Var != null) {
                    ed7Var.f(false);
                    this.P0 = null;
                }
                ed7 ed7Var2 = new ed7(getParentActivity(), getResourceProvider());
                this.P0 = ed7Var2;
                ed7Var2.setOnDismissListener(new bj8(this, (byte) 5));
                long a = this.K.a();
                db7 db7Var = this.K.F5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = oj7.s1(this.currentAccount).y1(a);
                tL_message.from_id = oj7.s1(this.currentAccount).y1(ilc.h(this.currentAccount).e());
                tL_message.flags2 |= 8192;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = c3;
                richMessage.photos = this.Q.E2();
                tL_message.rich_message.documents = this.Q.B2();
                if (db7Var != null && !db7Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = db7Var.f1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                db7 db7Var2 = new db7(this.currentAccount, tL_message, false, false);
                if (db7Var != null && !db7Var.p) {
                    db7Var2.C = db7Var;
                }
                db7Var2.B0 = true;
                db7Var2.X2 = Boolean.TRUE;
                db7Var2.n0(null);
                db7Var2.w1 = true;
                this.P0.r(jo4.t(db7Var2));
                this.z0.setScaleX(1.0f);
                this.z0.setScaleY(1.0f);
                i02 s = this.P0.s(this.z0, true, new dp9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new vp9(gyb.Y(bm.M(22.0f), getThemedColor(gyb.xi))));
                    ed7 ed7Var3 = this.P0;
                    int M = bm.M(44.0f);
                    ed7Var3.p0 = true;
                    ed7Var3.Y = M;
                }
                v06 K = v06.K(this, this.z0);
                boolean D = wlc.D(this.K.h());
                if (this.K.L4()) {
                    if (D) {
                        i = 2131745148;
                    } else {
                        i = 2131745499;
                    }
                    K.b(2131232087, ki6.M0(i, null), new hu(this, a, (byte) 28), false);
                    if (!D && a > 0) {
                        K.b(2131232274, ki6.M0(2131745220, null), new ep9(this, (byte) 5), false);
                    }
                }
                if (!D) {
                    K.b(2131231515, ki6.M0(2131745217, null), new ep9(this, (byte) 6), false);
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

    public final void r0(int i, int i2) {
        mr9 mr9Var = this.Q;
        mr9Var.l4 = mr9Var.T2();
        b32 b32Var = new b32(getParentActivity(), this, false, false, true, getResourceProvider());
        b32Var.d3 = new np9(this, b32Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.E0();
        b32Var.X0(1, true);
        b32Var.a0(i);
        b32Var.v4 = new mp9(this, b32Var);
        b32Var.Z0 = new mp9(this, b32Var);
        b32Var.Y0 = new op9(this, b32Var);
        b32Var.v0();
        if (i2 != 0) {
            b32Var.I0(i2);
        }
        b32Var.v(true, false);
        b32Var.show();
    }

    public final boolean t0() {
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
        ws1 ws1Var = this.K.a0;
        if (l2 != null && !this.N) {
            mr9 mr9Var = this.Q;
            if (mr9Var.n3() && !rs9.d(mr9Var.u3, mr9Var.v3) && ws1Var != null) {
                SpannableStringBuilder g = rs9.g(this.Q.u3);
                gw1 gw1Var = ws1Var.E3;
                if (ws1Var.F0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                ry3.m(spannableStringBuilder, ws1Var.F0.getPaint().getFontMetricsInt(), false, null, 0);
                bn[] bnVarArr = (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class);
                if (bnVarArr != null) {
                    for (bn bnVar : bnVarArr) {
                        bnVar.applyFontMetrics(ws1Var.F0.getPaint().getFontMetricsInt(), qm.f());
                    }
                }
                wa9.c(spannableStringBuilder);
                if (gw1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    sy6.d0(ws1Var.R).U1(gw1Var.a(), gw1Var.M5(gw1Var.F5), charSequenceArr[0], sy6.d0(ws1Var.R).Y(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                ws1Var.setRichDraftPreview(null);
                if (ws1Var.F0.getText() != null) {
                    ws1Var.F0.getText().clear();
                }
                ws1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        sy6 mediaDataController = getMediaDataController();
        long a = this.K.a();
        gw1 gw1Var2 = this.K;
        mediaDataController.U1(a, gw1Var2.M5(gw1Var2.F5), "", null, null, null, null, 0L, false, false, l2);
        TL_iv.RichMessage richMessage = l2;
        if (ws1Var == null) {
            return true;
        }
        ws1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final bp9 u0() {
        bp9 focusedEditTextOrNull = this.Q.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.S0 = focusedEditTextOrNull;
            this.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        bp9 bp9Var = this.S0;
        if (bp9Var != null) {
            return bp9Var;
        }
        return this.Q.S2();
    }

    public final int v0(bp9 bp9Var) {
        if (bp9Var == this.S0 && this.Q.getFocusedEditTextOrNull() != bp9Var) {
            return Math.min(this.T0, bp9Var.length());
        }
        return Math.max(0, bp9Var.getSelectionEnd());
    }

    public final void w0() {
        if (k0()) {
            Activity parentActivity = getParentActivity();
            mr9 mr9Var = this.Q;
            Objects.requireNonNull(mr9Var);
            s0(getResourceProvider(), parentActivity, new i92(mr9Var, (byte) 0), new ep9(this, (byte) 4));
        } else if (j0()) {
            dk.I(getParentActivity(), this.K.a(), new u89(this, (byte) 4), getResourceProvider());
        } else {
            x0(0, 0, true);
        }
    }

    public final void x0(final int i, final int i2, final boolean z) {
        ws1 ws1Var;
        e02 e02Var;
        if (k0()) {
            Activity parentActivity = getParentActivity();
            mr9 mr9Var = this.Q;
            Objects.requireNonNull(mr9Var);
            s0(getResourceProvider(), parentActivity, new i92(mr9Var, (byte) 0), new ep9(this, (byte) 4));
        } else if (this.K != null && this.Q.n3() && !this.Q.p3()) {
            if (!this.Q.P3()) {
                H0();
            } else if (!oj7.s1(this.currentAccount).E4()) {
                ws1 ws1Var2 = this.K.a0;
                if (ws1Var2 != null) {
                    this.N = true;
                    Runnable runnable = this.L;
                    if (runnable != null) {
                        runnable.run();
                    }
                    ws1Var2.C1(rs9.g(this.Q.u3), z, i, i2);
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
                final ArrayList a = qs9.a(this.currentAccount, c3);
                final long a2 = this.K.a();
                gw1 gw1Var = this.K;
                final db7 db7Var = gw1Var.F5;
                final db7 db7Var2 = gw1Var.m4;
                final vv1 vv1Var = gw1Var.D5;
                final long i7 = gw1Var.i7();
                final dea W6 = this.K.W6();
                final db7 db7Var3 = this.r;
                ?? r0 = new Runnable() {
                    @Override
                    public final void run() {
                        wp9.this.n0(db7Var3, c3, E2, B2, a, a2, db7Var, db7Var2, vv1Var, z, i, i2, W6, i7);
                    }
                };
                Runnable runnable2 = this.L;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (db7Var3 == null && (ws1Var = this.K.a0) != null && (e02Var = ws1Var.O3) != null) {
                    e02Var.p(null, z, i, i2, 0L);
                }
                if (i != 0 && db7Var3 == null) {
                    this.O0 = r0;
                    finishFragment();
                    return;
                }
                r0.run();
                finishFragment();
            }
        }
    }

    public final void y0(boolean z) {
        ArrayList arrayList = this.m0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sp9 sp9Var = (sp9) obj;
            if (((Integer) sp9Var.getTag()).intValue() == 1) {
                sp9Var.setEnabled(z);
            }
        }
    }

    public final void z0(boolean z, boolean z2) {
        sp9 sp9Var = this.r0;
        if (sp9Var != null) {
            sp9Var.setEnabled(z);
        }
        sp9 sp9Var2 = this.s0;
        if (sp9Var2 != null) {
            sp9Var2.setEnabled(z2);
        }
        sp9 sp9Var3 = this.t0;
        if (sp9Var3 != null) {
            sp9Var3.setEnabled(z);
        }
        sp9 sp9Var4 = this.u0;
        if (sp9Var4 != null) {
            sp9Var4.setEnabled(z);
        }
    }

    public wp9(String str) {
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
        this.N0 = new ep9(this, (byte) 0);
        this.f = str;
    }

    public wp9(TL_iv.RichMessage richMessage) {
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
        this.N0 = new ep9(this, (byte) 0);
        this.b = richMessage;
    }
}
