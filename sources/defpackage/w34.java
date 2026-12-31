package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public class w34 extends FrameLayout implements tue, ka4, ss7, ls5 {
    public static final int W2 = 0;
    public boolean A0;
    public boolean A1;
    public final Rect A2;
    public final m7 B0;
    public final szc[] B1;
    public final GradientDrawable B2;
    public final p34 C0;
    public final LongSparseArray C1;
    public int C2;
    public final s34 D0;
    public final LongSparseArray D1;
    public ArrayList D2;
    public final k14 E0;
    public int E1;
    public int E2;
    public final v14 F0;
    public final hz3 F1;
    public long F2;
    public final o2a G0;
    public final int G1;
    public final zn0 G2;
    public final ImageView H;
    public final q14 H0;
    public final int[] H1;
    public ArrayList H2;
    public final ImageView I;
    public final t14 I0;
    public int I1;
    public Drawable I2;
    public AnimatorSet J;
    public u34 J0;
    public int J1;
    public int J2;
    public AnimatorSet K;
    public final o14 K0;
    public int K1;
    public int K2;
    public float L;
    public final hr4 L0;
    public int L1;
    public int L2;
    public final ry3 M;
    public boolean M0;
    public int M1;
    public int M2;
    public final p14 N;
    public boolean N0;
    public lqb N1;
    public boolean N2;
    public final o2a O;
    public boolean O0;
    public boolean O1;
    public r7g O2;
    public final fr4 P;
    public final u24 P0;
    public int P1;
    public r7g P2;
    public final o2a Q;
    public AnimatorSet Q0;
    public final vq9 Q1;
    public boolean Q2;
    public final fr4 R;
    public final ac R0;
    public boolean R1;
    public AnimatorSet R2;
    public final View S;
    public i24 S0;
    public int S1;
    public m14 S2;
    public final n24 T;
    public boolean T0;
    public boolean T1;
    public final h14 T2;
    public final t14 U;
    public final int[] U0;
    public boolean U1;
    public boolean U2;
    public final l24 V;
    public final ObjectAnimator[] V0;
    public h34 V1;
    public boolean V2;
    public final z24 W;
    public boolean W0;
    public float W1;
    public z14 X0;
    public float X1;
    public boolean Y0;
    public float Y1;
    public boolean Z0;
    public float Z1;
    public final zn0 a;
    public u34 a0;
    public String[] a1;
    public float a2;
    public final zn0 b;
    public final hr4 b0;
    public final Drawable[] b1;
    public boolean b2;
    public int c;
    public final o14 c0;
    public final Drawable[] c1;
    public final e c2;
    public final ArrayList d;
    public AnimatorSet d0;
    public final Drawable[] d1;
    public final wue d2;
    public final ArrayList e;
    public final vz6 e0;
    public final String[] e1;
    public final pue e2;
    public boolean f;
    public final vz6 f0;
    public final int f1;
    public final pue f2;
    public boolean g0;
    public final int g1;
    public final boolean g2;
    public final w14 h;
    public final boolean h0;
    public final ArrayList h1;
    public PorterDuffColorFilter h2;
    public boolean i0;
    public int i1;
    public final bt3 i2;
    public boolean j0;
    public int j1;
    public final c24 j2;
    public final p14 k0;
    public boolean k1;
    public boolean k2;
    public final q14 l0;
    public hpd l1;
    public final boolean l2;
    public final f34 m0;
    public ArrayList m1;
    public final ts3 m2;
    public final FrameLayout n;
    public final e34 n0;
    public ArrayList n1;
    public final xc0 n2;
    public final oj3 o0;
    public ArrayList o1;
    public final g45 o2;
    public final HashMap p0;
    public ArrayList p1;
    public final j35 p2;
    public final k14 q0;
    public final ArrayList q1;
    public boolean q2;
    public final FrameLayout r;
    public final e34 r0;
    public final ArrayList r1;
    public boolean r2;
    public final FrameLayout s;
    public final o14 s0;
    public final ArrayList s1;
    public int s2;
    public final j24 t0;
    public final ArrayList t1;
    public float t2;
    public boolean u0;
    public final ArrayList u1;
    public View u2;
    public int v0;
    public final HashMap v1;
    public int v2;
    public final View w;
    public int w0;
    public final Paint w1;
    public int w2;
    public final b18 x;
    public int x0;
    public a34 x1;
    public long x2;
    public final e7 y;
    public boolean y0;
    public long y1;
    public boolean y2;
    public boolean z0;
    public boolean z1;
    public boolean z2;

    public w34(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, lqb lqbVar, ViewGroup viewGroup, boolean z5, final wue wueVar, boolean z6, boolean z7) {
        super(context);
        int x;
        int x2;
        int x3;
        int x4;
        int x5;
        int x6;
        int x7;
        int x8;
        int x9;
        int x10;
        int x11;
        int x12;
        int x13;
        int x14;
        int x15;
        int x16;
        int x17;
        int x18;
        l24 l24Var;
        h14 h14Var;
        boolean z8;
        p14 p14Var;
        boolean z9;
        Context context2;
        final wue wueVar2;
        int i;
        g45 g45Var;
        ArrayList arrayList;
        j35 j35Var;
        int i2;
        byte b;
        p14 p14Var2;
        j35 j35Var2;
        boolean z10;
        boolean z11;
        Field field;
        l24 l24Var2;
        boolean z12;
        boolean z13;
        en0 en0Var;
        int i3;
        t43 t43Var = t43.h;
        this.a = new zn0(0, this, t43Var, 320L, false);
        this.b = new zn0(1, this, t43Var, 320L, false);
        this.c = 2;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        this.e = new ArrayList();
        this.g0 = true;
        this.o0 = new oj3(this);
        this.p0 = new HashMap();
        this.u0 = true;
        this.v0 = -2;
        this.w0 = -2;
        this.x0 = -2;
        this.y0 = true;
        this.A0 = true;
        this.M0 = true;
        this.U0 = new int[3];
        this.V0 = new ObjectAnimator[3];
        int i4 = zhf.w0;
        this.g1 = i4;
        this.h1 = new ArrayList();
        this.m1 = new ArrayList();
        this.n1 = new ArrayList();
        this.o1 = new ArrayList();
        this.p1 = new ArrayList();
        this.q1 = new ArrayList();
        this.r1 = new ArrayList();
        this.s1 = new ArrayList();
        this.t1 = new ArrayList();
        this.u1 = new ArrayList();
        this.v1 = new HashMap();
        this.B1 = new szc[10];
        this.C1 = new LongSparseArray();
        this.D1 = new LongSparseArray();
        this.H1 = new int[2];
        this.J1 = -2;
        this.K1 = -2;
        this.L1 = -2;
        this.M1 = -2;
        this.P1 = -1;
        this.i2 = new bt3(this, (byte) 4);
        this.j2 = new c24(this);
        this.k2 = true;
        j35 j35Var3 = new j35();
        this.p2 = j35Var3;
        this.t2 = -1.0f;
        this.v2 = -1;
        this.w2 = -1;
        this.x2 = -1L;
        this.y2 = false;
        this.z2 = true;
        this.A2 = new Rect();
        this.B2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.G2 = new zn0(0, new g14(this, (byte) 0), t43Var, 380L, true);
        this.T2 = new h14(this, (byte) 0);
        this.U2 = false;
        this.y0 = z5;
        this.c2 = eVar;
        this.g2 = z;
        this.d2 = wueVar;
        this.l2 = z7;
        g45 g45Var2 = new g45();
        this.o2 = g45Var2;
        g45Var2.a(x(ave.X5));
        if (z6) {
            s(true);
        }
        en2.p(x(ave.Fl), 30);
        int M = pm.M(50.0f);
        this.f1 = M;
        this.h0 = z4;
        if (z7) {
            x = t(0.4f);
            x2 = t(0.8f);
        } else {
            x = x(ave.Df);
            x2 = x(ave.Af);
        }
        pue T = ave.T(context, 2131232775, x, x2);
        if (z7) {
            x3 = t(0.4f);
            x4 = t(0.8f);
        } else {
            x3 = x(ave.Df);
            x4 = x(ave.Af);
        }
        pue T2 = ave.T(context, 2131232772, x3, x4);
        if (z7) {
            x5 = t(0.4f);
            x6 = t(0.8f);
        } else {
            x5 = x(ave.Df);
            x6 = x(ave.Af);
        }
        this.b1 = new Drawable[]{T, T2, ave.T(context, 2131232776, x5, x6)};
        if (z7) {
            x7 = t(0.4f);
            x8 = t(0.8f);
        } else {
            x7 = x(ave.yf);
            x8 = x(ave.Af);
        }
        pue T3 = ave.T(context, 2131232140, x7, x8);
        if (z7) {
            x9 = t(0.4f);
            x10 = t(0.8f);
        } else {
            x9 = x(ave.yf);
            x10 = x(ave.Af);
        }
        pue T4 = ave.T(context, 2131231070, x9, x10);
        if (z7) {
            x11 = t(0.4f);
            x12 = t(0.8f);
        } else {
            x11 = x(ave.yf);
            x12 = x(ave.Af);
        }
        pue T5 = ave.T(context, 2131231073, x11, x12);
        if (z7) {
            x13 = t(0.4f);
            x14 = t(0.8f);
        } else {
            x13 = x(ave.yf);
            x14 = x(ave.Af);
        }
        pue T6 = ave.T(context, 2131231071, x13, x14);
        this.e2 = T6;
        int i5 = ave.Cf;
        pue T7 = ave.T(context, 2131231072, x(i5), x(i5));
        this.f2 = T7;
        this.c1 = new Drawable[]{T3, T4, T5, new LayerDrawable(new Drawable[]{T6, T7})};
        if (z7) {
            x15 = t(0.4f);
            x16 = t(0.8f);
        } else {
            x15 = x(ave.yf);
            x16 = x(ave.Af);
        }
        pue T8 = ave.T(context, 2131232140, x15, x16);
        if (z7) {
            x17 = t(0.4f);
            x18 = t(0.8f);
        } else {
            x17 = x(ave.yf);
            x18 = x(ave.Af);
        }
        this.d1 = new Drawable[]{T8, ave.T(context, 2131232802, x17, x18)};
        this.e1 = new String[]{rf6.M0(2131751118, null), rf6.M0(2131751117, null), rf6.M0(2131751116, null), rf6.M0(2131751115, null), rf6.M0(2131751114, null), rf6.M0(2131751113, null), rf6.M0(2131751112, null), rf6.M0(2131751111, null)};
        this.N1 = lqbVar;
        Paint paint = new Paint(1);
        this.w1 = paint;
        paint.setColor(x(ave.Mf));
        jk jkVar = yqf.a;
        this.Q1 = new vq9(pm.M(6.0f));
        p14 p14Var3 = new p14(this, context, (byte) 1);
        this.N = p14Var3;
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.b = p14Var3;
        arrayList2.add(obj);
        if (z) {
            cw6.e0(i4).E(5);
            cw6.e0(i4).z();
            this.h2 = new PorterDuffColorFilter(x(ave.xi), PorterDuff.Mode.SRC_IN);
        }
        n24 n24Var = new n24(this, context);
        this.T = n24Var;
        j35Var3.b(n24Var);
        ad3 ad3Var = new ad3();
        ad3Var.c = (short) 220;
        ad3Var.e = (short) 220;
        ad3Var.f = (short) 160;
        ad3Var.g = (short) 160;
        ad3Var.i = t43.g;
        n24Var.setItemAnimator(ad3Var);
        n24Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final w34 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b2 = r3;
                w34 w34Var = this.b;
                switch (b2) {
                    case 0:
                        zw2 e = zw2.e();
                        n24 n24Var2 = w34Var.T;
                        w34Var.getMeasuredHeight();
                        return e.i(motionEvent, n24Var2, null, w34Var.j2, wueVar);
                    case 1:
                        return zw2.e().i(motionEvent, w34Var.l0, w34Var.q0, w34Var.j2, wueVar);
                    default:
                        zw2 e2 = zw2.e();
                        q14 q14Var = w34Var.H0;
                        w34Var.getMeasuredHeight();
                        return e2.i(motionEvent, q14Var, w34Var.E0, w34Var.j2, wueVar);
                }
            }
        });
        n24Var.setOnItemLongClickListener(new g14(this, (byte) 1));
        n24Var.setInstantClick(true);
        t14 t14Var = new t14(this, (byte) 1);
        this.U = t14Var;
        n24Var.setLayoutManager(t14Var);
        n24Var.setTopGlowOffset(pm.M(38.0f));
        n24Var.setBottomGlowOffset(pm.M(36.0f));
        n24Var.setPadding(pm.M(5.0f), pm.M(36.0f), pm.M(5.0f), pm.M(44.0f));
        int i6 = ave.tf;
        bwe.l(n24Var, 21, i6, wueVar);
        n24Var.setItemSelectorColorProvider(new lq3((byte) 12));
        n24Var.setClipToPadding(false);
        t14Var.O = new rv(this, (byte) 8);
        l24 l24Var3 = new l24(this);
        this.V = l24Var3;
        n24Var.setAdapter(l24Var3);
        n24Var.i(new r14(this, (byte) 1));
        this.W = new z24(this, context);
        p14Var3.addView(n24Var, g2i.c(-1.0f, -1));
        vz6 vz6Var = new vz6(n24Var, t14Var);
        this.f0 = vz6Var;
        vz6Var.i = new hy3(this, (byte) 1);
        n24Var.setOnScrollListener(new g24(this));
        if (eVar != null) {
            l24Var = l24Var3;
            h14Var = new h14(this, (byte) 1);
            p14Var = p14Var3;
            z9 = z7;
            context2 = context;
            wueVar2 = wueVar;
            i = M;
            g45Var = g45Var2;
            arrayList = arrayList2;
            j35Var = j35Var3;
            i2 = i5;
            b = 0;
            z8 = z;
        } else {
            l24Var = l24Var3;
            h14Var = null;
            z8 = z;
            p14Var = p14Var3;
            z9 = z7;
            context2 = context;
            wueVar2 = wueVar;
            i = M;
            g45Var = g45Var2;
            arrayList = arrayList2;
            j35Var = j35Var3;
            i2 = i5;
            b = 0;
        }
        ry3 ry3Var = new ry3(this, context2, wueVar2, z8, h14Var, z9);
        this.M = ry3Var;
        if (z4) {
            o14 o14Var = new o14(this, context2, b);
            this.c0 = o14Var;
            p14Var2 = p14Var;
            p14Var2.addView(o14Var, new FrameLayout.LayoutParams(-1, pm.i1() + i));
            o14Var.d.setOnFocusChangeListener(new mv3(this, (byte) 2));
            hr4 hr4Var = new hr4(context2, wueVar2);
            this.b0 = hr4Var;
            hr4Var.setVisibility(8);
            hr4Var.setOnBackClickListener(new View.OnClickListener(this) {
                public final w34 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    o14 o14Var2;
                    byte b2 = r2;
                    w34 w34Var = this.b;
                    switch (b2) {
                        case 0:
                            z24 z24Var = w34Var.W;
                            v24 v24Var = z24Var.c;
                            int childCount = v24Var.getChildCount();
                            for (int i7 = 0; i7 < childCount; i7++) {
                                ((gr4) v24Var.getChildAt(i7)).a(false, true);
                            }
                            z24Var.d = 0L;
                            z24Var.J.b.a(false, true);
                            z24Var.f();
                            return;
                        case 1:
                            s34 s34Var = w34Var.D0;
                            v24 v24Var2 = s34Var.c;
                            int childCount2 = v24Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((gr4) v24Var2.getChildAt(i8)).a(false, true);
                            }
                            s34Var.d = 0L;
                            s34Var.U.a.a(false, true);
                            s34Var.f();
                            return;
                        case 2:
                            a34 a34Var = w34Var.x1;
                            if (a34Var != null) {
                                a34Var.t();
                                return;
                            }
                            return;
                        default:
                            int currentItem = w34Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                o14Var2 = w34Var.c0;
                            } else if (currentItem == 1) {
                                o14Var2 = w34Var.s0;
                            } else {
                                o14Var2 = w34Var.K0;
                            }
                            if (o14Var2 != null) {
                                k34 k34Var = o14Var2.d;
                                k34Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                k34Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                k34Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            p14Var2.addView(hr4Var, new FrameLayout.LayoutParams(-1, i));
        } else {
            p14Var2 = p14Var;
        }
        if (Color.alpha(x(i6)) >= 255) {
            bwe.h(i6, wueVar2, ry3Var);
        }
        l24 l24Var4 = l24Var;
        l24Var4.G(true);
        ry3Var.p(getEmojipacks());
        p14Var2.addView(ry3Var, g2i.c(36.0f, -1));
        View view = new View(context2);
        this.S = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i7 = ave.wf;
        bwe.h(i7, wueVar2, view);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.i1(), 51);
        layoutParams.topMargin = pm.M(36.0f);
        p14Var2.addView(view, layoutParams);
        fr4 fr4Var = new fr4(context2, wueVar2);
        this.P = fr4Var;
        o2a o2aVar = new o2a(context2, wueVar2, (byte) 17);
        this.O = o2aVar;
        o2aVar.setVisibility(8);
        o2aVar.addView(fr4Var, g2i.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        p14Var2.addView(o2aVar, g2i.e(-1, -2, 80));
        if (z2) {
            xy9 xy9Var = xy9.b;
            if (z3) {
                p14 p14Var4 = new p14(this, context2, (byte) 0);
                this.k0 = p14Var4;
                ?? obj2 = new Object();
                obj2.a = (byte) 1;
                obj2.b = p14Var4;
                arrayList.add(obj2);
                q14 q14Var = new q14(this, context2, (byte) 0);
                this.l0 = q14Var;
                j35Var.b(q14Var);
                q14Var.setClipToPadding(false);
                f34 f34Var = new f34(this);
                this.m0 = f34Var;
                q14Var.setLayoutManager(f34Var);
                q14Var.i(new r14(this, (byte) 0));
                q14Var.setPadding(0, i, 0, pm.M(44.0f) + this.s2);
                ((ipa) q14Var.getItemAnimator()).m = false;
                e34 e34Var = new e34(this, context2, true, Integer.MAX_VALUE);
                this.r0 = e34Var;
                q14Var.setAdapter(e34Var);
                this.n0 = new e34(this, context2, false, 0);
                q14Var.setOnScrollListener(new v34(this, 2));
                q14Var.setOnTouchListener(new View.OnTouchListener(this) {
                    public final w34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b2 = r3;
                        w34 w34Var = this.b;
                        switch (b2) {
                            case 0:
                                zw2 e = zw2.e();
                                n24 n24Var2 = w34Var.T;
                                w34Var.getMeasuredHeight();
                                return e.i(motionEvent, n24Var2, null, w34Var.j2, wueVar2);
                            case 1:
                                return zw2.e().i(motionEvent, w34Var.l0, w34Var.q0, w34Var.j2, wueVar2);
                            default:
                                zw2 e2 = zw2.e();
                                q14 q14Var2 = w34Var.H0;
                                w34Var.getMeasuredHeight();
                                return e2.i(motionEvent, q14Var2, w34Var.E0, w34Var.j2, wueVar2);
                        }
                    }
                });
                ?? r8 = new fb9(this) {
                    public final w34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void f(int i8, View view2) {
                        int i9;
                        String str;
                        byte b2 = r2;
                        w34 w34Var = this.b;
                        switch (b2) {
                            case 0:
                                q14 q14Var2 = w34Var.l0;
                                e34 e34Var2 = w34Var.n0;
                                e34 e34Var3 = w34Var.r0;
                                if (w34Var.x1 != null) {
                                    e34Var3.getClass();
                                    ArrayList arrayList3 = e34Var3.y;
                                    if (q14Var2.getAdapter() == e34Var3) {
                                        if (i8 >= 0) {
                                            int i10 = e34Var3.L;
                                            if (i8 < i10) {
                                                w34Var.x1.s(view2, w34Var.m1.get(i8), null, "gif", true, 0, 0);
                                                return;
                                            }
                                            if (i10 > 0) {
                                                i9 = (i8 - i10) - 1;
                                            } else {
                                                i9 = i8;
                                            }
                                            if (i9 >= 0 && i9 < arrayList3.size()) {
                                                w34Var.x1.s(view2, arrayList3.get(i9), null, e34Var3.n, true, 0, 0);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (q14Var2.getAdapter() == e34Var2 && i8 >= 0 && i8 < e34Var2.y.size()) {
                                        w34Var.x1.s(view2, e34Var2.y.get(i8), e34Var2.x, e34Var2.n, true, 0, 0);
                                        w34Var.W();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                vb9 adapter = w34Var.H0.getAdapter();
                                s34 s34Var = w34Var.D0;
                                if (adapter == s34Var) {
                                    str = s34Var.R;
                                } else {
                                    str = null;
                                }
                                String str2 = str;
                                if (view2 instanceof p5b) {
                                    p5b p5bVar = (p5b) view2;
                                    if (p5bVar.getSticker() != null && z77.k4(p5bVar.getSticker()) && !zhf.h(l5.a(w34Var.g1).a).p()) {
                                        zw2.e().n(p5bVar);
                                        return;
                                    }
                                    zw2.e().k();
                                    if (!p5bVar.r) {
                                        p5bVar.r = true;
                                        p5bVar.n = 0.5f;
                                        p5bVar.y = 0L;
                                        o5b o5bVar = p5bVar.a;
                                        o5bVar.setAlpha(0.5f * p5bVar.L);
                                        o5bVar.invalidate();
                                        p5bVar.s = System.currentTimeMillis();
                                        p5bVar.invalidate();
                                        w34Var.x1.v(p5bVar, p5bVar.getSticker(), str2, p5bVar.getParentObject(), p5bVar.getSendAnimationData(), true, 0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                };
                this.q0 = r8;
                q14Var.setOnItemClickListener((fb9) r8);
                p14Var4.addView(q14Var, g2i.c(-1.0f, -1));
                o14 o14Var2 = new o14(this, context2, (byte) 1);
                this.s0 = o14Var2;
                p14Var4.addView(o14Var2, new FrameLayout.LayoutParams(-1, pm.i1() + i));
                j24 j24Var = new j24(this, context2, wueVar2);
                this.t0 = j24Var;
                j24Var.setType(xy9Var);
                j24Var.setUnderlineHeight(pm.i1());
                i3 = i2;
                j24Var.setIndicatorColor(x(i3));
                j24Var.setUnderlineColor(x(i7));
                bwe.h(i6, wueVar2, j24Var);
                V();
                j24Var.setDelegate(new g14(this, (byte) 2));
                e34Var.F("", "", true, true, true);
            } else {
                i3 = i2;
            }
            m7 m7Var = new m7(this, context2, z5);
            this.B0 = m7Var;
            cw6.e0(i4).E(0);
            cw6.e0(i4).A();
            q14 q14Var2 = new q14(this, context2, (byte) 1);
            this.H0 = q14Var2;
            j35Var.b(q14Var2);
            t14 t14Var2 = new t14(this, (byte) 0);
            this.I0 = t14Var2;
            q14Var2.setLayoutManager(t14Var2);
            t14Var2.O = new u14(this);
            j35Var2 = j35Var;
            q14Var2.setPadding(0, pm.M(36.0f), 0, pm.M(44.0f));
            q14Var2.setClipToPadding(false);
            ?? obj3 = new Object();
            obj3.a = (byte) 2;
            obj3.b = m7Var;
            arrayList.add(obj3);
            this.D0 = new s34(this, context2);
            p34 p34Var = new p34(this, context2);
            this.C0 = p34Var;
            q14Var2.setAdapter(p34Var);
            q14Var2.setOnTouchListener(new View.OnTouchListener(this) {
                public final w34 b;

                {
                    this.b = this;
                }

                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b2 = r3;
                    w34 w34Var = this.b;
                    switch (b2) {
                        case 0:
                            zw2 e = zw2.e();
                            n24 n24Var2 = w34Var.T;
                            w34Var.getMeasuredHeight();
                            return e.i(motionEvent, n24Var2, null, w34Var.j2, wueVar2);
                        case 1:
                            return zw2.e().i(motionEvent, w34Var.l0, w34Var.q0, w34Var.j2, wueVar2);
                        default:
                            zw2 e2 = zw2.e();
                            q14 q14Var22 = w34Var.H0;
                            w34Var.getMeasuredHeight();
                            return e2.i(motionEvent, q14Var22, w34Var.E0, w34Var.j2, wueVar2);
                    }
                }
            });
            ?? r4 = new fb9(this) {
                public final w34 b;

                {
                    this.b = this;
                }

                @Override
                public final void f(int i8, View view2) {
                    int i9;
                    String str;
                    byte b2 = r2;
                    w34 w34Var = this.b;
                    switch (b2) {
                        case 0:
                            q14 q14Var22 = w34Var.l0;
                            e34 e34Var2 = w34Var.n0;
                            e34 e34Var3 = w34Var.r0;
                            if (w34Var.x1 != null) {
                                e34Var3.getClass();
                                ArrayList arrayList3 = e34Var3.y;
                                if (q14Var22.getAdapter() == e34Var3) {
                                    if (i8 >= 0) {
                                        int i10 = e34Var3.L;
                                        if (i8 < i10) {
                                            w34Var.x1.s(view2, w34Var.m1.get(i8), null, "gif", true, 0, 0);
                                            return;
                                        }
                                        if (i10 > 0) {
                                            i9 = (i8 - i10) - 1;
                                        } else {
                                            i9 = i8;
                                        }
                                        if (i9 >= 0 && i9 < arrayList3.size()) {
                                            w34Var.x1.s(view2, arrayList3.get(i9), null, e34Var3.n, true, 0, 0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (q14Var22.getAdapter() == e34Var2 && i8 >= 0 && i8 < e34Var2.y.size()) {
                                    w34Var.x1.s(view2, e34Var2.y.get(i8), e34Var2.x, e34Var2.n, true, 0, 0);
                                    w34Var.W();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        default:
                            vb9 adapter = w34Var.H0.getAdapter();
                            s34 s34Var = w34Var.D0;
                            if (adapter == s34Var) {
                                str = s34Var.R;
                            } else {
                                str = null;
                            }
                            String str2 = str;
                            if (view2 instanceof p5b) {
                                p5b p5bVar = (p5b) view2;
                                if (p5bVar.getSticker() != null && z77.k4(p5bVar.getSticker()) && !zhf.h(l5.a(w34Var.g1).a).p()) {
                                    zw2.e().n(p5bVar);
                                    return;
                                }
                                zw2.e().k();
                                if (!p5bVar.r) {
                                    p5bVar.r = true;
                                    p5bVar.n = 0.5f;
                                    p5bVar.y = 0L;
                                    o5b o5bVar = p5bVar.a;
                                    o5bVar.setAlpha(0.5f * p5bVar.L);
                                    o5bVar.invalidate();
                                    p5bVar.s = System.currentTimeMillis();
                                    p5bVar.invalidate();
                                    w34Var.x1.v(p5bVar, p5bVar.getSticker(), str2, p5bVar.getParentObject(), p5bVar.getSendAnimationData(), true, 0);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            this.E0 = r4;
            q14Var2.setOnItemClickListener((fb9) r4);
            bwe.l(q14Var2, 21, i6, wueVar2);
            m7Var.addView(q14Var2);
            this.e0 = new vz6(q14Var2, t14Var2);
            o14 o14Var3 = new o14(this, context2, (byte) 2);
            this.K0 = o14Var3;
            m7Var.addView(o14Var3, new FrameLayout.LayoutParams(-1, pm.i1() + i));
            hr4 hr4Var2 = new hr4(context2, wueVar2);
            this.L0 = hr4Var2;
            hr4Var2.setVisibility(8);
            hr4Var2.setOnBackClickListener(new View.OnClickListener(this) {
                public final w34 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    o14 o14Var22;
                    byte b2 = r2;
                    w34 w34Var = this.b;
                    switch (b2) {
                        case 0:
                            z24 z24Var = w34Var.W;
                            v24 v24Var = z24Var.c;
                            int childCount = v24Var.getChildCount();
                            for (int i72 = 0; i72 < childCount; i72++) {
                                ((gr4) v24Var.getChildAt(i72)).a(false, true);
                            }
                            z24Var.d = 0L;
                            z24Var.J.b.a(false, true);
                            z24Var.f();
                            return;
                        case 1:
                            s34 s34Var = w34Var.D0;
                            v24 v24Var2 = s34Var.c;
                            int childCount2 = v24Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((gr4) v24Var2.getChildAt(i8)).a(false, true);
                            }
                            s34Var.d = 0L;
                            s34Var.U.a.a(false, true);
                            s34Var.f();
                            return;
                        case 2:
                            a34 a34Var = w34Var.x1;
                            if (a34Var != null) {
                                a34Var.t();
                                return;
                            }
                            return;
                        default:
                            int currentItem = w34Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                o14Var22 = w34Var.c0;
                            } else if (currentItem == 1) {
                                o14Var22 = w34Var.s0;
                            } else {
                                o14Var22 = w34Var.K0;
                            }
                            if (o14Var22 != null) {
                                k34 k34Var = o14Var22.d;
                                k34Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                k34Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                k34Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            m7Var.addView(hr4Var2, new FrameLayout.LayoutParams(-1, i));
            z10 = z5;
            z11 = true;
            v14 v14Var = new v14(this, context2, wueVar2, eVar, z10);
            this.F0 = v14Var;
            v14Var.setDragEnabled(true);
            v14Var.setWillNotDraw(false);
            v14Var.setType(xy9Var);
            v14Var.setUnderlineHeight(q14Var2.canScrollVertically(-1) ? pm.i1() : 0);
            v14Var.setIndicatorColor(x(i3));
            v14Var.setUnderlineColor(x(i7));
            if (viewGroup != null && z10) {
                o2a o2aVar2 = new o2a(this, context2);
                this.G0 = o2aVar2;
                o2aVar2.addView(v14Var, g2i.e(-1, 36, 51));
                viewGroup.addView(o2aVar2, g2i.c(-2.0f, -1));
            } else {
                m7Var.addView(v14Var, g2i.e(-1, 36, 51));
            }
            X(true);
            v14Var.setDelegate(new g14(this, (byte) 3));
            q14Var2.setOnScrollListener(new v34(this, 0));
            fr4 fr4Var2 = new fr4(context2, wueVar2);
            this.R = fr4Var2;
            o2a o2aVar3 = new o2a(context2, wueVar2, (byte) 17);
            this.Q = o2aVar3;
            o2aVar3.setVisibility(8);
            o2aVar3.addView(fr4Var2, g2i.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            m7Var.addView(o2aVar3, g2i.e(-1, -2, 80));
        } else {
            j35Var2 = j35Var;
            z10 = z5;
            z11 = true;
        }
        this.e.clear();
        this.e.addAll(this.d);
        w14 w14Var = new w14(this, context2);
        this.h = w14Var;
        j35 j35Var4 = j35Var2;
        w14Var.b(new c35(j35Var4, w14Var));
        w14Var.setOverScrollMode(2);
        u24 u24Var = new u24(this);
        this.P0 = u24Var;
        w14Var.setAdapter(u24Var);
        e7 e7Var = new e7((byte) 2, context2, this);
        this.y = e7Var;
        e7Var.setHapticFeedbackEnabled(z11);
        e7Var.setImageResource(2131232771);
        int t = z7 ? t(0.6f) : x(ave.Df);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        e7Var.setColorFilter(new PorterDuffColorFilter(t, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        e7Var.setScaleType(scaleType);
        e7Var.setContentDescription(rf6.M0(2131754916, null));
        e7Var.setFocusable(z11);
        e7Var.setOnClickListener(new x14((byte) 0));
        u8i.a(e7Var);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, g2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (pm.i1() / pm.p) + 40.0f));
        } else {
            addView(frameLayout, g2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.s = frameLayout2;
        addView(frameLayout2, g2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n = frameLayout3;
        View view2 = new View(context2);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, pm.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, g2i.e(-1, 48, 80));
            frameLayout3.addView(e7Var, g2i.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context2);
                this.H = imageView;
                imageView.setImageResource(2131232774);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(ave.Df), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(rf6.M0(2131745018, null));
                u8i.a(imageView);
                frameLayout3.addView(imageView, g2i.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final w34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view22) {
                        o14 o14Var22;
                        byte b2 = r2;
                        w34 w34Var = this.b;
                        switch (b2) {
                            case 0:
                                z24 z24Var = w34Var.W;
                                v24 v24Var = z24Var.c;
                                int childCount = v24Var.getChildCount();
                                for (int i72 = 0; i72 < childCount; i72++) {
                                    ((gr4) v24Var.getChildAt(i72)).a(false, true);
                                }
                                z24Var.d = 0L;
                                z24Var.J.b.a(false, true);
                                z24Var.f();
                                return;
                            case 1:
                                s34 s34Var = w34Var.D0;
                                v24 v24Var2 = s34Var.c;
                                int childCount2 = v24Var2.getChildCount();
                                for (int i8 = 0; i8 < childCount2; i8++) {
                                    ((gr4) v24Var2.getChildAt(i8)).a(false, true);
                                }
                                s34Var.d = 0L;
                                s34Var.U.a.a(false, true);
                                s34Var.f();
                                return;
                            case 2:
                                a34 a34Var = w34Var.x1;
                                if (a34Var != null) {
                                    a34Var.t();
                                    return;
                                }
                                return;
                            default:
                                int currentItem = w34Var.h.getCurrentItem();
                                if (currentItem == 0) {
                                    o14Var22 = w34Var.c0;
                                } else if (currentItem == 1) {
                                    o14Var22 = w34Var.s0;
                                } else {
                                    o14Var22 = w34Var.K0;
                                }
                                if (o14Var22 != null) {
                                    k34 k34Var = o14Var22.d;
                                    k34Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    k34Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    k34Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            b18 b18Var = new b18(context2, wueVar2);
            this.x = b18Var;
            b18Var.setViewPager(w14Var);
            b18Var.setShouldExpand(false);
            b18Var.setIndicatorHeight(pm.M(3.0f));
            b18Var.setIndicatorColor(en2.p(x(ave.Af), 20));
            b18Var.setUnderlineHeight(0);
            b18Var.setTabPaddingLeftRight(pm.M(11.0f));
            b18Var.setPadding(pm.M(4.0f), pm.M(11.0f), pm.M(4.0f), pm.M(11.0f));
            frameLayout3.addView(b18Var, g2i.e(-2, 48, 81));
            b18Var.setOnPageChangeListener(new y14(this, z10));
            ImageView imageView2 = new ImageView(context2);
            this.I = imageView2;
            imageView2.setImageResource(2131232773);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(ave.Df), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(rf6.M0(2131745365, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, g2i.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            imageView2.setOnClickListener(new View.OnClickListener(this) {
                public final w34 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view22) {
                    o14 o14Var22;
                    byte b2 = r2;
                    w34 w34Var = this.b;
                    switch (b2) {
                        case 0:
                            z24 z24Var = w34Var.W;
                            v24 v24Var = z24Var.c;
                            int childCount = v24Var.getChildCount();
                            for (int i72 = 0; i72 < childCount; i72++) {
                                ((gr4) v24Var.getChildAt(i72)).a(false, true);
                            }
                            z24Var.d = 0L;
                            z24Var.J.b.a(false, true);
                            z24Var.f();
                            return;
                        case 1:
                            s34 s34Var = w34Var.D0;
                            v24 v24Var2 = s34Var.c;
                            int childCount2 = v24Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((gr4) v24Var2.getChildAt(i8)).a(false, true);
                            }
                            s34Var.d = 0L;
                            s34Var.U.a.a(false, true);
                            s34Var.f();
                            return;
                        case 2:
                            a34 a34Var = w34Var.x1;
                            if (a34Var != null) {
                                a34Var.t();
                                return;
                            }
                            return;
                        default:
                            int currentItem = w34Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                o14Var22 = w34Var.c0;
                            } else if (currentItem == 1) {
                                o14Var22 = w34Var.s0;
                            } else {
                                o14Var22 = w34Var.K0;
                            }
                            if (o14Var22 != null) {
                                k34 k34Var = o14Var22.d;
                                k34Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                k34Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                k34Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            addView(frameLayout3, g2i.d(56, 48.0f, (rf6.a0 ? 3 : 5) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            rq9 g0 = ave.g0(pm.M(56.0f), x(i6), x(i6));
            u8i.a(e7Var);
            e7Var.setPadding(0, 0, pm.M(2.0f), 0);
            e7Var.setBackground(g0);
            e7Var.setContentDescription(rf6.M0(2131754916, null));
            e7Var.setFocusable(true);
            frameLayout3.addView(e7Var, g2i.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(w14Var, 0, g2i.e(-1, -1, 51));
        ac acVar = new ac(context2, (byte) 22);
        this.R0 = acVar;
        int M2 = pm.M(6.0f);
        int i8 = ave.bg;
        ShapeDrawable Z = ave.Z(M2, x(i8));
        xve M3 = bwe.M(i8);
        acVar.setBackground(Z);
        bwe.j(acVar, Z, M3, null, wueVar2);
        bwe.X(acVar, ave.ag, wueVar2);
        acVar.setPadding(pm.M(12.0f), pm.M(7.0f), pm.M(12.0f), pm.M(7.0f));
        char c = 16;
        acVar.setGravity(16);
        acVar.setTextSize(1, 14.0f);
        int i9 = 4;
        acVar.setVisibility(4);
        addView(acVar, g2i.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.G1 = pm.M(pm.S1() ? 40.0f : 32.0f);
        Field field2 = hz3.f;
        hz3 hz3Var = new hz3(new gz3(context2, wueVar2));
        Field field3 = hz3.f;
        if (field3 == null) {
            try {
                field = PopupWindow.class.getDeclaredField("mOnScrollChangedListener");
                try {
                    field.setAccessible(true);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                field = null;
            }
            field3 = field;
            hz3.f = field3;
        }
        if (field3 != null) {
            try {
                hz3Var.a = (ViewTreeObserver.OnScrollChangedListener) field3.get(hz3Var);
                hz3.f.set(hz3Var, hz3.g);
            } catch (Exception unused3) {
                hz3Var.a = null;
            }
        }
        this.F1 = hz3Var;
        hz3Var.c.setOnSelectionUpdateListener(new z82(this, (byte) 24));
        this.E1 = gg7.f1().getInt("selected_page", 0);
        HashMap hashMap = wx3.h;
        if (!wx3.k) {
            wx3.k = true;
            SharedPreferences f1 = gg7.f1();
            try {
                hashMap.clear();
                if (f1.contains("emojis")) {
                    String string = f1.getString("emojis", "");
                    if (string != null && string.length() > 0) {
                        String[] split = string.split(",");
                        int length = split.length;
                        int i10 = 0;
                        while (i10 < length) {
                            String[] split2 = split[i10].split("=");
                            long longValue = Utilities.B(split2[0]).longValue();
                            char c2 = c;
                            StringBuilder sb = new StringBuilder();
                            String[] strArr = split;
                            int i11 = length;
                            long j = longValue;
                            int i12 = 0;
                            while (i12 < i9) {
                                sb.insert(0, (char) j);
                                j >>= c2;
                                if (j == 0) {
                                    break;
                                }
                                i12++;
                                i9 = 4;
                            }
                            if (sb.length() > 0) {
                                hashMap.put(sb.toString(), Utilities.A(split2[1]));
                            }
                            i10++;
                            c = c2;
                            split = strArr;
                            length = i11;
                            i9 = 4;
                        }
                    }
                    f1.edit().remove("emojis").commit();
                    wx3.s();
                } else {
                    String string2 = f1.getString("emojis2", "");
                    if (string2 != null && string2.length() > 0) {
                        for (String str : string2.split(",")) {
                            String[] split3 = str.split("=");
                            hashMap.put(split3[0], Utilities.A(split3[1]));
                        }
                    }
                }
                if (hashMap.isEmpty() && !f1.getBoolean("filled_default", false)) {
                    int i13 = 0;
                    while (true) {
                        String[] strArr2 = wx3.o;
                        if (i13 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i13], Integer.valueOf(strArr2.length - i13));
                        i13++;
                    }
                    f1.edit().putBoolean("filled_default", true).commit();
                    wx3.s();
                }
                wx3.t();
            } catch (Exception e) {
                qe4.g(e, true);
            }
            try {
                String string3 = f1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        wx3.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z13 = true;
                qe4.g(e2, true);
                l24Var2 = l24Var4;
                z12 = false;
            }
        }
        l24Var2 = l24Var4;
        z12 = false;
        z13 = true;
        l24Var2.F(z12);
        G(z13, z2, z3, z12);
        if (Build.VERSION.SDK_INT >= 31) {
            ts3 ts3Var = new ts3(z12);
            this.m2 = ts3Var;
            j35Var4.a(ts3Var);
            k45 k45Var = new k45(null);
            k45Var.f = g45Var;
            k45Var.d = ts3Var;
            k45Var.e = -2;
            en0Var = new en0(k45Var, k45Var, k45Var);
            en0Var.k = true;
            int M4 = pm.M(a3i.e(262144) ? 8.0f : 48.0f);
            en0Var.d = M4;
            en0Var.e = M4;
            en0Var.j = j35Var4;
        } else {
            g45 g45Var3 = g45Var;
            en0Var = new en0(g45Var3, g45Var3, g45Var3);
            en0Var.j = j35Var4;
            this.m2 = null;
        }
        this.n2 = new xc0(this, (byte) 5);
        setBlurredBackgroundDrawableFactory(en0Var);
        j35Var4.i(this);
        j35Var4.a = new g14(this, (byte) 4);
    }

    public static String a(String str, String str2) {
        String str3;
        String str4;
        boolean z = true;
        if (wr2.c(str) != null) {
            if (wr2.c(str) == null) {
                return str;
            }
            if (str2 == null) {
                return "🤝";
            }
            if (str2.contains("\u200d")) {
                String[] split = str2.split("\u200d");
                StringBuilder sb = new StringBuilder("🫱");
                String str5 = "";
                if (split.length < 1) {
                    str4 = "";
                } else {
                    str4 = split[0];
                }
                sb.append(str4);
                sb.append("\u200d🫲");
                if (split.length >= 2) {
                    str5 = split[1];
                }
                sb.append(str5);
                return sb.toString();
            }
            return "🤝".concat(str2);
        }
        if (wx3.b(str)) {
            str = os2.n(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = os2.n(2, 0, str);
        } else if (length > 3 && str.charAt(str.length() - 3) == 8205) {
            str3 = str.substring(str.length() - 3);
            str = os2.n(3, 0, str);
        } else {
            str3 = null;
        }
        String i = c50.i(str, str2);
        if (str3 != null) {
            i = i.concat(str3);
        }
        if (z) {
            return i.concat("\u200d➡");
        }
        return i;
    }

    public static void f(int i, View view) {
        if (view == null) {
            return;
        }
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
    }

    public final void A(boolean z, boolean z2) {
        l34 l34Var;
        boolean z3;
        int i = this.E1;
        if (i != 0 && this.A1) {
            this.E1 = 0;
            i = 0;
        }
        if (i == 0 && this.z1) {
            this.E1 = 1;
            i = 1;
        }
        w14 w14Var = this.h;
        if (i != 0 && !z && this.e.size() != 1) {
            int i2 = this.E1;
            if (i2 == 1) {
                J(false, false);
                if (!this.y0 && !this.z0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                O(z3, false);
                if (w14Var.getCurrentItem() != 2) {
                    w14Var.x(2, false);
                }
                v14 v14Var = this.F0;
                if (v14Var != null) {
                    this.W0 = true;
                    int i3 = this.K1;
                    if (i3 >= 0) {
                        v14Var.m(i3);
                    } else {
                        int i4 = this.J1;
                        if (i4 >= 0) {
                            v14Var.m(i4);
                        } else {
                            v14Var.m(this.I1);
                        }
                    }
                    this.W0 = false;
                    this.I0.g1(0, 0);
                }
            } else if (i2 == 2) {
                J(false, false);
                O(false, false);
                if (w14Var.getCurrentItem() != 1) {
                    w14Var.x(1, false);
                }
                j24 j24Var = this.t0;
                if (j24Var != null) {
                    j24Var.m(0);
                }
                o14 o14Var = this.s0;
                if (o14Var != null && (l34Var = o14Var.r) != null) {
                    l34Var.R1(null);
                }
            }
        } else {
            J(true, false);
            O(false, false);
            if (w14Var.getCurrentItem() != 0) {
                w14Var.x(0, !z);
            }
            if (z2) {
                pm.i3(new h14(this, (byte) 3), 350L);
            }
        }
        K(true);
    }

    public final void B() {
        p34 p34Var = this.C0;
        if (p34Var != null) {
            p34Var.f();
        }
        s34 s34Var = this.D0;
        if (s34Var != null) {
            s34Var.f();
        }
        if (zw2.e().E) {
            zw2.e().b();
        }
        zw2.e().k();
    }

    public final void C(int i) {
        a34 a34Var = this.x1;
        if ((a34Var != null && a34Var.y()) || i == 0) {
            return;
        }
        HorizontalScrollView w = w(i);
        this.U0[i] = 0;
        w.setTranslationY(0.0f);
    }

    public final void D(int i, int i2) {
        t14 t14Var = this.U;
        View m = t14Var.m(i);
        int K0 = t14Var.K0();
        int i3 = 1;
        if ((m == null && Math.abs(i - K0) > t14Var.J * 9.0f) || !oia.c()) {
            if (t14Var.K0() < i) {
                i3 = 0;
            }
            vz6 vz6Var = this.f0;
            vz6Var.b = i3;
            vz6Var.d(i, i2, false, false);
            return;
        }
        this.N0 = true;
        iy3 iy3Var = new iy3((byte) 1, this.T.getContext(), this);
        iy3Var.a = i;
        iy3Var.p = i2;
        t14Var.v0(iy3Var);
    }

    public final void E(int i, int i2) {
        t14 t14Var = this.I0;
        View m = t14Var.m(i);
        int K0 = t14Var.K0();
        int i3 = 1;
        if (m == null && Math.abs(i - K0) > 40) {
            if (t14Var.K0() < i) {
                i3 = 0;
            }
            vz6 vz6Var = this.e0;
            vz6Var.b = i3;
            vz6Var.d(i, i2, false, false);
            return;
        }
        this.N0 = true;
        this.H0.E0(i);
    }

    public final void F(h34 h34Var, String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        a34 a34Var;
        j41 j41Var;
        if (h34Var != null) {
            if (h34Var.getSpan() != null) {
                if (this.x1 != null) {
                    long j = h34Var.getSpan().documentId;
                    TLRPC.Document document = h34Var.getSpan().document;
                    o24 o24Var = h34Var.e;
                    if (o24Var != null && o24Var.i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (document == null) {
                        int i = 0;
                        while (true) {
                            ArrayList arrayList = this.u1;
                            if (i >= arrayList.size()) {
                                break;
                            }
                            o24 o24Var2 = (o24) arrayList.get(i);
                            int i2 = 0;
                            while (true) {
                                ArrayList arrayList2 = o24Var2.c;
                                if (arrayList2 != null && i2 < arrayList2.size()) {
                                    if (((TLRPC.Document) o24Var2.c.get(i2)).id == j) {
                                        document = (TLRPC.Document) o24Var2.c.get(i2);
                                        break;
                                    }
                                    i2++;
                                }
                            }
                            i++;
                        }
                    }
                    int i3 = this.g1;
                    if (document == null) {
                        document = en.e(i3, j);
                    }
                    if (document != null) {
                        str4 = z77.V(document);
                    } else {
                        str4 = null;
                    }
                    if (!z77.A3(document) && !zhf.h(i3).p() && (((a34Var = this.x1) == null || !a34Var.g()) && !this.Y0 && !z)) {
                        K(false);
                        e eVar = this.c2;
                        if (eVar != null) {
                            j41Var = j41.b0(eVar);
                        } else {
                            j41Var = new j41(this.r, this.d2);
                        }
                        if (!this.k2 && eVar != null) {
                            j41Var.K(2131624202, pm.X2(rf6.M0(2131743276, null)), rf6.M0(2131747349, null), new h14(this, (byte) 5)).j();
                        } else {
                            j41Var.r(document, pm.X2(rf6.M0(2131743277, null)), rf6.M0(2131746566, null), new h14(this, (byte) 4)).j();
                        }
                        this.k2 = !this.k2;
                        return;
                    }
                    this.F2 = SystemClock.elapsedRealtime();
                    K(true);
                    d("animated_" + j);
                    this.x1.u(j, document, str4, h34Var.b);
                    return;
                }
                return;
            }
            this.F2 = SystemClock.elapsedRealtime();
            K(true);
            if (str != null) {
                str2 = str;
            } else {
                str2 = (String) h34Var.getTag();
            }
            new SpannableStringBuilder().append((CharSequence) str2);
            if (str == null) {
                if (!h34Var.b && (str3 = (String) wx3.j.get(str2)) != null) {
                    str2 = a(str2, str3);
                }
                d(str2);
                a34 a34Var2 = this.x1;
                if (a34Var2 != null) {
                    a34Var2.k(wx3.c(str2));
                    return;
                }
                return;
            }
            a34 a34Var3 = this.x1;
            if (a34Var3 != null) {
                a34Var3.k(wx3.c(str));
            }
        }
    }

    public final void G(boolean z, boolean z2, boolean z3, boolean z4) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        boolean z5 = false;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.d;
            if (i >= arrayList2.size()) {
                break;
            }
            if (((t34) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((t34) arrayList2.get(i));
            }
            if (((t34) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((t34) arrayList2.get(i));
            }
            if (((t34) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((t34) arrayList2.get(i));
            }
            i++;
        }
        b18 b18Var = this.x;
        if (b18Var != null) {
            if (arrayList.size() > 1) {
                z5 = true;
            }
            pm.Y3(b18Var, z5, 1.0f, true, z4);
        }
        w14 w14Var = this.h;
        if (w14Var != null) {
            w14Var.setAdapter(null);
            w14Var.setAdapter(this.P0);
            if (b18Var != null) {
                b18Var.setViewPager(w14Var);
            }
        }
    }

    public final void H(final fr4 fr4Var, final TLObject tLObject, final rzc rzcVar, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        s34 s34Var;
        z24 z24Var;
        if (rzcVar != null) {
            if (!z || (z24Var = this.W) == null || z24Var.d == rzcVar.id) {
                if (!z && (s34Var = this.D0) != null && s34Var.d != rzcVar.id) {
                    return;
                }
                final boolean E0 = cw6.e0(this.g1).E0(rzcVar.id, true);
                boolean z3 = rzcVar.masks;
                if (E0) {
                    if (z3) {
                        G = rf6.G(rzcVar.count, "RemoveManyMasksCount", new Object[0]);
                    } else {
                        boolean z4 = rzcVar.emojis;
                        int i = rzcVar.count;
                        if (z4) {
                            G = rf6.G(i, "RemoveManyEmojiCount", new Object[0]);
                        } else {
                            G = rf6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    }
                } else if (z3) {
                    G = rf6.G(rzcVar.count, "AddManyMasksCount", new Object[0]);
                } else {
                    boolean z5 = rzcVar.emojis;
                    int i2 = rzcVar.count;
                    if (z5) {
                        G = rf6.G(i2, "AddManyEmojiCount", new Object[0]);
                    } else {
                        G = rf6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                }
                fr4Var.i(G, z2, true);
                fr4Var.p0.a(!E0, z2);
                fr4Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        int i3;
                        w34 w34Var = w34.this;
                        cw6 e0 = cw6.e0(w34Var.g1);
                        Context context = w34Var.getContext();
                        if (E0) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        int i4 = i3;
                        e eVar = w34Var.c2;
                        FrameLayout frameLayout = w34Var.s;
                        fr4 fr4Var2 = fr4Var;
                        TLObject tLObject2 = tLObject;
                        rzc rzcVar2 = rzcVar;
                        TLRPC.Document document2 = document;
                        boolean z6 = z;
                        e0.k2(context, tLObject2, document2, i4, eVar, frameLayout, false, true, new oaa(w34Var, fr4Var2, tLObject2, rzcVar2, document2, z6), false);
                        w34Var.H(fr4Var2, tLObject2, rzcVar2, document2, z6, true);
                    }
                });
            }
        }
    }

    public final void I(long j, boolean z, boolean z2) {
        int i;
        View childAt;
        float f;
        b18 b18Var = this.x;
        if (b18Var != null) {
            this.z1 = z;
            this.A1 = z2;
            if (!z2 && !z) {
                this.y1 = 0L;
            } else {
                this.y1 = j;
            }
            if (z2) {
                i = 2;
            } else {
                i = 0;
            }
            LinearLayout linearLayout = b18Var.d;
            if (i >= linearLayout.getChildCount()) {
                childAt = null;
            } else {
                childAt = linearLayout.getChildAt(i);
            }
            if (childAt != null) {
                if (this.y1 != 0) {
                    f = 0.15f;
                } else {
                    f = 1.0f;
                }
                childAt.setAlpha(f);
                long j2 = this.y1;
                w14 w14Var = this.h;
                int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (z2) {
                    if (i2 != 0 && w14Var.getCurrentItem() != 0) {
                        J(true, true);
                        O(false, true);
                        w14Var.x(0, false);
                    }
                } else if (i2 != 0 && w14Var.getCurrentItem() != 1) {
                    J(false, true);
                    O(false, true);
                    w14Var.x(1, false);
                }
            }
        }
    }

    public final void J(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        e7 e7Var = this.y;
        Object tag = e7Var.getTag();
        if (z) {
            if (tag == null) {
                return;
            }
        } else if (tag != null) {
            return;
        }
        if (!this.q2) {
            AnimatorSet animatorSet = this.J;
            Integer num = null;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.J = null;
            }
            if (!z) {
                num = 1;
            }
            e7Var.setTag(num);
            int i = 0;
            float f5 = 0.0f;
            if (z2) {
                if (z) {
                    e7Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.J = animatorSet2;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(e7Var, View.ALPHA, f3);
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(e7Var, View.SCALE_X, f4);
                if (z) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(e7Var, View.SCALE_Y, f5));
                this.J.setDuration(200L);
                this.J.setInterpolator(t43.g);
                this.J.addListener(new d24(this, z, (byte) 0));
                this.J.start();
                return;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            e7Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            e7Var.setScaleX(f2);
            if (z) {
                f5 = 1.0f;
            }
            e7Var.setScaleY(f5);
            if (!z) {
                i = 4;
            }
            e7Var.setVisibility(i);
        }
    }

    public final void K(boolean z) {
        Integer num;
        this.L = 0.0f;
        a34 a34Var = this.x1;
        if (a34Var != null && a34Var.y()) {
            z = false;
        }
        FrameLayout frameLayout = this.n;
        Object tag = frameLayout.getTag();
        if (z) {
            if (tag != null) {
                num = null;
            } else {
                return;
            }
        } else if (tag != null) {
            return;
        } else {
            num = 1;
        }
        frameLayout.setTag(num);
        this.G2.a(z, true);
    }

    public final void L(boolean z, boolean z2) {
        View view = this.S;
        Object tag = view.getTag();
        if (z) {
            if (tag == null) {
                return;
            }
        } else if (tag != null) {
            return;
        }
        AnimatorSet animatorSet = this.d0;
        Integer num = null;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d0 = null;
        }
        if (!z) {
            num = 1;
        }
        view.setTag(num);
        float f = 0.0f;
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.d0 = animatorSet2;
            if (z) {
                f = 1.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(view, View.ALPHA, f));
            this.d0.setDuration(200L);
            this.d0.setInterpolator(t43.g);
            this.d0.addListener(new qf2(this, (byte) 21));
            this.d0.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        view.setAlpha(f);
    }

    public final void M(boolean z) {
        for (int i = 0; i < 3; i++) {
            va5 u = u(i);
            int K0 = u.K0();
            if (z) {
                if (K0 == 1 || K0 == 2) {
                    u.m0(0);
                    C(i);
                }
            } else if (K0 == 0) {
                u.g1(0, 0);
            }
        }
    }

    public final void N(boolean z, boolean z2, boolean z3) {
        float f;
        float translationY;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        iqb O0 = gg7.w1(this.g1).O0(Long.valueOf(this.y1));
        if (O0 != null) {
            ac acVar = this.R0;
            if (z) {
                if (!gd2.N(O0) && (tL_chatBannedRights = O0.default_banned_rights) != null && (tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    e eVar = this.c2;
                    if (!(eVar instanceof wu1) || !((wu1) eVar).c5()) {
                        if (z2) {
                            acVar.setText(rf6.M0(2131749205, null));
                        } else if (z3) {
                            acVar.setText(rf6.M0(2131749204, null));
                        } else {
                            acVar.setText(rf6.M0(2131749198, null));
                        }
                    } else {
                        return;
                    }
                } else {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = O0.banned_rights;
                    if (tL_chatBannedRights2 == null) {
                        return;
                    }
                    if (pm.F1(tL_chatBannedRights2)) {
                        if (z2) {
                            acVar.setText(rf6.M0(2131753896, null));
                        } else if (z3) {
                            acVar.setText(rf6.M0(2131753922, null));
                        } else {
                            acVar.setText(rf6.M0(2131753887, null));
                        }
                    } else {
                        if (z2) {
                            acVar.setText(rf6.a0("AttachPlainRestricted", null, 2131753897, rf6.v(O0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = O0.banned_rights;
                        if (z3) {
                            acVar.setText(rf6.a0("AttachGifRestricted", null, 2131753923, rf6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            acVar.setText(rf6.a0("AttachStickersRestricted", null, 2131753888, rf6.v(tL_chatBannedRights3.until_date)));
                        }
                    }
                }
                acVar.setVisibility(0);
            }
            AnimatorSet animatorSet = this.R2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.R2 = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.R2 = animatorSet2;
            float f2 = 0.0f;
            float f3 = 1.0f;
            if (z) {
                f = acVar.getAlpha();
            } else {
                f = 1.0f;
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(acVar, View.ALPHA, f, f3);
            if (z) {
                translationY = pm.M(12.0f);
            } else {
                translationY = acVar.getTranslationY();
                f2 = pm.M(12.0f);
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(acVar, View.TRANSLATION_Y, translationY, f2));
            m14 m14Var = this.S2;
            if (m14Var != null) {
                pm.r(m14Var);
            }
            if (z) {
                m14 m14Var2 = new m14(this, z2, z3, (byte) 0);
                this.S2 = m14Var2;
                pm.i3(m14Var2, 3500L);
            }
            this.R2.setDuration(320L);
            this.R2.setInterpolator(t43.h);
            this.R2.start();
        }
    }

    public final void O(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        ImageView imageView = this.H;
        if (imageView != null && !this.r2) {
            Object tag = imageView.getTag();
            if (z) {
                if (tag == null) {
                    return;
                }
            } else if (tag != null) {
                return;
            }
            AnimatorSet animatorSet = this.K;
            Integer num = null;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.K = null;
            }
            if (!z) {
                num = 1;
            }
            imageView.setTag(num);
            int i = 0;
            float f5 = 0.0f;
            if (z2) {
                if (z) {
                    imageView.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.K = animatorSet2;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, View.ALPHA, f3);
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, View.SCALE_X, f4);
                if (z) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(imageView, View.SCALE_Y, f5));
                this.K.setDuration(200L);
                this.K.setInterpolator(t43.g);
                this.K.addListener(new d24(this, z, (byte) 1));
                this.K.start();
                return;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            imageView.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            imageView.setScaleX(f2);
            if (z) {
                f5 = 1.0f;
            }
            imageView.setScaleY(f5);
            if (!z) {
                i = 4;
            }
            imageView.setVisibility(i);
        }
    }

    public final void P(boolean z) {
        q14 q14Var = this.l0;
        if (q14Var != null) {
            int childCount = q14Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = q14Var.getChildAt(i);
                if (childAt instanceof dx2) {
                    ImageReceiver photoImage = ((dx2) childAt).getPhotoImage();
                    if (z) {
                        photoImage.x0 = true;
                        photoImage.u0(false);
                    } else {
                        photoImage.x0 = false;
                        photoImage.v0();
                    }
                }
            }
        }
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 4;
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            o14 o14Var = this.K0;
            o14Var.setAlpha(f3);
            if (f3 > 0.0f) {
                i4 = 0;
            } else {
                i4 = 4;
            }
            o14Var.setVisibility(i4);
            float f4 = 1.0f - f3;
            hr4 hr4Var = this.L0;
            hr4Var.setAlpha(f4);
            hr4Var.setTranslationY((-pm.M(15.0f)) * f3);
            int i7 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
            if (i7 > 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            hr4Var.setVisibility(i5);
            o2a o2aVar = this.Q;
            o2aVar.setAlpha(f4);
            o2aVar.setTranslationY(pm.M(30.0f) * f3);
            if (i7 > 0) {
                i6 = 0;
            }
            o2aVar.setVisibility(i6);
            R();
            this.B0.invalidate();
        } else if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            o14 o14Var2 = this.c0;
            o14Var2.setAlpha(f5);
            if (f5 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            o14Var2.setVisibility(i2);
            float f6 = 1.0f - f5;
            hr4 hr4Var2 = this.b0;
            hr4Var2.setAlpha(f6);
            hr4Var2.setTranslationY((-pm.M(15.0f)) * f5);
            int i8 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i3 = 0;
            } else {
                i3 = 4;
            }
            hr4Var2.setVisibility(i3);
            o2a o2aVar2 = this.O;
            o2aVar2.setAlpha(f6);
            o2aVar2.setTranslationY(pm.M(30.0f) * f5);
            if (i8 > 0) {
                i6 = 0;
            }
            o2aVar2.setVisibility(i6);
            R();
            this.N.invalidate();
        }
    }

    public final void R() {
        int measuredHeight;
        int M;
        e eVar;
        View view = (View) getParent();
        if (view != null) {
            float y = getY();
            if (getLayoutParams().height > 0) {
                measuredHeight = getLayoutParams().height;
            } else {
                measuredHeight = getMeasuredHeight();
            }
            float f = y + measuredHeight;
            if ((!pm.E && ((eVar = this.c2) == null || !eVar.isInBubbleMode())) || this.Z0) {
                M = view.getHeight();
            } else {
                M = pm.M(1.0f);
            }
            float f2 = f - M;
            int i = (this.t2 > 0.0f ? 1 : (this.t2 == 0.0f ? 0 : -1));
            FrameLayout frameLayout = this.n;
            if (i >= 0) {
                f2 += getMeasuredHeight() - this.t2;
            } else if (frameLayout.getTop() - f2 < 0.0f || !this.z2) {
                f2 = 0.0f;
            }
            float Y1 = (-f2) + pm.Y1(this.G2.e, pm.M(50.0f), -this.s2);
            frameLayout.setTranslationY(Y1);
            if (this.h0) {
                this.r.setTranslationY(Y1);
            }
        }
    }

    public final void S() {
        o14 o14Var;
        boolean z;
        int x;
        boolean z2;
        int x2;
        int x3;
        int x4;
        int x5;
        int x6;
        int x7;
        int x8;
        int x9;
        u04 u04Var;
        int x10;
        int x11;
        int x12;
        int x13;
        int x14;
        int x15;
        boolean z3 = this.y0;
        View view = this.w;
        if (!z3) {
            setBackground(null);
            view.setBackground(null);
        } else if (!pm.E && !this.R1) {
            int i = ave.tf;
            setBackgroundColor(x(i));
            if (this.h0) {
                view.setBackgroundColor(x(i));
            }
        } else {
            Drawable background = getBackground();
            int x16 = x(ave.tf);
            if (background != null && (background != this.I2 || x16 != this.J2)) {
                this.I2 = background;
                this.J2 = x16;
                background.setColorFilter(new PorterDuffColorFilter(x16, PorterDuff.Mode.MULTIPLY));
            }
        }
        ry3 ry3Var = this.M;
        if (ry3Var != null) {
            if (this.y0) {
                ry3Var.setBackgroundColor(x(ave.tf));
                this.S.setBackgroundColor(x(ave.wf));
            } else {
                ry3Var.setBackground(null);
            }
        }
        hz3 hz3Var = this.F1;
        if (hz3Var != null) {
            hz3Var.c.a();
        }
        int i2 = 0;
        while (true) {
            o14Var = this.c0;
            z = this.l2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                o14Var = this.K0;
            } else if (i2 != 1) {
                o14Var = this.s0;
            }
            if (o14Var != null) {
                k34 k34Var = o14Var.d;
                FrameLayout frameLayout = o14Var.n;
                boolean z4 = this.y0;
                View view2 = o14Var.f;
                if (z4) {
                    view2.setBackgroundColor(x(ave.tf));
                } else {
                    view2.setBackground(null);
                }
                o14Var.e.setBackgroundColor(x(ave.wf));
                e0a e0aVar = o14Var.c;
                if (z) {
                    x12 = t(0.4f);
                } else {
                    x12 = x(ave.vf);
                }
                e0aVar.a(x12);
                Drawable background2 = frameLayout.getBackground();
                if (z) {
                    x13 = t(0.06f);
                } else {
                    x13 = x(ave.uf);
                }
                ave.B1(x13, background2);
                frameLayout.invalidate();
                if (z) {
                    x14 = t(0.45f);
                } else {
                    x14 = x(ave.vf);
                }
                k34Var.setHintTextColor(x14);
                if (z) {
                    x15 = t(0.8f);
                } else {
                    x15 = x(ave.A6);
                }
                k34Var.setTextColor(x15);
            }
            i2++;
        }
        Paint paint = this.w1;
        if (paint != null) {
            paint.setColor(x(ave.Mf));
        }
        n24 n24Var = this.T;
        if (n24Var != null) {
            n24Var.setGlowColor(x(ave.tf));
        }
        q14 q14Var = this.H0;
        if (q14Var != null) {
            q14Var.setGlowColor(x(ave.tf));
        }
        v14 v14Var = this.F0;
        if (v14Var != null) {
            v14Var.setIndicatorColor(x(ave.Cf));
            v14Var.setUnderlineColor(x(ave.wf));
            if (this.y0) {
                v14Var.setBackgroundColor(x(ave.tf));
            } else {
                v14Var.setBackground(null);
            }
        }
        j24 j24Var = this.t0;
        if (j24Var != null) {
            j24Var.setIndicatorColor(x(ave.Cf));
            j24Var.setUnderlineColor(x(ave.wf));
            if (this.y0) {
                j24Var.setBackgroundColor(x(ave.tf));
            } else {
                j24Var.setBackground(null);
            }
        }
        if (z) {
            x = t(0.6f);
        } else {
            x = x(ave.Df);
        }
        if (x != this.K2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.K2 = x;
        e7 e7Var = this.y;
        if (e7Var != null) {
            if (z2) {
                e7Var.setColorFilter(new PorterDuffColorFilter(x, PorterDuff.Mode.MULTIPLY));
            }
            if (o14Var == null) {
                Drawable background3 = e7Var.getBackground();
                int i3 = ave.tf;
                ave.G1(background3, x(i3), false);
                ave.G1(e7Var.getBackground(), x(i3), true);
            }
        }
        ImageView imageView = this.H;
        if (imageView != null && z2) {
            imageView.setColorFilter(new PorterDuffColorFilter(x, PorterDuff.Mode.MULTIPLY));
        }
        ImageView imageView2 = this.I;
        if (imageView2 != null && z2) {
            imageView2.setColorFilter(new PorterDuffColorFilter(x, PorterDuff.Mode.MULTIPLY));
        }
        ac acVar = this.R0;
        if (acVar != null) {
            if (acVar.getBackground() instanceof ShapeDrawable) {
                ((ShapeDrawable) acVar.getBackground()).getPaint().setColor(x(ave.bg));
                acVar.invalidate();
            }
            acVar.setTextColor(x(ave.ag));
        }
        e34 e34Var = this.n0;
        if (e34Var != null) {
            g34 g34Var = e34Var.e;
            int i4 = ave.xf;
            int x17 = x(i4);
            if (x17 != this.L2) {
                this.L2 = x17;
                ((ImageView) g34Var.c).setColorFilter(new PorterDuffColorFilter(x17, PorterDuff.Mode.MULTIPLY));
            }
            ((TextView) g34Var.d).setTextColor(x(i4));
            ((RadialProgressView) g34Var.e).setProgressColor(x(ave.b6));
        }
        int x18 = x(ave.xi);
        if (this.h2 == null || x18 != this.M2) {
            this.M2 = x18;
            this.h2 = new PorterDuffColorFilter(x18, PorterDuff.Mode.SRC_IN);
        }
        int i5 = 0;
        while (true) {
            Drawable[] drawableArr = this.b1;
            if (i5 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i5];
            if (z) {
                x10 = t(0.4f);
            } else {
                x10 = x(ave.zf);
            }
            ave.D1(drawable, x10, false);
            Drawable drawable2 = drawableArr[i5];
            if (z) {
                x11 = t(0.8f);
            } else {
                x11 = x(ave.Af);
            }
            ave.D1(drawable2, x11, true);
            i5++;
        }
        if (ry3Var != null && (u04Var = ry3Var.y) != null) {
            u04Var.d();
        }
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr2 = this.c1;
            if (i6 >= drawableArr2.length) {
                break;
            }
            Drawable drawable3 = drawableArr2[i6];
            if (z) {
                x8 = t(0.4f);
            } else {
                x8 = x(ave.yf);
            }
            ave.D1(drawable3, x8, false);
            Drawable drawable4 = drawableArr2[i6];
            if (z) {
                x9 = t(0.8f);
            } else {
                x9 = x(ave.Af);
            }
            ave.D1(drawable4, x9, true);
            i6++;
        }
        int i7 = 0;
        while (true) {
            Drawable[] drawableArr3 = this.d1;
            if (i7 >= drawableArr3.length) {
                break;
            }
            Drawable drawable5 = drawableArr3[i7];
            if (z) {
                x6 = t(0.4f);
            } else {
                x6 = x(ave.yf);
            }
            ave.D1(drawable5, x6, false);
            Drawable drawable6 = drawableArr3[i7];
            if (z) {
                x7 = t(0.8f);
            } else {
                x7 = x(ave.Af);
            }
            ave.D1(drawable6, x7, true);
            i7++;
        }
        pue pueVar = this.e2;
        if (pueVar != null) {
            if (z) {
                x4 = t(0.4f);
            } else {
                x4 = x(ave.zf);
            }
            ave.D1(pueVar, x4, false);
            if (z) {
                x5 = t(0.8f);
            } else {
                x5 = x(ave.Af);
            }
            ave.D1(pueVar, x5, true);
        }
        pue pueVar2 = this.f2;
        if (pueVar2 != null) {
            if (z) {
                x2 = t(0.4f);
            } else {
                x2 = x(ave.Cf);
            }
            ave.D1(pueVar2, x2, false);
            if (z) {
                x3 = t(0.8f);
            } else {
                x3 = x(ave.Cf);
            }
            ave.D1(pueVar2, x3, true);
        }
    }

    public final void T() {
        n24 n24Var = this.T;
        if (n24Var != null) {
            for (int i = 0; i < n24Var.getChildCount(); i++) {
                View childAt = n24Var.getChildAt(i);
                if (childAt instanceof s24) {
                    ((s24) childAt).a(true);
                }
            }
        }
    }

    public final void U(int i) {
        int i2;
        if (!this.j0) {
            int i3 = -1;
            if (i != -1) {
                int size = getRecentEmoji().size() + (this.h0 ? 1 : 0);
                l24 l24Var = this.V;
                int i4 = l24Var.c;
                ArrayList arrayList = l24Var.y;
                int i5 = 0;
                if (i4 >= 0) {
                    i2 = 3;
                } else {
                    i2 = 0;
                }
                int i6 = size + i2;
                if (i >= i6) {
                    int i7 = 0;
                    while (true) {
                        String[][] strArr = pz3.e;
                        if (i7 >= 8) {
                            break;
                        }
                        i6 += strArr[i7].length + 1;
                        if (i < i6) {
                            i3 = i7 + 1;
                            break;
                        }
                        i7++;
                    }
                    if (i3 < 0) {
                        ArrayList<o24> emojipacks = getEmojipacks();
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                break;
                            } else if (((Integer) arrayList.get(size2)).intValue() <= i) {
                                o24 o24Var = (o24) this.u1.get(size2);
                                while (i5 < emojipacks.size()) {
                                    long j = emojipacks.get(i5).b.id;
                                    long j2 = o24Var.b.id;
                                    if (j == j2 && (!o24Var.g || (!o24Var.f && !this.t1.contains(Long.valueOf(j2))))) {
                                        char[] cArr = pz3.a;
                                        i5 = 9 + i5;
                                        break;
                                    }
                                    i5++;
                                }
                            } else {
                                size2--;
                            }
                        }
                    }
                    i5 = i3;
                }
                if (i5 >= 0) {
                    this.M.j(i5, true);
                }
            }
        }
    }

    public final void V() {
        boolean z;
        boolean z2;
        int i;
        l34 l34Var;
        int i2;
        boolean z3;
        boolean z4;
        j24 j24Var = this.t0;
        int currentPosition = j24Var.getCurrentPosition();
        int i3 = this.v0;
        if (currentPosition == i3) {
            z = true;
        } else {
            z = false;
        }
        if (i3 >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean isEmpty = this.m1.isEmpty();
        j24Var.d(false);
        this.v0 = -2;
        this.w0 = -2;
        this.x0 = -2;
        Drawable[] drawableArr = this.d1;
        if (!isEmpty) {
            this.v0 = 0;
            j24Var.b(0, drawableArr[0]).setContentDescription(rf6.M0(2131745895, null));
            i = 1;
        } else {
            i = 0;
        }
        this.w0 = i;
        j24Var.b(1, drawableArr[1]).setContentDescription(rf6.M0(2131750757, null));
        this.x0 = i + 1;
        Typeface typeface = pm.a;
        int i4 = this.g1;
        ArrayList arrayList = gg7.w1(i4).D3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            sx3 g = wx3.g(str);
            if (g != null) {
                TLRPC.Document W = cw6.e0(i4).W(str);
                String k = loa.k(i5 + 3, "tab");
                int i6 = j24Var.y;
                j24Var.y = i6 + 1;
                o6b o6bVar = (o6b) j24Var.n.get(k);
                if (o6bVar != null) {
                    j24Var.g(k, o6bVar, i6);
                    i2 = currentPosition;
                    z3 = z2;
                } else {
                    i2 = currentPosition;
                    z3 = z2;
                    o6bVar = new o6b(j24Var.getContext(), 2);
                    o6bVar.setFocusable(true);
                    o6bVar.setOnClickListener(new bo8(j24Var, (byte) 19));
                    o6bVar.setExpanded(j24Var.j0);
                    o6bVar.a(j24Var.m0);
                    j24Var.e.addView(o6bVar, i6);
                }
                o6bVar.d = false;
                o6bVar.setTag(2131296463, Integer.valueOf(i6));
                o6bVar.setTag(2131296593, g);
                o6bVar.setTag(2131296587, W);
                if (i6 == j24Var.H) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                o6bVar.setSelected(z4);
                j24Var.h.put(k, o6bVar);
                o6bVar.setContentDescription(str);
            } else {
                i2 = currentPosition;
                z3 = z2;
            }
            i5++;
            currentPosition = i2;
            z2 = z3;
        }
        int i7 = currentPosition;
        boolean z5 = z2;
        j24Var.h();
        j24Var.q();
        if (z && isEmpty) {
            j24Var.m(this.w0);
            o14 o14Var = this.s0;
            if (o14Var != null && (l34Var = o14Var.r) != null) {
                l34Var.R1(null);
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = fqf.a;
        if (j24Var.isLaidOut()) {
            if (!isEmpty) {
                if (!z5) {
                    j24Var.k(i7 + 1, 0);
                }
            } else if (z5) {
                j24Var.k(i7 - 1, 0);
            }
        }
    }

    public final void W() {
        e34 e34Var;
        int size = this.m1.size();
        long q = cw6.q(Integer.MAX_VALUE, this.m1);
        ArrayList arrayList = new ArrayList(cw6.e0(this.g1).m0);
        this.m1 = arrayList;
        long q2 = cw6.q(Integer.MAX_VALUE, arrayList);
        if ((this.t0 != null && size == 0 && !this.m1.isEmpty()) || (size != 0 && this.m1.isEmpty())) {
            V();
        }
        if ((size != this.m1.size() || q != q2) && (e34Var = this.r0) != null) {
            e34Var.f();
        }
    }

    public final void X(boolean z) {
        boolean z2;
        TLRPC.Document document;
        boolean z3;
        boolean z4;
        o6b o6bVar;
        boolean z5;
        boolean z6;
        wue wueVar;
        o6b o6bVar2;
        boolean z7;
        boolean z8;
        ArrayList<TLRPC.Document> arrayList;
        boolean z9;
        ArrayList<TLRPC.Document> arrayList2;
        rzc rzcVar;
        int i;
        final v14 v14Var = this.F0;
        if (v14Var != null) {
            nve nveVar = v14Var.e;
            if (v14Var.s != null) {
                return;
            }
            this.J1 = -2;
            this.K1 = -2;
            this.L1 = -2;
            this.M1 = -2;
            int i2 = 0;
            this.i0 = false;
            this.I1 = 0;
            int currentPosition = v14Var.getCurrentPosition();
            final ?? r6 = 1;
            if (getParent() != null && getVisibility() == 0 && (this.C1.size() != 0 || this.D1.size() != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            v14Var.d(z2);
            int i3 = this.g1;
            cw6 e0 = cw6.e0(i3);
            SharedPreferences sharedPreferences = gg7.w1(i3).e4;
            ArrayList arrayList3 = this.q1;
            arrayList3.clear();
            ArrayList arrayList4 = e0.w0[0];
            int size = arrayList4.size();
            for (int i4 = 0; i4 < size; i4++) {
                szc szcVar = (szc) arrayList4.get(i4);
                if (!e0.E0(szcVar.set.id, true)) {
                    arrayList3.add(szcVar);
                }
            }
            u34 u34Var = this.J0;
            if (u34Var != null) {
                u34Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.c1;
            wue wueVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((szc) arrayList4.get(0)).set.id)) {
                if (e0.y0[0].isEmpty()) {
                    i = 2;
                } else {
                    i = 3;
                }
                o6b c = v14Var.c(i, drawableArr[i]);
                c.h.setText(rf6.M0(2131750754, null));
                c.setContentDescription(rf6.M0(2131750756, null));
                int i5 = this.I1;
                this.L1 = i5;
                this.I1 = i5 + 1;
            }
            if (!this.o1.isEmpty()) {
                int i6 = this.I1;
                this.K1 = i6;
                this.I1 = i6 + 1;
                o6b c2 = v14Var.c(1, drawableArr[1]);
                c2.h.setText(rf6.M0(2131750761, null));
                c2.setContentDescription(rf6.M0(2131750764, null));
            }
            if (!this.n1.isEmpty()) {
                int i7 = this.I1;
                this.J1 = i7;
                this.I1 = i7 + 1;
                o6b c3 = v14Var.c(0, drawableArr[0]);
                c3.h.setText(rf6.M0(2131745894, null));
                c3.setContentDescription(rf6.M0(2131745895, null));
            }
            ArrayList arrayList5 = this.h1;
            arrayList5.clear();
            this.l1 = null;
            this.j1 = -1;
            this.i1 = -10;
            ArrayList arrayList6 = this.H2;
            if (arrayList6 == null || z) {
                arrayList6 = new ArrayList(e0.u0(0));
                this.H2 = arrayList6;
            }
            int i8 = 0;
            while (true) {
                szc[] szcVarArr = this.B1;
                if (i8 >= szcVarArr.length) {
                    break;
                }
                szc szcVar2 = szcVarArr[i8];
                long j2 = j;
                if (szcVar2 != null) {
                    dpd q0 = e0.q0(szcVar2.set.id);
                    if (q0 != null && (rzcVar = q0.set) != null && !rzcVar.archived) {
                        szcVarArr[i8] = null;
                    } else {
                        dpd dpdVar = new dpd();
                        dpdVar.set = szcVar2.set;
                        TLRPC.Document document2 = szcVar2.cover;
                        if (document2 != null) {
                            dpdVar.documents.add(document2);
                        } else if (!szcVar2.covers.isEmpty()) {
                            dpdVar.documents.addAll(szcVar2.covers);
                        }
                        if (!dpdVar.documents.isEmpty()) {
                            arrayList5.add(dpdVar);
                        }
                    }
                }
                i8++;
                j = j2;
            }
            long j3 = j;
            ArrayList y0 = gg7.w1(i3).y0(arrayList6);
            for (int i9 = 0; i9 < y0.size(); i9++) {
                dpd dpdVar2 = (dpd) y0.get(i9);
                rzc rzcVar2 = dpdVar2.set;
                if ((rzcVar2 == null || !rzcVar2.archived) && (arrayList2 = dpdVar2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(dpdVar2);
                }
            }
            if (this.N1 != null) {
                long j4 = gg7.w1(i3).e4.getLong("group_hide_stickers_" + this.N1.id, -1L);
                iqb O0 = gg7.w1(i3).O0(Long.valueOf(this.N1.id));
                if (O0 != null && this.N1.stickerset != null && gd2.N(O0)) {
                    rzc rzcVar3 = this.N1.stickerset;
                    if (rzcVar3 != null) {
                        if (j4 == rzcVar3.id) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        this.k1 = z9;
                    }
                } else {
                    if (j4 != -1) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    this.k1 = z8;
                }
                lqb lqbVar = this.N1;
                rzc rzcVar4 = lqbVar.stickerset;
                if (rzcVar4 != null) {
                    dpd b0 = e0.b0(rzcVar4);
                    if (b0 != null && (arrayList = b0.documents) != null && !arrayList.isEmpty() && b0.set != null) {
                        dpd dpdVar3 = new dpd();
                        dpdVar3.documents = b0.documents;
                        dpdVar3.packs = b0.packs;
                        dpdVar3.set = b0.set;
                        if (this.k1) {
                            this.i1 = arrayList5.size();
                            arrayList5.add(dpdVar3);
                        } else {
                            this.i1 = 0;
                            arrayList5.add(0, dpdVar3);
                        }
                        ?? r9 = dpdVar3;
                        if (!this.N1.can_set_stickers) {
                            r9 = 0;
                        }
                        this.l1 = r9;
                    }
                } else if (lqbVar.can_set_stickers) {
                    dpd dpdVar4 = new dpd();
                    if (this.k1) {
                        this.i1 = arrayList5.size();
                        arrayList5.add(dpdVar4);
                    } else {
                        this.i1 = 0;
                        arrayList5.add(0, dpdVar4);
                    }
                }
            }
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                if (i10 == this.i1) {
                    iqb O02 = gg7.w1(i3).O0(Long.valueOf(this.N1.id));
                    if (O02 == null) {
                        arrayList5.remove(i2);
                        i10--;
                    } else {
                        this.i0 = r6;
                        String str = "chat" + O02.id;
                        int i11 = v14Var.y;
                        v14Var.y = i11 + 1;
                        o6b o6bVar3 = (o6b) v14Var.n.get(str);
                        if (o6bVar3 != null) {
                            v14Var.g(str, o6bVar3, i11);
                            o6bVar2 = o6bVar3;
                        } else {
                            o6b o6bVar4 = new o6b(v14Var.getContext(), i2);
                            o6bVar4.setFocusable((boolean) r6);
                            o6bVar4.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b = r6;
                                    v14 v14Var2 = v14Var;
                                    switch (b) {
                                        case 0:
                                            v14Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                        default:
                                            v14Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                    }
                                }
                            });
                            nveVar.addView(o6bVar4, i11);
                            o6bVar4.x = r6;
                            nd0 nd0Var = new nd0(wueVar2);
                            nd0Var.s(pm.M(14.0f));
                            nd0Var.o(O02);
                            int i12 = v14Var.a;
                            ?? r3 = o6bVar4.e;
                            r3.setLayerNum(i12);
                            r3.g(O02, nd0Var);
                            r3.setAspectFit(r6);
                            o6bVar4.setExpanded(v14Var.j0);
                            o6bVar4.a(v14Var.m0);
                            o6bVar4.h.setText(O02.title);
                            o6bVar2 = o6bVar4;
                        }
                        o6bVar2.d = r6;
                        o6bVar2.setTag(2131296463, Integer.valueOf(i11));
                        if (i11 == v14Var.H) {
                            z7 = r6;
                        } else {
                            z7 = false;
                        }
                        o6bVar2.setSelected(z7);
                        v14Var.h.put(str, o6bVar2);
                    }
                    z5 = r6;
                    wueVar = null;
                    z4 = 0;
                } else {
                    dpd dpdVar5 = (dpd) arrayList5.get(i10);
                    rzc rzcVar5 = dpdVar5.set;
                    if (rzcVar5 != null && rzcVar5.thumb_document_id != j3) {
                        for (int i13 = 0; i13 < dpdVar5.documents.size(); i13++) {
                            document = dpdVar5.documents.get(i13);
                            if (document != null && dpdVar5.set.thumb_document_id == document.id) {
                                break;
                            }
                        }
                    }
                    document = null;
                    if (document == null) {
                        z3 = false;
                        document = dpdVar5.documents.get(0);
                    } else {
                        z3 = false;
                    }
                    Object y = le4.y(dpdVar5.set.thumbs, 90, z3, null, z3);
                    if (y == null || dpdVar5.set.gifs) {
                        y = document;
                    }
                    String str2 = "set" + dpdVar5.set.id;
                    int i14 = v14Var.y;
                    v14Var.y = i14 + 1;
                    o6b o6bVar5 = (o6b) v14Var.n.get(str2);
                    if (o6bVar5 != null) {
                        v14Var.g(str2, o6bVar5, i14);
                        z4 = false;
                        o6bVar = o6bVar5;
                    } else {
                        z4 = false;
                        o6b o6bVar6 = new o6b(v14Var.getContext(), 0);
                        o6bVar6.setFocusable((boolean) r6);
                        o6bVar6.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                byte b = r6;
                                v14 v14Var2 = v14Var;
                                switch (b) {
                                    case 0:
                                        v14Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                    default:
                                        v14Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                }
                            }
                        });
                        o6bVar6.setExpanded(v14Var.j0);
                        o6bVar6.a(v14Var.m0);
                        nveVar.addView(o6bVar6, i14);
                        o6bVar = o6bVar6;
                    }
                    z5 = r6;
                    o6bVar.e.setLayerNum(v14Var.a);
                    o6bVar.d = z4;
                    o6bVar.setTag(y);
                    o6bVar.setTag(2131296463, Integer.valueOf(i14));
                    o6bVar.setTag(2131296593, dpdVar5);
                    o6bVar.setTag(2131296587, document);
                    if (i14 == v14Var.H) {
                        z6 = z5;
                    } else {
                        z6 = z4;
                    }
                    o6bVar.setSelected(z6);
                    v14Var.h.put(str2, o6bVar);
                    StringBuilder sb = new StringBuilder();
                    sb.append(dpdVar5.set.title);
                    sb.append(", ");
                    wueVar = null;
                    sb.append(rf6.M0(2131754752, null));
                    o6bVar.setContentDescription(sb.toString());
                }
                i10++;
                wueVar2 = wueVar;
                i2 = z4;
                r6 = z5;
            }
            v14Var.h();
            v14Var.q();
            if (currentPosition != 0) {
                v14Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Y() {
        boolean z;
        int i;
        o2a o2aVar = this.G0;
        v14 v14Var = this.F0;
        if (v14Var != null && o2aVar == null && this.x1 != null) {
            v14Var.setTranslationY(this.x1.n() * (-pm.M(50.0f)));
        }
        if (o2aVar == null) {
            return;
        }
        if (getVisibility() == 0 && this.O0 && this.x1.n() != 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        o2aVar.setVisibility(i);
        if (z) {
            Rect rect = this.A2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.B0, rect, null);
            float n = this.x1.n() * pm.M(50.0f);
            int i2 = rect.left;
            if (i2 != 0 || n != 0.0f) {
                this.b2 = false;
            }
            o2aVar.setTranslationX(i2);
            float translationY = (((getTranslationY() + getTop()) - o2aVar.getTop()) - v14Var.getExpandedOffset()) - n;
            if (o2aVar.getTranslationY() != translationY) {
                o2aVar.setTranslationY(translationY);
                o2aVar.invalidate();
            }
        }
        if (this.b2 && z && this.T0) {
            v14Var.i(true, this.a2);
            return;
        }
        this.b2 = false;
        v14Var.i(false, this.a2);
    }

    public final void Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w34.Z():void");
    }

    @Override
    public final void b(int i) {
        setBottomInset(i);
    }

    @Override
    public final void c(float f) {
        this.t2 = f;
        R();
    }

    public final void d(String str) {
        if (str != null) {
            if (str.startsWith("animated_") || wx3.h(str)) {
                wx3.a(str);
                int i = 0;
                if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
                    wx3.t();
                    this.V.F(false);
                }
                wx3.s();
                if (!this.g2) {
                    ArrayList arrayList = this.D2;
                    if (arrayList == null) {
                        this.D2 = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    while (true) {
                        ArrayList arrayList2 = wx3.i;
                        if (i < arrayList2.size()) {
                            if (!((String) arrayList2.get(i)).startsWith("animated_")) {
                                this.D2.add((String) arrayList2.get(i));
                            }
                            i++;
                        } else {
                            this.E2 = this.D2.size();
                            return;
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dpd dpdVar;
        yjf yjfVar;
        rzc rzcVar;
        int i3 = ws7.z0;
        l24 l24Var = this.V;
        h14 h14Var = this.T2;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.C0 != null) {
                    X(((Boolean) objArr[1]).booleanValue());
                    Z();
                    B();
                    l();
                }
            } else if (((Integer) objArr[0]).intValue() == 5) {
                if (((Boolean) objArr[1]).booleanValue()) {
                    pm.r(h14Var);
                    pm.i3(h14Var, 100L);
                    return;
                }
                l24Var.F(false);
            }
        } else if (i == ws7.w3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            lqb lqbVar = this.N1;
            if (lqbVar != null && lqbVar.id == longValue && booleanValue) {
                l24Var.F(true);
            }
        } else if (i == ws7.Z0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
            }
        } else if (i == ws7.B0) {
            Z();
            b18 b18Var = this.x;
            if (b18Var != null) {
                int childCount = b18Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    b18Var.getChildAt(i4).invalidate();
                }
            }
            X(false);
        } else if (i == ws7.C0) {
            if (l24Var != null) {
                l24Var.F(false);
            }
        } else {
            int i5 = ws7.D0;
            z24 z24Var = this.W;
            if (i == i5) {
                Long l = (Long) objArr[0];
                long longValue2 = l.longValue();
                if (objArr.length > 1) {
                    dpdVar = (dpd) objArr[1];
                } else {
                    dpdVar = null;
                }
                if (dpdVar != null) {
                    s34 s34Var = this.D0;
                    if (s34Var != null && s34Var.d == longValue2 && s34Var.f.size() < dpdVar.documents.size()) {
                        s34Var.f = dpdVar.documents;
                        s34Var.f();
                    }
                    if (z24Var != null && z24Var.d == longValue2 && z24Var.f.size() < dpdVar.documents.size()) {
                        z24Var.f = dpdVar.documents;
                        z24Var.f();
                    }
                }
                lqb lqbVar2 = this.N1;
                if (lqbVar2 != null && (rzcVar = lqbVar2.stickerset) != null && rzcVar.id == longValue2) {
                    X(false);
                }
                HashMap hashMap = this.v1;
                if (hashMap.containsKey(l) && objArr.length >= 2 && ((yjf) hashMap.get(l)) != null && dpdVar != null && (yjfVar = (yjf) hashMap.remove(l)) != null) {
                    yjfVar.a(dpdVar);
                }
                pm.r(h14Var);
                pm.i3(h14Var, 100L);
                return;
            }
            int i6 = ws7.r4;
            n24 n24Var = this.T;
            if (i == i6) {
                q14 q14Var = this.H0;
                if (q14Var != null) {
                    int childCount2 = q14Var.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        View childAt = q14Var.getChildAt(i7);
                        if ((childAt instanceof n6b) || (childAt instanceof p5b)) {
                            childAt.invalidate();
                        }
                    }
                }
                if (n24Var != null) {
                    n24Var.invalidate();
                    int childCount3 = n24Var.getChildCount();
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt2 = n24Var.getChildAt(i8);
                        if (childAt2 instanceof h34) {
                            childAt2.invalidate();
                        }
                    }
                }
                hz3 hz3Var = this.F1;
                if (hz3Var != null) {
                    hz3Var.c.invalidate();
                }
                j24 j24Var = this.t0;
                if (j24Var != null) {
                    nve nveVar = j24Var.e;
                    int childCount4 = nveVar.getChildCount();
                    for (int i9 = 0; i9 < childCount4; i9++) {
                        nveVar.getChildAt(i9).invalidate();
                    }
                }
            } else if (i == ws7.M2) {
                if (n24Var != null && this.h0) {
                    if ((this.c0.c.k == 2 || n24Var.getAdapter() == z24Var) && !TextUtils.isEmpty(z24Var.w)) {
                        z24Var.E(z24Var.w, true);
                    }
                }
            } else if (i == ws7.o5) {
                if (l24Var != null) {
                    l24Var.F(false);
                }
                T();
                X(false);
            }
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        R();
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.h) {
            canvas.save();
            if (this.n.getVisibility() != 8 && !this.y0 && this.A0) {
                canvas.drawColor(en2.p(-1, 25));
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            float T0 = pm.T0(this.s2);
            if (T0 > 0.0f) {
                int q1 = ave.q1(T0, x(ave.tf));
                int i = this.C2;
                GradientDrawable gradientDrawable = this.B2;
                if (i != q1) {
                    gradientDrawable.setColors(new int[]{q1, ave.q1(0.66f, q1), en2.p(q1, 0)});
                    this.C2 = q1;
                }
                gradientDrawable.setBounds(0, getMeasuredHeight() - this.s2, getMeasuredWidth(), getMeasuredHeight());
                gradientDrawable.draw(canvas);
            }
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(int i, int i2, boolean z) {
        if (i == 2 || v(i).N(0) == null) {
            return;
        }
        e24 e24Var = new e24(getContext(), i2);
        e24Var.a = !z ? 1 : 0;
        u(i).v0(e24Var);
    }

    public final void g(boolean z) {
        if (z) {
            W();
            return;
        }
        int size = this.n1.size();
        int size2 = this.o1.size();
        int i = this.g1;
        this.n1 = cw6.e0(i).k0(0, true);
        this.o1 = cw6.e0(i).k0(2, false);
        if (zhf.h(i).p()) {
            this.p1 = cw6.e0(i).k0(7, false);
        } else {
            this.p1 = new ArrayList();
        }
        for (int i2 = 0; i2 < this.o1.size(); i2++) {
            TLRPC.Document document = (TLRPC.Document) this.o1.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < this.n1.size()) {
                    TLRPC.Document document2 = (TLRPC.Document) this.n1.get(i3);
                    if (document2.dc_id == document.dc_id && document2.id == document.id) {
                        this.n1.remove(i3);
                        break;
                    }
                    i3++;
                }
            }
        }
        if (gg7.w1(i).R3()) {
            int i4 = 0;
            while (i4 < this.o1.size()) {
                if (z77.k4((TLRPC.Document) this.o1.get(i4))) {
                    this.o1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.n1.size()) {
                if (z77.k4((TLRPC.Document) this.n1.get(i5))) {
                    this.n1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.n1.size() || size2 != this.o1.size()) {
            X(false);
        }
        p34 p34Var = this.C0;
        if (p34Var != null) {
            p34Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.E1;
    }

    public ArrayList<o24> getEmojipacks() {
        ArrayList<o24> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.u1;
            if (i < arrayList2.size()) {
                o24 o24Var = (o24) arrayList2.get(i);
                boolean z = o24Var.g;
                ArrayList arrayList3 = this.t1;
                if ((!z && (o24Var.f || arrayList3.contains(Long.valueOf(o24Var.b.id)))) || (o24Var.g && !o24Var.f && !arrayList3.contains(Long.valueOf(o24Var.b.id)))) {
                    arrayList.add(o24Var);
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.g2) {
            return wx3.i;
        }
        if (this.D2 == null) {
            this.D2 = new ArrayList();
        }
        if (wx3.i.size() != this.E2) {
            this.D2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = wx3.i;
                if (i >= arrayList.size()) {
                    break;
                }
                if (!((String) arrayList.get(i)).startsWith("animated_")) {
                    this.D2.add((String) arrayList.get(i));
                }
                i++;
            }
            this.E2 = this.D2.size();
        }
        return this.D2;
    }

    public float getStickersExpandOffset() {
        v14 v14Var = this.F0;
        if (v14Var == null) {
            return 0.0f;
        }
        return v14Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        int i;
        boolean z2;
        a34 a34Var = this.x1;
        zn0 zn0Var = this.b;
        n24 n24Var = this.T;
        o14 o14Var = this.c0;
        if (a34Var != null && a34Var.y()) {
            rc9 N = n24Var.N(0);
            if (N == null) {
                o14Var.e(true, !z);
            } else {
                if (N.a.getTop() < n24Var.getPaddingTop()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                o14Var.e(z2, !z);
            }
            L(false, !z);
            o14Var.setTranslationY(zn0Var.e * pm.M(15.0f));
        } else if (o14Var != null && n24Var != null) {
            rc9 N2 = n24Var.N(0);
            if (N2 != null) {
                i = N2.a.getTop();
            } else {
                i = -this.f1;
            }
            o14Var.setTranslationY((zn0Var.e * pm.M(15.0f)) + i);
            o14Var.e(false, !z);
            i(Math.round(this.M.getTranslationY()));
        }
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.V0[1];
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        boolean z = false;
        rc9 N = this.T.N(0);
        int M = pm.M(38.0f) + i;
        if (M > 0 && (N == null || N.a.getBottom() < M)) {
            z = true;
        }
        L(z, !this.O1);
    }

    public final void j(int i, View view) {
        n24 n24Var;
        rc9 N;
        int i2;
        ry3 ry3Var = this.M;
        int[] iArr = this.U0;
        if (view == null) {
            iArr[1] = 0;
            ry3Var.setTranslationY(0.0f);
        } else if (view.getVisibility() == 0 && !this.j0) {
            a34 a34Var = this.x1;
            if (a34Var == null || !a34Var.y()) {
                if (i > 0 && (n24Var = this.T) != null && n24Var.getVisibility() == 0 && (N = n24Var.N(0)) != null) {
                    int top = N.a.getTop();
                    if (this.h0) {
                        i2 = this.f1;
                    } else {
                        i2 = 0;
                    }
                    if (top + i2 >= n24Var.getPaddingTop()) {
                        return;
                    }
                }
                int i3 = iArr[1] - i;
                iArr[1] = i3;
                if (i3 > 0) {
                    iArr[1] = 0;
                } else if (i3 < (-pm.M(108.0f))) {
                    iArr[1] = -pm.M(108.0f);
                }
                ry3Var.setTranslationY(Math.max(-pm.M(36.0f), iArr[1]));
            }
        }
    }

    public final void k(boolean z) {
        f34 f34Var;
        int M0;
        q14 q14Var = this.l0;
        if (q14Var != null && (q14Var.getAdapter() instanceof e34)) {
            e34 e34Var = (e34) q14Var.getAdapter();
            if (!e34Var.s && e34Var.h == 0 && !e34Var.y.isEmpty() && (M0 = (f34Var = this.m0).M0()) != -1 && M0 > f34Var.A() - 5) {
                String str = e34Var.x;
                String str2 = e34Var.r;
                boolean z2 = e34Var.w;
                e34Var.F(str, str2, true, z2, z2);
            }
        }
        a34 a34Var = this.x1;
        o14 o14Var = this.s0;
        if (a34Var != null && a34Var.y()) {
            boolean z3 = false;
            rc9 N = q14Var.N(0);
            if (N == null) {
                o14Var.e(true, !z);
                return;
            }
            if (N.a.getTop() < q14Var.getPaddingTop()) {
                z3 = true;
            }
            o14Var.e(z3, !z);
        } else if (o14Var != null && q14Var != null) {
            o14Var.e(true, !z);
        }
    }

    public final void l() {
        int K0;
        v14 v14Var = this.F0;
        if (v14Var != null && (K0 = this.I0.K0()) != -1) {
            int i = this.K1;
            if (i <= 0 && (i = this.J1) <= 0) {
                i = this.I1;
            }
            v14Var.k(this.C0.F(K0), i);
        }
    }

    public final void m(int i) {
        int K0;
        int i2;
        int K02;
        if (i == 0) {
            if (!this.N0 && (K02 = this.I0.K0()) != -1 && this.H0 != null) {
                int i3 = this.K1;
                if (i3 <= 0 && (i3 = this.J1) <= 0) {
                    i3 = this.I1;
                }
                this.F0.k(this.C0.F(K02), i3);
            }
        } else if (i == 2) {
            vb9 adapter = this.l0.getAdapter();
            e34 e34Var = this.r0;
            if (adapter == e34Var && e34Var.M >= 0 && this.w0 >= 0 && this.v0 >= 0 && (K0 = this.m0.K0()) != -1) {
                if (K0 >= e34Var.M) {
                    i2 = this.w0;
                } else {
                    i2 = this.v0;
                }
                this.t0.k(i2, 0);
            }
        }
    }

    public final void n(boolean z) {
        int i;
        a34 a34Var = this.x1;
        zn0 zn0Var = this.a;
        q14 q14Var = this.H0;
        boolean z2 = false;
        o14 o14Var = this.K0;
        if (a34Var != null && a34Var.y()) {
            rc9 N = q14Var.N(0);
            if (N == null) {
                o14Var.e(true, !z);
            } else {
                if (N.a.getTop() < q14Var.getPaddingTop()) {
                    z2 = true;
                }
                o14Var.e(z2, !z);
            }
            o14Var.setTranslationY(zn0Var.e * pm.M(15.0f));
        } else if (o14Var != null && q14Var != null) {
            rc9 N2 = q14Var.N(0);
            if (N2 != null) {
                i = N2.a.getTop();
            } else {
                i = -this.f1;
            }
            o14Var.setTranslationY((zn0Var.e * pm.M(15.0f)) + i);
            o14Var.e(false, !z);
        }
    }

    public final void o(int i, int i2) {
        rc9 N;
        if (i == 1) {
            j(i2, this.T);
            return;
        }
        a34 a34Var = this.x1;
        if ((a34Var == null || !a34Var.y()) && !this.N0) {
            rb9 v = v(i);
            if (i2 > 0 && v != null && v.getVisibility() == 0 && (N = v.N(0)) != null && N.a.getTop() + this.f1 >= v.getPaddingTop()) {
                return;
            }
            int[] iArr = this.U0;
            int i3 = iArr[i] - i2;
            iArr[i] = i3;
            if (i3 > 0) {
                iArr[i] = 0;
            } else if (i3 < (-pm.M(288.0f))) {
                iArr[i] = -pm.M(288.0f);
            }
            if (i == 0) {
                Y();
            } else {
                w(i).setTranslationY(Math.max(-pm.M(48.0f), iArr[i]));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        r7g r7gVar = this.O2;
        if (r7gVar != null) {
            r7gVar.a();
            this.O2 = null;
        }
        r7g r7gVar2 = (r7g) new uv0(ws7.f(this.g1), this).b;
        r7gVar2.d(ws7.r4);
        r7gVar2.b(ws7.M2);
        r7gVar2.b(ws7.w3);
        this.O2 = r7gVar2;
        if (this.C0 != null) {
            r7gVar2.b(ws7.z0);
            r7gVar2.b(ws7.Z0);
            r7gVar2.b(ws7.B0);
            r7gVar2.b(ws7.D0);
            r7gVar2.b(ws7.o5);
            pm.h3(new h14(this, (byte) 2));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hz3 hz3Var = this.F1;
        if (hz3Var != null && hz3Var.isShowing()) {
            hz3Var.dismiss();
        }
        zw2 e = zw2.e();
        if (e.l == this.j2) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.S1 != i5) {
            this.S1 = i5;
            B();
        }
        super.onLayout(z, i, i2, i3, i4);
        R();
        Y();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.O1 = true;
        boolean z = pm.E;
        View view = this.w;
        boolean z2 = this.h0;
        if (!z && !this.R1) {
            if (this.P1 != 0) {
                if (!this.N2) {
                    setOutlineProvider(null);
                    setClipToOutline(false);
                    setElevation(0.0f);
                }
                if (this.y0) {
                    int i3 = ave.tf;
                    setBackgroundColor(x(i3));
                    if (z2) {
                        view.setBackgroundColor(x(i3));
                    }
                }
                this.P1 = 0;
            }
        } else if (this.P1 != 1) {
            if (!this.N2) {
                setOutlineProvider(this.Q1);
                setClipToOutline(true);
                setElevation(pm.M(2.0f));
            }
            setBackgroundResource(2131232770);
            Drawable background = getBackground();
            int i4 = ave.tf;
            background.setColorFilter(new PorterDuffColorFilter(x(i4), PorterDuff.Mode.MULTIPLY));
            if (z2 && this.y0) {
                view.setBackgroundColor(x(i4));
            }
            this.P1 = 1;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
        this.O1 = false;
        setTranslationY(getTranslationY());
    }

    public final void p() {
        HashMap hashMap = wx3.a;
        gg7.f1().edit().putBoolean("filled_default", true).commit();
        wx3.h.clear();
        wx3.i.clear();
        wx3.s();
        this.V.F(false);
    }

    public final void q(long j, boolean z) {
        o14 o14Var;
        l86 l86Var;
        View view;
        rb9 rb9Var;
        int i;
        int i2;
        dpd q0;
        p34 p34Var;
        int E;
        AnimatorSet animatorSet = this.Q0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Q0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (q0 = cw6.e0(this.g1).q0(j)) != null && (E = (p34Var = this.C0).E(q0)) >= 0 && E < p34Var.b()) {
            E(E, pm.M(48.0f));
        }
        int i4 = 0;
        e34 e34Var = this.n0;
        if (e34Var != null) {
            e34Var.O = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            rb9 rb9Var2 = this.H0;
            rb9 rb9Var3 = this.l0;
            o14 o14Var2 = this.s0;
            rb9 rb9Var4 = this.T;
            if (i5 == 0) {
                o14Var = this.c0;
                l86Var = this.U;
                view = this.M;
                rb9Var = rb9Var4;
            } else if (i5 == 1) {
                l86Var = this.m0;
                view = this.t0;
                rb9Var = rb9Var3;
                o14Var = o14Var2;
            } else {
                o14Var = this.K0;
                l86Var = this.I0;
                view = this.F0;
                rb9Var = rb9Var2;
            }
            if (o14Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                l34 l34Var = o14Var.r;
                int i7 = i3;
                o14Var.d.setText("");
                if (l34Var != null) {
                    l34Var.R1(null);
                    l34Var.P1();
                }
                int i8 = this.f1;
                if (i5 == currentItem && z) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.Q0 = animatorSet2;
                    Property property = View.TRANSLATION_Y;
                    if (view != null && i5 != 1) {
                        float[] fArr = new float[1];
                        fArr[i6] = 0.0f;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                        float[] fArr2 = new float[1];
                        fArr2[i6] = pm.M(36.0f);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(rb9Var, property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = pm.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(o14Var, property, fArr3);
                        Animator[] animatorArr = new Animator[3];
                        animatorArr[i6] = ofFloat;
                        animatorArr[1] = ofFloat2;
                        animatorArr[i7] = ofFloat3;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr4 = new float[1];
                        fArr4[i6] = pm.M(36.0f) - i8;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(rb9Var, property, fArr4);
                        Animator[] animatorArr2 = new Animator[1];
                        animatorArr2[i6] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.Q0.setDuration(200L);
                    this.Q0.setInterpolator(t43.h);
                    this.Q0.addListener(new k8(this, l86Var, rb9Var, (byte) 7));
                    this.Q0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (o14Var != o14Var2) {
                        o14Var.setTranslationY(pm.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (rb9Var == rb9Var2) {
                        i2 = i6;
                        rb9Var.setPadding(i2, pm.M(36.0f), i2, pm.M(44.0f) + this.s2);
                    } else {
                        i2 = i6;
                        if (rb9Var == rb9Var3) {
                            rb9Var.setPadding(i2, pm.M(40.0f), i2, pm.M(44.0f) + this.s2);
                        } else {
                            if (rb9Var == rb9Var4) {
                                rb9Var.setPadding(pm.M(5.0f), pm.M(36.0f), pm.M(5.0f), pm.M(44.0f) + this.s2);
                            }
                            i2 = 0;
                        }
                    }
                    l86Var.g1(i2, i2);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        int i9 = i4;
        if (!z) {
            this.x1.h(i9);
        }
    }

    public final void r(boolean z) {
        q(-1L, z);
    }

    @Override
    public final void requestLayout() {
        if (this.O1) {
            return;
        }
        super.requestLayout();
    }

    public final void s(boolean z) {
        p34 p34Var;
        boolean z2 = this.V2;
        this.V2 = z;
        if (z2 && !z) {
            int i = this.E1;
            if (i == 0) {
                l24 l24Var = this.V;
                if (l24Var != null) {
                    l24Var.F(false);
                }
            } else if (i == 1) {
                e34 e34Var = this.r0;
                if (e34Var != null) {
                    e34Var.f();
                }
            } else if (i == 2 && (p34Var = this.C0) != null) {
                p34Var.f();
            }
        }
    }

    public void setBlurredBackgroundDrawableFactory(en0 en0Var) {
        wue wueVar = this.d2;
        View view = this.y;
        if (view != null) {
            cn0 c = en0Var.c(view, null, false);
            c.q(u3h.e(wueVar));
            c.s(pm.M(18.0f));
            c.r(pm.M(6.0f));
            view.setBackground(c);
        }
        View view2 = this.I;
        if (view2 != null) {
            cn0 c2 = en0Var.c(view2, null, false);
            c2.q(u3h.e(wueVar));
            c2.s(pm.M(18.0f));
            c2.r(pm.M(6.0f));
            view2.setBackground(c2);
        }
        View view3 = this.x;
        if (view3 != null) {
            cn0 c3 = en0Var.c(view3, null, false);
            c3.q(u3h.e(wueVar));
            c3.s(pm.M(18.0f));
            c3.r(pm.M(6.0f));
            view3.setBackground(c3);
        }
        View view4 = this.H;
        if (view4 != null) {
            cn0 c4 = en0Var.c(view4, null, false);
            c4.q(u3h.e(wueVar));
            c4.s(pm.M(18.0f));
            c4.r(pm.M(6.0f));
            view4.setBackground(c4);
        }
    }

    public void setBottomInset(int i) {
        if (this.s2 != i) {
            this.s2 = i;
            f(i, this.O);
            f(i, this.Q);
            f(pm.M(44.0f) + i, this.T);
            f(pm.M(44.0f) + i, this.H0);
            f(pm.M(44.0f) + i, this.l0);
            FrameLayout frameLayout = this.s;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-i);
            }
            R();
            invalidate();
        }
    }

    public void setChatInfo(lqb lqbVar) {
        this.N1 = lqbVar;
        X(false);
    }

    public void setDelegate(a34 a34Var) {
        this.x1 = a34Var;
    }

    public void setDragListener(i24 i24Var) {
        this.S0 = i24Var;
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        o14 o14Var = this.K0;
        if (o14Var != null) {
            o14Var.d.setEnabled(z);
        }
        o14 o14Var2 = this.s0;
        if (o14Var2 != null) {
            o14Var2.d.setEnabled(z);
        }
        o14 o14Var3 = this.c0;
        if (o14Var3 != null) {
            o14Var3.d.setEnabled(z);
        }
    }

    public void setForseMultiwindowLayout(boolean z) {
        this.R1 = z;
    }

    public void setShouldDrawBackground(boolean z) {
        if (this.y0 != z) {
            this.y0 = z;
            updateColors();
        }
    }

    public void setShowing(boolean z) {
        this.T0 = z;
        Y();
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        Y();
        R();
    }

    @Override
    public void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            z = true;
        } else {
            z = false;
        }
        super.setVisibility(i);
        if (z) {
            if (i != 8) {
                wx3.t();
                this.V.F(false);
                r7g r7gVar = this.P2;
                int i2 = this.g1;
                if (r7gVar == null) {
                    r7gVar = (r7g) new uv0(ws7.f(i2), this).b;
                    r7gVar.b(ws7.z0);
                    this.P2 = r7gVar;
                }
                if (this.C0 != null) {
                    if (!this.Q2) {
                        this.Q2 = true;
                        r7gVar.b(ws7.Z0);
                    }
                    X(false);
                    B();
                }
                g(true);
                g(false);
                cw6.e0(i2).Z0(true, true, false, 0);
                cw6.e0(i2).Z0(false, true, false, 0);
                cw6.e0(i2).Z0(false, true, false, 2);
            }
            z14 z14Var = this.X0;
            if (z14Var != null) {
                z14Var.a();
            }
        }
    }

    public final int t(float f) {
        return en2.p(ave.u0(ave.Fl, this.d2), (int) (f * 255.0f));
    }

    public final va5 u(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.m0;
                }
                qf6.j(loa.k(i, "Unexpected argument: "));
                return null;
            }
            return this.U;
        }
        return this.I0;
    }

    @Override
    public final void updateColors() {
        try {
            S();
            g45 g45Var = this.o2;
            if (g45Var != null) {
                g45Var.a(x(ave.X5));
            }
            b18 b18Var = this.x;
            if (b18Var != null) {
                b18Var.setIndicatorColor(en2.p(x(ave.Af), 20));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final rb9 v(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.l0;
                }
                qf6.j(loa.k(i, "Unexpected argument: "));
                return null;
            }
            return this.T;
        }
        return this.H0;
    }

    public final HorizontalScrollView w(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.t0;
                }
                qf6.j(loa.k(i, "Unexpected argument: "));
                return null;
            }
            return this.M;
        }
        return this.F0;
    }

    public final int x(int i) {
        wue wueVar = this.d2;
        if (wueVar != null) {
            return wueVar.h(i);
        }
        return ave.v0(null, i, false);
    }

    public final void y() {
        o14 o14Var = this.K0;
        if (o14Var != null) {
            o14Var.a();
        }
        o14 o14Var2 = this.s0;
        if (o14Var2 != null) {
            o14Var2.a();
        }
        o14 o14Var3 = this.c0;
        if (o14Var3 != null) {
            o14Var3.a();
        }
    }

    public final void z() {
        r7g r7gVar = this.O2;
        if (r7gVar != null) {
            r7gVar.a();
            this.O2 = null;
        }
        r7g r7gVar2 = this.P2;
        if (r7gVar2 != null) {
            r7gVar2.a();
            this.P2 = null;
            this.Q2 = false;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void G0(float f, int i) {
    }
}
