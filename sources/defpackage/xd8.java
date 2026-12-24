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
public abstract class xd8 extends j6b implements gc8, hb4, cc8, h6b, pvb {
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
    public bm9 F1;
    public boolean G0;
    public nl9 G1;
    public final ae8 H0;
    public float H1;
    public final up4 I0;
    public boolean I1;
    public final int J0;
    public boolean J1;
    public BigInteger K0;
    public to0 K1;
    public TextView L0;
    public final g30 L1;
    public TextView M0;
    public final ivb M1;
    public TextView N0;
    public boolean N1;
    public final hc8 O0;
    public ObjectAnimator O1;
    public final ec8 P0;
    public boolean P1;
    public final pc8 Q0;
    public final kf1 Q1;
    public final ImageView R0;
    public final bsb R1;
    public final LinearLayout S0;
    public final ei3 S1;
    public final TextView T0;
    public final float[] T1;
    public final TextView U0;
    public nd8 U1;
    public final TextView V0;
    public boolean V1;
    public final TextView W0;
    public boolean W1;
    public final Paint X0;
    public boolean X1;
    public final Paint Y0;
    public final int[] Y1;
    public float Z0;
    public p94 Z1;
    public boolean a1;
    public boolean a2;
    public g9b b1;
    public boolean b2;
    public final id8 c1;
    public boolean c2;
    public final Paint d1;
    public int d2;
    public final ub8 e0;
    public final Paint e1;
    public boolean e2;
    public final zb8 f0;
    public final Paint f1;
    public int f2;
    public final Bitmap g0;
    public final s0c g1;
    public int g2;
    public final huc h0;
    public boolean h1;
    public int h2;
    public final qv3 i0;
    public g9b i1;
    public boolean i2;
    public final s17 j0;
    public float j1;
    public boolean k0;
    public final Paint k1;
    public c6b l0;
    public final int l1;
    public boolean m0;
    public final fx5 m1;
    public jb4 n0;
    public o8 n1;
    public boolean o0;
    public wd8 o1;
    public int p0;
    public Rect p1;
    public boolean q0;
    public Runnable q1;
    public final boolean r0;
    public Runnable r1;
    public final sd8 s0;
    public final rvb s1;
    public final wb t0;
    public AnimatorSet t1;
    public final hd8 u0;
    public final jd8 u1;
    public final td8 v0;
    public bsb v1;
    public final hd8 w0;
    public ArrayList w1;
    public final gd8 x0;
    public int x1;
    public final hd8 y0;
    public int y1;
    public final FrameLayout z0;
    public mr2 z1;

    public xd8(Context context, boolean z, File file, boolean z2, boolean z3, rvb rvbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, bsb bsbVar, int i3, int i4, s17 s17Var, to0 to0Var, cb3 cb3Var, g30 g30Var, ivb ivbVar) {
        super(context, activity);
        he8 he8Var;
        to0 to0Var2;
        this.C0 = 0;
        this.D0 = -1;
        final xub xubVar = (xub) this;
        up4 up4Var = new up4(xubVar, (byte) 26);
        this.I0 = up4Var;
        Paint paint = new Paint(1);
        this.X0 = paint;
        Paint paint2 = new Paint(1);
        this.Y0 = paint2;
        this.d1 = new Paint(1);
        this.e1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.f1 = paint3;
        s0c s0cVar = new s0c(1.0f, 0.016773745f, -1);
        this.g1 = s0cVar;
        this.k1 = new Paint(1);
        ei3 ei3Var = new ei3(xubVar);
        this.S1 = ei3Var;
        this.T1 = new float[2];
        this.W1 = false;
        this.Y1 = new int[2];
        new kk7(xubVar, (byte) 4);
        setDelegate(this);
        this.K1 = to0Var;
        this.L1 = g30Var;
        this.A1 = z;
        this.B1 = file;
        this.C1 = z2;
        this.D1 = z3;
        this.s1 = rvbVar;
        this.x1 = i3;
        this.y1 = i4;
        this.M1 = ivbVar;
        this.l1 = i;
        if (z2 && !z3 && bsbVar != null && bsbVar.L != null && !bsbVar.v()) {
            this.R1 = bsbVar;
            File file2 = bsbVar.L;
            kf1 kf1Var = (file2 != null && file2.exists() && DictationAsr.U(i)) ? new kf1(file2, ei3Var) : null;
            this.Q1 = kf1Var;
            if (kf1Var != null) {
                kf1Var.d = new uc8(xubVar, (byte) 0);
            }
        }
        fx5 fx5Var = new fx5(cb3Var);
        this.m1 = fx5Var;
        this.j0 = s17Var;
        this.r0 = context instanceof BubbleActivity;
        vn8 e = vn8.e(i);
        e.i(0, true);
        s0cVar.a = e.c();
        s0cVar.c = e.i;
        qv3 qv3Var = new qv3("Paint", true);
        this.i0 = qv3Var;
        this.g0 = bitmap;
        this.J0 = i2;
        huc hucVar = new huc();
        this.h0 = hucVar;
        hucVar.a = new xc8(xubVar, (byte) 0);
        View view = new View(context);
        this.B0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        he8 he8Var2 = new he8(getPaintingSize(), null, i2, to0Var);
        if (bsbVar == null || !bsbVar.u) {
            he8Var = he8Var2;
            to0Var2 = to0Var;
        } else {
            he8Var = he8Var2;
            to0Var2 = null;
        }
        sd8 sd8Var = new sd8(xubVar, context, he8Var, bitmap, bitmap2, to0Var2);
        this.s0 = sd8Var;
        sd8Var.setDelegate(new lo4(xubVar, (byte) 24));
        sd8Var.setUndoStore(hucVar);
        sd8Var.setQueue(qv3Var);
        sd8Var.setVisibility(4);
        wb wbVar = new wb((byte) 24, context, xubVar);
        this.t0 = wbVar;
        wbVar.setVisibility(4);
        td8 td8Var = new td8(xubVar, context, new oo4(xubVar, (byte) 23));
        this.v0 = td8Var;
        this.v1 = bsbVar;
        this.w1 = arrayList;
        if (this.x1 > 0 && this.y1 > 0) {
            B0();
        }
        td8Var.setVisibility(4);
        this.u0 = new hd8(xubVar, context, (byte) 1);
        hd8 hd8Var = new hd8(xubVar, context, (byte) 2);
        this.w0 = hd8Var;
        hd8Var.setPadding(cn.M(4.0f), cn.M(12.0f), cn.M(4.0f), cn.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        hd8Var.setBackground(new GradientDrawable(orientation, new int[]{1073741824, 0}));
        addView(hd8Var, mgf.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.R0 = imageView;
        imageView.setImageResource(2131232562);
        imageView.setPadding(cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
        imageView.setBackground(l8c.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                xub xubVar2 = xubVar;
                switch (b) {
                    case 0:
                        if (xubVar2.h1) {
                            xubVar2.C0(false);
                            return;
                        } else if (xubVar2.a2) {
                            xubVar2.m0(true);
                            return;
                        } else if (xubVar2.o0) {
                            xubVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = xubVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        sd8 sd8Var2 = xubVar2.s0;
                        if (sd8Var2 != null && (sd8Var2.getCurrentBrush() instanceof u31)) {
                            sd8Var2.b();
                            xubVar2.O0.setSelectedIndex(1);
                            xubVar2.s((v31) v31.a.get(0));
                            return;
                        }
                        xubVar2.h0.c();
                        return;
                    case 2:
                        sd8 sd8Var3 = xubVar2.s0;
                        huc hucVar2 = xubVar2.h0;
                        if (hucVar2.a()) {
                            if (sd8Var3 != null && (sd8Var3.getCurrentBrush() instanceof u31)) {
                                sd8Var3.b();
                                xubVar2.O0.setSelectedIndex(1);
                                xubVar2.s((v31) v31.a.get(0));
                            }
                            if (sd8Var3 != null) {
                                sd8Var3.a();
                            }
                            hucVar2.c.clear();
                            hucVar2.b.clear();
                            cn.g3(new bpc(hucVar2, (byte) 5));
                            xubVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        jb4 jb4Var = xubVar2.n0;
                        if (jb4Var instanceof d6c) {
                            cn.x1(((d6c) jb4Var).getFocusedView());
                        }
                        if (xubVar2.a2) {
                            xubVar2.m0(false);
                        }
                        xubVar2.v0(xubVar2.n0);
                        xubVar2.x0(null, true);
                        return;
                    default:
                        xubVar2.x0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        hd8Var.addView(imageView, mgf.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(l8c.d0(822083583, 7, -1));
        linearLayout.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.T0 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(xo6.M0(2131746829, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131232563);
        linearLayout.addView(imageView2, mgf.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, mgf.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new q30((byte) 13));
        hd8Var.addView(linearLayout, mgf.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.U0 = textView2;
        textView2.setBackground(l8c.d0(822083583, 7, -1));
        textView2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        textView2.setText(xo6.M0(2131746841, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(cn.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                xub xubVar2 = xubVar;
                switch (b) {
                    case 0:
                        if (xubVar2.h1) {
                            xubVar2.C0(false);
                            return;
                        } else if (xubVar2.a2) {
                            xubVar2.m0(true);
                            return;
                        } else if (xubVar2.o0) {
                            xubVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = xubVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        sd8 sd8Var2 = xubVar2.s0;
                        if (sd8Var2 != null && (sd8Var2.getCurrentBrush() instanceof u31)) {
                            sd8Var2.b();
                            xubVar2.O0.setSelectedIndex(1);
                            xubVar2.s((v31) v31.a.get(0));
                            return;
                        }
                        xubVar2.h0.c();
                        return;
                    case 2:
                        sd8 sd8Var3 = xubVar2.s0;
                        huc hucVar2 = xubVar2.h0;
                        if (hucVar2.a()) {
                            if (sd8Var3 != null && (sd8Var3.getCurrentBrush() instanceof u31)) {
                                sd8Var3.b();
                                xubVar2.O0.setSelectedIndex(1);
                                xubVar2.s((v31) v31.a.get(0));
                            }
                            if (sd8Var3 != null) {
                                sd8Var3.a();
                            }
                            hucVar2.c.clear();
                            hucVar2.b.clear();
                            cn.g3(new bpc(hucVar2, (byte) 5));
                            xubVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        jb4 jb4Var = xubVar2.n0;
                        if (jb4Var instanceof d6c) {
                            cn.x1(((d6c) jb4Var).getFocusedView());
                        }
                        if (xubVar2.a2) {
                            xubVar2.m0(false);
                        }
                        xubVar2.v0(xubVar2.n0);
                        xubVar2.x0(null, true);
                        return;
                    default:
                        xubVar2.x0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        hd8Var.addView(textView2, mgf.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.V0 = textView3;
        textView3.setBackground(l8c.d0(822083583, 7, -1));
        textView3.setText(xo6.M0(2131752024, null));
        textView3.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(cn.o());
        textView3.setTextSize(1, 16.0f);
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                xub xubVar2 = xubVar;
                switch (b) {
                    case 0:
                        if (xubVar2.h1) {
                            xubVar2.C0(false);
                            return;
                        } else if (xubVar2.a2) {
                            xubVar2.m0(true);
                            return;
                        } else if (xubVar2.o0) {
                            xubVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = xubVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        sd8 sd8Var2 = xubVar2.s0;
                        if (sd8Var2 != null && (sd8Var2.getCurrentBrush() instanceof u31)) {
                            sd8Var2.b();
                            xubVar2.O0.setSelectedIndex(1);
                            xubVar2.s((v31) v31.a.get(0));
                            return;
                        }
                        xubVar2.h0.c();
                        return;
                    case 2:
                        sd8 sd8Var3 = xubVar2.s0;
                        huc hucVar2 = xubVar2.h0;
                        if (hucVar2.a()) {
                            if (sd8Var3 != null && (sd8Var3.getCurrentBrush() instanceof u31)) {
                                sd8Var3.b();
                                xubVar2.O0.setSelectedIndex(1);
                                xubVar2.s((v31) v31.a.get(0));
                            }
                            if (sd8Var3 != null) {
                                sd8Var3.a();
                            }
                            hucVar2.c.clear();
                            hucVar2.b.clear();
                            cn.g3(new bpc(hucVar2, (byte) 5));
                            xubVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        jb4 jb4Var = xubVar2.n0;
                        if (jb4Var instanceof d6c) {
                            cn.x1(((d6c) jb4Var).getFocusedView());
                        }
                        if (xubVar2.a2) {
                            xubVar2.m0(false);
                        }
                        xubVar2.v0(xubVar2.n0);
                        xubVar2.x0(null, true);
                        return;
                    default:
                        xubVar2.x0(null, true);
                        return;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        hd8Var.addView(textView3, mgf.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.W0 = textView4;
        textView4.setBackground(l8c.d0(822083583, 7, -1));
        textView4.setText(xo6.M0(2131751277, null));
        textView4.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(cn.o());
        textView4.setTextSize(1, 16.0f);
        textView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                xub xubVar2 = xubVar;
                switch (b) {
                    case 0:
                        if (xubVar2.h1) {
                            xubVar2.C0(false);
                            return;
                        } else if (xubVar2.a2) {
                            xubVar2.m0(true);
                            return;
                        } else if (xubVar2.o0) {
                            xubVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = xubVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        sd8 sd8Var2 = xubVar2.s0;
                        if (sd8Var2 != null && (sd8Var2.getCurrentBrush() instanceof u31)) {
                            sd8Var2.b();
                            xubVar2.O0.setSelectedIndex(1);
                            xubVar2.s((v31) v31.a.get(0));
                            return;
                        }
                        xubVar2.h0.c();
                        return;
                    case 2:
                        sd8 sd8Var3 = xubVar2.s0;
                        huc hucVar2 = xubVar2.h0;
                        if (hucVar2.a()) {
                            if (sd8Var3 != null && (sd8Var3.getCurrentBrush() instanceof u31)) {
                                sd8Var3.b();
                                xubVar2.O0.setSelectedIndex(1);
                                xubVar2.s((v31) v31.a.get(0));
                            }
                            if (sd8Var3 != null) {
                                sd8Var3.a();
                            }
                            hucVar2.c.clear();
                            hucVar2.b.clear();
                            cn.g3(new bpc(hucVar2, (byte) 5));
                            xubVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        jb4 jb4Var = xubVar2.n0;
                        if (jb4Var instanceof d6c) {
                            cn.x1(((d6c) jb4Var).getFocusedView());
                        }
                        if (xubVar2.a2) {
                            xubVar2.m0(false);
                        }
                        xubVar2.v0(xubVar2.n0);
                        xubVar2.x0(null, true);
                        return;
                    default:
                        xubVar2.x0(null, true);
                        return;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        hd8Var.addView(textView4, mgf.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        gd8 gd8Var = new gd8(xubVar, context, e);
        this.x0 = gd8Var;
        gd8Var.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), 0);
        gd8Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(gd8Var, mgf.e(-1, 104, 80));
        hc8 hc8Var = new hc8(context, (bsbVar == null || bsbVar.v() || bsbVar.u || to0Var == null) ? false : true);
        this.O0 = hc8Var;
        hc8Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        hc8Var.setDelegate(this);
        hc8Var.setSelectedIndex(1);
        gd8Var.addView(hc8Var, mgf.c(48.0f, -1));
        ec8 ec8Var = new ec8(context);
        this.P0 = ec8Var;
        ec8Var.setPadding(cn.M(16.0f), 0, cn.M(8.0f), 0);
        ec8Var.setVisibility(8);
        ec8Var.setDelegate(this);
        post(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i5 = i;
                xub xubVar2 = xubVar;
                switch (b) {
                    case 0:
                        s0c s0cVar2 = xubVar2.g1;
                        xubVar2.z0(s0cVar2);
                        vn8.e(i5).j(s0cVar2.c);
                        return;
                    default:
                        xubVar2.P0.setTypeface(vn8.e(i5).j);
                        return;
                }
            }
        });
        ec8Var.setAlignment(vn8.e(i).g);
        gd8Var.addView(ec8Var, mgf.c(48.0f, -1));
        hd8 hd8Var2 = new hd8(xubVar, context);
        this.y0 = hd8Var2;
        addView(hd8Var2, mgf.c(-1.0f, -1));
        pc8 pc8Var = new pc8(context);
        this.Q0 = pc8Var;
        pc8Var.setVisibility(8);
        pc8Var.setOnItemClickListener(new ep4(xubVar, (byte) 17));
        ec8Var.setTypefaceListView(pc8Var);
        hd8Var2.addView(pc8Var, mgf.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(l8c.u0(l8c.A8, fx5Var));
        id8 id8Var = new id8(xubVar, context);
        this.c1 = id8Var;
        id8Var.setVisibility(8);
        id8Var.setColorPalette(vn8.e(i));
        id8Var.setColorListener(new gy(xubVar, (byte) 11));
        gd8Var.addView(id8Var, mgf.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        ub8 ub8Var = new ub8(context);
        this.e0 = ub8Var;
        ub8Var.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        ub8Var.setBackground(l8c.d0(1090519039, 1, -1));
        gd8Var.addView(ub8Var, mgf.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        ub8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                xub xubVar2 = xubVar;
                switch (b) {
                    case 0:
                        if (xubVar2.h1) {
                            xubVar2.C0(false);
                            return;
                        } else if (xubVar2.a2) {
                            xubVar2.m0(true);
                            return;
                        } else if (xubVar2.o0) {
                            xubVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = xubVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        sd8 sd8Var2 = xubVar2.s0;
                        if (sd8Var2 != null && (sd8Var2.getCurrentBrush() instanceof u31)) {
                            sd8Var2.b();
                            xubVar2.O0.setSelectedIndex(1);
                            xubVar2.s((v31) v31.a.get(0));
                            return;
                        }
                        xubVar2.h0.c();
                        return;
                    case 2:
                        sd8 sd8Var3 = xubVar2.s0;
                        huc hucVar2 = xubVar2.h0;
                        if (hucVar2.a()) {
                            if (sd8Var3 != null && (sd8Var3.getCurrentBrush() instanceof u31)) {
                                sd8Var3.b();
                                xubVar2.O0.setSelectedIndex(1);
                                xubVar2.s((v31) v31.a.get(0));
                            }
                            if (sd8Var3 != null) {
                                sd8Var3.a();
                            }
                            hucVar2.c.clear();
                            hucVar2.b.clear();
                            cn.g3(new bpc(hucVar2, (byte) 5));
                            xubVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        jb4 jb4Var = xubVar2.n0;
                        if (jb4Var instanceof d6c) {
                            cn.x1(((d6c) jb4Var).getFocusedView());
                        }
                        if (xubVar2.a2) {
                            xubVar2.m0(false);
                        }
                        xubVar2.v0(xubVar2.n0);
                        xubVar2.x0(null, true);
                        return;
                    default:
                        xubVar2.x0(null, true);
                        return;
                }
            }
        });
        zb8 zb8Var = new zb8(context);
        this.f0 = zb8Var;
        zb8Var.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        zb8Var.setBackground(l8c.d0(1090519039, 1, -1));
        zb8Var.setOnClickListener(new r75(xubVar, context, e, (byte) 12));
        gd8Var.addView(zb8Var, mgf.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        ae8 ae8Var = new ae8(context);
        this.H0 = ae8Var;
        ae8Var.setColorSwatch(s0cVar);
        ae8Var.setRenderView(sd8Var);
        ae8Var.setValueOverride(up4Var);
        s0cVar.c = up4Var.get();
        ae8Var.setOnUpdate(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i5 = i;
                xub xubVar2 = xubVar;
                switch (b) {
                    case 0:
                        s0c s0cVar2 = xubVar2.g1;
                        xubVar2.z0(s0cVar2);
                        vn8.e(i5).j(s0cVar2.c);
                        return;
                    default:
                        xubVar2.P0.setTypeface(vn8.e(i5).j);
                        return;
                }
            }
        });
        addView(ae8Var, mgf.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.z0 = frameLayout;
        addView(frameLayout, mgf.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(cn.M(2.0f));
        y0(s0cVar, null, false);
        s((v31) v31.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = cn.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), cn.M(100.0f), (int) (point.y * 0.65d))));
        }
        this.u1 = new jd8(xubVar, rvbVar, new je5(xubVar, rvbVar, (byte) 21));
        d44.B1 = 1;
    }

    public static void A0(d6c d6cVar, int i) {
        int i2;
        d6cVar.setAlign(i);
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
        d6cVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = xo6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        d6cVar.getEditText().setTextAlignment(i3);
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

    private c6b getPaintingSize() {
        c6b c6bVar = this.l0;
        if (c6bVar != null) {
            return c6bVar;
        }
        c6b c6bVar2 = new c6b(1080.0f, 1920.0f);
        this.l0 = c6bVar2;
        return c6bVar2;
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
            td8 td8Var = this.v0;
            if (i < td8Var.getChildCount()) {
                View childAt = td8Var.getChildAt(i);
                if (childAt instanceof mnb) {
                    ImageReceiver imageReceiver = ((mnb) childAt).C0;
                    vj9 x = imageReceiver.x();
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
        s0c s0cVar = this.g1;
        int i2 = s0cVar.a;
        s0cVar.a = i;
        y0(s0cVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new ep(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.p0 = i;
        jb4 jb4Var = this.n0;
        if (jb4Var instanceof d6c) {
            ((d6c) jb4Var).setType(i);
        }
        vn8 e = vn8.e(this.l1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.P0.e(i, true);
    }

    public void setTextWeightRange(jb4 jb4Var) {
        boolean z = jb4Var instanceof pf1;
        ae8 ae8Var = this.H0;
        if (z) {
            ae8Var.b(0.3f, 1.1f);
        } else {
            ae8Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.A0 = h7Var;
        h7Var.setClipToPadding(false);
        this.A0.setOrientation(0);
        this.x0.addView(this.A0, mgf.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.L0 = textView;
        textView.setText(xo6.M0(2131746839, null).toUpperCase());
        TextView textView2 = this.L0;
        int i = l8c.c6;
        fx5 fx5Var = this.m1;
        n9c.R(textView2, l8c.d0(l8c.u0(i, fx5Var), 7, -1), null, n9c.M(i), fx5Var);
        this.L0.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        this.L0.setTextColor(-1);
        this.L0.setTextSize(1, 14.0f);
        this.L0.setGravity(1);
        this.L0.setTypeface(cn.o());
        this.L0.setSingleLine();
        this.L0.setOnClickListener(new View.OnClickListener(this) {
            public final xd8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xd8 xd8Var = this.b;
                switch (b) {
                    case 0:
                        xd8Var.t0();
                        return;
                    case 1:
                        xd8Var.L0(2);
                        if (!(xd8Var.n0 instanceof d6c)) {
                            xd8Var.V1 = true;
                            xd8Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (xd8Var.o0) {
                            xd8Var.x0(null, true);
                            return;
                        } else {
                            xd8Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.A0.addView(this.L0, mgf.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.M0 = textView3;
        textView3.setText(xo6.M0(2131746838, null).toUpperCase());
        n9c.R(this.M0, l8c.d0(l8c.u0(i, fx5Var), 7, -1), null, n9c.M(i), fx5Var);
        this.M0.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        this.M0.setOnClickListener(new View.OnClickListener(this) {
            public final xd8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xd8 xd8Var = this.b;
                switch (b) {
                    case 0:
                        xd8Var.t0();
                        return;
                    case 1:
                        xd8Var.L0(2);
                        if (!(xd8Var.n0 instanceof d6c)) {
                            xd8Var.V1 = true;
                            xd8Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (xd8Var.o0) {
                            xd8Var.x0(null, true);
                            return;
                        } else {
                            xd8Var.L0(0);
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
        this.A0.addView(this.M0, mgf.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.N0 = textView4;
        textView4.setText(xo6.M0(2131746837, null).toUpperCase());
        n9c.R(this.N0, l8c.d0(l8c.u0(i, fx5Var), 7, -1), null, n9c.M(i), fx5Var);
        this.N0.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        this.N0.setTextColor(-1);
        this.N0.setTextSize(1, 14.0f);
        this.N0.setGravity(1);
        this.N0.setTypeface(cn.o());
        this.N0.setAlpha(0.6f);
        this.N0.setSingleLine();
        this.N0.setOnClickListener(new View.OnClickListener(this) {
            public final xd8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xd8 xd8Var = this.b;
                switch (b) {
                    case 0:
                        xd8Var.t0();
                        return;
                    case 1:
                        xd8Var.L0(2);
                        if (!(xd8Var.n0 instanceof d6c)) {
                            xd8Var.V1 = true;
                            xd8Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (xd8Var.o0) {
                            xd8Var.x0(null, true);
                            return;
                        } else {
                            xd8Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.A0.addView(this.N0, mgf.p(0, -2, 1.0f, 16));
    }

    @Override
    public final void A(jb4 jb4Var) {
        I0(false);
        G0(jb4Var);
    }

    public final void B0() {
        int i;
        l0d l0dVar;
        float f;
        jb4 jb4Var;
        jb4 jb4Var2;
        r24[] r24VarArr;
        jb4 jb4Var3;
        ArrayList arrayList = this.w1;
        if (arrayList != null) {
            bsb bsbVar = this.v1;
            this.v1 = null;
            this.w1 = null;
            int size = arrayList.size();
            boolean z = false;
            pf1 pf1Var = null;
            int i2 = 0;
            while (true) {
                ?? r15 = this.v0;
                if (i2 < size) {
                    l0d l0dVar2 = (l0d) arrayList.get(i2);
                    byte b = l0dVar2.a;
                    if (b == 11) {
                        if (pf1Var != null) {
                            pf1Var.u(l0dVar2.V, l0dVar2.W, l0dVar2.j, l0dVar2.X);
                            i = i2;
                            i2 = i + 1;
                            z = false;
                        } else {
                            pf1 Y = Y();
                            Y.setType(l0dVar2.b);
                            Y.setTypeface(l0dVar2.n);
                            Y.setBaseFontSize(l0dVar2.m);
                            A0(Y, l0dVar2.p);
                            s0c swatch = Y.getSwatch();
                            swatch.a = l0dVar2.l;
                            Y.setSwatch(swatch);
                            Y.u(l0dVar2.V, l0dVar2.W, l0dVar2.j, l0dVar2.X);
                            f = 1.0f;
                            i = i2;
                            pf1Var = Y;
                            jb4Var3 = Y;
                            l0dVar = l0dVar2;
                            jb4Var = jb4Var3;
                        }
                    } else if (b == 0) {
                        qd8 e0 = e0(l0dVar2.C, l0dVar2.B);
                        if ((l0dVar2.b & 2) != 0) {
                            e0.r(z);
                        }
                        ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                        layoutParams.width = l0dVar2.q;
                        layoutParams.height = l0dVar2.r;
                        f = 1.0f;
                        i = i2;
                        jb4Var3 = e0;
                        l0dVar = l0dVar2;
                        jb4Var = jb4Var3;
                    } else {
                        if (b == 1) {
                            d6c f0 = f0(z);
                            f0.setType(l0dVar2.b);
                            f0.setTypeface(l0dVar2.n);
                            f0.setBaseFontSize(l0dVar2.m);
                            SpannableString spannableString = new SpannableString(l0dVar2.j);
                            ArrayList arrayList2 = l0dVar2.k;
                            int size2 = arrayList2.size();
                            ArrayList arrayList3 = arrayList2;
                            for (int i3 = z; i3 < size2; i3++) {
                                k0d k0dVar = (k0d) arrayList3.get(i3);
                                ArrayList arrayList4 = arrayList3;
                                co coVar = new co(k0dVar.document_id, 1.0f, f0.getFontMetricsInt());
                                int i4 = k0dVar.offset;
                                spannableString.setSpan(coVar, i4, k0dVar.length + i4, 33);
                                i2 = i2;
                                arrayList3 = arrayList4;
                            }
                            i = i2;
                            CharSequence m = u24.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (r24VarArr = (r24[]) ((Spanned) m).getSpans(0, m.length(), r24.class)) != null) {
                                for (r24 r24Var : r24VarArr) {
                                    r24Var.b = 0.85f;
                                }
                            }
                            f0.setText(m);
                            A0(f0, l0dVar2.p);
                            s0c swatch2 = f0.getSwatch();
                            swatch2.a = l0dVar2.l;
                            f0.setSwatch(swatch2);
                            jb4Var2 = f0;
                        } else {
                            i = i2;
                            if (b == 2) {
                                sq8 b0 = b0(l0dVar2.j, false);
                                b0.M0 = l0dVar2.u;
                                b0.G0 = false;
                                if ((l0dVar2.b & 2) != 0) {
                                    b0.r(false);
                                }
                                if ((l0dVar2.b & 16) != 0) {
                                    b0.t(false);
                                }
                                ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                                layoutParams2.width = l0dVar2.q;
                                layoutParams2.height = l0dVar2.r;
                                jb4Var2 = b0;
                            } else if (b == 6) {
                                ArrayList arrayList5 = bsbVar.v;
                                boolean z2 = bsbVar.K;
                                this.V1 = true;
                                f = 1.0f;
                                l0dVar = l0dVar2;
                                jb4 pd8Var = new pd8(this, getContext(), V(), arrayList5, this.K1, z2, this.L1);
                                pd8Var.setDelegate(this);
                                r15.addView(pd8Var);
                                W();
                                if (l0dVar.q > 0 && l0dVar.r > 0) {
                                    ViewGroup.LayoutParams layoutParams3 = pd8Var.getLayoutParams();
                                    layoutParams3.width = l0dVar.q;
                                    layoutParams3.height = l0dVar.r;
                                }
                                jb4Var = pd8Var;
                            } else {
                                l0dVar = l0dVar2;
                                f = 1.0f;
                                if (b == 3) {
                                    dr6 a0 = a0(l0dVar.O, l0dVar.N);
                                    int i5 = l0dVar.l;
                                    if (i5 != 0) {
                                        a0.setColor(i5);
                                    }
                                    a0.setType(l0dVar.b);
                                    jb4Var = a0;
                                } else {
                                    if (b == 8) {
                                        tkd tkdVar = l0dVar.P;
                                        if (tkdVar != null) {
                                            wkd g0 = g0(tkdVar);
                                            int i6 = l0dVar.l;
                                            if (i6 != 0) {
                                                g0.setColor(i6);
                                            }
                                            g0.setType(l0dVar.b);
                                            jb4Var = g0;
                                        }
                                    } else if (b == 7) {
                                        yj6 Z = Z(l0dVar.a0);
                                        nj6 nj6Var = Z.v0;
                                        int i7 = l0dVar.l;
                                        if (i7 != 0) {
                                            Z.setColor(i7);
                                        }
                                        boolean e = nj6Var.e();
                                        int i8 = nj6Var.h;
                                        int i9 = nj6Var.f;
                                        if (e) {
                                            nj6Var.setPreviewType(l0dVar.b);
                                        }
                                        byte b2 = l0dVar.b;
                                        if (b2 == -1) {
                                            Z.setType(3);
                                            nj6Var.d();
                                            l0dVar.q = ((int) Math.ceil(nj6Var.e0)) + i9 + i9;
                                            l0dVar.r = ((int) Math.ceil(nj6Var.f0)) + i8 + i8;
                                            PointF position = Z.getPosition();
                                            position.y = (this.y1 * 0.3f) + position.y;
                                            Z.setPosition(position);
                                        } else {
                                            Z.setType(b2);
                                            jb4Var = Z;
                                        }
                                    } else if (b == 4) {
                                        nl9 c0 = c0(false);
                                        c0.s(pm9.d(l0dVar.N.reaction), false);
                                        if (l0dVar.N.flipped) {
                                            c0.r(false);
                                        }
                                        jb4Var = c0;
                                        if (l0dVar.N.dark) {
                                            c0.q(false);
                                            jb4Var = c0;
                                        }
                                    } else if (b == 5 && bsbVar.o0 != null) {
                                        r7a d0 = d0(bsbVar.p0, false);
                                        svb svbVar = ((xub) this).k2;
                                        ivb ivbVar = svbVar.b1;
                                        if (ivbVar != null) {
                                            ivbVar.x = d0;
                                            m2d m2dVar = ivbVar.y;
                                            if (m2dVar != null) {
                                                m2dVar.z0(d0.z0);
                                            }
                                        }
                                        jvb jvbVar = svbVar.g1;
                                        if (jvbVar != null) {
                                            jvbVar.setHasRoundVideo(true);
                                        }
                                        jb4Var = d0;
                                        if ((l0dVar.b & 2) != 0) {
                                            boolean z3 = !d0.w0;
                                            d0.w0 = z3;
                                            d0.x0.g(z3, true);
                                            d0.invalidate();
                                            jb4Var = d0;
                                        }
                                    }
                                    i2 = i + 1;
                                    z = false;
                                }
                            }
                        }
                        l0dVar = l0dVar2;
                        f = 1.0f;
                        jb4Var = jb4Var2;
                    }
                    jb4Var.setX((l0dVar.c * this.x1) - (((f - l0dVar.v) * l0dVar.q) / 2.0f));
                    jb4Var.setY((l0dVar.d * this.y1) - (((f - l0dVar.v) * l0dVar.r) / 2.0f));
                    jb4Var.setPosition(new PointF((l0dVar.q / 2.0f) + jb4Var.getX(), (l0dVar.r / 2.0f) + jb4Var.getY()));
                    jb4Var.setScale(l0dVar.v);
                    jb4Var.setRotation((float) (((-l0dVar.e) / 3.141592653589793d) * 180.0d));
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
            g9b g9bVar = this.i1;
            if (g9bVar != null) {
                g9bVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            g9b g9bVar2 = new g9b(new tt4(f));
            this.i1 = g9bVar2;
            h9b h9bVar = new h9b();
            if (!z) {
                f2 = 0.0f;
            }
            h9bVar.i = f2;
            h9bVar.b(1250.0f);
            h9bVar.a(1.0f);
            g9bVar2.m = h9bVar;
            if (!this.u1.c() && this.d2 <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.x0.getTranslationY();
            final float alpha = this.f0.getAlpha();
            final ViewGroup barView = getBarView();
            this.i1.b(new mz3() {
                @Override
                public final void a(g9b g9bVar3, float f3, float f4) {
                    float f5;
                    int i;
                    xd8 xd8Var = xd8.this;
                    gd8 gd8Var = xd8Var.x0;
                    float f6 = f3 / 1000.0f;
                    xd8Var.j1 = f6;
                    float f7 = 1.0f;
                    float f8 = ((1.0f - f6) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f8);
                    viewGroup.setScaleY(f8);
                    viewGroup.setTranslationY((Math.min(xd8Var.j1, 0.25f) * cn.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(xd8Var.j1, 0.25f) / 0.25f));
                    id8 id8Var = xd8Var.c1;
                    float f9 = xd8Var.j1;
                    boolean z3 = z;
                    id8Var.J1(z3, f9);
                    zb8 zb8Var = xd8Var.f0;
                    zb8Var.setProgress(xd8Var.j1);
                    ub8 ub8Var = xd8Var.e0;
                    ub8Var.setProgress(xd8Var.j1);
                    xd8Var.A0.setTranslationY(cn.M(32.0f) * xd8Var.j1);
                    AnimatorSet animatorSet = xd8Var.t1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f10 = xd8Var.j1;
                        if (z3) {
                            f5 = 1.0f;
                        } else {
                            f10 = 1.0f - f10;
                            f5 = 0.0f;
                        }
                        float f11 = alpha;
                        zb8Var.setAlpha(cn.V1(f11, f5, f10));
                        if (!z3) {
                            f7 = 0.0f;
                        }
                        ub8Var.setAlpha(cn.V1(f11, f7, f10));
                        float M = cn.M(39.0f) * f10;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        gd8Var.setTranslationY(translationY - (M * i));
                    }
                    gd8Var.invalidate();
                    if (viewGroup == xd8Var.P0) {
                        xd8Var.y0.invalidate();
                    }
                }
            });
            this.i1.a(new tc8(this, z, (byte) 0));
            this.i1.h();
            if (z) {
                id8 id8Var = this.c1;
                id8Var.setVisibility(0);
                id8Var.setSelectedColorIndex(vn8.e(this.l1).d());
            }
        }
    }

    @Override
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        boolean z;
        ec8 ec8Var = this.P0;
        jd8 jd8Var = this.u1;
        if (i == 1) {
            p94 p94Var = this.Z1;
            if (p94Var != null && p94Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p94 p94Var2 = this.Z1;
            rvb rvbVar = this.s1;
            if (p94Var2 != null && p94Var2.g1 != hwc.w0) {
                rvbVar.removeView(p94Var2);
                p94Var2 = null;
                this.Z1 = null;
            }
            if (p94Var2 == null) {
                p94 p94Var3 = new p94(null, true, false, false, getContext(), false, null, null, true, this.m1, false, false);
                this.Z1 = p94Var3;
                p94Var3.z2 = false;
                p94Var3.Y0 = true;
                p94Var3.setVisibility(8);
                if (cn.S1()) {
                    this.Z1.setForseMultiwindowLayout(true);
                }
                this.Z1.setDelegate(new rd8(this));
                rvbVar.addView(this.Z1);
            }
            this.Z1.setVisibility(0);
            this.a2 = true;
            p94 p94Var4 = this.Z1;
            if (this.f2 <= 0) {
                if (cn.S1()) {
                    this.f2 = cn.M(150.0f);
                } else {
                    this.f2 = pq7.e1().getInt("kbd_height", cn.M(200.0f));
                }
            }
            int i2 = this.g2;
            if (i2 <= 0) {
                if (cn.S1()) {
                    i2 = cn.M(150.0f);
                    this.g2 = i2;
                } else {
                    i2 = pq7.e1().getInt("kbd_height_land3", cn.M(200.0f));
                    this.g2 = i2;
                }
            }
            Point point = cn.q;
            if (point.x <= point.y) {
                i2 = this.f2;
            }
            int paddingUnderContainer = rvbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p94Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            p94Var4.setLayoutParams(layoutParams);
            if (!cn.E && !cn.S1()) {
                jb4 jb4Var = this.n0;
                if (jb4Var instanceof d6c) {
                    cn.x1(((d6c) jb4Var).getEditText());
                }
            }
            this.d2 = paddingUnderContainer;
            jd8Var.a();
            requestLayout();
            o22 emojiButton = ec8Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(m22.d, true);
            }
            if (!z) {
                if (this.b2) {
                    this.e2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d2, 0.0f);
                    ofFloat.addUpdateListener(new qc8(this, (byte) 1));
                    ofFloat.addListener(new md8(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                }
            }
        } else {
            o22 emojiButton2 = ec8Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(m22.e, true);
            }
            p94 p94Var5 = this.Z1;
            if (p94Var5 != null) {
                this.a2 = false;
                if (cn.D || cn.E) {
                    p94Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.d2 = 0;
                jd8Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(yj6 yj6Var) {
        qsb qsbVar = new qsb(getContext(), this.m1, this.M1, new je5(this, yj6Var, (byte) 23));
        if (yj6Var != null) {
            mj6 mj6Var = yj6Var.z0;
            qsbVar.W1 = true;
            v04 v04Var = qsbVar.T1;
            v04 v04Var2 = qsbVar.S1;
            if (mj6Var != null) {
                qsbVar.a2 = mj6Var.d;
                qsbVar.b2 = false;
                v04Var2.setText(mj6Var.c);
                v04Var.setText(mj6Var.b);
                qsbVar.g2 = !TextUtils.isEmpty(mj6Var.b);
                qsbVar.h2 = mj6Var.f;
                qsbVar.i2 = mj6Var.e;
            } else {
                v04Var2.setText("");
                v04Var.setText("");
                qsbVar.h2 = true;
                qsbVar.i2 = false;
            }
            String M0 = xo6.M0(2131744088, null);
            f81 f81Var = qsbVar.V1;
            f81Var.i(M0, false, true);
            re4 re4Var = qsbVar.R1;
            if (re4Var != null) {
                re4Var.O(false);
            }
            f81Var.setEnabled(qsbVar.W0(v04Var2.getText().toString()));
            qsbVar.W1 = false;
        }
        qsbVar.setOnDismissListener(new fd8(this, (byte) 1));
        qsbVar.show();
        s0(true);
    }

    public final void F0(dr6 dr6Var, dyc dycVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        a52 a52Var = new a52(getContext(), new od8(this, dycVar), false, true, false, this.m1);
        a52Var.g3 = new q6g((byte) 23);
        u32 u32Var = a52Var.E2;
        if (dr6Var != null && (messageMedia = dr6Var.z0) != null && (geoPoint = messageMedia.geo) != null) {
            a52Var.C4 = new double[]{geoPoint.lat, geoPoint._long};
            a52Var.S0 = true;
            u32Var.setVisibility(8);
        } else if (this.A1) {
            a52Var.A4 = this.C1;
            a52Var.B4 = this.B1;
            a52Var.S0 = true;
            u32Var.setVisibility(8);
        } else {
            a52Var.S0 = true;
            u32Var.setVisibility(8);
        }
        a52Var.setOnDismissListener(new fd8(this, (byte) 0));
        a52Var.u0();
        a52Var.show();
    }

    public final void G0(jb4 jb4Var) {
        if (jb4Var instanceof ph7) {
            o8 o8Var = this.n1;
            if (o8Var != null && o8Var.isShowing()) {
                this.n1.d(true);
                return;
            }
            return;
        }
        int[] iArr = this.Y1;
        jb4Var.getLocationInWindow(iArr);
        float scaleX = jb4Var.getScaleX() * jb4Var.getWidth();
        td8 td8Var = this.v0;
        float scaleX2 = td8Var.getScaleX() * scaleX;
        float scaleY = jb4Var.getScaleY();
        float scaleY2 = td8Var.getScaleY() * scaleY * jb4Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY2 / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new yc8(this, jb4Var, (byte) 1), this, 51, i, i2 - cn.M(32.0f), true);
    }

    public final void H0(Runnable runnable, xd8 xd8Var, int i, int i2, int i3, boolean z) {
        o8 o8Var = this.n1;
        if (o8Var != null && o8Var.isShowing()) {
            this.n1.d(true);
            return;
        }
        if (this.o1 == null) {
            this.p1 = new Rect();
            wd8 wd8Var = new wd8(this, getContext());
            this.o1 = wd8Var;
            wd8Var.setAnimationEnabled(true);
            this.o1.setOnTouchListener(new c7(this, (byte) 11));
            this.o1.setDispatchKeyEventListener(new bd8(this));
            this.o1.setShownFromBottom(true);
        }
        wd8 wd8Var2 = this.o1;
        wd8Var2.d0 = z;
        wd8Var2.d();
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
        this.n1.showAtLocation(xd8Var, i, measuredWidth, measuredHeight);
        o8.i(this.o1);
        Drawable mutate = getContext().getResources().getDrawable(2131232597).mutate();
        wd8 wd8Var3 = this.o1;
        if (z) {
            wd8Var3.setBackgroundDrawable(new wo0(new xo0(this.K1, wd8Var3, 5, false), measuredWidth, measuredHeight, mutate, cn.O(8.3f)));
            return;
        }
        wd8Var3.setBackgroundDrawable(mutate);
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
                    ofFloat.addUpdateListener(new qc8(this, (byte) 2));
                    ofFloat.addListener(new yp4((byte) 16, this, z));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(m93.g);
                    ofFloat.start();
                    return;
                }
                this.G1 = null;
                if (this.F1.getReactionsWindow() != null) {
                    this.F1.getReactionsWindow().e();
                }
                this.F1.animate().alpha(0.0f).setDuration(150L).setListener(new md8(this, (byte) 0)).start();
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
            g9b g9bVar = this.b1;
            if (g9bVar != null) {
                g9bVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            g9b g9bVar2 = new g9b(new tt4(f));
            this.b1 = g9bVar2;
            h9b h9bVar = new h9b();
            if (!z) {
                f2 = 0.0f;
            }
            h9bVar.i = f2;
            h9bVar.b(1250.0f);
            h9bVar.a(1.0f);
            g9bVar2.m = h9bVar;
            if (z) {
                pc8 pc8Var = this.Q0;
                pc8Var.setAlpha(0.0f);
                pc8Var.setVisibility(0);
            }
            this.b1.b(new a40(this, (byte) 8));
            this.b1.a(new tc8(this, z, (byte) 1));
            this.b1.h();
        }
    }

    public final PointF K0(jb4 jb4Var) {
        float f;
        float f2;
        float f3 = 200.0f;
        s17 s17Var = this.j0;
        if (s17Var != null) {
            f3 = 200.0f / s17Var.c;
        }
        float f4 = 0.2f;
        if (jb4Var != null) {
            PointF position = jb4Var.getPosition();
            float min = Math.min(jb4Var.getHeight(), jb4Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = 100.0f;
        if (s17Var != null) {
            f5 = 100.0f / s17Var.c;
        }
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                td8 td8Var = this.v0;
                if (i2 >= td8Var.getChildCount()) {
                    break;
                }
                View childAt = td8Var.getChildAt(i2);
                if ((childAt instanceof jb4) && !(childAt instanceof ph7)) {
                    PointF position2 = ((jb4) childAt).getPosition();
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
            vn8 e = vn8.e(i3);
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
            int c = vn8.e(i3).c();
            s0c s0cVar = this.g1;
            s0cVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.P1 = z2;
            y0(s0cVar, null, false);
            this.P1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.F0 = duration;
            duration.setInterpolator(m93.f);
            this.F0.addUpdateListener(new im(this, viewGroup, viewGroup2, (byte) 3));
            this.F0.addListener(new et1(this, viewGroup, viewGroup2, i, (byte) 4));
            this.F0.start();
        }
    }

    public final void M0() {
        boolean z;
        jd8 jd8Var = this.u1;
        ec8 ec8Var = this.P0;
        if (ec8Var != null) {
            if (jd8Var.c()) {
                ec8Var.a(2131231522);
            } else if (this.a2) {
                ec8Var.a(2131231514);
            } else {
                ec8Var.a(2131232057);
            }
        }
        if (!jd8Var.c() && !this.a2) {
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
        jb4 jb4Var;
        ObjectAnimator objectAnimator = this.O1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.s0.getParent();
        if (view == null) {
            return;
        }
        jd8 jd8Var = this.u1;
        if (((jd8Var.c() && !jd8Var.d) || this.d2 > 0) && (jb4Var = this.n0) != null) {
            f = view.getScaleY() * (-(jb4Var.getPosition().y - (view.getMeasuredHeight() * 0.3f)));
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, f);
        this.O1 = ofFloat;
        ofFloat.setDuration(350L);
        this.O1.setInterpolator(m93.h);
        this.O1.start();
    }

    public final void O0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd8.O0():void");
    }

    @Override
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > cn.M(50.0f) && this.b2 && !cn.E && !cn.S1()) {
            if (z) {
                this.g2 = i;
                pq7.e1().edit().putInt("kbd_height_land3", this.g2).commit();
            } else {
                this.f2 = i;
                pq7.e1().edit().putInt("kbd_height", this.f2).commit();
            }
        }
        boolean z4 = this.a2;
        jd8 jd8Var = this.u1;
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
                jd8Var.a();
                requestLayout();
            }
        }
        if (this.h2 == i && this.i2 == z) {
            return;
        }
        this.h2 = i;
        this.i2 = z;
        boolean z5 = this.b2;
        jb4 jb4Var = this.n0;
        if (jb4Var instanceof d6c) {
            if (((d6c) jb4Var).getEditText().isFocused() && jd8Var.c()) {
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
            jd8Var.a();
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new d28(this, view, (byte) 16)).start();
    }

    public final PointF V() {
        td8 td8Var = this.v0;
        int measuredWidth = td8Var.getMeasuredWidth();
        int measuredHeight = td8Var.getMeasuredHeight();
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
        td8 td8Var = this.v0;
        boolean z2 = true;
        if (!z && !this.E1) {
            int i = 0;
            loop0: while (true) {
                if (i < td8Var.getChildCount()) {
                    View childAt = td8Var.getChildAt(i);
                    boolean z3 = childAt instanceof d6c;
                    int i2 = this.l1;
                    if (z3) {
                        CharSequence text = ((d6c) childAt).getText();
                        if (text instanceof Spanned) {
                            for (co coVar : (co[]) ((Spanned) text).getSpans(0, text.length(), co.class)) {
                                TLRPC.Document document = coVar.document;
                                if (document == null) {
                                    document = rn.e(i2, coVar.getDocumentId());
                                }
                                if (document != null) {
                                    rn.g(i2).e(document);
                                }
                                ok4.I(i2);
                                if (bsb.u(document, ok4.M(document, null, true, true).getAbsolutePath())) {
                                    break loop0;
                                }
                            }
                            continue;
                        } else {
                            continue;
                        }
                        i++;
                    } else if (childAt instanceof mnb) {
                        TLRPC.Document sticker = ((mnb) childAt).getSticker();
                        ok4.I(i2);
                        if (bsb.u(sticker, ok4.M(sticker, null, true, true).getAbsolutePath())) {
                            break;
                        }
                        i++;
                    } else if (childAt instanceof r7a) {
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
        for (int i3 = 0; i3 < td8Var.getChildCount(); i3++) {
            View childAt2 = td8Var.getChildAt(i3);
            if (childAt2 instanceof jb4) {
                ((jb4) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        n9c.X(textView, l8c.y8, this.m1);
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

    public final pf1 Y() {
        c6b paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        pf1 pf1Var = new pf1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new s0c(1.0f, this.g1.c, -1));
        float f = paintingSize.a / 9.0f;
        zc8 zc8Var = new zc8(this, (byte) 2);
        pf1Var.B0 = (int) (0.5f * f);
        pf1Var.C0 = (int) (f * 2.0f);
        pf1Var.D0 = zc8Var;
        pf1Var.E0 = true;
        pf1Var.setStickyX(2);
        pf1Var.setDelegate(this);
        pf1Var.setMaxWidth(this.x1 - cn.M(32.0f));
        pf1Var.setTypeface(vn8.e(this.l1).j);
        pf1Var.setType(3);
        kf1 kf1Var = this.Q1;
        if (kf1Var != null) {
            kf1Var.b(pf1Var);
        } else {
            final ei3 ei3Var = this.S1;
            Objects.requireNonNull(ei3Var);
            pf1Var.setPositionProvider(new xc8(ei3Var, (byte) 1));
            pf1Var.setOnEditing(new kyc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            ei3Var.o(((Boolean) obj).booleanValue());
                            return;
                        default:
                            ei3Var.y0(((Long) obj).longValue());
                            return;
                    }
                }
            });
            pf1Var.setOnSeek(new kyc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            ei3Var.o(((Boolean) obj).booleanValue());
                            return;
                        default:
                            ei3Var.y0(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.v0.addView(pf1Var, mgf.c(-2.0f, -2));
        A0(pf1Var, 1);
        W();
        s17 s17Var = this.j0;
        if (s17Var != null) {
            pf1Var.j(1.0f / s17Var.c);
            pf1Var.f(-(s17Var.k + s17Var.d));
        }
        return pf1Var;
    }

    public final yj6 Z(mj6 mj6Var) {
        int measuredWidth;
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        td8 td8Var = this.v0;
        if (td8Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.x1;
        } else {
            measuredWidth = td8Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - cn.M(58.0f);
        yj6 yj6Var = new yj6(getContext(), K0, this.l1, mj6Var, f / 360.0f, M);
        if (K0.x == td8Var.getMeasuredWidth() / 2.0f) {
            yj6Var.setStickyX(2);
        }
        if (K0.y == td8Var.getMeasuredHeight() / 2.0f) {
            yj6Var.setStickyY(2);
        }
        s0c s0cVar = this.g1;
        if (s0cVar != null && (i = s0cVar.a) != -47814) {
            yj6Var.setColor(i);
        }
        yj6Var.setDelegate(this);
        yj6Var.setMaxWidth(M);
        td8Var.addView(yj6Var, mgf.c(-2.0f, -2));
        W();
        s17 s17Var = this.j0;
        if (s17Var != null) {
            yj6Var.j(1.0f / s17Var.c);
            yj6Var.f(-(s17Var.k + s17Var.d));
        }
        return yj6Var;
    }

    @Override
    public final void a() {
        C0(true);
    }

    public final dr6 a0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int measuredWidth;
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        td8 td8Var = this.v0;
        if (td8Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.x1;
        } else {
            measuredWidth = td8Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - cn.M(58.0f);
        dr6 dr6Var = new dr6(getContext(), K0, this.l1, messageMedia, mediaArea, f / 240.0f, M);
        if (K0.x == td8Var.getMeasuredWidth() / 2.0f) {
            dr6Var.setStickyX(2);
        }
        if (K0.y == td8Var.getMeasuredHeight() / 2.0f) {
            dr6Var.setStickyY(2);
        }
        s0c s0cVar = this.g1;
        if (s0cVar != null && (i = s0cVar.a) != -47814) {
            dr6Var.setColor(i);
        }
        dr6Var.setDelegate(this);
        dr6Var.setMaxWidth(M);
        td8Var.addView(dr6Var, mgf.c(-2.0f, -2));
        W();
        s17 s17Var = this.j0;
        if (s17Var != null) {
            dr6Var.j(1.0f / s17Var.c);
            dr6Var.f(-(s17Var.k + s17Var.d));
        }
        return dr6Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.A8));
        hashSet.add(Integer.valueOf(l8c.b5));
        hashSet.add(Integer.valueOf(l8c.d5));
        hashSet.add(Integer.valueOf(l8c.l5));
        hashSet.add(Integer.valueOf(l8c.tf));
        hashSet.add(Integer.valueOf(l8c.wf));
        hashSet.add(Integer.valueOf(l8c.zf));
        hashSet.add(Integer.valueOf(l8c.Df));
        hashSet.add(Integer.valueOf(l8c.yf));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.vi));
        hashSet.add(Integer.valueOf(l8c.oi));
        hashSet.add(Integer.valueOf(l8c.ni));
        hashSet.add(Integer.valueOf(l8c.pi));
        hashSet.add(Integer.valueOf(l8c.qi));
        hashSet.add(Integer.valueOf(l8c.vf));
        hashSet.add(Integer.valueOf(l8c.uf));
        hashSet.add(Integer.valueOf(l8c.U6));
    }

    @Override
    public final void b() {
        setTextType((this.p0 + 1) % 4);
    }

    public final sq8 b0(String str, boolean z) {
        float f;
        c6b c6bVar;
        this.V1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            tk4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        td8 td8Var = this.v0;
        if (i > 0) {
            float floor = (float) Math.floor(Math.max(this.x1, td8Var.getMeasuredWidth()) * 0.5d);
            c6bVar = new c6b(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.y1, td8Var.getMeasuredHeight()) * 0.5d);
            c6bVar = new c6b(f * floor2, floor2);
        }
        c6b c6bVar2 = c6bVar;
        Pair P0 = cn.P0(str);
        if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
            float f2 = c6bVar2.a;
            c6bVar2.a = c6bVar2.b;
            c6bVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) P0.first).intValue();
        ((Integer) P0.second).getClass();
        sq8 sq8Var = new sq8(context, V, c6bVar2, str, intValue);
        sq8Var.setDelegate(this);
        td8Var.addView(sq8Var);
        W();
        return sq8Var;
    }

    @Override
    public final void c(int i) {
        jb4 jb4Var = this.n0;
        if (jb4Var instanceof d6c) {
            A0((d6c) jb4Var, i);
            vn8 e = vn8.e(this.l1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final nl9 c0(boolean z) {
        String str;
        c6b c6bVar = new c6b(cn.M(106.0f), cn.M(106.0f));
        PointF V = V();
        td8 td8Var = this.v0;
        if (td8Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < td8Var.getChildCount(); i++) {
                    View childAt = td8Var.getChildAt(i);
                    if (phf.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < cn.M(6.0f)) {
                        break;
                    }
                }
                V.x = (td8Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (td8Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, td8Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, td8Var.getMeasuredHeight(), 0.0f);
            }
        }
        ?? jb4Var = new jb4(getContext(), V);
        jb4Var.w0 = new ztb(jb4Var);
        jb4Var.x0 = new ztb(jb4Var);
        jb4Var.y0 = new kl9(jb4Var);
        jb4Var.z0 = new kl9(jb4Var);
        io ioVar = new io((View) jb4Var);
        jb4Var.B0 = ioVar;
        io ioVar2 = new io((View) jb4Var);
        jb4Var.C0 = ioVar2;
        jb4Var.E0 = 1.0f;
        jb4Var.v0 = c6bVar;
        ioVar2.f(true, 1.0f);
        ioVar.f(true, 1.0f);
        ArrayList arrayList = x57.e0(hwc.w0).h;
        kl9 kl9Var = jb4Var.y0;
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
        pm9 b = pm9.b(str);
        jb4Var.A0 = b;
        kl9Var.e(b);
        jb4Var.k();
        jb4Var.setDelegate(this);
        td8Var.addView(jb4Var);
        W();
        if (z) {
            u0(jb4Var);
            w0(jb4Var);
        }
        return jb4Var;
    }

    public final r7a d0(String str, boolean z) {
        float f;
        this.V1 = true;
        this.X1 = true;
        h0();
        td8 td8Var = this.v0;
        int measuredWidth = td8Var.getMeasuredWidth();
        td8Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.x1;
        }
        float floor = (float) Math.floor(0.43f * f);
        c6b c6bVar = new c6b(floor, floor);
        r7a r7aVar = new r7a(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - cn.M(16.0f), (c6bVar.b / 2.0f) + cn.M(72.0f)), c6bVar, str);
        r7aVar.setDelegate(this);
        td8Var.addView(r7aVar);
        W();
        if (z) {
            u0(r7aVar);
            post(new cd8(this, r7aVar, (byte) 0));
        }
        this.X1 = false;
        return r7aVar;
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
        s17 s17Var;
        int i = 0;
        if ((view == this.s0 || view == this.t0 || view == this.v0 || view == this.u0) && (s17Var = this.j0) != null) {
            canvas.save();
            if (!this.r0) {
                i = cn.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = s17Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * s17Var.e)) / s17Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * s17Var.f)) / s17Var.c);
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

    public final qd8 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        s17 s17Var = this.j0;
        if (s17Var != null) {
            f = -(s17Var.k + s17Var.d);
            f2 = 0.75f / s17Var.c;
        } else {
            f = 0.0f;
        }
        yb6 yb6Var = new yb6(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        ?? mnbVar = new mnb(context, yb6Var.a, yb6Var.c, yb6Var.b, new c6b(floor, floor), document, obj);
        boolean N4 = fi7.N4(document);
        ImageReceiver imageReceiver = mnbVar.C0;
        if (N4) {
            imageReceiver.r1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.l0(12);
        mnbVar.setDelegate(this);
        this.v0.addView(mnbVar);
        W();
        return mnbVar;
    }

    public final d6c f0(boolean z) {
        c6b paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        d6c d6cVar = new d6c(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.g1, this.p0);
        float f = paintingSize.a / 9.0f;
        zc8 zc8Var = new zc8(this, (byte) 0);
        d6cVar.B0 = (int) (0.5f * f);
        d6cVar.C0 = (int) (f * 2.0f);
        d6cVar.D0 = zc8Var;
        float f2 = K0.x;
        td8 td8Var = this.v0;
        if (f2 == td8Var.getMeasuredWidth() / 2.0f) {
            d6cVar.setStickyX(2);
        }
        if (K0.y == td8Var.getMeasuredHeight() / 2.0f) {
            d6cVar.setStickyY(2);
        }
        d6cVar.setDelegate(this);
        d6cVar.setMaxWidth(this.x1 - cn.M(32.0f));
        int i = this.l1;
        d6cVar.setTypeface(vn8.e(i).j);
        d6cVar.setType(vn8.e(i).h);
        td8Var.addView(d6cVar, mgf.c(-2.0f, -2));
        W();
        s17 s17Var = this.j0;
        if (s17Var != null) {
            d6cVar.j(1.0f / s17Var.c);
            d6cVar.f(-(s17Var.k + s17Var.d));
        }
        if (z) {
            u0(d6cVar);
            d6cVar.q();
            x0(d6cVar, false);
            d6cVar.getFocusedView().requestFocus();
            cn.I3(d6cVar.getFocusedView());
            this.o0 = true;
            int i2 = vn8.e(i).g;
            ec8 ec8Var = this.P0;
            ec8Var.d(i2, true);
            ec8Var.setOutlineType(vn8.e(i).h);
        }
        return d6cVar;
    }

    public final wkd g0(tkd tkdVar) {
        int measuredWidth;
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        td8 td8Var = this.v0;
        if (td8Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.x1;
        } else {
            measuredWidth = td8Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - cn.M(58.0f);
        wkd wkdVar = new wkd(getContext(), K0, this.l1, tkdVar, f / 240.0f, M);
        if (K0.x == td8Var.getMeasuredWidth() / 2.0f) {
            wkdVar.setStickyX(2);
        }
        if (K0.y == td8Var.getMeasuredHeight() / 2.0f) {
            wkdVar.setStickyY(2);
        }
        s0c s0cVar = this.g1;
        if (s0cVar != null && (i = s0cVar.a) != -47814) {
            wkdVar.setColor(i);
        }
        wkdVar.setDelegate(this);
        wkdVar.setMaxWidth(M);
        td8Var.addView(wkdVar, mgf.c(-2.0f, -2));
        W();
        s17 s17Var = this.j0;
        if (s17Var != null) {
            wkdVar.j(1.0f / s17Var.c);
            wkdVar.f(-(s17Var.k + s17Var.d));
        }
        return wkdVar;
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
        s17 s17Var = this.j0;
        if (s17Var != null) {
            return s17Var.d + s17Var.k;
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
        td8 td8Var = this.v0;
        int childCount = td8Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = td8Var.getChildAt(i);
            if (childAt instanceof mnb) {
                TLRPC.Document sticker = ((mnb) childAt).getSticker();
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
            } else if (childAt instanceof d6c) {
                CharSequence text = ((d6c) childAt).getText();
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

    public fs9 getRenderView() {
        return this.s0;
    }

    public jb4 getSelectedEntity() {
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
            td8 td8Var = this.v0;
            if (i < td8Var.getChildCount()) {
                View childAt = td8Var.getChildAt(i);
                if (childAt instanceof r7a) {
                    if (this.n0 == childAt) {
                        x0(null, true);
                    }
                    childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(m93.h).withEndAction(new cd8(this, (r7a) childAt, (byte) 1)).start();
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean i(jb4 jb4Var) {
        return x0(jb4Var, true);
    }

    public abstract void i0();

    public final ph7 j0() {
        int i = 0;
        while (true) {
            td8 td8Var = this.v0;
            if (i < td8Var.getChildCount()) {
                View childAt = td8Var.getChildAt(i);
                if (childAt instanceof ph7) {
                    return (ph7) childAt;
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final android.graphics.Bitmap k0(java.util.ArrayList r38, boolean r39, boolean r40, boolean r41, boolean r42, defpackage.bsb r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd8.k0(java.util.ArrayList, boolean, boolean, boolean, boolean, bsb):android.graphics.Bitmap");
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
            p94 p94Var = this.Z1;
            if (p94Var != null && p94Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Z1.getMeasuredHeight());
                ofFloat.addUpdateListener(new qc8(this, (byte) 0));
                this.c2 = true;
                ofFloat.addListener(new md8(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
                return;
            }
            n0();
        }
    }

    public final void n0() {
        p94 p94Var;
        if (!this.a2 && (p94Var = this.Z1) != null && p94Var.getVisibility() != 8) {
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
        return !(this.n0 instanceof ph7);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        kf1 kf1Var = this.Q1;
        if (kf1Var != null) {
            kf1Var.f(null);
            lf1 lf1Var = kf1Var.c;
            if (lf1Var != null) {
                lf1Var.e();
                kf1Var.c = null;
            }
            kf1Var.a.o(false);
        }
        this.S1.o(false);
        bm9 bm9Var = this.F1;
        if (bm9Var != null) {
            cn.F2(bm9Var);
            this.F1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ff1 ff1Var;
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
        jb4 jb4Var = this.n0;
        if (jb4Var != null) {
            jb4Var.m();
        }
        measureChild(this.x0, i, i2);
        measureChild(this.H0, i, i2);
        measureChild(this.z0, i, i2);
        kf1 kf1Var = this.Q1;
        if (kf1Var != null && (ff1Var = kf1Var.e) != null) {
            ff1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.y0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.d2 - this.s1.getPaddingUnderContainer(), J()), 1073741824));
        hd8 hd8Var = this.w0;
        hd8Var.setPadding(hd8Var.getPaddingLeft(), cn.M(12.0f), hd8Var.getPaddingRight(), hd8Var.getPaddingBottom());
        measureChild(hd8Var, i, i2);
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

    public final void p0(vn8 vn8Var, Integer num) {
        vn8Var.h(num.intValue(), true);
        vn8Var.g();
        setNewColor(num.intValue());
        this.c1.setSelectedColorIndex(vn8Var.d());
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
    public final void s(v31 v31Var) {
        boolean z = v31Var instanceof p31;
        ae8 ae8Var = this.H0;
        if (!z && !(v31Var instanceof r31)) {
            ae8Var.b(0.05f, 1.0f);
        } else {
            ae8Var.b(0.4f, 1.75f);
        }
        ae8Var.setDrawCenter(!(v31Var instanceof u31));
        sd8 sd8Var = this.s0;
        if (sd8Var.getCurrentBrush() instanceof u31) {
            this.G0 = true;
        }
        sd8Var.setBrush(v31Var);
        s0c s0cVar = this.g1;
        int i = s0cVar.a;
        s0cVar.a = vn8.e(this.l1).c();
        s0cVar.c = this.I0.get();
        y0(s0cVar, Integer.valueOf(i), false);
        this.t0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurManager(to0 to0Var) {
        this.K1 = to0Var;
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
            td8 td8Var = this.v0;
            if (i < td8Var.getChildCount()) {
                View childAt = td8Var.getChildAt(i);
                if (childAt instanceof mnb) {
                    ImageReceiver imageReceiver = ((mnb) childAt).C0;
                    vj9 x = imageReceiver.x();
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
            jb4 jb4Var = this.n0;
            if (jb4Var instanceof d6c) {
                this.u1.e = true;
                cn.I3(((d6c) jb4Var).getEditText());
            }
        }
        D0(!this.a2 ? 1 : 0);
    }

    public final void t0() {
        int i = this.C0;
        L0(1);
        postDelayed(new hz6(this, (byte) 12), 350L);
        nd8 nd8Var = new nd8(this, getContext(), this.m1, i);
        this.U1 = nd8Var;
        rvb rvbVar = this.s1;
        Objects.requireNonNull(rvbVar);
        nd8Var.v1 = new o35(rvbVar, (byte) 28);
        boolean[] zArr = {true};
        nd8Var.setOnDismissListener(new hb6(this, zArr, i, (byte) 1));
        nd8Var.x1 = new bd8(this);
        nd8Var.F0(new q(this, zArr, nd8Var, (byte) 2));
        nd8Var.show();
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

    public final void u0(jb4 jb4Var) {
        this.h0.b(jb4Var.getUUID(), new yc8(this, jb4Var, (byte) 0));
    }

    @Override
    public final void updateColors() {
        this.k1.setColor(-15132391);
    }

    @Override
    public final int[] v(jb4 jb4Var) {
        int[] iArr = this.Y1;
        iArr[0] = (int) jb4Var.getPosition().x;
        iArr[1] = (int) jb4Var.getPosition().y;
        return iArr;
    }

    public final void v0(jb4 jb4Var) {
        jb4 jb4Var2 = this.n0;
        if (jb4Var == jb4Var2 && jb4Var2 != null) {
            jb4Var2.l(jb4Var2.r0, false);
            x0(null, true);
            if (jb4Var instanceof d6c) {
                ValueAnimator valueAnimator = this.F0;
                if (valueAnimator != null && this.D0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.v0.removeView(jb4Var);
        W();
        if (jb4Var != null) {
            UUID uuid = jb4Var.getUUID();
            huc hucVar = this.h0;
            hucVar.b.remove(uuid);
            hucVar.c.remove(uuid);
            cn.g3(new bpc(hucVar, (byte) 5));
        }
        ae8 ae8Var = this.H0;
        up4 up4Var = this.I0;
        ae8Var.setValueOverride(up4Var);
        ae8Var.setShowPreview(true);
        float f = up4Var.get();
        s0c s0cVar = this.g1;
        s0cVar.c = f;
        y0(s0cVar, null, false);
        if (!this.X1 && (jb4Var instanceof r7a)) {
            svb svbVar = ((xub) this).k2;
            ivb ivbVar = svbVar.b1;
            if (ivbVar != null) {
                ivbVar.s(null, null, true);
            }
            xub xubVar = svbVar.z1;
            if (xubVar != null) {
                xubVar.h0();
            }
            jvb jvbVar = svbVar.g1;
            if (jvbVar != null) {
                jvbVar.setHasRoundVideo(false);
            }
            bsb bsbVar = svbVar.O1;
            if (bsbVar != null) {
                File file = bsbVar.o0;
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                    bsbVar = svbVar.O1;
                    bsbVar.o0 = null;
                }
                if (bsbVar.p0 != null) {
                    try {
                        new File(svbVar.O1.p0).delete();
                    } catch (Exception unused2) {
                    }
                    svbVar.O1.p0 = null;
                }
            }
        }
    }

    @Override
    public final vn8 w() {
        return vn8.e(this.l1);
    }

    public final void w0(jb4 jb4Var) {
        x0(jb4Var, true);
    }

    public final boolean x0(jb4 jb4Var, boolean z) {
        boolean z2;
        kdc kdcVar;
        kdc kdcVar2;
        bm9 bm9Var;
        int i;
        int i2;
        boolean z3 = jb4Var instanceof d6c;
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
            d6c d6cVar = (d6c) jb4Var;
            int gravity = d6cVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            ec8 ec8Var = this.P0;
            ec8Var.setAlignment(i);
            nc8 typeface = d6cVar.getTypeface();
            if (typeface != null) {
                ec8Var.setTypeface(typeface.a);
            }
            ec8Var.e(d6cVar.getType(), true);
            this.y0.invalidate();
        }
        jb4 jb4Var2 = this.n0;
        if (jb4Var2 != null) {
            if (jb4Var2 == jb4Var) {
                if (!jb4Var.i0) {
                    if (jb4Var instanceof dr6) {
                        dr6 dr6Var = (dr6) jb4Var;
                        dr6Var.setType((dr6Var.getType() + 1) % dr6Var.getTypesCount());
                        return true;
                    } else if (jb4Var instanceof wkd) {
                        wkd wkdVar = (wkd) jb4Var;
                        wkdVar.setType((wkdVar.getType() + 1) % wkdVar.getTypesCount());
                        return true;
                    } else if (jb4Var instanceof yj6) {
                        yj6 yj6Var = (yj6) jb4Var;
                        nj6 nj6Var = yj6Var.v0;
                        if (nj6Var.e()) {
                            if (nj6Var.getPreviewType() == 0) {
                                i3 = 1;
                            }
                            nj6Var.setPreviewType(i3);
                            return true;
                        }
                        yj6Var.setType(yj6Var.getNextType());
                        return true;
                    } else if (!this.o0) {
                        if (jb4Var instanceof d6c) {
                            this.q0 = true;
                            i0();
                            return true;
                        } else if (jb4Var instanceof nl9) {
                            nl9 nl9Var = (nl9) jb4Var;
                            if (this.I1 && this.G1 == jb4Var) {
                                nl9Var.q(true);
                                return true;
                            }
                            nl9 nl9Var2 = this.G1;
                            if (nl9Var2 != null && nl9Var2 != nl9Var && (bm9Var = this.F1) != null) {
                                bm9Var.animate().alpha(0.0f).setListener(new kd8(bm9Var, (byte) 0));
                                this.F1 = null;
                                this.I1 = false;
                                this.H1 = 0.0f;
                            }
                            if (this.F1 == null) {
                                bm9 bm9Var2 = new bm9(2, this.l1, new lx0(new cb3(), (byte) 2), getContext(), LaunchActivity.R());
                                this.F1 = bm9Var2;
                                xo0 xo0Var = new xo0(this.K1, bm9Var2, 0, false);
                                this.F1.setPadding(0, cn.M(22.0f), 0, cn.M(22.0f));
                                this.s1.addView(this.F1, mgf.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                                Paint paint = new Paint(1);
                                paint.setColor(or2.p(-16777216, 120));
                                this.F1.setDelegate(new ld8(this, xo0Var, paint));
                                this.F1.m(null, null, true);
                            }
                            this.F1.setFragment(LaunchActivity.R());
                            this.G1 = nl9Var;
                            I0(true);
                            return true;
                        } else {
                            G0(jb4Var2);
                            return true;
                        }
                    } else if (jb4Var2 instanceof d6c) {
                        cn.I3(((d6c) jb4Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            jb4Var2.l(jb4Var2.r0, false);
            jb4 jb4Var3 = this.n0;
            if (jb4Var3 instanceof d6c) {
                ((d6c) jb4Var3).r();
                if (!z3) {
                    this.o0 = false;
                    cn.x1(((d6c) this.n0).getFocusedView());
                    m0(false);
                }
            } else if ((jb4Var3 instanceof r7a) && (kdcVar2 = ((xub) this).k2.d1) != null) {
                kdcVar2.r(false);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        jb4 jb4Var4 = this.n0;
        this.n0 = jb4Var;
        if ((jb4Var4 instanceof d6c) && TextUtils.isEmpty(((d6c) jb4Var4).getText()) && !(jb4Var4 instanceof pf1)) {
            v0(jb4Var4);
        }
        jb4 jb4Var5 = this.n0;
        if (jb4Var4 != jb4Var5 && (jb4Var5 instanceof r7a) && (kdcVar = ((xub) this).k2.d1) != null) {
            kdcVar.r(true);
        }
        jb4 jb4Var6 = this.n0;
        up4 up4Var = this.I0;
        s0c s0cVar = this.g1;
        ae8 ae8Var = this.H0;
        if (jb4Var6 != null) {
            hd8 hd8Var = this.u0;
            jb4Var6.r0 = hd8Var;
            jb4Var6.l(hd8Var, true);
            jb4 jb4Var7 = this.n0;
            if (jb4Var7 instanceof d6c) {
                d6c d6cVar2 = (d6c) jb4Var7;
                d6cVar2.getSwatch().c = s0cVar.c;
                d6cVar2.E0 = false;
                z0(d6cVar2.getSwatch());
                setTextWeightRange(d6cVar2);
                ae8Var.setValueOverride(new mb6(d6cVar2, (int) (this.l0.a / 9.0f), (byte) 1));
                ae8Var.setShowPreview(false);
            } else {
                ae8Var.setValueOverride(up4Var);
                ae8Var.setShowPreview(true);
                s0cVar.c = up4Var.get();
                y0(s0cVar, null, false);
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
            ae8Var.setValueOverride(up4Var);
            ae8Var.setShowPreview(true);
            s0cVar.c = up4Var.get();
            y0(s0cVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(s0c s0cVar, Integer num, boolean z) {
        s0c s0cVar2 = this.g1;
        if (s0cVar2 != s0cVar) {
            s0cVar2.a = s0cVar.a;
            s0cVar2.b = s0cVar.b;
            s0cVar2.c = s0cVar.c;
            int i = this.l1;
            vn8.e(i).h(s0cVar.a, true);
            vn8.e(i).j(s0cVar.c);
        }
        int i2 = s0cVar.a;
        sd8 sd8Var = this.s0;
        sd8Var.setColor(i2);
        sd8Var.setBrushSize(s0cVar.c);
        int i3 = s0cVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new fa4(this, num, i3, (byte) 3));
            duration.start();
        } else {
            gd8 gd8Var = this.x0;
            if (gd8Var != null) {
                gd8Var.invalidate();
            }
        }
        jb4 jb4Var = this.n0;
        if (jb4Var instanceof d6c) {
            if (!this.P1) {
                ((d6c) jb4Var).setSwatch(new s0c(s0cVar.b, s0cVar.c, s0cVar.a));
            }
        } else if (z) {
            if (jb4Var instanceof dr6) {
                ((dr6) jb4Var).setColor(s0cVar.a);
                ((dr6) this.n0).setType(3);
            } else if (jb4Var instanceof wkd) {
                ((wkd) jb4Var).setColor(s0cVar.a);
                ((wkd) this.n0).setType(3);
            } else if (jb4Var instanceof yj6) {
                ((yj6) jb4Var).setColor(s0cVar.a);
                ((yj6) this.n0).setType(0);
            }
        }
    }

    @Override
    public final void z() {
        H0(new zc8(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(s0c s0cVar) {
        y0(s0cVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
