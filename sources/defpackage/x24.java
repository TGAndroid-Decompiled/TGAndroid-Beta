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
public class x24 extends FrameLayout implements hqb, b94, ap7, eq5 {
    public static final int U2 = 0;
    public final s24 A0;
    public final LongSparseArray A1;
    public int A2;
    public final tz3 B0;
    public int B1;
    public ArrayList B2;
    public final k04 C0;
    public final kx3 C1;
    public int C2;
    public final l04 D0;
    public final int D1;
    public long D2;
    public final ImageView E;
    public final f04 E0;
    public final int[] E1;
    public final fm0 E2;
    public final ImageView F;
    public final g04 F0;
    public int F1;
    public ArrayList F2;
    public AnimatorSet G;
    public v24 G0;
    public int G1;
    public Drawable G2;
    public AnimatorSet H;
    public final j04 H0;
    public int H1;
    public int H2;
    public float I;
    public final zp4 I0;
    public int I1;
    public int I2;
    public final c14 J;
    public boolean J0;
    public int J1;
    public int J2;
    public final x04 K;
    public boolean K0;
    public TLRPC.ChatFull K1;
    public int K2;
    public final st L;
    public boolean L0;
    public boolean L1;
    public boolean L2;
    public final xp4 M;
    public final r14 M0;
    public int M1;
    public hba M2;
    public final st N;
    public AnimatorSet N0;
    public final mp9 N1;
    public hba N2;
    public final xp4 O;
    public final wb O0;
    public boolean O1;
    public boolean O2;
    public final View P;
    public e14 P0;
    public int P1;
    public AnimatorSet P2;
    public final k14 Q;
    public boolean Q0;
    public boolean Q1;
    public vz3 Q2;
    public final y04 R;
    public final int[] R0;
    public boolean R1;
    public final pz3 R2;
    public final h14 S;
    public final ObjectAnimator[] S0;
    public g24 S1;
    public boolean S2;
    public final x14 T;
    public boolean T0;
    public float T1;
    public boolean T2;
    public v24 U;
    public q04 U0;
    public float U1;
    public final zp4 V;
    public boolean V0;
    public float V1;
    public final xz3 W;
    public boolean W0;
    public float W1;
    public String[] X0;
    public float X1;
    public final Drawable[] Y0;
    public boolean Y1;
    public final Drawable[] Z0;
    public final e Z1;
    public final fm0 a;
    public AnimatorSet a0;
    public final Drawable[] a1;
    public final kqb a2;
    public final fm0 b;
    public final lx6 b0;
    public final String[] b1;
    public final dqb b2;
    public int c;
    public final lx6 c0;
    public final int c1;
    public final dqb c2;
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
    public final i04 g2;
    public final m04 h;
    public final zz3 h0;
    public boolean h1;
    public final t04 h2;
    public final a04 i0;
    public TLRPC.TL_messages_stickerSet i1;
    public boolean i2;
    public final d24 j0;
    public ArrayList j1;
    public final boolean j2;
    public final c24 k0;
    public ArrayList k1;
    public final dr3 k2;
    public final f24 l0;
    public ArrayList l1;
    public final mr0 l2;
    public final HashMap m0;
    public ArrayList m1;
    public final l05 m2;
    public final FrameLayout n;
    public final tz3 n0;
    public final ArrayList n1;
    public final sz4 n2;
    public final c24 o0;
    public final ArrayList o1;
    public boolean o2;
    public final c04 p0;
    public final ArrayList p1;
    public boolean p2;
    public final f14 q0;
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
    public y14 u1;
    public int u2;
    public boolean v0;
    public long v1;
    public long v2;
    public final View w;
    public boolean w0;
    public boolean w1;
    public boolean w2;
    public final uw7 x;
    public boolean x0;
    public boolean x1;
    public boolean x2;
    public final n04 y;
    public final d04 y0;
    public final TLRPC.StickerSetCovered[] y1;
    public final Rect y2;
    public final p24 z0;
    public final LongSparseArray z1;
    public final GradientDrawable z2;

    public x24(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z5, final kqb kqbVar, boolean z6, boolean z7) {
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
        sz4 sz4Var;
        boolean z8;
        Field field;
        h14 h14Var;
        boolean z9;
        boolean z10;
        ll0 ll0Var;
        int i;
        t43 t43Var = t43.h;
        this.a = new fm0(0, this, t43Var, 320L, false);
        this.b = new fm0(1, this, t43Var, 320L, false);
        this.c = 2;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.e = new ArrayList();
        this.d0 = true;
        this.l0 = new f24(this);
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
        int i2 = pdc.t0;
        this.d1 = i2;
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
        this.g2 = new i04(this, (byte) 0);
        this.h2 = new t04(this);
        this.i2 = true;
        sz4 sz4Var2 = new sz4();
        this.n2 = sz4Var2;
        this.r2 = -1.0f;
        this.t2 = -1;
        this.u2 = -1;
        this.v2 = -1L;
        this.w2 = false;
        this.x2 = true;
        this.y2 = new Rect();
        this.z2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.E2 = new fm0(0, new qz3(this, (byte) 3), t43Var, 380L, true);
        this.R2 = new pz3(this, (byte) 1);
        this.S2 = false;
        this.v0 = z5;
        this.Z1 = eVar;
        this.d2 = z;
        this.a2 = kqbVar;
        this.j2 = z7;
        l05 l05Var = new l05();
        this.m2 = l05Var;
        l05Var.a(y(pqb.d6));
        if (z6) {
            s(true);
        }
        en2.o(y(pqb.Nl), 30);
        int M = gl.M(50.0f);
        this.c1 = M;
        this.e0 = z4;
        if (z7) {
            y = u(0.4f);
            y2 = u(0.8f);
        } else {
            y = y(pqb.Jf);
            y2 = y(pqb.Gf);
        }
        dqb V = pqb.V(context, 2131232762, y, y2);
        if (z7) {
            y3 = u(0.4f);
            y4 = u(0.8f);
        } else {
            y3 = y(pqb.Jf);
            y4 = y(pqb.Gf);
        }
        dqb V2 = pqb.V(context, 2131232759, y3, y4);
        if (z7) {
            y5 = u(0.4f);
            y6 = u(0.8f);
        } else {
            y5 = y(pqb.Jf);
            y6 = y(pqb.Gf);
        }
        this.Y0 = new Drawable[]{V, V2, pqb.V(context, 2131232763, y5, y6)};
        if (z7) {
            y7 = u(0.4f);
            y8 = u(0.8f);
        } else {
            y7 = y(pqb.Ef);
            y8 = y(pqb.Gf);
        }
        dqb V3 = pqb.V(context, 2131232133, y7, y8);
        if (z7) {
            y9 = u(0.4f);
            y10 = u(0.8f);
        } else {
            y9 = y(pqb.Ef);
            y10 = y(pqb.Gf);
        }
        dqb V4 = pqb.V(context, 2131231069, y9, y10);
        if (z7) {
            y11 = u(0.4f);
            y12 = u(0.8f);
        } else {
            y11 = y(pqb.Ef);
            y12 = y(pqb.Gf);
        }
        dqb V5 = pqb.V(context, 2131231072, y11, y12);
        if (z7) {
            y13 = u(0.4f);
            y14 = u(0.8f);
        } else {
            y13 = y(pqb.Ef);
            y14 = y(pqb.Gf);
        }
        dqb V6 = pqb.V(context, 2131231070, y13, y14);
        this.b2 = V6;
        int i3 = pqb.If;
        dqb V7 = pqb.V(context, 2131231071, y(i3), y(i3));
        this.c2 = V7;
        this.Z0 = new Drawable[]{V3, V4, V5, new LayerDrawable(new Drawable[]{V6, V7})};
        if (z7) {
            y15 = u(0.4f);
            y16 = u(0.8f);
        } else {
            y15 = y(pqb.Ef);
            y16 = y(pqb.Gf);
        }
        dqb V8 = pqb.V(context, 2131232133, y15, y16);
        if (z7) {
            y17 = u(0.4f);
            y18 = u(0.8f);
        } else {
            y17 = y(pqb.Ef);
            y18 = y(pqb.Gf);
        }
        this.a1 = new Drawable[]{V8, pqb.V(context, 2131232789, y17, y18)};
        this.b1 = new String[]{sc6.M0(2131751152, null), sc6.M0(2131751151, null), sc6.M0(2131751150, null), sc6.M0(2131751149, null), sc6.M0(2131751148, null), sc6.M0(2131751147, null), sc6.M0(2131751146, null), sc6.M0(2131751145, null)};
        this.K1 = chatFull;
        Paint paint = new Paint(1);
        this.t1 = paint;
        paint.setColor(y(pqb.Sf));
        xi xiVar = pkc.a;
        this.N1 = new mp9(gl.M(6.0f));
        x04 x04Var = new x04(this, context);
        this.K = x04Var;
        ?? obj = new Object();
        obj.a = (byte) 0;
        obj.b = x04Var;
        arrayList.add(obj);
        if (z) {
            ot6.d0(i2).D(5);
            ot6.d0(i2).y();
            this.f2 = new PorterDuffColorFilter(y(pqb.Fi), PorterDuff.Mode.SRC_IN);
        }
        k14 k14Var = new k14(this, context);
        this.Q = k14Var;
        sz4Var2.b(k14Var);
        ic3 ic3Var = new ic3();
        ic3Var.c = (short) 220;
        ic3Var.e = (short) 220;
        ic3Var.f = (short) 160;
        ic3Var.g = (short) 160;
        ic3Var.i = t43.g;
        k14Var.setItemAnimator(ic3Var);
        k14Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final x24 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b = r3;
                x24 x24Var = this.b;
                switch (b) {
                    case 0:
                        ax2 e = ax2.e();
                        k14 k14Var2 = x24Var.Q;
                        x24Var.getMeasuredHeight();
                        return e.i(motionEvent, k14Var2, null, x24Var.h2, kqbVar);
                    case 1:
                        return ax2.e().i(motionEvent, x24Var.i0, x24Var.n0, x24Var.h2, kqbVar);
                    default:
                        ax2 e2 = ax2.e();
                        f04 f04Var = x24Var.E0;
                        x24Var.getMeasuredHeight();
                        return e2.i(motionEvent, f04Var, x24Var.B0, x24Var.h2, kqbVar);
                }
            }
        });
        k14Var.setOnItemLongClickListener(new qz3(this, (byte) 1));
        k14Var.setInstantClick(true);
        y04 y04Var = new y04(this);
        this.R = y04Var;
        k14Var.setLayoutManager(y04Var);
        k14Var.setTopGlowOffset(gl.M(38.0f));
        k14Var.setBottomGlowOffset(gl.M(36.0f));
        k14Var.setPadding(gl.M(5.0f), gl.M(36.0f), gl.M(5.0f), gl.M(44.0f));
        int i4 = pqb.zf;
        nrb.l(k14Var, 21, i4, kqbVar);
        k14Var.setItemSelectorColorProvider(new bv3((byte) 6));
        k14Var.setClipToPadding(false);
        y04Var.O = new z04(this);
        h14 h14Var2 = new h14(this);
        this.S = h14Var2;
        k14Var.setAdapter(h14Var2);
        k14Var.i(new kr(this, (byte) 5));
        this.T = new x14(this, context);
        x04Var.addView(k14Var, que.c(-1.0f, -1));
        lx6 lx6Var = new lx6(k14Var, y04Var);
        this.c0 = lx6Var;
        lx6Var.r = new a14(this);
        k14Var.setOnScrollListener(new b14(this));
        c14 c14Var = new c14(this, context, kqbVar, z, eVar != null ? new pz3(this, (byte) 2) : null, z7);
        this.J = c14Var;
        if (z4) {
            xz3 xz3Var = new xz3(this, context);
            this.W = xz3Var;
            x04Var.addView(xz3Var, new FrameLayout.LayoutParams(-1, gl.f1() + M));
            xz3Var.d.setOnFocusChangeListener(new yz3(this));
            zp4 zp4Var = new zp4(context, kqbVar);
            this.V = zp4Var;
            zp4Var.setVisibility(8);
            zp4Var.setOnBackClickListener(new View.OnClickListener(this) {
                public final x24 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    l24 l24Var;
                    byte b = r2;
                    x24 x24Var = this.b;
                    switch (b) {
                        case 0:
                            x14 x14Var = x24Var.T;
                            s14 s14Var = x14Var.c;
                            int childCount = s14Var.getChildCount();
                            for (int i5 = 0; i5 < childCount; i5++) {
                                ((yp4) s14Var.getChildAt(i5)).a(false, true);
                            }
                            x14Var.d = 0L;
                            x14Var.G.b.a(false, true);
                            x14Var.f();
                            return;
                        case 1:
                            s24 s24Var = x24Var.A0;
                            s14 s14Var2 = s24Var.c;
                            int childCount2 = s14Var2.getChildCount();
                            for (int i6 = 0; i6 < childCount2; i6++) {
                                ((yp4) s14Var2.getChildAt(i6)).a(false, true);
                            }
                            s24Var.d = 0L;
                            s24Var.R.a.a(false, true);
                            s24Var.f();
                            return;
                        case 2:
                            y14 y14Var = x24Var.u1;
                            if (y14Var != null) {
                                y14Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = x24Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                l24Var = x24Var.W;
                            } else if (currentItem == 1) {
                                l24Var = x24Var.p0;
                            } else {
                                l24Var = x24Var.H0;
                            }
                            if (l24Var != null) {
                                j24 j24Var = l24Var.d;
                                j24Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                j24Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                j24Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            x04Var.addView(zp4Var, new FrameLayout.LayoutParams(-1, M));
        }
        if (Color.alpha(y(i4)) >= 255) {
            nrb.h(i4, kqbVar, c14Var);
        }
        h14Var2.G(true);
        c14Var.p(getEmojipacks());
        x04Var.addView(c14Var, que.c(36.0f, -1));
        View view = new View(context);
        this.P = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i5 = pqb.Cf;
        nrb.h(i5, kqbVar, view);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, gl.f1(), 51);
        layoutParams.topMargin = gl.M(36.0f);
        x04Var.addView(view, layoutParams);
        xp4 xp4Var = new xp4(context, kqbVar);
        this.M = xp4Var;
        st stVar = new st(context, kqbVar, (byte) 15);
        this.L = stVar;
        stVar.setVisibility(8);
        stVar.addView(xp4Var, que.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        x04Var.addView(stVar, que.e(-1, -2, 80));
        if (z2) {
            gx9 gx9Var = gx9.b;
            if (z3) {
                zz3 zz3Var = new zz3(this, context);
                this.h0 = zz3Var;
                ?? obj2 = new Object();
                obj2.a = (byte) 1;
                obj2.b = zz3Var;
                arrayList.add(obj2);
                a04 a04Var = new a04(this, context);
                this.i0 = a04Var;
                sz4Var2.b(a04Var);
                a04Var.setClipToPadding(false);
                d24 d24Var = new d24(this);
                this.j0 = d24Var;
                a04Var.setLayoutManager(d24Var);
                a04Var.i(new b04(this));
                a04Var.setPadding(0, M, 0, gl.M(44.0f) + this.q2);
                ((ooa) a04Var.getItemAnimator()).m = false;
                c24 c24Var = new c24(this, context, true, Integer.MAX_VALUE);
                this.o0 = c24Var;
                a04Var.setAdapter(c24Var);
                this.k0 = new c24(this, context, false, 0);
                a04Var.setOnScrollListener(new w24(this, 2));
                a04Var.setOnTouchListener(new View.OnTouchListener(this) {
                    public final x24 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b = r3;
                        x24 x24Var = this.b;
                        switch (b) {
                            case 0:
                                ax2 e = ax2.e();
                                k14 k14Var2 = x24Var.Q;
                                x24Var.getMeasuredHeight();
                                return e.i(motionEvent, k14Var2, null, x24Var.h2, kqbVar);
                            case 1:
                                return ax2.e().i(motionEvent, x24Var.i0, x24Var.n0, x24Var.h2, kqbVar);
                            default:
                                ax2 e2 = ax2.e();
                                f04 f04Var = x24Var.E0;
                                x24Var.getMeasuredHeight();
                                return e2.i(motionEvent, f04Var, x24Var.B0, x24Var.h2, kqbVar);
                        }
                    }
                });
                ?? r10 = new z89(this) {
                    public final x24 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void e(int i6, View view2) {
                        int i7;
                        String str;
                        byte b = r2;
                        x24 x24Var = this.b;
                        switch (b) {
                            case 0:
                                a04 a04Var2 = x24Var.i0;
                                c24 c24Var2 = x24Var.k0;
                                c24 c24Var3 = x24Var.o0;
                                if (x24Var.u1 != null) {
                                    c24Var3.getClass();
                                    ArrayList arrayList2 = c24Var3.y;
                                    if (a04Var2.getAdapter() == c24Var3) {
                                        if (i6 >= 0) {
                                            int i8 = c24Var3.I;
                                            if (i6 < i8) {
                                                x24Var.u1.u(view2, x24Var.j1.get(i6), null, "gif", true, 0, 0);
                                                return;
                                            }
                                            if (i8 > 0) {
                                                i7 = (i6 - i8) - 1;
                                            } else {
                                                i7 = i6;
                                            }
                                            if (i7 >= 0 && i7 < arrayList2.size()) {
                                                x24Var.u1.u(view2, arrayList2.get(i7), null, c24Var3.n, true, 0, 0);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (a04Var2.getAdapter() == c24Var2 && i6 >= 0 && i6 < c24Var2.y.size()) {
                                        x24Var.u1.u(view2, c24Var2.y.get(i6), c24Var2.x, c24Var2.n, true, 0, 0);
                                        x24Var.W();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                r99 adapter = x24Var.E0.getAdapter();
                                s24 s24Var = x24Var.A0;
                                if (adapter == s24Var) {
                                    str = s24Var.O;
                                } else {
                                    str = null;
                                }
                                String str2 = str;
                                if (view2 instanceof m5b) {
                                    m5b m5bVar = (m5b) view2;
                                    if (m5bVar.getSticker() != null && y57.W3(m5bVar.getSticker()) && !pdc.h(k5.a(x24Var.d1).a).p()) {
                                        ax2.e().n(m5bVar);
                                        return;
                                    }
                                    ax2.e().k();
                                    if (!m5bVar.r) {
                                        m5bVar.r = true;
                                        m5bVar.n = 0.5f;
                                        m5bVar.y = 0L;
                                        l5b l5bVar = m5bVar.a;
                                        l5bVar.setAlpha(0.5f * m5bVar.I);
                                        l5bVar.invalidate();
                                        m5bVar.s = System.currentTimeMillis();
                                        m5bVar.invalidate();
                                        x24Var.u1.x(m5bVar, m5bVar.getSticker(), str2, m5bVar.getParentObject(), m5bVar.getSendAnimationData(), true, 0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                };
                this.n0 = r10;
                a04Var.setOnItemClickListener((z89) r10);
                zz3Var.addView(a04Var, que.c(-1.0f, -1));
                c04 c04Var = new c04(this, context);
                this.p0 = c04Var;
                zz3Var.addView(c04Var, new FrameLayout.LayoutParams(-1, gl.f1() + M));
                f14 f14Var = new f14(this, context, kqbVar);
                this.q0 = f14Var;
                f14Var.setType(gx9Var);
                f14Var.setUnderlineHeight(gl.f1());
                i = i3;
                f14Var.setIndicatorColor(y(i));
                f14Var.setUnderlineColor(y(i5));
                nrb.h(i4, kqbVar, f14Var);
                V();
                f14Var.setDelegate(new qz3(this, (byte) 2));
                c24Var.F("", "", true, true, true);
            } else {
                i = i3;
            }
            d04 d04Var = new d04(this, context, z5);
            this.y0 = d04Var;
            ot6.d0(i2).D(0);
            ot6.d0(i2).z();
            f04 f04Var = new f04(this, context);
            this.E0 = f04Var;
            sz4Var2.b(f04Var);
            g04 g04Var = new g04(this);
            this.F0 = g04Var;
            f04Var.setLayoutManager(g04Var);
            g04Var.O = new h04(this);
            sz4Var = sz4Var2;
            f04Var.setPadding(0, gl.M(36.0f), 0, gl.M(44.0f));
            f04Var.setClipToPadding(false);
            ?? obj3 = new Object();
            obj3.a = (byte) 2;
            obj3.b = d04Var;
            arrayList.add(obj3);
            this.A0 = new s24(this, context);
            p24 p24Var = new p24(this, context);
            this.z0 = p24Var;
            f04Var.setAdapter(p24Var);
            f04Var.setOnTouchListener(new View.OnTouchListener(this) {
                public final x24 b;

                {
                    this.b = this;
                }

                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b = r3;
                    x24 x24Var = this.b;
                    switch (b) {
                        case 0:
                            ax2 e = ax2.e();
                            k14 k14Var2 = x24Var.Q;
                            x24Var.getMeasuredHeight();
                            return e.i(motionEvent, k14Var2, null, x24Var.h2, kqbVar);
                        case 1:
                            return ax2.e().i(motionEvent, x24Var.i0, x24Var.n0, x24Var.h2, kqbVar);
                        default:
                            ax2 e2 = ax2.e();
                            f04 f04Var2 = x24Var.E0;
                            x24Var.getMeasuredHeight();
                            return e2.i(motionEvent, f04Var2, x24Var.B0, x24Var.h2, kqbVar);
                    }
                }
            });
            ?? r5 = new z89(this) {
                public final x24 b;

                {
                    this.b = this;
                }

                @Override
                public final void e(int i6, View view2) {
                    int i7;
                    String str;
                    byte b = r2;
                    x24 x24Var = this.b;
                    switch (b) {
                        case 0:
                            a04 a04Var2 = x24Var.i0;
                            c24 c24Var2 = x24Var.k0;
                            c24 c24Var3 = x24Var.o0;
                            if (x24Var.u1 != null) {
                                c24Var3.getClass();
                                ArrayList arrayList2 = c24Var3.y;
                                if (a04Var2.getAdapter() == c24Var3) {
                                    if (i6 >= 0) {
                                        int i8 = c24Var3.I;
                                        if (i6 < i8) {
                                            x24Var.u1.u(view2, x24Var.j1.get(i6), null, "gif", true, 0, 0);
                                            return;
                                        }
                                        if (i8 > 0) {
                                            i7 = (i6 - i8) - 1;
                                        } else {
                                            i7 = i6;
                                        }
                                        if (i7 >= 0 && i7 < arrayList2.size()) {
                                            x24Var.u1.u(view2, arrayList2.get(i7), null, c24Var3.n, true, 0, 0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (a04Var2.getAdapter() == c24Var2 && i6 >= 0 && i6 < c24Var2.y.size()) {
                                    x24Var.u1.u(view2, c24Var2.y.get(i6), c24Var2.x, c24Var2.n, true, 0, 0);
                                    x24Var.W();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        default:
                            r99 adapter = x24Var.E0.getAdapter();
                            s24 s24Var = x24Var.A0;
                            if (adapter == s24Var) {
                                str = s24Var.O;
                            } else {
                                str = null;
                            }
                            String str2 = str;
                            if (view2 instanceof m5b) {
                                m5b m5bVar = (m5b) view2;
                                if (m5bVar.getSticker() != null && y57.W3(m5bVar.getSticker()) && !pdc.h(k5.a(x24Var.d1).a).p()) {
                                    ax2.e().n(m5bVar);
                                    return;
                                }
                                ax2.e().k();
                                if (!m5bVar.r) {
                                    m5bVar.r = true;
                                    m5bVar.n = 0.5f;
                                    m5bVar.y = 0L;
                                    l5b l5bVar = m5bVar.a;
                                    l5bVar.setAlpha(0.5f * m5bVar.I);
                                    l5bVar.invalidate();
                                    m5bVar.s = System.currentTimeMillis();
                                    m5bVar.invalidate();
                                    x24Var.u1.x(m5bVar, m5bVar.getSticker(), str2, m5bVar.getParentObject(), m5bVar.getSendAnimationData(), true, 0);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            this.B0 = r5;
            f04Var.setOnItemClickListener((z89) r5);
            nrb.l(f04Var, 21, i4, kqbVar);
            d04Var.addView(f04Var);
            this.b0 = new lx6(f04Var, g04Var);
            j04 j04Var = new j04(this, context);
            this.H0 = j04Var;
            d04Var.addView(j04Var, new FrameLayout.LayoutParams(-1, gl.f1() + M));
            zp4 zp4Var2 = new zp4(context, kqbVar);
            this.I0 = zp4Var2;
            zp4Var2.setVisibility(8);
            zp4Var2.setOnBackClickListener(new View.OnClickListener(this) {
                public final x24 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    l24 l24Var;
                    byte b = r2;
                    x24 x24Var = this.b;
                    switch (b) {
                        case 0:
                            x14 x14Var = x24Var.T;
                            s14 s14Var = x14Var.c;
                            int childCount = s14Var.getChildCount();
                            for (int i52 = 0; i52 < childCount; i52++) {
                                ((yp4) s14Var.getChildAt(i52)).a(false, true);
                            }
                            x14Var.d = 0L;
                            x14Var.G.b.a(false, true);
                            x14Var.f();
                            return;
                        case 1:
                            s24 s24Var = x24Var.A0;
                            s14 s14Var2 = s24Var.c;
                            int childCount2 = s14Var2.getChildCount();
                            for (int i6 = 0; i6 < childCount2; i6++) {
                                ((yp4) s14Var2.getChildAt(i6)).a(false, true);
                            }
                            s24Var.d = 0L;
                            s24Var.R.a.a(false, true);
                            s24Var.f();
                            return;
                        case 2:
                            y14 y14Var = x24Var.u1;
                            if (y14Var != null) {
                                y14Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = x24Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                l24Var = x24Var.W;
                            } else if (currentItem == 1) {
                                l24Var = x24Var.p0;
                            } else {
                                l24Var = x24Var.H0;
                            }
                            if (l24Var != null) {
                                j24 j24Var = l24Var.d;
                                j24Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                j24Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                j24Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
            d04Var.addView(zp4Var2, new FrameLayout.LayoutParams(-1, M));
            z8 = z5;
            k04 k04Var = new k04(this, context, kqbVar, eVar, z8);
            this.C0 = k04Var;
            k04Var.setDragEnabled(true);
            k04Var.setWillNotDraw(false);
            k04Var.setType(gx9Var);
            k04Var.setUnderlineHeight(f04Var.canScrollVertically(-1) ? gl.f1() : 0);
            k04Var.setIndicatorColor(y(i));
            k04Var.setUnderlineColor(y(i5));
            if (viewGroup != null && z8) {
                l04 l04Var = new l04(this, context);
                this.D0 = l04Var;
                l04Var.addView(k04Var, que.e(-1, 36, 51));
                viewGroup.addView(l04Var, que.c(-2.0f, -1));
            } else {
                d04Var.addView(k04Var, que.e(-1, 36, 51));
            }
            X(true);
            k04Var.setDelegate(new qz3(this, (byte) 4));
            f04Var.setOnScrollListener(new w24(this, 0));
            xp4 xp4Var2 = new xp4(context, kqbVar);
            this.O = xp4Var2;
            st stVar2 = new st(context, kqbVar, (byte) 15);
            this.N = stVar2;
            stVar2.setVisibility(8);
            stVar2.addView(xp4Var2, que.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            d04Var.addView(stVar2, que.e(-1, -2, 80));
        } else {
            sz4Var = sz4Var2;
            z8 = z5;
        }
        this.e.clear();
        this.e.addAll(this.d);
        m04 m04Var = new m04(this, context);
        this.h = m04Var;
        sz4 sz4Var3 = sz4Var;
        m04Var.b(new kz4(sz4Var3, m04Var));
        m04Var.setOverScrollMode(2);
        r14 r14Var = new r14(this);
        this.M0 = r14Var;
        m04Var.setAdapter(r14Var);
        n04 n04Var = new n04(this, context);
        this.y = n04Var;
        n04Var.setHapticFeedbackEnabled(true);
        n04Var.setImageResource(2131232758);
        int u = z7 ? u(0.6f) : y(pqb.Jf);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n04Var.setColorFilter(new PorterDuffColorFilter(u, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        n04Var.setScaleType(scaleType);
        n04Var.setContentDescription(sc6.M0(2131754916, null));
        n04Var.setFocusable(true);
        n04Var.setOnClickListener(new Object());
        g1f.a(n04Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, que.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (gl.f1() / gl.p) + 40.0f));
        } else {
            addView(frameLayout, que.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        addView(frameLayout2, que.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n = frameLayout3;
        View view2 = new View(context);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, gl.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, que.e(-1, 48, 80));
            frameLayout3.addView(n04Var, que.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context);
                this.E = imageView;
                imageView.setImageResource(2131232761);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? u(0.6f) : y(pqb.Jf), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(sc6.M0(2131745215, null));
                g1f.a(imageView);
                frameLayout3.addView(imageView, que.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final x24 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view22) {
                        l24 l24Var;
                        byte b = r2;
                        x24 x24Var = this.b;
                        switch (b) {
                            case 0:
                                x14 x14Var = x24Var.T;
                                s14 s14Var = x14Var.c;
                                int childCount = s14Var.getChildCount();
                                for (int i52 = 0; i52 < childCount; i52++) {
                                    ((yp4) s14Var.getChildAt(i52)).a(false, true);
                                }
                                x14Var.d = 0L;
                                x14Var.G.b.a(false, true);
                                x14Var.f();
                                return;
                            case 1:
                                s24 s24Var = x24Var.A0;
                                s14 s14Var2 = s24Var.c;
                                int childCount2 = s14Var2.getChildCount();
                                for (int i6 = 0; i6 < childCount2; i6++) {
                                    ((yp4) s14Var2.getChildAt(i6)).a(false, true);
                                }
                                s24Var.d = 0L;
                                s24Var.R.a.a(false, true);
                                s24Var.f();
                                return;
                            case 2:
                                y14 y14Var = x24Var.u1;
                                if (y14Var != null) {
                                    y14Var.v();
                                    return;
                                }
                                return;
                            default:
                                int currentItem = x24Var.h.getCurrentItem();
                                if (currentItem == 0) {
                                    l24Var = x24Var.W;
                                } else if (currentItem == 1) {
                                    l24Var = x24Var.p0;
                                } else {
                                    l24Var = x24Var.H0;
                                }
                                if (l24Var != null) {
                                    j24 j24Var = l24Var.d;
                                    j24Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    j24Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    j24Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            uw7 uw7Var = new uw7(context, kqbVar);
            this.x = uw7Var;
            uw7Var.setViewPager(m04Var);
            uw7Var.setShouldExpand(false);
            uw7Var.setIndicatorHeight(gl.M(3.0f));
            uw7Var.setIndicatorColor(en2.o(y(pqb.Gf), 20));
            uw7Var.setUnderlineHeight(0);
            uw7Var.setTabPaddingLeftRight(gl.M(11.0f));
            uw7Var.setPadding(gl.M(4.0f), gl.M(11.0f), gl.M(4.0f), gl.M(11.0f));
            frameLayout3.addView(uw7Var, que.e(-2, 48, 81));
            uw7Var.setOnPageChangeListener(new p04(this, z8));
            ImageView imageView2 = new ImageView(context);
            this.F = imageView2;
            imageView2.setImageResource(2131232760);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? u(0.6f) : y(pqb.Jf), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(sc6.M0(2131745556, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, que.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            imageView2.setOnClickListener(new View.OnClickListener(this) {
                public final x24 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view22) {
                    l24 l24Var;
                    byte b = r2;
                    x24 x24Var = this.b;
                    switch (b) {
                        case 0:
                            x14 x14Var = x24Var.T;
                            s14 s14Var = x14Var.c;
                            int childCount = s14Var.getChildCount();
                            for (int i52 = 0; i52 < childCount; i52++) {
                                ((yp4) s14Var.getChildAt(i52)).a(false, true);
                            }
                            x14Var.d = 0L;
                            x14Var.G.b.a(false, true);
                            x14Var.f();
                            return;
                        case 1:
                            s24 s24Var = x24Var.A0;
                            s14 s14Var2 = s24Var.c;
                            int childCount2 = s14Var2.getChildCount();
                            for (int i6 = 0; i6 < childCount2; i6++) {
                                ((yp4) s14Var2.getChildAt(i6)).a(false, true);
                            }
                            s24Var.d = 0L;
                            s24Var.R.a.a(false, true);
                            s24Var.f();
                            return;
                        case 2:
                            y14 y14Var = x24Var.u1;
                            if (y14Var != null) {
                                y14Var.v();
                                return;
                            }
                            return;
                        default:
                            int currentItem = x24Var.h.getCurrentItem();
                            if (currentItem == 0) {
                                l24Var = x24Var.W;
                            } else if (currentItem == 1) {
                                l24Var = x24Var.p0;
                            } else {
                                l24Var = x24Var.H0;
                            }
                            if (l24Var != null) {
                                j24 j24Var = l24Var.d;
                                j24Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                j24Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                j24Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            addView(frameLayout3, que.d(56, 48.0f, (sc6.a0 ? 3 : 5) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            hf0 h0 = pqb.h0(gl.M(56.0f), y(i4), y(i4));
            g1f.a(n04Var);
            n04Var.setPadding(0, 0, gl.M(2.0f), 0);
            n04Var.setBackground(h0);
            n04Var.setContentDescription(sc6.M0(2131754916, null));
            n04Var.setFocusable(true);
            frameLayout3.addView(n04Var, que.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(m04Var, 0, que.e(-1, -1, 51));
        wb wbVar = new wb(context, (byte) 18);
        this.O0 = wbVar;
        int M2 = gl.M(6.0f);
        int i6 = pqb.hg;
        ShapeDrawable b0 = pqb.b0(M2, y(i6));
        jrb M3 = nrb.M(i6);
        wbVar.setBackground(b0);
        nrb.j(wbVar, b0, M3, null, kqbVar);
        nrb.X(wbVar, pqb.gg, kqbVar);
        wbVar.setPadding(gl.M(12.0f), gl.M(7.0f), gl.M(12.0f), gl.M(7.0f));
        char c = 16;
        wbVar.setGravity(16);
        wbVar.setTextSize(1, 14.0f);
        wbVar.setVisibility(4);
        addView(wbVar, que.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.D1 = gl.M(gl.P1() ? 40.0f : 32.0f);
        Field field2 = kx3.f;
        kx3 kx3Var = new kx3(new jx3(context, kqbVar));
        Field field3 = kx3.f;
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
            kx3.f = field3;
        }
        if (field3 != null) {
            try {
                kx3Var.a = (ViewTreeObserver.OnScrollChangedListener) field3.get(kx3Var);
                kx3.f.set(kx3Var, kx3.g);
            } catch (Exception unused3) {
                kx3Var.a = null;
            }
        }
        this.C1 = kx3Var;
        kx3Var.c.setOnSelectionUpdateListener(new t82(this, (byte) 24));
        this.B1 = ce7.d1().getInt("selected_page", 0);
        HashMap hashMap = yv3.h;
        if (!yv3.k) {
            yv3.k = true;
            SharedPreferences d1 = ce7.d1();
            try {
                hashMap.clear();
                if (d1.contains("emojis")) {
                    String string = d1.getString("emojis", "");
                    if (string != null && string.length() > 0) {
                        String[] split = string.split(",");
                        int length = split.length;
                        int i7 = 0;
                        while (i7 < length) {
                            String[] split2 = split[i7].split("=");
                            long longValue = Utilities.A(split2[0]).longValue();
                            char c2 = c;
                            StringBuilder sb = new StringBuilder();
                            String[] strArr = split;
                            int i8 = i7;
                            int i9 = length;
                            long j = longValue;
                            for (int i10 = 0; i10 < 4; i10++) {
                                sb.insert(0, (char) j);
                                j >>= c2;
                                if (j == 0) {
                                    break;
                                }
                            }
                            if (sb.length() > 0) {
                                hashMap.put(sb.toString(), Utilities.z(split2[1]));
                            }
                            i7 = i8 + 1;
                            c = c2;
                            split = strArr;
                            length = i9;
                        }
                    }
                    d1.edit().remove("emojis").commit();
                    yv3.r();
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
                    int i11 = 0;
                    while (true) {
                        String[] strArr2 = yv3.o;
                        if (i11 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i11], Integer.valueOf(strArr2.length - i11));
                        i11++;
                    }
                    d1.edit().putBoolean("filled_default", true).commit();
                    yv3.r();
                }
                yv3.s();
            } catch (Exception e) {
                yc4.g(e, true);
            }
            try {
                String string3 = d1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        yv3.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z10 = true;
                yc4.g(e2, true);
                h14Var = h14Var2;
                z9 = false;
            }
        }
        h14Var = h14Var2;
        z9 = false;
        z10 = true;
        h14Var.F(z9);
        H(z10, z2, z3, z9);
        if (Build.VERSION.SDK_INT >= 31) {
            dr3 dr3Var = new dr3(z9);
            this.k2 = dr3Var;
            sz4Var3.a(dr3Var);
            o05 o05Var = new o05(null);
            o05Var.f = l05Var;
            o05Var.d = dr3Var;
            o05Var.e = -2;
            ll0Var = new ll0(o05Var, o05Var, o05Var);
            ll0Var.k = true;
            int M4 = gl.M(l96.e(262144) ? 8.0f : 48.0f);
            ll0Var.d = M4;
            ll0Var.e = M4;
            ll0Var.j = sz4Var3;
        } else {
            ll0Var = new ll0(l05Var, l05Var, l05Var);
            ll0Var.j = sz4Var3;
            this.k2 = null;
        }
        this.l2 = new mr0(this, (byte) 4);
        setBlurredBackgroundDrawableFactory(ll0Var);
        sz4Var3.i(this);
        sz4Var3.a = new qz3(this, (byte) 0);
    }

    public static String c(String str, String str2) {
        String str3;
        String str4;
        boolean z = true;
        if (sr2.c(str) != null) {
            if (sr2.c(str) == null) {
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
        if (yv3.b(str)) {
            str = ks2.n(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = ks2.n(2, 0, str);
        } else if (length > 3 && str.charAt(str.length() - 3) == 8205) {
            str3 = str.substring(str.length() - 3);
            str = ks2.n(3, 0, str);
        } else {
            str3 = null;
        }
        String i = b00.i(str, str2);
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
        hba hbaVar = this.M2;
        if (hbaVar != null) {
            hbaVar.a();
            this.M2 = null;
        }
        hba hbaVar2 = this.N2;
        if (hbaVar2 != null) {
            hbaVar2.a();
            this.N2 = null;
            this.O2 = false;
        }
    }

    public final void B(boolean z, boolean z2) {
        k24 k24Var;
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
        m04 m04Var = this.h;
        if (i != 0 && !z && this.e.size() != 1) {
            int i2 = this.B1;
            if (i2 == 1) {
                K(false, false);
                if (!this.v0 && !this.w0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                P(z3, false);
                if (m04Var.getCurrentItem() != 2) {
                    m04Var.x(2, false);
                }
                k04 k04Var = this.C0;
                if (k04Var != null) {
                    this.T0 = true;
                    int i3 = this.H1;
                    if (i3 >= 0) {
                        k04Var.m(i3);
                    } else {
                        int i4 = this.G1;
                        if (i4 >= 0) {
                            k04Var.m(i4);
                        } else {
                            k04Var.m(this.F1);
                        }
                    }
                    this.T0 = false;
                    this.F0.g1(0, 0);
                }
            } else if (i2 == 2) {
                K(false, false);
                P(false, false);
                if (m04Var.getCurrentItem() != 1) {
                    m04Var.x(1, false);
                }
                f14 f14Var = this.q0;
                if (f14Var != null) {
                    f14Var.m(0);
                }
                c04 c04Var = this.p0;
                if (c04Var != null && (k24Var = c04Var.r) != null) {
                    k24Var.L1(null);
                }
            }
        } else {
            K(true, false);
            P(false, false);
            if (m04Var.getCurrentItem() != 0) {
                m04Var.x(0, !z);
            }
            if (z2) {
                gl.e3(new pz3(this, (byte) 3), 350L);
            }
        }
        L(true);
    }

    public final void C() {
        p24 p24Var = this.z0;
        if (p24Var != null) {
            p24Var.f();
        }
        s24 s24Var = this.A0;
        if (s24Var != null) {
            s24Var.f();
        }
        if (ax2.e().E) {
            ax2.e().b();
        }
        ax2.e().k();
    }

    public final void D(int i) {
        y14 y14Var = this.u1;
        if ((y14Var != null && y14Var.z()) || i == 0) {
            return;
        }
        HorizontalScrollView x = x(i);
        this.R0[i] = 0;
        x.setTranslationY(0.0f);
    }

    public final void E(int i, int i2) {
        y04 y04Var = this.R;
        View m = y04Var.m(i);
        int K0 = y04Var.K0();
        int i3 = 1;
        if ((m == null && Math.abs(i - K0) > y04Var.J * 9.0f) || !kha.c()) {
            if (y04Var.K0() < i) {
                i3 = 0;
            }
            lx6 lx6Var = this.c0;
            lx6Var.b = i3;
            lx6Var.k(i, i2, false, false);
            return;
        }
        this.K0 = true;
        jw3 jw3Var = new jw3((byte) 1, this.Q.getContext(), this);
        jw3Var.a = i;
        jw3Var.p = i2;
        y04Var.v0(jw3Var);
    }

    public final void F(int i, int i2) {
        g04 g04Var = this.F0;
        View m = g04Var.m(i);
        int K0 = g04Var.K0();
        int i3 = 1;
        if (m == null && Math.abs(i - K0) > 40) {
            if (g04Var.K0() < i) {
                i3 = 0;
            }
            lx6 lx6Var = this.b0;
            lx6Var.b = i3;
            lx6Var.k(i, i2, false, false);
            return;
        }
        this.K0 = true;
        this.E0.B0(i);
    }

    public final void G(g24 g24Var, String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        y14 y14Var;
        e31 e31Var;
        if (g24Var != null) {
            if (g24Var.getSpan() != null) {
                if (this.u1 != null) {
                    long j = g24Var.getSpan().documentId;
                    TLRPC.Document document = g24Var.getSpan().document;
                    l14 l14Var = g24Var.e;
                    if (l14Var != null && l14Var.i) {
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
                            l14 l14Var2 = (l14) arrayList.get(i);
                            int i2 = 0;
                            while (true) {
                                ArrayList arrayList2 = l14Var2.c;
                                if (arrayList2 != null && i2 < arrayList2.size()) {
                                    if (((TLRPC.Document) l14Var2.c.get(i2)).id == j) {
                                        document = (TLRPC.Document) l14Var2.c.get(i2);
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
                        str4 = y57.U(document);
                    } else {
                        str4 = null;
                    }
                    if (!y57.m3(document) && !pdc.h(i3).p() && (((y14Var = this.u1) == null || !y14Var.h()) && !this.V0 && !z)) {
                        L(false);
                        e eVar = this.Z1;
                        if (eVar != null) {
                            e31Var = e31.b0(eVar);
                        } else {
                            e31Var = new e31(this.r, this.a2);
                        }
                        if (!this.i2 && eVar != null) {
                            e31Var.K(2131624187, gl.T2(sc6.M0(2131743510, null)), sc6.M0(2131747536, null), new pz3(this, (byte) 5)).j();
                        } else {
                            e31Var.r(document, gl.T2(sc6.M0(2131743511, null)), sc6.M0(2131746754, null), new pz3(this, (byte) 4)).j();
                        }
                        this.i2 = !this.i2;
                        return;
                    }
                    this.D2 = SystemClock.elapsedRealtime();
                    L(true);
                    d("animated_" + j);
                    this.u1.w(j, document, str4, g24Var.c);
                    return;
                }
                return;
            }
            this.D2 = SystemClock.elapsedRealtime();
            L(true);
            if (str != null) {
                str2 = str;
            } else {
                str2 = (String) g24Var.getTag();
            }
            new SpannableStringBuilder().append((CharSequence) str2);
            if (str == null) {
                if (!g24Var.c && (str3 = (String) yv3.j.get(str2)) != null) {
                    str2 = c(str2, str3);
                }
                d(str2);
                y14 y14Var2 = this.u1;
                if (y14Var2 != null) {
                    y14Var2.m(yv3.c(str2));
                    return;
                }
                return;
            }
            y14 y14Var3 = this.u1;
            if (y14Var3 != null) {
                y14Var3.m(yv3.c(str));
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
            if (((t24) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((t24) arrayList2.get(i));
            }
            if (((t24) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((t24) arrayList2.get(i));
            }
            if (((t24) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((t24) arrayList2.get(i));
            }
            i++;
        }
        uw7 uw7Var = this.x;
        if (uw7Var != null) {
            if (arrayList.size() > 1) {
                z5 = true;
            }
            gl.U3(uw7Var, z5, 1.0f, true, z4);
        }
        m04 m04Var = this.h;
        if (m04Var != null) {
            m04Var.setAdapter(null);
            m04Var.setAdapter(this.M0);
            if (uw7Var != null) {
                uw7Var.setViewPager(m04Var);
            }
        }
    }

    public final void I(final xp4 xp4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        s24 s24Var;
        x14 x14Var;
        if (stickerSet != null) {
            if (!z || (x14Var = this.T) == null || x14Var.d == stickerSet.id) {
                if (!z && (s24Var = this.A0) != null && s24Var.d != stickerSet.id) {
                    return;
                }
                final boolean D0 = ot6.d0(this.d1).D0(stickerSet.id, true);
                boolean z3 = stickerSet.masks;
                if (D0) {
                    if (z3) {
                        G = sc6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                    } else {
                        boolean z4 = stickerSet.emojis;
                        int i = stickerSet.count;
                        if (z4) {
                            G = sc6.G(i, "RemoveManyEmojiCount", new Object[0]);
                        } else {
                            G = sc6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    }
                } else if (z3) {
                    G = sc6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                } else {
                    boolean z5 = stickerSet.emojis;
                    int i2 = stickerSet.count;
                    if (z5) {
                        G = sc6.G(i2, "AddManyEmojiCount", new Object[0]);
                    } else {
                        G = sc6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                }
                xp4Var.i(G, z2, true);
                xp4Var.m0.a(!D0, z2);
                xp4Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        int i3;
                        x24 x24Var = x24.this;
                        ot6 d0 = ot6.d0(x24Var.d1);
                        Context context = x24Var.getContext();
                        if (D0) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        int i4 = i3;
                        e eVar = x24Var.Z1;
                        FrameLayout frameLayout = x24Var.s;
                        xp4 xp4Var2 = xp4Var;
                        TLObject tLObject2 = tLObject;
                        TLRPC.StickerSet stickerSet2 = stickerSet;
                        TLRPC.Document document2 = document;
                        boolean z6 = z;
                        d0.j2(context, tLObject2, document2, i4, eVar, frameLayout, false, true, new k9a(x24Var, xp4Var2, tLObject2, stickerSet2, document2, z6), false);
                        x24Var.I(xp4Var2, tLObject2, stickerSet2, document2, z6, true);
                    }
                });
            }
        }
    }

    public final void J(long j, boolean z, boolean z2) {
        int i;
        View childAt;
        float f;
        uw7 uw7Var = this.x;
        if (uw7Var != null) {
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
            LinearLayout linearLayout = uw7Var.d;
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
                m04 m04Var = this.h;
                int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (z2) {
                    if (i2 != 0 && m04Var.getCurrentItem() != 0) {
                        K(true, true);
                        P(false, true);
                        m04Var.x(0, false);
                    }
                } else if (i2 != 0 && m04Var.getCurrentItem() != 1) {
                    K(false, true);
                    P(false, true);
                    m04Var.x(1, false);
                }
            }
        }
    }

    public final void K(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        n04 n04Var = this.y;
        Object tag = n04Var.getTag();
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
            n04Var.setTag(num);
            int i = 0;
            float f5 = 0.0f;
            if (z2) {
                if (z) {
                    n04Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.G = animatorSet2;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(n04Var, View.ALPHA, f3);
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(n04Var, View.SCALE_X, f4);
                if (z) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(n04Var, View.SCALE_Y, f5));
                this.G.setDuration(200L);
                this.G.setInterpolator(t43.g);
                this.G.addListener(new u04(this, z, (byte) 0));
                this.G.start();
                return;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            n04Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            n04Var.setScaleX(f2);
            if (z) {
                f5 = 1.0f;
            }
            n04Var.setScaleY(f5);
            if (!z) {
                i = 4;
            }
            n04Var.setVisibility(i);
        }
    }

    public final void L(boolean z) {
        Integer num;
        this.I = 0.0f;
        y14 y14Var = this.u1;
        if (y14Var != null && y14Var.z()) {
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

    public final void M(boolean z, boolean z2) {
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
            this.a0.setInterpolator(t43.g);
            this.a0.addListener(new ln2(this, (byte) 17));
            this.a0.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        view.setAlpha(f);
    }

    public final void N(boolean z) {
        for (int i = 0; i < 3; i++) {
            r65 v = v(i);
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

    public final void O(boolean z, boolean z2, boolean z3) {
        float f;
        float translationY;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.Chat M0 = ce7.s1(this.d1).M0(Long.valueOf(this.v1));
        if (M0 != null) {
            wb wbVar = this.O0;
            if (z) {
                if (!fd2.N(M0) && (tL_chatBannedRights = M0.default_banned_rights) != null && (tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    e eVar = this.Z1;
                    if (!(eVar instanceof cv1) || !((cv1) eVar).U4()) {
                        if (z2) {
                            wbVar.setText(sc6.M0(2131749309, null));
                        } else if (z3) {
                            wbVar.setText(sc6.M0(2131749308, null));
                        } else {
                            wbVar.setText(sc6.M0(2131749302, null));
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
                            wbVar.setText(sc6.M0(2131753928, null));
                        } else if (z3) {
                            wbVar.setText(sc6.M0(2131753954, null));
                        } else {
                            wbVar.setText(sc6.M0(2131753919, null));
                        }
                    } else {
                        if (z2) {
                            wbVar.setText(sc6.a0("AttachPlainRestricted", null, 2131753929, sc6.v(M0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = M0.banned_rights;
                        if (z3) {
                            wbVar.setText(sc6.a0("AttachGifRestricted", null, 2131753955, sc6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            wbVar.setText(sc6.a0("AttachStickersRestricted", null, 2131753920, sc6.v(tL_chatBannedRights3.until_date)));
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
            vz3 vz3Var = this.Q2;
            if (vz3Var != null) {
                gl.r(vz3Var);
            }
            if (z) {
                vz3 vz3Var2 = new vz3(this, z2, z3, (byte) 0);
                this.Q2 = vz3Var2;
                gl.e3(vz3Var2, 3500L);
            }
            this.P2.setDuration(320L);
            this.P2.setInterpolator(t43.h);
            this.P2.start();
        }
    }

    public final void P(boolean z, boolean z2) {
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
                this.H.setInterpolator(t43.g);
                this.H.addListener(new u04(this, z, (byte) 1));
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

    public final void Q(boolean z) {
        a04 a04Var = this.i0;
        if (a04Var != null) {
            int childCount = a04Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = a04Var.getChildAt(i);
                if (childAt instanceof ex2) {
                    ImageReceiver photoImage = ((ex2) childAt).getPhotoImage();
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

    public final void S() {
        l24 l24Var;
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
        dz3 dz3Var;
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
            int i = pqb.zf;
            setBackgroundColor(y(i));
            if (this.e0) {
                view.setBackgroundColor(y(i));
            }
        } else {
            Drawable background = getBackground();
            int y16 = y(pqb.zf);
            if (background != null && (background != this.G2 || y16 != this.H2)) {
                this.G2 = background;
                this.H2 = y16;
                background.setColorFilter(new PorterDuffColorFilter(y16, PorterDuff.Mode.MULTIPLY));
            }
        }
        c14 c14Var = this.J;
        if (c14Var != null) {
            if (this.v0) {
                c14Var.setBackgroundColor(y(pqb.zf));
                this.P.setBackgroundColor(y(pqb.Cf));
            } else {
                c14Var.setBackground(null);
            }
        }
        kx3 kx3Var = this.C1;
        if (kx3Var != null) {
            kx3Var.c.a();
        }
        int i2 = 0;
        while (true) {
            l24Var = this.W;
            z = this.j2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                l24Var = this.H0;
            } else if (i2 != 1) {
                l24Var = this.p0;
            }
            if (l24Var != null) {
                j24 j24Var = l24Var.d;
                FrameLayout frameLayout = l24Var.n;
                boolean z4 = this.v0;
                View view2 = l24Var.f;
                if (z4) {
                    view2.setBackgroundColor(y(pqb.zf));
                } else {
                    view2.setBackground(null);
                }
                l24Var.e.setBackgroundColor(y(pqb.Cf));
                ny9 ny9Var = l24Var.c;
                if (z) {
                    y12 = u(0.4f);
                } else {
                    y12 = y(pqb.Bf);
                }
                ny9Var.a(y12);
                Drawable background2 = frameLayout.getBackground();
                if (z) {
                    y13 = u(0.06f);
                } else {
                    y13 = y(pqb.Af);
                }
                pqb.A1(y13, background2);
                frameLayout.invalidate();
                if (z) {
                    y14 = u(0.45f);
                } else {
                    y14 = y(pqb.Bf);
                }
                j24Var.setHintTextColor(y14);
                if (z) {
                    y15 = u(0.8f);
                } else {
                    y15 = y(pqb.G6);
                }
                j24Var.setTextColor(y15);
            }
            i2++;
        }
        Paint paint = this.t1;
        if (paint != null) {
            paint.setColor(y(pqb.Sf));
        }
        k14 k14Var = this.Q;
        if (k14Var != null) {
            k14Var.setGlowColor(y(pqb.zf));
        }
        f04 f04Var = this.E0;
        if (f04Var != null) {
            f04Var.setGlowColor(y(pqb.zf));
        }
        k04 k04Var = this.C0;
        if (k04Var != null) {
            k04Var.setIndicatorColor(y(pqb.If));
            k04Var.setUnderlineColor(y(pqb.Cf));
            if (this.v0) {
                k04Var.setBackgroundColor(y(pqb.zf));
            } else {
                k04Var.setBackground(null);
            }
        }
        f14 f14Var = this.q0;
        if (f14Var != null) {
            f14Var.setIndicatorColor(y(pqb.If));
            f14Var.setUnderlineColor(y(pqb.Cf));
            if (this.v0) {
                f14Var.setBackgroundColor(y(pqb.zf));
            } else {
                f14Var.setBackground(null);
            }
        }
        if (z) {
            y = u(0.6f);
        } else {
            y = y(pqb.Jf);
        }
        if (y != this.I2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.I2 = y;
        n04 n04Var = this.y;
        if (n04Var != null) {
            if (z2) {
                n04Var.setColorFilter(new PorterDuffColorFilter(y, PorterDuff.Mode.MULTIPLY));
            }
            if (l24Var == null) {
                Drawable background3 = n04Var.getBackground();
                int i3 = pqb.zf;
                pqb.F1(background3, y(i3), false);
                pqb.F1(n04Var.getBackground(), y(i3), true);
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
                ((ShapeDrawable) wbVar.getBackground()).getPaint().setColor(y(pqb.hg));
                wbVar.invalidate();
            }
            wbVar.setTextColor(y(pqb.gg));
        }
        c24 c24Var = this.k0;
        if (c24Var != null) {
            e24 e24Var = c24Var.e;
            int i4 = pqb.Df;
            int y17 = y(i4);
            if (y17 != this.J2) {
                this.J2 = y17;
                e24Var.a.setColorFilter(new PorterDuffColorFilter(y17, PorterDuff.Mode.MULTIPLY));
            }
            e24Var.b.setTextColor(y(i4));
            e24Var.c.setProgressColor(y(pqb.h6));
        }
        int y18 = y(pqb.Fi);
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
                y10 = y(pqb.Ff);
            }
            pqb.C1(drawable, y10, false);
            Drawable drawable2 = drawableArr[i5];
            if (z) {
                y11 = u(0.8f);
            } else {
                y11 = y(pqb.Gf);
            }
            pqb.C1(drawable2, y11, true);
            i5++;
        }
        if (c14Var != null && (dz3Var = c14Var.y) != null) {
            dz3Var.d();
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
                y8 = y(pqb.Ef);
            }
            pqb.C1(drawable3, y8, false);
            Drawable drawable4 = drawableArr2[i6];
            if (z) {
                y9 = u(0.8f);
            } else {
                y9 = y(pqb.Gf);
            }
            pqb.C1(drawable4, y9, true);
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
                y6 = y(pqb.Ef);
            }
            pqb.C1(drawable5, y6, false);
            Drawable drawable6 = drawableArr3[i7];
            if (z) {
                y7 = u(0.8f);
            } else {
                y7 = y(pqb.Gf);
            }
            pqb.C1(drawable6, y7, true);
            i7++;
        }
        dqb dqbVar = this.b2;
        if (dqbVar != null) {
            if (z) {
                y4 = u(0.4f);
            } else {
                y4 = y(pqb.Ff);
            }
            pqb.C1(dqbVar, y4, false);
            if (z) {
                y5 = u(0.8f);
            } else {
                y5 = y(pqb.Gf);
            }
            pqb.C1(dqbVar, y5, true);
        }
        dqb dqbVar2 = this.c2;
        if (dqbVar2 != null) {
            if (z) {
                y2 = u(0.4f);
            } else {
                y2 = y(pqb.If);
            }
            pqb.C1(dqbVar2, y2, false);
            if (z) {
                y3 = u(0.8f);
            } else {
                y3 = y(pqb.If);
            }
            pqb.C1(dqbVar2, y3, true);
        }
    }

    public final void T() {
        k14 k14Var = this.Q;
        if (k14Var != null) {
            for (int i = 0; i < k14Var.getChildCount(); i++) {
                View childAt = k14Var.getChildAt(i);
                if (childAt instanceof p14) {
                    ((p14) childAt).a(true);
                }
            }
        }
    }

    public final void U(int i) {
        int i2;
        if (!this.g0) {
            int i3 = -1;
            if (i != -1) {
                int size = getRecentEmoji().size() + (this.e0 ? 1 : 0);
                h14 h14Var = this.S;
                int i4 = h14Var.c;
                ArrayList arrayList = h14Var.y;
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
                        String[][] strArr = sx3.f;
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
                        ArrayList<l14> emojipacks = getEmojipacks();
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                break;
                            } else if (((Integer) arrayList.get(size2)).intValue() <= i) {
                                l14 l14Var = (l14) this.r1.get(size2);
                                while (i5 < emojipacks.size()) {
                                    long j = emojipacks.get(i5).b.id;
                                    long j2 = l14Var.b.id;
                                    if (j == j2 && (!l14Var.g || (!l14Var.f && !this.q1.contains(Long.valueOf(j2))))) {
                                        char[] cArr = sx3.a;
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

    public final void V() {
        boolean z;
        boolean z2;
        int i;
        k24 k24Var;
        int i2;
        boolean z3;
        boolean z4;
        f14 f14Var = this.q0;
        int currentPosition = f14Var.getCurrentPosition();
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
        f14Var.d(false);
        this.s0 = -2;
        this.t0 = -2;
        this.u0 = -2;
        Drawable[] drawableArr = this.a1;
        if (!isEmpty) {
            this.s0 = 0;
            f14Var.b(0, drawableArr[0]).setContentDescription(sc6.M0(2131746083, null));
            i = 1;
        } else {
            i = 0;
        }
        this.t0 = i;
        f14Var.b(1, drawableArr[1]).setContentDescription(sc6.M0(2131750791, null));
        this.u0 = i + 1;
        Typeface typeface = gl.a;
        int i4 = this.d1;
        ArrayList arrayList = ce7.s1(i4).y3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            uv3 g = yv3.g(str);
            if (g != null) {
                TLRPC.Document V = ot6.d0(i4).V(str);
                String k = ck9.k(i5 + 3, "tab");
                int i6 = f14Var.y;
                f14Var.y = i6 + 1;
                k6b k6bVar = (k6b) f14Var.n.get(k);
                if (k6bVar != null) {
                    f14Var.g(k, k6bVar, i6);
                    i2 = currentPosition;
                    z3 = z2;
                } else {
                    i2 = currentPosition;
                    z3 = z2;
                    k6bVar = new k6b(f14Var.getContext(), 2);
                    k6bVar.setFocusable(true);
                    k6bVar.setOnClickListener(new up8(f14Var, (byte) 13));
                    k6bVar.setExpanded(f14Var.g0);
                    k6bVar.a(f14Var.j0);
                    f14Var.e.addView(k6bVar, i6);
                }
                k6bVar.d = false;
                k6bVar.setTag(2131296463, Integer.valueOf(i6));
                k6bVar.setTag(2131296593, g);
                k6bVar.setTag(2131296587, V);
                if (i6 == f14Var.E) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                k6bVar.setSelected(z4);
                f14Var.h.put(k, k6bVar);
                k6bVar.setContentDescription(str);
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
        f14Var.h();
        f14Var.q();
        if (z && isEmpty) {
            f14Var.m(this.t0);
            c04 c04Var = this.p0;
            if (c04Var != null && (k24Var = c04Var.r) != null) {
                k24Var.L1(null);
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = zjc.a;
        if (f14Var.isLaidOut()) {
            if (!isEmpty) {
                if (!z5) {
                    f14Var.k(i7 + 1, 0);
                }
            } else if (z5) {
                f14Var.k(i7 - 1, 0);
            }
        }
    }

    public final void W() {
        c24 c24Var;
        int size = this.j1.size();
        long p = ot6.p(Integer.MAX_VALUE, this.j1);
        ArrayList arrayList = new ArrayList(ot6.d0(this.d1).j0);
        this.j1 = arrayList;
        long p2 = ot6.p(Integer.MAX_VALUE, arrayList);
        if ((this.q0 != null && size == 0 && !this.j1.isEmpty()) || (size != 0 && this.j1.isEmpty())) {
            V();
        }
        if ((size != this.j1.size() || p != p2) && (c24Var = this.o0) != null) {
            c24Var.f();
        }
    }

    public final void X(boolean z) {
        boolean z2;
        TLRPC.Document document;
        boolean z3;
        byte b;
        boolean z4;
        kqb kqbVar;
        boolean z5;
        boolean z6;
        ArrayList<TLRPC.Document> arrayList;
        boolean z7;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        int i;
        final k04 k04Var = this.C0;
        if (k04Var != null) {
            drb drbVar = k04Var.e;
            if (k04Var.s != null) {
                return;
            }
            this.G1 = -2;
            this.H1 = -2;
            this.I1 = -2;
            this.J1 = -2;
            final byte b2 = 0;
            this.f0 = false;
            this.F1 = 0;
            int currentPosition = k04Var.getCurrentPosition();
            if (getParent() != null && getVisibility() == 0 && (this.z1.size() != 0 || this.A1.size() != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            k04Var.d(z2);
            int i2 = this.d1;
            ot6 d0 = ot6.d0(i2);
            SharedPreferences sharedPreferences = ce7.s1(i2).Z3;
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
            v24 v24Var = this.G0;
            if (v24Var != null) {
                v24Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.Z0;
            kqb kqbVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList4.get(0)).set.id)) {
                if (d0.v0[0].isEmpty()) {
                    i = 2;
                } else {
                    i = 3;
                }
                k6b c = k04Var.c(i, drawableArr[i]);
                c.h.setText(sc6.M0(2131750788, null));
                c.setContentDescription(sc6.M0(2131750790, null));
                int i4 = this.F1;
                this.I1 = i4;
                this.F1 = i4 + 1;
            }
            if (!this.l1.isEmpty()) {
                int i5 = this.F1;
                this.H1 = i5;
                this.F1 = i5 + 1;
                k6b c2 = k04Var.c(1, drawableArr[1]);
                c2.h.setText(sc6.M0(2131750795, null));
                c2.setContentDescription(sc6.M0(2131750798, null));
            }
            if (!this.k1.isEmpty()) {
                int i6 = this.F1;
                this.G1 = i6;
                this.F1 = i6 + 1;
                k6b c3 = k04Var.c(0, drawableArr[0]);
                c3.h.setText(sc6.M0(2131746082, null));
                c3.setContentDescription(sc6.M0(2131746083, null));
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
            ArrayList w0 = ce7.s1(i2).w0(arrayList6);
            for (int i8 = 0; i8 < w0.size(); i8++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) w0.get(i8);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.K1 != null) {
                long j4 = ce7.s1(i2).Z3.getLong("group_hide_stickers_" + this.K1.id, -1L);
                TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(this.K1.id));
                if (M0 != null && this.K1.stickerset != null && fd2.N(M0)) {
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
                    TLRPC.Chat M02 = ce7.s1(i2).M0(Long.valueOf(this.K1.id));
                    if (M02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.f0 = true;
                        String str = "chat" + M02.id;
                        int i10 = k04Var.y;
                        k04Var.y = i10 + 1;
                        k6b k6bVar = (k6b) k04Var.n.get(str);
                        if (k6bVar != null) {
                            k04Var.g(str, k6bVar, i10);
                        } else {
                            k6bVar = new k6b(k04Var.getContext(), b2);
                            k6bVar.setFocusable(true);
                            k6bVar.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    k04 k04Var2 = k04Var;
                                    switch (b3) {
                                        case 0:
                                            k04Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                        default:
                                            k04Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                            return;
                                    }
                                }
                            });
                            drbVar.addView(k6bVar, i10);
                            k6bVar.x = true;
                            rb0 rb0Var = new rb0(kqbVar2);
                            rb0Var.s(gl.M(14.0f));
                            rb0Var.p(M02);
                            int i11 = k04Var.a;
                            de0 de0Var = k6bVar.e;
                            de0Var.setLayerNum(i11);
                            de0Var.g(M02, rb0Var);
                            de0Var.setAspectFit(true);
                            k6bVar.setExpanded(k04Var.g0);
                            k6bVar.a(k04Var.j0);
                            k6bVar.h.setText(M02.title);
                        }
                        k6bVar.d = true;
                        k6bVar.setTag(2131296463, Integer.valueOf(i10));
                        if (i10 == k04Var.E) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        k6bVar.setSelected(z5);
                        k04Var.h.put(str, k6bVar);
                    }
                    b = 0;
                    kqbVar = null;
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
                    Object x = tc4.x(tL_messages_stickerSet5.set.thumbs, 90, z3, null, z3);
                    if (x == null || tL_messages_stickerSet5.set.gifs) {
                        x = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i13 = k04Var.y;
                    k04Var.y = i13 + 1;
                    k6b k6bVar2 = (k6b) k04Var.n.get(str2);
                    if (k6bVar2 != null) {
                        k04Var.g(str2, k6bVar2, i13);
                    } else {
                        k6bVar2 = new k6b(k04Var.getContext(), 0);
                        k6bVar2.setFocusable(true);
                        k6bVar2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                byte b3 = b2;
                                k04 k04Var2 = k04Var;
                                switch (b3) {
                                    case 0:
                                        k04Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                    default:
                                        k04Var2.f.a(((Integer) view.getTag(2131296463)).intValue());
                                        return;
                                }
                            }
                        });
                        k6bVar2.setExpanded(k04Var.g0);
                        k6bVar2.a(k04Var.j0);
                        drbVar.addView(k6bVar2, i13);
                    }
                    k6bVar2.e.setLayerNum(k04Var.a);
                    b = 0;
                    k6bVar2.d = false;
                    k6bVar2.setTag(x);
                    k6bVar2.setTag(2131296463, Integer.valueOf(i13));
                    k6bVar2.setTag(2131296593, tL_messages_stickerSet5);
                    k6bVar2.setTag(2131296587, document);
                    if (i13 == k04Var.E) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    k6bVar2.setSelected(z4);
                    k04Var.h.put(str2, k6bVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    kqbVar = null;
                    sb.append(sc6.M0(2131754752, null));
                    k6bVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                kqbVar2 = kqbVar;
            }
            k04Var.h();
            k04Var.q();
            if (currentPosition != 0) {
                k04Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Y() {
        boolean z;
        int i;
        l04 l04Var = this.D0;
        k04 k04Var = this.C0;
        if (k04Var != null && l04Var == null && this.u1 != null) {
            k04Var.setTranslationY(this.u1.o() * (-gl.M(50.0f)));
        }
        if (l04Var == null) {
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
        l04Var.setVisibility(i);
        if (z) {
            Rect rect = this.y2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.y0, rect, null);
            float o = this.u1.o() * gl.M(50.0f);
            int i2 = rect.left;
            if (i2 != 0 || o != 0.0f) {
                this.Y1 = false;
            }
            l04Var.setTranslationX(i2);
            float translationY = (((getTranslationY() + getTop()) - l04Var.getTop()) - k04Var.getExpandedOffset()) - o;
            if (l04Var.getTranslationY() != translationY) {
                l04Var.setTranslationY(translationY);
                l04Var.invalidate();
            }
        }
        if (this.Y1 && z && this.Q0) {
            k04Var.i(true, this.X1);
            return;
        }
        this.Y1 = false;
        k04Var.i(false, this.X1);
    }

    public final void Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x24.Z():void");
    }

    @Override
    public final void a(int i) {
        setBottomInset(i);
    }

    @Override
    public final void b(float f) {
        this.r2 = f;
        R();
    }

    public final void d(String str) {
        if (str != null) {
            if (str.startsWith("animated_") || yv3.h(str)) {
                yv3.a(str);
                int i = 0;
                if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
                    yv3.s();
                    this.S.F(false);
                }
                yv3.r();
                if (!this.d2) {
                    ArrayList arrayList = this.B2;
                    if (arrayList == null) {
                        this.B2 = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    while (true) {
                        ArrayList arrayList2 = yv3.i;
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
        gfc gfcVar;
        TLRPC.StickerSet stickerSet;
        int i3 = ep7.x0;
        h14 h14Var = this.S;
        pz3 pz3Var = this.R2;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.z0 != null) {
                    X(((Boolean) objArr[1]).booleanValue());
                    Z();
                    C();
                    l();
                }
            } else if (((Integer) objArr[0]).intValue() == 5) {
                if (((Boolean) objArr[1]).booleanValue()) {
                    gl.r(pz3Var);
                    gl.e3(pz3Var, 100L);
                    return;
                }
                h14Var.F(false);
            }
        } else if (i == ep7.s3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            TLRPC.ChatFull chatFull = this.K1;
            if (chatFull != null && chatFull.id == longValue && booleanValue) {
                h14Var.F(true);
            }
        } else if (i == ep7.X0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
            }
        } else if (i == ep7.z0) {
            Z();
            uw7 uw7Var = this.x;
            if (uw7Var != null) {
                int childCount = uw7Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    uw7Var.getChildAt(i4).invalidate();
                }
            }
            X(false);
        } else if (i == ep7.A0) {
            if (h14Var != null) {
                h14Var.F(false);
            }
        } else {
            int i5 = ep7.B0;
            x14 x14Var = this.T;
            if (i == i5) {
                Long l = (Long) objArr[0];
                long longValue2 = l.longValue();
                if (objArr.length > 1) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) objArr[1];
                } else {
                    tL_messages_stickerSet = null;
                }
                if (tL_messages_stickerSet != null) {
                    s24 s24Var = this.A0;
                    if (s24Var != null && s24Var.d == longValue2 && s24Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        s24Var.f = tL_messages_stickerSet.documents;
                        s24Var.f();
                    }
                    if (x14Var != null && x14Var.d == longValue2 && x14Var.f.size() < tL_messages_stickerSet.documents.size()) {
                        x14Var.f = tL_messages_stickerSet.documents;
                        x14Var.f();
                    }
                }
                TLRPC.ChatFull chatFull2 = this.K1;
                if (chatFull2 != null && (stickerSet = chatFull2.stickerset) != null && stickerSet.id == longValue2) {
                    X(false);
                }
                HashMap hashMap = this.s1;
                if (hashMap.containsKey(l) && objArr.length >= 2 && ((gfc) hashMap.get(l)) != null && tL_messages_stickerSet != null && (gfcVar = (gfc) hashMap.remove(l)) != null) {
                    gfcVar.a(tL_messages_stickerSet);
                }
                gl.r(pz3Var);
                gl.e3(pz3Var, 100L);
                return;
            }
            int i6 = ep7.l4;
            k14 k14Var = this.Q;
            if (i == i6) {
                f04 f04Var = this.E0;
                if (f04Var != null) {
                    int childCount2 = f04Var.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        View childAt = f04Var.getChildAt(i7);
                        if ((childAt instanceof j6b) || (childAt instanceof m5b)) {
                            childAt.invalidate();
                        }
                    }
                }
                if (k14Var != null) {
                    k14Var.invalidate();
                    int childCount3 = k14Var.getChildCount();
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt2 = k14Var.getChildAt(i8);
                        if (childAt2 instanceof g24) {
                            childAt2.invalidate();
                        }
                    }
                }
                kx3 kx3Var = this.C1;
                if (kx3Var != null) {
                    kx3Var.c.invalidate();
                }
                f14 f14Var = this.q0;
                if (f14Var != null) {
                    drb drbVar = f14Var.e;
                    int childCount4 = drbVar.getChildCount();
                    for (int i9 = 0; i9 < childCount4; i9++) {
                        drbVar.getChildAt(i9).invalidate();
                    }
                }
            } else if (i == ep7.L2) {
                if (k14Var != null && this.e0) {
                    if ((this.W.c.k == 2 || k14Var.getAdapter() == x14Var) && !TextUtils.isEmpty(x14Var.w)) {
                        x14Var.E(x14Var.w, true);
                    }
                }
            } else if (i == ep7.i5) {
                if (h14Var != null) {
                    h14Var.F(false);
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
            if (this.n.getVisibility() != 8 && !this.v0 && this.x0) {
                canvas.drawColor(en2.o(-1, 25));
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            float R0 = gl.R0(this.q2);
            if (R0 > 0.0f) {
                int p1 = pqb.p1(R0, y(pqb.zf));
                int i = this.A2;
                GradientDrawable gradientDrawable = this.z2;
                if (i != p1) {
                    gradientDrawable.setColors(new int[]{p1, pqb.p1(0.66f, p1), en2.o(p1, 0)});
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
        v04 v04Var = new v04(getContext(), i2);
        v04Var.a = !z ? 1 : 0;
        v(i).v0(v04Var);
    }

    public final void g(boolean z) {
        if (z) {
            W();
            return;
        }
        int size = this.k1.size();
        int size2 = this.l1.size();
        int i = this.d1;
        this.k1 = ot6.d0(i).j0(0, true);
        this.l1 = ot6.d0(i).j0(2, false);
        if (pdc.h(i).p()) {
            this.m1 = ot6.d0(i).j0(7, false);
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
        if (ce7.s1(i).M3()) {
            int i4 = 0;
            while (i4 < this.l1.size()) {
                if (y57.W3((TLRPC.Document) this.l1.get(i4))) {
                    this.l1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.k1.size()) {
                if (y57.W3((TLRPC.Document) this.k1.get(i5))) {
                    this.k1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.k1.size() || size2 != this.l1.size()) {
            X(false);
        }
        p24 p24Var = this.z0;
        if (p24Var != null) {
            p24Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.B1;
    }

    public ArrayList<l14> getEmojipacks() {
        ArrayList<l14> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.r1;
            if (i < arrayList2.size()) {
                l14 l14Var = (l14) arrayList2.get(i);
                boolean z = l14Var.g;
                ArrayList arrayList3 = this.q1;
                if ((!z && (l14Var.f || arrayList3.contains(Long.valueOf(l14Var.b.id)))) || (l14Var.g && !l14Var.f && !arrayList3.contains(Long.valueOf(l14Var.b.id)))) {
                    arrayList.add(l14Var);
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.d2) {
            return yv3.i;
        }
        if (this.B2 == null) {
            this.B2 = new ArrayList();
        }
        if (yv3.i.size() != this.C2) {
            this.B2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = yv3.i;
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
        k04 k04Var = this.C0;
        if (k04Var == null) {
            return 0.0f;
        }
        return k04Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        int i;
        boolean z2;
        y14 y14Var = this.u1;
        fm0 fm0Var = this.b;
        k14 k14Var = this.Q;
        xz3 xz3Var = this.W;
        if (y14Var != null && y14Var.z()) {
            na9 L = k14Var.L(0);
            if (L == null) {
                xz3Var.e(true, !z);
            } else {
                if (L.a.getTop() < k14Var.getPaddingTop()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                xz3Var.e(z2, !z);
            }
            M(false, !z);
            xz3Var.setTranslationY(fm0Var.e * gl.M(15.0f));
        } else if (xz3Var != null && k14Var != null) {
            na9 L2 = k14Var.L(0);
            if (L2 != null) {
                i = L2.a.getTop();
            } else {
                i = -this.c1;
            }
            xz3Var.setTranslationY((fm0Var.e * gl.M(15.0f)) + i);
            xz3Var.e(false, !z);
            i(Math.round(this.J.getTranslationY()));
        }
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.S0[1];
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        boolean z = false;
        na9 L = this.Q.L(0);
        int M = gl.M(38.0f) + i;
        if (M > 0 && (L == null || L.a.getBottom() < M)) {
            z = true;
        }
        M(z, !this.L1);
    }

    public final void j(int i, View view) {
        k14 k14Var;
        na9 L;
        int i2;
        c14 c14Var = this.J;
        int[] iArr = this.R0;
        if (view == null) {
            iArr[1] = 0;
            c14Var.setTranslationY(0.0f);
        } else if (view.getVisibility() == 0 && !this.g0) {
            y14 y14Var = this.u1;
            if (y14Var == null || !y14Var.z()) {
                if (i > 0 && (k14Var = this.Q) != null && k14Var.getVisibility() == 0 && (L = k14Var.L(0)) != null) {
                    int top = L.a.getTop();
                    if (this.e0) {
                        i2 = this.c1;
                    } else {
                        i2 = 0;
                    }
                    if (top + i2 >= k14Var.getPaddingTop()) {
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
                c14Var.setTranslationY(Math.max(-gl.M(36.0f), iArr[1]));
            }
        }
    }

    public final void k(boolean z) {
        d24 d24Var;
        int M0;
        a04 a04Var = this.i0;
        if (a04Var != null && (a04Var.getAdapter() instanceof c24)) {
            c24 c24Var = (c24) a04Var.getAdapter();
            if (!c24Var.s && c24Var.h == 0 && !c24Var.y.isEmpty() && (M0 = (d24Var = this.j0).M0()) != -1 && M0 > d24Var.A() - 5) {
                String str = c24Var.x;
                String str2 = c24Var.r;
                boolean z2 = c24Var.w;
                c24Var.F(str, str2, true, z2, z2);
            }
        }
        y14 y14Var = this.u1;
        c04 c04Var = this.p0;
        if (y14Var != null && y14Var.z()) {
            boolean z3 = false;
            na9 L = a04Var.L(0);
            if (L == null) {
                c04Var.e(true, !z);
                return;
            }
            if (L.a.getTop() < a04Var.getPaddingTop()) {
                z3 = true;
            }
            c04Var.e(z3, !z);
        } else if (c04Var != null && a04Var != null) {
            c04Var.e(true, !z);
        }
    }

    public final void l() {
        int K0;
        k04 k04Var = this.C0;
        if (k04Var != null && (K0 = this.F0.K0()) != -1) {
            int i = this.H1;
            if (i <= 0 && (i = this.G1) <= 0) {
                i = this.F1;
            }
            k04Var.k(this.z0.F(K0), i);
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
            r99 adapter = this.i0.getAdapter();
            c24 c24Var = this.o0;
            if (adapter == c24Var && c24Var.J >= 0 && this.t0 >= 0 && this.s0 >= 0 && (K0 = this.j0.K0()) != -1) {
                if (K0 >= c24Var.J) {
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
        y14 y14Var = this.u1;
        fm0 fm0Var = this.a;
        f04 f04Var = this.E0;
        boolean z2 = false;
        j04 j04Var = this.H0;
        if (y14Var != null && y14Var.z()) {
            na9 L = f04Var.L(0);
            if (L == null) {
                j04Var.e(true, !z);
            } else {
                if (L.a.getTop() < f04Var.getPaddingTop()) {
                    z2 = true;
                }
                j04Var.e(z2, !z);
            }
            j04Var.setTranslationY(fm0Var.e * gl.M(15.0f));
        } else if (j04Var != null && f04Var != null) {
            na9 L2 = f04Var.L(0);
            if (L2 != null) {
                i = L2.a.getTop();
            } else {
                i = -this.c1;
            }
            j04Var.setTranslationY((fm0Var.e * gl.M(15.0f)) + i);
            j04Var.e(false, !z);
        }
    }

    public final void o(int i, int i2) {
        na9 L;
        if (i == 1) {
            j(i2, this.Q);
            return;
        }
        y14 y14Var = this.u1;
        if ((y14Var == null || !y14Var.z()) && !this.K0) {
            l99 w = w(i);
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
                Y();
            } else {
                x(i).setTranslationY(Math.max(-gl.M(48.0f), iArr[i]));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hba hbaVar = this.M2;
        if (hbaVar != null) {
            hbaVar.a();
            this.M2 = null;
        }
        hba hbaVar2 = (hba) new ou0(ep7.f(this.d1), this).b;
        hbaVar2.e(ep7.l4);
        hbaVar2.b(ep7.L2);
        hbaVar2.b(ep7.s3);
        this.M2 = hbaVar2;
        if (this.z0 != null) {
            hbaVar2.b(ep7.x0);
            hbaVar2.b(ep7.X0);
            hbaVar2.b(ep7.z0);
            hbaVar2.b(ep7.B0);
            hbaVar2.b(ep7.i5);
            gl.d3(new pz3(this, (byte) 0));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx3 kx3Var = this.C1;
        if (kx3Var != null && kx3Var.isShowing()) {
            kx3Var.dismiss();
        }
        ax2 e = ax2.e();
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
        R();
        Y();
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
                    int i3 = pqb.zf;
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
            int i4 = pqb.zf;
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
        HashMap hashMap = yv3.a;
        ce7.d1().edit().putBoolean("filled_default", true).commit();
        yv3.h.clear();
        yv3.i.clear();
        yv3.r();
        this.S.F(false);
    }

    public final void q(long j, boolean z) {
        l24 l24Var;
        a66 a66Var;
        View view;
        View view2;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet p0;
        p24 p24Var;
        int E;
        AnimatorSet animatorSet = this.N0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.N0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (p0 = ot6.d0(this.d1).p0(j)) != null && (E = (p24Var = this.z0).E(p0)) >= 0 && E < p24Var.b()) {
            F(E, gl.M(48.0f));
        }
        int i4 = 0;
        c24 c24Var = this.k0;
        if (c24Var != null) {
            c24Var.L = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            View view3 = this.E0;
            View view4 = this.i0;
            c04 c04Var = this.p0;
            View view5 = this.Q;
            if (i5 == 0) {
                l24Var = this.W;
                a66Var = this.R;
                view = this.J;
                view2 = view5;
            } else if (i5 == 1) {
                a66Var = this.j0;
                view = this.q0;
                view2 = view4;
                l24Var = c04Var;
            } else {
                l24Var = this.H0;
                a66Var = this.F0;
                view = this.C0;
                view2 = view3;
            }
            if (l24Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                k24 k24Var = l24Var.r;
                int i7 = i3;
                l24Var.d.setText("");
                if (k24Var != null) {
                    k24Var.L1(null);
                    k24Var.J1();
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
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(l24Var, property, fArr3);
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
                    this.N0.setInterpolator(t43.h);
                    this.N0.addListener(new i8(this, a66Var, view2, (byte) 6));
                    this.N0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (l24Var != c04Var) {
                        l24Var.setTranslationY(gl.M(36.0f) - i8);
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
                    a66Var.g1(i2, i2);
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
        p24 p24Var;
        boolean z2 = this.T2;
        this.T2 = z;
        if (z2 && !z) {
            int i = this.B1;
            if (i == 0) {
                h14 h14Var = this.S;
                if (h14Var != null) {
                    h14Var.F(false);
                }
            } else if (i == 1) {
                c24 c24Var = this.o0;
                if (c24Var != null) {
                    c24Var.f();
                }
            } else if (i == 2 && (p24Var = this.z0) != null) {
                p24Var.f();
            }
        }
    }

    public void setBlurredBackgroundDrawableFactory(ll0 ll0Var) {
        kqb kqbVar = this.a2;
        View view = this.y;
        if (view != null) {
            jl0 c = ll0Var.c(view, null, false);
            c.q(awd.e(kqbVar));
            c.s(gl.M(18.0f));
            c.r(gl.M(6.0f));
            view.setBackground(c);
        }
        View view2 = this.F;
        if (view2 != null) {
            jl0 c2 = ll0Var.c(view2, null, false);
            c2.q(awd.e(kqbVar));
            c2.s(gl.M(18.0f));
            c2.r(gl.M(6.0f));
            view2.setBackground(c2);
        }
        View view3 = this.x;
        if (view3 != null) {
            jl0 c3 = ll0Var.c(view3, null, false);
            c3.q(awd.e(kqbVar));
            c3.s(gl.M(18.0f));
            c3.r(gl.M(6.0f));
            view3.setBackground(c3);
        }
        View view4 = this.E;
        if (view4 != null) {
            jl0 c4 = ll0Var.c(view4, null, false);
            c4.q(awd.e(kqbVar));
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
            R();
            invalidate();
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.K1 = chatFull;
        X(false);
    }

    public void setDelegate(y14 y14Var) {
        this.u1 = y14Var;
    }

    public void setDragListener(e14 e14Var) {
        this.P0 = e14Var;
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        j04 j04Var = this.H0;
        if (j04Var != null) {
            j04Var.d.setEnabled(z);
        }
        c04 c04Var = this.p0;
        if (c04Var != null) {
            c04Var.d.setEnabled(z);
        }
        xz3 xz3Var = this.W;
        if (xz3Var != null) {
            xz3Var.d.setEnabled(z);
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
                yv3.s();
                this.S.F(false);
                hba hbaVar = this.N2;
                int i2 = this.d1;
                if (hbaVar == null) {
                    hbaVar = (hba) new ou0(ep7.f(i2), this).b;
                    hbaVar.b(ep7.x0);
                    this.N2 = hbaVar;
                }
                if (this.z0 != null) {
                    if (!this.O2) {
                        this.O2 = true;
                        hbaVar.b(ep7.X0);
                    }
                    X(false);
                    C();
                }
                g(true);
                g(false);
                ot6.d0(i2).Y0(true, true, false, 0);
                ot6.d0(i2).Y0(false, true, false, 0);
                ot6.d0(i2).Y0(false, true, false, 2);
            }
            q04 q04Var = this.U0;
            if (q04Var != null) {
                q04Var.a();
            }
        }
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 4;
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            j04 j04Var = this.H0;
            j04Var.setAlpha(f3);
            if (f3 > 0.0f) {
                i4 = 0;
            } else {
                i4 = 4;
            }
            j04Var.setVisibility(i4);
            float f4 = 1.0f - f3;
            zp4 zp4Var = this.I0;
            zp4Var.setAlpha(f4);
            zp4Var.setTranslationY((-gl.M(15.0f)) * f3);
            int i7 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
            if (i7 > 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            zp4Var.setVisibility(i5);
            st stVar = this.N;
            stVar.setAlpha(f4);
            stVar.setTranslationY(gl.M(30.0f) * f3);
            if (i7 > 0) {
                i6 = 0;
            }
            stVar.setVisibility(i6);
            R();
            this.y0.invalidate();
        } else if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            xz3 xz3Var = this.W;
            xz3Var.setAlpha(f5);
            if (f5 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            xz3Var.setVisibility(i2);
            float f6 = 1.0f - f5;
            zp4 zp4Var2 = this.V;
            zp4Var2.setAlpha(f6);
            zp4Var2.setTranslationY((-gl.M(15.0f)) * f5);
            int i8 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i3 = 0;
            } else {
                i3 = 4;
            }
            zp4Var2.setVisibility(i3);
            st stVar2 = this.L;
            stVar2.setAlpha(f6);
            stVar2.setTranslationY(gl.M(30.0f) * f5);
            if (i8 > 0) {
                i6 = 0;
            }
            stVar2.setVisibility(i6);
            R();
            this.K.invalidate();
        }
    }

    public final int u(float f) {
        return en2.o(pqb.v0(pqb.Nl, this.a2), (int) (f * 255.0f));
    }

    @Override
    public final void updateColors() {
        try {
            S();
            l05 l05Var = this.m2;
            if (l05Var != null) {
                l05Var.a(y(pqb.d6));
            }
            uw7 uw7Var = this.x;
            if (uw7Var != null) {
                uw7Var.setIndicatorColor(en2.o(y(pqb.Gf), 20));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final r65 v(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.j0;
                }
                kr5.i(ck9.k(i, "Unexpected argument: "));
                return null;
            }
            return this.R;
        }
        return this.F0;
    }

    public final l99 w(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.i0;
                }
                kr5.i(ck9.k(i, "Unexpected argument: "));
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
                kr5.i(ck9.k(i, "Unexpected argument: "));
                return null;
            }
            return this.J;
        }
        return this.C0;
    }

    public final int y(int i) {
        kqb kqbVar = this.a2;
        if (kqbVar != null) {
            return kqbVar.h(i);
        }
        return pqb.w0(null, i, false);
    }

    public final void z() {
        j04 j04Var = this.H0;
        if (j04Var != null) {
            j04Var.a();
        }
        c04 c04Var = this.p0;
        if (c04Var != null) {
            c04Var.a();
        }
        xz3 xz3Var = this.W;
        if (xz3Var != null) {
            xz3Var.a();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
