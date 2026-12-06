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
public class w44 extends FrameLayout implements kvb, wa4, ut7, ot5 {
    public static final int U2 = 0;
    public final r44 A0;
    public final LongSparseArray A1;
    public int A2;
    public final s14 B0;
    public int B1;
    public ArrayList B2;
    public final j24 C0;
    public final kz3 C1;
    public int C2;
    public final k24 D0;
    public final int D1;
    public long D2;
    public final ImageView E;
    public final e24 E0;
    public final int[] E1;
    public final in0 E2;
    public final ImageView F;
    public final f24 F0;
    public int F1;
    public ArrayList F2;
    public AnimatorSet G;
    public u44 G0;
    public int G1;
    public Drawable G2;
    public AnimatorSet H;
    public final i24 H0;
    public int H1;
    public int H2;
    public float I;
    public final fs4 I0;
    public int I1;
    public int I2;
    public final b34 J;
    public boolean J0;
    public int J1;
    public int J2;
    public final w24 K;
    public boolean K0;
    public TLRPC.ChatFull K1;
    public int K2;
    public final ku L;
    public boolean L0;
    public boolean L1;
    public boolean L2;
    public final ds4 M;
    public final q34 M0;
    public int M1;
    public zfa M2;
    public final ku N;
    public AnimatorSet N0;
    public final du9 N1;
    public zfa N2;
    public final ds4 O;
    public final zb O0;
    public boolean O1;
    public boolean O2;
    public final View P;
    public d34 P0;
    public int P1;
    public AnimatorSet P2;
    public final j34 Q;
    public boolean Q0;
    public boolean Q1;
    public u14 Q2;
    public final x24 R;
    public final int[] R0;
    public boolean R1;
    public final o14 R2;
    public final g34 S;
    public final ObjectAnimator[] S0;
    public f44 S1;
    public boolean S2;
    public final w34 T;
    public boolean T0;
    public float T1;
    public boolean T2;
    public u44 U;
    public p24 U0;
    public float U1;
    public final fs4 V;
    public boolean V0;
    public float V1;
    public final w14 W;
    public boolean W0;
    public float W1;
    public String[] X0;
    public float X1;
    public final Drawable[] Y0;
    public boolean Y1;
    public final Drawable[] Z0;
    public final e Z1;
    public final in0 a;
    public AnimatorSet a0;
    public final Drawable[] a1;
    public final nvb a2;
    public final in0 b;
    public final v07 b0;
    public final String[] b1;
    public final gvb b2;
    public int c;
    public final v07 c0;
    public final int c1;
    public final gvb c2;
    public final ArrayList d;
    public boolean d0;
    public final int d1;
    public final boolean d2;
    public final ArrayList e;
    public final boolean e0;
    public final ArrayList e1;
    public LongSparseArray e2;
    public boolean f;
    public boolean f0;
    public int f1;
    public PorterDuffColorFilter f2;
    public boolean g0;
    public int g1;
    public final lw3 g2;
    public final l24 h;
    public final y14 h0;
    public boolean h1;
    public final s24 h2;
    public final z14 i0;
    public TLRPC.TL_messages_stickerSet i1;
    public boolean i2;
    public final c44 j0;
    public ArrayList j1;
    public final boolean j2;
    public final b44 k0;
    public ArrayList k1;
    public final at3 k2;
    public final e44 l0;
    public ArrayList l1;
    public final ps0 l2;
    public final HashMap m0;
    public ArrayList m1;
    public final n35 m2;
    public final FrameLayout n;
    public final s14 n0;
    public final ArrayList n1;
    public final t25 n2;
    public final b44 o0;
    public final ArrayList o1;
    public boolean o2;
    public final b24 p0;
    public final ArrayList p1;
    public boolean p2;
    public final e34 q0;
    public final ArrayList q1;
    public int q2;
    public final FrameLayout r;
    public boolean r0;
    public final ArrayList r1;
    public float r2;
    public final FrameLayout s;
    public int s0;
    public final HashMap s1;
    public View s2;
    public int t0;
    public final Paint t1;
    public int t2;
    public int u0;
    public x34 u1;
    public int u2;
    public boolean v0;
    public long v1;
    public long v2;
    public final View w;
    public boolean w0;
    public boolean w1;
    public boolean w2;
    public final k18 x;
    public boolean x0;
    public boolean x1;
    public boolean x2;
    public final m24 y;
    public final c24 y0;
    public final TLRPC.StickerSetCovered[] y1;
    public final Rect y2;
    public final o44 z0;
    public final LongSparseArray z1;
    public final GradientDrawable z2;

    public w44(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z5, final nvb nvbVar, boolean z6, boolean z7) {
        super(context);
        int y;
        int y2;
        int y3;
        int y4;
        int y5;
        int y6;
        int y7;
        int y8;
        int y9;
        int y10;
        int y11;
        int y12;
        int y13;
        int y14;
        int y15;
        int y16;
        int y17;
        int y18;
        o14 o14Var;
        boolean z8;
        int i;
        w24 w24Var;
        boolean z9;
        Context context2;
        final nvb nvbVar2;
        n35 n35Var;
        ArrayList arrayList;
        t25 t25Var;
        g34 g34Var;
        int i2;
        int i3;
        boolean z10;
        g34 g34Var2;
        boolean z11;
        boolean z12;
        nm0 nm0Var;
        n63 n63Var = n63.h;
        this.a = new in0(0, this, n63Var, 320L, false);
        this.b = new in0(1, this, n63Var, 320L, false);
        this.c = 2;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        this.e = new ArrayList();
        this.d0 = true;
        this.l0 = new e44(this);
        this.m0 = new HashMap();
        this.r0 = true;
        this.s0 = -2;
        this.t0 = -2;
        this.u0 = -2;
        this.v0 = true;
        this.x0 = true;
        this.J0 = true;
        this.R0 = new int[3];
        this.S0 = new ObjectAnimator[3];
        int i4 = uic.t0;
        this.d1 = i4;
        this.e1 = new ArrayList();
        this.j1 = new ArrayList();
        this.k1 = new ArrayList();
        this.l1 = new ArrayList();
        this.m1 = new ArrayList();
        this.n1 = new ArrayList();
        this.o1 = new ArrayList();
        this.p1 = new ArrayList();
        this.q1 = new ArrayList();
        this.r1 = new ArrayList();
        this.s1 = new HashMap();
        this.y1 = new TLRPC.StickerSetCovered[10];
        this.z1 = new LongSparseArray();
        this.A1 = new LongSparseArray();
        this.E1 = new int[2];
        this.G1 = -2;
        this.H1 = -2;
        this.I1 = -2;
        this.J1 = -2;
        this.M1 = -1;
        this.g2 = new lw3(this, (byte) 2);
        this.h2 = new s24(this);
        this.i2 = true;
        t25 t25Var2 = new t25();
        this.n2 = t25Var2;
        this.r2 = -1.0f;
        this.t2 = -1;
        this.u2 = -1;
        this.v2 = -1L;
        this.w2 = false;
        this.x2 = true;
        this.y2 = new Rect();
        this.z2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.E2 = new in0(0, new p14(this, (byte) 3), n63Var, 380L, true);
        this.R2 = new o14(this, (byte) 1);
        this.S2 = false;
        this.v0 = z5;
        this.Z1 = eVar;
        this.d2 = z;
        this.a2 = nvbVar;
        this.j2 = z7;
        n35 n35Var2 = new n35();
        this.m2 = n35Var2;
        n35Var2.a(y(svb.d6));
        if (z6) {
            t(true);
        }
        qo2.o(y(svb.Ll), 30);
        int M = ul.M(50.0f);
        this.c1 = M;
        this.e0 = z4;
        if (z7) {
            y = u(0.4f);
            y2 = u(0.8f);
        } else {
            y = y(svb.Jf);
            y2 = y(svb.Gf);
        }
        gvb V = svb.V(context, 2131232767, y, y2);
        if (z7) {
            y3 = u(0.4f);
            y4 = u(0.8f);
        } else {
            y3 = y(svb.Jf);
            y4 = y(svb.Gf);
        }
        gvb V2 = svb.V(context, 2131232764, y3, y4);
        if (z7) {
            y5 = u(0.4f);
            y6 = u(0.8f);
        } else {
            y5 = y(svb.Jf);
            y6 = y(svb.Gf);
        }
        this.Y0 = new Drawable[]{V, V2, svb.V(context, 2131232768, y5, y6)};
        if (z7) {
            y7 = u(0.4f);
            y8 = u(0.8f);
        } else {
            y7 = y(svb.Ef);
            y8 = y(svb.Gf);
        }
        gvb V3 = svb.V(context, 2131232133, y7, y8);
        if (z7) {
            y9 = u(0.4f);
            y10 = u(0.8f);
        } else {
            y9 = y(svb.Ef);
            y10 = y(svb.Gf);
        }
        gvb V4 = svb.V(context, 2131231069, y9, y10);
        if (z7) {
            y11 = u(0.4f);
            y12 = u(0.8f);
        } else {
            y11 = y(svb.Ef);
            y12 = y(svb.Gf);
        }
        gvb V5 = svb.V(context, 2131231072, y11, y12);
        if (z7) {
            y13 = u(0.4f);
            y14 = u(0.8f);
        } else {
            y13 = y(svb.Ef);
            y14 = y(svb.Gf);
        }
        gvb V6 = svb.V(context, 2131231070, y13, y14);
        this.b2 = V6;
        int i5 = svb.If;
        gvb V7 = svb.V(context, 2131231071, y(i5), y(i5));
        this.c2 = V7;
        this.Z0 = new Drawable[]{V3, V4, V5, new LayerDrawable(new Drawable[]{V6, V7})};
        if (z7) {
            y15 = u(0.4f);
            y16 = u(0.8f);
        } else {
            y15 = y(svb.Ef);
            y16 = y(svb.Gf);
        }
        gvb V8 = svb.V(context, 2131232133, y15, y16);
        if (z7) {
            y17 = u(0.4f);
            y18 = u(0.8f);
        } else {
            y17 = y(svb.Ef);
            y18 = y(svb.Gf);
        }
        this.a1 = new Drawable[]{V8, svb.V(context, 2131232794, y17, y18)};
        this.b1 = new String[]{fg6.M0(2131751153, null), fg6.M0(2131751152, null), fg6.M0(2131751151, null), fg6.M0(2131751150, null), fg6.M0(2131751149, null), fg6.M0(2131751148, null), fg6.M0(2131751147, null), fg6.M0(2131751146, null)};
        this.K1 = chatFull;
        Paint paint = new Paint(1);
        this.t1 = paint;
        paint.setColor(y(svb.Sf));
        mj mjVar = wpc.a;
        this.N1 = new du9(ul.M(6.0f));
        w24 w24Var2 = new w24(this, context);
        this.K = w24Var2;
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.b = w24Var2;
        arrayList2.add(obj);
        if (z) {
            yw6.d0(i4).D(5);
            yw6.d0(i4).y();
            this.f2 = new PorterDuffColorFilter(y(svb.Di), PorterDuff.Mode.SRC_IN);
        }
        j34 j34Var = new j34(this, context);
        this.Q = j34Var;
        t25Var2.b(j34Var);
        ee3 ee3Var = new ee3();
        ee3Var.c = (short) 220;
        ee3Var.e = (short) 220;
        ee3Var.f = (short) 160;
        ee3Var.g = (short) 160;
        ee3Var.i = n63.g;
        j34Var.setItemAnimator(ee3Var);
        j34Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final w44 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b = r3;
                w44 w44Var = this.b;
                switch (b) {
                    case 0:
                        ty2 e = ty2.e();
                        j34 j34Var2 = w44Var.Q;
                        w44Var.getMeasuredHeight();
                        return e.i(motionEvent, j34Var2, null, w44Var.h2, nvbVar);
                    case 1:
                        return ty2.e().i(motionEvent, w44Var.i0, w44Var.n0, w44Var.h2, nvbVar);
                    default:
                        ty2 e2 = ty2.e();
                        e24 e24Var = w44Var.E0;
                        w44Var.getMeasuredHeight();
                        return e2.i(motionEvent, e24Var, w44Var.B0, w44Var.h2, nvbVar);
                }
            }
        });
        j34Var.setOnItemLongClickListener(new p14(this, (byte) 1));
        j34Var.setInstantClick(true);
        x24 x24Var = new x24(this);
        this.R = x24Var;
        j34Var.setLayoutManager(x24Var);
        j34Var.setTopGlowOffset(ul.M(38.0f));
        j34Var.setBottomGlowOffset(ul.M(36.0f));
        j34Var.setPadding(ul.M(5.0f), ul.M(36.0f), ul.M(5.0f), ul.M(44.0f));
        int i6 = svb.zf;
        qwb.l(j34Var, 21, i6, nvbVar);
        j34Var.setItemSelectorColorProvider(new du3((byte) 8));
        j34Var.setClipToPadding(false);
        x24Var.O = new y24(this);
        g34 g34Var3 = new g34(this);
        this.S = g34Var3;
        j34Var.setAdapter(g34Var3);
        j34Var.i(new cs(this, (byte) 5));
        this.T = new w34(this, context);
        w24Var2.addView(j34Var, n0f.c(-1.0f, -1));
        v07 v07Var = new v07(j34Var, x24Var);
        this.c0 = v07Var;
        v07Var.r = new z24(this);
        j34Var.setOnScrollListener(new a34(this));
        if (eVar != null) {
            o14Var = new o14(this, (byte) 2);
            i = -1;
            w24Var = w24Var2;
            z9 = z7;
            context2 = context;
            nvbVar2 = nvbVar;
            n35Var = n35Var2;
            arrayList = arrayList2;
            t25Var = t25Var2;
            g34Var = g34Var3;
            i2 = i5;
            i3 = 5;
            z8 = z;
        } else {
            o14Var = null;
            z8 = z;
            i = -1;
            w24Var = w24Var2;
            z9 = z7;
            context2 = context;
            nvbVar2 = nvbVar;
            n35Var = n35Var2;
            arrayList = arrayList2;
            t25Var = t25Var2;
            g34Var = g34Var3;
            i2 = i5;
            i3 = 5;
        }
        b34 b34Var = new b34(this, context2, nvbVar2, z8, o14Var, z9);
        this.J = b34Var;
        if (z4) {
            w14 w14Var = new w14(this, context2);
            this.W = w14Var;
            w24Var.addView(w14Var, new FrameLayout.LayoutParams(i, ul.g1() + M));
            w14Var.d.setOnFocusChangeListener(new x14(this));
            fs4 fs4Var = new fs4(context2, nvbVar2);
            this.V = fs4Var;
            fs4Var.setVisibility(8);
            fs4Var.setOnBackClickListener(new View.OnClickListener(this) {
                public final w44 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    k44 k44Var;
                    byte b = r2;
                    w44 w44Var = this.b;
                    switch (b) {
                        case 0:
                            w34 w34Var = w44Var.T;
                            r34 r34Var = w34Var.c;
                            int childCount = r34Var.getChildCount();
                            for (int i7 = 0; i7 < childCount; i7++) {
                                ((es4) r34Var.getChildAt(i7)).a(false, true);
                            }
                            w34Var.d = 0L;
                            w34Var.G.b.a(false, true);
                            w34Var.f();
                            return;
                        case 1:
                            r44 r44Var = w44Var.A0;
                            r34 r34Var2 = r44Var.c;
                            int childCount2 = r34Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((es4) r34Var2.getChildAt(i8)).a(false, true);
                            }
                            r44Var.d = 0L;
                            r44Var.R.a.a(false, true);
                            r44Var.f();
                            return;
                        case 2:
                            x34 x34Var = w44Var.u1;
                            if (x34Var != null) {
                                x34Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = w44Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                k44Var = w44Var.W;
                            } else if (currentItem == 1) {
                                k44Var = w44Var.p0;
                            } else {
                                k44Var = w44Var.H0;
                            }
                            if (k44Var != null) {
                                i44 i44Var = k44Var.d;
                                i44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                i44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                i44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            w24Var.addView(fs4Var, new FrameLayout.LayoutParams(i, M));
        }
        if (Color.alpha(y(i6)) >= 255) {
            qwb.h(i6, nvbVar2, b34Var);
        }
        g34Var.G(true);
        b34Var.p(getEmojipacks());
        w24Var.addView(b34Var, n0f.c(36.0f, i));
        View view = new View(context2);
        this.P = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i7 = svb.Cf;
        qwb.h(i7, nvbVar2, view);
        g34 g34Var4 = g34Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, ul.g1(), 51);
        layoutParams.topMargin = ul.M(36.0f);
        w24Var.addView(view, layoutParams);
        ds4 ds4Var = new ds4(context2, nvbVar2);
        this.M = ds4Var;
        ku kuVar = new ku(context2, nvbVar2, (byte) 15);
        this.L = kuVar;
        kuVar.setVisibility(8);
        kuVar.addView(ds4Var, n0f.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        w24Var.addView(kuVar, n0f.e(i, -2, 80));
        if (z2) {
            y1a y1aVar = y1a.b;
            if (z3) {
                y14 y14Var = new y14(this, context2);
                this.h0 = y14Var;
                ?? obj2 = new Object();
                obj2.a = (byte) 1;
                obj2.b = y14Var;
                arrayList.add(obj2);
                z14 z14Var = new z14(this, context2);
                this.i0 = z14Var;
                t25Var.b(z14Var);
                z14Var.setClipToPadding(false);
                c44 c44Var = new c44(this);
                this.j0 = c44Var;
                z14Var.setLayoutManager(c44Var);
                z14Var.i(new a24(this));
                z14Var.setPadding(0, M, 0, ul.M(44.0f) + this.q2);
                ((rta) z14Var.getItemAnimator()).m = false;
                b44 b44Var = new b44(this, context2, true, Integer.MAX_VALUE);
                this.o0 = b44Var;
                z14Var.setAdapter(b44Var);
                this.k0 = new b44(this, context2, false, 0);
                z14Var.setOnScrollListener(new v44(this, 2));
                z14Var.setOnTouchListener(new View.OnTouchListener(this) {
                    public final w44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b = r3;
                        w44 w44Var = this.b;
                        switch (b) {
                            case 0:
                                ty2 e = ty2.e();
                                j34 j34Var2 = w44Var.Q;
                                w44Var.getMeasuredHeight();
                                return e.i(motionEvent, j34Var2, null, w44Var.h2, nvbVar2);
                            case 1:
                                return ty2.e().i(motionEvent, w44Var.i0, w44Var.n0, w44Var.h2, nvbVar2);
                            default:
                                ty2 e2 = ty2.e();
                                e24 e24Var = w44Var.E0;
                                w44Var.getMeasuredHeight();
                                return e2.i(motionEvent, e24Var, w44Var.B0, w44Var.h2, nvbVar2);
                        }
                    }
                });
                ?? r6 = new qd9(this) {
                    public final w44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void d(int i8, View view2) {
                        int i9;
                        String str;
                        byte b = r2;
                        w44 w44Var = this.b;
                        switch (b) {
                            case 0:
                                z14 z14Var2 = w44Var.i0;
                                b44 b44Var2 = w44Var.k0;
                                b44 b44Var3 = w44Var.o0;
                                if (w44Var.u1 != null) {
                                    b44Var3.getClass();
                                    ArrayList arrayList3 = b44Var3.y;
                                    if (z14Var2.getAdapter() == b44Var3) {
                                        if (i8 >= 0) {
                                            int i10 = b44Var3.I;
                                            if (i8 < i10) {
                                                w44Var.u1.u(view2, w44Var.j1.get(i8), null, "gif", true, 0, 0);
                                                return;
                                            }
                                            if (i10 > 0) {
                                                i9 = (i8 - i10) - 1;
                                            } else {
                                                i9 = i8;
                                            }
                                            if (i9 >= 0 && i9 < arrayList3.size()) {
                                                w44Var.u1.u(view2, arrayList3.get(i9), null, b44Var3.n, true, 0, 0);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (z14Var2.getAdapter() == b44Var2 && i8 >= 0 && i8 < b44Var2.y.size()) {
                                        w44Var.u1.u(view2, b44Var2.y.get(i8), b44Var2.x, b44Var2.n, true, 0, 0);
                                        w44Var.X();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                ie9 adapter = w44Var.E0.getAdapter();
                                r44 r44Var = w44Var.A0;
                                if (adapter == r44Var) {
                                    str = r44Var.O;
                                } else {
                                    str = null;
                                }
                                String str2 = str;
                                if (view2 instanceof nab) {
                                    nab nabVar = (nab) view2;
                                    if (nabVar.getSticker() != null && k97.X3(nabVar.getSticker()) && !uic.h(k5.a(w44Var.d1).a).p()) {
                                        ty2.e().n(nabVar);
                                        return;
                                    }
                                    ty2.e().k();
                                    if (!nabVar.r) {
                                        nabVar.r = true;
                                        nabVar.n = 0.5f;
                                        nabVar.y = 0L;
                                        mab mabVar = nabVar.a;
                                        mabVar.setAlpha(0.5f * nabVar.I);
                                        mabVar.invalidate();
                                        nabVar.s = System.currentTimeMillis();
                                        nabVar.invalidate();
                                        w44Var.u1.x(nabVar, nabVar.getSticker(), str2, nabVar.getParentObject(), nabVar.getSendAnimationData(), true, 0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                };
                this.n0 = r6;
                z14Var.setOnItemClickListener((qd9) r6);
                y14Var.addView(z14Var, n0f.c(-1.0f, -1));
                b24 b24Var = new b24(this, context2);
                this.p0 = b24Var;
                y14Var.addView(b24Var, new FrameLayout.LayoutParams(-1, ul.g1() + M));
                e34 e34Var = new e34(this, context2, nvbVar2);
                this.q0 = e34Var;
                e34Var.setType(y1aVar);
                e34Var.setUnderlineHeight(ul.g1());
                e34Var.setIndicatorColor(y(i2));
                e34Var.setUnderlineColor(y(i7));
                qwb.h(i6, nvbVar2, e34Var);
                W();
                e34Var.setDelegate(new p14(this, (byte) 2));
                b44Var.F("", "", true, true, true);
            }
            c24 c24Var = new c24(this, context2, z5);
            this.y0 = c24Var;
            yw6.d0(i4).D(0);
            yw6.d0(i4).z();
            e24 e24Var = new e24(this, context2);
            this.E0 = e24Var;
            t25Var.b(e24Var);
            f24 f24Var = new f24(this);
            this.F0 = f24Var;
            e24Var.setLayoutManager(f24Var);
            f24Var.O = new g24(this);
            e24Var.setPadding(0, ul.M(36.0f), 0, ul.M(44.0f));
            e24Var.setClipToPadding(false);
            ?? obj3 = new Object();
            obj3.a = (byte) 2;
            obj3.b = c24Var;
            arrayList.add(obj3);
            this.A0 = new r44(this, context2);
            o44 o44Var = new o44(this, context2);
            this.z0 = o44Var;
            e24Var.setAdapter(o44Var);
            e24Var.setOnTouchListener(new View.OnTouchListener(this) {
                public final w44 b;

                {
                    this.b = this;
                }

                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b = r3;
                    w44 w44Var = this.b;
                    switch (b) {
                        case 0:
                            ty2 e = ty2.e();
                            j34 j34Var2 = w44Var.Q;
                            w44Var.getMeasuredHeight();
                            return e.i(motionEvent, j34Var2, null, w44Var.h2, nvbVar2);
                        case 1:
                            return ty2.e().i(motionEvent, w44Var.i0, w44Var.n0, w44Var.h2, nvbVar2);
                        default:
                            ty2 e2 = ty2.e();
                            e24 e24Var2 = w44Var.E0;
                            w44Var.getMeasuredHeight();
                            return e2.i(motionEvent, e24Var2, w44Var.B0, w44Var.h2, nvbVar2);
                    }
                }
            });
            ?? r4 = new qd9(this) {
                public final w44 b;

                {
                    this.b = this;
                }

                @Override
                public final void d(int i8, View view2) {
                    int i9;
                    String str;
                    byte b = r2;
                    w44 w44Var = this.b;
                    switch (b) {
                        case 0:
                            z14 z14Var2 = w44Var.i0;
                            b44 b44Var2 = w44Var.k0;
                            b44 b44Var3 = w44Var.o0;
                            if (w44Var.u1 != null) {
                                b44Var3.getClass();
                                ArrayList arrayList3 = b44Var3.y;
                                if (z14Var2.getAdapter() == b44Var3) {
                                    if (i8 >= 0) {
                                        int i10 = b44Var3.I;
                                        if (i8 < i10) {
                                            w44Var.u1.u(view2, w44Var.j1.get(i8), null, "gif", true, 0, 0);
                                            return;
                                        }
                                        if (i10 > 0) {
                                            i9 = (i8 - i10) - 1;
                                        } else {
                                            i9 = i8;
                                        }
                                        if (i9 >= 0 && i9 < arrayList3.size()) {
                                            w44Var.u1.u(view2, arrayList3.get(i9), null, b44Var3.n, true, 0, 0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (z14Var2.getAdapter() == b44Var2 && i8 >= 0 && i8 < b44Var2.y.size()) {
                                    w44Var.u1.u(view2, b44Var2.y.get(i8), b44Var2.x, b44Var2.n, true, 0, 0);
                                    w44Var.X();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        default:
                            ie9 adapter = w44Var.E0.getAdapter();
                            r44 r44Var = w44Var.A0;
                            if (adapter == r44Var) {
                                str = r44Var.O;
                            } else {
                                str = null;
                            }
                            String str2 = str;
                            if (view2 instanceof nab) {
                                nab nabVar = (nab) view2;
                                if (nabVar.getSticker() != null && k97.X3(nabVar.getSticker()) && !uic.h(k5.a(w44Var.d1).a).p()) {
                                    ty2.e().n(nabVar);
                                    return;
                                }
                                ty2.e().k();
                                if (!nabVar.r) {
                                    nabVar.r = true;
                                    nabVar.n = 0.5f;
                                    nabVar.y = 0L;
                                    mab mabVar = nabVar.a;
                                    mabVar.setAlpha(0.5f * nabVar.I);
                                    mabVar.invalidate();
                                    nabVar.s = System.currentTimeMillis();
                                    nabVar.invalidate();
                                    w44Var.u1.x(nabVar, nabVar.getSticker(), str2, nabVar.getParentObject(), nabVar.getSendAnimationData(), true, 0);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            this.B0 = r4;
            e24Var.setOnItemClickListener((qd9) r4);
            qwb.l(e24Var, 21, i6, nvbVar2);
            c24Var.addView(e24Var);
            this.b0 = new v07(e24Var, f24Var);
            i24 i24Var = new i24(this, context2);
            this.H0 = i24Var;
            c24Var.addView(i24Var, new FrameLayout.LayoutParams(-1, ul.g1() + M));
            fs4 fs4Var2 = new fs4(context2, nvbVar2);
            this.I0 = fs4Var2;
            fs4Var2.setVisibility(8);
            fs4Var2.setOnBackClickListener(new View.OnClickListener(this) {
                public final w44 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    k44 k44Var;
                    byte b = r2;
                    w44 w44Var = this.b;
                    switch (b) {
                        case 0:
                            w34 w34Var = w44Var.T;
                            r34 r34Var = w34Var.c;
                            int childCount = r34Var.getChildCount();
                            for (int i72 = 0; i72 < childCount; i72++) {
                                ((es4) r34Var.getChildAt(i72)).a(false, true);
                            }
                            w34Var.d = 0L;
                            w34Var.G.b.a(false, true);
                            w34Var.f();
                            return;
                        case 1:
                            r44 r44Var = w44Var.A0;
                            r34 r34Var2 = r44Var.c;
                            int childCount2 = r34Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((es4) r34Var2.getChildAt(i8)).a(false, true);
                            }
                            r44Var.d = 0L;
                            r44Var.R.a.a(false, true);
                            r44Var.f();
                            return;
                        case 2:
                            x34 x34Var = w44Var.u1;
                            if (x34Var != null) {
                                x34Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = w44Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                k44Var = w44Var.W;
                            } else if (currentItem == 1) {
                                k44Var = w44Var.p0;
                            } else {
                                k44Var = w44Var.H0;
                            }
                            if (k44Var != null) {
                                i44 i44Var = k44Var.d;
                                i44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                i44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                i44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            c24Var.addView(fs4Var2, new FrameLayout.LayoutParams(-1, M));
            z10 = z5;
            j24 j24Var = new j24(this, context2, nvbVar2, eVar, z10);
            this.C0 = j24Var;
            j24Var.setDragEnabled(true);
            j24Var.setWillNotDraw(false);
            j24Var.setType(y1aVar);
            j24Var.setUnderlineHeight(e24Var.canScrollVertically(-1) ? ul.g1() : 0);
            j24Var.setIndicatorColor(y(i2));
            j24Var.setUnderlineColor(y(i7));
            if (viewGroup != null && z10) {
                k24 k24Var = new k24(this, context2);
                this.D0 = k24Var;
                k24Var.addView(j24Var, n0f.e(-1, 36, 51));
                viewGroup.addView(k24Var, n0f.c(-2.0f, -1));
            } else {
                c24Var.addView(j24Var, n0f.e(-1, 36, 51));
            }
            Y(true);
            j24Var.setDelegate(new p14(this, (byte) 4));
            e24Var.setOnScrollListener(new v44(this, 0));
            ds4 ds4Var2 = new ds4(context2, nvbVar2);
            this.O = ds4Var2;
            ku kuVar2 = new ku(context2, nvbVar2, (byte) 15);
            this.N = kuVar2;
            kuVar2.setVisibility(8);
            kuVar2.addView(ds4Var2, n0f.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            c24Var.addView(kuVar2, n0f.e(-1, -2, 80));
        } else {
            z10 = z5;
        }
        this.e.clear();
        this.e.addAll(this.d);
        l24 l24Var = new l24(this, context2);
        this.h = l24Var;
        l24Var.b(new l25(t25Var, l24Var));
        l24Var.setOverScrollMode(2);
        q34 q34Var = new q34(this);
        this.M0 = q34Var;
        l24Var.setAdapter(q34Var);
        m24 m24Var = new m24(this, context2);
        this.y = m24Var;
        m24Var.setHapticFeedbackEnabled(true);
        m24Var.setImageResource(2131232763);
        int u = z7 ? u(0.6f) : y(svb.Jf);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m24Var.setColorFilter(new PorterDuffColorFilter(u, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        m24Var.setScaleType(scaleType);
        m24Var.setContentDescription(fg6.M0(2131754916, null));
        m24Var.setFocusable(true);
        m24Var.setOnClickListener(new Object());
        b7f.a(m24Var);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, n0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (ul.g1() / ul.p) + 40.0f));
        } else {
            addView(frameLayout, n0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.s = frameLayout2;
        addView(frameLayout2, n0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n = frameLayout3;
        View view2 = new View(context2);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, ul.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, n0f.e(-1, 48, 80));
            frameLayout3.addView(m24Var, n0f.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context2);
                this.E = imageView;
                imageView.setImageResource(2131232766);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? u(0.6f) : y(svb.Jf), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(fg6.M0(2131745168, null));
                b7f.a(imageView);
                frameLayout3.addView(imageView, n0f.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final w44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view22) {
                        k44 k44Var;
                        byte b = r2;
                        w44 w44Var = this.b;
                        switch (b) {
                            case 0:
                                w34 w34Var = w44Var.T;
                                r34 r34Var = w34Var.c;
                                int childCount = r34Var.getChildCount();
                                for (int i72 = 0; i72 < childCount; i72++) {
                                    ((es4) r34Var.getChildAt(i72)).a(false, true);
                                }
                                w34Var.d = 0L;
                                w34Var.G.b.a(false, true);
                                w34Var.f();
                                return;
                            case 1:
                                r44 r44Var = w44Var.A0;
                                r34 r34Var2 = r44Var.c;
                                int childCount2 = r34Var2.getChildCount();
                                for (int i8 = 0; i8 < childCount2; i8++) {
                                    ((es4) r34Var2.getChildAt(i8)).a(false, true);
                                }
                                r44Var.d = 0L;
                                r44Var.R.a.a(false, true);
                                r44Var.f();
                                return;
                            case 2:
                                x34 x34Var = w44Var.u1;
                                if (x34Var != null) {
                                    x34Var.v();
                                    return;
                                }
                                return;
                            default:
                                int currentItem = w44Var.h.getCurrentItem();
                                if (currentItem == 0) {
                                    k44Var = w44Var.W;
                                } else if (currentItem == 1) {
                                    k44Var = w44Var.p0;
                                } else {
                                    k44Var = w44Var.H0;
                                }
                                if (k44Var != null) {
                                    i44 i44Var = k44Var.d;
                                    i44Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    i44Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    i44Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            k18 k18Var = new k18(context2, nvbVar2);
            this.x = k18Var;
            k18Var.setViewPager(l24Var);
            k18Var.setShouldExpand(false);
            k18Var.setIndicatorHeight(ul.M(3.0f));
            k18Var.setIndicatorColor(qo2.o(y(svb.Gf), 20));
            k18Var.setUnderlineHeight(0);
            k18Var.setTabPaddingLeftRight(ul.M(11.0f));
            k18Var.setPadding(ul.M(4.0f), ul.M(11.0f), ul.M(4.0f), ul.M(11.0f));
            frameLayout3.addView(k18Var, n0f.e(-2, 48, 81));
            k18Var.setOnPageChangeListener(new o24(this, z10));
            ImageView imageView2 = new ImageView(context2);
            this.F = imageView2;
            imageView2.setImageResource(2131232765);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? u(0.6f) : y(svb.Jf), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(fg6.M0(2131745509, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, n0f.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            imageView2.setOnClickListener(new View.OnClickListener(this) {
                public final w44 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view22) {
                    k44 k44Var;
                    byte b = r2;
                    w44 w44Var = this.b;
                    switch (b) {
                        case 0:
                            w34 w34Var = w44Var.T;
                            r34 r34Var = w34Var.c;
                            int childCount = r34Var.getChildCount();
                            for (int i72 = 0; i72 < childCount; i72++) {
                                ((es4) r34Var.getChildAt(i72)).a(false, true);
                            }
                            w34Var.d = 0L;
                            w34Var.G.b.a(false, true);
                            w34Var.f();
                            return;
                        case 1:
                            r44 r44Var = w44Var.A0;
                            r34 r34Var2 = r44Var.c;
                            int childCount2 = r34Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((es4) r34Var2.getChildAt(i8)).a(false, true);
                            }
                            r44Var.d = 0L;
                            r44Var.R.a.a(false, true);
                            r44Var.f();
                            return;
                        case 2:
                            x34 x34Var = w44Var.u1;
                            if (x34Var != null) {
                                x34Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = w44Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                k44Var = w44Var.W;
                            } else if (currentItem == 1) {
                                k44Var = w44Var.p0;
                            } else {
                                k44Var = w44Var.H0;
                            }
                            if (k44Var != null) {
                                i44 i44Var = k44Var.d;
                                i44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                i44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                i44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            addView(frameLayout3, n0f.d(56, 48.0f, (fg6.a0 ? 3 : i3) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            kg0 h0 = svb.h0(ul.M(56.0f), y(i6), y(i6));
            b7f.a(m24Var);
            m24Var.setPadding(0, 0, ul.M(2.0f), 0);
            m24Var.setBackground(h0);
            m24Var.setContentDescription(fg6.M0(2131754916, null));
            m24Var.setFocusable(true);
            frameLayout3.addView(m24Var, n0f.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(l24Var, 0, n0f.e(-1, -1, 51));
        zb zbVar = new zb(context2, (byte) 18);
        this.O0 = zbVar;
        int M2 = ul.M(6.0f);
        int i8 = svb.hg;
        ShapeDrawable b0 = svb.b0(M2, y(i8));
        mwb M3 = qwb.M(i8);
        zbVar.setBackground(b0);
        qwb.j(zbVar, b0, M3, null, nvbVar2);
        qwb.X(zbVar, svb.gg, nvbVar2);
        zbVar.setPadding(ul.M(12.0f), ul.M(7.0f), ul.M(12.0f), ul.M(7.0f));
        char c = 16;
        zbVar.setGravity(16);
        zbVar.setTextSize(1, 14.0f);
        zbVar.setVisibility(4);
        addView(zbVar, n0f.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.D1 = ul.M(ul.Q1() ? 40.0f : 32.0f);
        Field field = kz3.f;
        kz3 kz3Var = new kz3(new jz3(context2, nvbVar2));
        Field field2 = kz3.f;
        if (field2 == null) {
            try {
                field2 = PopupWindow.class.getDeclaredField("mOnScrollChangedListener");
                try {
                    field2.setAccessible(true);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                field2 = null;
            }
            kz3.f = field2;
        }
        if (field2 != null) {
            try {
                kz3Var.a = (ViewTreeObserver.OnScrollChangedListener) field2.get(kz3Var);
                kz3.f.set(kz3Var, kz3.g);
            } catch (Exception unused3) {
                kz3Var.a = null;
            }
        }
        this.C1 = kz3Var;
        kz3Var.c.setOnSelectionUpdateListener(new ga2(this, (byte) 24));
        this.B1 = qh7.d1().getInt("selected_page", 0);
        HashMap hashMap = yx3.h;
        if (!yx3.k) {
            yx3.k = true;
            SharedPreferences d1 = qh7.d1();
            try {
                hashMap.clear();
                if (d1.contains("emojis")) {
                    String string = d1.getString("emojis", "");
                    if (string != null && string.length() > 0) {
                        String[] split = string.split(",");
                        int length = split.length;
                        int i9 = 0;
                        while (i9 < length) {
                            String[] split2 = split[i9].split("=");
                            long longValue = Utilities.A(split2[0]).longValue();
                            char c2 = c;
                            StringBuilder sb = new StringBuilder();
                            String[] strArr = split;
                            int i10 = length;
                            int i11 = 0;
                            while (i11 < 4) {
                                int i12 = i11;
                                sb.insert(0, (char) longValue);
                                longValue >>= c2;
                                if (longValue == 0) {
                                    break;
                                }
                                i11 = i12 + 1;
                            }
                            if (sb.length() > 0) {
                                hashMap.put(sb.toString(), Utilities.z(split2[1]));
                            }
                            i9++;
                            c = c2;
                            split = strArr;
                            length = i10;
                        }
                    }
                    d1.edit().remove("emojis").commit();
                    yx3.r();
                } else {
                    String string2 = d1.getString("emojis2", "");
                    if (string2 != null && string2.length() > 0) {
                        for (String str : string2.split(",")) {
                            String[] split3 = str.split("=");
                            hashMap.put(split3[0], Utilities.z(split3[1]));
                        }
                    }
                }
                if (hashMap.isEmpty() && !d1.getBoolean("filled_default", false)) {
                    int i13 = 0;
                    while (true) {
                        String[] strArr2 = yx3.o;
                        if (i13 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i13], Integer.valueOf(strArr2.length - i13));
                        i13++;
                    }
                    d1.edit().putBoolean("filled_default", true).commit();
                    yx3.r();
                }
                yx3.s();
            } catch (Exception e) {
                if4.g(e, true);
            }
            try {
                String string3 = d1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        yx3.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z12 = true;
                if4.g(e2, true);
                g34Var2 = g34Var4;
                z11 = false;
            }
        }
        g34Var2 = g34Var4;
        z11 = false;
        z12 = true;
        g34Var2.F(z11);
        H(z12, z2, z3, z11);
        if (Build.VERSION.SDK_INT >= 31) {
            at3 at3Var = new at3(z11);
            this.k2 = at3Var;
            t25Var.a(at3Var);
            q35 q35Var = new q35(null);
            q35Var.f = n35Var;
            q35Var.d = at3Var;
            q35Var.e = -2;
            nm0Var = new nm0(q35Var, q35Var, q35Var);
            nm0Var.k = true;
            int M4 = ul.M(wc6.e(262144) ? 8.0f : 48.0f);
            nm0Var.d = M4;
            nm0Var.e = M4;
            nm0Var.j = t25Var;
        } else {
            n35 n35Var3 = n35Var;
            nm0Var = new nm0(n35Var3, n35Var3, n35Var3);
            nm0Var.j = t25Var;
            this.k2 = null;
        }
        this.l2 = new ps0(this, (byte) 4);
        setBlurredBackgroundDrawableFactory(nm0Var);
        t25Var.i(this);
        t25Var.a = new p14(this, (byte) 0);
    }

    public static String a(String str, String str2) {
        String str3;
        String str4;
        boolean z = true;
        if (jt2.c(str) != null) {
            if (jt2.c(str) == null) {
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
        if (yx3.b(str)) {
            str = gu2.m(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = gu2.m(2, 0, str);
        } else if (length > 3 && str.charAt(str.length() - 3) == 8205) {
            str3 = str.substring(str.length() - 3);
            str = gu2.m(3, 0, str);
        } else {
            str3 = null;
        }
        String i = f10.i(str, str2);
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

    public final void A() {
        zfa zfaVar = this.M2;
        if (zfaVar != null) {
            zfaVar.a();
            this.M2 = null;
        }
        zfa zfaVar2 = this.N2;
        if (zfaVar2 != null) {
            zfaVar2.a();
            this.N2 = null;
            this.O2 = false;
        }
    }

    public final void B(boolean z, boolean z2) {
        j44 j44Var;
        boolean z3;
        int i = this.B1;
        if (i != 0 && this.x1) {
            this.B1 = 0;
            i = 0;
        }
        if (i == 0 && this.w1) {
            this.B1 = 1;
            i = 1;
        }
        l24 l24Var = this.h;
        if (i != 0 && !z && this.e.size() != 1) {
            int i2 = this.B1;
            if (i2 == 1) {
                L(false, false);
                if (!this.v0 && !this.w0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                Q(z3, false);
                if (l24Var.getCurrentItem() != 2) {
                    l24Var.x(2, false);
                }
                j24 j24Var = this.C0;
                if (j24Var != null) {
                    this.T0 = true;
                    int i3 = this.H1;
                    if (i3 >= 0) {
                        j24Var.m(i3);
                    } else {
                        int i4 = this.G1;
                        if (i4 >= 0) {
                            j24Var.m(i4);
                        } else {
                            j24Var.m(this.F1);
                        }
                    }
                    this.T0 = false;
                    this.F0.g1(0, 0);
                }
            } else if (i2 == 2) {
                L(false, false);
                Q(false, false);
                if (l24Var.getCurrentItem() != 1) {
                    l24Var.x(1, false);
                }
                e34 e34Var = this.q0;
                if (e34Var != null) {
                    e34Var.m(0);
                }
                b24 b24Var = this.p0;
                if (b24Var != null && (j44Var = b24Var.r) != null) {
                    j44Var.P1(null);
                }
            }
        } else {
            L(true, false);
            Q(false, false);
            if (l24Var.getCurrentItem() != 0) {
                l24Var.x(0, !z);
            }
            if (z2) {
                ul.f3(new o14(this, (byte) 3), 350L);
            }
        }
        M(true);
    }

    public final void C() {
        o44 o44Var = this.z0;
        if (o44Var != null) {
            o44Var.f();
        }
        r44 r44Var = this.A0;
        if (r44Var != null) {
            r44Var.f();
        }
        if (ty2.e().E) {
            ty2.e().b();
        }
        ty2.e().k();
    }

    public final void D(int i) {
        x34 x34Var = this.u1;
        if ((x34Var != null && x34Var.z()) || i == 0) {
            return;
        }
        HorizontalScrollView x = x(i);
        this.R0[i] = 0;
        x.setTranslationY(0.0f);
    }

    public final void E(int i, int i2) {
        x24 x24Var = this.R;
        View m = x24Var.m(i);
        int K0 = x24Var.K0();
        int i3 = 1;
        if ((m == null && Math.abs(i - K0) > x24Var.J * 9.0f) || !fma.c()) {
            if (x24Var.K0() < i) {
                i3 = 0;
            }
            v07 v07Var = this.c0;
            v07Var.b = i3;
            v07Var.o(i, i2, false, false);
            return;
        }
        this.K0 = true;
        ky3 ky3Var = new ky3((byte) 1, this.Q.getContext(), this);
        ky3Var.a = i;
        ky3Var.p = i2;
        x24Var.v0(ky3Var);
    }

    public final void F(int i, int i2) {
        f24 f24Var = this.F0;
        View m = f24Var.m(i);
        int K0 = f24Var.K0();
        int i3 = 1;
        if (m == null && Math.abs(i - K0) > 40) {
            if (f24Var.K0() < i) {
                i3 = 0;
            }
            v07 v07Var = this.b0;
            v07Var.b = i3;
            v07Var.o(i, i2, false, false);
            return;
        }
        this.K0 = true;
        this.E0.C0(i);
    }

    public final void G(f44 f44Var, String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        x34 x34Var;
        h41 h41Var;
        if (f44Var != null) {
            if (f44Var.getSpan() != null) {
                if (this.u1 != null) {
                    long j = f44Var.getSpan().documentId;
                    TLRPC.Document document = f44Var.getSpan().document;
                    k34 k34Var = f44Var.e;
                    if (k34Var != null && k34Var.i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (document == null) {
                        int i = 0;
                        while (true) {
                            ArrayList arrayList = this.r1;
                            if (i >= arrayList.size()) {
                                break;
                            }
                            k34 k34Var2 = (k34) arrayList.get(i);
                            int i2 = 0;
                            while (true) {
                                ArrayList arrayList2 = k34Var2.c;
                                if (arrayList2 != null && i2 < arrayList2.size()) {
                                    if (((TLRPC.Document) k34Var2.c.get(i2)).id == j) {
                                        document = (TLRPC.Document) k34Var2.c.get(i2);
                                        break;
                                    }
                                    i2++;
                                }
                            }
                            i++;
                        }
                    }
                    int i3 = this.d1;
                    if (document == null) {
                        document = jm.e(i3, j);
                    }
                    if (document != null) {
                        str4 = k97.U(document);
                    } else {
                        str4 = null;
                    }
                    if (!k97.n3(document) && !uic.h(i3).p() && (((x34Var = this.u1) == null || !x34Var.h()) && !this.V0 && !z)) {
                        M(false);
                        e eVar = this.Z1;
                        if (eVar != null) {
                            h41Var = h41.b0(eVar);
                        } else {
                            h41Var = new h41(this.r, this.a2);
                        }
                        if (!this.i2 && eVar != null) {
                            h41Var.K(2131624188, ul.U2(fg6.M0(2131743460, null)), fg6.M0(2131747492, null), new o14(this, (byte) 5)).j();
                        } else {
                            h41Var.r(document, ul.U2(fg6.M0(2131743461, null)), fg6.M0(2131746710, null), new o14(this, (byte) 4)).j();
                        }
                        this.i2 = !this.i2;
                        return;
                    }
                    this.D2 = SystemClock.elapsedRealtime();
                    M(true);
                    d("animated_" + j);
                    this.u1.w(j, document, str4, f44Var.c);
                    return;
                }
                return;
            }
            this.D2 = SystemClock.elapsedRealtime();
            M(true);
            if (str != null) {
                str2 = str;
            } else {
                str2 = (String) f44Var.getTag();
            }
            new SpannableStringBuilder().append((CharSequence) str2);
            if (str == null) {
                if (!f44Var.c && (str3 = (String) yx3.j.get(str2)) != null) {
                    str2 = a(str2, str3);
                }
                d(str2);
                x34 x34Var2 = this.u1;
                if (x34Var2 != null) {
                    x34Var2.m(yx3.c(str2));
                    return;
                }
                return;
            }
            x34 x34Var3 = this.u1;
            if (x34Var3 != null) {
                x34Var3.m(yx3.c(str));
            }
        }
    }

    public final void H(boolean z, boolean z2, boolean z3, boolean z4) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        boolean z5 = false;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.d;
            if (i >= arrayList2.size()) {
                break;
            }
            if (((s44) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((s44) arrayList2.get(i));
            }
            if (((s44) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((s44) arrayList2.get(i));
            }
            if (((s44) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((s44) arrayList2.get(i));
            }
            i++;
        }
        k18 k18Var = this.x;
        if (k18Var != null) {
            if (arrayList.size() > 1) {
                z5 = true;
            }
            ul.V3(k18Var, z5, 1.0f, true, z4);
        }
        l24 l24Var = this.h;
        if (l24Var != null) {
            l24Var.setAdapter(null);
            l24Var.setAdapter(this.M0);
            if (k18Var != null) {
                k18Var.setViewPager(l24Var);
            }
        }
    }

    public final void I(final ds4 ds4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        r44 r44Var;
        w34 w34Var;
        if (stickerSet != null) {
            if (!z || (w34Var = this.T) == null || w34Var.d == stickerSet.id) {
                if (!z && (r44Var = this.A0) != null && r44Var.d != stickerSet.id) {
                    return;
                }
                final boolean D0 = yw6.d0(this.d1).D0(stickerSet.id, true);
                boolean z3 = stickerSet.masks;
                if (D0) {
                    if (z3) {
                        G = fg6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                    } else {
                        boolean z4 = stickerSet.emojis;
                        int i = stickerSet.count;
                        if (z4) {
                            G = fg6.G(i, "RemoveManyEmojiCount", new Object[0]);
                        } else {
                            G = fg6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    }
                } else if (z3) {
                    G = fg6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                } else {
                    boolean z5 = stickerSet.emojis;
                    int i2 = stickerSet.count;
                    if (z5) {
                        G = fg6.G(i2, "AddManyEmojiCount", new Object[0]);
                    } else {
                        G = fg6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                }
                ds4Var.i(G, z2, true);
                ds4Var.m0.a(!D0, z2);
                ds4Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        int i3;
                        w44 w44Var = w44.this;
                        yw6 d0 = yw6.d0(w44Var.d1);
                        Context context = w44Var.getContext();
                        if (D0) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        int i4 = i3;
                        e eVar = w44Var.Z1;
                        FrameLayout frameLayout = w44Var.s;
                        ds4 ds4Var2 = ds4Var;
                        TLObject tLObject2 = tLObject;
                        TLRPC.StickerSet stickerSet2 = stickerSet;
                        TLRPC.Document document2 = document;
                        boolean z6 = z;
                        d0.j2(context, tLObject2, document2, i4, eVar, frameLayout, false, true, new cea(w44Var, ds4Var2, tLObject2, stickerSet2, document2, z6), false);
                        w44Var.I(ds4Var2, tLObject2, stickerSet2, document2, z6, true);
                    }
                });
            }
        }
    }

    public final void K(long j, boolean z, boolean z2) {
        int i;
        View childAt;
        float f;
        k18 k18Var = this.x;
        if (k18Var != null) {
            this.w1 = z;
            this.x1 = z2;
            if (!z2 && !z) {
                this.v1 = 0L;
            } else {
                this.v1 = j;
            }
            if (z2) {
                i = 2;
            } else {
                i = 0;
            }
            LinearLayout linearLayout = k18Var.d;
            if (i >= linearLayout.getChildCount()) {
                childAt = null;
            } else {
                childAt = linearLayout.getChildAt(i);
            }
            if (childAt != null) {
                if (this.v1 != 0) {
                    f = 0.15f;
                } else {
                    f = 1.0f;
                }
                childAt.setAlpha(f);
                long j2 = this.v1;
                l24 l24Var = this.h;
                int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (z2) {
                    if (i2 != 0 && l24Var.getCurrentItem() != 0) {
                        L(true, true);
                        Q(false, true);
                        l24Var.x(0, false);
                    }
                } else if (i2 != 0 && l24Var.getCurrentItem() != 1) {
                    L(false, true);
                    Q(false, true);
                    l24Var.x(1, false);
                }
            }
        }
    }

    public final void L(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        m24 m24Var = this.y;
        Object tag = m24Var.getTag();
        if (z) {
            if (tag == null) {
                return;
            }
        } else if (tag != null) {
            return;
        }
        if (!this.o2) {
            AnimatorSet animatorSet = this.G;
            Integer num = null;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.G = null;
            }
            if (!z) {
                num = 1;
            }
            m24Var.setTag(num);
            int i = 0;
            float f5 = 0.0f;
            if (z2) {
                if (z) {
                    m24Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.G = animatorSet2;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(m24Var, View.ALPHA, f3);
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(m24Var, View.SCALE_X, f4);
                if (z) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(m24Var, View.SCALE_Y, f5));
                this.G.setDuration(200L);
                this.G.setInterpolator(n63.g);
                this.G.addListener(new t24(this, z, (byte) 0));
                this.G.start();
                return;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            m24Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            m24Var.setScaleX(f2);
            if (z) {
                f5 = 1.0f;
            }
            m24Var.setScaleY(f5);
            if (!z) {
                i = 4;
            }
            m24Var.setVisibility(i);
        }
    }

    public final void M(boolean z) {
        Integer num;
        this.I = 0.0f;
        x34 x34Var = this.u1;
        if (x34Var != null && x34Var.z()) {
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
        this.E2.a(z, true);
    }

    public final void N(boolean z, boolean z2) {
        View view = this.P;
        Object tag = view.getTag();
        if (z) {
            if (tag == null) {
                return;
            }
        } else if (tag != null) {
            return;
        }
        AnimatorSet animatorSet = this.a0;
        Integer num = null;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.a0 = null;
        }
        if (!z) {
            num = 1;
        }
        view.setTag(num);
        float f = 0.0f;
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.a0 = animatorSet2;
            if (z) {
                f = 1.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(view, View.ALPHA, f));
            this.a0.setDuration(200L);
            this.a0.setInterpolator(n63.g);
            this.a0.addListener(new ji2(this, (byte) 19));
            this.a0.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        view.setAlpha(f);
    }

    public final void O(boolean z) {
        for (int i = 0; i < 3; i++) {
            ba5 v = v(i);
            int K0 = v.K0();
            if (z) {
                if (K0 == 1 || K0 == 2) {
                    v.m0(0);
                    D(i);
                }
            } else if (K0 == 0) {
                v.g1(0, 0);
            }
        }
    }

    public final void P(boolean z, boolean z2, boolean z3) {
        float f;
        float translationY;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.Chat M0 = qh7.s1(this.d1).M0(Long.valueOf(this.v1));
        if (M0 != null) {
            zb zbVar = this.O0;
            if (z) {
                if (!se2.N(M0) && (tL_chatBannedRights = M0.default_banned_rights) != null && (tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    e eVar = this.Z1;
                    if (!(eVar instanceof gw1) || !((gw1) eVar).V4()) {
                        if (z2) {
                            zbVar.setText(fg6.M0(2131749310, null));
                        } else if (z3) {
                            zbVar.setText(fg6.M0(2131749309, null));
                        } else {
                            zbVar.setText(fg6.M0(2131749303, null));
                        }
                    } else {
                        return;
                    }
                } else {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = M0.banned_rights;
                    if (tL_chatBannedRights2 == null) {
                        return;
                    }
                    if (ul.D1(tL_chatBannedRights2)) {
                        if (z2) {
                            zbVar.setText(fg6.M0(2131753928, null));
                        } else if (z3) {
                            zbVar.setText(fg6.M0(2131753954, null));
                        } else {
                            zbVar.setText(fg6.M0(2131753919, null));
                        }
                    } else {
                        if (z2) {
                            zbVar.setText(fg6.a0("AttachPlainRestricted", null, 2131753929, fg6.v(M0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = M0.banned_rights;
                        if (z3) {
                            zbVar.setText(fg6.a0("AttachGifRestricted", null, 2131753955, fg6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            zbVar.setText(fg6.a0("AttachStickersRestricted", null, 2131753920, fg6.v(tL_chatBannedRights3.until_date)));
                        }
                    }
                }
                zbVar.setVisibility(0);
            }
            AnimatorSet animatorSet = this.P2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.P2 = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.P2 = animatorSet2;
            float f2 = 0.0f;
            float f3 = 1.0f;
            if (z) {
                f = zbVar.getAlpha();
            } else {
                f = 1.0f;
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(zbVar, View.ALPHA, f, f3);
            if (z) {
                translationY = ul.M(12.0f);
            } else {
                translationY = zbVar.getTranslationY();
                f2 = ul.M(12.0f);
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(zbVar, View.TRANSLATION_Y, translationY, f2));
            u14 u14Var = this.Q2;
            if (u14Var != null) {
                ul.r(u14Var);
            }
            if (z) {
                u14 u14Var2 = new u14(this, z2, z3, (byte) 0);
                this.Q2 = u14Var2;
                ul.f3(u14Var2, 3500L);
            }
            this.P2.setDuration(320L);
            this.P2.setInterpolator(n63.h);
            this.P2.start();
        }
    }

    public final void Q(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        ImageView imageView = this.E;
        if (imageView != null && !this.p2) {
            Object tag = imageView.getTag();
            if (z) {
                if (tag == null) {
                    return;
                }
            } else if (tag != null) {
                return;
            }
            AnimatorSet animatorSet = this.H;
            Integer num = null;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.H = null;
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
                this.H = animatorSet2;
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
                this.H.setDuration(200L);
                this.H.setInterpolator(n63.g);
                this.H.addListener(new t24(this, z, (byte) 1));
                this.H.start();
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

    public final void R(boolean z) {
        z14 z14Var = this.i0;
        if (z14Var != null) {
            int childCount = z14Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = z14Var.getChildAt(i);
                if (childAt instanceof xy2) {
                    ImageReceiver photoImage = ((xy2) childAt).getPhotoImage();
                    if (z) {
                        photoImage.u0 = true;
                        photoImage.w0(false);
                    } else {
                        photoImage.u0 = false;
                        photoImage.x0();
                    }
                }
            }
        }
    }

    public final void S() {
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
            if ((!ul.E && ((eVar = this.Z1) == null || !eVar.isInBubbleMode())) || this.W0) {
                M = view.getHeight();
            } else {
                M = ul.M(1.0f);
            }
            float f2 = f - M;
            int i = (this.r2 > 0.0f ? 1 : (this.r2 == 0.0f ? 0 : -1));
            FrameLayout frameLayout = this.n;
            if (i >= 0) {
                f2 += getMeasuredHeight() - this.r2;
            } else if (frameLayout.getTop() - f2 < 0.0f || !this.x2) {
                f2 = 0.0f;
            }
            float W1 = (-f2) + ul.W1(this.E2.e, ul.M(50.0f), -this.q2);
            frameLayout.setTranslationY(W1);
            if (this.e0) {
                this.r.setTranslationY(W1);
            }
        }
    }

    public final void T() {
        k44 k44Var;
        boolean z;
        int y;
        boolean z2;
        int y2;
        int y3;
        int y4;
        int y5;
        int y6;
        int y7;
        int y8;
        int y9;
        c14 c14Var;
        int y10;
        int y11;
        int y12;
        int y13;
        int y14;
        int y15;
        boolean z3 = this.v0;
        View view = this.w;
        if (!z3) {
            setBackground(null);
            view.setBackground(null);
        } else if (!ul.E && !this.O1) {
            int i = svb.zf;
            setBackgroundColor(y(i));
            if (this.e0) {
                view.setBackgroundColor(y(i));
            }
        } else {
            Drawable background = getBackground();
            int y16 = y(svb.zf);
            if (background != null && (background != this.G2 || y16 != this.H2)) {
                this.G2 = background;
                this.H2 = y16;
                background.setColorFilter(new PorterDuffColorFilter(y16, PorterDuff.Mode.MULTIPLY));
            }
        }
        b34 b34Var = this.J;
        if (b34Var != null) {
            if (this.v0) {
                b34Var.setBackgroundColor(y(svb.zf));
                this.P.setBackgroundColor(y(svb.Cf));
            } else {
                b34Var.setBackground(null);
            }
        }
        kz3 kz3Var = this.C1;
        if (kz3Var != null) {
            kz3Var.c.a();
        }
        int i2 = 0;
        while (true) {
            k44Var = this.W;
            z = this.j2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                k44Var = this.H0;
            } else if (i2 != 1) {
                k44Var = this.p0;
            }
            if (k44Var != null) {
                i44 i44Var = k44Var.d;
                FrameLayout frameLayout = k44Var.n;
                boolean z4 = this.v0;
                View view2 = k44Var.f;
                if (z4) {
                    view2.setBackgroundColor(y(svb.zf));
                } else {
                    view2.setBackground(null);
                }
                k44Var.e.setBackgroundColor(y(svb.Cf));
                f3a f3aVar = k44Var.c;
                if (z) {
                    y12 = u(0.4f);
                } else {
                    y12 = y(svb.Bf);
                }
                f3aVar.a(y12);
                Drawable background2 = frameLayout.getBackground();
                if (z) {
                    y13 = u(0.06f);
                } else {
                    y13 = y(svb.Af);
                }
                svb.C1(y13, background2);
                frameLayout.invalidate();
                if (z) {
                    y14 = u(0.45f);
                } else {
                    y14 = y(svb.Bf);
                }
                i44Var.setHintTextColor(y14);
                if (z) {
                    y15 = u(0.8f);
                } else {
                    y15 = y(svb.G6);
                }
                i44Var.setTextColor(y15);
            }
            i2++;
        }
        Paint paint = this.t1;
        if (paint != null) {
            paint.setColor(y(svb.Sf));
        }
        j34 j34Var = this.Q;
        if (j34Var != null) {
            j34Var.setGlowColor(y(svb.zf));
        }
        e24 e24Var = this.E0;
        if (e24Var != null) {
            e24Var.setGlowColor(y(svb.zf));
        }
        j24 j24Var = this.C0;
        if (j24Var != null) {
            j24Var.setIndicatorColor(y(svb.If));
            j24Var.setUnderlineColor(y(svb.Cf));
            if (this.v0) {
                j24Var.setBackgroundColor(y(svb.zf));
            } else {
                j24Var.setBackground(null);
            }
        }
        e34 e34Var = this.q0;
        if (e34Var != null) {
            e34Var.setIndicatorColor(y(svb.If));
            e34Var.setUnderlineColor(y(svb.Cf));
            if (this.v0) {
                e34Var.setBackgroundColor(y(svb.zf));
            } else {
                e34Var.setBackground(null);
            }
        }
        if (z) {
            y = u(0.6f);
        } else {
            y = y(svb.Jf);
        }
        if (y != this.I2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.I2 = y;
        m24 m24Var = this.y;
        if (m24Var != null) {
            if (z2) {
                m24Var.setColorFilter(new PorterDuffColorFilter(y, PorterDuff.Mode.MULTIPLY));
            }
            if (k44Var == null) {
                Drawable background3 = m24Var.getBackground();
                int i3 = svb.zf;
                svb.H1(background3, y(i3), false);
                svb.H1(m24Var.getBackground(), y(i3), true);
            }
        }
        ImageView imageView = this.E;
        if (imageView != null && z2) {
            imageView.setColorFilter(new PorterDuffColorFilter(y, PorterDuff.Mode.MULTIPLY));
        }
        ImageView imageView2 = this.F;
        if (imageView2 != null && z2) {
            imageView2.setColorFilter(new PorterDuffColorFilter(y, PorterDuff.Mode.MULTIPLY));
        }
        zb zbVar = this.O0;
        if (zbVar != null) {
            if (zbVar.getBackground() instanceof ShapeDrawable) {
                ((ShapeDrawable) zbVar.getBackground()).getPaint().setColor(y(svb.hg));
                zbVar.invalidate();
            }
            zbVar.setTextColor(y(svb.gg));
        }
        b44 b44Var = this.k0;
        if (b44Var != null) {
            d44 d44Var = b44Var.e;
            int i4 = svb.Df;
            int y17 = y(i4);
            if (y17 != this.J2) {
                this.J2 = y17;
                d44Var.a.setColorFilter(new PorterDuffColorFilter(y17, PorterDuff.Mode.MULTIPLY));
            }
            d44Var.b.setTextColor(y(i4));
            d44Var.c.setProgressColor(y(svb.h6));
        }
        int y18 = y(svb.Di);
        if (this.f2 == null || y18 != this.K2) {
            this.K2 = y18;
            this.f2 = new PorterDuffColorFilter(y18, PorterDuff.Mode.SRC_IN);
        }
        int i5 = 0;
        while (true) {
            Drawable[] drawableArr = this.Y0;
            if (i5 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i5];
            if (z) {
                y10 = u(0.4f);
            } else {
                y10 = y(svb.Ff);
            }
            svb.E1(drawable, y10, false);
            Drawable drawable2 = drawableArr[i5];
            if (z) {
                y11 = u(0.8f);
            } else {
                y11 = y(svb.Gf);
            }
            svb.E1(drawable2, y11, true);
            i5++;
        }
        if (b34Var != null && (c14Var = b34Var.y) != null) {
            c14Var.d();
        }
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr2 = this.Z0;
            if (i6 >= drawableArr2.length) {
                break;
            }
            Drawable drawable3 = drawableArr2[i6];
            if (z) {
                y8 = u(0.4f);
            } else {
                y8 = y(svb.Ef);
            }
            svb.E1(drawable3, y8, false);
            Drawable drawable4 = drawableArr2[i6];
            if (z) {
                y9 = u(0.8f);
            } else {
                y9 = y(svb.Gf);
            }
            svb.E1(drawable4, y9, true);
            i6++;
        }
        int i7 = 0;
        while (true) {
            Drawable[] drawableArr3 = this.a1;
            if (i7 >= drawableArr3.length) {
                break;
            }
            Drawable drawable5 = drawableArr3[i7];
            if (z) {
                y6 = u(0.4f);
            } else {
                y6 = y(svb.Ef);
            }
            svb.E1(drawable5, y6, false);
            Drawable drawable6 = drawableArr3[i7];
            if (z) {
                y7 = u(0.8f);
            } else {
                y7 = y(svb.Gf);
            }
            svb.E1(drawable6, y7, true);
            i7++;
        }
        gvb gvbVar = this.b2;
        if (gvbVar != null) {
            if (z) {
                y4 = u(0.4f);
            } else {
                y4 = y(svb.Ff);
            }
            svb.E1(gvbVar, y4, false);
            if (z) {
                y5 = u(0.8f);
            } else {
                y5 = y(svb.Gf);
            }
            svb.E1(gvbVar, y5, true);
        }
        gvb gvbVar2 = this.c2;
        if (gvbVar2 != null) {
            if (z) {
                y2 = u(0.4f);
            } else {
                y2 = y(svb.If);
            }
            svb.E1(gvbVar2, y2, false);
            if (z) {
                y3 = u(0.8f);
            } else {
                y3 = y(svb.If);
            }
            svb.E1(gvbVar2, y3, true);
        }
    }

    public final void U() {
        j34 j34Var = this.Q;
        if (j34Var != null) {
            for (int i = 0; i < j34Var.getChildCount(); i++) {
                View childAt = j34Var.getChildAt(i);
                if (childAt instanceof o34) {
                    ((o34) childAt).a(true);
                }
            }
        }
    }

    public final void V(int i) {
        int i2;
        if (!this.g0) {
            int i3 = -1;
            if (i != -1) {
                int size = getRecentEmoji().size() + (this.e0 ? 1 : 0);
                g34 g34Var = this.S;
                int i4 = g34Var.c;
                ArrayList arrayList = g34Var.y;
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
                        String[][] strArr = sz3.f;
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
                        ArrayList<k34> emojipacks = getEmojipacks();
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                break;
                            } else if (((Integer) arrayList.get(size2)).intValue() <= i) {
                                k34 k34Var = (k34) this.r1.get(size2);
                                while (i5 < emojipacks.size()) {
                                    long j = emojipacks.get(i5).b.id;
                                    long j2 = k34Var.b.id;
                                    if (j == j2 && (!k34Var.g || (!k34Var.f && !this.q1.contains(Long.valueOf(j2))))) {
                                        char[] cArr = sz3.a;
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
                    this.J.j(i5, true);
                }
            }
        }
    }

    public final void W() {
        boolean z;
        boolean z2;
        int i;
        j44 j44Var;
        int i2;
        boolean z3;
        boolean z4;
        e34 e34Var = this.q0;
        int currentPosition = e34Var.getCurrentPosition();
        int i3 = this.s0;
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
        boolean isEmpty = this.j1.isEmpty();
        e34Var.d(false);
        this.s0 = -2;
        this.t0 = -2;
        this.u0 = -2;
        Drawable[] drawableArr = this.a1;
        if (!isEmpty) {
            this.s0 = 0;
            e34Var.b(0, drawableArr[0]).setContentDescription(fg6.M0(2131746039, null));
            i = 1;
        } else {
            i = 0;
        }
        this.t0 = i;
        e34Var.b(1, drawableArr[1]).setContentDescription(fg6.M0(2131750792, null));
        this.u0 = i + 1;
        Typeface typeface = ul.a;
        int i4 = this.d1;
        ArrayList arrayList = qh7.s1(i4).A3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            ux3 g = yx3.g(str);
            if (g != null) {
                TLRPC.Document V = yw6.d0(i4).V(str);
                String k = to9.k(i5 + 3, "tab");
                int i6 = e34Var.y;
                e34Var.y = i6 + 1;
                lbb lbbVar = (lbb) e34Var.n.get(k);
                if (lbbVar != null) {
                    e34Var.g(k, lbbVar, i6);
                    i2 = currentPosition;
                    z3 = z2;
                } else {
                    i2 = currentPosition;
                    z3 = z2;
                    lbbVar = new lbb(e34Var.getContext(), 2);
                    lbbVar.setFocusable(true);
                    lbbVar.setOnClickListener(new gu8(e34Var, (byte) 14));
                    lbbVar.setExpanded(e34Var.g0);
                    lbbVar.a(e34Var.j0);
                    e34Var.e.addView(lbbVar, i6);
                }
                lbbVar.d = false;
                lbbVar.setTag(2131296463, Integer.valueOf(i6));
                lbbVar.setTag(2131296593, g);
                lbbVar.setTag(2131296587, V);
                if (i6 == e34Var.E) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                lbbVar.setSelected(z4);
                e34Var.h.put(k, lbbVar);
                lbbVar.setContentDescription(str);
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
        e34Var.h();
        e34Var.q();
        if (z && isEmpty) {
            e34Var.m(this.t0);
            b24 b24Var = this.p0;
            if (b24Var != null && (j44Var = b24Var.r) != null) {
                j44Var.P1(null);
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = gpc.a;
        if (e34Var.isLaidOut()) {
            if (!isEmpty) {
                if (!z5) {
                    e34Var.k(i7 + 1, 0);
                }
            } else if (z5) {
                e34Var.k(i7 - 1, 0);
            }
        }
    }

    public final void X() {
        b44 b44Var;
        int size = this.j1.size();
        long p = yw6.p(Integer.MAX_VALUE, this.j1);
        ArrayList arrayList = new ArrayList(yw6.d0(this.d1).j0);
        this.j1 = arrayList;
        long p2 = yw6.p(Integer.MAX_VALUE, arrayList);
        if ((this.q0 != null && size == 0 && !this.j1.isEmpty()) || (size != 0 && this.j1.isEmpty())) {
            W();
        }
        if ((size != this.j1.size() || p != p2) && (b44Var = this.o0) != null) {
            b44Var.f();
        }
    }

    public final void Y(boolean z) {
        boolean z2;
        TLRPC.Document document;
        boolean z3;
        byte b;
        boolean z4;
        nvb nvbVar;
        boolean z5;
        boolean z6;
        ArrayList<TLRPC.Document> arrayList;
        boolean z7;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        int i;
        final j24 j24Var = this.C0;
        if (j24Var != null) {
            gwb gwbVar = j24Var.e;
            if (j24Var.s != null) {
                return;
            }
            this.G1 = -2;
            this.H1 = -2;
            this.I1 = -2;
            this.J1 = -2;
            final byte b2 = 0;
            this.f0 = false;
            this.F1 = 0;
            int currentPosition = j24Var.getCurrentPosition();
            if (getParent() != null && getVisibility() == 0 && (this.z1.size() != 0 || this.A1.size() != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            j24Var.d(z2);
            int i2 = this.d1;
            yw6 d0 = yw6.d0(i2);
            SharedPreferences sharedPreferences = qh7.s1(i2).b4;
            ArrayList arrayList3 = this.n1;
            arrayList3.clear();
            ArrayList arrayList4 = d0.t0[0];
            int size = arrayList4.size();
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList4.get(i3);
                if (!d0.D0(stickerSetCovered.set.id, true)) {
                    arrayList3.add(stickerSetCovered);
                }
            }
            u44 u44Var = this.G0;
            if (u44Var != null) {
                u44Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.Z0;
            nvb nvbVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList4.get(0)).set.id)) {
                if (d0.v0[0].isEmpty()) {
                    i = 2;
                } else {
                    i = 3;
                }
                lbb c = j24Var.c(i, drawableArr[i]);
                c.h.setText(fg6.M0(2131750789, null));
                c.setContentDescription(fg6.M0(2131750791, null));
                int i4 = this.F1;
                this.I1 = i4;
                this.F1 = i4 + 1;
            }
            if (!this.l1.isEmpty()) {
                int i5 = this.F1;
                this.H1 = i5;
                this.F1 = i5 + 1;
                lbb c2 = j24Var.c(1, drawableArr[1]);
                c2.h.setText(fg6.M0(2131750796, null));
                c2.setContentDescription(fg6.M0(2131750799, null));
            }
            if (!this.k1.isEmpty()) {
                int i6 = this.F1;
                this.G1 = i6;
                this.F1 = i6 + 1;
                lbb c3 = j24Var.c(0, drawableArr[0]);
                c3.h.setText(fg6.M0(2131746038, null));
                c3.setContentDescription(fg6.M0(2131746039, null));
            }
            ArrayList arrayList5 = this.e1;
            arrayList5.clear();
            this.i1 = null;
            this.g1 = -1;
            this.f1 = -10;
            ArrayList arrayList6 = this.F2;
            if (arrayList6 == null || z) {
                arrayList6 = new ArrayList(d0.t0(0));
                this.F2 = arrayList6;
            }
            int i7 = 0;
            while (true) {
                TLRPC.StickerSetCovered[] stickerSetCoveredArr = this.y1;
                if (i7 >= stickerSetCoveredArr.length) {
                    break;
                }
                TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCoveredArr[i7];
                long j2 = j;
                if (stickerSetCovered2 != null) {
                    TLRPC.TL_messages_stickerSet p0 = d0.p0(stickerSetCovered2.set.id);
                    if (p0 != null && (stickerSet = p0.set) != null && !stickerSet.archived) {
                        stickerSetCoveredArr[i7] = null;
                    } else {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = new TLRPC.TL_messages_stickerSet();
                        tL_messages_stickerSet.set = stickerSetCovered2.set;
                        TLRPC.Document document2 = stickerSetCovered2.cover;
                        if (document2 != null) {
                            tL_messages_stickerSet.documents.add(document2);
                        } else if (!stickerSetCovered2.covers.isEmpty()) {
                            tL_messages_stickerSet.documents.addAll(stickerSetCovered2.covers);
                        }
                        if (!tL_messages_stickerSet.documents.isEmpty()) {
                            arrayList5.add(tL_messages_stickerSet);
                        }
                    }
                }
                i7++;
                j = j2;
            }
            long j3 = j;
            ArrayList w0 = qh7.s1(i2).w0(arrayList6);
            for (int i8 = 0; i8 < w0.size(); i8++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) w0.get(i8);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.K1 != null) {
                long j4 = qh7.s1(i2).b4.getLong("group_hide_stickers_" + this.K1.id, -1L);
                TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(this.K1.id));
                if (M0 != null && this.K1.stickerset != null && se2.N(M0)) {
                    TLRPC.StickerSet stickerSet3 = this.K1.stickerset;
                    if (stickerSet3 != null) {
                        if (j4 == stickerSet3.id) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        this.h1 = z7;
                    }
                } else {
                    if (j4 != -1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    this.h1 = z6;
                }
                TLRPC.ChatFull chatFull = this.K1;
                TLRPC.StickerSet stickerSet4 = chatFull.stickerset;
                if (stickerSet4 != null) {
                    TLRPC.TL_messages_stickerSet a0 = d0.a0(stickerSet4);
                    if (a0 != null && (arrayList = a0.documents) != null && !arrayList.isEmpty() && a0.set != null) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = new TLRPC.TL_messages_stickerSet();
                        tL_messages_stickerSet3.documents = a0.documents;
                        tL_messages_stickerSet3.packs = a0.packs;
                        tL_messages_stickerSet3.set = a0.set;
                        if (this.h1) {
                            this.f1 = arrayList5.size();
                            arrayList5.add(tL_messages_stickerSet3);
                        } else {
                            this.f1 = 0;
                            arrayList5.add(0, tL_messages_stickerSet3);
                        }
                        if (!this.K1.can_set_stickers) {
                            tL_messages_stickerSet3 = null;
                        }
                        this.i1 = tL_messages_stickerSet3;
                    }
                } else if (chatFull.can_set_stickers) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = new TLRPC.TL_messages_stickerSet();
                    if (this.h1) {
                        this.f1 = arrayList5.size();
                        arrayList5.add(tL_messages_stickerSet4);
                    } else {
                        this.f1 = 0;
                        arrayList5.add(0, tL_messages_stickerSet4);
                    }
                }
            }
            int i9 = 0;
            while (i9 < arrayList5.size()) {
                if (i9 == this.f1) {
                    TLRPC.Chat M02 = qh7.s1(i2).M0(Long.valueOf(this.K1.id));
                    if (M02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.f0 = true;
                        String str = "chat" + M02.id;
                        int i10 = j24Var.y;
                        j24Var.y = i10 + 1;
                        lbb lbbVar = (lbb) j24Var.n.get(str);
                        if (lbbVar != null) {
                            j24Var.g(str, lbbVar, i10);
                        } else {
                            lbbVar = new lbb(j24Var.getContext(), b2);
                            lbbVar.setFocusable(true);
                            lbbVar.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    j24 j24Var2 = j24Var;
                                    switch (b3) {
                                        case 0:
                                            j24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                        default:
                                            j24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                    }
                                }
                            });
                            gwbVar.addView(lbbVar, i10);
                            lbbVar.x = true;
                            uc0 uc0Var = new uc0(nvbVar2);
                            uc0Var.s(ul.M(14.0f));
                            uc0Var.p(M02);
                            int i11 = j24Var.a;
                            gf0 gf0Var = lbbVar.e;
                            gf0Var.setLayerNum(i11);
                            gf0Var.g(M02, uc0Var);
                            gf0Var.setAspectFit(true);
                            lbbVar.setExpanded(j24Var.g0);
                            lbbVar.a(j24Var.j0);
                            lbbVar.h.setText(M02.title);
                        }
                        lbbVar.d = true;
                        lbbVar.setTag(2131296463, Integer.valueOf(i10));
                        if (i10 == j24Var.E) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        lbbVar.setSelected(z5);
                        j24Var.h.put(str, lbbVar);
                    }
                    b = 0;
                    nvbVar = null;
                } else {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet5 = (TLRPC.TL_messages_stickerSet) arrayList5.get(i9);
                    TLRPC.StickerSet stickerSet5 = tL_messages_stickerSet5.set;
                    if (stickerSet5 != null && stickerSet5.thumb_document_id != j3) {
                        for (int i12 = 0; i12 < tL_messages_stickerSet5.documents.size(); i12++) {
                            document = tL_messages_stickerSet5.documents.get(i12);
                            if (document != null && tL_messages_stickerSet5.set.thumb_document_id == document.id) {
                                break;
                            }
                        }
                    }
                    document = null;
                    if (document == null) {
                        z3 = false;
                        document = tL_messages_stickerSet5.documents.get(0);
                    } else {
                        z3 = false;
                    }
                    Object x = df4.x(tL_messages_stickerSet5.set.thumbs, 90, z3, null, z3);
                    if (x == null || tL_messages_stickerSet5.set.gifs) {
                        x = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i13 = j24Var.y;
                    j24Var.y = i13 + 1;
                    lbb lbbVar2 = (lbb) j24Var.n.get(str2);
                    if (lbbVar2 != null) {
                        j24Var.g(str2, lbbVar2, i13);
                    } else {
                        lbbVar2 = new lbb(j24Var.getContext(), 0);
                        lbbVar2.setFocusable(true);
                        lbbVar2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                byte b3 = b2;
                                j24 j24Var2 = j24Var;
                                switch (b3) {
                                    case 0:
                                        j24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                    default:
                                        j24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                }
                            }
                        });
                        lbbVar2.setExpanded(j24Var.g0);
                        lbbVar2.a(j24Var.j0);
                        gwbVar.addView(lbbVar2, i13);
                    }
                    lbbVar2.e.setLayerNum(j24Var.a);
                    b = 0;
                    lbbVar2.d = false;
                    lbbVar2.setTag(x);
                    lbbVar2.setTag(2131296463, Integer.valueOf(i13));
                    lbbVar2.setTag(2131296593, tL_messages_stickerSet5);
                    lbbVar2.setTag(2131296587, document);
                    if (i13 == j24Var.E) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    lbbVar2.setSelected(z4);
                    j24Var.h.put(str2, lbbVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    nvbVar = null;
                    sb.append(fg6.M0(2131754752, null));
                    lbbVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                nvbVar2 = nvbVar;
            }
            j24Var.h();
            j24Var.q();
            if (currentPosition != 0) {
                j24Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Z() {
        boolean z;
        int i;
        k24 k24Var = this.D0;
        j24 j24Var = this.C0;
        if (j24Var != null && k24Var == null && this.u1 != null) {
            j24Var.setTranslationY(this.u1.o() * (-ul.M(50.0f)));
        }
        if (k24Var == null) {
            return;
        }
        if (getVisibility() == 0 && this.L0 && this.u1.o() != 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        k24Var.setVisibility(i);
        if (z) {
            Rect rect = this.y2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.y0, rect, null);
            float o = this.u1.o() * ul.M(50.0f);
            int i2 = rect.left;
            if (i2 != 0 || o != 0.0f) {
                this.Y1 = false;
            }
            k24Var.setTranslationX(i2);
            float translationY = (((getTranslationY() + getTop()) - k24Var.getTop()) - j24Var.getExpandedOffset()) - o;
            if (k24Var.getTranslationY() != translationY) {
                k24Var.setTranslationY(translationY);
                k24Var.invalidate();
            }
        }
        if (this.Y1 && z && this.Q0) {
            j24Var.i(true, this.X1);
            return;
        }
        this.Y1 = false;
        j24Var.i(false, this.X1);
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w44.a0():void");
    }

    @Override
    public final void b(int i) {
        setBottomInset(i);
    }

    @Override
    public final void c(float f) {
        this.r2 = f;
        S();
    }

    public final void d(String str) {
        if (str != null) {
            if (str.startsWith("animated_") || yx3.h(str)) {
                yx3.a(str);
                int i = 0;
                if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
                    yx3.s();
                    this.S.F(false);
                }
                yx3.r();
                if (!this.d2) {
                    ArrayList arrayList = this.B2;
                    if (arrayList == null) {
                        this.B2 = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    while (true) {
                        ArrayList arrayList2 = yx3.i;
                        if (i < arrayList2.size()) {
                            if (!((String) arrayList2.get(i)).startsWith("animated_")) {
                                this.B2.add((String) arrayList2.get(i));
                            }
                            i++;
                        } else {
                            this.C2 = this.B2.size();
                            return;
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        mkc mkcVar;
        TLRPC.StickerSet stickerSet;
        int i3 = yt7.z0;
        g34 g34Var = this.S;
        o14 o14Var = this.R2;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.z0 != null) {
                    Y(((Boolean) objArr[1]).booleanValue());
                    a0();
                    C();
                    l();
                }
            } else if (((Integer) objArr[0]).intValue() == 5) {
                if (((Boolean) objArr[1]).booleanValue()) {
                    ul.r(o14Var);
                    ul.f3(o14Var, 100L);
                    return;
                }
                g34Var.F(false);
            }
        } else if (i == yt7.t3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            TLRPC.ChatFull chatFull = this.K1;
            if (chatFull != null && chatFull.id == longValue && booleanValue) {
                g34Var.F(true);
            }
        } else if (i == yt7.Z0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
            }
        } else if (i == yt7.B0) {
            a0();
            k18 k18Var = this.x;
            if (k18Var != null) {
                int childCount = k18Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    k18Var.getChildAt(i4).invalidate();
                }
            }
            Y(false);
        } else if (i == yt7.C0) {
            if (g34Var != null) {
                g34Var.F(false);
            }
        } else {
            int i5 = yt7.D0;
            w34 w34Var = this.T;
            if (i == i5) {
                Long l = (Long) objArr[0];
                long longValue2 = l.longValue();
                if (objArr.length > 1) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) objArr[1];
                } else {
                    tL_messages_stickerSet = null;
                }
                if (tL_messages_stickerSet != null) {
                    r44 r44Var = this.A0;
                    if (r44Var != null && r44Var.d == longValue2 && r44Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        r44Var.f = tL_messages_stickerSet.documents;
                        r44Var.f();
                    }
                    if (w34Var != null && w34Var.d == longValue2 && w34Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        w34Var.f = tL_messages_stickerSet.documents;
                        w34Var.f();
                    }
                }
                TLRPC.ChatFull chatFull2 = this.K1;
                if (chatFull2 != null && (stickerSet = chatFull2.stickerset) != null && stickerSet.id == longValue2) {
                    Y(false);
                }
                HashMap hashMap = this.s1;
                if (hashMap.containsKey(l) && objArr.length >= 2 && ((mkc) hashMap.get(l)) != null && tL_messages_stickerSet != null && (mkcVar = (mkc) hashMap.remove(l)) != null) {
                    mkcVar.a(tL_messages_stickerSet);
                }
                ul.r(o14Var);
                ul.f3(o14Var, 100L);
                return;
            }
            int i6 = yt7.n4;
            j34 j34Var = this.Q;
            if (i == i6) {
                e24 e24Var = this.E0;
                if (e24Var != null) {
                    int childCount2 = e24Var.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        View childAt = e24Var.getChildAt(i7);
                        if ((childAt instanceof kbb) || (childAt instanceof nab)) {
                            childAt.invalidate();
                        }
                    }
                }
                if (j34Var != null) {
                    j34Var.invalidate();
                    int childCount3 = j34Var.getChildCount();
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt2 = j34Var.getChildAt(i8);
                        if (childAt2 instanceof f44) {
                            childAt2.invalidate();
                        }
                    }
                }
                kz3 kz3Var = this.C1;
                if (kz3Var != null) {
                    kz3Var.c.invalidate();
                }
                e34 e34Var = this.q0;
                if (e34Var != null) {
                    gwb gwbVar = e34Var.e;
                    int childCount4 = gwbVar.getChildCount();
                    for (int i9 = 0; i9 < childCount4; i9++) {
                        gwbVar.getChildAt(i9).invalidate();
                    }
                }
            } else if (i == yt7.M2) {
                if (j34Var != null && this.e0) {
                    if ((this.W.c.k == 2 || j34Var.getAdapter() == w34Var) && !TextUtils.isEmpty(w34Var.w)) {
                        w34Var.E(w34Var.w, true);
                    }
                }
            } else if (i == yt7.k5) {
                if (g34Var != null) {
                    g34Var.F(false);
                }
                U();
                Y(false);
            }
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        S();
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.h) {
            canvas.save();
            if (this.n.getVisibility() != 8 && !this.v0 && this.x0) {
                canvas.drawColor(qo2.o(-1, 25));
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            float R0 = ul.R0(this.q2);
            if (R0 > 0.0f) {
                int r1 = svb.r1(R0, y(svb.zf));
                int i = this.A2;
                GradientDrawable gradientDrawable = this.z2;
                if (i != r1) {
                    gradientDrawable.setColors(new int[]{r1, svb.r1(0.66f, r1), qo2.o(r1, 0)});
                    this.A2 = r1;
                }
                gradientDrawable.setBounds(0, getMeasuredHeight() - this.q2, getMeasuredWidth(), getMeasuredHeight());
                gradientDrawable.draw(canvas);
            }
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(int i, int i2, boolean z) {
        if (i == 2 || w(i).L(0) == null) {
            return;
        }
        u24 u24Var = new u24(getContext(), i2);
        u24Var.a = !z ? 1 : 0;
        v(i).v0(u24Var);
    }

    public final void g(boolean z) {
        if (z) {
            X();
            return;
        }
        int size = this.k1.size();
        int size2 = this.l1.size();
        int i = this.d1;
        this.k1 = yw6.d0(i).j0(0, true);
        this.l1 = yw6.d0(i).j0(2, false);
        if (uic.h(i).p()) {
            this.m1 = yw6.d0(i).j0(7, false);
        } else {
            this.m1 = new ArrayList();
        }
        for (int i2 = 0; i2 < this.l1.size(); i2++) {
            TLRPC.Document document = (TLRPC.Document) this.l1.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < this.k1.size()) {
                    TLRPC.Document document2 = (TLRPC.Document) this.k1.get(i3);
                    if (document2.dc_id == document.dc_id && document2.id == document.id) {
                        this.k1.remove(i3);
                        break;
                    }
                    i3++;
                }
            }
        }
        if (qh7.s1(i).N3()) {
            int i4 = 0;
            while (i4 < this.l1.size()) {
                if (k97.X3((TLRPC.Document) this.l1.get(i4))) {
                    this.l1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.k1.size()) {
                if (k97.X3((TLRPC.Document) this.k1.get(i5))) {
                    this.k1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.k1.size() || size2 != this.l1.size()) {
            Y(false);
        }
        o44 o44Var = this.z0;
        if (o44Var != null) {
            o44Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.B1;
    }

    public ArrayList<k34> getEmojipacks() {
        ArrayList<k34> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.r1;
            if (i < arrayList2.size()) {
                k34 k34Var = (k34) arrayList2.get(i);
                boolean z = k34Var.g;
                ArrayList arrayList3 = this.q1;
                if ((!z && (k34Var.f || arrayList3.contains(Long.valueOf(k34Var.b.id)))) || (k34Var.g && !k34Var.f && !arrayList3.contains(Long.valueOf(k34Var.b.id)))) {
                    arrayList.add(k34Var);
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.d2) {
            return yx3.i;
        }
        if (this.B2 == null) {
            this.B2 = new ArrayList();
        }
        if (yx3.i.size() != this.C2) {
            this.B2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = yx3.i;
                if (i >= arrayList.size()) {
                    break;
                }
                if (!((String) arrayList.get(i)).startsWith("animated_")) {
                    this.B2.add((String) arrayList.get(i));
                }
                i++;
            }
            this.C2 = this.B2.size();
        }
        return this.B2;
    }

    public float getStickersExpandOffset() {
        j24 j24Var = this.C0;
        if (j24Var == null) {
            return 0.0f;
        }
        return j24Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        int i;
        boolean z2;
        x34 x34Var = this.u1;
        in0 in0Var = this.b;
        j34 j34Var = this.Q;
        w14 w14Var = this.W;
        if (x34Var != null && x34Var.z()) {
            ef9 L = j34Var.L(0);
            if (L == null) {
                w14Var.e(true, !z);
            } else {
                if (L.a.getTop() < j34Var.getPaddingTop()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                w14Var.e(z2, !z);
            }
            N(false, !z);
            w14Var.setTranslationY(in0Var.e * ul.M(15.0f));
        } else if (w14Var != null && j34Var != null) {
            ef9 L2 = j34Var.L(0);
            if (L2 != null) {
                i = L2.a.getTop();
            } else {
                i = -this.c1;
            }
            w14Var.setTranslationY((in0Var.e * ul.M(15.0f)) + i);
            w14Var.e(false, !z);
            i(Math.round(this.J.getTranslationY()));
        }
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.S0[1];
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        boolean z = false;
        ef9 L = this.Q.L(0);
        int M = ul.M(38.0f) + i;
        if (M > 0 && (L == null || L.a.getBottom() < M)) {
            z = true;
        }
        N(z, !this.L1);
    }

    public final void j(int i, View view) {
        j34 j34Var;
        ef9 L;
        int i2;
        b34 b34Var = this.J;
        int[] iArr = this.R0;
        if (view == null) {
            iArr[1] = 0;
            b34Var.setTranslationY(0.0f);
        } else if (view.getVisibility() == 0 && !this.g0) {
            x34 x34Var = this.u1;
            if (x34Var == null || !x34Var.z()) {
                if (i > 0 && (j34Var = this.Q) != null && j34Var.getVisibility() == 0 && (L = j34Var.L(0)) != null) {
                    int top = L.a.getTop();
                    if (this.e0) {
                        i2 = this.c1;
                    } else {
                        i2 = 0;
                    }
                    if (top + i2 >= j34Var.getPaddingTop()) {
                        return;
                    }
                }
                int i3 = iArr[1] - i;
                iArr[1] = i3;
                if (i3 > 0) {
                    iArr[1] = 0;
                } else if (i3 < (-ul.M(108.0f))) {
                    iArr[1] = -ul.M(108.0f);
                }
                b34Var.setTranslationY(Math.max(-ul.M(36.0f), iArr[1]));
            }
        }
    }

    public final void k(boolean z) {
        c44 c44Var;
        int M0;
        z14 z14Var = this.i0;
        if (z14Var != null && (z14Var.getAdapter() instanceof b44)) {
            b44 b44Var = (b44) z14Var.getAdapter();
            if (!b44Var.s && b44Var.h == 0 && !b44Var.y.isEmpty() && (M0 = (c44Var = this.j0).M0()) != -1 && M0 > c44Var.A() - 5) {
                String str = b44Var.x;
                String str2 = b44Var.r;
                boolean z2 = b44Var.w;
                b44Var.F(str, str2, true, z2, z2);
            }
        }
        x34 x34Var = this.u1;
        b24 b24Var = this.p0;
        if (x34Var != null && x34Var.z()) {
            boolean z3 = false;
            ef9 L = z14Var.L(0);
            if (L == null) {
                b24Var.e(true, !z);
                return;
            }
            if (L.a.getTop() < z14Var.getPaddingTop()) {
                z3 = true;
            }
            b24Var.e(z3, !z);
        } else if (b24Var != null && z14Var != null) {
            b24Var.e(true, !z);
        }
    }

    public final void l() {
        int K0;
        j24 j24Var = this.C0;
        if (j24Var != null && (K0 = this.F0.K0()) != -1) {
            int i = this.H1;
            if (i <= 0 && (i = this.G1) <= 0) {
                i = this.F1;
            }
            j24Var.k(this.z0.F(K0), i);
        }
    }

    public final void m(int i) {
        int K0;
        int i2;
        int K02;
        if (i == 0) {
            if (!this.K0 && (K02 = this.F0.K0()) != -1 && this.E0 != null) {
                int i3 = this.H1;
                if (i3 <= 0 && (i3 = this.G1) <= 0) {
                    i3 = this.F1;
                }
                this.C0.k(this.z0.F(K02), i3);
            }
        } else if (i == 2) {
            ie9 adapter = this.i0.getAdapter();
            b44 b44Var = this.o0;
            if (adapter == b44Var && b44Var.J >= 0 && this.t0 >= 0 && this.s0 >= 0 && (K0 = this.j0.K0()) != -1) {
                if (K0 >= b44Var.J) {
                    i2 = this.t0;
                } else {
                    i2 = this.s0;
                }
                this.q0.k(i2, 0);
            }
        }
    }

    public final void n(boolean z) {
        int i;
        x34 x34Var = this.u1;
        in0 in0Var = this.a;
        e24 e24Var = this.E0;
        boolean z2 = false;
        i24 i24Var = this.H0;
        if (x34Var != null && x34Var.z()) {
            ef9 L = e24Var.L(0);
            if (L == null) {
                i24Var.e(true, !z);
            } else {
                if (L.a.getTop() < e24Var.getPaddingTop()) {
                    z2 = true;
                }
                i24Var.e(z2, !z);
            }
            i24Var.setTranslationY(in0Var.e * ul.M(15.0f));
        } else if (i24Var != null && e24Var != null) {
            ef9 L2 = e24Var.L(0);
            if (L2 != null) {
                i = L2.a.getTop();
            } else {
                i = -this.c1;
            }
            i24Var.setTranslationY((in0Var.e * ul.M(15.0f)) + i);
            i24Var.e(false, !z);
        }
    }

    public final void o(int i, int i2) {
        ef9 L;
        if (i == 1) {
            j(i2, this.Q);
            return;
        }
        x34 x34Var = this.u1;
        if ((x34Var == null || !x34Var.z()) && !this.K0) {
            ce9 w = w(i);
            if (i2 > 0 && w != null && w.getVisibility() == 0 && (L = w.L(0)) != null && L.a.getTop() + this.c1 >= w.getPaddingTop()) {
                return;
            }
            int[] iArr = this.R0;
            int i3 = iArr[i] - i2;
            iArr[i] = i3;
            if (i3 > 0) {
                iArr[i] = 0;
            } else if (i3 < (-ul.M(288.0f))) {
                iArr[i] = -ul.M(288.0f);
            }
            if (i == 0) {
                Z();
            } else {
                x(i).setTranslationY(Math.max(-ul.M(48.0f), iArr[i]));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zfa zfaVar = this.M2;
        if (zfaVar != null) {
            zfaVar.a();
            this.M2 = null;
        }
        zfa zfaVar2 = (zfa) new sv0(yt7.f(this.d1), this).b;
        zfaVar2.e(yt7.n4);
        zfaVar2.b(yt7.M2);
        zfaVar2.b(yt7.t3);
        this.M2 = zfaVar2;
        if (this.z0 != null) {
            zfaVar2.b(yt7.z0);
            zfaVar2.b(yt7.Z0);
            zfaVar2.b(yt7.B0);
            zfaVar2.b(yt7.D0);
            zfaVar2.b(yt7.k5);
            ul.e3(new o14(this, (byte) 0));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kz3 kz3Var = this.C1;
        if (kz3Var != null && kz3Var.isShowing()) {
            kz3Var.dismiss();
        }
        ty2 e = ty2.e();
        if (e.l == this.h2) {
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
        if (this.P1 != i5) {
            this.P1 = i5;
            C();
        }
        super.onLayout(z, i, i2, i3, i4);
        S();
        Z();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.L1 = true;
        boolean z = ul.E;
        View view = this.w;
        boolean z2 = this.e0;
        if (!z && !this.O1) {
            if (this.M1 != 0) {
                if (!this.L2) {
                    setOutlineProvider(null);
                    setClipToOutline(false);
                    setElevation(0.0f);
                }
                if (this.v0) {
                    int i3 = svb.zf;
                    setBackgroundColor(y(i3));
                    if (z2) {
                        view.setBackgroundColor(y(i3));
                    }
                }
                this.M1 = 0;
            }
        } else if (this.M1 != 1) {
            if (!this.L2) {
                setOutlineProvider(this.N1);
                setClipToOutline(true);
                setElevation(ul.M(2.0f));
            }
            setBackgroundResource(2131232762);
            Drawable background = getBackground();
            int i4 = svb.zf;
            background.setColorFilter(new PorterDuffColorFilter(y(i4), PorterDuff.Mode.MULTIPLY));
            if (z2 && this.v0) {
                view.setBackgroundColor(y(i4));
            }
            this.M1 = 1;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
        this.L1 = false;
        setTranslationY(getTranslationY());
    }

    public final void p() {
        HashMap hashMap = yx3.a;
        qh7.d1().edit().putBoolean("filled_default", true).commit();
        yx3.h.clear();
        yx3.i.clear();
        yx3.r();
        this.S.F(false);
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 4;
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            i24 i24Var = this.H0;
            i24Var.setAlpha(f3);
            if (f3 > 0.0f) {
                i4 = 0;
            } else {
                i4 = 4;
            }
            i24Var.setVisibility(i4);
            float f4 = 1.0f - f3;
            fs4 fs4Var = this.I0;
            fs4Var.setAlpha(f4);
            fs4Var.setTranslationY((-ul.M(15.0f)) * f3);
            int i7 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
            if (i7 > 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            fs4Var.setVisibility(i5);
            ku kuVar = this.N;
            kuVar.setAlpha(f4);
            kuVar.setTranslationY(ul.M(30.0f) * f3);
            if (i7 > 0) {
                i6 = 0;
            }
            kuVar.setVisibility(i6);
            S();
            this.y0.invalidate();
        } else if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            w14 w14Var = this.W;
            w14Var.setAlpha(f5);
            if (f5 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            w14Var.setVisibility(i2);
            float f6 = 1.0f - f5;
            fs4 fs4Var2 = this.V;
            fs4Var2.setAlpha(f6);
            fs4Var2.setTranslationY((-ul.M(15.0f)) * f5);
            int i8 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i3 = 0;
            } else {
                i3 = 4;
            }
            fs4Var2.setVisibility(i3);
            ku kuVar2 = this.L;
            kuVar2.setAlpha(f6);
            kuVar2.setTranslationY(ul.M(30.0f) * f5);
            if (i8 > 0) {
                i6 = 0;
            }
            kuVar2.setVisibility(i6);
            S();
            this.K.invalidate();
        }
    }

    public final void r(long j, boolean z) {
        k44 k44Var;
        l96 l96Var;
        View view;
        ce9 ce9Var;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet p0;
        o44 o44Var;
        int E;
        AnimatorSet animatorSet = this.N0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.N0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (p0 = yw6.d0(this.d1).p0(j)) != null && (E = (o44Var = this.z0).E(p0)) >= 0 && E < o44Var.b()) {
            F(E, ul.M(48.0f));
        }
        int i4 = 0;
        b44 b44Var = this.k0;
        if (b44Var != null) {
            b44Var.L = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            ce9 ce9Var2 = this.E0;
            ce9 ce9Var3 = this.i0;
            b24 b24Var = this.p0;
            ce9 ce9Var4 = this.Q;
            if (i5 == 0) {
                k44Var = this.W;
                l96Var = this.R;
                view = this.J;
                ce9Var = ce9Var4;
            } else if (i5 == 1) {
                l96Var = this.j0;
                view = this.q0;
                ce9Var = ce9Var3;
                k44Var = b24Var;
            } else {
                k44Var = this.H0;
                l96Var = this.F0;
                view = this.C0;
                ce9Var = ce9Var2;
            }
            if (k44Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                j44 j44Var = k44Var.r;
                int i7 = i3;
                k44Var.d.setText("");
                if (j44Var != null) {
                    j44Var.P1(null);
                    j44Var.N1();
                }
                int i8 = this.c1;
                if (i5 == currentItem && z) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.N0 = animatorSet2;
                    Property property = View.TRANSLATION_Y;
                    if (view != null && i5 != 1) {
                        float[] fArr = new float[1];
                        fArr[i6] = 0.0f;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                        float[] fArr2 = new float[1];
                        fArr2[i6] = ul.M(36.0f);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ce9Var, property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = ul.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(k44Var, property, fArr3);
                        Animator[] animatorArr = new Animator[3];
                        animatorArr[i6] = ofFloat;
                        animatorArr[1] = ofFloat2;
                        animatorArr[i7] = ofFloat3;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr4 = new float[1];
                        fArr4[i6] = ul.M(36.0f) - i8;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ce9Var, property, fArr4);
                        Animator[] animatorArr2 = new Animator[1];
                        animatorArr2[i6] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.N0.setDuration(200L);
                    this.N0.setInterpolator(n63.h);
                    this.N0.addListener(new k8(this, l96Var, ce9Var, (byte) 6));
                    this.N0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (k44Var != b24Var) {
                        k44Var.setTranslationY(ul.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (ce9Var == ce9Var2) {
                        i2 = i6;
                        ce9Var.setPadding(i2, ul.M(36.0f), i2, ul.M(44.0f) + this.q2);
                    } else {
                        i2 = i6;
                        if (ce9Var == ce9Var3) {
                            ce9Var.setPadding(i2, ul.M(40.0f), i2, ul.M(44.0f) + this.q2);
                        } else {
                            if (ce9Var == ce9Var4) {
                                ce9Var.setPadding(ul.M(5.0f), ul.M(36.0f), ul.M(5.0f), ul.M(44.0f) + this.q2);
                            }
                            i2 = 0;
                        }
                    }
                    l96Var.g1(i2, i2);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        int i9 = i4;
        if (!z) {
            this.u1.j(i9);
        }
    }

    @Override
    public final void requestLayout() {
        if (this.L1) {
            return;
        }
        super.requestLayout();
    }

    public final void s(boolean z) {
        r(-1L, z);
    }

    public void setBlurredBackgroundDrawableFactory(nm0 nm0Var) {
        nvb nvbVar = this.a2;
        View view = this.y;
        if (view != null) {
            lm0 c = nm0Var.c(view, null, false);
            c.q(c2e.e(nvbVar));
            c.s(ul.M(18.0f));
            c.r(ul.M(6.0f));
            view.setBackground(c);
        }
        View view2 = this.F;
        if (view2 != null) {
            lm0 c2 = nm0Var.c(view2, null, false);
            c2.q(c2e.e(nvbVar));
            c2.s(ul.M(18.0f));
            c2.r(ul.M(6.0f));
            view2.setBackground(c2);
        }
        View view3 = this.x;
        if (view3 != null) {
            lm0 c3 = nm0Var.c(view3, null, false);
            c3.q(c2e.e(nvbVar));
            c3.s(ul.M(18.0f));
            c3.r(ul.M(6.0f));
            view3.setBackground(c3);
        }
        View view4 = this.E;
        if (view4 != null) {
            lm0 c4 = nm0Var.c(view4, null, false);
            c4.q(c2e.e(nvbVar));
            c4.s(ul.M(18.0f));
            c4.r(ul.M(6.0f));
            view4.setBackground(c4);
        }
    }

    public void setBottomInset(int i) {
        if (this.q2 != i) {
            this.q2 = i;
            f(i, this.L);
            f(i, this.N);
            f(ul.M(44.0f) + i, this.Q);
            f(ul.M(44.0f) + i, this.E0);
            f(ul.M(44.0f) + i, this.i0);
            FrameLayout frameLayout = this.s;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-i);
            }
            S();
            invalidate();
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.K1 = chatFull;
        Y(false);
    }

    public void setDelegate(x34 x34Var) {
        this.u1 = x34Var;
    }

    public void setDragListener(d34 d34Var) {
        this.P0 = d34Var;
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        i24 i24Var = this.H0;
        if (i24Var != null) {
            i24Var.d.setEnabled(z);
        }
        b24 b24Var = this.p0;
        if (b24Var != null) {
            b24Var.d.setEnabled(z);
        }
        w14 w14Var = this.W;
        if (w14Var != null) {
            w14Var.d.setEnabled(z);
        }
    }

    public void setForseMultiwindowLayout(boolean z) {
        this.O1 = z;
    }

    public void setShouldDrawBackground(boolean z) {
        if (this.v0 != z) {
            this.v0 = z;
            updateColors();
        }
    }

    public void setShowing(boolean z) {
        this.Q0 = z;
        Z();
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        Z();
        S();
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
                yx3.s();
                this.S.F(false);
                zfa zfaVar = this.N2;
                int i2 = this.d1;
                if (zfaVar == null) {
                    zfaVar = (zfa) new sv0(yt7.f(i2), this).b;
                    zfaVar.b(yt7.z0);
                    this.N2 = zfaVar;
                }
                if (this.z0 != null) {
                    if (!this.O2) {
                        this.O2 = true;
                        zfaVar.b(yt7.Z0);
                    }
                    Y(false);
                    C();
                }
                g(true);
                g(false);
                yw6.d0(i2).Y0(true, true, false, 0);
                yw6.d0(i2).Y0(false, true, false, 0);
                yw6.d0(i2).Y0(false, true, false, 2);
            }
            p24 p24Var = this.U0;
            if (p24Var != null) {
                p24Var.a();
            }
        }
    }

    public final void t(boolean z) {
        o44 o44Var;
        boolean z2 = this.T2;
        this.T2 = z;
        if (z2 && !z) {
            int i = this.B1;
            if (i == 0) {
                g34 g34Var = this.S;
                if (g34Var != null) {
                    g34Var.F(false);
                }
            } else if (i == 1) {
                b44 b44Var = this.o0;
                if (b44Var != null) {
                    b44Var.f();
                }
            } else if (i == 2 && (o44Var = this.z0) != null) {
                o44Var.f();
            }
        }
    }

    public final int u(float f) {
        return qo2.o(svb.w0(svb.Ll, this.a2), (int) (f * 255.0f));
    }

    @Override
    public final void updateColors() {
        try {
            T();
            n35 n35Var = this.m2;
            if (n35Var != null) {
                n35Var.a(y(svb.d6));
            }
            k18 k18Var = this.x;
            if (k18Var != null) {
                k18Var.setIndicatorColor(qo2.o(y(svb.Gf), 20));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final ba5 v(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.j0;
                }
                eg6.i(to9.k(i, "Unexpected argument: "));
                return null;
            }
            return this.R;
        }
        return this.F0;
    }

    public final ce9 w(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.i0;
                }
                eg6.i(to9.k(i, "Unexpected argument: "));
                return null;
            }
            return this.Q;
        }
        return this.E0;
    }

    public final HorizontalScrollView x(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.q0;
                }
                eg6.i(to9.k(i, "Unexpected argument: "));
                return null;
            }
            return this.J;
        }
        return this.C0;
    }

    public final int y(int i) {
        nvb nvbVar = this.a2;
        if (nvbVar != null) {
            return nvbVar.j(i);
        }
        return svb.x0(null, i, false);
    }

    public final void z() {
        i24 i24Var = this.H0;
        if (i24Var != null) {
            i24Var.a();
        }
        b24 b24Var = this.p0;
        if (b24Var != null) {
            b24Var.a();
        }
        w14 w14Var = this.W;
        if (w14Var != null) {
            w14Var.a();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void J(float f, int i) {
    }
}
