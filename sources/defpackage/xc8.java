package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
public abstract class xc8 extends k5b implements hb8, fb4, db8, i5b, qub {
    public h7 A0;
    public final boolean A1;
    public final View B0;
    public final File B1;
    public int C0;
    public final boolean C1;
    public int D0;
    public final boolean D1;
    public float E0;
    public boolean E1;
    public ValueAnimator F0;
    public bl9 F1;
    public boolean G0;
    public nk9 G1;
    public final ad8 H0;
    public float H1;
    public final sp4 I0;
    public boolean I1;
    public final int J0;
    public boolean J1;
    public BigInteger K0;
    public so0 K1;
    public TextView L0;
    public final g30 L1;
    public TextView M0;
    public final jub M1;
    public TextView N0;
    public boolean N1;
    public final ib8 O0;
    public ObjectAnimator O1;
    public final fb8 P0;
    public boolean P1;
    public final qb8 Q0;
    public final if1 Q1;
    public final ImageView R0;
    public final crb R1;
    public final LinearLayout S0;
    public final ci3 S1;
    public final TextView T0;
    public final float[] T1;
    public final TextView U0;
    public nc8 U1;
    public final TextView V0;
    public boolean V1;
    public final TextView W0;
    public boolean W1;
    public final Paint X0;
    public boolean X1;
    public final Paint Y0;
    public final int[] Y1;
    public float Z0;
    public n94 Z1;
    public boolean a1;
    public boolean a2;
    public h8b b1;
    public boolean b2;
    public final ic8 c1;
    public boolean c2;
    public final Paint d1;
    public int d2;
    public final va8 e0;
    public final Paint e1;
    public boolean e2;
    public final ab8 f0;
    public final Paint f1;
    public int f2;
    public final Bitmap g0;
    public final lzb g1;
    public int g2;
    public final ysc h0;
    public boolean h1;
    public int h2;
    public final ov3 i0;
    public h8b i1;
    public boolean i2;
    public final d17 j0;
    public float j1;
    public boolean k0;
    public final Paint k1;
    public d5b l0;
    public final int l1;
    public boolean m0;
    public final bx5 m1;
    public hb4 n0;
    public o8 n1;
    public boolean o0;
    public wc8 o1;
    public int p0;
    public Rect p1;
    public boolean q0;
    public Runnable q1;
    public final boolean r0;
    public Runnable r1;
    public final sc8 s0;
    public final tub s1;
    public final wb t0;
    public AnimatorSet t1;
    public final hc8 u0;
    public final jc8 u1;
    public final tc8 v0;
    public crb v1;
    public final hc8 w0;
    public ArrayList w1;
    public final gc8 x0;
    public int x1;
    public final hc8 y0;
    public int y1;
    public final FrameLayout z0;
    public kr2 z1;

    public xc8(Context context, boolean z, File file, boolean z2, boolean z3, tub tubVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, crb crbVar, int i3, int i4, d17 d17Var, so0 so0Var, ab3 ab3Var, g30 g30Var, jub jubVar) {
        super(context, activity);
        bx5 bx5Var;
        so0 so0Var2;
        this.C0 = 0;
        this.D0 = -1;
        final ytb ytbVar = (ytb) this;
        sp4 sp4Var = new sp4(ytbVar, (byte) 26);
        this.I0 = sp4Var;
        Paint paint = new Paint(1);
        this.X0 = paint;
        Paint paint2 = new Paint(1);
        this.Y0 = paint2;
        this.d1 = new Paint(1);
        this.e1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.f1 = paint3;
        lzb lzbVar = new lzb(1.0f, 0.016773745f, -1);
        this.g1 = lzbVar;
        this.k1 = new Paint(1);
        ci3 ci3Var = new ci3(ytbVar);
        this.S1 = ci3Var;
        this.T1 = new float[2];
        this.W1 = false;
        this.Y1 = new int[2];
        new vj7(ytbVar, (byte) 4);
        setDelegate(this);
        this.K1 = so0Var;
        this.L1 = g30Var;
        this.A1 = z;
        this.B1 = file;
        this.C1 = z2;
        this.D1 = z3;
        this.s1 = tubVar;
        this.x1 = i3;
        this.y1 = i4;
        this.M1 = jubVar;
        this.l1 = i;
        if (z2 && !z3 && crbVar != null && crbVar.L != null && !crbVar.v()) {
            this.R1 = crbVar;
            File file2 = crbVar.L;
            if1 if1Var = (file2 != null && file2.exists() && DictationAsr.U(i)) ? new if1(file2, ci3Var) : null;
            this.Q1 = if1Var;
            if (if1Var != null) {
                if1Var.d = new vb8(ytbVar, (byte) 0);
            }
        }
        bx5 bx5Var2 = new bx5(ab3Var);
        this.m1 = bx5Var2;
        this.j0 = d17Var;
        this.r0 = context instanceof BubbleActivity;
        vm8 e = vm8.e(i);
        e.i(0, true);
        lzbVar.a = e.c();
        lzbVar.c = e.i;
        ov3 ov3Var = new ov3("Paint", true);
        this.i0 = ov3Var;
        this.g0 = bitmap;
        this.J0 = i2;
        ysc yscVar = new ysc();
        this.h0 = yscVar;
        yscVar.a = new gs6(ytbVar, (byte) 29);
        View view = new View(context);
        this.B0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        hd8 hd8Var = new hd8(getPaintingSize(), null, i2, so0Var);
        if (crbVar == null || !crbVar.u) {
            bx5Var = bx5Var2;
            so0Var2 = so0Var;
        } else {
            bx5Var = bx5Var2;
            so0Var2 = null;
        }
        sc8 sc8Var = new sc8(ytbVar, context, hd8Var, bitmap, bitmap2, so0Var2);
        this.s0 = sc8Var;
        sc8Var.setDelegate(new jo4(ytbVar, (byte) 24));
        sc8Var.setUndoStore(yscVar);
        sc8Var.setQueue(ov3Var);
        sc8Var.setVisibility(4);
        wb wbVar = new wb((byte) 24, context, ytbVar);
        this.t0 = wbVar;
        wbVar.setVisibility(4);
        tc8 tc8Var = new tc8(ytbVar, context, new mo4(ytbVar, (byte) 23));
        this.v0 = tc8Var;
        this.v1 = crbVar;
        this.w1 = arrayList;
        if (this.x1 > 0 && this.y1 > 0) {
            B0();
        }
        tc8Var.setVisibility(4);
        this.u0 = new hc8(ytbVar, context, (byte) 1);
        hc8 hc8Var = new hc8(ytbVar, context, (byte) 2);
        this.w0 = hc8Var;
        hc8Var.setPadding(cn.M(4.0f), cn.M(12.0f), cn.M(4.0f), cn.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        hc8Var.setBackground(new GradientDrawable(orientation, new int[]{1073741824, 0}));
        addView(hc8Var, eff.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.R0 = imageView;
        imageView.setImageResource(2131232562);
        imageView.setPadding(cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
        imageView.setBackground(d7c.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ytb ytbVar2 = ytbVar;
                switch (b) {
                    case 0:
                        if (ytbVar2.h1) {
                            ytbVar2.C0(false);
                            return;
                        } else if (ytbVar2.a2) {
                            ytbVar2.m0(true);
                            return;
                        } else if (ytbVar2.o0) {
                            ytbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = ytbVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        sc8 sc8Var2 = ytbVar2.s0;
                        if (sc8Var2 != null && (sc8Var2.getCurrentBrush() instanceof s31)) {
                            sc8Var2.b();
                            ytbVar2.O0.setSelectedIndex(1);
                            ytbVar2.s((t31) t31.a.get(0));
                            return;
                        }
                        ytbVar2.h0.c();
                        return;
                    case 2:
                        sc8 sc8Var3 = ytbVar2.s0;
                        ysc yscVar2 = ytbVar2.h0;
                        if (yscVar2.a()) {
                            if (sc8Var3 != null && (sc8Var3.getCurrentBrush() instanceof s31)) {
                                sc8Var3.b();
                                ytbVar2.O0.setSelectedIndex(1);
                                ytbVar2.s((t31) t31.a.get(0));
                            }
                            if (sc8Var3 != null) {
                                sc8Var3.a();
                            }
                            yscVar2.c.clear();
                            yscVar2.b.clear();
                            cn.g3(new ulc(yscVar2, (byte) 7));
                            ytbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        hb4 hb4Var = ytbVar2.n0;
                        if (hb4Var instanceof w4c) {
                            cn.x1(((w4c) hb4Var).getFocusedView());
                        }
                        if (ytbVar2.a2) {
                            ytbVar2.m0(false);
                        }
                        ytbVar2.v0(ytbVar2.n0);
                        ytbVar2.x0(null, true);
                        return;
                    default:
                        ytbVar2.x0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        hc8Var.addView(imageView, eff.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(d7c.d0(822083583, 7, -1));
        linearLayout.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.T0 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(uo6.M0(2131746832, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131232563);
        linearLayout.addView(imageView2, eff.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, eff.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new q30((byte) 12));
        hc8Var.addView(linearLayout, eff.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.U0 = textView2;
        textView2.setBackground(d7c.d0(822083583, 7, -1));
        textView2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        textView2.setText(uo6.M0(2131746844, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(cn.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ytb ytbVar2 = ytbVar;
                switch (b) {
                    case 0:
                        if (ytbVar2.h1) {
                            ytbVar2.C0(false);
                            return;
                        } else if (ytbVar2.a2) {
                            ytbVar2.m0(true);
                            return;
                        } else if (ytbVar2.o0) {
                            ytbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = ytbVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        sc8 sc8Var2 = ytbVar2.s0;
                        if (sc8Var2 != null && (sc8Var2.getCurrentBrush() instanceof s31)) {
                            sc8Var2.b();
                            ytbVar2.O0.setSelectedIndex(1);
                            ytbVar2.s((t31) t31.a.get(0));
                            return;
                        }
                        ytbVar2.h0.c();
                        return;
                    case 2:
                        sc8 sc8Var3 = ytbVar2.s0;
                        ysc yscVar2 = ytbVar2.h0;
                        if (yscVar2.a()) {
                            if (sc8Var3 != null && (sc8Var3.getCurrentBrush() instanceof s31)) {
                                sc8Var3.b();
                                ytbVar2.O0.setSelectedIndex(1);
                                ytbVar2.s((t31) t31.a.get(0));
                            }
                            if (sc8Var3 != null) {
                                sc8Var3.a();
                            }
                            yscVar2.c.clear();
                            yscVar2.b.clear();
                            cn.g3(new ulc(yscVar2, (byte) 7));
                            ytbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        hb4 hb4Var = ytbVar2.n0;
                        if (hb4Var instanceof w4c) {
                            cn.x1(((w4c) hb4Var).getFocusedView());
                        }
                        if (ytbVar2.a2) {
                            ytbVar2.m0(false);
                        }
                        ytbVar2.v0(ytbVar2.n0);
                        ytbVar2.x0(null, true);
                        return;
                    default:
                        ytbVar2.x0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        hc8Var.addView(textView2, eff.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.V0 = textView3;
        textView3.setBackground(d7c.d0(822083583, 7, -1));
        textView3.setText(uo6.M0(2131752024, null));
        textView3.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(cn.o());
        textView3.setTextSize(1, 16.0f);
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ytb ytbVar2 = ytbVar;
                switch (b) {
                    case 0:
                        if (ytbVar2.h1) {
                            ytbVar2.C0(false);
                            return;
                        } else if (ytbVar2.a2) {
                            ytbVar2.m0(true);
                            return;
                        } else if (ytbVar2.o0) {
                            ytbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = ytbVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        sc8 sc8Var2 = ytbVar2.s0;
                        if (sc8Var2 != null && (sc8Var2.getCurrentBrush() instanceof s31)) {
                            sc8Var2.b();
                            ytbVar2.O0.setSelectedIndex(1);
                            ytbVar2.s((t31) t31.a.get(0));
                            return;
                        }
                        ytbVar2.h0.c();
                        return;
                    case 2:
                        sc8 sc8Var3 = ytbVar2.s0;
                        ysc yscVar2 = ytbVar2.h0;
                        if (yscVar2.a()) {
                            if (sc8Var3 != null && (sc8Var3.getCurrentBrush() instanceof s31)) {
                                sc8Var3.b();
                                ytbVar2.O0.setSelectedIndex(1);
                                ytbVar2.s((t31) t31.a.get(0));
                            }
                            if (sc8Var3 != null) {
                                sc8Var3.a();
                            }
                            yscVar2.c.clear();
                            yscVar2.b.clear();
                            cn.g3(new ulc(yscVar2, (byte) 7));
                            ytbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        hb4 hb4Var = ytbVar2.n0;
                        if (hb4Var instanceof w4c) {
                            cn.x1(((w4c) hb4Var).getFocusedView());
                        }
                        if (ytbVar2.a2) {
                            ytbVar2.m0(false);
                        }
                        ytbVar2.v0(ytbVar2.n0);
                        ytbVar2.x0(null, true);
                        return;
                    default:
                        ytbVar2.x0(null, true);
                        return;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        hc8Var.addView(textView3, eff.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.W0 = textView4;
        textView4.setBackground(d7c.d0(822083583, 7, -1));
        textView4.setText(uo6.M0(2131751277, null));
        textView4.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(cn.o());
        textView4.setTextSize(1, 16.0f);
        textView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ytb ytbVar2 = ytbVar;
                switch (b) {
                    case 0:
                        if (ytbVar2.h1) {
                            ytbVar2.C0(false);
                            return;
                        } else if (ytbVar2.a2) {
                            ytbVar2.m0(true);
                            return;
                        } else if (ytbVar2.o0) {
                            ytbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = ytbVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        sc8 sc8Var2 = ytbVar2.s0;
                        if (sc8Var2 != null && (sc8Var2.getCurrentBrush() instanceof s31)) {
                            sc8Var2.b();
                            ytbVar2.O0.setSelectedIndex(1);
                            ytbVar2.s((t31) t31.a.get(0));
                            return;
                        }
                        ytbVar2.h0.c();
                        return;
                    case 2:
                        sc8 sc8Var3 = ytbVar2.s0;
                        ysc yscVar2 = ytbVar2.h0;
                        if (yscVar2.a()) {
                            if (sc8Var3 != null && (sc8Var3.getCurrentBrush() instanceof s31)) {
                                sc8Var3.b();
                                ytbVar2.O0.setSelectedIndex(1);
                                ytbVar2.s((t31) t31.a.get(0));
                            }
                            if (sc8Var3 != null) {
                                sc8Var3.a();
                            }
                            yscVar2.c.clear();
                            yscVar2.b.clear();
                            cn.g3(new ulc(yscVar2, (byte) 7));
                            ytbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        hb4 hb4Var = ytbVar2.n0;
                        if (hb4Var instanceof w4c) {
                            cn.x1(((w4c) hb4Var).getFocusedView());
                        }
                        if (ytbVar2.a2) {
                            ytbVar2.m0(false);
                        }
                        ytbVar2.v0(ytbVar2.n0);
                        ytbVar2.x0(null, true);
                        return;
                    default:
                        ytbVar2.x0(null, true);
                        return;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        hc8Var.addView(textView4, eff.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        gc8 gc8Var = new gc8(ytbVar, context, e);
        this.x0 = gc8Var;
        gc8Var.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), 0);
        gc8Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(gc8Var, eff.e(-1, 104, 80));
        ib8 ib8Var = new ib8(context, (crbVar == null || crbVar.v() || crbVar.u || so0Var == null) ? false : true);
        this.O0 = ib8Var;
        ib8Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        ib8Var.setDelegate(this);
        ib8Var.setSelectedIndex(1);
        gc8Var.addView(ib8Var, eff.c(48.0f, -1));
        fb8 fb8Var = new fb8(context);
        this.P0 = fb8Var;
        fb8Var.setPadding(cn.M(16.0f), 0, cn.M(8.0f), 0);
        fb8Var.setVisibility(8);
        fb8Var.setDelegate(this);
        post(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i5 = i;
                ytb ytbVar2 = ytbVar;
                switch (b) {
                    case 0:
                        lzb lzbVar2 = ytbVar2.g1;
                        ytbVar2.z0(lzbVar2);
                        vm8.e(i5).j(lzbVar2.c);
                        return;
                    default:
                        ytbVar2.P0.setTypeface(vm8.e(i5).j);
                        return;
                }
            }
        });
        fb8Var.setAlignment(vm8.e(i).g);
        gc8Var.addView(fb8Var, eff.c(48.0f, -1));
        hc8 hc8Var2 = new hc8(ytbVar, context);
        this.y0 = hc8Var2;
        addView(hc8Var2, eff.c(-1.0f, -1));
        qb8 qb8Var = new qb8(context);
        this.Q0 = qb8Var;
        qb8Var.setVisibility(8);
        qb8Var.setOnItemClickListener(new cp4(ytbVar, (byte) 17));
        fb8Var.setTypefaceListView(qb8Var);
        hc8Var2.addView(qb8Var, eff.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(d7c.u0(d7c.A8, bx5Var));
        ic8 ic8Var = new ic8(ytbVar, context);
        this.c1 = ic8Var;
        ic8Var.setVisibility(8);
        ic8Var.setColorPalette(vm8.e(i));
        ic8Var.setColorListener(new gy(ytbVar, (byte) 11));
        gc8Var.addView(ic8Var, eff.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        va8 va8Var = new va8(context);
        this.e0 = va8Var;
        va8Var.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        va8Var.setBackground(d7c.d0(1090519039, 1, -1));
        gc8Var.addView(va8Var, eff.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        va8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ytb ytbVar2 = ytbVar;
                switch (b) {
                    case 0:
                        if (ytbVar2.h1) {
                            ytbVar2.C0(false);
                            return;
                        } else if (ytbVar2.a2) {
                            ytbVar2.m0(true);
                            return;
                        } else if (ytbVar2.o0) {
                            ytbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = ytbVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        sc8 sc8Var2 = ytbVar2.s0;
                        if (sc8Var2 != null && (sc8Var2.getCurrentBrush() instanceof s31)) {
                            sc8Var2.b();
                            ytbVar2.O0.setSelectedIndex(1);
                            ytbVar2.s((t31) t31.a.get(0));
                            return;
                        }
                        ytbVar2.h0.c();
                        return;
                    case 2:
                        sc8 sc8Var3 = ytbVar2.s0;
                        ysc yscVar2 = ytbVar2.h0;
                        if (yscVar2.a()) {
                            if (sc8Var3 != null && (sc8Var3.getCurrentBrush() instanceof s31)) {
                                sc8Var3.b();
                                ytbVar2.O0.setSelectedIndex(1);
                                ytbVar2.s((t31) t31.a.get(0));
                            }
                            if (sc8Var3 != null) {
                                sc8Var3.a();
                            }
                            yscVar2.c.clear();
                            yscVar2.b.clear();
                            cn.g3(new ulc(yscVar2, (byte) 7));
                            ytbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        hb4 hb4Var = ytbVar2.n0;
                        if (hb4Var instanceof w4c) {
                            cn.x1(((w4c) hb4Var).getFocusedView());
                        }
                        if (ytbVar2.a2) {
                            ytbVar2.m0(false);
                        }
                        ytbVar2.v0(ytbVar2.n0);
                        ytbVar2.x0(null, true);
                        return;
                    default:
                        ytbVar2.x0(null, true);
                        return;
                }
            }
        });
        ab8 ab8Var = new ab8(context);
        this.f0 = ab8Var;
        ab8Var.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        ab8Var.setBackground(d7c.d0(1090519039, 1, -1));
        ab8Var.setOnClickListener(new o75(ytbVar, context, e, (byte) 12));
        gc8Var.addView(ab8Var, eff.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        ad8 ad8Var = new ad8(context);
        this.H0 = ad8Var;
        ad8Var.setColorSwatch(lzbVar);
        ad8Var.setRenderView(sc8Var);
        ad8Var.setValueOverride(sp4Var);
        lzbVar.c = sp4Var.get();
        ad8Var.setOnUpdate(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i5 = i;
                ytb ytbVar2 = ytbVar;
                switch (b) {
                    case 0:
                        lzb lzbVar2 = ytbVar2.g1;
                        ytbVar2.z0(lzbVar2);
                        vm8.e(i5).j(lzbVar2.c);
                        return;
                    default:
                        ytbVar2.P0.setTypeface(vm8.e(i5).j);
                        return;
                }
            }
        });
        addView(ad8Var, eff.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.z0 = frameLayout;
        addView(frameLayout, eff.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(cn.M(2.0f));
        y0(lzbVar, null, false);
        s((t31) t31.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = cn.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), cn.M(100.0f), (int) (point.y * 0.65d))));
        }
        this.u1 = new jc8(ytbVar, tubVar, new fe5(ytbVar, tubVar, (byte) 20));
        b44.B1 = 1;
    }

    public static void A0(w4c w4cVar, int i) {
        int i2;
        w4cVar.setAlign(i);
        int i3 = 2;
        if (i != 1) {
            if (i != 2) {
                i2 = 19;
            } else {
                i2 = 21;
            }
        } else {
            i2 = 17;
        }
        w4cVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = uo6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        w4cVar.getEditText().setTextAlignment(i3);
    }

    public ViewGroup getBarView() {
        if (this.C0 == 2) {
            return this.P0;
        }
        return this.O0;
    }

    private int getFrameRotation() {
        int i = this.J0;
        if (i != 90) {
            if (i != 180) {
                if (i != 270) {
                    return 0;
                }
                return 3;
            }
            return 2;
        }
        return 1;
    }

    private d5b getPaintingSize() {
        d5b d5bVar = this.l0;
        if (d5bVar != null) {
            return d5bVar;
        }
        d5b d5bVar2 = new d5b(1080.0f, 1920.0f);
        this.l0 = d5bVar2;
        return d5bVar2;
    }

    public static boolean o0(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    if (!"video/webm".equals(document.mime_type) && !"video/mp4".equals(document.mime_type)) {
                        return false;
                    } else {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void setCoverPause(boolean z) {
        int i = 0;
        while (true) {
            tc8 tc8Var = this.v0;
            if (i < tc8Var.getChildCount()) {
                View childAt = tc8Var.getChildAt(i);
                if (childAt instanceof nmb) {
                    ImageReceiver imageReceiver = ((nmb) childAt).C0;
                    vi9 x = imageReceiver.x();
                    ho l = imageReceiver.l();
                    boolean z2 = !z;
                    imageReceiver.y0 = z2;
                    imageReceiver.x0 = z2;
                    if (x != null) {
                        if (z) {
                            x.stop();
                        } else {
                            x.start();
                        }
                    } else if (l != null) {
                        l.H = z;
                        if (z) {
                            l.x(false);
                            l.stop();
                        } else {
                            l.start();
                        }
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setNewColor(int i) {
        lzb lzbVar = this.g1;
        int i2 = lzbVar.a;
        lzbVar.a = i;
        y0(lzbVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new ep(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.p0 = i;
        hb4 hb4Var = this.n0;
        if (hb4Var instanceof w4c) {
            ((w4c) hb4Var).setType(i);
        }
        vm8 e = vm8.e(this.l1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.P0.e(i, true);
    }

    public void setTextWeightRange(hb4 hb4Var) {
        boolean z = hb4Var instanceof nf1;
        ad8 ad8Var = this.H0;
        if (z) {
            ad8Var.b(0.3f, 1.1f);
        } else {
            ad8Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.A0 = h7Var;
        h7Var.setClipToPadding(false);
        this.A0.setOrientation(0);
        this.x0.addView(this.A0, eff.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.L0 = textView;
        textView.setText(uo6.M0(2131746842, null).toUpperCase());
        TextView textView2 = this.L0;
        int i = d7c.c6;
        bx5 bx5Var = this.m1;
        f8c.R(textView2, d7c.d0(d7c.u0(i, bx5Var), 7, -1), null, f8c.M(i), bx5Var);
        this.L0.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        this.L0.setTextColor(-1);
        this.L0.setTextSize(1, 14.0f);
        this.L0.setGravity(1);
        this.L0.setTypeface(cn.o());
        this.L0.setSingleLine();
        this.L0.setOnClickListener(new View.OnClickListener(this) {
            public final xc8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xc8 xc8Var = this.b;
                switch (b) {
                    case 0:
                        xc8Var.t0();
                        return;
                    case 1:
                        xc8Var.L0(2);
                        if (!(xc8Var.n0 instanceof w4c)) {
                            xc8Var.V1 = true;
                            xc8Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (xc8Var.o0) {
                            xc8Var.x0(null, true);
                            return;
                        } else {
                            xc8Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.A0.addView(this.L0, eff.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.M0 = textView3;
        textView3.setText(uo6.M0(2131746841, null).toUpperCase());
        f8c.R(this.M0, d7c.d0(d7c.u0(i, bx5Var), 7, -1), null, f8c.M(i), bx5Var);
        this.M0.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        this.M0.setOnClickListener(new View.OnClickListener(this) {
            public final xc8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xc8 xc8Var = this.b;
                switch (b) {
                    case 0:
                        xc8Var.t0();
                        return;
                    case 1:
                        xc8Var.L0(2);
                        if (!(xc8Var.n0 instanceof w4c)) {
                            xc8Var.V1 = true;
                            xc8Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (xc8Var.o0) {
                            xc8Var.x0(null, true);
                            return;
                        } else {
                            xc8Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.M0.setTextColor(-1);
        this.M0.setTextSize(1, 14.0f);
        this.M0.setGravity(1);
        this.M0.setTypeface(cn.o());
        this.M0.setAlpha(0.6f);
        this.M0.setSingleLine();
        this.A0.addView(this.M0, eff.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.N0 = textView4;
        textView4.setText(uo6.M0(2131746840, null).toUpperCase());
        f8c.R(this.N0, d7c.d0(d7c.u0(i, bx5Var), 7, -1), null, f8c.M(i), bx5Var);
        this.N0.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        this.N0.setTextColor(-1);
        this.N0.setTextSize(1, 14.0f);
        this.N0.setGravity(1);
        this.N0.setTypeface(cn.o());
        this.N0.setAlpha(0.6f);
        this.N0.setSingleLine();
        this.N0.setOnClickListener(new View.OnClickListener(this) {
            public final xc8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xc8 xc8Var = this.b;
                switch (b) {
                    case 0:
                        xc8Var.t0();
                        return;
                    case 1:
                        xc8Var.L0(2);
                        if (!(xc8Var.n0 instanceof w4c)) {
                            xc8Var.V1 = true;
                            xc8Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (xc8Var.o0) {
                            xc8Var.x0(null, true);
                            return;
                        } else {
                            xc8Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.A0.addView(this.N0, eff.p(0, -2, 1.0f, 16));
    }

    @Override
    public final void A(hb4 hb4Var) {
        I0(false);
        G0(hb4Var);
    }

    public final void B0() {
        int i;
        zyc zycVar;
        float f;
        hb4 hb4Var;
        hb4 hb4Var2;
        p24[] p24VarArr;
        hb4 hb4Var3;
        ArrayList arrayList = this.w1;
        if (arrayList != null) {
            crb crbVar = this.v1;
            this.v1 = null;
            this.w1 = null;
            int size = arrayList.size();
            boolean z = false;
            nf1 nf1Var = null;
            int i2 = 0;
            while (true) {
                ?? r15 = this.v0;
                if (i2 < size) {
                    zyc zycVar2 = (zyc) arrayList.get(i2);
                    byte b = zycVar2.a;
                    if (b == 11) {
                        if (nf1Var != null) {
                            nf1Var.u(zycVar2.V, zycVar2.W, zycVar2.j, zycVar2.X);
                            i = i2;
                            i2 = i + 1;
                            z = false;
                        } else {
                            nf1 Y = Y();
                            Y.setType(zycVar2.b);
                            Y.setTypeface(zycVar2.n);
                            Y.setBaseFontSize(zycVar2.m);
                            A0(Y, zycVar2.p);
                            lzb swatch = Y.getSwatch();
                            swatch.a = zycVar2.l;
                            Y.setSwatch(swatch);
                            Y.u(zycVar2.V, zycVar2.W, zycVar2.j, zycVar2.X);
                            f = 1.0f;
                            i = i2;
                            nf1Var = Y;
                            hb4Var3 = Y;
                            zycVar = zycVar2;
                            hb4Var = hb4Var3;
                        }
                    } else if (b == 0) {
                        qc8 e0 = e0(zycVar2.C, zycVar2.B);
                        if ((zycVar2.b & 2) != 0) {
                            e0.r(z);
                        }
                        ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                        layoutParams.width = zycVar2.q;
                        layoutParams.height = zycVar2.r;
                        f = 1.0f;
                        i = i2;
                        hb4Var3 = e0;
                        zycVar = zycVar2;
                        hb4Var = hb4Var3;
                    } else {
                        if (b == 1) {
                            w4c f0 = f0(z);
                            f0.setType(zycVar2.b);
                            f0.setTypeface(zycVar2.n);
                            f0.setBaseFontSize(zycVar2.m);
                            SpannableString spannableString = new SpannableString(zycVar2.j);
                            ArrayList arrayList2 = zycVar2.k;
                            int size2 = arrayList2.size();
                            ArrayList arrayList3 = arrayList2;
                            for (int i3 = z; i3 < size2; i3++) {
                                yyc yycVar = (yyc) arrayList3.get(i3);
                                ArrayList arrayList4 = arrayList3;
                                co coVar = new co(yycVar.document_id, 1.0f, f0.getFontMetricsInt());
                                int i4 = yycVar.offset;
                                spannableString.setSpan(coVar, i4, yycVar.length + i4, 33);
                                i2 = i2;
                                arrayList3 = arrayList4;
                            }
                            i = i2;
                            CharSequence m = s24.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (p24VarArr = (p24[]) ((Spanned) m).getSpans(0, m.length(), p24.class)) != null) {
                                for (p24 p24Var : p24VarArr) {
                                    p24Var.b = 0.85f;
                                }
                            }
                            f0.setText(m);
                            A0(f0, zycVar2.p);
                            lzb swatch2 = f0.getSwatch();
                            swatch2.a = zycVar2.l;
                            f0.setSwatch(swatch2);
                            hb4Var2 = f0;
                        } else {
                            i = i2;
                            if (b == 2) {
                                sp8 b0 = b0(zycVar2.j, false);
                                b0.M0 = zycVar2.u;
                                b0.G0 = false;
                                if ((zycVar2.b & 2) != 0) {
                                    b0.r(false);
                                }
                                if ((zycVar2.b & 16) != 0) {
                                    b0.t(false);
                                }
                                ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                                layoutParams2.width = zycVar2.q;
                                layoutParams2.height = zycVar2.r;
                                hb4Var2 = b0;
                            } else if (b == 6) {
                                ArrayList arrayList5 = crbVar.v;
                                boolean z2 = crbVar.K;
                                this.V1 = true;
                                f = 1.0f;
                                zycVar = zycVar2;
                                hb4 pc8Var = new pc8(this, getContext(), V(), arrayList5, this.K1, z2, this.L1);
                                pc8Var.setDelegate(this);
                                r15.addView(pc8Var);
                                W();
                                if (zycVar.q > 0 && zycVar.r > 0) {
                                    ViewGroup.LayoutParams layoutParams3 = pc8Var.getLayoutParams();
                                    layoutParams3.width = zycVar.q;
                                    layoutParams3.height = zycVar.r;
                                }
                                hb4Var = pc8Var;
                            } else {
                                zycVar = zycVar2;
                                f = 1.0f;
                                if (b == 3) {
                                    ar6 a0 = a0(zycVar.O, zycVar.N);
                                    int i5 = zycVar.l;
                                    if (i5 != 0) {
                                        a0.setColor(i5);
                                    }
                                    a0.setType(zycVar.b);
                                    hb4Var = a0;
                                } else {
                                    if (b == 8) {
                                        kjd kjdVar = zycVar.P;
                                        if (kjdVar != null) {
                                            njd g0 = g0(kjdVar);
                                            int i6 = zycVar.l;
                                            if (i6 != 0) {
                                                g0.setColor(i6);
                                            }
                                            g0.setType(zycVar.b);
                                            hb4Var = g0;
                                        }
                                    } else if (b == 7) {
                                        wj6 Z = Z(zycVar.a0);
                                        lj6 lj6Var = Z.v0;
                                        int i7 = zycVar.l;
                                        if (i7 != 0) {
                                            Z.setColor(i7);
                                        }
                                        boolean e = lj6Var.e();
                                        int i8 = lj6Var.h;
                                        int i9 = lj6Var.f;
                                        if (e) {
                                            lj6Var.setPreviewType(zycVar.b);
                                        }
                                        byte b2 = zycVar.b;
                                        if (b2 == -1) {
                                            Z.setType(3);
                                            lj6Var.d();
                                            zycVar.q = ((int) Math.ceil(lj6Var.e0)) + i9 + i9;
                                            zycVar.r = ((int) Math.ceil(lj6Var.f0)) + i8 + i8;
                                            PointF position = Z.getPosition();
                                            position.y = (this.y1 * 0.3f) + position.y;
                                            Z.setPosition(position);
                                        } else {
                                            Z.setType(b2);
                                            hb4Var = Z;
                                        }
                                    } else if (b == 4) {
                                        nk9 c0 = c0(false);
                                        c0.s(pl9.d(zycVar.N.reaction), false);
                                        if (zycVar.N.flipped) {
                                            c0.r(false);
                                        }
                                        hb4Var = c0;
                                        if (zycVar.N.dark) {
                                            c0.q(false);
                                            hb4Var = c0;
                                        }
                                    } else if (b == 5 && crbVar.o0 != null) {
                                        r6a d0 = d0(crbVar.p0, false);
                                        uub uubVar = ((ytb) this).k2;
                                        jub jubVar = uubVar.b1;
                                        if (jubVar != null) {
                                            jubVar.x = d0;
                                            a1d a1dVar = jubVar.y;
                                            if (a1dVar != null) {
                                                a1dVar.z0(d0.z0);
                                            }
                                        }
                                        kub kubVar = uubVar.g1;
                                        if (kubVar != null) {
                                            kubVar.setHasRoundVideo(true);
                                        }
                                        hb4Var = d0;
                                        if ((zycVar.b & 2) != 0) {
                                            boolean z3 = !d0.w0;
                                            d0.w0 = z3;
                                            d0.x0.g(z3, true);
                                            d0.invalidate();
                                            hb4Var = d0;
                                        }
                                    }
                                    i2 = i + 1;
                                    z = false;
                                }
                            }
                        }
                        zycVar = zycVar2;
                        f = 1.0f;
                        hb4Var = hb4Var2;
                    }
                    hb4Var.setX((zycVar.c * this.x1) - (((f - zycVar.v) * zycVar.q) / 2.0f));
                    hb4Var.setY((zycVar.d * this.y1) - (((f - zycVar.v) * zycVar.r) / 2.0f));
                    hb4Var.setPosition(new PointF((zycVar.q / 2.0f) + hb4Var.getX(), (zycVar.r / 2.0f) + hb4Var.getY()));
                    hb4Var.setScale(zycVar.v);
                    hb4Var.setRotation((float) (((-zycVar.e) / 3.141592653589793d) * 180.0d));
                    i2 = i + 1;
                    z = false;
                } else {
                    r15.setVisibility(z ? 1 : 0);
                    return;
                }
            }
        }
    }

    public final void C0(final boolean z) {
        float f;
        boolean z2;
        if (this.h1 != z) {
            this.h1 = z;
            h8b h8bVar = this.i1;
            if (h8bVar != null) {
                h8bVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            h8b h8bVar2 = new h8b(new rt4(f));
            this.i1 = h8bVar2;
            i8b i8bVar = new i8b();
            if (!z) {
                f2 = 0.0f;
            }
            i8bVar.i = f2;
            i8bVar.b(1250.0f);
            i8bVar.a(1.0f);
            h8bVar2.m = i8bVar;
            if (!this.u1.c() && this.d2 <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.x0.getTranslationY();
            final float alpha = this.f0.getAlpha();
            final ViewGroup barView = getBarView();
            this.i1.b(new kz3() {
                @Override
                public final void a(h8b h8bVar3, float f3, float f4) {
                    float f5;
                    int i;
                    xc8 xc8Var = xc8.this;
                    gc8 gc8Var = xc8Var.x0;
                    float f6 = f3 / 1000.0f;
                    xc8Var.j1 = f6;
                    float f7 = 1.0f;
                    float f8 = ((1.0f - f6) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f8);
                    viewGroup.setScaleY(f8);
                    viewGroup.setTranslationY((Math.min(xc8Var.j1, 0.25f) * cn.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(xc8Var.j1, 0.25f) / 0.25f));
                    ic8 ic8Var = xc8Var.c1;
                    float f9 = xc8Var.j1;
                    boolean z3 = z;
                    ic8Var.K1(z3, f9);
                    ab8 ab8Var = xc8Var.f0;
                    ab8Var.setProgress(xc8Var.j1);
                    va8 va8Var = xc8Var.e0;
                    va8Var.setProgress(xc8Var.j1);
                    xc8Var.A0.setTranslationY(cn.M(32.0f) * xc8Var.j1);
                    AnimatorSet animatorSet = xc8Var.t1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f10 = xc8Var.j1;
                        if (z3) {
                            f5 = 1.0f;
                        } else {
                            f10 = 1.0f - f10;
                            f5 = 0.0f;
                        }
                        float f11 = alpha;
                        ab8Var.setAlpha(cn.V1(f11, f5, f10));
                        if (!z3) {
                            f7 = 0.0f;
                        }
                        va8Var.setAlpha(cn.V1(f11, f7, f10));
                        float M = cn.M(39.0f) * f10;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        gc8Var.setTranslationY(translationY - (M * i));
                    }
                    gc8Var.invalidate();
                    if (viewGroup == xc8Var.P0) {
                        xc8Var.y0.invalidate();
                    }
                }
            });
            this.i1.a(new ub8(this, z, (byte) 0));
            this.i1.h();
            if (z) {
                ic8 ic8Var = this.c1;
                ic8Var.setVisibility(0);
                ic8Var.setSelectedColorIndex(vm8.e(this.l1).d());
            }
        }
    }

    @Override
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        boolean z;
        fb8 fb8Var = this.P0;
        jc8 jc8Var = this.u1;
        if (i == 1) {
            n94 n94Var = this.Z1;
            if (n94Var != null && n94Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            n94 n94Var2 = this.Z1;
            tub tubVar = this.s1;
            if (n94Var2 != null && n94Var2.g1 != yuc.w0) {
                tubVar.removeView(n94Var2);
                n94Var2 = null;
                this.Z1 = null;
            }
            if (n94Var2 == null) {
                n94 n94Var3 = new n94(null, true, false, false, getContext(), false, null, null, true, this.m1, false, false);
                this.Z1 = n94Var3;
                n94Var3.z2 = false;
                n94Var3.Y0 = true;
                n94Var3.setVisibility(8);
                if (cn.S1()) {
                    this.Z1.setForseMultiwindowLayout(true);
                }
                this.Z1.setDelegate(new rc8(this));
                tubVar.addView(this.Z1);
            }
            this.Z1.setVisibility(0);
            this.a2 = true;
            n94 n94Var4 = this.Z1;
            if (this.f2 <= 0) {
                if (cn.S1()) {
                    this.f2 = cn.M(150.0f);
                } else {
                    this.f2 = cq7.f1().getInt("kbd_height", cn.M(200.0f));
                }
            }
            int i2 = this.g2;
            if (i2 <= 0) {
                if (cn.S1()) {
                    i2 = cn.M(150.0f);
                    this.g2 = i2;
                } else {
                    i2 = cq7.f1().getInt("kbd_height_land3", cn.M(200.0f));
                    this.g2 = i2;
                }
            }
            Point point = cn.q;
            if (point.x <= point.y) {
                i2 = this.f2;
            }
            int paddingUnderContainer = tubVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) n94Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            n94Var4.setLayoutParams(layoutParams);
            if (!cn.E && !cn.S1()) {
                hb4 hb4Var = this.n0;
                if (hb4Var instanceof w4c) {
                    cn.x1(((w4c) hb4Var).getEditText());
                }
            }
            this.d2 = paddingUnderContainer;
            jc8Var.a();
            requestLayout();
            m22 emojiButton = fb8Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(k22.d, true);
            }
            if (!z) {
                if (this.b2) {
                    this.e2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d2, 0.0f);
                    ofFloat.addUpdateListener(new rb8(this, (byte) 1));
                    ofFloat.addListener(new mc8(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                }
            }
        } else {
            m22 emojiButton2 = fb8Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(k22.e, true);
            }
            n94 n94Var5 = this.Z1;
            if (n94Var5 != null) {
                this.a2 = false;
                if (cn.D || cn.E) {
                    n94Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.d2 = 0;
                jc8Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(wj6 wj6Var) {
        srb srbVar = new srb(getContext(), this.m1, this.M1, new fe5(this, wj6Var, (byte) 22));
        if (wj6Var != null) {
            kj6 kj6Var = wj6Var.z0;
            srbVar.W1 = true;
            t04 t04Var = srbVar.T1;
            t04 t04Var2 = srbVar.S1;
            if (kj6Var != null) {
                srbVar.a2 = kj6Var.d;
                srbVar.b2 = false;
                t04Var2.setText(kj6Var.c);
                t04Var.setText(kj6Var.b);
                srbVar.g2 = !TextUtils.isEmpty(kj6Var.b);
                srbVar.h2 = kj6Var.f;
                srbVar.i2 = kj6Var.e;
            } else {
                t04Var2.setText("");
                t04Var.setText("");
                srbVar.h2 = true;
                srbVar.i2 = false;
            }
            String M0 = uo6.M0(2131744091, null);
            d81 d81Var = srbVar.V1;
            d81Var.i(M0, false, true);
            pe4 pe4Var = srbVar.R1;
            if (pe4Var != null) {
                pe4Var.O(false);
            }
            d81Var.setEnabled(srbVar.W0(t04Var2.getText().toString()));
            srbVar.W1 = false;
        }
        srbVar.setOnDismissListener(new fc8(this, (byte) 1));
        srbVar.show();
        s0(true);
    }

    public final void F0(ar6 ar6Var, vwc vwcVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        y42 y42Var = new y42(getContext(), new oc8(this, vwcVar), false, true, false, this.m1);
        y42Var.g3 = new h5g((byte) 23);
        s32 s32Var = y42Var.E2;
        if (ar6Var != null && (messageMedia = ar6Var.z0) != null && (geoPoint = messageMedia.geo) != null) {
            y42Var.C4 = new double[]{geoPoint.lat, geoPoint._long};
            y42Var.S0 = true;
            s32Var.setVisibility(8);
        } else if (this.A1) {
            y42Var.A4 = this.C1;
            y42Var.B4 = this.B1;
            y42Var.S0 = true;
            s32Var.setVisibility(8);
        } else {
            y42Var.S0 = true;
            s32Var.setVisibility(8);
        }
        y42Var.setOnDismissListener(new fc8(this, (byte) 0));
        y42Var.v0();
        y42Var.show();
    }

    public final void G0(hb4 hb4Var) {
        if (hb4Var instanceof ah7) {
            o8 o8Var = this.n1;
            if (o8Var != null && o8Var.isShowing()) {
                this.n1.d(true);
                return;
            }
            return;
        }
        int[] iArr = this.Y1;
        hb4Var.getLocationInWindow(iArr);
        float scaleX = hb4Var.getScaleX() * hb4Var.getWidth();
        tc8 tc8Var = this.v0;
        float scaleX2 = tc8Var.getScaleX() * scaleX;
        float scaleY = hb4Var.getScaleY();
        float scaleY2 = tc8Var.getScaleY() * scaleY * hb4Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY2 / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new yb8(this, hb4Var, (byte) 1), this, 51, i, i2 - cn.M(32.0f), true);
    }

    public final void H0(Runnable runnable, xc8 xc8Var, int i, int i2, int i3, boolean z) {
        o8 o8Var = this.n1;
        if (o8Var != null && o8Var.isShowing()) {
            this.n1.d(true);
            return;
        }
        if (this.o1 == null) {
            this.p1 = new Rect();
            wc8 wc8Var = new wc8(this, getContext());
            this.o1 = wc8Var;
            wc8Var.setAnimationEnabled(true);
            this.o1.setOnTouchListener(new c7(this, (byte) 11));
            this.o1.setDispatchKeyEventListener(new ac8(this));
            this.o1.setShownFromBottom(true);
        }
        wc8 wc8Var2 = this.o1;
        wc8Var2.d0 = z;
        wc8Var2.d();
        runnable.run();
        if (this.n1 == null) {
            o8 o8Var2 = new o8(this.o1, -2, -2);
            this.n1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(2131755191);
            this.n1.setOutsideTouchable(true);
            this.n1.setClippingEnabled(true);
            this.n1.setInputMethodMode(2);
            this.n1.setSoftInputMode(0);
            this.n1.getContentView().setFocusableInTouchMode(true);
            this.n1.setOnDismissListener(new z6(this, (byte) 6));
        }
        this.o1.measure(View.MeasureSpec.makeMeasureSpec(cn.M(10000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(10000.0f), Integer.MIN_VALUE));
        this.n1.setFocusable(true);
        int measuredWidth = i2 - (this.o1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.o1.getMeasuredHeight();
        this.n1.showAtLocation(xc8Var, i, measuredWidth, measuredHeight);
        o8.i(this.o1);
        Drawable mutate = getContext().getResources().getDrawable(2131232597).mutate();
        wc8 wc8Var3 = this.o1;
        if (z) {
            wc8Var3.setBackgroundDrawable(new vo0(new wo0(this.K1, wc8Var3, 5, false), measuredWidth, measuredHeight, mutate, cn.O(8.3f)));
            return;
        }
        wc8Var3.setBackgroundDrawable(mutate);
        this.o1.setBackgroundColor(-14145495);
    }

    public final void I0(boolean z) {
        if (this.I1 != z) {
            if (z || this.F1 != null) {
                this.I1 = z;
                float f = 0.0f;
                if (z) {
                    this.F1.k();
                    this.F1.setVisibility(0);
                    this.F1.setSelectedReaction(this.G1.getCurrentReaction());
                    this.F1.getParent().bringChildToFront(this.F1);
                    this.J1 = true;
                    this.s1.invalidate();
                    float f2 = this.H1;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.F1.setTransitionProgress(this.H1);
                    ofFloat.addUpdateListener(new rb8(this, (byte) 2));
                    ofFloat.addListener(new wp4((byte) 16, this, z));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(k93.g);
                    ofFloat.start();
                    return;
                }
                this.G1 = null;
                if (this.F1.getReactionsWindow() != null) {
                    this.F1.getReactionsWindow().e();
                }
                this.F1.animate().alpha(0.0f).setDuration(150L).setListener(new mc8(this, (byte) 0)).start();
            }
        }
    }

    @Override
    public final int J() {
        return this.u1.l - this.s1.getBottomPadding2();
    }

    public final void J0(boolean z) {
        float f;
        if (this.a1 != z) {
            this.a1 = z;
            h8b h8bVar = this.b1;
            if (h8bVar != null) {
                h8bVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            h8b h8bVar2 = new h8b(new rt4(f));
            this.b1 = h8bVar2;
            i8b i8bVar = new i8b();
            if (!z) {
                f2 = 0.0f;
            }
            i8bVar.i = f2;
            i8bVar.b(1250.0f);
            i8bVar.a(1.0f);
            h8bVar2.m = i8bVar;
            if (z) {
                qb8 qb8Var = this.Q0;
                qb8Var.setAlpha(0.0f);
                qb8Var.setVisibility(0);
            }
            this.b1.b(new a40(this, (byte) 8));
            this.b1.a(new ub8(this, z, (byte) 1));
            this.b1.h();
        }
    }

    public final PointF K0(hb4 hb4Var) {
        float f;
        float f2;
        float f3 = 200.0f;
        d17 d17Var = this.j0;
        if (d17Var != null) {
            f3 = 200.0f / d17Var.c;
        }
        float f4 = 0.2f;
        if (hb4Var != null) {
            PointF position = hb4Var.getPosition();
            float min = Math.min(hb4Var.getHeight(), hb4Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = 100.0f;
        if (d17Var != null) {
            f5 = 100.0f / d17Var.c;
        }
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                tc8 tc8Var = this.v0;
                if (i2 >= tc8Var.getChildCount()) {
                    break;
                }
                View childAt = tc8Var.getChildAt(i2);
                if ((childAt instanceof hb4) && !(childAt instanceof ah7)) {
                    PointF position2 = ((hb4) childAt).getPosition();
                    f = f4;
                    f2 = f5;
                    if (((float) Math.sqrt(Math.pow(position2.y - V.y, 2.0d) + Math.pow(position2.x - V.x, 2.0d))) < f2) {
                        f3 = Math.min(childAt.getHeight(), childAt.getWidth()) * f;
                        z = true;
                    }
                } else {
                    f = f4;
                    f2 = f5;
                }
                i2++;
                f5 = f2;
                f4 = f;
            }
            float f6 = f4;
            float f7 = f5;
            if (!z) {
                break;
            }
            i++;
            V = new PointF(V.x + f3, V.y + f3);
            f4 = f6;
            f5 = f7;
        }
        return V;
    }

    public final void L0(int i) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        boolean z;
        if (this.C0 != i && this.D0 != i) {
            ValueAnimator valueAnimator = this.F0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.C0;
            ViewGroup viewGroup3 = this.P0;
            ViewGroup viewGroup4 = this.O0;
            if (i2 == 0) {
                viewGroup = viewGroup4;
            } else if (i2 == 2) {
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            this.D0 = i;
            if (i == 0) {
                viewGroup2 = viewGroup4;
            } else if (i == 2) {
                viewGroup2 = viewGroup3;
            } else {
                viewGroup2 = null;
            }
            int i3 = this.l1;
            vm8 e = vm8.e(i3);
            boolean z2 = true;
            if (i == 2) {
                z = true;
            } else {
                z = false;
            }
            if (e.l != z) {
                e.l = z;
                if (z) {
                    e.i(-1, false);
                } else {
                    e.i(e.a.getInt("brush", 0), false);
                }
            }
            int c = vm8.e(i3).c();
            lzb lzbVar = this.g1;
            lzbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.P1 = z2;
            y0(lzbVar, null, false);
            this.P1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.F0 = duration;
            duration.setInterpolator(k93.f);
            this.F0.addUpdateListener(new im(this, viewGroup, viewGroup2, (byte) 3));
            this.F0.addListener(new ct1(this, viewGroup, viewGroup2, i, (byte) 4));
            this.F0.start();
        }
    }

    public final void M0() {
        boolean z;
        jc8 jc8Var = this.u1;
        fb8 fb8Var = this.P0;
        if (fb8Var != null) {
            if (jc8Var.c()) {
                fb8Var.a(2131231522);
            } else if (this.a2) {
                fb8Var.a(2131231514);
            } else {
                fb8Var.a(2131232057);
            }
        }
        if (!jc8Var.c() && !this.a2) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        cn.S3(1.0f, this.U0, z2, false);
        cn.S3(1.0f, this.R0, z2, false);
        cn.S3(1.0f, this.W0, z, false);
        cn.S3(1.0f, this.V0, z, false);
    }

    public final void N0() {
        float f;
        hb4 hb4Var;
        ObjectAnimator objectAnimator = this.O1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.s0.getParent();
        if (view == null) {
            return;
        }
        jc8 jc8Var = this.u1;
        if (((jc8Var.c() && !jc8Var.d) || this.d2 > 0) && (hb4Var = this.n0) != null) {
            f = view.getScaleY() * (-(hb4Var.getPosition().y - (view.getMeasuredHeight() * 0.3f)));
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, f);
        this.O1 = ofFloat;
        ofFloat.setDuration(350L);
        this.O1.setInterpolator(k93.h);
        this.O1.start();
    }

    public final void O0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc8.O0():void");
    }

    @Override
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > cn.M(50.0f) && this.b2 && !cn.E && !cn.S1()) {
            if (z) {
                this.g2 = i;
                cq7.f1().edit().putInt("kbd_height_land3", this.g2).commit();
            } else {
                this.f2 = i;
                cq7.f1().edit().putInt("kbd_height", this.f2).commit();
            }
        }
        boolean z4 = this.a2;
        jc8 jc8Var = this.u1;
        if (z4) {
            if (z) {
                i2 = this.g2;
            } else {
                i2 = this.f2;
            }
            int paddingUnderContainer = this.s1.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = cn.q.x;
            if (i3 != i4 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i4;
                layoutParams.height = paddingUnderContainer;
                this.Z1.setLayoutParams(layoutParams);
                this.d2 = layoutParams.height;
                jc8Var.a();
                requestLayout();
            }
        }
        if (this.h2 == i && this.i2 == z) {
            return;
        }
        this.h2 = i;
        this.i2 = z;
        boolean z5 = this.b2;
        hb4 hb4Var = this.n0;
        if (hb4Var instanceof w4c) {
            if (((w4c) hb4Var).getEditText().isFocused() && jc8Var.c()) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.b2 = z2;
        } else {
            this.b2 = false;
            z2 = false;
        }
        if (z2 && this.a2) {
            D0(0);
        }
        if (this.d2 != 0 && !(z3 = this.b2) && z3 != z5 && !this.a2) {
            this.d2 = 0;
            jc8Var.a();
            requestLayout();
        }
        O0();
        if (z5 && !this.b2 && this.d2 > 0 && this.e2) {
            this.e2 = false;
        }
        M0();
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new t18(this, view, (byte) 13)).start();
    }

    public final PointF V() {
        tc8 tc8Var = this.v0;
        int measuredWidth = tc8Var.getMeasuredWidth();
        int measuredHeight = tc8Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.x1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.y1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    public final void W() {
        co[] coVarArr;
        boolean z = this.C1;
        tc8 tc8Var = this.v0;
        boolean z2 = true;
        if (!z && !this.E1) {
            int i = 0;
            loop0: while (true) {
                if (i < tc8Var.getChildCount()) {
                    View childAt = tc8Var.getChildAt(i);
                    boolean z3 = childAt instanceof w4c;
                    int i2 = this.l1;
                    if (z3) {
                        CharSequence text = ((w4c) childAt).getText();
                        if (text instanceof Spanned) {
                            for (co coVar : (co[]) ((Spanned) text).getSpans(0, text.length(), co.class)) {
                                TLRPC.Document document = coVar.document;
                                if (document == null) {
                                    document = rn.e(i2, coVar.getDocumentId());
                                }
                                if (document != null) {
                                    rn.g(i2).e(document);
                                }
                                mk4.I(i2);
                                if (crb.u(document, mk4.M(document, null, true, true).getAbsolutePath())) {
                                    break loop0;
                                }
                            }
                            continue;
                        } else {
                            continue;
                        }
                        i++;
                    } else if (childAt instanceof nmb) {
                        TLRPC.Document sticker = ((nmb) childAt).getSticker();
                        mk4.I(i2);
                        if (crb.u(sticker, mk4.M(sticker, null, true, true).getAbsolutePath())) {
                            break;
                        }
                        i++;
                    } else if (childAt instanceof r6a) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
        }
        for (int i3 = 0; i3 < tc8Var.getChildCount(); i3++) {
            View childAt2 = tc8Var.getChildAt(i3);
            if (childAt2 instanceof hb4) {
                ((hb4) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        f8c.X(textView, d7c.y8, this.m1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(cn.o());
        textView.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    public final nf1 Y() {
        d5b paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        nf1 nf1Var = new nf1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new lzb(1.0f, this.g1.c, -1));
        float f = paintingSize.a / 9.0f;
        zb8 zb8Var = new zb8(this, (byte) 2);
        nf1Var.B0 = (int) (0.5f * f);
        nf1Var.C0 = (int) (f * 2.0f);
        nf1Var.D0 = zb8Var;
        nf1Var.E0 = true;
        nf1Var.setStickyX(2);
        nf1Var.setDelegate(this);
        nf1Var.setMaxWidth(this.x1 - cn.M(32.0f));
        nf1Var.setTypeface(vm8.e(this.l1).j);
        nf1Var.setType(3);
        if1 if1Var = this.Q1;
        if (if1Var != null) {
            if1Var.b(nf1Var);
        } else {
            final ci3 ci3Var = this.S1;
            Objects.requireNonNull(ci3Var);
            nf1Var.setPositionProvider(new dc8(ci3Var, (byte) 0));
            nf1Var.setOnEditing(new cxc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            ci3Var.o(((Boolean) obj).booleanValue());
                            return;
                        default:
                            ci3Var.y0(((Long) obj).longValue());
                            return;
                    }
                }
            });
            nf1Var.setOnSeek(new cxc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            ci3Var.o(((Boolean) obj).booleanValue());
                            return;
                        default:
                            ci3Var.y0(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.v0.addView(nf1Var, eff.c(-2.0f, -2));
        A0(nf1Var, 1);
        W();
        d17 d17Var = this.j0;
        if (d17Var != null) {
            nf1Var.j(1.0f / d17Var.c);
            nf1Var.f(-(d17Var.k + d17Var.d));
        }
        return nf1Var;
    }

    public final wj6 Z(kj6 kj6Var) {
        int measuredWidth;
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        tc8 tc8Var = this.v0;
        if (tc8Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.x1;
        } else {
            measuredWidth = tc8Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - cn.M(58.0f);
        wj6 wj6Var = new wj6(getContext(), K0, this.l1, kj6Var, f / 360.0f, M);
        if (K0.x == tc8Var.getMeasuredWidth() / 2.0f) {
            wj6Var.setStickyX(2);
        }
        if (K0.y == tc8Var.getMeasuredHeight() / 2.0f) {
            wj6Var.setStickyY(2);
        }
        lzb lzbVar = this.g1;
        if (lzbVar != null && (i = lzbVar.a) != -47814) {
            wj6Var.setColor(i);
        }
        wj6Var.setDelegate(this);
        wj6Var.setMaxWidth(M);
        tc8Var.addView(wj6Var, eff.c(-2.0f, -2));
        W();
        d17 d17Var = this.j0;
        if (d17Var != null) {
            wj6Var.j(1.0f / d17Var.c);
            wj6Var.f(-(d17Var.k + d17Var.d));
        }
        return wj6Var;
    }

    @Override
    public final void a() {
        C0(true);
    }

    public final ar6 a0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int measuredWidth;
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        tc8 tc8Var = this.v0;
        if (tc8Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.x1;
        } else {
            measuredWidth = tc8Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - cn.M(58.0f);
        ar6 ar6Var = new ar6(getContext(), K0, this.l1, messageMedia, mediaArea, f / 240.0f, M);
        if (K0.x == tc8Var.getMeasuredWidth() / 2.0f) {
            ar6Var.setStickyX(2);
        }
        if (K0.y == tc8Var.getMeasuredHeight() / 2.0f) {
            ar6Var.setStickyY(2);
        }
        lzb lzbVar = this.g1;
        if (lzbVar != null && (i = lzbVar.a) != -47814) {
            ar6Var.setColor(i);
        }
        ar6Var.setDelegate(this);
        ar6Var.setMaxWidth(M);
        tc8Var.addView(ar6Var, eff.c(-2.0f, -2));
        W();
        d17 d17Var = this.j0;
        if (d17Var != null) {
            ar6Var.j(1.0f / d17Var.c);
            ar6Var.f(-(d17Var.k + d17Var.d));
        }
        return ar6Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.A8));
        hashSet.add(Integer.valueOf(d7c.b5));
        hashSet.add(Integer.valueOf(d7c.d5));
        hashSet.add(Integer.valueOf(d7c.l5));
        hashSet.add(Integer.valueOf(d7c.tf));
        hashSet.add(Integer.valueOf(d7c.wf));
        hashSet.add(Integer.valueOf(d7c.zf));
        hashSet.add(Integer.valueOf(d7c.Df));
        hashSet.add(Integer.valueOf(d7c.yf));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.vi));
        hashSet.add(Integer.valueOf(d7c.oi));
        hashSet.add(Integer.valueOf(d7c.ni));
        hashSet.add(Integer.valueOf(d7c.pi));
        hashSet.add(Integer.valueOf(d7c.qi));
        hashSet.add(Integer.valueOf(d7c.vf));
        hashSet.add(Integer.valueOf(d7c.uf));
        hashSet.add(Integer.valueOf(d7c.U6));
    }

    @Override
    public final void b() {
        setTextType((this.p0 + 1) % 4);
    }

    public final sp8 b0(String str, boolean z) {
        float f;
        d5b d5bVar;
        this.V1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            rk4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        tc8 tc8Var = this.v0;
        if (i > 0) {
            float floor = (float) Math.floor(Math.max(this.x1, tc8Var.getMeasuredWidth()) * 0.5d);
            d5bVar = new d5b(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.y1, tc8Var.getMeasuredHeight()) * 0.5d);
            d5bVar = new d5b(f * floor2, floor2);
        }
        d5b d5bVar2 = d5bVar;
        Pair P0 = cn.P0(str);
        if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
            float f2 = d5bVar2.a;
            d5bVar2.a = d5bVar2.b;
            d5bVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) P0.first).intValue();
        ((Integer) P0.second).getClass();
        sp8 sp8Var = new sp8(context, V, d5bVar2, str, intValue);
        sp8Var.setDelegate(this);
        tc8Var.addView(sp8Var);
        W();
        return sp8Var;
    }

    @Override
    public final void c(int i) {
        hb4 hb4Var = this.n0;
        if (hb4Var instanceof w4c) {
            A0((w4c) hb4Var, i);
            vm8 e = vm8.e(this.l1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final nk9 c0(boolean z) {
        String str;
        d5b d5bVar = new d5b(cn.M(106.0f), cn.M(106.0f));
        PointF V = V();
        tc8 tc8Var = this.v0;
        if (tc8Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < tc8Var.getChildCount(); i++) {
                    View childAt = tc8Var.getChildAt(i);
                    if (hgf.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < cn.M(6.0f)) {
                        break;
                    }
                }
                V.x = (tc8Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (tc8Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, tc8Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, tc8Var.getMeasuredHeight(), 0.0f);
            }
        }
        ?? hb4Var = new hb4(getContext(), V);
        hb4Var.w0 = new btb(hb4Var);
        hb4Var.x0 = new btb(hb4Var);
        hb4Var.y0 = new kk9(hb4Var);
        hb4Var.z0 = new kk9(hb4Var);
        io ioVar = new io((View) hb4Var);
        hb4Var.B0 = ioVar;
        io ioVar2 = new io((View) hb4Var);
        hb4Var.C0 = ioVar2;
        hb4Var.E0 = 1.0f;
        hb4Var.v0 = d5bVar;
        ioVar2.f(true, 1.0f);
        ioVar.f(true, 1.0f);
        ArrayList arrayList = i57.e0(yuc.w0).h;
        kk9 kk9Var = hb4Var.y0;
        int i2 = 0;
        while (true) {
            if (i2 < arrayList.size()) {
                if (((TLRPC.TL_availableReaction) arrayList.get(i2)).title.equals("Red Heart")) {
                    str = ((TLRPC.TL_availableReaction) arrayList.get(i2)).reaction;
                    break;
                }
                i2++;
            } else {
                str = ((TLRPC.TL_availableReaction) arrayList.get(0)).reaction;
                break;
            }
        }
        pl9 b = pl9.b(str);
        hb4Var.A0 = b;
        kk9Var.e(b);
        hb4Var.k();
        hb4Var.setDelegate(this);
        tc8Var.addView(hb4Var);
        W();
        if (z) {
            u0(hb4Var);
            w0(hb4Var);
        }
        return hb4Var;
    }

    public final r6a d0(String str, boolean z) {
        float f;
        this.V1 = true;
        this.X1 = true;
        h0();
        tc8 tc8Var = this.v0;
        int measuredWidth = tc8Var.getMeasuredWidth();
        tc8Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.x1;
        }
        float floor = (float) Math.floor(0.43f * f);
        d5b d5bVar = new d5b(floor, floor);
        r6a r6aVar = new r6a(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - cn.M(16.0f), (d5bVar.b / 2.0f) + cn.M(72.0f)), d5bVar, str);
        r6aVar.setDelegate(this);
        tc8Var.addView(r6aVar);
        W();
        if (z) {
            u0(r6aVar);
            post(new bc8(this, r6aVar, (byte) 0));
        }
        this.X1 = false;
        return r6aVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.W1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        d17 d17Var;
        int i = 0;
        if ((view == this.s0 || view == this.t0 || view == this.v0 || view == this.u0) && (d17Var = this.j0) != null) {
            canvas.save();
            if (!this.r0) {
                i = cn.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = d17Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * d17Var.e)) / d17Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * d17Var.f)) / d17Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - cn.M(48.0f))) - scaleY) / 2.0f) + cn.M(8.0f) + i + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final qc8 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        d17 d17Var = this.j0;
        if (d17Var != null) {
            f = -(d17Var.k + d17Var.d);
            f2 = 0.75f / d17Var.c;
        } else {
            f = 0.0f;
        }
        vb6 vb6Var = new vb6(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        ?? nmbVar = new nmb(context, vb6Var.a, vb6Var.c, vb6Var.b, new d5b(floor, floor), document, obj);
        boolean N4 = qh7.N4(document);
        ImageReceiver imageReceiver = nmbVar.C0;
        if (N4) {
            imageReceiver.r1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.l0(12);
        nmbVar.setDelegate(this);
        this.v0.addView(nmbVar);
        W();
        return nmbVar;
    }

    public final w4c f0(boolean z) {
        d5b paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        w4c w4cVar = new w4c(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.g1, this.p0);
        float f = paintingSize.a / 9.0f;
        zb8 zb8Var = new zb8(this, (byte) 0);
        w4cVar.B0 = (int) (0.5f * f);
        w4cVar.C0 = (int) (f * 2.0f);
        w4cVar.D0 = zb8Var;
        float f2 = K0.x;
        tc8 tc8Var = this.v0;
        if (f2 == tc8Var.getMeasuredWidth() / 2.0f) {
            w4cVar.setStickyX(2);
        }
        if (K0.y == tc8Var.getMeasuredHeight() / 2.0f) {
            w4cVar.setStickyY(2);
        }
        w4cVar.setDelegate(this);
        w4cVar.setMaxWidth(this.x1 - cn.M(32.0f));
        int i = this.l1;
        w4cVar.setTypeface(vm8.e(i).j);
        w4cVar.setType(vm8.e(i).h);
        tc8Var.addView(w4cVar, eff.c(-2.0f, -2));
        W();
        d17 d17Var = this.j0;
        if (d17Var != null) {
            w4cVar.j(1.0f / d17Var.c);
            w4cVar.f(-(d17Var.k + d17Var.d));
        }
        if (z) {
            u0(w4cVar);
            w4cVar.q();
            x0(w4cVar, false);
            w4cVar.getFocusedView().requestFocus();
            cn.I3(w4cVar.getFocusedView());
            this.o0 = true;
            int i2 = vm8.e(i).g;
            fb8 fb8Var = this.P0;
            fb8Var.d(i2, true);
            fb8Var.setOutlineType(vm8.e(i).h);
        }
        return w4cVar;
    }

    public final njd g0(kjd kjdVar) {
        int measuredWidth;
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        tc8 tc8Var = this.v0;
        if (tc8Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.x1;
        } else {
            measuredWidth = tc8Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - cn.M(58.0f);
        njd njdVar = new njd(getContext(), K0, this.l1, kjdVar, f / 240.0f, M);
        if (K0.x == tc8Var.getMeasuredWidth() / 2.0f) {
            njdVar.setStickyX(2);
        }
        if (K0.y == tc8Var.getMeasuredHeight() / 2.0f) {
            njdVar.setStickyY(2);
        }
        lzb lzbVar = this.g1;
        if (lzbVar != null && (i = lzbVar.a) != -47814) {
            njdVar.setColor(i);
        }
        njdVar.setDelegate(this);
        njdVar.setMaxWidth(M);
        tc8Var.addView(njdVar, eff.c(-2.0f, -2));
        W();
        d17 d17Var = this.j0;
        if (d17Var != null) {
            njdVar.j(1.0f / d17Var.c);
            njdVar.f(-(d17Var.k + d17Var.d));
        }
        return njdVar;
    }

    public int getAdditionalBottom() {
        return cn.M(24.0f);
    }

    public int getAdditionalTop() {
        return cn.M(48.0f);
    }

    public Bitmap getBlurBitmap() {
        return this.s0.c(true, false);
    }

    public View getBottomLayout() {
        return this.x0;
    }

    public View getCancelView() {
        return this.e0;
    }

    public float getCropRotation() {
        d17 d17Var = this.j0;
        if (d17Var != null) {
            return d17Var.d + d17Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.f0;
    }

    public View getEntitiesView() {
        return this.v0;
    }

    public long getLcm() {
        return this.K0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        co[] coVarArr;
        tc8 tc8Var = this.v0;
        int childCount = tc8Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = tc8Var.getChildAt(i);
            if (childAt instanceof nmb) {
                TLRPC.Document sticker = ((nmb) childAt).getSticker();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = sticker.id;
                tL_inputDocument.access_hash = sticker.access_hash;
                byte[] bArr = sticker.file_reference;
                tL_inputDocument.file_reference = bArr;
                if (bArr == null) {
                    tL_inputDocument.file_reference = new byte[0];
                }
                arrayList.add(tL_inputDocument);
            } else if (childAt instanceof w4c) {
                CharSequence text = ((w4c) childAt).getText();
                if ((text instanceof Spanned) && (coVarArr = (co[]) ((Spanned) text).getSpans(0, text.length(), co.class)) != null) {
                    for (co coVar : coVarArr) {
                        if (coVar != null) {
                            TLRPC.Document document = coVar.document;
                            if (document == null) {
                                document = rn.e(this.l1, coVar.getDocumentId());
                            }
                            if (document != null) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                                tL_inputDocument2.id = document.id;
                                tL_inputDocument2.access_hash = document.access_hash;
                                byte[] bArr2 = document.file_reference;
                                tL_inputDocument2.file_reference = bArr2;
                                if (bArr2 == null) {
                                    tL_inputDocument2.file_reference = new byte[0];
                                }
                                arrayList.add(tL_inputDocument2);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public float getOffsetTranslationY() {
        return 0.0f;
    }

    public List<View> getPreviewViews() {
        return Arrays.asList(this.s0, this.t0, this.v0, this.u0);
    }

    public View getRenderInputView() {
        return this.t0;
    }

    public fr9 getRenderView() {
        return this.s0;
    }

    public hb4 getSelectedEntity() {
        return this.n0;
    }

    public View getSelectionEntitiesView() {
        return this.u0;
    }

    public View getTextDimView() {
        return this.B0;
    }

    public View getTopLayout() {
        return this.w0;
    }

    public View getWeightChooserView() {
        return this.H0;
    }

    @Override
    public final boolean h(MotionEvent motionEvent) {
        if (this.W1) {
            return false;
        }
        if (this.n0 != null) {
            x0(null, true);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(x, y);
        this.s0.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        int i = 0;
        while (true) {
            tc8 tc8Var = this.v0;
            if (i < tc8Var.getChildCount()) {
                View childAt = tc8Var.getChildAt(i);
                if (childAt instanceof r6a) {
                    if (this.n0 == childAt) {
                        x0(null, true);
                    }
                    childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(k93.h).withEndAction(new bc8(this, (r6a) childAt, (byte) 1)).start();
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean i(hb4 hb4Var) {
        return x0(hb4Var, true);
    }

    public abstract void i0();

    public final ah7 j0() {
        int i = 0;
        while (true) {
            tc8 tc8Var = this.v0;
            if (i < tc8Var.getChildCount()) {
                View childAt = tc8Var.getChildAt(i);
                if (childAt instanceof ah7) {
                    return (ah7) childAt;
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final android.graphics.Bitmap k0(java.util.ArrayList r38, boolean r39, boolean r40, boolean r41, boolean r42, defpackage.crb r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc8.k0(java.util.ArrayList, boolean, boolean, boolean, boolean, crb):android.graphics.Bitmap");
    }

    public final boolean l0() {
        if (!this.h0.a() && !this.V1) {
            return false;
        }
        return true;
    }

    public final void m0(boolean z) {
        if (this.a2) {
            D0(0);
        }
        if (z) {
            n94 n94Var = this.Z1;
            if (n94Var != null && n94Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Z1.getMeasuredHeight());
                ofFloat.addUpdateListener(new rb8(this, (byte) 0));
                this.c2 = true;
                ofFloat.addListener(new mc8(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
                return;
            }
            n0();
        }
    }

    public final void n0() {
        n94 n94Var;
        if (!this.a2 && (n94Var = this.Z1) != null && n94Var.getVisibility() != 8) {
            this.Z1.setVisibility(8);
        }
        int i = this.d2;
        this.d2 = 0;
        if (i != 0) {
            this.u1.a();
        }
    }

    @Override
    public final boolean o() {
        return !(this.n0 instanceof ah7);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        if1 if1Var = this.Q1;
        if (if1Var != null) {
            if1Var.f(null);
            jf1 jf1Var = if1Var.c;
            if (jf1Var != null) {
                jf1Var.e();
                if1Var.c = null;
            }
            if1Var.a.o(false);
        }
        this.S1.o(false);
        bl9 bl9Var = this.F1;
        if (bl9Var != null) {
            cn.F2(bl9Var);
            this.F1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        df1 df1Var;
        this.k0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = cn.q.y;
        a.getCurrentActionBarHeight();
        getAdditionalTop();
        getAdditionalBottom();
        Bitmap bitmap = this.g0;
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        } else {
            a.getCurrentActionBarHeight();
        }
        float f = this.l0.a;
        hb4 hb4Var = this.n0;
        if (hb4Var != null) {
            hb4Var.m();
        }
        measureChild(this.x0, i, i2);
        measureChild(this.H0, i, i2);
        measureChild(this.z0, i, i2);
        if1 if1Var = this.Q1;
        if (if1Var != null && (df1Var = if1Var.e) != null) {
            df1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.y0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.d2 - this.s1.getPaddingUnderContainer(), J()), 1073741824));
        hc8 hc8Var = this.w0;
        hc8Var.setPadding(hc8Var.getPaddingLeft(), cn.M(12.0f), hc8Var.getPaddingRight(), hc8Var.getPaddingBottom());
        measureChild(hc8Var, i, i2);
        this.k0 = false;
        if (cn.M(20.0f) >= 0 && !this.a2 && !this.c2) {
            this.k0 = true;
            n0();
            this.k0 = false;
        }
        if (cn.M(20.0f) >= 0) {
            return;
        }
        n0();
    }

    @Override
    public final boolean p() {
        return !this.o0;
    }

    public final void p0(vm8 vm8Var, Integer num) {
        vm8Var.h(num.intValue(), true);
        vm8Var.g();
        setNewColor(num.intValue());
        this.c1.setSelectedColorIndex(vm8Var.d());
        this.z1 = null;
    }

    public final void q0(Integer num) {
        setNewColor(num.intValue());
        C0(false);
    }

    public final boolean r0() {
        if (this.I1) {
            if (this.F1.getReactionsWindow() != null && !this.F1.getReactionsWindow().r) {
                this.F1.b();
                return true;
            }
            I0(false);
            return true;
        } else if (this.h1) {
            C0(false);
            return true;
        } else if (this.a2) {
            m0(true);
            return true;
        } else if (!this.o0) {
            return false;
        } else {
            if (this.q0) {
                this.q0 = false;
                this.u1.b(true);
                return false;
            }
            x0(null, true);
            return true;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.k0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(t31 t31Var) {
        boolean z = t31Var instanceof n31;
        ad8 ad8Var = this.H0;
        if (!z && !(t31Var instanceof p31)) {
            ad8Var.b(0.05f, 1.0f);
        } else {
            ad8Var.b(0.4f, 1.75f);
        }
        ad8Var.setDrawCenter(!(t31Var instanceof s31));
        sc8 sc8Var = this.s0;
        if (sc8Var.getCurrentBrush() instanceof s31) {
            this.G0 = true;
        }
        sc8Var.setBrush(t31Var);
        lzb lzbVar = this.g1;
        int i = lzbVar.a;
        lzbVar.a = vm8.e(this.l1).c();
        lzbVar.c = this.I0.get();
        y0(lzbVar, Integer.valueOf(i), false);
        this.t0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurManager(so0 so0Var) {
        this.K1 = so0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.W1 != z) {
            this.W1 = z;
            if (z) {
                x0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            tc8 tc8Var = this.v0;
            if (i < tc8Var.getChildCount()) {
                View childAt = tc8Var.getChildAt(i);
                if (childAt instanceof nmb) {
                    ImageReceiver imageReceiver = ((nmb) childAt).C0;
                    vi9 x = imageReceiver.x();
                    imageReceiver.l();
                    if (x != null) {
                        x.J(Math.round(((((float) j) % ((float) x.n())) / ((float) x.n())) * x.e[0]), true, false);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setHasAudio(boolean z) {
        if (z != this.E1) {
            this.E1 = z;
            W();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.r1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.q1 = runnable;
    }

    @Override
    public final void t() {
        if (!this.b2 && !this.a2) {
            this.V1 = true;
            f0(true);
            return;
        }
        if (this.a2) {
            hb4 hb4Var = this.n0;
            if (hb4Var instanceof w4c) {
                this.u1.e = true;
                cn.I3(((w4c) hb4Var).getEditText());
            }
        }
        D0(!this.a2 ? 1 : 0);
    }

    public final void t0() {
        int i = this.C0;
        L0(1);
        postDelayed(new sy6(this, (byte) 12), 350L);
        nc8 nc8Var = new nc8(this, getContext(), this.m1, i);
        this.U1 = nc8Var;
        tub tubVar = this.s1;
        Objects.requireNonNull(tubVar);
        nc8Var.v1 = new m35(tubVar, (byte) 28);
        boolean[] zArr = {true};
        nc8Var.setOnDismissListener(new eb6(this, zArr, i, (byte) 1));
        nc8Var.x1 = new ac8(this);
        nc8Var.F0(new q(this, zArr, nc8Var, (byte) 2));
        nc8Var.show();
        s0(true);
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        View view;
        View view2 = (View) this.s0.getParent();
        if (view2 == null || (view = (View) view2.getParent()) == null) {
            return;
        }
        float x = (f - view2.getX()) - view.getLeft();
        float y = (f2 - view2.getY()) - view.getTop();
        float pivotX = ((x - view2.getPivotX()) / view2.getScaleX()) + view2.getPivotX();
        float pivotY = view2.getPivotY();
        fArr[0] = pivotX;
        fArr[1] = ((y - view2.getPivotY()) / view2.getScaleY()) + pivotY;
    }

    public final void u0(hb4 hb4Var) {
        this.h0.b(hb4Var.getUUID(), new yb8(this, hb4Var, (byte) 0));
    }

    @Override
    public final void updateColors() {
        this.k1.setColor(-15132391);
    }

    @Override
    public final int[] v(hb4 hb4Var) {
        int[] iArr = this.Y1;
        iArr[0] = (int) hb4Var.getPosition().x;
        iArr[1] = (int) hb4Var.getPosition().y;
        return iArr;
    }

    public final void v0(hb4 hb4Var) {
        hb4 hb4Var2 = this.n0;
        if (hb4Var == hb4Var2 && hb4Var2 != null) {
            hb4Var2.l(hb4Var2.r0, false);
            x0(null, true);
            if (hb4Var instanceof w4c) {
                ValueAnimator valueAnimator = this.F0;
                if (valueAnimator != null && this.D0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.v0.removeView(hb4Var);
        W();
        if (hb4Var != null) {
            UUID uuid = hb4Var.getUUID();
            ysc yscVar = this.h0;
            yscVar.b.remove(uuid);
            yscVar.c.remove(uuid);
            cn.g3(new ulc(yscVar, (byte) 7));
        }
        ad8 ad8Var = this.H0;
        sp4 sp4Var = this.I0;
        ad8Var.setValueOverride(sp4Var);
        ad8Var.setShowPreview(true);
        float f = sp4Var.get();
        lzb lzbVar = this.g1;
        lzbVar.c = f;
        y0(lzbVar, null, false);
        if (!this.X1 && (hb4Var instanceof r6a)) {
            uub uubVar = ((ytb) this).k2;
            jub jubVar = uubVar.b1;
            if (jubVar != null) {
                jubVar.s(null, null, true);
            }
            ytb ytbVar = uubVar.z1;
            if (ytbVar != null) {
                ytbVar.h0();
            }
            kub kubVar = uubVar.g1;
            if (kubVar != null) {
                kubVar.setHasRoundVideo(false);
            }
            crb crbVar = uubVar.O1;
            if (crbVar != null) {
                File file = crbVar.o0;
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                    crbVar = uubVar.O1;
                    crbVar.o0 = null;
                }
                if (crbVar.p0 != null) {
                    try {
                        new File(uubVar.O1.p0).delete();
                    } catch (Exception unused2) {
                    }
                    uubVar.O1.p0 = null;
                }
            }
        }
    }

    @Override
    public final vm8 w() {
        return vm8.e(this.l1);
    }

    public final void w0(hb4 hb4Var) {
        x0(hb4Var, true);
    }

    public final boolean x0(hb4 hb4Var, boolean z) {
        boolean z2;
        acc accVar;
        acc accVar2;
        bl9 bl9Var;
        int i;
        int i2;
        boolean z3 = hb4Var instanceof w4c;
        int i3 = 0;
        if (z3 && ((i2 = this.D0) != -1 ? i2 != 2 : this.C0 != 2)) {
            ValueAnimator valueAnimator = this.F0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.h1) {
                C0(false);
            }
            L0(2);
        }
        boolean z4 = true;
        if (z3 && z) {
            w4c w4cVar = (w4c) hb4Var;
            int gravity = w4cVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            fb8 fb8Var = this.P0;
            fb8Var.setAlignment(i);
            ob8 typeface = w4cVar.getTypeface();
            if (typeface != null) {
                fb8Var.setTypeface(typeface.a);
            }
            fb8Var.e(w4cVar.getType(), true);
            this.y0.invalidate();
        }
        hb4 hb4Var2 = this.n0;
        if (hb4Var2 != null) {
            if (hb4Var2 == hb4Var) {
                if (!hb4Var.i0) {
                    if (hb4Var instanceof ar6) {
                        ar6 ar6Var = (ar6) hb4Var;
                        ar6Var.setType((ar6Var.getType() + 1) % ar6Var.getTypesCount());
                        return true;
                    } else if (hb4Var instanceof njd) {
                        njd njdVar = (njd) hb4Var;
                        njdVar.setType((njdVar.getType() + 1) % njdVar.getTypesCount());
                        return true;
                    } else if (hb4Var instanceof wj6) {
                        wj6 wj6Var = (wj6) hb4Var;
                        lj6 lj6Var = wj6Var.v0;
                        if (lj6Var.e()) {
                            if (lj6Var.getPreviewType() == 0) {
                                i3 = 1;
                            }
                            lj6Var.setPreviewType(i3);
                            return true;
                        }
                        wj6Var.setType(wj6Var.getNextType());
                        return true;
                    } else if (!this.o0) {
                        if (hb4Var instanceof w4c) {
                            this.q0 = true;
                            i0();
                            return true;
                        } else if (hb4Var instanceof nk9) {
                            nk9 nk9Var = (nk9) hb4Var;
                            if (this.I1 && this.G1 == hb4Var) {
                                nk9Var.q(true);
                                return true;
                            }
                            nk9 nk9Var2 = this.G1;
                            if (nk9Var2 != null && nk9Var2 != nk9Var && (bl9Var = this.F1) != null) {
                                bl9Var.animate().alpha(0.0f).setListener(new kc8(bl9Var, (byte) 0));
                                this.F1 = null;
                                this.I1 = false;
                                this.H1 = 0.0f;
                            }
                            if (this.F1 == null) {
                                bl9 bl9Var2 = new bl9(2, this.l1, new kx0(new ab3(), (byte) 2), getContext(), LaunchActivity.R());
                                this.F1 = bl9Var2;
                                wo0 wo0Var = new wo0(this.K1, bl9Var2, 0, false);
                                this.F1.setPadding(0, cn.M(22.0f), 0, cn.M(22.0f));
                                this.s1.addView(this.F1, eff.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                                Paint paint = new Paint(1);
                                paint.setColor(mr2.p(-16777216, 120));
                                this.F1.setDelegate(new lc8(this, wo0Var, paint));
                                this.F1.m(null, null, true);
                            }
                            this.F1.setFragment(LaunchActivity.R());
                            this.G1 = nk9Var;
                            I0(true);
                            return true;
                        } else {
                            G0(hb4Var2);
                            return true;
                        }
                    } else if (hb4Var2 instanceof w4c) {
                        cn.I3(((w4c) hb4Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            hb4Var2.l(hb4Var2.r0, false);
            hb4 hb4Var3 = this.n0;
            if (hb4Var3 instanceof w4c) {
                ((w4c) hb4Var3).r();
                if (!z3) {
                    this.o0 = false;
                    cn.x1(((w4c) this.n0).getFocusedView());
                    m0(false);
                }
            } else if ((hb4Var3 instanceof r6a) && (accVar2 = ((ytb) this).k2.d1) != null) {
                accVar2.r(false);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        hb4 hb4Var4 = this.n0;
        this.n0 = hb4Var;
        if ((hb4Var4 instanceof w4c) && TextUtils.isEmpty(((w4c) hb4Var4).getText()) && !(hb4Var4 instanceof nf1)) {
            v0(hb4Var4);
        }
        hb4 hb4Var5 = this.n0;
        if (hb4Var4 != hb4Var5 && (hb4Var5 instanceof r6a) && (accVar = ((ytb) this).k2.d1) != null) {
            accVar.r(true);
        }
        hb4 hb4Var6 = this.n0;
        sp4 sp4Var = this.I0;
        lzb lzbVar = this.g1;
        ad8 ad8Var = this.H0;
        if (hb4Var6 != null) {
            hc8 hc8Var = this.u0;
            hb4Var6.r0 = hc8Var;
            hb4Var6.l(hc8Var, true);
            hb4 hb4Var7 = this.n0;
            if (hb4Var7 instanceof w4c) {
                w4c w4cVar2 = (w4c) hb4Var7;
                w4cVar2.getSwatch().c = lzbVar.c;
                w4cVar2.E0 = false;
                z0(w4cVar2.getSwatch());
                setTextWeightRange(w4cVar2);
                ad8Var.setValueOverride(new jb6(w4cVar2, (int) (this.l0.a / 9.0f), (byte) 1));
                ad8Var.setShowPreview(false);
            } else {
                ad8Var.setValueOverride(sp4Var);
                ad8Var.setShowPreview(true);
                lzbVar.c = sp4Var.get();
                y0(lzbVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.F0;
            if (valueAnimator2 != null && this.D0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.h1) {
                C0(false);
            }
            L0(0);
            ad8Var.setValueOverride(sp4Var);
            ad8Var.setShowPreview(true);
            lzbVar.c = sp4Var.get();
            y0(lzbVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(lzb lzbVar, Integer num, boolean z) {
        lzb lzbVar2 = this.g1;
        if (lzbVar2 != lzbVar) {
            lzbVar2.a = lzbVar.a;
            lzbVar2.b = lzbVar.b;
            lzbVar2.c = lzbVar.c;
            int i = this.l1;
            vm8.e(i).h(lzbVar.a, true);
            vm8.e(i).j(lzbVar.c);
        }
        int i2 = lzbVar.a;
        sc8 sc8Var = this.s0;
        sc8Var.setColor(i2);
        sc8Var.setBrushSize(lzbVar.c);
        int i3 = lzbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new da4(this, num, i3, (byte) 3));
            duration.start();
        } else {
            gc8 gc8Var = this.x0;
            if (gc8Var != null) {
                gc8Var.invalidate();
            }
        }
        hb4 hb4Var = this.n0;
        if (hb4Var instanceof w4c) {
            if (!this.P1) {
                ((w4c) hb4Var).setSwatch(new lzb(lzbVar.b, lzbVar.c, lzbVar.a));
            }
        } else if (z) {
            if (hb4Var instanceof ar6) {
                ((ar6) hb4Var).setColor(lzbVar.a);
                ((ar6) this.n0).setType(3);
            } else if (hb4Var instanceof njd) {
                ((njd) hb4Var).setColor(lzbVar.a);
                ((njd) this.n0).setType(3);
            } else if (hb4Var instanceof wj6) {
                ((wj6) hb4Var).setColor(lzbVar.a);
                ((wj6) this.n0).setType(0);
            }
        }
    }

    @Override
    public final void z() {
        H0(new zb8(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(lzb lzbVar) {
        y0(lzbVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
