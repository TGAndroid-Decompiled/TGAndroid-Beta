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
public class x34 extends FrameLayout implements vsb, z94, jr7, fs5 {
    public static final int U2 = 0;
    public final s34 A0;
    public final LongSparseArray A1;
    public int A2;
    public final t04 B0;
    public int B1;
    public ArrayList B2;
    public final k14 C0;
    public final ly3 C1;
    public int C2;
    public final l14 D0;
    public final int D1;
    public long D2;
    public final ImageView E;
    public final f14 E0;
    public final int[] E1;
    public final qm0 E2;
    public final ImageView F;
    public final g14 F0;
    public int F1;
    public ArrayList F2;
    public AnimatorSet G;
    public v34 G0;
    public int G1;
    public Drawable G2;
    public AnimatorSet H;
    public final j14 H0;
    public int H1;
    public int H2;
    public float I;
    public final br4 I0;
    public int I1;
    public int I2;
    public final c24 J;
    public boolean J0;
    public int J1;
    public int J2;
    public final x14 K;
    public boolean K0;
    public TLRPC.ChatFull K1;
    public int K2;
    public final rt L;
    public boolean L0;
    public boolean L1;
    public boolean L2;
    public final zq4 M;
    public final r24 M0;
    public int M1;
    public rda M2;
    public final rt N;
    public AnimatorSet N0;
    public final vr9 N1;
    public rda N2;
    public final zq4 O;
    public final wb O0;
    public boolean O1;
    public boolean O2;
    public final View P;
    public e24 P0;
    public int P1;
    public AnimatorSet P2;
    public final k24 Q;
    public boolean Q0;
    public boolean Q1;
    public v04 Q2;
    public final y14 R;
    public final int[] R0;
    public boolean R1;
    public final p04 R2;
    public final h24 S;
    public final ObjectAnimator[] S0;
    public g34 S1;
    public boolean S2;
    public final x24 T;
    public boolean T0;
    public float T1;
    public boolean T2;
    public v34 U;
    public q14 U0;
    public float U1;
    public final br4 V;
    public boolean V0;
    public float V1;
    public final x04 W;
    public boolean W0;
    public float W1;
    public String[] X0;
    public float X1;
    public final Drawable[] Y0;
    public boolean Y1;
    public final Drawable[] Z0;
    public final e Z1;
    public final qm0 a;
    public AnimatorSet a0;
    public final Drawable[] a1;
    public final ysb a2;
    public final qm0 b;
    public final lz6 b0;
    public final String[] b1;
    public final rsb b2;
    public int c;
    public final lz6 c0;
    public final int c1;
    public final rsb c2;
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
    public final mv3 g2;
    public final m14 h;
    public final z04 h0;
    public boolean h1;
    public final t14 h2;
    public final a14 i0;
    public TLRPC.TL_messages_stickerSet i1;
    public boolean i2;
    public final d34 j0;
    public ArrayList j1;
    public final boolean j2;
    public final c34 k0;
    public ArrayList k1;
    public final bs3 k2;
    public final f34 l0;
    public ArrayList l1;
    public final xr0 l2;
    public final HashMap m0;
    public ArrayList m1;
    public final e25 m2;
    public final FrameLayout n;
    public final t04 n0;
    public final ArrayList n1;
    public final k15 n2;
    public final c34 o0;
    public final ArrayList o1;
    public boolean o2;
    public final c14 p0;
    public final ArrayList p1;
    public boolean p2;
    public final f24 q0;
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
    public y24 u1;
    public int u2;
    public boolean v0;
    public long v1;
    public long v2;
    public final View w;
    public boolean w0;
    public boolean w1;
    public boolean w2;
    public final fz7 x;
    public boolean x0;
    public boolean x1;
    public boolean x2;
    public final n14 y;
    public final d14 y0;
    public final TLRPC.StickerSetCovered[] y1;
    public final Rect y2;
    public final p34 z0;
    public final LongSparseArray z1;
    public final GradientDrawable z2;

    public x34(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z5, final ysb ysbVar, boolean z6, boolean z7) {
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
        p04 p04Var;
        boolean z8;
        int i;
        x14 x14Var;
        boolean z9;
        Context context2;
        final ysb ysbVar2;
        e25 e25Var;
        ArrayList arrayList;
        k15 k15Var;
        h24 h24Var;
        int i2;
        int i3;
        boolean z10;
        h24 h24Var2;
        boolean z11;
        boolean z12;
        wl0 wl0Var;
        q53 q53Var = q53.h;
        this.a = new qm0(0, this, q53Var, 320L, false);
        this.b = new qm0(1, this, q53Var, 320L, false);
        this.c = 2;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        this.e = new ArrayList();
        this.d0 = true;
        this.l0 = new f34(this);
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
        int i4 = bgc.t0;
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
        this.g2 = new mv3(this, (byte) 2);
        this.h2 = new t14(this);
        this.i2 = true;
        k15 k15Var2 = new k15();
        this.n2 = k15Var2;
        this.r2 = -1.0f;
        this.t2 = -1;
        this.u2 = -1;
        this.v2 = -1L;
        this.w2 = false;
        this.x2 = true;
        this.y2 = new Rect();
        this.z2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.E2 = new qm0(0, new q04(this, (byte) 3), q53Var, 380L, true);
        this.R2 = new p04(this, (byte) 1);
        this.S2 = false;
        this.v0 = z5;
        this.Z1 = eVar;
        this.d2 = z;
        this.a2 = ysbVar;
        this.j2 = z7;
        e25 e25Var2 = new e25();
        this.m2 = e25Var2;
        e25Var2.a(y(ctb.d6));
        if (z6) {
            s(true);
        }
        yn2.o(y(ctb.Nl), 30);
        int M = gl.M(50.0f);
        this.c1 = M;
        this.e0 = z4;
        if (z7) {
            y = t(0.4f);
            y2 = t(0.8f);
        } else {
            y = y(ctb.Jf);
            y2 = y(ctb.Gf);
        }
        rsb V = ctb.V(context, 2131232762, y, y2);
        if (z7) {
            y3 = t(0.4f);
            y4 = t(0.8f);
        } else {
            y3 = y(ctb.Jf);
            y4 = y(ctb.Gf);
        }
        rsb V2 = ctb.V(context, 2131232759, y3, y4);
        if (z7) {
            y5 = t(0.4f);
            y6 = t(0.8f);
        } else {
            y5 = y(ctb.Jf);
            y6 = y(ctb.Gf);
        }
        this.Y0 = new Drawable[]{V, V2, ctb.V(context, 2131232763, y5, y6)};
        if (z7) {
            y7 = t(0.4f);
            y8 = t(0.8f);
        } else {
            y7 = y(ctb.Ef);
            y8 = y(ctb.Gf);
        }
        rsb V3 = ctb.V(context, 2131232133, y7, y8);
        if (z7) {
            y9 = t(0.4f);
            y10 = t(0.8f);
        } else {
            y9 = y(ctb.Ef);
            y10 = y(ctb.Gf);
        }
        rsb V4 = ctb.V(context, 2131231069, y9, y10);
        if (z7) {
            y11 = t(0.4f);
            y12 = t(0.8f);
        } else {
            y11 = y(ctb.Ef);
            y12 = y(ctb.Gf);
        }
        rsb V5 = ctb.V(context, 2131231072, y11, y12);
        if (z7) {
            y13 = t(0.4f);
            y14 = t(0.8f);
        } else {
            y13 = y(ctb.Ef);
            y14 = y(ctb.Gf);
        }
        rsb V6 = ctb.V(context, 2131231070, y13, y14);
        this.b2 = V6;
        int i5 = ctb.If;
        rsb V7 = ctb.V(context, 2131231071, y(i5), y(i5));
        this.c2 = V7;
        this.Z0 = new Drawable[]{V3, V4, V5, new LayerDrawable(new Drawable[]{V6, V7})};
        if (z7) {
            y15 = t(0.4f);
            y16 = t(0.8f);
        } else {
            y15 = y(ctb.Ef);
            y16 = y(ctb.Gf);
        }
        rsb V8 = ctb.V(context, 2131232133, y15, y16);
        if (z7) {
            y17 = t(0.4f);
            y18 = t(0.8f);
        } else {
            y17 = y(ctb.Ef);
            y18 = y(ctb.Gf);
        }
        this.a1 = new Drawable[]{V8, ctb.V(context, 2131232789, y17, y18)};
        this.b1 = new String[]{ve6.M0(2131751152, null), ve6.M0(2131751151, null), ve6.M0(2131751150, null), ve6.M0(2131751149, null), ve6.M0(2131751148, null), ve6.M0(2131751147, null), ve6.M0(2131751146, null), ve6.M0(2131751145, null)};
        this.K1 = chatFull;
        Paint paint = new Paint(1);
        this.t1 = paint;
        paint.setColor(y(ctb.Sf));
        xi xiVar = bnc.a;
        this.N1 = new vr9(gl.M(6.0f));
        x14 x14Var2 = new x14(this, context);
        this.K = x14Var2;
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.b = x14Var2;
        arrayList2.add(obj);
        if (z) {
            ov6.d0(i4).D(5);
            ov6.d0(i4).y();
            this.f2 = new PorterDuffColorFilter(y(ctb.Fi), PorterDuff.Mode.SRC_IN);
        }
        k24 k24Var = new k24(this, context);
        this.Q = k24Var;
        k15Var2.b(k24Var);
        fd3 fd3Var = new fd3();
        fd3Var.c = (short) 220;
        fd3Var.e = (short) 220;
        fd3Var.f = (short) 160;
        fd3Var.g = (short) 160;
        fd3Var.i = q53.g;
        k24Var.setItemAnimator(fd3Var);
        k24Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final x34 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b = r3;
                x34 x34Var = this.b;
                switch (b) {
                    case 0:
                        vx2 e = vx2.e();
                        k24 k24Var2 = x34Var.Q;
                        x34Var.getMeasuredHeight();
                        return e.i(motionEvent, k24Var2, null, x34Var.h2, ysbVar);
                    case 1:
                        return vx2.e().i(motionEvent, x34Var.i0, x34Var.n0, x34Var.h2, ysbVar);
                    default:
                        vx2 e2 = vx2.e();
                        f14 f14Var = x34Var.E0;
                        x34Var.getMeasuredHeight();
                        return e2.i(motionEvent, f14Var, x34Var.B0, x34Var.h2, ysbVar);
                }
            }
        });
        k24Var.setOnItemLongClickListener(new q04(this, (byte) 1));
        k24Var.setInstantClick(true);
        y14 y14Var = new y14(this);
        this.R = y14Var;
        k24Var.setLayoutManager(y14Var);
        k24Var.setTopGlowOffset(gl.M(38.0f));
        k24Var.setBottomGlowOffset(gl.M(36.0f));
        k24Var.setPadding(gl.M(5.0f), gl.M(36.0f), gl.M(5.0f), gl.M(44.0f));
        int i6 = ctb.zf;
        aub.l(k24Var, 21, i6, ysbVar);
        k24Var.setItemSelectorColorProvider(new et3((byte) 8));
        k24Var.setClipToPadding(false);
        y14Var.O = new z14(this);
        h24 h24Var3 = new h24(this);
        this.S = h24Var3;
        k24Var.setAdapter(h24Var3);
        k24Var.i(new jr(this, (byte) 5));
        this.T = new x24(this, context);
        x14Var2.addView(k24Var, uxe.c(-1.0f, -1));
        lz6 lz6Var = new lz6(k24Var, y14Var);
        this.c0 = lz6Var;
        lz6Var.r = new a24(this);
        k24Var.setOnScrollListener(new b24(this));
        if (eVar != null) {
            p04Var = new p04(this, (byte) 2);
            i = -1;
            x14Var = x14Var2;
            z9 = z7;
            context2 = context;
            ysbVar2 = ysbVar;
            e25Var = e25Var2;
            arrayList = arrayList2;
            k15Var = k15Var2;
            h24Var = h24Var3;
            i2 = i5;
            i3 = 5;
            z8 = z;
        } else {
            p04Var = null;
            z8 = z;
            i = -1;
            x14Var = x14Var2;
            z9 = z7;
            context2 = context;
            ysbVar2 = ysbVar;
            e25Var = e25Var2;
            arrayList = arrayList2;
            k15Var = k15Var2;
            h24Var = h24Var3;
            i2 = i5;
            i3 = 5;
        }
        c24 c24Var = new c24(this, context2, ysbVar2, z8, p04Var, z9);
        this.J = c24Var;
        if (z4) {
            x04 x04Var = new x04(this, context2);
            this.W = x04Var;
            x14Var.addView(x04Var, new FrameLayout.LayoutParams(i, gl.f1() + M));
            x04Var.d.setOnFocusChangeListener(new y04(this));
            br4 br4Var = new br4(context2, ysbVar2);
            this.V = br4Var;
            br4Var.setVisibility(8);
            br4Var.setOnBackClickListener(new View.OnClickListener(this) {
                public final x34 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    l34 l34Var;
                    byte b = r2;
                    x34 x34Var = this.b;
                    switch (b) {
                        case 0:
                            x24 x24Var = x34Var.T;
                            s24 s24Var = x24Var.c;
                            int childCount = s24Var.getChildCount();
                            for (int i7 = 0; i7 < childCount; i7++) {
                                ((ar4) s24Var.getChildAt(i7)).a(false, true);
                            }
                            x24Var.d = 0L;
                            x24Var.G.b.a(false, true);
                            x24Var.f();
                            return;
                        case 1:
                            s34 s34Var = x34Var.A0;
                            s24 s24Var2 = s34Var.c;
                            int childCount2 = s24Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((ar4) s24Var2.getChildAt(i8)).a(false, true);
                            }
                            s34Var.d = 0L;
                            s34Var.R.a.a(false, true);
                            s34Var.f();
                            return;
                        case 2:
                            y24 y24Var = x34Var.u1;
                            if (y24Var != null) {
                                y24Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = x34Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                l34Var = x34Var.W;
                            } else if (currentItem == 1) {
                                l34Var = x34Var.p0;
                            } else {
                                l34Var = x34Var.H0;
                            }
                            if (l34Var != null) {
                                j34 j34Var = l34Var.d;
                                j34Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                j34Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                j34Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            x14Var.addView(br4Var, new FrameLayout.LayoutParams(i, M));
        }
        if (Color.alpha(y(i6)) >= 255) {
            aub.h(i6, ysbVar2, c24Var);
        }
        h24Var.G(true);
        c24Var.p(getEmojipacks());
        x14Var.addView(c24Var, uxe.c(36.0f, i));
        View view = new View(context2);
        this.P = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i7 = ctb.Cf;
        aub.h(i7, ysbVar2, view);
        h24 h24Var4 = h24Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, gl.f1(), 51);
        layoutParams.topMargin = gl.M(36.0f);
        x14Var.addView(view, layoutParams);
        zq4 zq4Var = new zq4(context2, ysbVar2);
        this.M = zq4Var;
        rt rtVar = new rt(context2, ysbVar2, (byte) 15);
        this.L = rtVar;
        rtVar.setVisibility(8);
        rtVar.addView(zq4Var, uxe.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        x14Var.addView(rtVar, uxe.e(i, -2, 80));
        if (z2) {
            pz9 pz9Var = pz9.b;
            if (z3) {
                z04 z04Var = new z04(this, context2);
                this.h0 = z04Var;
                ?? obj2 = new Object();
                obj2.a = (byte) 1;
                obj2.b = z04Var;
                arrayList.add(obj2);
                a14 a14Var = new a14(this, context2);
                this.i0 = a14Var;
                k15Var.b(a14Var);
                a14Var.setClipToPadding(false);
                d34 d34Var = new d34(this);
                this.j0 = d34Var;
                a14Var.setLayoutManager(d34Var);
                a14Var.i(new b14(this));
                a14Var.setPadding(0, M, 0, gl.M(44.0f) + this.q2);
                ((bra) a14Var.getItemAnimator()).m = false;
                c34 c34Var = new c34(this, context2, true, Integer.MAX_VALUE);
                this.o0 = c34Var;
                a14Var.setAdapter(c34Var);
                this.k0 = new c34(this, context2, false, 0);
                a14Var.setOnScrollListener(new w34(this, 2));
                a14Var.setOnTouchListener(new View.OnTouchListener(this) {
                    public final x34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b = r3;
                        x34 x34Var = this.b;
                        switch (b) {
                            case 0:
                                vx2 e = vx2.e();
                                k24 k24Var2 = x34Var.Q;
                                x34Var.getMeasuredHeight();
                                return e.i(motionEvent, k24Var2, null, x34Var.h2, ysbVar2);
                            case 1:
                                return vx2.e().i(motionEvent, x34Var.i0, x34Var.n0, x34Var.h2, ysbVar2);
                            default:
                                vx2 e2 = vx2.e();
                                f14 f14Var = x34Var.E0;
                                x34Var.getMeasuredHeight();
                                return e2.i(motionEvent, f14Var, x34Var.B0, x34Var.h2, ysbVar2);
                        }
                    }
                });
                ?? r6 = new hb9(this) {
                    public final x34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void c(int i8, View view2) {
                        int i9;
                        String str;
                        byte b = r2;
                        x34 x34Var = this.b;
                        switch (b) {
                            case 0:
                                a14 a14Var2 = x34Var.i0;
                                c34 c34Var2 = x34Var.k0;
                                c34 c34Var3 = x34Var.o0;
                                if (x34Var.u1 != null) {
                                    c34Var3.getClass();
                                    ArrayList arrayList3 = c34Var3.y;
                                    if (a14Var2.getAdapter() == c34Var3) {
                                        if (i8 >= 0) {
                                            int i10 = c34Var3.I;
                                            if (i8 < i10) {
                                                x34Var.u1.u(view2, x34Var.j1.get(i8), null, "gif", true, 0, 0);
                                                return;
                                            }
                                            if (i10 > 0) {
                                                i9 = (i8 - i10) - 1;
                                            } else {
                                                i9 = i8;
                                            }
                                            if (i9 >= 0 && i9 < arrayList3.size()) {
                                                x34Var.u1.u(view2, arrayList3.get(i9), null, c34Var3.n, true, 0, 0);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (a14Var2.getAdapter() == c34Var2 && i8 >= 0 && i8 < c34Var2.y.size()) {
                                        x34Var.u1.u(view2, c34Var2.y.get(i8), c34Var2.x, c34Var2.n, true, 0, 0);
                                        x34Var.X();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                bc9 adapter = x34Var.E0.getAdapter();
                                s34 s34Var = x34Var.A0;
                                if (adapter == s34Var) {
                                    str = s34Var.O;
                                } else {
                                    str = null;
                                }
                                String str2 = str;
                                if (view2 instanceof x7b) {
                                    x7b x7bVar = (x7b) view2;
                                    if (x7bVar.getSticker() != null && a87.W3(x7bVar.getSticker()) && !bgc.h(k5.a(x34Var.d1).a).p()) {
                                        vx2.e().n(x7bVar);
                                        return;
                                    }
                                    vx2.e().k();
                                    if (!x7bVar.r) {
                                        x7bVar.r = true;
                                        x7bVar.n = 0.5f;
                                        x7bVar.y = 0L;
                                        w7b w7bVar = x7bVar.a;
                                        w7bVar.setAlpha(0.5f * x7bVar.I);
                                        w7bVar.invalidate();
                                        x7bVar.s = System.currentTimeMillis();
                                        x7bVar.invalidate();
                                        x34Var.u1.x(x7bVar, x7bVar.getSticker(), str2, x7bVar.getParentObject(), x7bVar.getSendAnimationData(), true, 0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                };
                this.n0 = r6;
                a14Var.setOnItemClickListener((hb9) r6);
                z04Var.addView(a14Var, uxe.c(-1.0f, -1));
                c14 c14Var = new c14(this, context2);
                this.p0 = c14Var;
                z04Var.addView(c14Var, new FrameLayout.LayoutParams(-1, gl.f1() + M));
                f24 f24Var = new f24(this, context2, ysbVar2);
                this.q0 = f24Var;
                f24Var.setType(pz9Var);
                f24Var.setUnderlineHeight(gl.f1());
                f24Var.setIndicatorColor(y(i2));
                f24Var.setUnderlineColor(y(i7));
                aub.h(i6, ysbVar2, f24Var);
                W();
                f24Var.setDelegate(new q04(this, (byte) 2));
                c34Var.F("", "", true, true, true);
            }
            d14 d14Var = new d14(this, context2, z5);
            this.y0 = d14Var;
            ov6.d0(i4).D(0);
            ov6.d0(i4).z();
            f14 f14Var = new f14(this, context2);
            this.E0 = f14Var;
            k15Var.b(f14Var);
            g14 g14Var = new g14(this);
            this.F0 = g14Var;
            f14Var.setLayoutManager(g14Var);
            g14Var.O = new h14(this);
            f14Var.setPadding(0, gl.M(36.0f), 0, gl.M(44.0f));
            f14Var.setClipToPadding(false);
            ?? obj3 = new Object();
            obj3.a = (byte) 2;
            obj3.b = d14Var;
            arrayList.add(obj3);
            this.A0 = new s34(this, context2);
            p34 p34Var = new p34(this, context2);
            this.z0 = p34Var;
            f14Var.setAdapter(p34Var);
            f14Var.setOnTouchListener(new View.OnTouchListener(this) {
                public final x34 b;

                {
                    this.b = this;
                }

                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b = r3;
                    x34 x34Var = this.b;
                    switch (b) {
                        case 0:
                            vx2 e = vx2.e();
                            k24 k24Var2 = x34Var.Q;
                            x34Var.getMeasuredHeight();
                            return e.i(motionEvent, k24Var2, null, x34Var.h2, ysbVar2);
                        case 1:
                            return vx2.e().i(motionEvent, x34Var.i0, x34Var.n0, x34Var.h2, ysbVar2);
                        default:
                            vx2 e2 = vx2.e();
                            f14 f14Var2 = x34Var.E0;
                            x34Var.getMeasuredHeight();
                            return e2.i(motionEvent, f14Var2, x34Var.B0, x34Var.h2, ysbVar2);
                    }
                }
            });
            ?? r4 = new hb9(this) {
                public final x34 b;

                {
                    this.b = this;
                }

                @Override
                public final void c(int i8, View view2) {
                    int i9;
                    String str;
                    byte b = r2;
                    x34 x34Var = this.b;
                    switch (b) {
                        case 0:
                            a14 a14Var2 = x34Var.i0;
                            c34 c34Var2 = x34Var.k0;
                            c34 c34Var3 = x34Var.o0;
                            if (x34Var.u1 != null) {
                                c34Var3.getClass();
                                ArrayList arrayList3 = c34Var3.y;
                                if (a14Var2.getAdapter() == c34Var3) {
                                    if (i8 >= 0) {
                                        int i10 = c34Var3.I;
                                        if (i8 < i10) {
                                            x34Var.u1.u(view2, x34Var.j1.get(i8), null, "gif", true, 0, 0);
                                            return;
                                        }
                                        if (i10 > 0) {
                                            i9 = (i8 - i10) - 1;
                                        } else {
                                            i9 = i8;
                                        }
                                        if (i9 >= 0 && i9 < arrayList3.size()) {
                                            x34Var.u1.u(view2, arrayList3.get(i9), null, c34Var3.n, true, 0, 0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (a14Var2.getAdapter() == c34Var2 && i8 >= 0 && i8 < c34Var2.y.size()) {
                                    x34Var.u1.u(view2, c34Var2.y.get(i8), c34Var2.x, c34Var2.n, true, 0, 0);
                                    x34Var.X();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        default:
                            bc9 adapter = x34Var.E0.getAdapter();
                            s34 s34Var = x34Var.A0;
                            if (adapter == s34Var) {
                                str = s34Var.O;
                            } else {
                                str = null;
                            }
                            String str2 = str;
                            if (view2 instanceof x7b) {
                                x7b x7bVar = (x7b) view2;
                                if (x7bVar.getSticker() != null && a87.W3(x7bVar.getSticker()) && !bgc.h(k5.a(x34Var.d1).a).p()) {
                                    vx2.e().n(x7bVar);
                                    return;
                                }
                                vx2.e().k();
                                if (!x7bVar.r) {
                                    x7bVar.r = true;
                                    x7bVar.n = 0.5f;
                                    x7bVar.y = 0L;
                                    w7b w7bVar = x7bVar.a;
                                    w7bVar.setAlpha(0.5f * x7bVar.I);
                                    w7bVar.invalidate();
                                    x7bVar.s = System.currentTimeMillis();
                                    x7bVar.invalidate();
                                    x34Var.u1.x(x7bVar, x7bVar.getSticker(), str2, x7bVar.getParentObject(), x7bVar.getSendAnimationData(), true, 0);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            this.B0 = r4;
            f14Var.setOnItemClickListener((hb9) r4);
            aub.l(f14Var, 21, i6, ysbVar2);
            d14Var.addView(f14Var);
            this.b0 = new lz6(f14Var, g14Var);
            j14 j14Var = new j14(this, context2);
            this.H0 = j14Var;
            d14Var.addView(j14Var, new FrameLayout.LayoutParams(-1, gl.f1() + M));
            br4 br4Var2 = new br4(context2, ysbVar2);
            this.I0 = br4Var2;
            br4Var2.setVisibility(8);
            br4Var2.setOnBackClickListener(new View.OnClickListener(this) {
                public final x34 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    l34 l34Var;
                    byte b = r2;
                    x34 x34Var = this.b;
                    switch (b) {
                        case 0:
                            x24 x24Var = x34Var.T;
                            s24 s24Var = x24Var.c;
                            int childCount = s24Var.getChildCount();
                            for (int i72 = 0; i72 < childCount; i72++) {
                                ((ar4) s24Var.getChildAt(i72)).a(false, true);
                            }
                            x24Var.d = 0L;
                            x24Var.G.b.a(false, true);
                            x24Var.f();
                            return;
                        case 1:
                            s34 s34Var = x34Var.A0;
                            s24 s24Var2 = s34Var.c;
                            int childCount2 = s24Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((ar4) s24Var2.getChildAt(i8)).a(false, true);
                            }
                            s34Var.d = 0L;
                            s34Var.R.a.a(false, true);
                            s34Var.f();
                            return;
                        case 2:
                            y24 y24Var = x34Var.u1;
                            if (y24Var != null) {
                                y24Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = x34Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                l34Var = x34Var.W;
                            } else if (currentItem == 1) {
                                l34Var = x34Var.p0;
                            } else {
                                l34Var = x34Var.H0;
                            }
                            if (l34Var != null) {
                                j34 j34Var = l34Var.d;
                                j34Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                j34Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                j34Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            d14Var.addView(br4Var2, new FrameLayout.LayoutParams(-1, M));
            z10 = z5;
            k14 k14Var = new k14(this, context2, ysbVar2, eVar, z10);
            this.C0 = k14Var;
            k14Var.setDragEnabled(true);
            k14Var.setWillNotDraw(false);
            k14Var.setType(pz9Var);
            k14Var.setUnderlineHeight(f14Var.canScrollVertically(-1) ? gl.f1() : 0);
            k14Var.setIndicatorColor(y(i2));
            k14Var.setUnderlineColor(y(i7));
            if (viewGroup != null && z10) {
                l14 l14Var = new l14(this, context2);
                this.D0 = l14Var;
                l14Var.addView(k14Var, uxe.e(-1, 36, 51));
                viewGroup.addView(l14Var, uxe.c(-2.0f, -1));
            } else {
                d14Var.addView(k14Var, uxe.e(-1, 36, 51));
            }
            Y(true);
            k14Var.setDelegate(new q04(this, (byte) 4));
            f14Var.setOnScrollListener(new w34(this, 0));
            zq4 zq4Var2 = new zq4(context2, ysbVar2);
            this.O = zq4Var2;
            rt rtVar2 = new rt(context2, ysbVar2, (byte) 15);
            this.N = rtVar2;
            rtVar2.setVisibility(8);
            rtVar2.addView(zq4Var2, uxe.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            d14Var.addView(rtVar2, uxe.e(-1, -2, 80));
        } else {
            z10 = z5;
        }
        this.e.clear();
        this.e.addAll(this.d);
        m14 m14Var = new m14(this, context2);
        this.h = m14Var;
        m14Var.b(new c15(k15Var, m14Var));
        m14Var.setOverScrollMode(2);
        r24 r24Var = new r24(this);
        this.M0 = r24Var;
        m14Var.setAdapter(r24Var);
        n14 n14Var = new n14(this, context2);
        this.y = n14Var;
        n14Var.setHapticFeedbackEnabled(true);
        n14Var.setImageResource(2131232758);
        int t = z7 ? t(0.6f) : y(ctb.Jf);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n14Var.setColorFilter(new PorterDuffColorFilter(t, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        n14Var.setScaleType(scaleType);
        n14Var.setContentDescription(ve6.M0(2131754916, null));
        n14Var.setFocusable(true);
        n14Var.setOnClickListener(new Object());
        f4f.a(n14Var);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, uxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (gl.f1() / gl.p) + 40.0f));
        } else {
            addView(frameLayout, uxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.s = frameLayout2;
        addView(frameLayout2, uxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n = frameLayout3;
        View view2 = new View(context2);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, gl.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, uxe.e(-1, 48, 80));
            frameLayout3.addView(n14Var, uxe.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context2);
                this.E = imageView;
                imageView.setImageResource(2131232761);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : y(ctb.Jf), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(ve6.M0(2131745215, null));
                f4f.a(imageView);
                frameLayout3.addView(imageView, uxe.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final x34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view22) {
                        l34 l34Var;
                        byte b = r2;
                        x34 x34Var = this.b;
                        switch (b) {
                            case 0:
                                x24 x24Var = x34Var.T;
                                s24 s24Var = x24Var.c;
                                int childCount = s24Var.getChildCount();
                                for (int i72 = 0; i72 < childCount; i72++) {
                                    ((ar4) s24Var.getChildAt(i72)).a(false, true);
                                }
                                x24Var.d = 0L;
                                x24Var.G.b.a(false, true);
                                x24Var.f();
                                return;
                            case 1:
                                s34 s34Var = x34Var.A0;
                                s24 s24Var2 = s34Var.c;
                                int childCount2 = s24Var2.getChildCount();
                                for (int i8 = 0; i8 < childCount2; i8++) {
                                    ((ar4) s24Var2.getChildAt(i8)).a(false, true);
                                }
                                s34Var.d = 0L;
                                s34Var.R.a.a(false, true);
                                s34Var.f();
                                return;
                            case 2:
                                y24 y24Var = x34Var.u1;
                                if (y24Var != null) {
                                    y24Var.v();
                                    return;
                                }
                                return;
                            default:
                                int currentItem = x34Var.h.getCurrentItem();
                                if (currentItem == 0) {
                                    l34Var = x34Var.W;
                                } else if (currentItem == 1) {
                                    l34Var = x34Var.p0;
                                } else {
                                    l34Var = x34Var.H0;
                                }
                                if (l34Var != null) {
                                    j34 j34Var = l34Var.d;
                                    j34Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    j34Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    j34Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            fz7 fz7Var = new fz7(context2, ysbVar2);
            this.x = fz7Var;
            fz7Var.setViewPager(m14Var);
            fz7Var.setShouldExpand(false);
            fz7Var.setIndicatorHeight(gl.M(3.0f));
            fz7Var.setIndicatorColor(yn2.o(y(ctb.Gf), 20));
            fz7Var.setUnderlineHeight(0);
            fz7Var.setTabPaddingLeftRight(gl.M(11.0f));
            fz7Var.setPadding(gl.M(4.0f), gl.M(11.0f), gl.M(4.0f), gl.M(11.0f));
            frameLayout3.addView(fz7Var, uxe.e(-2, 48, 81));
            fz7Var.setOnPageChangeListener(new p14(this, z10));
            ImageView imageView2 = new ImageView(context2);
            this.F = imageView2;
            imageView2.setImageResource(2131232760);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : y(ctb.Jf), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(ve6.M0(2131745556, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, uxe.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            imageView2.setOnClickListener(new View.OnClickListener(this) {
                public final x34 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view22) {
                    l34 l34Var;
                    byte b = r2;
                    x34 x34Var = this.b;
                    switch (b) {
                        case 0:
                            x24 x24Var = x34Var.T;
                            s24 s24Var = x24Var.c;
                            int childCount = s24Var.getChildCount();
                            for (int i72 = 0; i72 < childCount; i72++) {
                                ((ar4) s24Var.getChildAt(i72)).a(false, true);
                            }
                            x24Var.d = 0L;
                            x24Var.G.b.a(false, true);
                            x24Var.f();
                            return;
                        case 1:
                            s34 s34Var = x34Var.A0;
                            s24 s24Var2 = s34Var.c;
                            int childCount2 = s24Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((ar4) s24Var2.getChildAt(i8)).a(false, true);
                            }
                            s34Var.d = 0L;
                            s34Var.R.a.a(false, true);
                            s34Var.f();
                            return;
                        case 2:
                            y24 y24Var = x34Var.u1;
                            if (y24Var != null) {
                                y24Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = x34Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                l34Var = x34Var.W;
                            } else if (currentItem == 1) {
                                l34Var = x34Var.p0;
                            } else {
                                l34Var = x34Var.H0;
                            }
                            if (l34Var != null) {
                                j34 j34Var = l34Var.d;
                                j34Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                j34Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                j34Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            addView(frameLayout3, uxe.d(56, 48.0f, (ve6.a0 ? 3 : i3) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            rf0 h0 = ctb.h0(gl.M(56.0f), y(i6), y(i6));
            f4f.a(n14Var);
            n14Var.setPadding(0, 0, gl.M(2.0f), 0);
            n14Var.setBackground(h0);
            n14Var.setContentDescription(ve6.M0(2131754916, null));
            n14Var.setFocusable(true);
            frameLayout3.addView(n14Var, uxe.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(m14Var, 0, uxe.e(-1, -1, 51));
        wb wbVar = new wb(context2, (byte) 18);
        this.O0 = wbVar;
        int M2 = gl.M(6.0f);
        int i8 = ctb.hg;
        ShapeDrawable b0 = ctb.b0(M2, y(i8));
        wtb M3 = aub.M(i8);
        wbVar.setBackground(b0);
        aub.j(wbVar, b0, M3, null, ysbVar2);
        aub.X(wbVar, ctb.gg, ysbVar2);
        wbVar.setPadding(gl.M(12.0f), gl.M(7.0f), gl.M(12.0f), gl.M(7.0f));
        char c = 16;
        wbVar.setGravity(16);
        wbVar.setTextSize(1, 14.0f);
        wbVar.setVisibility(4);
        addView(wbVar, uxe.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.D1 = gl.M(gl.P1() ? 40.0f : 32.0f);
        Field field = ly3.f;
        ly3 ly3Var = new ly3(new ky3(context2, ysbVar2));
        Field field2 = ly3.f;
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
            ly3.f = field2;
        }
        if (field2 != null) {
            try {
                ly3Var.a = (ViewTreeObserver.OnScrollChangedListener) field2.get(ly3Var);
                ly3.f.set(ly3Var, ly3.g);
            } catch (Exception unused3) {
                ly3Var.a = null;
            }
        }
        this.C1 = ly3Var;
        ly3Var.c.setOnSelectionUpdateListener(new o92(this, (byte) 24));
        this.B1 = fg7.d1().getInt("selected_page", 0);
        HashMap hashMap = zw3.h;
        if (!zw3.k) {
            zw3.k = true;
            SharedPreferences d1 = fg7.d1();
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
                    zw3.r();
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
                        String[] strArr2 = zw3.o;
                        if (i13 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i13], Integer.valueOf(strArr2.length - i13));
                        i13++;
                    }
                    d1.edit().putBoolean("filled_default", true).commit();
                    zw3.r();
                }
                zw3.s();
            } catch (Exception e) {
                ae4.g(e, true);
            }
            try {
                String string3 = d1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        zw3.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z12 = true;
                ae4.g(e2, true);
                h24Var2 = h24Var4;
                z11 = false;
            }
        }
        h24Var2 = h24Var4;
        z11 = false;
        z12 = true;
        h24Var2.F(z11);
        I(z12, z2, z3, z11);
        if (Build.VERSION.SDK_INT >= 31) {
            bs3 bs3Var = new bs3(z11);
            this.k2 = bs3Var;
            k15Var.a(bs3Var);
            h25 h25Var = new h25(null);
            h25Var.f = e25Var;
            h25Var.d = bs3Var;
            h25Var.e = -2;
            wl0Var = new wl0(h25Var, h25Var, h25Var);
            wl0Var.k = true;
            int M4 = gl.M(mb6.e(262144) ? 8.0f : 48.0f);
            wl0Var.d = M4;
            wl0Var.e = M4;
            wl0Var.j = k15Var;
        } else {
            e25 e25Var3 = e25Var;
            wl0Var = new wl0(e25Var3, e25Var3, e25Var3);
            wl0Var.j = k15Var;
            this.k2 = null;
        }
        this.l2 = new xr0(this, (byte) 4);
        setBlurredBackgroundDrawableFactory(wl0Var);
        k15Var.i(this);
        k15Var.a = new q04(this, (byte) 0);
    }

    public static String c(String str, String str2) {
        String str3;
        String str4;
        boolean z = true;
        if (ms2.c(str) != null) {
            if (ms2.c(str) == null) {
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
        if (zw3.b(str)) {
            str = et2.m(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = et2.m(2, 0, str);
        } else if (length > 3 && str.charAt(str.length() - 3) == 8205) {
            str3 = str.substring(str.length() - 3);
            str = et2.m(3, 0, str);
        } else {
            str3 = null;
        }
        String i = m00.i(str, str2);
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
        rda rdaVar = this.M2;
        if (rdaVar != null) {
            rdaVar.a();
            this.M2 = null;
        }
        rda rdaVar2 = this.N2;
        if (rdaVar2 != null) {
            rdaVar2.a();
            this.N2 = null;
            this.O2 = false;
        }
    }

    public final void B(boolean z, boolean z2) {
        k34 k34Var;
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
        m14 m14Var = this.h;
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
                if (m14Var.getCurrentItem() != 2) {
                    m14Var.x(2, false);
                }
                k14 k14Var = this.C0;
                if (k14Var != null) {
                    this.T0 = true;
                    int i3 = this.H1;
                    if (i3 >= 0) {
                        k14Var.m(i3);
                    } else {
                        int i4 = this.G1;
                        if (i4 >= 0) {
                            k14Var.m(i4);
                        } else {
                            k14Var.m(this.F1);
                        }
                    }
                    this.T0 = false;
                    this.F0.g1(0, 0);
                }
            } else if (i2 == 2) {
                L(false, false);
                Q(false, false);
                if (m14Var.getCurrentItem() != 1) {
                    m14Var.x(1, false);
                }
                f24 f24Var = this.q0;
                if (f24Var != null) {
                    f24Var.m(0);
                }
                c14 c14Var = this.p0;
                if (c14Var != null && (k34Var = c14Var.r) != null) {
                    k34Var.O1(null);
                }
            }
        } else {
            L(true, false);
            Q(false, false);
            if (m14Var.getCurrentItem() != 0) {
                m14Var.x(0, !z);
            }
            if (z2) {
                gl.e3(new p04(this, (byte) 3), 350L);
            }
        }
        M(true);
    }

    public final void C() {
        p34 p34Var = this.z0;
        if (p34Var != null) {
            p34Var.f();
        }
        s34 s34Var = this.A0;
        if (s34Var != null) {
            s34Var.f();
        }
        if (vx2.e().E) {
            vx2.e().b();
        }
        vx2.e().k();
    }

    public final void E(int i) {
        y24 y24Var = this.u1;
        if ((y24Var != null && y24Var.z()) || i == 0) {
            return;
        }
        HorizontalScrollView x = x(i);
        this.R0[i] = 0;
        x.setTranslationY(0.0f);
    }

    public final void F(int i, int i2) {
        y14 y14Var = this.R;
        View m = y14Var.m(i);
        int K0 = y14Var.K0();
        int i3 = 1;
        if ((m == null && Math.abs(i - K0) > y14Var.J * 9.0f) || !vja.c()) {
            if (y14Var.K0() < i) {
                i3 = 0;
            }
            lz6 lz6Var = this.c0;
            lz6Var.b = i3;
            lz6Var.n(i, i2, false, false);
            return;
        }
        this.K0 = true;
        kx3 kx3Var = new kx3((byte) 1, this.Q.getContext(), this);
        kx3Var.a = i;
        kx3Var.p = i2;
        y14Var.v0(kx3Var);
    }

    public final void G(int i, int i2) {
        g14 g14Var = this.F0;
        View m = g14Var.m(i);
        int K0 = g14Var.K0();
        int i3 = 1;
        if (m == null && Math.abs(i - K0) > 40) {
            if (g14Var.K0() < i) {
                i3 = 0;
            }
            lz6 lz6Var = this.b0;
            lz6Var.b = i3;
            lz6Var.n(i, i2, false, false);
            return;
        }
        this.K0 = true;
        this.E0.C0(i);
    }

    public final void H(g34 g34Var, String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        y24 y24Var;
        p31 p31Var;
        if (g34Var != null) {
            if (g34Var.getSpan() != null) {
                if (this.u1 != null) {
                    long j = g34Var.getSpan().documentId;
                    TLRPC.Document document = g34Var.getSpan().document;
                    l24 l24Var = g34Var.e;
                    if (l24Var != null && l24Var.i) {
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
                            l24 l24Var2 = (l24) arrayList.get(i);
                            int i2 = 0;
                            while (true) {
                                ArrayList arrayList2 = l24Var2.c;
                                if (arrayList2 != null && i2 < arrayList2.size()) {
                                    if (((TLRPC.Document) l24Var2.c.get(i2)).id == j) {
                                        document = (TLRPC.Document) l24Var2.c.get(i2);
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
                        document = vl.e(i3, j);
                    }
                    if (document != null) {
                        str4 = a87.U(document);
                    } else {
                        str4 = null;
                    }
                    if (!a87.m3(document) && !bgc.h(i3).p() && (((y24Var = this.u1) == null || !y24Var.h()) && !this.V0 && !z)) {
                        M(false);
                        e eVar = this.Z1;
                        if (eVar != null) {
                            p31Var = p31.b0(eVar);
                        } else {
                            p31Var = new p31(this.r, this.a2);
                        }
                        if (!this.i2 && eVar != null) {
                            p31Var.K(2131624187, gl.T2(ve6.M0(2131743510, null)), ve6.M0(2131747536, null), new p04(this, (byte) 5)).j();
                        } else {
                            p31Var.r(document, gl.T2(ve6.M0(2131743511, null)), ve6.M0(2131746754, null), new p04(this, (byte) 4)).j();
                        }
                        this.i2 = !this.i2;
                        return;
                    }
                    this.D2 = SystemClock.elapsedRealtime();
                    M(true);
                    d("animated_" + j);
                    this.u1.w(j, document, str4, g34Var.c);
                    return;
                }
                return;
            }
            this.D2 = SystemClock.elapsedRealtime();
            M(true);
            if (str != null) {
                str2 = str;
            } else {
                str2 = (String) g34Var.getTag();
            }
            new SpannableStringBuilder().append((CharSequence) str2);
            if (str == null) {
                if (!g34Var.c && (str3 = (String) zw3.j.get(str2)) != null) {
                    str2 = c(str2, str3);
                }
                d(str2);
                y24 y24Var2 = this.u1;
                if (y24Var2 != null) {
                    y24Var2.m(zw3.c(str2));
                    return;
                }
                return;
            }
            y24 y24Var3 = this.u1;
            if (y24Var3 != null) {
                y24Var3.m(zw3.c(str));
            }
        }
    }

    public final void I(boolean z, boolean z2, boolean z3, boolean z4) {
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
        fz7 fz7Var = this.x;
        if (fz7Var != null) {
            if (arrayList.size() > 1) {
                z5 = true;
            }
            gl.U3(fz7Var, z5, 1.0f, true, z4);
        }
        m14 m14Var = this.h;
        if (m14Var != null) {
            m14Var.setAdapter(null);
            m14Var.setAdapter(this.M0);
            if (fz7Var != null) {
                fz7Var.setViewPager(m14Var);
            }
        }
    }

    public final void J(final zq4 zq4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        s34 s34Var;
        x24 x24Var;
        if (stickerSet != null) {
            if (!z || (x24Var = this.T) == null || x24Var.d == stickerSet.id) {
                if (!z && (s34Var = this.A0) != null && s34Var.d != stickerSet.id) {
                    return;
                }
                final boolean D0 = ov6.d0(this.d1).D0(stickerSet.id, true);
                boolean z3 = stickerSet.masks;
                if (D0) {
                    if (z3) {
                        G = ve6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                    } else {
                        boolean z4 = stickerSet.emojis;
                        int i = stickerSet.count;
                        if (z4) {
                            G = ve6.G(i, "RemoveManyEmojiCount", new Object[0]);
                        } else {
                            G = ve6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    }
                } else if (z3) {
                    G = ve6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                } else {
                    boolean z5 = stickerSet.emojis;
                    int i2 = stickerSet.count;
                    if (z5) {
                        G = ve6.G(i2, "AddManyEmojiCount", new Object[0]);
                    } else {
                        G = ve6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                }
                zq4Var.i(G, z2, true);
                zq4Var.m0.a(!D0, z2);
                zq4Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        int i3;
                        x34 x34Var = x34.this;
                        ov6 d0 = ov6.d0(x34Var.d1);
                        Context context = x34Var.getContext();
                        if (D0) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        int i4 = i3;
                        e eVar = x34Var.Z1;
                        FrameLayout frameLayout = x34Var.s;
                        zq4 zq4Var2 = zq4Var;
                        TLObject tLObject2 = tLObject;
                        TLRPC.StickerSet stickerSet2 = stickerSet;
                        TLRPC.Document document2 = document;
                        boolean z6 = z;
                        d0.j2(context, tLObject2, document2, i4, eVar, frameLayout, false, true, new tba(x34Var, zq4Var2, tLObject2, stickerSet2, document2, z6), false);
                        x34Var.J(zq4Var2, tLObject2, stickerSet2, document2, z6, true);
                    }
                });
            }
        }
    }

    public final void K(long j, boolean z, boolean z2) {
        int i;
        View childAt;
        float f;
        fz7 fz7Var = this.x;
        if (fz7Var != null) {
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
            LinearLayout linearLayout = fz7Var.d;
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
                m14 m14Var = this.h;
                int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (z2) {
                    if (i2 != 0 && m14Var.getCurrentItem() != 0) {
                        L(true, true);
                        Q(false, true);
                        m14Var.x(0, false);
                    }
                } else if (i2 != 0 && m14Var.getCurrentItem() != 1) {
                    L(false, true);
                    Q(false, true);
                    m14Var.x(1, false);
                }
            }
        }
    }

    public final void L(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        n14 n14Var = this.y;
        Object tag = n14Var.getTag();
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
            n14Var.setTag(num);
            int i = 0;
            float f5 = 0.0f;
            if (z2) {
                if (z) {
                    n14Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.G = animatorSet2;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(n14Var, View.ALPHA, f3);
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(n14Var, View.SCALE_X, f4);
                if (z) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(n14Var, View.SCALE_Y, f5));
                this.G.setDuration(200L);
                this.G.setInterpolator(q53.g);
                this.G.addListener(new u14(this, z, (byte) 0));
                this.G.start();
                return;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            n14Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            n14Var.setScaleX(f2);
            if (z) {
                f5 = 1.0f;
            }
            n14Var.setScaleY(f5);
            if (!z) {
                i = 4;
            }
            n14Var.setVisibility(i);
        }
    }

    public final void M(boolean z) {
        Integer num;
        this.I = 0.0f;
        y24 y24Var = this.u1;
        if (y24Var != null && y24Var.z()) {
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
            this.a0.setInterpolator(q53.g);
            this.a0.addListener(new rh2(this, (byte) 19));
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
            s85 u = u(i);
            int K0 = u.K0();
            if (z) {
                if (K0 == 1 || K0 == 2) {
                    u.m0(0);
                    E(i);
                }
            } else if (K0 == 0) {
                u.g1(0, 0);
            }
        }
    }

    public final void P(boolean z, boolean z2, boolean z3) {
        float f;
        float translationY;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.Chat M0 = fg7.s1(this.d1).M0(Long.valueOf(this.v1));
        if (M0 != null) {
            wb wbVar = this.O0;
            if (z) {
                if (!ae2.N(M0) && (tL_chatBannedRights = M0.default_banned_rights) != null && (tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    e eVar = this.Z1;
                    if (!(eVar instanceof ov1) || !((ov1) eVar).U4()) {
                        if (z2) {
                            wbVar.setText(ve6.M0(2131749309, null));
                        } else if (z3) {
                            wbVar.setText(ve6.M0(2131749308, null));
                        } else {
                            wbVar.setText(ve6.M0(2131749302, null));
                        }
                    } else {
                        return;
                    }
                } else {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = M0.banned_rights;
                    if (tL_chatBannedRights2 == null) {
                        return;
                    }
                    if (gl.C1(tL_chatBannedRights2)) {
                        if (z2) {
                            wbVar.setText(ve6.M0(2131753928, null));
                        } else if (z3) {
                            wbVar.setText(ve6.M0(2131753954, null));
                        } else {
                            wbVar.setText(ve6.M0(2131753919, null));
                        }
                    } else {
                        if (z2) {
                            wbVar.setText(ve6.a0("AttachPlainRestricted", null, 2131753929, ve6.v(M0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = M0.banned_rights;
                        if (z3) {
                            wbVar.setText(ve6.a0("AttachGifRestricted", null, 2131753955, ve6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            wbVar.setText(ve6.a0("AttachStickersRestricted", null, 2131753920, ve6.v(tL_chatBannedRights3.until_date)));
                        }
                    }
                }
                wbVar.setVisibility(0);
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
                f = wbVar.getAlpha();
            } else {
                f = 1.0f;
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wbVar, View.ALPHA, f, f3);
            if (z) {
                translationY = gl.M(12.0f);
            } else {
                translationY = wbVar.getTranslationY();
                f2 = gl.M(12.0f);
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(wbVar, View.TRANSLATION_Y, translationY, f2));
            v04 v04Var = this.Q2;
            if (v04Var != null) {
                gl.r(v04Var);
            }
            if (z) {
                v04 v04Var2 = new v04(this, z2, z3, (byte) 0);
                this.Q2 = v04Var2;
                gl.e3(v04Var2, 3500L);
            }
            this.P2.setDuration(320L);
            this.P2.setInterpolator(q53.h);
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
                this.H.setInterpolator(q53.g);
                this.H.addListener(new u14(this, z, (byte) 1));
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
        a14 a14Var = this.i0;
        if (a14Var != null) {
            int childCount = a14Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = a14Var.getChildAt(i);
                if (childAt instanceof zx2) {
                    ImageReceiver photoImage = ((zx2) childAt).getPhotoImage();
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
            if ((!gl.E && ((eVar = this.Z1) == null || !eVar.isInBubbleMode())) || this.W0) {
                M = view.getHeight();
            } else {
                M = gl.M(1.0f);
            }
            float f2 = f - M;
            int i = (this.r2 > 0.0f ? 1 : (this.r2 == 0.0f ? 0 : -1));
            FrameLayout frameLayout = this.n;
            if (i >= 0) {
                f2 += getMeasuredHeight() - this.r2;
            } else if (frameLayout.getTop() - f2 < 0.0f || !this.x2) {
                f2 = 0.0f;
            }
            float V1 = (-f2) + gl.V1(this.E2.e, gl.M(50.0f), -this.q2);
            frameLayout.setTranslationY(V1);
            if (this.e0) {
                this.r.setTranslationY(V1);
            }
        }
    }

    public final void T() {
        l34 l34Var;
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
        d04 d04Var;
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
        } else if (!gl.E && !this.O1) {
            int i = ctb.zf;
            setBackgroundColor(y(i));
            if (this.e0) {
                view.setBackgroundColor(y(i));
            }
        } else {
            Drawable background = getBackground();
            int y16 = y(ctb.zf);
            if (background != null && (background != this.G2 || y16 != this.H2)) {
                this.G2 = background;
                this.H2 = y16;
                background.setColorFilter(new PorterDuffColorFilter(y16, PorterDuff.Mode.MULTIPLY));
            }
        }
        c24 c24Var = this.J;
        if (c24Var != null) {
            if (this.v0) {
                c24Var.setBackgroundColor(y(ctb.zf));
                this.P.setBackgroundColor(y(ctb.Cf));
            } else {
                c24Var.setBackground(null);
            }
        }
        ly3 ly3Var = this.C1;
        if (ly3Var != null) {
            ly3Var.c.a();
        }
        int i2 = 0;
        while (true) {
            l34Var = this.W;
            z = this.j2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                l34Var = this.H0;
            } else if (i2 != 1) {
                l34Var = this.p0;
            }
            if (l34Var != null) {
                j34 j34Var = l34Var.d;
                FrameLayout frameLayout = l34Var.n;
                boolean z4 = this.v0;
                View view2 = l34Var.f;
                if (z4) {
                    view2.setBackgroundColor(y(ctb.zf));
                } else {
                    view2.setBackground(null);
                }
                l34Var.e.setBackgroundColor(y(ctb.Cf));
                x0a x0aVar = l34Var.c;
                if (z) {
                    y12 = t(0.4f);
                } else {
                    y12 = y(ctb.Bf);
                }
                x0aVar.a(y12);
                Drawable background2 = frameLayout.getBackground();
                if (z) {
                    y13 = t(0.06f);
                } else {
                    y13 = y(ctb.Af);
                }
                ctb.A1(y13, background2);
                frameLayout.invalidate();
                if (z) {
                    y14 = t(0.45f);
                } else {
                    y14 = y(ctb.Bf);
                }
                j34Var.setHintTextColor(y14);
                if (z) {
                    y15 = t(0.8f);
                } else {
                    y15 = y(ctb.G6);
                }
                j34Var.setTextColor(y15);
            }
            i2++;
        }
        Paint paint = this.t1;
        if (paint != null) {
            paint.setColor(y(ctb.Sf));
        }
        k24 k24Var = this.Q;
        if (k24Var != null) {
            k24Var.setGlowColor(y(ctb.zf));
        }
        f14 f14Var = this.E0;
        if (f14Var != null) {
            f14Var.setGlowColor(y(ctb.zf));
        }
        k14 k14Var = this.C0;
        if (k14Var != null) {
            k14Var.setIndicatorColor(y(ctb.If));
            k14Var.setUnderlineColor(y(ctb.Cf));
            if (this.v0) {
                k14Var.setBackgroundColor(y(ctb.zf));
            } else {
                k14Var.setBackground(null);
            }
        }
        f24 f24Var = this.q0;
        if (f24Var != null) {
            f24Var.setIndicatorColor(y(ctb.If));
            f24Var.setUnderlineColor(y(ctb.Cf));
            if (this.v0) {
                f24Var.setBackgroundColor(y(ctb.zf));
            } else {
                f24Var.setBackground(null);
            }
        }
        if (z) {
            y = t(0.6f);
        } else {
            y = y(ctb.Jf);
        }
        if (y != this.I2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.I2 = y;
        n14 n14Var = this.y;
        if (n14Var != null) {
            if (z2) {
                n14Var.setColorFilter(new PorterDuffColorFilter(y, PorterDuff.Mode.MULTIPLY));
            }
            if (l34Var == null) {
                Drawable background3 = n14Var.getBackground();
                int i3 = ctb.zf;
                ctb.F1(background3, y(i3), false);
                ctb.F1(n14Var.getBackground(), y(i3), true);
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
        wb wbVar = this.O0;
        if (wbVar != null) {
            if (wbVar.getBackground() instanceof ShapeDrawable) {
                ((ShapeDrawable) wbVar.getBackground()).getPaint().setColor(y(ctb.hg));
                wbVar.invalidate();
            }
            wbVar.setTextColor(y(ctb.gg));
        }
        c34 c34Var = this.k0;
        if (c34Var != null) {
            e34 e34Var = c34Var.e;
            int i4 = ctb.Df;
            int y17 = y(i4);
            if (y17 != this.J2) {
                this.J2 = y17;
                e34Var.a.setColorFilter(new PorterDuffColorFilter(y17, PorterDuff.Mode.MULTIPLY));
            }
            e34Var.b.setTextColor(y(i4));
            e34Var.c.setProgressColor(y(ctb.h6));
        }
        int y18 = y(ctb.Fi);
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
                y10 = t(0.4f);
            } else {
                y10 = y(ctb.Ff);
            }
            ctb.C1(drawable, y10, false);
            Drawable drawable2 = drawableArr[i5];
            if (z) {
                y11 = t(0.8f);
            } else {
                y11 = y(ctb.Gf);
            }
            ctb.C1(drawable2, y11, true);
            i5++;
        }
        if (c24Var != null && (d04Var = c24Var.y) != null) {
            d04Var.d();
        }
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr2 = this.Z0;
            if (i6 >= drawableArr2.length) {
                break;
            }
            Drawable drawable3 = drawableArr2[i6];
            if (z) {
                y8 = t(0.4f);
            } else {
                y8 = y(ctb.Ef);
            }
            ctb.C1(drawable3, y8, false);
            Drawable drawable4 = drawableArr2[i6];
            if (z) {
                y9 = t(0.8f);
            } else {
                y9 = y(ctb.Gf);
            }
            ctb.C1(drawable4, y9, true);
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
                y6 = t(0.4f);
            } else {
                y6 = y(ctb.Ef);
            }
            ctb.C1(drawable5, y6, false);
            Drawable drawable6 = drawableArr3[i7];
            if (z) {
                y7 = t(0.8f);
            } else {
                y7 = y(ctb.Gf);
            }
            ctb.C1(drawable6, y7, true);
            i7++;
        }
        rsb rsbVar = this.b2;
        if (rsbVar != null) {
            if (z) {
                y4 = t(0.4f);
            } else {
                y4 = y(ctb.Ff);
            }
            ctb.C1(rsbVar, y4, false);
            if (z) {
                y5 = t(0.8f);
            } else {
                y5 = y(ctb.Gf);
            }
            ctb.C1(rsbVar, y5, true);
        }
        rsb rsbVar2 = this.c2;
        if (rsbVar2 != null) {
            if (z) {
                y2 = t(0.4f);
            } else {
                y2 = y(ctb.If);
            }
            ctb.C1(rsbVar2, y2, false);
            if (z) {
                y3 = t(0.8f);
            } else {
                y3 = y(ctb.If);
            }
            ctb.C1(rsbVar2, y3, true);
        }
    }

    public final void U() {
        k24 k24Var = this.Q;
        if (k24Var != null) {
            for (int i = 0; i < k24Var.getChildCount(); i++) {
                View childAt = k24Var.getChildAt(i);
                if (childAt instanceof p24) {
                    ((p24) childAt).a(true);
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
                h24 h24Var = this.S;
                int i4 = h24Var.c;
                ArrayList arrayList = h24Var.y;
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
                        String[][] strArr = ty3.f;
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
                        ArrayList<l24> emojipacks = getEmojipacks();
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                break;
                            } else if (((Integer) arrayList.get(size2)).intValue() <= i) {
                                l24 l24Var = (l24) this.r1.get(size2);
                                while (i5 < emojipacks.size()) {
                                    long j = emojipacks.get(i5).b.id;
                                    long j2 = l24Var.b.id;
                                    if (j == j2 && (!l24Var.g || (!l24Var.f && !this.q1.contains(Long.valueOf(j2))))) {
                                        char[] cArr = ty3.a;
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
        k34 k34Var;
        int i2;
        boolean z3;
        boolean z4;
        f24 f24Var = this.q0;
        int currentPosition = f24Var.getCurrentPosition();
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
        f24Var.d(false);
        this.s0 = -2;
        this.t0 = -2;
        this.u0 = -2;
        Drawable[] drawableArr = this.a1;
        if (!isEmpty) {
            this.s0 = 0;
            f24Var.b(0, drawableArr[0]).setContentDescription(ve6.M0(2131746083, null));
            i = 1;
        } else {
            i = 0;
        }
        this.t0 = i;
        f24Var.b(1, drawableArr[1]).setContentDescription(ve6.M0(2131750791, null));
        this.u0 = i + 1;
        Typeface typeface = gl.a;
        int i4 = this.d1;
        ArrayList arrayList = fg7.s1(i4).y3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            vw3 g = zw3.g(str);
            if (g != null) {
                TLRPC.Document V = ov6.d0(i4).V(str);
                String j = mm9.j(i5 + 3, "tab");
                int i6 = f24Var.y;
                f24Var.y = i6 + 1;
                v8b v8bVar = (v8b) f24Var.n.get(j);
                if (v8bVar != null) {
                    f24Var.g(j, v8bVar, i6);
                    i2 = currentPosition;
                    z3 = z2;
                } else {
                    i2 = currentPosition;
                    z3 = z2;
                    v8bVar = new v8b(f24Var.getContext(), 2);
                    v8bVar.setFocusable(true);
                    v8bVar.setOnClickListener(new gs8(f24Var, (byte) 13));
                    v8bVar.setExpanded(f24Var.g0);
                    v8bVar.a(f24Var.j0);
                    f24Var.e.addView(v8bVar, i6);
                }
                v8bVar.d = false;
                v8bVar.setTag(2131296463, Integer.valueOf(i6));
                v8bVar.setTag(2131296593, g);
                v8bVar.setTag(2131296587, V);
                if (i6 == f24Var.E) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                v8bVar.setSelected(z4);
                f24Var.h.put(j, v8bVar);
                v8bVar.setContentDescription(str);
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
        f24Var.h();
        f24Var.q();
        if (z && isEmpty) {
            f24Var.m(this.t0);
            c14 c14Var = this.p0;
            if (c14Var != null && (k34Var = c14Var.r) != null) {
                k34Var.O1(null);
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = lmc.a;
        if (f24Var.isLaidOut()) {
            if (!isEmpty) {
                if (!z5) {
                    f24Var.k(i7 + 1, 0);
                }
            } else if (z5) {
                f24Var.k(i7 - 1, 0);
            }
        }
    }

    public final void X() {
        c34 c34Var;
        int size = this.j1.size();
        long p = ov6.p(Integer.MAX_VALUE, this.j1);
        ArrayList arrayList = new ArrayList(ov6.d0(this.d1).j0);
        this.j1 = arrayList;
        long p2 = ov6.p(Integer.MAX_VALUE, arrayList);
        if ((this.q0 != null && size == 0 && !this.j1.isEmpty()) || (size != 0 && this.j1.isEmpty())) {
            W();
        }
        if ((size != this.j1.size() || p != p2) && (c34Var = this.o0) != null) {
            c34Var.f();
        }
    }

    public final void Y(boolean z) {
        boolean z2;
        TLRPC.Document document;
        boolean z3;
        byte b;
        boolean z4;
        ysb ysbVar;
        boolean z5;
        boolean z6;
        ArrayList<TLRPC.Document> arrayList;
        boolean z7;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        int i;
        final k14 k14Var = this.C0;
        if (k14Var != null) {
            qtb qtbVar = k14Var.e;
            if (k14Var.s != null) {
                return;
            }
            this.G1 = -2;
            this.H1 = -2;
            this.I1 = -2;
            this.J1 = -2;
            final byte b2 = 0;
            this.f0 = false;
            this.F1 = 0;
            int currentPosition = k14Var.getCurrentPosition();
            if (getParent() != null && getVisibility() == 0 && (this.z1.size() != 0 || this.A1.size() != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            k14Var.d(z2);
            int i2 = this.d1;
            ov6 d0 = ov6.d0(i2);
            SharedPreferences sharedPreferences = fg7.s1(i2).Z3;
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
            v34 v34Var = this.G0;
            if (v34Var != null) {
                v34Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.Z0;
            ysb ysbVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList4.get(0)).set.id)) {
                if (d0.v0[0].isEmpty()) {
                    i = 2;
                } else {
                    i = 3;
                }
                v8b c = k14Var.c(i, drawableArr[i]);
                c.h.setText(ve6.M0(2131750788, null));
                c.setContentDescription(ve6.M0(2131750790, null));
                int i4 = this.F1;
                this.I1 = i4;
                this.F1 = i4 + 1;
            }
            if (!this.l1.isEmpty()) {
                int i5 = this.F1;
                this.H1 = i5;
                this.F1 = i5 + 1;
                v8b c2 = k14Var.c(1, drawableArr[1]);
                c2.h.setText(ve6.M0(2131750795, null));
                c2.setContentDescription(ve6.M0(2131750798, null));
            }
            if (!this.k1.isEmpty()) {
                int i6 = this.F1;
                this.G1 = i6;
                this.F1 = i6 + 1;
                v8b c3 = k14Var.c(0, drawableArr[0]);
                c3.h.setText(ve6.M0(2131746082, null));
                c3.setContentDescription(ve6.M0(2131746083, null));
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
            ArrayList w0 = fg7.s1(i2).w0(arrayList6);
            for (int i8 = 0; i8 < w0.size(); i8++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) w0.get(i8);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.K1 != null) {
                long j4 = fg7.s1(i2).Z3.getLong("group_hide_stickers_" + this.K1.id, -1L);
                TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(this.K1.id));
                if (M0 != null && this.K1.stickerset != null && ae2.N(M0)) {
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
                    TLRPC.Chat M02 = fg7.s1(i2).M0(Long.valueOf(this.K1.id));
                    if (M02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.f0 = true;
                        String str = "chat" + M02.id;
                        int i10 = k14Var.y;
                        k14Var.y = i10 + 1;
                        v8b v8bVar = (v8b) k14Var.n.get(str);
                        if (v8bVar != null) {
                            k14Var.g(str, v8bVar, i10);
                        } else {
                            v8bVar = new v8b(k14Var.getContext(), b2);
                            v8bVar.setFocusable(true);
                            v8bVar.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    k14 k14Var2 = k14Var;
                                    switch (b3) {
                                        case 0:
                                            k14Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                        default:
                                            k14Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                    }
                                }
                            });
                            qtbVar.addView(v8bVar, i10);
                            v8bVar.x = true;
                            bc0 bc0Var = new bc0(ysbVar2);
                            bc0Var.s(gl.M(14.0f));
                            bc0Var.p(M02);
                            int i11 = k14Var.a;
                            ne0 ne0Var = v8bVar.e;
                            ne0Var.setLayerNum(i11);
                            ne0Var.g(M02, bc0Var);
                            ne0Var.setAspectFit(true);
                            v8bVar.setExpanded(k14Var.g0);
                            v8bVar.a(k14Var.j0);
                            v8bVar.h.setText(M02.title);
                        }
                        v8bVar.d = true;
                        v8bVar.setTag(2131296463, Integer.valueOf(i10));
                        if (i10 == k14Var.E) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        v8bVar.setSelected(z5);
                        k14Var.h.put(str, v8bVar);
                    }
                    b = 0;
                    ysbVar = null;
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
                    Object x = vd4.x(tL_messages_stickerSet5.set.thumbs, 90, z3, null, z3);
                    if (x == null || tL_messages_stickerSet5.set.gifs) {
                        x = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i13 = k14Var.y;
                    k14Var.y = i13 + 1;
                    v8b v8bVar2 = (v8b) k14Var.n.get(str2);
                    if (v8bVar2 != null) {
                        k14Var.g(str2, v8bVar2, i13);
                    } else {
                        v8bVar2 = new v8b(k14Var.getContext(), 0);
                        v8bVar2.setFocusable(true);
                        v8bVar2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                byte b3 = b2;
                                k14 k14Var2 = k14Var;
                                switch (b3) {
                                    case 0:
                                        k14Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                    default:
                                        k14Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                }
                            }
                        });
                        v8bVar2.setExpanded(k14Var.g0);
                        v8bVar2.a(k14Var.j0);
                        qtbVar.addView(v8bVar2, i13);
                    }
                    v8bVar2.e.setLayerNum(k14Var.a);
                    b = 0;
                    v8bVar2.d = false;
                    v8bVar2.setTag(x);
                    v8bVar2.setTag(2131296463, Integer.valueOf(i13));
                    v8bVar2.setTag(2131296593, tL_messages_stickerSet5);
                    v8bVar2.setTag(2131296587, document);
                    if (i13 == k14Var.E) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    v8bVar2.setSelected(z4);
                    k14Var.h.put(str2, v8bVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    ysbVar = null;
                    sb.append(ve6.M0(2131754752, null));
                    v8bVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                ysbVar2 = ysbVar;
            }
            k14Var.h();
            k14Var.q();
            if (currentPosition != 0) {
                k14Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Z() {
        boolean z;
        int i;
        l14 l14Var = this.D0;
        k14 k14Var = this.C0;
        if (k14Var != null && l14Var == null && this.u1 != null) {
            k14Var.setTranslationY(this.u1.o() * (-gl.M(50.0f)));
        }
        if (l14Var == null) {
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
        l14Var.setVisibility(i);
        if (z) {
            Rect rect = this.y2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.y0, rect, null);
            float o = this.u1.o() * gl.M(50.0f);
            int i2 = rect.left;
            if (i2 != 0 || o != 0.0f) {
                this.Y1 = false;
            }
            l14Var.setTranslationX(i2);
            float translationY = (((getTranslationY() + getTop()) - l14Var.getTop()) - k14Var.getExpandedOffset()) - o;
            if (l14Var.getTranslationY() != translationY) {
                l14Var.setTranslationY(translationY);
                l14Var.invalidate();
            }
        }
        if (this.Y1 && z && this.Q0) {
            k14Var.i(true, this.X1);
            return;
        }
        this.Y1 = false;
        k14Var.i(false, this.X1);
    }

    @Override
    public final void a(int i) {
        setBottomInset(i);
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x34.a0():void");
    }

    @Override
    public final void b(float f) {
        this.r2 = f;
        S();
    }

    public final void d(String str) {
        if (str != null) {
            if (str.startsWith("animated_") || zw3.h(str)) {
                zw3.a(str);
                int i = 0;
                if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
                    zw3.s();
                    this.S.F(false);
                }
                zw3.r();
                if (!this.d2) {
                    ArrayList arrayList = this.B2;
                    if (arrayList == null) {
                        this.B2 = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    while (true) {
                        ArrayList arrayList2 = zw3.i;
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
        shc shcVar;
        TLRPC.StickerSet stickerSet;
        int i3 = nr7.x0;
        h24 h24Var = this.S;
        p04 p04Var = this.R2;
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
                    gl.r(p04Var);
                    gl.e3(p04Var, 100L);
                    return;
                }
                h24Var.F(false);
            }
        } else if (i == nr7.r3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            TLRPC.ChatFull chatFull = this.K1;
            if (chatFull != null && chatFull.id == longValue && booleanValue) {
                h24Var.F(true);
            }
        } else if (i == nr7.X0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
            }
        } else if (i == nr7.z0) {
            a0();
            fz7 fz7Var = this.x;
            if (fz7Var != null) {
                int childCount = fz7Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    fz7Var.getChildAt(i4).invalidate();
                }
            }
            Y(false);
        } else if (i == nr7.A0) {
            if (h24Var != null) {
                h24Var.F(false);
            }
        } else {
            int i5 = nr7.B0;
            x24 x24Var = this.T;
            if (i == i5) {
                Long l = (Long) objArr[0];
                long longValue2 = l.longValue();
                if (objArr.length > 1) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) objArr[1];
                } else {
                    tL_messages_stickerSet = null;
                }
                if (tL_messages_stickerSet != null) {
                    s34 s34Var = this.A0;
                    if (s34Var != null && s34Var.d == longValue2 && s34Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        s34Var.f = tL_messages_stickerSet.documents;
                        s34Var.f();
                    }
                    if (x24Var != null && x24Var.d == longValue2 && x24Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        x24Var.f = tL_messages_stickerSet.documents;
                        x24Var.f();
                    }
                }
                TLRPC.ChatFull chatFull2 = this.K1;
                if (chatFull2 != null && (stickerSet = chatFull2.stickerset) != null && stickerSet.id == longValue2) {
                    Y(false);
                }
                HashMap hashMap = this.s1;
                if (hashMap.containsKey(l) && objArr.length >= 2 && ((shc) hashMap.get(l)) != null && tL_messages_stickerSet != null && (shcVar = (shc) hashMap.remove(l)) != null) {
                    shcVar.a(tL_messages_stickerSet);
                }
                gl.r(p04Var);
                gl.e3(p04Var, 100L);
                return;
            }
            int i6 = nr7.l4;
            k24 k24Var = this.Q;
            if (i == i6) {
                f14 f14Var = this.E0;
                if (f14Var != null) {
                    int childCount2 = f14Var.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        View childAt = f14Var.getChildAt(i7);
                        if ((childAt instanceof u8b) || (childAt instanceof x7b)) {
                            childAt.invalidate();
                        }
                    }
                }
                if (k24Var != null) {
                    k24Var.invalidate();
                    int childCount3 = k24Var.getChildCount();
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt2 = k24Var.getChildAt(i8);
                        if (childAt2 instanceof g34) {
                            childAt2.invalidate();
                        }
                    }
                }
                ly3 ly3Var = this.C1;
                if (ly3Var != null) {
                    ly3Var.c.invalidate();
                }
                f24 f24Var = this.q0;
                if (f24Var != null) {
                    qtb qtbVar = f24Var.e;
                    int childCount4 = qtbVar.getChildCount();
                    for (int i9 = 0; i9 < childCount4; i9++) {
                        qtbVar.getChildAt(i9).invalidate();
                    }
                }
            } else if (i == nr7.K2) {
                if (k24Var != null && this.e0) {
                    if ((this.W.c.k == 2 || k24Var.getAdapter() == x24Var) && !TextUtils.isEmpty(x24Var.w)) {
                        x24Var.E(x24Var.w, true);
                    }
                }
            } else if (i == nr7.i5) {
                if (h24Var != null) {
                    h24Var.F(false);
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
                canvas.drawColor(yn2.o(-1, 25));
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            float R0 = gl.R0(this.q2);
            if (R0 > 0.0f) {
                int p1 = ctb.p1(R0, y(ctb.zf));
                int i = this.A2;
                GradientDrawable gradientDrawable = this.z2;
                if (i != p1) {
                    gradientDrawable.setColors(new int[]{p1, ctb.p1(0.66f, p1), yn2.o(p1, 0)});
                    this.A2 = p1;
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
        v14 v14Var = new v14(getContext(), i2);
        v14Var.a = !z ? 1 : 0;
        u(i).v0(v14Var);
    }

    public final void g(boolean z) {
        if (z) {
            X();
            return;
        }
        int size = this.k1.size();
        int size2 = this.l1.size();
        int i = this.d1;
        this.k1 = ov6.d0(i).j0(0, true);
        this.l1 = ov6.d0(i).j0(2, false);
        if (bgc.h(i).p()) {
            this.m1 = ov6.d0(i).j0(7, false);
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
        if (fg7.s1(i).M3()) {
            int i4 = 0;
            while (i4 < this.l1.size()) {
                if (a87.W3((TLRPC.Document) this.l1.get(i4))) {
                    this.l1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.k1.size()) {
                if (a87.W3((TLRPC.Document) this.k1.get(i5))) {
                    this.k1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.k1.size() || size2 != this.l1.size()) {
            Y(false);
        }
        p34 p34Var = this.z0;
        if (p34Var != null) {
            p34Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.B1;
    }

    public ArrayList<l24> getEmojipacks() {
        ArrayList<l24> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.r1;
            if (i < arrayList2.size()) {
                l24 l24Var = (l24) arrayList2.get(i);
                boolean z = l24Var.g;
                ArrayList arrayList3 = this.q1;
                if ((!z && (l24Var.f || arrayList3.contains(Long.valueOf(l24Var.b.id)))) || (l24Var.g && !l24Var.f && !arrayList3.contains(Long.valueOf(l24Var.b.id)))) {
                    arrayList.add(l24Var);
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.d2) {
            return zw3.i;
        }
        if (this.B2 == null) {
            this.B2 = new ArrayList();
        }
        if (zw3.i.size() != this.C2) {
            this.B2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = zw3.i;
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
        k14 k14Var = this.C0;
        if (k14Var == null) {
            return 0.0f;
        }
        return k14Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        int i;
        boolean z2;
        y24 y24Var = this.u1;
        qm0 qm0Var = this.b;
        k24 k24Var = this.Q;
        x04 x04Var = this.W;
        if (y24Var != null && y24Var.z()) {
            yc9 L = k24Var.L(0);
            if (L == null) {
                x04Var.e(true, !z);
            } else {
                if (L.a.getTop() < k24Var.getPaddingTop()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                x04Var.e(z2, !z);
            }
            N(false, !z);
            x04Var.setTranslationY(qm0Var.e * gl.M(15.0f));
        } else if (x04Var != null && k24Var != null) {
            yc9 L2 = k24Var.L(0);
            if (L2 != null) {
                i = L2.a.getTop();
            } else {
                i = -this.c1;
            }
            x04Var.setTranslationY((qm0Var.e * gl.M(15.0f)) + i);
            x04Var.e(false, !z);
            i(Math.round(this.J.getTranslationY()));
        }
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.S0[1];
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        boolean z = false;
        yc9 L = this.Q.L(0);
        int M = gl.M(38.0f) + i;
        if (M > 0 && (L == null || L.a.getBottom() < M)) {
            z = true;
        }
        N(z, !this.L1);
    }

    public final void j(int i, View view) {
        k24 k24Var;
        yc9 L;
        int i2;
        c24 c24Var = this.J;
        int[] iArr = this.R0;
        if (view == null) {
            iArr[1] = 0;
            c24Var.setTranslationY(0.0f);
        } else if (view.getVisibility() == 0 && !this.g0) {
            y24 y24Var = this.u1;
            if (y24Var == null || !y24Var.z()) {
                if (i > 0 && (k24Var = this.Q) != null && k24Var.getVisibility() == 0 && (L = k24Var.L(0)) != null) {
                    int top = L.a.getTop();
                    if (this.e0) {
                        i2 = this.c1;
                    } else {
                        i2 = 0;
                    }
                    if (top + i2 >= k24Var.getPaddingTop()) {
                        return;
                    }
                }
                int i3 = iArr[1] - i;
                iArr[1] = i3;
                if (i3 > 0) {
                    iArr[1] = 0;
                } else if (i3 < (-gl.M(108.0f))) {
                    iArr[1] = -gl.M(108.0f);
                }
                c24Var.setTranslationY(Math.max(-gl.M(36.0f), iArr[1]));
            }
        }
    }

    public final void k(boolean z) {
        d34 d34Var;
        int M0;
        a14 a14Var = this.i0;
        if (a14Var != null && (a14Var.getAdapter() instanceof c34)) {
            c34 c34Var = (c34) a14Var.getAdapter();
            if (!c34Var.s && c34Var.h == 0 && !c34Var.y.isEmpty() && (M0 = (d34Var = this.j0).M0()) != -1 && M0 > d34Var.A() - 5) {
                String str = c34Var.x;
                String str2 = c34Var.r;
                boolean z2 = c34Var.w;
                c34Var.F(str, str2, true, z2, z2);
            }
        }
        y24 y24Var = this.u1;
        c14 c14Var = this.p0;
        if (y24Var != null && y24Var.z()) {
            boolean z3 = false;
            yc9 L = a14Var.L(0);
            if (L == null) {
                c14Var.e(true, !z);
                return;
            }
            if (L.a.getTop() < a14Var.getPaddingTop()) {
                z3 = true;
            }
            c14Var.e(z3, !z);
        } else if (c14Var != null && a14Var != null) {
            c14Var.e(true, !z);
        }
    }

    public final void l() {
        int K0;
        k14 k14Var = this.C0;
        if (k14Var != null && (K0 = this.F0.K0()) != -1) {
            int i = this.H1;
            if (i <= 0 && (i = this.G1) <= 0) {
                i = this.F1;
            }
            k14Var.k(this.z0.F(K0), i);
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
            bc9 adapter = this.i0.getAdapter();
            c34 c34Var = this.o0;
            if (adapter == c34Var && c34Var.J >= 0 && this.t0 >= 0 && this.s0 >= 0 && (K0 = this.j0.K0()) != -1) {
                if (K0 >= c34Var.J) {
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
        y24 y24Var = this.u1;
        qm0 qm0Var = this.a;
        f14 f14Var = this.E0;
        boolean z2 = false;
        j14 j14Var = this.H0;
        if (y24Var != null && y24Var.z()) {
            yc9 L = f14Var.L(0);
            if (L == null) {
                j14Var.e(true, !z);
            } else {
                if (L.a.getTop() < f14Var.getPaddingTop()) {
                    z2 = true;
                }
                j14Var.e(z2, !z);
            }
            j14Var.setTranslationY(qm0Var.e * gl.M(15.0f));
        } else if (j14Var != null && f14Var != null) {
            yc9 L2 = f14Var.L(0);
            if (L2 != null) {
                i = L2.a.getTop();
            } else {
                i = -this.c1;
            }
            j14Var.setTranslationY((qm0Var.e * gl.M(15.0f)) + i);
            j14Var.e(false, !z);
        }
    }

    public final void o(int i, int i2) {
        yc9 L;
        if (i == 1) {
            j(i2, this.Q);
            return;
        }
        y24 y24Var = this.u1;
        if ((y24Var == null || !y24Var.z()) && !this.K0) {
            tb9 w = w(i);
            if (i2 > 0 && w != null && w.getVisibility() == 0 && (L = w.L(0)) != null && L.a.getTop() + this.c1 >= w.getPaddingTop()) {
                return;
            }
            int[] iArr = this.R0;
            int i3 = iArr[i] - i2;
            iArr[i] = i3;
            if (i3 > 0) {
                iArr[i] = 0;
            } else if (i3 < (-gl.M(288.0f))) {
                iArr[i] = -gl.M(288.0f);
            }
            if (i == 0) {
                Z();
            } else {
                x(i).setTranslationY(Math.max(-gl.M(48.0f), iArr[i]));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rda rdaVar = this.M2;
        if (rdaVar != null) {
            rdaVar.a();
            this.M2 = null;
        }
        rda rdaVar2 = (rda) new av0(nr7.f(this.d1), this).b;
        rdaVar2.d(nr7.l4);
        rdaVar2.b(nr7.K2);
        rdaVar2.b(nr7.r3);
        this.M2 = rdaVar2;
        if (this.z0 != null) {
            rdaVar2.b(nr7.x0);
            rdaVar2.b(nr7.X0);
            rdaVar2.b(nr7.z0);
            rdaVar2.b(nr7.B0);
            rdaVar2.b(nr7.i5);
            gl.d3(new p04(this, (byte) 0));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ly3 ly3Var = this.C1;
        if (ly3Var != null && ly3Var.isShowing()) {
            ly3Var.dismiss();
        }
        vx2 e = vx2.e();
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
        boolean z = gl.E;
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
                    int i3 = ctb.zf;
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
                setElevation(gl.M(2.0f));
            }
            setBackgroundResource(2131232757);
            Drawable background = getBackground();
            int i4 = ctb.zf;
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
        HashMap hashMap = zw3.a;
        fg7.d1().edit().putBoolean("filled_default", true).commit();
        zw3.h.clear();
        zw3.i.clear();
        zw3.r();
        this.S.F(false);
    }

    public final void q(long j, boolean z) {
        l34 l34Var;
        b86 b86Var;
        View view;
        View view2;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet p0;
        p34 p34Var;
        int E;
        AnimatorSet animatorSet = this.N0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.N0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (p0 = ov6.d0(this.d1).p0(j)) != null && (E = (p34Var = this.z0).E(p0)) >= 0 && E < p34Var.b()) {
            G(E, gl.M(48.0f));
        }
        int i4 = 0;
        c34 c34Var = this.k0;
        if (c34Var != null) {
            c34Var.L = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            View view3 = this.E0;
            View view4 = this.i0;
            c14 c14Var = this.p0;
            View view5 = this.Q;
            if (i5 == 0) {
                l34Var = this.W;
                b86Var = this.R;
                view = this.J;
                view2 = view5;
            } else if (i5 == 1) {
                b86Var = this.j0;
                view = this.q0;
                view2 = view4;
                l34Var = c14Var;
            } else {
                l34Var = this.H0;
                b86Var = this.F0;
                view = this.C0;
                view2 = view3;
            }
            if (l34Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                k34 k34Var = l34Var.r;
                int i7 = i3;
                l34Var.d.setText("");
                if (k34Var != null) {
                    k34Var.O1(null);
                    k34Var.M1();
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
                        fArr2[i6] = gl.M(36.0f);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view2, property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = gl.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(l34Var, property, fArr3);
                        Animator[] animatorArr = new Animator[3];
                        animatorArr[i6] = ofFloat;
                        animatorArr[1] = ofFloat2;
                        animatorArr[i7] = ofFloat3;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr4 = new float[1];
                        fArr4[i6] = gl.M(36.0f) - i8;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view2, property, fArr4);
                        Animator[] animatorArr2 = new Animator[1];
                        animatorArr2[i6] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.N0.setDuration(200L);
                    this.N0.setInterpolator(q53.h);
                    this.N0.addListener(new i8(this, b86Var, view2, (byte) 6));
                    this.N0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (l34Var != c14Var) {
                        l34Var.setTranslationY(gl.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (view2 == view3) {
                        i2 = i6;
                        view2.setPadding(i2, gl.M(36.0f), i2, gl.M(44.0f) + this.q2);
                    } else {
                        i2 = i6;
                        if (view2 == view4) {
                            view2.setPadding(i2, gl.M(40.0f), i2, gl.M(44.0f) + this.q2);
                        } else {
                            if (view2 == view5) {
                                view2.setPadding(gl.M(5.0f), gl.M(36.0f), gl.M(5.0f), gl.M(44.0f) + this.q2);
                            }
                            i2 = 0;
                        }
                    }
                    b86Var.g1(i2, i2);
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

    public final void r(boolean z) {
        q(-1L, z);
    }

    @Override
    public final void requestLayout() {
        if (this.L1) {
            return;
        }
        super.requestLayout();
    }

    public final void s(boolean z) {
        p34 p34Var;
        boolean z2 = this.T2;
        this.T2 = z;
        if (z2 && !z) {
            int i = this.B1;
            if (i == 0) {
                h24 h24Var = this.S;
                if (h24Var != null) {
                    h24Var.F(false);
                }
            } else if (i == 1) {
                c34 c34Var = this.o0;
                if (c34Var != null) {
                    c34Var.f();
                }
            } else if (i == 2 && (p34Var = this.z0) != null) {
                p34Var.f();
            }
        }
    }

    public void setBlurredBackgroundDrawableFactory(wl0 wl0Var) {
        ysb ysbVar = this.a2;
        View view = this.y;
        if (view != null) {
            ul0 c = wl0Var.c(view, null, false);
            c.q(hzd.e(ysbVar));
            c.s(gl.M(18.0f));
            c.r(gl.M(6.0f));
            view.setBackground(c);
        }
        View view2 = this.F;
        if (view2 != null) {
            ul0 c2 = wl0Var.c(view2, null, false);
            c2.q(hzd.e(ysbVar));
            c2.s(gl.M(18.0f));
            c2.r(gl.M(6.0f));
            view2.setBackground(c2);
        }
        View view3 = this.x;
        if (view3 != null) {
            ul0 c3 = wl0Var.c(view3, null, false);
            c3.q(hzd.e(ysbVar));
            c3.s(gl.M(18.0f));
            c3.r(gl.M(6.0f));
            view3.setBackground(c3);
        }
        View view4 = this.E;
        if (view4 != null) {
            ul0 c4 = wl0Var.c(view4, null, false);
            c4.q(hzd.e(ysbVar));
            c4.s(gl.M(18.0f));
            c4.r(gl.M(6.0f));
            view4.setBackground(c4);
        }
    }

    public void setBottomInset(int i) {
        if (this.q2 != i) {
            this.q2 = i;
            f(i, this.L);
            f(i, this.N);
            f(gl.M(44.0f) + i, this.Q);
            f(gl.M(44.0f) + i, this.E0);
            f(gl.M(44.0f) + i, this.i0);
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

    public void setDelegate(y24 y24Var) {
        this.u1 = y24Var;
    }

    public void setDragListener(e24 e24Var) {
        this.P0 = e24Var;
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        j14 j14Var = this.H0;
        if (j14Var != null) {
            j14Var.d.setEnabled(z);
        }
        c14 c14Var = this.p0;
        if (c14Var != null) {
            c14Var.d.setEnabled(z);
        }
        x04 x04Var = this.W;
        if (x04Var != null) {
            x04Var.d.setEnabled(z);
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
                zw3.s();
                this.S.F(false);
                rda rdaVar = this.N2;
                int i2 = this.d1;
                if (rdaVar == null) {
                    rdaVar = (rda) new av0(nr7.f(i2), this).b;
                    rdaVar.b(nr7.x0);
                    this.N2 = rdaVar;
                }
                if (this.z0 != null) {
                    if (!this.O2) {
                        this.O2 = true;
                        rdaVar.b(nr7.X0);
                    }
                    Y(false);
                    C();
                }
                g(true);
                g(false);
                ov6.d0(i2).Y0(true, true, false, 0);
                ov6.d0(i2).Y0(false, true, false, 0);
                ov6.d0(i2).Y0(false, true, false, 2);
            }
            q14 q14Var = this.U0;
            if (q14Var != null) {
                q14Var.a();
            }
        }
    }

    public final int t(float f) {
        return yn2.o(ctb.v0(ctb.Nl, this.a2), (int) (f * 255.0f));
    }

    public final s85 u(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.j0;
                }
                ue6.j(mm9.j(i, "Unexpected argument: "));
                return null;
            }
            return this.R;
        }
        return this.F0;
    }

    @Override
    public final void updateColors() {
        try {
            T();
            e25 e25Var = this.m2;
            if (e25Var != null) {
                e25Var.a(y(ctb.d6));
            }
            fz7 fz7Var = this.x;
            if (fz7Var != null) {
                fz7Var.setIndicatorColor(yn2.o(y(ctb.Gf), 20));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 4;
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            j14 j14Var = this.H0;
            j14Var.setAlpha(f3);
            if (f3 > 0.0f) {
                i4 = 0;
            } else {
                i4 = 4;
            }
            j14Var.setVisibility(i4);
            float f4 = 1.0f - f3;
            br4 br4Var = this.I0;
            br4Var.setAlpha(f4);
            br4Var.setTranslationY((-gl.M(15.0f)) * f3);
            int i7 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
            if (i7 > 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            br4Var.setVisibility(i5);
            rt rtVar = this.N;
            rtVar.setAlpha(f4);
            rtVar.setTranslationY(gl.M(30.0f) * f3);
            if (i7 > 0) {
                i6 = 0;
            }
            rtVar.setVisibility(i6);
            S();
            this.y0.invalidate();
        } else if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            x04 x04Var = this.W;
            x04Var.setAlpha(f5);
            if (f5 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            x04Var.setVisibility(i2);
            float f6 = 1.0f - f5;
            br4 br4Var2 = this.V;
            br4Var2.setAlpha(f6);
            br4Var2.setTranslationY((-gl.M(15.0f)) * f5);
            int i8 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i3 = 0;
            } else {
                i3 = 4;
            }
            br4Var2.setVisibility(i3);
            rt rtVar2 = this.L;
            rtVar2.setAlpha(f6);
            rtVar2.setTranslationY(gl.M(30.0f) * f5);
            if (i8 > 0) {
                i6 = 0;
            }
            rtVar2.setVisibility(i6);
            S();
            this.K.invalidate();
        }
    }

    public final tb9 w(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.i0;
                }
                ue6.j(mm9.j(i, "Unexpected argument: "));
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
                ue6.j(mm9.j(i, "Unexpected argument: "));
                return null;
            }
            return this.J;
        }
        return this.C0;
    }

    public final int y(int i) {
        ysb ysbVar = this.a2;
        if (ysbVar != null) {
            return ysbVar.i(i);
        }
        return ctb.w0(null, i, false);
    }

    public final void z() {
        j14 j14Var = this.H0;
        if (j14Var != null) {
            j14Var.a();
        }
        c14 c14Var = this.p0;
        if (c14Var != null) {
            c14Var.a();
        }
        x04 x04Var = this.W;
        if (x04Var != null) {
            x04Var.a();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void D(float f, int i) {
    }
}
