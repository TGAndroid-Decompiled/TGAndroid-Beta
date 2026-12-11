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
public class y44 extends FrameLayout implements bwb, za4, nu7, ru5 {
    public static final int U2 = 0;
    public final t44 A0;
    public final LongSparseArray A1;
    public int A2;
    public final v14 B0;
    public int B1;
    public ArrayList B2;
    public final l24 C0;
    public final mz3 C1;
    public int C2;
    public final m24 D0;
    public final int D1;
    public long D2;
    public final ImageView E;
    public final h24 E0;
    public final int[] E1;
    public final on0 E2;
    public final ImageView F;
    public final i24 F0;
    public int F1;
    public ArrayList F2;
    public AnimatorSet G;
    public w44 G0;
    public int G1;
    public Drawable G2;
    public AnimatorSet H;
    public final k24 H0;
    public int H1;
    public int H2;
    public float I;
    public final js4 I0;
    public int I1;
    public int I2;
    public final d34 J;
    public boolean J0;
    public int J1;
    public int J2;
    public final y24 K;
    public boolean K0;
    public TLRPC.ChatFull K1;
    public int K2;
    public final f6a L;
    public boolean L0;
    public boolean L1;
    public boolean L2;
    public final hs4 M;
    public final s34 M0;
    public int M1;
    public k7d M2;
    public final f6a N;
    public AnimatorSet N0;
    public final qu9 N1;
    public k7d N2;
    public final hs4 O;
    public final zb O0;
    public boolean O1;
    public boolean O2;
    public final View P;
    public f34 P0;
    public int P1;
    public AnimatorSet P2;
    public final l34 Q;
    public boolean Q0;
    public boolean Q1;
    public x14 Q2;
    public final z24 R;
    public final int[] R0;
    public boolean R1;
    public final r14 R2;
    public final i34 S;
    public final ObjectAnimator[] S0;
    public h44 S1;
    public boolean S2;
    public final y34 T;
    public boolean T0;
    public float T1;
    public boolean T2;
    public w44 U;
    public r24 U0;
    public float U1;
    public final js4 V;
    public boolean V0;
    public float V1;
    public final z14 W;
    public boolean W0;
    public float W1;
    public String[] X0;
    public float X1;
    public final Drawable[] Y0;
    public boolean Y1;
    public final Drawable[] Z0;
    public final e Z1;
    public final on0 a;
    public AnimatorSet a0;
    public final Drawable[] a1;
    public final ewb a2;
    public final on0 b;
    public final n17 b0;
    public final String[] b1;
    public final xvb b2;
    public int c;
    public final n17 c0;
    public final int c1;
    public final xvb c2;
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
    public final ow3 g2;
    public final n24 h;
    public final b24 h0;
    public boolean h1;
    public final u24 h2;
    public final c24 i0;
    public TLRPC.TL_messages_stickerSet i1;
    public boolean i2;
    public final e44 j0;
    public ArrayList j1;
    public final boolean j2;
    public final d44 k0;
    public ArrayList k1;
    public final ct3 k2;
    public final g44 l0;
    public ArrayList l1;
    public final ic0 l2;
    public final HashMap m0;
    public ArrayList m1;
    public final s45 m2;
    public final FrameLayout n;
    public final v14 n0;
    public final ArrayList n1;
    public final y35 n2;
    public final d44 o0;
    public final ArrayList o1;
    public boolean o2;
    public final e24 p0;
    public final ArrayList p1;
    public boolean p2;
    public final g34 q0;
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
    public z34 u1;
    public int u2;
    public boolean v0;
    public long v1;
    public long v2;
    public final View w;
    public boolean w0;
    public boolean w1;
    public boolean w2;
    public final e28 x;
    public boolean x0;
    public boolean x1;
    public boolean x2;
    public final o24 y;
    public final f24 y0;
    public final TLRPC.StickerSetCovered[] y1;
    public final Rect y2;
    public final q44 z0;
    public final LongSparseArray z1;
    public final GradientDrawable z2;

    public y44(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z5, final ewb ewbVar, boolean z6, boolean z7) {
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
        r14 r14Var;
        boolean z8;
        int i;
        y24 y24Var;
        boolean z9;
        Context context2;
        final ewb ewbVar2;
        s45 s45Var;
        ArrayList arrayList;
        y35 y35Var;
        i34 i34Var;
        int i2;
        boolean z10;
        i34 i34Var2;
        boolean z11;
        boolean z12;
        tm0 tm0Var;
        r63 r63Var = r63.h;
        this.a = new on0(0, this, r63Var, 320L, false);
        this.b = new on0(1, this, r63Var, 320L, false);
        this.c = 2;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        this.e = new ArrayList();
        this.d0 = true;
        this.l0 = new g44(this);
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
        int i3 = djc.t0;
        this.d1 = i3;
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
        this.g2 = new ow3(this, (byte) 2);
        this.h2 = new u24(this);
        this.i2 = true;
        y35 y35Var2 = new y35();
        this.n2 = y35Var2;
        this.r2 = -1.0f;
        this.t2 = -1;
        this.u2 = -1;
        this.v2 = -1L;
        this.w2 = false;
        this.x2 = true;
        this.y2 = new Rect();
        this.z2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.E2 = new on0(0, new s14(this, (byte) 3), r63Var, 380L, true);
        this.R2 = new r14(this, (byte) 1);
        this.S2 = false;
        this.v0 = z5;
        this.Z1 = eVar;
        this.d2 = z;
        this.a2 = ewbVar;
        this.j2 = z7;
        s45 s45Var2 = new s45();
        this.m2 = s45Var2;
        s45Var2.a(y(jwb.d6));
        if (z6) {
            t(true);
        }
        vo2.o(y(jwb.Ll), 30);
        int M = am.M(50.0f);
        this.c1 = M;
        this.e0 = z4;
        if (z7) {
            y = u(0.4f);
            y2 = u(0.8f);
        } else {
            y = y(jwb.Jf);
            y2 = y(jwb.Gf);
        }
        xvb V = jwb.V(context, 2131232770, y, y2);
        if (z7) {
            y3 = u(0.4f);
            y4 = u(0.8f);
        } else {
            y3 = y(jwb.Jf);
            y4 = y(jwb.Gf);
        }
        xvb V2 = jwb.V(context, 2131232767, y3, y4);
        if (z7) {
            y5 = u(0.4f);
            y6 = u(0.8f);
        } else {
            y5 = y(jwb.Jf);
            y6 = y(jwb.Gf);
        }
        this.Y0 = new Drawable[]{V, V2, jwb.V(context, 2131232771, y5, y6)};
        if (z7) {
            y7 = u(0.4f);
            y8 = u(0.8f);
        } else {
            y7 = y(jwb.Ef);
            y8 = y(jwb.Gf);
        }
        xvb V3 = jwb.V(context, 2131232135, y7, y8);
        if (z7) {
            y9 = u(0.4f);
            y10 = u(0.8f);
        } else {
            y9 = y(jwb.Ef);
            y10 = y(jwb.Gf);
        }
        xvb V4 = jwb.V(context, 2131231069, y9, y10);
        if (z7) {
            y11 = u(0.4f);
            y12 = u(0.8f);
        } else {
            y11 = y(jwb.Ef);
            y12 = y(jwb.Gf);
        }
        xvb V5 = jwb.V(context, 2131231072, y11, y12);
        if (z7) {
            y13 = u(0.4f);
            y14 = u(0.8f);
        } else {
            y13 = y(jwb.Ef);
            y14 = y(jwb.Gf);
        }
        xvb V6 = jwb.V(context, 2131231070, y13, y14);
        this.b2 = V6;
        int i4 = jwb.If;
        xvb V7 = jwb.V(context, 2131231071, y(i4), y(i4));
        this.c2 = V7;
        this.Z0 = new Drawable[]{V3, V4, V5, new LayerDrawable(new Drawable[]{V6, V7})};
        if (z7) {
            y15 = u(0.4f);
            y16 = u(0.8f);
        } else {
            y15 = y(jwb.Ef);
            y16 = y(jwb.Gf);
        }
        xvb V8 = jwb.V(context, 2131232135, y15, y16);
        if (z7) {
            y17 = u(0.4f);
            y18 = u(0.8f);
        } else {
            y17 = y(jwb.Ef);
            y18 = y(jwb.Gf);
        }
        this.a1 = new Drawable[]{V8, jwb.V(context, 2131232797, y17, y18)};
        this.b1 = new String[]{jh6.M0(2131751154, null), jh6.M0(2131751153, null), jh6.M0(2131751152, null), jh6.M0(2131751151, null), jh6.M0(2131751150, null), jh6.M0(2131751149, null), jh6.M0(2131751148, null), jh6.M0(2131751147, null)};
        this.K1 = chatFull;
        Paint paint = new Paint(1);
        this.t1 = paint;
        paint.setColor(y(jwb.Sf));
        rj rjVar = gqc.a;
        this.N1 = new qu9(am.M(6.0f));
        y24 y24Var2 = new y24(this, context);
        this.K = y24Var2;
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.b = y24Var2;
        arrayList2.add(obj);
        if (z) {
            rx6.d0(i3).D(5);
            rx6.d0(i3).y();
            this.f2 = new PorterDuffColorFilter(y(jwb.Di), PorterDuff.Mode.SRC_IN);
        }
        l34 l34Var = new l34(this, context);
        this.Q = l34Var;
        y35Var2.b(l34Var);
        he3 he3Var = new he3();
        he3Var.c = (short) 220;
        he3Var.e = (short) 220;
        he3Var.f = (short) 160;
        he3Var.g = (short) 160;
        he3Var.i = r63.g;
        l34Var.setItemAnimator(he3Var);
        l34Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final y44 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b = r3;
                y44 y44Var = this.b;
                switch (b) {
                    case 0:
                        vy2 e = vy2.e();
                        l34 l34Var2 = y44Var.Q;
                        y44Var.getMeasuredHeight();
                        return e.i(motionEvent, l34Var2, null, y44Var.h2, ewbVar);
                    case 1:
                        return vy2.e().i(motionEvent, y44Var.i0, y44Var.n0, y44Var.h2, ewbVar);
                    default:
                        vy2 e2 = vy2.e();
                        h24 h24Var = y44Var.E0;
                        y44Var.getMeasuredHeight();
                        return e2.i(motionEvent, h24Var, y44Var.B0, y44Var.h2, ewbVar);
                }
            }
        });
        l34Var.setOnItemLongClickListener(new s14(this, (byte) 1));
        l34Var.setInstantClick(true);
        z24 z24Var = new z24(this);
        this.R = z24Var;
        l34Var.setLayoutManager(z24Var);
        l34Var.setTopGlowOffset(am.M(38.0f));
        l34Var.setBottomGlowOffset(am.M(36.0f));
        l34Var.setPadding(am.M(5.0f), am.M(36.0f), am.M(5.0f), am.M(44.0f));
        int i5 = jwb.zf;
        hxb.l(l34Var, 21, i5, ewbVar);
        l34Var.setItemSelectorColorProvider(new fu3((byte) 8));
        l34Var.setClipToPadding(false);
        z24Var.O = new a34(this);
        i34 i34Var3 = new i34(this);
        this.S = i34Var3;
        l34Var.setAdapter(i34Var3);
        l34Var.i(new js(this, (byte) 5));
        this.T = new y34(this, context);
        y24Var2.addView(l34Var, b1f.c(-1.0f, -1));
        n17 n17Var = new n17(l34Var, z24Var);
        this.c0 = n17Var;
        n17Var.i = new b34(this);
        l34Var.setOnScrollListener(new c34(this));
        if (eVar != null) {
            r14Var = new r14(this, (byte) 2);
            i = -1;
            y24Var = y24Var2;
            z9 = z7;
            context2 = context;
            ewbVar2 = ewbVar;
            s45Var = s45Var2;
            arrayList = arrayList2;
            y35Var = y35Var2;
            i34Var = i34Var3;
            i2 = i4;
            z8 = z;
        } else {
            r14Var = null;
            z8 = z;
            i = -1;
            y24Var = y24Var2;
            z9 = z7;
            context2 = context;
            ewbVar2 = ewbVar;
            s45Var = s45Var2;
            arrayList = arrayList2;
            y35Var = y35Var2;
            i34Var = i34Var3;
            i2 = i4;
        }
        d34 d34Var = new d34(this, context2, ewbVar2, z8, r14Var, z9);
        this.J = d34Var;
        if (z4) {
            z14 z14Var = new z14(this, context2);
            this.W = z14Var;
            y24Var.addView(z14Var, new FrameLayout.LayoutParams(i, am.h1() + M));
            z14Var.d.setOnFocusChangeListener(new a24(this));
            js4 js4Var = new js4(context2, ewbVar2);
            this.V = js4Var;
            js4Var.setVisibility(8);
            js4Var.setOnBackClickListener(new View.OnClickListener(this) {
                public final y44 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    m44 m44Var;
                    byte b = r2;
                    y44 y44Var = this.b;
                    switch (b) {
                        case 0:
                            y34 y34Var = y44Var.T;
                            t34 t34Var = y34Var.c;
                            int childCount = t34Var.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                ((is4) t34Var.getChildAt(i6)).a(false, true);
                            }
                            y34Var.d = 0L;
                            y34Var.G.b.a(false, true);
                            y34Var.f();
                            return;
                        case 1:
                            t44 t44Var = y44Var.A0;
                            t34 t34Var2 = t44Var.c;
                            int childCount2 = t34Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((is4) t34Var2.getChildAt(i7)).a(false, true);
                            }
                            t44Var.d = 0L;
                            t44Var.R.a.a(false, true);
                            t44Var.f();
                            return;
                        case 2:
                            z34 z34Var = y44Var.u1;
                            if (z34Var != null) {
                                z34Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = y44Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                m44Var = y44Var.W;
                            } else if (currentItem == 1) {
                                m44Var = y44Var.p0;
                            } else {
                                m44Var = y44Var.H0;
                            }
                            if (m44Var != null) {
                                k44 k44Var = m44Var.d;
                                k44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                k44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                k44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            y24Var.addView(js4Var, new FrameLayout.LayoutParams(i, M));
        }
        if (Color.alpha(y(i5)) >= 255) {
            hxb.h(i5, ewbVar2, d34Var);
        }
        i34Var.G(true);
        d34Var.p(getEmojipacks());
        y24Var.addView(d34Var, b1f.c(36.0f, i));
        View view = new View(context2);
        this.P = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i6 = jwb.Cf;
        hxb.h(i6, ewbVar2, view);
        i34 i34Var4 = i34Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, am.h1(), 51);
        layoutParams.topMargin = am.M(36.0f);
        y24Var.addView(view, layoutParams);
        hs4 hs4Var = new hs4(context2, ewbVar2);
        this.M = hs4Var;
        f6a f6aVar = new f6a(context2, ewbVar2, (byte) 16);
        this.L = f6aVar;
        f6aVar.setVisibility(8);
        f6aVar.addView(hs4Var, b1f.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        y24Var.addView(f6aVar, b1f.e(i, -2, 80));
        if (z2) {
            k2a k2aVar = k2a.b;
            if (z3) {
                b24 b24Var = new b24(this, context2);
                this.h0 = b24Var;
                ?? obj2 = new Object();
                obj2.a = (byte) 1;
                obj2.b = b24Var;
                arrayList.add(obj2);
                c24 c24Var = new c24(this, context2);
                this.i0 = c24Var;
                y35Var.b(c24Var);
                c24Var.setClipToPadding(false);
                e44 e44Var = new e44(this);
                this.j0 = e44Var;
                c24Var.setLayoutManager(e44Var);
                c24Var.i(new d24(this));
                c24Var.setPadding(0, M, 0, am.M(44.0f) + this.q2);
                ((iua) c24Var.getItemAnimator()).m = false;
                d44 d44Var = new d44(this, context2, true, Integer.MAX_VALUE);
                this.o0 = d44Var;
                c24Var.setAdapter(d44Var);
                this.k0 = new d44(this, context2, false, 0);
                c24Var.setOnScrollListener(new x44(this, 2));
                c24Var.setOnTouchListener(new View.OnTouchListener(this) {
                    public final y44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b = r3;
                        y44 y44Var = this.b;
                        switch (b) {
                            case 0:
                                vy2 e = vy2.e();
                                l34 l34Var2 = y44Var.Q;
                                y44Var.getMeasuredHeight();
                                return e.i(motionEvent, l34Var2, null, y44Var.h2, ewbVar2);
                            case 1:
                                return vy2.e().i(motionEvent, y44Var.i0, y44Var.n0, y44Var.h2, ewbVar2);
                            default:
                                vy2 e2 = vy2.e();
                                h24 h24Var = y44Var.E0;
                                y44Var.getMeasuredHeight();
                                return e2.i(motionEvent, h24Var, y44Var.B0, y44Var.h2, ewbVar2);
                        }
                    }
                });
                ?? r6 = new me9(this) {
                    public final y44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void d(int i7, View view2) {
                        int i8;
                        String str;
                        byte b = r2;
                        y44 y44Var = this.b;
                        switch (b) {
                            case 0:
                                c24 c24Var2 = y44Var.i0;
                                d44 d44Var2 = y44Var.k0;
                                d44 d44Var3 = y44Var.o0;
                                if (y44Var.u1 != null) {
                                    d44Var3.getClass();
                                    ArrayList arrayList3 = d44Var3.y;
                                    if (c24Var2.getAdapter() == d44Var3) {
                                        if (i7 >= 0) {
                                            int i9 = d44Var3.I;
                                            if (i7 < i9) {
                                                y44Var.u1.u(view2, y44Var.j1.get(i7), null, "gif", true, 0, 0);
                                                return;
                                            }
                                            if (i9 > 0) {
                                                i8 = (i7 - i9) - 1;
                                            } else {
                                                i8 = i7;
                                            }
                                            if (i8 >= 0 && i8 < arrayList3.size()) {
                                                y44Var.u1.u(view2, arrayList3.get(i8), null, d44Var3.n, true, 0, 0);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (c24Var2.getAdapter() == d44Var2 && i7 >= 0 && i7 < d44Var2.y.size()) {
                                        y44Var.u1.u(view2, d44Var2.y.get(i7), d44Var2.x, d44Var2.n, true, 0, 0);
                                        y44Var.X();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                df9 adapter = y44Var.E0.getAdapter();
                                t44 t44Var = y44Var.A0;
                                if (adapter == t44Var) {
                                    str = t44Var.O;
                                } else {
                                    str = null;
                                }
                                String str2 = str;
                                if (view2 instanceof ebb) {
                                    ebb ebbVar = (ebb) view2;
                                    if (ebbVar.getSticker() != null && ca7.X3(ebbVar.getSticker()) && !djc.h(k5.a(y44Var.d1).a).p()) {
                                        vy2.e().n(ebbVar);
                                        return;
                                    }
                                    vy2.e().k();
                                    if (!ebbVar.r) {
                                        ebbVar.r = true;
                                        ebbVar.n = 0.5f;
                                        ebbVar.y = 0L;
                                        dbb dbbVar = ebbVar.a;
                                        dbbVar.setAlpha(0.5f * ebbVar.I);
                                        dbbVar.invalidate();
                                        ebbVar.s = System.currentTimeMillis();
                                        ebbVar.invalidate();
                                        y44Var.u1.x(ebbVar, ebbVar.getSticker(), str2, ebbVar.getParentObject(), ebbVar.getSendAnimationData(), true, 0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                };
                this.n0 = r6;
                c24Var.setOnItemClickListener((me9) r6);
                b24Var.addView(c24Var, b1f.c(-1.0f, -1));
                e24 e24Var = new e24(this, context2);
                this.p0 = e24Var;
                b24Var.addView(e24Var, new FrameLayout.LayoutParams(-1, am.h1() + M));
                g34 g34Var = new g34(this, context2, ewbVar2);
                this.q0 = g34Var;
                g34Var.setType(k2aVar);
                g34Var.setUnderlineHeight(am.h1());
                g34Var.setIndicatorColor(y(i2));
                g34Var.setUnderlineColor(y(i6));
                hxb.h(i5, ewbVar2, g34Var);
                W();
                g34Var.setDelegate(new s14(this, (byte) 2));
                d44Var.F("", "", true, true, true);
            }
            f24 f24Var = new f24(this, context2, z5);
            this.y0 = f24Var;
            rx6.d0(i3).D(0);
            rx6.d0(i3).z();
            h24 h24Var = new h24(this, context2);
            this.E0 = h24Var;
            y35Var.b(h24Var);
            i24 i24Var = new i24(this);
            this.F0 = i24Var;
            h24Var.setLayoutManager(i24Var);
            i24Var.O = new j24(this);
            h24Var.setPadding(0, am.M(36.0f), 0, am.M(44.0f));
            h24Var.setClipToPadding(false);
            ?? obj3 = new Object();
            obj3.a = (byte) 2;
            obj3.b = f24Var;
            arrayList.add(obj3);
            this.A0 = new t44(this, context2);
            q44 q44Var = new q44(this, context2);
            this.z0 = q44Var;
            h24Var.setAdapter(q44Var);
            h24Var.setOnTouchListener(new View.OnTouchListener(this) {
                public final y44 b;

                {
                    this.b = this;
                }

                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b = r3;
                    y44 y44Var = this.b;
                    switch (b) {
                        case 0:
                            vy2 e = vy2.e();
                            l34 l34Var2 = y44Var.Q;
                            y44Var.getMeasuredHeight();
                            return e.i(motionEvent, l34Var2, null, y44Var.h2, ewbVar2);
                        case 1:
                            return vy2.e().i(motionEvent, y44Var.i0, y44Var.n0, y44Var.h2, ewbVar2);
                        default:
                            vy2 e2 = vy2.e();
                            h24 h24Var2 = y44Var.E0;
                            y44Var.getMeasuredHeight();
                            return e2.i(motionEvent, h24Var2, y44Var.B0, y44Var.h2, ewbVar2);
                    }
                }
            });
            ?? r4 = new me9(this) {
                public final y44 b;

                {
                    this.b = this;
                }

                @Override
                public final void d(int i7, View view2) {
                    int i8;
                    String str;
                    byte b = r2;
                    y44 y44Var = this.b;
                    switch (b) {
                        case 0:
                            c24 c24Var2 = y44Var.i0;
                            d44 d44Var2 = y44Var.k0;
                            d44 d44Var3 = y44Var.o0;
                            if (y44Var.u1 != null) {
                                d44Var3.getClass();
                                ArrayList arrayList3 = d44Var3.y;
                                if (c24Var2.getAdapter() == d44Var3) {
                                    if (i7 >= 0) {
                                        int i9 = d44Var3.I;
                                        if (i7 < i9) {
                                            y44Var.u1.u(view2, y44Var.j1.get(i7), null, "gif", true, 0, 0);
                                            return;
                                        }
                                        if (i9 > 0) {
                                            i8 = (i7 - i9) - 1;
                                        } else {
                                            i8 = i7;
                                        }
                                        if (i8 >= 0 && i8 < arrayList3.size()) {
                                            y44Var.u1.u(view2, arrayList3.get(i8), null, d44Var3.n, true, 0, 0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (c24Var2.getAdapter() == d44Var2 && i7 >= 0 && i7 < d44Var2.y.size()) {
                                    y44Var.u1.u(view2, d44Var2.y.get(i7), d44Var2.x, d44Var2.n, true, 0, 0);
                                    y44Var.X();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        default:
                            df9 adapter = y44Var.E0.getAdapter();
                            t44 t44Var = y44Var.A0;
                            if (adapter == t44Var) {
                                str = t44Var.O;
                            } else {
                                str = null;
                            }
                            String str2 = str;
                            if (view2 instanceof ebb) {
                                ebb ebbVar = (ebb) view2;
                                if (ebbVar.getSticker() != null && ca7.X3(ebbVar.getSticker()) && !djc.h(k5.a(y44Var.d1).a).p()) {
                                    vy2.e().n(ebbVar);
                                    return;
                                }
                                vy2.e().k();
                                if (!ebbVar.r) {
                                    ebbVar.r = true;
                                    ebbVar.n = 0.5f;
                                    ebbVar.y = 0L;
                                    dbb dbbVar = ebbVar.a;
                                    dbbVar.setAlpha(0.5f * ebbVar.I);
                                    dbbVar.invalidate();
                                    ebbVar.s = System.currentTimeMillis();
                                    ebbVar.invalidate();
                                    y44Var.u1.x(ebbVar, ebbVar.getSticker(), str2, ebbVar.getParentObject(), ebbVar.getSendAnimationData(), true, 0);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            this.B0 = r4;
            h24Var.setOnItemClickListener((me9) r4);
            hxb.l(h24Var, 21, i5, ewbVar2);
            f24Var.addView(h24Var);
            this.b0 = new n17(h24Var, i24Var);
            k24 k24Var = new k24(this, context2);
            this.H0 = k24Var;
            f24Var.addView(k24Var, new FrameLayout.LayoutParams(-1, am.h1() + M));
            js4 js4Var2 = new js4(context2, ewbVar2);
            this.I0 = js4Var2;
            js4Var2.setVisibility(8);
            js4Var2.setOnBackClickListener(new View.OnClickListener(this) {
                public final y44 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    m44 m44Var;
                    byte b = r2;
                    y44 y44Var = this.b;
                    switch (b) {
                        case 0:
                            y34 y34Var = y44Var.T;
                            t34 t34Var = y34Var.c;
                            int childCount = t34Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((is4) t34Var.getChildAt(i62)).a(false, true);
                            }
                            y34Var.d = 0L;
                            y34Var.G.b.a(false, true);
                            y34Var.f();
                            return;
                        case 1:
                            t44 t44Var = y44Var.A0;
                            t34 t34Var2 = t44Var.c;
                            int childCount2 = t34Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((is4) t34Var2.getChildAt(i7)).a(false, true);
                            }
                            t44Var.d = 0L;
                            t44Var.R.a.a(false, true);
                            t44Var.f();
                            return;
                        case 2:
                            z34 z34Var = y44Var.u1;
                            if (z34Var != null) {
                                z34Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = y44Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                m44Var = y44Var.W;
                            } else if (currentItem == 1) {
                                m44Var = y44Var.p0;
                            } else {
                                m44Var = y44Var.H0;
                            }
                            if (m44Var != null) {
                                k44 k44Var = m44Var.d;
                                k44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                k44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                k44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            f24Var.addView(js4Var2, new FrameLayout.LayoutParams(-1, M));
            z10 = z5;
            l24 l24Var = new l24(this, context2, ewbVar2, eVar, z10);
            this.C0 = l24Var;
            l24Var.setDragEnabled(true);
            l24Var.setWillNotDraw(false);
            l24Var.setType(k2aVar);
            l24Var.setUnderlineHeight(h24Var.canScrollVertically(-1) ? am.h1() : 0);
            l24Var.setIndicatorColor(y(i2));
            l24Var.setUnderlineColor(y(i6));
            if (viewGroup != null && z10) {
                m24 m24Var = new m24(this, context2);
                this.D0 = m24Var;
                m24Var.addView(l24Var, b1f.e(-1, 36, 51));
                viewGroup.addView(m24Var, b1f.c(-2.0f, -1));
            } else {
                f24Var.addView(l24Var, b1f.e(-1, 36, 51));
            }
            Y(true);
            l24Var.setDelegate(new s14(this, (byte) 4));
            h24Var.setOnScrollListener(new x44(this, 0));
            hs4 hs4Var2 = new hs4(context2, ewbVar2);
            this.O = hs4Var2;
            f6a f6aVar2 = new f6a(context2, ewbVar2, (byte) 16);
            this.N = f6aVar2;
            f6aVar2.setVisibility(8);
            f6aVar2.addView(hs4Var2, b1f.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            f24Var.addView(f6aVar2, b1f.e(-1, -2, 80));
        } else {
            z10 = z5;
        }
        this.e.clear();
        this.e.addAll(this.d);
        n24 n24Var = new n24(this, context2);
        this.h = n24Var;
        n24Var.b(new q35(y35Var, n24Var));
        n24Var.setOverScrollMode(2);
        s34 s34Var = new s34(this);
        this.M0 = s34Var;
        n24Var.setAdapter(s34Var);
        o24 o24Var = new o24(this, context2);
        this.y = o24Var;
        o24Var.setHapticFeedbackEnabled(true);
        o24Var.setImageResource(2131232766);
        int u = z7 ? u(0.6f) : y(jwb.Jf);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        o24Var.setColorFilter(new PorterDuffColorFilter(u, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        o24Var.setScaleType(scaleType);
        o24Var.setContentDescription(jh6.M0(2131754916, null));
        o24Var.setFocusable(true);
        o24Var.setOnClickListener(new Object());
        n7f.a(o24Var);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, b1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (am.h1() / am.p) + 40.0f));
        } else {
            addView(frameLayout, b1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.s = frameLayout2;
        addView(frameLayout2, b1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n = frameLayout3;
        View view2 = new View(context2);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, am.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, b1f.e(-1, 48, 80));
            frameLayout3.addView(o24Var, b1f.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context2);
                this.E = imageView;
                imageView.setImageResource(2131232769);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? u(0.6f) : y(jwb.Jf), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(jh6.M0(2131745145, null));
                n7f.a(imageView);
                frameLayout3.addView(imageView, b1f.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final y44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view22) {
                        m44 m44Var;
                        byte b = r2;
                        y44 y44Var = this.b;
                        switch (b) {
                            case 0:
                                y34 y34Var = y44Var.T;
                                t34 t34Var = y34Var.c;
                                int childCount = t34Var.getChildCount();
                                for (int i62 = 0; i62 < childCount; i62++) {
                                    ((is4) t34Var.getChildAt(i62)).a(false, true);
                                }
                                y34Var.d = 0L;
                                y34Var.G.b.a(false, true);
                                y34Var.f();
                                return;
                            case 1:
                                t44 t44Var = y44Var.A0;
                                t34 t34Var2 = t44Var.c;
                                int childCount2 = t34Var2.getChildCount();
                                for (int i7 = 0; i7 < childCount2; i7++) {
                                    ((is4) t34Var2.getChildAt(i7)).a(false, true);
                                }
                                t44Var.d = 0L;
                                t44Var.R.a.a(false, true);
                                t44Var.f();
                                return;
                            case 2:
                                z34 z34Var = y44Var.u1;
                                if (z34Var != null) {
                                    z34Var.v();
                                    return;
                                }
                                return;
                            default:
                                int currentItem = y44Var.h.getCurrentItem();
                                if (currentItem == 0) {
                                    m44Var = y44Var.W;
                                } else if (currentItem == 1) {
                                    m44Var = y44Var.p0;
                                } else {
                                    m44Var = y44Var.H0;
                                }
                                if (m44Var != null) {
                                    k44 k44Var = m44Var.d;
                                    k44Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    k44Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    k44Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            e28 e28Var = new e28(context2, ewbVar2);
            this.x = e28Var;
            e28Var.setViewPager(n24Var);
            e28Var.setShouldExpand(false);
            e28Var.setIndicatorHeight(am.M(3.0f));
            e28Var.setIndicatorColor(vo2.o(y(jwb.Gf), 20));
            e28Var.setUnderlineHeight(0);
            e28Var.setTabPaddingLeftRight(am.M(11.0f));
            e28Var.setPadding(am.M(4.0f), am.M(11.0f), am.M(4.0f), am.M(11.0f));
            frameLayout3.addView(e28Var, b1f.e(-2, 48, 81));
            e28Var.setOnPageChangeListener(new q24(this, z10));
            ImageView imageView2 = new ImageView(context2);
            this.F = imageView2;
            imageView2.setImageResource(2131232768);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? u(0.6f) : y(jwb.Jf), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(jh6.M0(2131745492, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, b1f.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            imageView2.setOnClickListener(new View.OnClickListener(this) {
                public final y44 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view22) {
                    m44 m44Var;
                    byte b = r2;
                    y44 y44Var = this.b;
                    switch (b) {
                        case 0:
                            y34 y34Var = y44Var.T;
                            t34 t34Var = y34Var.c;
                            int childCount = t34Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((is4) t34Var.getChildAt(i62)).a(false, true);
                            }
                            y34Var.d = 0L;
                            y34Var.G.b.a(false, true);
                            y34Var.f();
                            return;
                        case 1:
                            t44 t44Var = y44Var.A0;
                            t34 t34Var2 = t44Var.c;
                            int childCount2 = t34Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((is4) t34Var2.getChildAt(i7)).a(false, true);
                            }
                            t44Var.d = 0L;
                            t44Var.R.a.a(false, true);
                            t44Var.f();
                            return;
                        case 2:
                            z34 z34Var = y44Var.u1;
                            if (z34Var != null) {
                                z34Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = y44Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                m44Var = y44Var.W;
                            } else if (currentItem == 1) {
                                m44Var = y44Var.p0;
                            } else {
                                m44Var = y44Var.H0;
                            }
                            if (m44Var != null) {
                                k44 k44Var = m44Var.d;
                                k44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                k44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                k44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            addView(frameLayout3, b1f.d(56, 48.0f, (jh6.a0 ? 3 : 5) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            pg0 h0 = jwb.h0(am.M(56.0f), y(i5), y(i5));
            n7f.a(o24Var);
            o24Var.setPadding(0, 0, am.M(2.0f), 0);
            o24Var.setBackground(h0);
            o24Var.setContentDescription(jh6.M0(2131754916, null));
            o24Var.setFocusable(true);
            frameLayout3.addView(o24Var, b1f.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(n24Var, 0, b1f.e(-1, -1, 51));
        zb zbVar = new zb(context2, (byte) 18);
        this.O0 = zbVar;
        int M2 = am.M(6.0f);
        int i7 = jwb.hg;
        ShapeDrawable b0 = jwb.b0(M2, y(i7));
        dxb M3 = hxb.M(i7);
        zbVar.setBackground(b0);
        hxb.j(zbVar, b0, M3, null, ewbVar2);
        hxb.X(zbVar, jwb.gg, ewbVar2);
        zbVar.setPadding(am.M(12.0f), am.M(7.0f), am.M(12.0f), am.M(7.0f));
        zbVar.setGravity(16);
        zbVar.setTextSize(1, 14.0f);
        zbVar.setVisibility(4);
        addView(zbVar, b1f.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.D1 = am.M(am.R1() ? 40.0f : 32.0f);
        Field field = mz3.f;
        mz3 mz3Var = new mz3(new lz3(context2, ewbVar2));
        Field field2 = mz3.f;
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
            mz3.f = field2;
        }
        if (field2 != null) {
            try {
                mz3Var.a = (ViewTreeObserver.OnScrollChangedListener) field2.get(mz3Var);
                mz3.f.set(mz3Var, mz3.g);
            } catch (Exception unused3) {
                mz3Var.a = null;
            }
        }
        this.C1 = mz3Var;
        mz3Var.c.setOnSelectionUpdateListener(new ia2(this, (byte) 24));
        this.B1 = li7.d1().getInt("selected_page", 0);
        HashMap hashMap = ay3.h;
        if (!ay3.k) {
            ay3.k = true;
            SharedPreferences d1 = li7.d1();
            try {
                hashMap.clear();
                if (d1.contains("emojis")) {
                    String string = d1.getString("emojis", "");
                    if (string != null && string.length() > 0) {
                        String[] split = string.split(",");
                        int length = split.length;
                        int i8 = 0;
                        while (i8 < length) {
                            String[] split2 = split[i8].split("=");
                            long longValue = Utilities.A(split2[0]).longValue();
                            StringBuilder sb = new StringBuilder();
                            String[] strArr = split;
                            int i9 = length;
                            int i10 = 0;
                            while (i10 < 4) {
                                int i11 = i10;
                                sb.insert(0, (char) longValue);
                                longValue >>= 16;
                                if (longValue == 0) {
                                    break;
                                }
                                i10 = i11 + 1;
                            }
                            if (sb.length() > 0) {
                                hashMap.put(sb.toString(), Utilities.z(split2[1]));
                            }
                            i8++;
                            split = strArr;
                            length = i9;
                        }
                    }
                    d1.edit().remove("emojis").commit();
                    ay3.r();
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
                    int i12 = 0;
                    while (true) {
                        String[] strArr2 = ay3.o;
                        if (i12 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i12], Integer.valueOf(strArr2.length - i12));
                        i12++;
                    }
                    d1.edit().putBoolean("filled_default", true).commit();
                    ay3.r();
                }
                ay3.s();
            } catch (Exception e) {
                lf4.g(e, true);
            }
            try {
                String string3 = d1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        ay3.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z12 = true;
                lf4.g(e2, true);
                i34Var2 = i34Var4;
                z11 = false;
            }
        }
        i34Var2 = i34Var4;
        z11 = false;
        z12 = true;
        i34Var2.F(z11);
        H(z12, z2, z3, z11);
        if (Build.VERSION.SDK_INT >= 31) {
            ct3 ct3Var = new ct3(z11);
            this.k2 = ct3Var;
            y35Var.a(ct3Var);
            v45 v45Var = new v45(null);
            v45Var.f = s45Var;
            v45Var.d = ct3Var;
            v45Var.e = -2;
            tm0Var = new tm0(v45Var, v45Var, v45Var);
            tm0Var.k = true;
            int M4 = am.M(ae6.e(262144) ? 8.0f : 48.0f);
            tm0Var.d = M4;
            tm0Var.e = M4;
            tm0Var.j = y35Var;
        } else {
            s45 s45Var3 = s45Var;
            tm0Var = new tm0(s45Var3, s45Var3, s45Var3);
            tm0Var.j = y35Var;
            this.k2 = null;
        }
        this.l2 = new ic0(this, (byte) 5);
        setBlurredBackgroundDrawableFactory(tm0Var);
        y35Var.i(this);
        y35Var.a = new s14(this, (byte) 0);
    }

    public static String a(String str, String str2) {
        String str3;
        String str4;
        boolean z = true;
        if (nt2.c(str) != null) {
            if (nt2.c(str) == null) {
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
        if (ay3.b(str)) {
            str = ku2.m(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = ku2.m(2, 0, str);
        } else if (length > 3 && str.charAt(str.length() - 3) == 8205) {
            str3 = str.substring(str.length() - 3);
            str = ku2.m(3, 0, str);
        } else {
            str3 = null;
        }
        String i = j10.i(str, str2);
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
        k7d k7dVar = this.M2;
        if (k7dVar != null) {
            k7dVar.a();
            this.M2 = null;
        }
        k7d k7dVar2 = this.N2;
        if (k7dVar2 != null) {
            k7dVar2.a();
            this.N2 = null;
            this.O2 = false;
        }
    }

    public final void B(boolean z, boolean z2) {
        l44 l44Var;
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
        n24 n24Var = this.h;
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
                if (n24Var.getCurrentItem() != 2) {
                    n24Var.x(2, false);
                }
                l24 l24Var = this.C0;
                if (l24Var != null) {
                    this.T0 = true;
                    int i3 = this.H1;
                    if (i3 >= 0) {
                        l24Var.m(i3);
                    } else {
                        int i4 = this.G1;
                        if (i4 >= 0) {
                            l24Var.m(i4);
                        } else {
                            l24Var.m(this.F1);
                        }
                    }
                    this.T0 = false;
                    this.F0.g1(0, 0);
                }
            } else if (i2 == 2) {
                L(false, false);
                Q(false, false);
                if (n24Var.getCurrentItem() != 1) {
                    n24Var.x(1, false);
                }
                g34 g34Var = this.q0;
                if (g34Var != null) {
                    g34Var.m(0);
                }
                e24 e24Var = this.p0;
                if (e24Var != null && (l44Var = e24Var.r) != null) {
                    l44Var.P1(null);
                }
            }
        } else {
            L(true, false);
            Q(false, false);
            if (n24Var.getCurrentItem() != 0) {
                n24Var.x(0, !z);
            }
            if (z2) {
                am.g3(new r14(this, (byte) 3), 350L);
            }
        }
        M(true);
    }

    public final void C() {
        q44 q44Var = this.z0;
        if (q44Var != null) {
            q44Var.f();
        }
        t44 t44Var = this.A0;
        if (t44Var != null) {
            t44Var.f();
        }
        if (vy2.e().E) {
            vy2.e().b();
        }
        vy2.e().k();
    }

    public final void D(int i) {
        z34 z34Var = this.u1;
        if ((z34Var != null && z34Var.z()) || i == 0) {
            return;
        }
        HorizontalScrollView x = x(i);
        this.R0[i] = 0;
        x.setTranslationY(0.0f);
    }

    public final void E(int i, int i2) {
        z24 z24Var = this.R;
        View m = z24Var.m(i);
        int K0 = z24Var.K0();
        int i3 = 1;
        if ((m == null && Math.abs(i - K0) > z24Var.J * 9.0f) || !uma.c()) {
            if (z24Var.K0() < i) {
                i3 = 0;
            }
            n17 n17Var = this.c0;
            n17Var.b = i3;
            n17Var.c(i, i2, false);
            return;
        }
        this.K0 = true;
        my3 my3Var = new my3((byte) 1, this.Q.getContext(), this);
        my3Var.a = i;
        my3Var.p = i2;
        z24Var.v0(my3Var);
    }

    public final void F(int i, int i2) {
        i24 i24Var = this.F0;
        View m = i24Var.m(i);
        int K0 = i24Var.K0();
        int i3 = 1;
        if (m == null && Math.abs(i - K0) > 40) {
            if (i24Var.K0() < i) {
                i3 = 0;
            }
            n17 n17Var = this.b0;
            n17Var.b = i3;
            n17Var.c(i, i2, false);
            return;
        }
        this.K0 = true;
        this.E0.C0(i);
    }

    public final void G(h44 h44Var, String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        z34 z34Var;
        m41 m41Var;
        if (h44Var != null) {
            if (h44Var.getSpan() != null) {
                if (this.u1 != null) {
                    long j = h44Var.getSpan().documentId;
                    TLRPC.Document document = h44Var.getSpan().document;
                    m34 m34Var = h44Var.e;
                    if (m34Var != null && m34Var.i) {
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
                            m34 m34Var2 = (m34) arrayList.get(i);
                            int i2 = 0;
                            while (true) {
                                ArrayList arrayList2 = m34Var2.c;
                                if (arrayList2 != null && i2 < arrayList2.size()) {
                                    if (((TLRPC.Document) m34Var2.c.get(i2)).id == j) {
                                        document = (TLRPC.Document) m34Var2.c.get(i2);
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
                        document = pm.e(i3, j);
                    }
                    if (document != null) {
                        str4 = ca7.U(document);
                    } else {
                        str4 = null;
                    }
                    if (!ca7.n3(document) && !djc.h(i3).p() && (((z34Var = this.u1) == null || !z34Var.h()) && !this.V0 && !z)) {
                        M(false);
                        e eVar = this.Z1;
                        if (eVar != null) {
                            m41Var = m41.b0(eVar);
                        } else {
                            m41Var = new m41(this.r, this.a2);
                        }
                        if (!this.i2 && eVar != null) {
                            m41Var.K(2131624188, am.V2(jh6.M0(2131743437, null)), jh6.M0(2131747475, null), new r14(this, (byte) 5)).j();
                        } else {
                            m41Var.r(document, am.V2(jh6.M0(2131743438, null)), jh6.M0(2131746693, null), new r14(this, (byte) 4)).j();
                        }
                        this.i2 = !this.i2;
                        return;
                    }
                    this.D2 = SystemClock.elapsedRealtime();
                    M(true);
                    d("animated_" + j);
                    this.u1.w(j, document, str4, h44Var.c);
                    return;
                }
                return;
            }
            this.D2 = SystemClock.elapsedRealtime();
            M(true);
            if (str != null) {
                str2 = str;
            } else {
                str2 = (String) h44Var.getTag();
            }
            new SpannableStringBuilder().append((CharSequence) str2);
            if (str == null) {
                if (!h44Var.c && (str3 = (String) ay3.j.get(str2)) != null) {
                    str2 = a(str2, str3);
                }
                d(str2);
                z34 z34Var2 = this.u1;
                if (z34Var2 != null) {
                    z34Var2.m(ay3.c(str2));
                    return;
                }
                return;
            }
            z34 z34Var3 = this.u1;
            if (z34Var3 != null) {
                z34Var3.m(ay3.c(str));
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
            if (((u44) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((u44) arrayList2.get(i));
            }
            if (((u44) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((u44) arrayList2.get(i));
            }
            if (((u44) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((u44) arrayList2.get(i));
            }
            i++;
        }
        e28 e28Var = this.x;
        if (e28Var != null) {
            if (arrayList.size() > 1) {
                z5 = true;
            }
            am.W3(e28Var, z5, 1.0f, true, z4);
        }
        n24 n24Var = this.h;
        if (n24Var != null) {
            n24Var.setAdapter(null);
            n24Var.setAdapter(this.M0);
            if (e28Var != null) {
                e28Var.setViewPager(n24Var);
            }
        }
    }

    public final void J(final hs4 hs4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        t44 t44Var;
        y34 y34Var;
        if (stickerSet != null) {
            if (!z || (y34Var = this.T) == null || y34Var.d == stickerSet.id) {
                if (!z && (t44Var = this.A0) != null && t44Var.d != stickerSet.id) {
                    return;
                }
                final boolean D0 = rx6.d0(this.d1).D0(stickerSet.id, true);
                boolean z3 = stickerSet.masks;
                if (D0) {
                    if (z3) {
                        G = jh6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                    } else {
                        boolean z4 = stickerSet.emojis;
                        int i = stickerSet.count;
                        if (z4) {
                            G = jh6.G(i, "RemoveManyEmojiCount", new Object[0]);
                        } else {
                            G = jh6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    }
                } else if (z3) {
                    G = jh6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                } else {
                    boolean z5 = stickerSet.emojis;
                    int i2 = stickerSet.count;
                    if (z5) {
                        G = jh6.G(i2, "AddManyEmojiCount", new Object[0]);
                    } else {
                        G = jh6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                }
                hs4Var.i(G, z2, true);
                hs4Var.m0.a(!D0, z2);
                hs4Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        int i3;
                        y44 y44Var = y44.this;
                        rx6 d0 = rx6.d0(y44Var.d1);
                        Context context = y44Var.getContext();
                        if (D0) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        int i4 = i3;
                        e eVar = y44Var.Z1;
                        FrameLayout frameLayout = y44Var.s;
                        hs4 hs4Var2 = hs4Var;
                        TLObject tLObject2 = tLObject;
                        TLRPC.StickerSet stickerSet2 = stickerSet;
                        TLRPC.Document document2 = document;
                        boolean z6 = z;
                        d0.j2(context, tLObject2, document2, i4, eVar, frameLayout, false, true, new pea(y44Var, hs4Var2, tLObject2, stickerSet2, document2, z6), false);
                        y44Var.J(hs4Var2, tLObject2, stickerSet2, document2, z6, true);
                    }
                });
            }
        }
    }

    public final void K(long j, boolean z, boolean z2) {
        int i;
        View childAt;
        float f;
        e28 e28Var = this.x;
        if (e28Var != null) {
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
            LinearLayout linearLayout = e28Var.d;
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
                n24 n24Var = this.h;
                int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (z2) {
                    if (i2 != 0 && n24Var.getCurrentItem() != 0) {
                        L(true, true);
                        Q(false, true);
                        n24Var.x(0, false);
                    }
                } else if (i2 != 0 && n24Var.getCurrentItem() != 1) {
                    L(false, true);
                    Q(false, true);
                    n24Var.x(1, false);
                }
            }
        }
    }

    public final void L(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        o24 o24Var = this.y;
        Object tag = o24Var.getTag();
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
            o24Var.setTag(num);
            int i = 0;
            float f5 = 0.0f;
            if (z2) {
                if (z) {
                    o24Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.G = animatorSet2;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(o24Var, View.ALPHA, f3);
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(o24Var, View.SCALE_X, f4);
                if (z) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(o24Var, View.SCALE_Y, f5));
                this.G.setDuration(200L);
                this.G.setInterpolator(r63.g);
                this.G.addListener(new v24(this, z, (byte) 0));
                this.G.start();
                return;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            o24Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            o24Var.setScaleX(f2);
            if (z) {
                f5 = 1.0f;
            }
            o24Var.setScaleY(f5);
            if (!z) {
                i = 4;
            }
            o24Var.setVisibility(i);
        }
    }

    public final void M(boolean z) {
        Integer num;
        this.I = 0.0f;
        z34 z34Var = this.u1;
        if (z34Var != null && z34Var.z()) {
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
            this.a0.setInterpolator(r63.g);
            this.a0.addListener(new ni2(this, (byte) 19));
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
            gb5 v = v(i);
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
        TLRPC.Chat M0 = li7.s1(this.d1).M0(Long.valueOf(this.v1));
        if (M0 != null) {
            zb zbVar = this.O0;
            if (z) {
                if (!ve2.N(M0) && (tL_chatBannedRights = M0.default_banned_rights) != null && (tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    e eVar = this.Z1;
                    if (!(eVar instanceof hw1) || !((hw1) eVar).W4()) {
                        if (z2) {
                            zbVar.setText(jh6.M0(2131749293, null));
                        } else if (z3) {
                            zbVar.setText(jh6.M0(2131749292, null));
                        } else {
                            zbVar.setText(jh6.M0(2131749286, null));
                        }
                    } else {
                        return;
                    }
                } else {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = M0.banned_rights;
                    if (tL_chatBannedRights2 == null) {
                        return;
                    }
                    if (am.E1(tL_chatBannedRights2)) {
                        if (z2) {
                            zbVar.setText(jh6.M0(2131753928, null));
                        } else if (z3) {
                            zbVar.setText(jh6.M0(2131753954, null));
                        } else {
                            zbVar.setText(jh6.M0(2131753919, null));
                        }
                    } else {
                        if (z2) {
                            zbVar.setText(jh6.a0("AttachPlainRestricted", null, 2131753929, jh6.v(M0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = M0.banned_rights;
                        if (z3) {
                            zbVar.setText(jh6.a0("AttachGifRestricted", null, 2131753955, jh6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            zbVar.setText(jh6.a0("AttachStickersRestricted", null, 2131753920, jh6.v(tL_chatBannedRights3.until_date)));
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
                translationY = am.M(12.0f);
            } else {
                translationY = zbVar.getTranslationY();
                f2 = am.M(12.0f);
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(zbVar, View.TRANSLATION_Y, translationY, f2));
            x14 x14Var = this.Q2;
            if (x14Var != null) {
                am.r(x14Var);
            }
            if (z) {
                x14 x14Var2 = new x14(this, z2, z3, (byte) 0);
                this.Q2 = x14Var2;
                am.g3(x14Var2, 3500L);
            }
            this.P2.setDuration(320L);
            this.P2.setInterpolator(r63.h);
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
                this.H.setInterpolator(r63.g);
                this.H.addListener(new v24(this, z, (byte) 1));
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
        c24 c24Var = this.i0;
        if (c24Var != null) {
            int childCount = c24Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = c24Var.getChildAt(i);
                if (childAt instanceof zy2) {
                    ImageReceiver photoImage = ((zy2) childAt).getPhotoImage();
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
            if ((!am.E && ((eVar = this.Z1) == null || !eVar.isInBubbleMode())) || this.W0) {
                M = view.getHeight();
            } else {
                M = am.M(1.0f);
            }
            float f2 = f - M;
            int i = (this.r2 > 0.0f ? 1 : (this.r2 == 0.0f ? 0 : -1));
            FrameLayout frameLayout = this.n;
            if (i >= 0) {
                f2 += getMeasuredHeight() - this.r2;
            } else if (frameLayout.getTop() - f2 < 0.0f || !this.x2) {
                f2 = 0.0f;
            }
            float X1 = (-f2) + am.X1(this.E2.e, am.M(50.0f), -this.q2);
            frameLayout.setTranslationY(X1);
            if (this.e0) {
                this.r.setTranslationY(X1);
            }
        }
    }

    public final void T() {
        m44 m44Var;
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
        f14 f14Var;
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
        } else if (!am.E && !this.O1) {
            int i = jwb.zf;
            setBackgroundColor(y(i));
            if (this.e0) {
                view.setBackgroundColor(y(i));
            }
        } else {
            Drawable background = getBackground();
            int y16 = y(jwb.zf);
            if (background != null && (background != this.G2 || y16 != this.H2)) {
                this.G2 = background;
                this.H2 = y16;
                background.setColorFilter(new PorterDuffColorFilter(y16, PorterDuff.Mode.MULTIPLY));
            }
        }
        d34 d34Var = this.J;
        if (d34Var != null) {
            if (this.v0) {
                d34Var.setBackgroundColor(y(jwb.zf));
                this.P.setBackgroundColor(y(jwb.Cf));
            } else {
                d34Var.setBackground(null);
            }
        }
        mz3 mz3Var = this.C1;
        if (mz3Var != null) {
            mz3Var.c.a();
        }
        int i2 = 0;
        while (true) {
            m44Var = this.W;
            z = this.j2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                m44Var = this.H0;
            } else if (i2 != 1) {
                m44Var = this.p0;
            }
            if (m44Var != null) {
                k44 k44Var = m44Var.d;
                FrameLayout frameLayout = m44Var.n;
                boolean z4 = this.v0;
                View view2 = m44Var.f;
                if (z4) {
                    view2.setBackgroundColor(y(jwb.zf));
                } else {
                    view2.setBackground(null);
                }
                m44Var.e.setBackgroundColor(y(jwb.Cf));
                s3a s3aVar = m44Var.c;
                if (z) {
                    y12 = u(0.4f);
                } else {
                    y12 = y(jwb.Bf);
                }
                s3aVar.a(y12);
                Drawable background2 = frameLayout.getBackground();
                if (z) {
                    y13 = u(0.06f);
                } else {
                    y13 = y(jwb.Af);
                }
                jwb.C1(y13, background2);
                frameLayout.invalidate();
                if (z) {
                    y14 = u(0.45f);
                } else {
                    y14 = y(jwb.Bf);
                }
                k44Var.setHintTextColor(y14);
                if (z) {
                    y15 = u(0.8f);
                } else {
                    y15 = y(jwb.G6);
                }
                k44Var.setTextColor(y15);
            }
            i2++;
        }
        Paint paint = this.t1;
        if (paint != null) {
            paint.setColor(y(jwb.Sf));
        }
        l34 l34Var = this.Q;
        if (l34Var != null) {
            l34Var.setGlowColor(y(jwb.zf));
        }
        h24 h24Var = this.E0;
        if (h24Var != null) {
            h24Var.setGlowColor(y(jwb.zf));
        }
        l24 l24Var = this.C0;
        if (l24Var != null) {
            l24Var.setIndicatorColor(y(jwb.If));
            l24Var.setUnderlineColor(y(jwb.Cf));
            if (this.v0) {
                l24Var.setBackgroundColor(y(jwb.zf));
            } else {
                l24Var.setBackground(null);
            }
        }
        g34 g34Var = this.q0;
        if (g34Var != null) {
            g34Var.setIndicatorColor(y(jwb.If));
            g34Var.setUnderlineColor(y(jwb.Cf));
            if (this.v0) {
                g34Var.setBackgroundColor(y(jwb.zf));
            } else {
                g34Var.setBackground(null);
            }
        }
        if (z) {
            y = u(0.6f);
        } else {
            y = y(jwb.Jf);
        }
        if (y != this.I2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.I2 = y;
        o24 o24Var = this.y;
        if (o24Var != null) {
            if (z2) {
                o24Var.setColorFilter(new PorterDuffColorFilter(y, PorterDuff.Mode.MULTIPLY));
            }
            if (m44Var == null) {
                Drawable background3 = o24Var.getBackground();
                int i3 = jwb.zf;
                jwb.H1(background3, y(i3), false);
                jwb.H1(o24Var.getBackground(), y(i3), true);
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
                ((ShapeDrawable) zbVar.getBackground()).getPaint().setColor(y(jwb.hg));
                zbVar.invalidate();
            }
            zbVar.setTextColor(y(jwb.gg));
        }
        d44 d44Var = this.k0;
        if (d44Var != null) {
            f44 f44Var = d44Var.e;
            int i4 = jwb.Df;
            int y17 = y(i4);
            if (y17 != this.J2) {
                this.J2 = y17;
                f44Var.a.setColorFilter(new PorterDuffColorFilter(y17, PorterDuff.Mode.MULTIPLY));
            }
            f44Var.b.setTextColor(y(i4));
            f44Var.c.setProgressColor(y(jwb.h6));
        }
        int y18 = y(jwb.Di);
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
                y10 = y(jwb.Ff);
            }
            jwb.E1(drawable, y10, false);
            Drawable drawable2 = drawableArr[i5];
            if (z) {
                y11 = u(0.8f);
            } else {
                y11 = y(jwb.Gf);
            }
            jwb.E1(drawable2, y11, true);
            i5++;
        }
        if (d34Var != null && (f14Var = d34Var.y) != null) {
            f14Var.d();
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
                y8 = y(jwb.Ef);
            }
            jwb.E1(drawable3, y8, false);
            Drawable drawable4 = drawableArr2[i6];
            if (z) {
                y9 = u(0.8f);
            } else {
                y9 = y(jwb.Gf);
            }
            jwb.E1(drawable4, y9, true);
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
                y6 = y(jwb.Ef);
            }
            jwb.E1(drawable5, y6, false);
            Drawable drawable6 = drawableArr3[i7];
            if (z) {
                y7 = u(0.8f);
            } else {
                y7 = y(jwb.Gf);
            }
            jwb.E1(drawable6, y7, true);
            i7++;
        }
        xvb xvbVar = this.b2;
        if (xvbVar != null) {
            if (z) {
                y4 = u(0.4f);
            } else {
                y4 = y(jwb.Ff);
            }
            jwb.E1(xvbVar, y4, false);
            if (z) {
                y5 = u(0.8f);
            } else {
                y5 = y(jwb.Gf);
            }
            jwb.E1(xvbVar, y5, true);
        }
        xvb xvbVar2 = this.c2;
        if (xvbVar2 != null) {
            if (z) {
                y2 = u(0.4f);
            } else {
                y2 = y(jwb.If);
            }
            jwb.E1(xvbVar2, y2, false);
            if (z) {
                y3 = u(0.8f);
            } else {
                y3 = y(jwb.If);
            }
            jwb.E1(xvbVar2, y3, true);
        }
    }

    public final void U() {
        l34 l34Var = this.Q;
        if (l34Var != null) {
            for (int i = 0; i < l34Var.getChildCount(); i++) {
                View childAt = l34Var.getChildAt(i);
                if (childAt instanceof q34) {
                    ((q34) childAt).a(true);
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
                i34 i34Var = this.S;
                int i4 = i34Var.c;
                ArrayList arrayList = i34Var.y;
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
                        String[][] strArr = uz3.e;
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
                        ArrayList<m34> emojipacks = getEmojipacks();
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                break;
                            } else if (((Integer) arrayList.get(size2)).intValue() <= i) {
                                m34 m34Var = (m34) this.r1.get(size2);
                                while (i5 < emojipacks.size()) {
                                    long j = emojipacks.get(i5).b.id;
                                    long j2 = m34Var.b.id;
                                    if (j == j2 && (!m34Var.g || (!m34Var.f && !this.q1.contains(Long.valueOf(j2))))) {
                                        char[] cArr = uz3.a;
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
        l44 l44Var;
        int i2;
        boolean z3;
        boolean z4;
        g34 g34Var = this.q0;
        int currentPosition = g34Var.getCurrentPosition();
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
        g34Var.d(false);
        this.s0 = -2;
        this.t0 = -2;
        this.u0 = -2;
        Drawable[] drawableArr = this.a1;
        if (!isEmpty) {
            this.s0 = 0;
            g34Var.b(0, drawableArr[0]).setContentDescription(jh6.M0(2131746022, null));
            i = 1;
        } else {
            i = 0;
        }
        this.t0 = i;
        g34Var.b(1, drawableArr[1]).setContentDescription(jh6.M0(2131750793, null));
        this.u0 = i + 1;
        Typeface typeface = am.a;
        int i4 = this.d1;
        ArrayList arrayList = li7.s1(i4).A3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            wx3 g = ay3.g(str);
            if (g != null) {
                TLRPC.Document V = rx6.d0(i4).V(str);
                String k = gp9.k(i5 + 3, "tab");
                int i6 = g34Var.y;
                g34Var.y = i6 + 1;
                ccb ccbVar = (ccb) g34Var.n.get(k);
                if (ccbVar != null) {
                    g34Var.g(k, ccbVar, i6);
                    i2 = currentPosition;
                    z3 = z2;
                } else {
                    i2 = currentPosition;
                    z3 = z2;
                    ccbVar = new ccb(g34Var.getContext(), 2);
                    ccbVar.setFocusable(true);
                    ccbVar.setOnClickListener(new mt8(g34Var, (byte) 17));
                    ccbVar.setExpanded(g34Var.g0);
                    ccbVar.a(g34Var.j0);
                    g34Var.e.addView(ccbVar, i6);
                }
                ccbVar.d = false;
                ccbVar.setTag(2131296463, Integer.valueOf(i6));
                ccbVar.setTag(2131296593, g);
                ccbVar.setTag(2131296587, V);
                if (i6 == g34Var.E) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ccbVar.setSelected(z4);
                g34Var.h.put(k, ccbVar);
                ccbVar.setContentDescription(str);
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
        g34Var.h();
        g34Var.q();
        if (z && isEmpty) {
            g34Var.m(this.t0);
            e24 e24Var = this.p0;
            if (e24Var != null && (l44Var = e24Var.r) != null) {
                l44Var.P1(null);
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = qpc.a;
        if (g34Var.isLaidOut()) {
            if (!isEmpty) {
                if (!z5) {
                    g34Var.k(i7 + 1, 0);
                }
            } else if (z5) {
                g34Var.k(i7 - 1, 0);
            }
        }
    }

    public final void X() {
        d44 d44Var;
        int size = this.j1.size();
        long p = rx6.p(Integer.MAX_VALUE, this.j1);
        ArrayList arrayList = new ArrayList(rx6.d0(this.d1).j0);
        this.j1 = arrayList;
        long p2 = rx6.p(Integer.MAX_VALUE, arrayList);
        if ((this.q0 != null && size == 0 && !this.j1.isEmpty()) || (size != 0 && this.j1.isEmpty())) {
            W();
        }
        if ((size != this.j1.size() || p != p2) && (d44Var = this.o0) != null) {
            d44Var.f();
        }
    }

    public final void Y(boolean z) {
        boolean z2;
        TLRPC.Document document;
        boolean z3;
        byte b;
        boolean z4;
        ewb ewbVar;
        boolean z5;
        boolean z6;
        ArrayList<TLRPC.Document> arrayList;
        boolean z7;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        int i;
        final l24 l24Var = this.C0;
        if (l24Var != null) {
            xwb xwbVar = l24Var.e;
            if (l24Var.s != null) {
                return;
            }
            this.G1 = -2;
            this.H1 = -2;
            this.I1 = -2;
            this.J1 = -2;
            final byte b2 = 0;
            this.f0 = false;
            this.F1 = 0;
            int currentPosition = l24Var.getCurrentPosition();
            if (getParent() != null && getVisibility() == 0 && (this.z1.size() != 0 || this.A1.size() != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            l24Var.d(z2);
            int i2 = this.d1;
            rx6 d0 = rx6.d0(i2);
            SharedPreferences sharedPreferences = li7.s1(i2).b4;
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
            w44 w44Var = this.G0;
            if (w44Var != null) {
                w44Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.Z0;
            ewb ewbVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList4.get(0)).set.id)) {
                if (d0.v0[0].isEmpty()) {
                    i = 2;
                } else {
                    i = 3;
                }
                ccb c = l24Var.c(i, drawableArr[i]);
                c.h.setText(jh6.M0(2131750790, null));
                c.setContentDescription(jh6.M0(2131750792, null));
                int i4 = this.F1;
                this.I1 = i4;
                this.F1 = i4 + 1;
            }
            if (!this.l1.isEmpty()) {
                int i5 = this.F1;
                this.H1 = i5;
                this.F1 = i5 + 1;
                ccb c2 = l24Var.c(1, drawableArr[1]);
                c2.h.setText(jh6.M0(2131750797, null));
                c2.setContentDescription(jh6.M0(2131750800, null));
            }
            if (!this.k1.isEmpty()) {
                int i6 = this.F1;
                this.G1 = i6;
                this.F1 = i6 + 1;
                ccb c3 = l24Var.c(0, drawableArr[0]);
                c3.h.setText(jh6.M0(2131746021, null));
                c3.setContentDescription(jh6.M0(2131746022, null));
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
            ArrayList w0 = li7.s1(i2).w0(arrayList6);
            for (int i8 = 0; i8 < w0.size(); i8++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) w0.get(i8);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.K1 != null) {
                long j4 = li7.s1(i2).b4.getLong("group_hide_stickers_" + this.K1.id, -1L);
                TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(this.K1.id));
                if (M0 != null && this.K1.stickerset != null && ve2.N(M0)) {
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
                    TLRPC.Chat M02 = li7.s1(i2).M0(Long.valueOf(this.K1.id));
                    if (M02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.f0 = true;
                        String str = "chat" + M02.id;
                        int i10 = l24Var.y;
                        l24Var.y = i10 + 1;
                        ccb ccbVar = (ccb) l24Var.n.get(str);
                        if (ccbVar != null) {
                            l24Var.g(str, ccbVar, i10);
                        } else {
                            ccbVar = new ccb(l24Var.getContext(), b2);
                            ccbVar.setFocusable(true);
                            ccbVar.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    l24 l24Var2 = l24Var;
                                    switch (b3) {
                                        case 0:
                                            l24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                        default:
                                            l24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                    }
                                }
                            });
                            xwbVar.addView(ccbVar, i10);
                            ccbVar.x = true;
                            zc0 zc0Var = new zc0(ewbVar2);
                            zc0Var.s(am.M(14.0f));
                            zc0Var.p(M02);
                            int i11 = l24Var.a;
                            lf0 lf0Var = ccbVar.e;
                            lf0Var.setLayerNum(i11);
                            lf0Var.g(M02, zc0Var);
                            lf0Var.setAspectFit(true);
                            ccbVar.setExpanded(l24Var.g0);
                            ccbVar.a(l24Var.j0);
                            ccbVar.h.setText(M02.title);
                        }
                        ccbVar.d = true;
                        ccbVar.setTag(2131296463, Integer.valueOf(i10));
                        if (i10 == l24Var.E) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        ccbVar.setSelected(z5);
                        l24Var.h.put(str, ccbVar);
                    }
                    b = 0;
                    ewbVar = null;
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
                    Object x = gf4.x(tL_messages_stickerSet5.set.thumbs, 90, z3, null, z3);
                    if (x == null || tL_messages_stickerSet5.set.gifs) {
                        x = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i13 = l24Var.y;
                    l24Var.y = i13 + 1;
                    ccb ccbVar2 = (ccb) l24Var.n.get(str2);
                    if (ccbVar2 != null) {
                        l24Var.g(str2, ccbVar2, i13);
                    } else {
                        ccbVar2 = new ccb(l24Var.getContext(), 0);
                        ccbVar2.setFocusable(true);
                        ccbVar2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                byte b3 = b2;
                                l24 l24Var2 = l24Var;
                                switch (b3) {
                                    case 0:
                                        l24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                    default:
                                        l24Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                }
                            }
                        });
                        ccbVar2.setExpanded(l24Var.g0);
                        ccbVar2.a(l24Var.j0);
                        xwbVar.addView(ccbVar2, i13);
                    }
                    ccbVar2.e.setLayerNum(l24Var.a);
                    b = 0;
                    ccbVar2.d = false;
                    ccbVar2.setTag(x);
                    ccbVar2.setTag(2131296463, Integer.valueOf(i13));
                    ccbVar2.setTag(2131296593, tL_messages_stickerSet5);
                    ccbVar2.setTag(2131296587, document);
                    if (i13 == l24Var.E) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ccbVar2.setSelected(z4);
                    l24Var.h.put(str2, ccbVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    ewbVar = null;
                    sb.append(jh6.M0(2131754752, null));
                    ccbVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                ewbVar2 = ewbVar;
            }
            l24Var.h();
            l24Var.q();
            if (currentPosition != 0) {
                l24Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Z() {
        boolean z;
        int i;
        m24 m24Var = this.D0;
        l24 l24Var = this.C0;
        if (l24Var != null && m24Var == null && this.u1 != null) {
            l24Var.setTranslationY(this.u1.o() * (-am.M(50.0f)));
        }
        if (m24Var == null) {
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
        m24Var.setVisibility(i);
        if (z) {
            Rect rect = this.y2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.y0, rect, null);
            float o = this.u1.o() * am.M(50.0f);
            int i2 = rect.left;
            if (i2 != 0 || o != 0.0f) {
                this.Y1 = false;
            }
            m24Var.setTranslationX(i2);
            float translationY = (((getTranslationY() + getTop()) - m24Var.getTop()) - l24Var.getExpandedOffset()) - o;
            if (m24Var.getTranslationY() != translationY) {
                m24Var.setTranslationY(translationY);
                m24Var.invalidate();
            }
        }
        if (this.Y1 && z && this.Q0) {
            l24Var.i(true, this.X1);
            return;
        }
        this.Y1 = false;
        l24Var.i(false, this.X1);
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y44.a0():void");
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
            if (str.startsWith("animated_") || ay3.h(str)) {
                ay3.a(str);
                int i = 0;
                if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
                    ay3.s();
                    this.S.F(false);
                }
                ay3.r();
                if (!this.d2) {
                    ArrayList arrayList = this.B2;
                    if (arrayList == null) {
                        this.B2 = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    while (true) {
                        ArrayList arrayList2 = ay3.i;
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
        xkc xkcVar;
        TLRPC.StickerSet stickerSet;
        int i3 = ru7.z0;
        i34 i34Var = this.S;
        r14 r14Var = this.R2;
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
                    am.r(r14Var);
                    am.g3(r14Var, 100L);
                    return;
                }
                i34Var.F(false);
            }
        } else if (i == ru7.t3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            TLRPC.ChatFull chatFull = this.K1;
            if (chatFull != null && chatFull.id == longValue && booleanValue) {
                i34Var.F(true);
            }
        } else if (i == ru7.Z0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
            }
        } else if (i == ru7.B0) {
            a0();
            e28 e28Var = this.x;
            if (e28Var != null) {
                int childCount = e28Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    e28Var.getChildAt(i4).invalidate();
                }
            }
            Y(false);
        } else if (i == ru7.C0) {
            if (i34Var != null) {
                i34Var.F(false);
            }
        } else {
            int i5 = ru7.D0;
            y34 y34Var = this.T;
            if (i == i5) {
                Long l = (Long) objArr[0];
                long longValue2 = l.longValue();
                if (objArr.length > 1) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) objArr[1];
                } else {
                    tL_messages_stickerSet = null;
                }
                if (tL_messages_stickerSet != null) {
                    t44 t44Var = this.A0;
                    if (t44Var != null && t44Var.d == longValue2 && t44Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        t44Var.f = tL_messages_stickerSet.documents;
                        t44Var.f();
                    }
                    if (y34Var != null && y34Var.d == longValue2 && y34Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        y34Var.f = tL_messages_stickerSet.documents;
                        y34Var.f();
                    }
                }
                TLRPC.ChatFull chatFull2 = this.K1;
                if (chatFull2 != null && (stickerSet = chatFull2.stickerset) != null && stickerSet.id == longValue2) {
                    Y(false);
                }
                HashMap hashMap = this.s1;
                if (hashMap.containsKey(l) && objArr.length >= 2 && ((xkc) hashMap.get(l)) != null && tL_messages_stickerSet != null && (xkcVar = (xkc) hashMap.remove(l)) != null) {
                    xkcVar.a(tL_messages_stickerSet);
                }
                am.r(r14Var);
                am.g3(r14Var, 100L);
                return;
            }
            int i6 = ru7.n4;
            l34 l34Var = this.Q;
            if (i == i6) {
                h24 h24Var = this.E0;
                if (h24Var != null) {
                    int childCount2 = h24Var.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        View childAt = h24Var.getChildAt(i7);
                        if ((childAt instanceof bcb) || (childAt instanceof ebb)) {
                            childAt.invalidate();
                        }
                    }
                }
                if (l34Var != null) {
                    l34Var.invalidate();
                    int childCount3 = l34Var.getChildCount();
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt2 = l34Var.getChildAt(i8);
                        if (childAt2 instanceof h44) {
                            childAt2.invalidate();
                        }
                    }
                }
                mz3 mz3Var = this.C1;
                if (mz3Var != null) {
                    mz3Var.c.invalidate();
                }
                g34 g34Var = this.q0;
                if (g34Var != null) {
                    xwb xwbVar = g34Var.e;
                    int childCount4 = xwbVar.getChildCount();
                    for (int i9 = 0; i9 < childCount4; i9++) {
                        xwbVar.getChildAt(i9).invalidate();
                    }
                }
            } else if (i == ru7.M2) {
                if (l34Var != null && this.e0) {
                    if ((this.W.c.k == 2 || l34Var.getAdapter() == y34Var) && !TextUtils.isEmpty(y34Var.w)) {
                        y34Var.E(y34Var.w, true);
                    }
                }
            } else if (i == ru7.k5) {
                if (i34Var != null) {
                    i34Var.F(false);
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
                canvas.drawColor(vo2.o(-1, 25));
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            float S0 = am.S0(this.q2);
            if (S0 > 0.0f) {
                int r1 = jwb.r1(S0, y(jwb.zf));
                int i = this.A2;
                GradientDrawable gradientDrawable = this.z2;
                if (i != r1) {
                    gradientDrawable.setColors(new int[]{r1, jwb.r1(0.66f, r1), vo2.o(r1, 0)});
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
        w24 w24Var = new w24(getContext(), i2);
        w24Var.a = !z ? 1 : 0;
        v(i).v0(w24Var);
    }

    public final void g(boolean z) {
        if (z) {
            X();
            return;
        }
        int size = this.k1.size();
        int size2 = this.l1.size();
        int i = this.d1;
        this.k1 = rx6.d0(i).j0(0, true);
        this.l1 = rx6.d0(i).j0(2, false);
        if (djc.h(i).p()) {
            this.m1 = rx6.d0(i).j0(7, false);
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
        if (li7.s1(i).N3()) {
            int i4 = 0;
            while (i4 < this.l1.size()) {
                if (ca7.X3((TLRPC.Document) this.l1.get(i4))) {
                    this.l1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.k1.size()) {
                if (ca7.X3((TLRPC.Document) this.k1.get(i5))) {
                    this.k1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.k1.size() || size2 != this.l1.size()) {
            Y(false);
        }
        q44 q44Var = this.z0;
        if (q44Var != null) {
            q44Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.B1;
    }

    public ArrayList<m34> getEmojipacks() {
        ArrayList<m34> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.r1;
            if (i < arrayList2.size()) {
                m34 m34Var = (m34) arrayList2.get(i);
                boolean z = m34Var.g;
                ArrayList arrayList3 = this.q1;
                if ((!z && (m34Var.f || arrayList3.contains(Long.valueOf(m34Var.b.id)))) || (m34Var.g && !m34Var.f && !arrayList3.contains(Long.valueOf(m34Var.b.id)))) {
                    arrayList.add(m34Var);
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.d2) {
            return ay3.i;
        }
        if (this.B2 == null) {
            this.B2 = new ArrayList();
        }
        if (ay3.i.size() != this.C2) {
            this.B2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = ay3.i;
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
        l24 l24Var = this.C0;
        if (l24Var == null) {
            return 0.0f;
        }
        return l24Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        int i;
        boolean z2;
        z34 z34Var = this.u1;
        on0 on0Var = this.b;
        l34 l34Var = this.Q;
        z14 z14Var = this.W;
        if (z34Var != null && z34Var.z()) {
            zf9 L = l34Var.L(0);
            if (L == null) {
                z14Var.e(true, !z);
            } else {
                if (L.a.getTop() < l34Var.getPaddingTop()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z14Var.e(z2, !z);
            }
            N(false, !z);
            z14Var.setTranslationY(on0Var.e * am.M(15.0f));
        } else if (z14Var != null && l34Var != null) {
            zf9 L2 = l34Var.L(0);
            if (L2 != null) {
                i = L2.a.getTop();
            } else {
                i = -this.c1;
            }
            z14Var.setTranslationY((on0Var.e * am.M(15.0f)) + i);
            z14Var.e(false, !z);
            i(Math.round(this.J.getTranslationY()));
        }
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.S0[1];
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        boolean z = false;
        zf9 L = this.Q.L(0);
        int M = am.M(38.0f) + i;
        if (M > 0 && (L == null || L.a.getBottom() < M)) {
            z = true;
        }
        N(z, !this.L1);
    }

    public final void j(int i, View view) {
        l34 l34Var;
        zf9 L;
        int i2;
        d34 d34Var = this.J;
        int[] iArr = this.R0;
        if (view == null) {
            iArr[1] = 0;
            d34Var.setTranslationY(0.0f);
        } else if (view.getVisibility() == 0 && !this.g0) {
            z34 z34Var = this.u1;
            if (z34Var == null || !z34Var.z()) {
                if (i > 0 && (l34Var = this.Q) != null && l34Var.getVisibility() == 0 && (L = l34Var.L(0)) != null) {
                    int top = L.a.getTop();
                    if (this.e0) {
                        i2 = this.c1;
                    } else {
                        i2 = 0;
                    }
                    if (top + i2 >= l34Var.getPaddingTop()) {
                        return;
                    }
                }
                int i3 = iArr[1] - i;
                iArr[1] = i3;
                if (i3 > 0) {
                    iArr[1] = 0;
                } else if (i3 < (-am.M(108.0f))) {
                    iArr[1] = -am.M(108.0f);
                }
                d34Var.setTranslationY(Math.max(-am.M(36.0f), iArr[1]));
            }
        }
    }

    public final void k(boolean z) {
        e44 e44Var;
        int M0;
        c24 c24Var = this.i0;
        if (c24Var != null && (c24Var.getAdapter() instanceof d44)) {
            d44 d44Var = (d44) c24Var.getAdapter();
            if (!d44Var.s && d44Var.h == 0 && !d44Var.y.isEmpty() && (M0 = (e44Var = this.j0).M0()) != -1 && M0 > e44Var.A() - 5) {
                String str = d44Var.x;
                String str2 = d44Var.r;
                boolean z2 = d44Var.w;
                d44Var.F(str, str2, true, z2, z2);
            }
        }
        z34 z34Var = this.u1;
        e24 e24Var = this.p0;
        if (z34Var != null && z34Var.z()) {
            boolean z3 = false;
            zf9 L = c24Var.L(0);
            if (L == null) {
                e24Var.e(true, !z);
                return;
            }
            if (L.a.getTop() < c24Var.getPaddingTop()) {
                z3 = true;
            }
            e24Var.e(z3, !z);
        } else if (e24Var != null && c24Var != null) {
            e24Var.e(true, !z);
        }
    }

    public final void l() {
        int K0;
        l24 l24Var = this.C0;
        if (l24Var != null && (K0 = this.F0.K0()) != -1) {
            int i = this.H1;
            if (i <= 0 && (i = this.G1) <= 0) {
                i = this.F1;
            }
            l24Var.k(this.z0.F(K0), i);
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
            df9 adapter = this.i0.getAdapter();
            d44 d44Var = this.o0;
            if (adapter == d44Var && d44Var.J >= 0 && this.t0 >= 0 && this.s0 >= 0 && (K0 = this.j0.K0()) != -1) {
                if (K0 >= d44Var.J) {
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
        z34 z34Var = this.u1;
        on0 on0Var = this.a;
        h24 h24Var = this.E0;
        boolean z2 = false;
        k24 k24Var = this.H0;
        if (z34Var != null && z34Var.z()) {
            zf9 L = h24Var.L(0);
            if (L == null) {
                k24Var.e(true, !z);
            } else {
                if (L.a.getTop() < h24Var.getPaddingTop()) {
                    z2 = true;
                }
                k24Var.e(z2, !z);
            }
            k24Var.setTranslationY(on0Var.e * am.M(15.0f));
        } else if (k24Var != null && h24Var != null) {
            zf9 L2 = h24Var.L(0);
            if (L2 != null) {
                i = L2.a.getTop();
            } else {
                i = -this.c1;
            }
            k24Var.setTranslationY((on0Var.e * am.M(15.0f)) + i);
            k24Var.e(false, !z);
        }
    }

    public final void o(int i, int i2) {
        zf9 L;
        if (i == 1) {
            j(i2, this.Q);
            return;
        }
        z34 z34Var = this.u1;
        if ((z34Var == null || !z34Var.z()) && !this.K0) {
            ye9 w = w(i);
            if (i2 > 0 && w != null && w.getVisibility() == 0 && (L = w.L(0)) != null && L.a.getTop() + this.c1 >= w.getPaddingTop()) {
                return;
            }
            int[] iArr = this.R0;
            int i3 = iArr[i] - i2;
            iArr[i] = i3;
            if (i3 > 0) {
                iArr[i] = 0;
            } else if (i3 < (-am.M(288.0f))) {
                iArr[i] = -am.M(288.0f);
            }
            if (i == 0) {
                Z();
            } else {
                x(i).setTranslationY(Math.max(-am.M(48.0f), iArr[i]));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        k7d k7dVar = this.M2;
        if (k7dVar != null) {
            k7dVar.a();
            this.M2 = null;
        }
        k7d k7dVar2 = (k7d) new xv0(ru7.f(this.d1), this).b;
        k7dVar2.c(ru7.n4);
        k7dVar2.b(ru7.M2);
        k7dVar2.b(ru7.t3);
        this.M2 = k7dVar2;
        if (this.z0 != null) {
            k7dVar2.b(ru7.z0);
            k7dVar2.b(ru7.Z0);
            k7dVar2.b(ru7.B0);
            k7dVar2.b(ru7.D0);
            k7dVar2.b(ru7.k5);
            am.f3(new r14(this, (byte) 0));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mz3 mz3Var = this.C1;
        if (mz3Var != null && mz3Var.isShowing()) {
            mz3Var.dismiss();
        }
        vy2 e = vy2.e();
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
        boolean z = am.E;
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
                    int i3 = jwb.zf;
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
                setElevation(am.M(2.0f));
            }
            setBackgroundResource(2131232765);
            Drawable background = getBackground();
            int i4 = jwb.zf;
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
        HashMap hashMap = ay3.a;
        li7.d1().edit().putBoolean("filled_default", true).commit();
        ay3.h.clear();
        ay3.i.clear();
        ay3.r();
        this.S.F(false);
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 4;
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            k24 k24Var = this.H0;
            k24Var.setAlpha(f3);
            if (f3 > 0.0f) {
                i4 = 0;
            } else {
                i4 = 4;
            }
            k24Var.setVisibility(i4);
            float f4 = 1.0f - f3;
            js4 js4Var = this.I0;
            js4Var.setAlpha(f4);
            js4Var.setTranslationY((-am.M(15.0f)) * f3);
            int i7 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
            if (i7 > 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            js4Var.setVisibility(i5);
            f6a f6aVar = this.N;
            f6aVar.setAlpha(f4);
            f6aVar.setTranslationY(am.M(30.0f) * f3);
            if (i7 > 0) {
                i6 = 0;
            }
            f6aVar.setVisibility(i6);
            S();
            this.y0.invalidate();
        } else if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            z14 z14Var = this.W;
            z14Var.setAlpha(f5);
            if (f5 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            z14Var.setVisibility(i2);
            float f6 = 1.0f - f5;
            js4 js4Var2 = this.V;
            js4Var2.setAlpha(f6);
            js4Var2.setTranslationY((-am.M(15.0f)) * f5);
            int i8 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i3 = 0;
            } else {
                i3 = 4;
            }
            js4Var2.setVisibility(i3);
            f6a f6aVar2 = this.L;
            f6aVar2.setAlpha(f6);
            f6aVar2.setTranslationY(am.M(30.0f) * f5);
            if (i8 > 0) {
                i6 = 0;
            }
            f6aVar2.setVisibility(i6);
            S();
            this.K.invalidate();
        }
    }

    public final void r(long j, boolean z) {
        m44 m44Var;
        pa6 pa6Var;
        View view;
        View view2;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet p0;
        q44 q44Var;
        int E;
        AnimatorSet animatorSet = this.N0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.N0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (p0 = rx6.d0(this.d1).p0(j)) != null && (E = (q44Var = this.z0).E(p0)) >= 0 && E < q44Var.b()) {
            F(E, am.M(48.0f));
        }
        int i4 = 0;
        d44 d44Var = this.k0;
        if (d44Var != null) {
            d44Var.L = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            View view3 = this.E0;
            View view4 = this.i0;
            e24 e24Var = this.p0;
            View view5 = this.Q;
            if (i5 == 0) {
                m44Var = this.W;
                pa6Var = this.R;
                view = this.J;
                view2 = view5;
            } else if (i5 == 1) {
                pa6Var = this.j0;
                view = this.q0;
                view2 = view4;
                m44Var = e24Var;
            } else {
                m44Var = this.H0;
                pa6Var = this.F0;
                view = this.C0;
                view2 = view3;
            }
            if (m44Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                l44 l44Var = m44Var.r;
                int i7 = i3;
                m44Var.d.setText("");
                if (l44Var != null) {
                    l44Var.P1(null);
                    l44Var.N1();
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
                        fArr2[i6] = am.M(36.0f);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view2, property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = am.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(m44Var, property, fArr3);
                        Animator[] animatorArr = new Animator[3];
                        animatorArr[i6] = ofFloat;
                        animatorArr[1] = ofFloat2;
                        animatorArr[i7] = ofFloat3;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr4 = new float[1];
                        fArr4[i6] = am.M(36.0f) - i8;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view2, property, fArr4);
                        Animator[] animatorArr2 = new Animator[1];
                        animatorArr2[i6] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.N0.setDuration(200L);
                    this.N0.setInterpolator(r63.h);
                    this.N0.addListener(new k8(this, pa6Var, view2, (byte) 6));
                    this.N0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (m44Var != e24Var) {
                        m44Var.setTranslationY(am.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (view2 == view3) {
                        i2 = i6;
                        view2.setPadding(i2, am.M(36.0f), i2, am.M(44.0f) + this.q2);
                    } else {
                        i2 = i6;
                        if (view2 == view4) {
                            view2.setPadding(i2, am.M(40.0f), i2, am.M(44.0f) + this.q2);
                        } else {
                            if (view2 == view5) {
                                view2.setPadding(am.M(5.0f), am.M(36.0f), am.M(5.0f), am.M(44.0f) + this.q2);
                            }
                            i2 = 0;
                        }
                    }
                    pa6Var.g1(i2, i2);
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

    public void setBlurredBackgroundDrawableFactory(tm0 tm0Var) {
        ewb ewbVar = this.a2;
        View view = this.y;
        if (view != null) {
            rm0 c = tm0Var.c(view, null, false);
            c.q(o2e.e(ewbVar));
            c.s(am.M(18.0f));
            c.r(am.M(6.0f));
            view.setBackground(c);
        }
        View view2 = this.F;
        if (view2 != null) {
            rm0 c2 = tm0Var.c(view2, null, false);
            c2.q(o2e.e(ewbVar));
            c2.s(am.M(18.0f));
            c2.r(am.M(6.0f));
            view2.setBackground(c2);
        }
        View view3 = this.x;
        if (view3 != null) {
            rm0 c3 = tm0Var.c(view3, null, false);
            c3.q(o2e.e(ewbVar));
            c3.s(am.M(18.0f));
            c3.r(am.M(6.0f));
            view3.setBackground(c3);
        }
        View view4 = this.E;
        if (view4 != null) {
            rm0 c4 = tm0Var.c(view4, null, false);
            c4.q(o2e.e(ewbVar));
            c4.s(am.M(18.0f));
            c4.r(am.M(6.0f));
            view4.setBackground(c4);
        }
    }

    public void setBottomInset(int i) {
        if (this.q2 != i) {
            this.q2 = i;
            f(i, this.L);
            f(i, this.N);
            f(am.M(44.0f) + i, this.Q);
            f(am.M(44.0f) + i, this.E0);
            f(am.M(44.0f) + i, this.i0);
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

    public void setDelegate(z34 z34Var) {
        this.u1 = z34Var;
    }

    public void setDragListener(f34 f34Var) {
        this.P0 = f34Var;
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        k24 k24Var = this.H0;
        if (k24Var != null) {
            k24Var.d.setEnabled(z);
        }
        e24 e24Var = this.p0;
        if (e24Var != null) {
            e24Var.d.setEnabled(z);
        }
        z14 z14Var = this.W;
        if (z14Var != null) {
            z14Var.d.setEnabled(z);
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
                ay3.s();
                this.S.F(false);
                k7d k7dVar = this.N2;
                int i2 = this.d1;
                if (k7dVar == null) {
                    k7dVar = (k7d) new xv0(ru7.f(i2), this).b;
                    k7dVar.b(ru7.z0);
                    this.N2 = k7dVar;
                }
                if (this.z0 != null) {
                    if (!this.O2) {
                        this.O2 = true;
                        k7dVar.b(ru7.Z0);
                    }
                    Y(false);
                    C();
                }
                g(true);
                g(false);
                rx6.d0(i2).Y0(true, true, false, 0);
                rx6.d0(i2).Y0(false, true, false, 0);
                rx6.d0(i2).Y0(false, true, false, 2);
            }
            r24 r24Var = this.U0;
            if (r24Var != null) {
                r24Var.a();
            }
        }
    }

    public final void t(boolean z) {
        q44 q44Var;
        boolean z2 = this.T2;
        this.T2 = z;
        if (z2 && !z) {
            int i = this.B1;
            if (i == 0) {
                i34 i34Var = this.S;
                if (i34Var != null) {
                    i34Var.F(false);
                }
            } else if (i == 1) {
                d44 d44Var = this.o0;
                if (d44Var != null) {
                    d44Var.f();
                }
            } else if (i == 2 && (q44Var = this.z0) != null) {
                q44Var.f();
            }
        }
    }

    public final int u(float f) {
        return vo2.o(jwb.w0(jwb.Ll, this.a2), (int) (f * 255.0f));
    }

    @Override
    public final void updateColors() {
        try {
            T();
            s45 s45Var = this.m2;
            if (s45Var != null) {
                s45Var.a(y(jwb.d6));
            }
            e28 e28Var = this.x;
            if (e28Var != null) {
                e28Var.setIndicatorColor(vo2.o(y(jwb.Gf), 20));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final gb5 v(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.j0;
                }
                ih6.i(gp9.k(i, "Unexpected argument: "));
                return null;
            }
            return this.R;
        }
        return this.F0;
    }

    public final ye9 w(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.i0;
                }
                ih6.i(gp9.k(i, "Unexpected argument: "));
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
                ih6.i(gp9.k(i, "Unexpected argument: "));
                return null;
            }
            return this.J;
        }
        return this.C0;
    }

    public final int y(int i) {
        ewb ewbVar = this.a2;
        if (ewbVar != null) {
            return ewbVar.j(i);
        }
        return jwb.x0(null, i, false);
    }

    public final void z() {
        k24 k24Var = this.H0;
        if (k24Var != null) {
            k24Var.a();
        }
        e24 e24Var = this.p0;
        if (e24Var != null) {
            e24Var.a();
        }
        z14 z14Var = this.W;
        if (z14Var != null) {
            z14Var.a();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void I(float f, int i) {
    }
}
