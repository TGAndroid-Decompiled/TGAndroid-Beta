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
public abstract class y48 extends iva implements h38, p64, d38, gva, ckb {
    public float A0;
    public zb9 A1;
    public ValueAnimator B0;
    public float B1;
    public boolean C0;
    public boolean C1;
    public final b58 D0;
    public boolean D1;
    public final cv4 E0;
    public bn0 E1;
    public final int F0;
    public final w10 F1;
    public BigInteger G0;
    public final vjb G1;
    public TextView H0;
    public boolean H1;
    public TextView I0;
    public ObjectAnimator I1;
    public TextView J0;
    public boolean J1;
    public final i38 K0;
    public final qd1 K1;
    public final f38 L0;
    public final pgb L1;
    public final q38 M0;
    public final so4 M1;
    public final ImageView N0;
    public final float[] N1;
    public final TextView O0;
    public m48 O1;
    public final TextView P0;
    public boolean P1;
    public final TextView Q0;
    public boolean Q1;
    public final Paint R0;
    public boolean R1;
    public final Paint S0;
    public final int[] S1;
    public float T0;
    public a54 T1;
    public boolean U0;
    public boolean U1;
    public fya V0;
    public boolean V1;
    public final h48 W0;
    public boolean W1;
    public final Paint X0;
    public int X1;
    public final Paint Y0;
    public boolean Y1;
    public final Paint Z0;
    public int Z1;
    public final v28 a0;
    public final vob a1;
    public int a2;
    public final a38 b0;
    public boolean b1;
    public int b2;
    public final Bitmap c0;
    public fya c1;
    public boolean c2;
    public final rhc d0;
    public float d1;
    public final er3 e0;
    public final Paint e1;
    public final zt6 f0;
    public final int f1;
    public boolean g0;
    public final hq5 g1;
    public cva h0;
    public o8 h1;
    public boolean i0;
    public x48 i1;
    public r64 j0;
    public Rect j1;
    public boolean k0;
    public Runnable k1;
    public int l0;
    public Runnable l1;
    public boolean m0;
    public final fkb m1;
    public final boolean n0;
    public AnimatorSet n1;
    public final r48 o0;
    public final i48 o1;
    public final wb p0;
    public pgb p1;
    public final g48 q0;
    public ArrayList q1;
    public final s48 r0;
    public int r1;
    public final FrameLayout s0;
    public int s1;
    public final t48 t0;
    public to2 t1;
    public final g48 u0;
    public final boolean u1;
    public final FrameLayout v0;
    public final File v1;
    public h7 w0;
    public final boolean w1;
    public final View x0;
    public final boolean x1;
    public int y0;
    public boolean y1;
    public int z0;
    public nc9 z1;

    public y48(Context context, boolean z, File file, boolean z2, boolean z3, fkb fkbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, pgb pgbVar, int i3, int i4, zt6 zt6Var, bn0 bn0Var, g83 g83Var, w10 w10Var, vjb vjbVar) {
        super(context, activity);
        er3 er3Var;
        bn0 bn0Var2;
        int i5;
        this.y0 = 0;
        this.z0 = -1;
        final kjb kjbVar = (kjb) this;
        cv4 cv4Var = new cv4(kjbVar);
        this.E0 = cv4Var;
        Paint paint = new Paint(1);
        this.R0 = paint;
        Paint paint2 = new Paint(1);
        this.S0 = paint2;
        this.X0 = new Paint(1);
        this.Y0 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.Z0 = paint3;
        vob vobVar = new vob(1.0f, 0.016773745f, -1);
        this.a1 = vobVar;
        this.e1 = new Paint(1);
        so4 so4Var = new so4(kjbVar, (byte) 21);
        this.M1 = so4Var;
        this.N1 = new float[2];
        this.Q1 = false;
        this.S1 = new int[2];
        new va7(kjbVar, (byte) 5);
        setDelegate(this);
        this.E1 = bn0Var;
        this.F1 = w10Var;
        this.u1 = z;
        this.v1 = file;
        this.w1 = z2;
        this.x1 = z3;
        this.m1 = fkbVar;
        this.r1 = i3;
        this.s1 = i4;
        this.G1 = vjbVar;
        this.f1 = i;
        if (z2 && !z3 && pgbVar != null && pgbVar.L != null && !pgbVar.v()) {
            this.L1 = pgbVar;
            File file2 = pgbVar.L;
            qd1 qd1Var = (file2 != null && file2.exists() && DictationAsr.H(i)) ? new qd1(file2, so4Var) : null;
            this.K1 = qd1Var;
            if (qd1Var != null) {
                qd1Var.d = new v38(kjbVar, (byte) 0);
            }
        }
        hq5 hq5Var = new hq5(g83Var);
        this.g1 = hq5Var;
        this.f0 = zt6Var;
        this.n0 = context instanceof BubbleActivity;
        ue8 e = ue8.e(i);
        e.i(0, true);
        vobVar.a = e.c();
        vobVar.c = e.i;
        er3 er3Var2 = new er3("Paint", true);
        this.e0 = er3Var2;
        this.c0 = bitmap;
        this.F0 = i2;
        rhc rhcVar = new rhc();
        this.d0 = rhcVar;
        rhcVar.a = new dp6(kjbVar, (byte) 26);
        View view = new View(context);
        this.x0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        i58 i58Var = new i58(getPaintingSize(), null, i2, bn0Var);
        if (pgbVar == null || !pgbVar.u) {
            er3Var = er3Var2;
            bn0Var2 = bn0Var;
        } else {
            er3Var = er3Var2;
            bn0Var2 = null;
        }
        r48 r48Var = new r48(kjbVar, context, i58Var, bitmap, bitmap2, bn0Var2);
        this.o0 = r48Var;
        r48Var.setDelegate(new tm4(kjbVar, (byte) 19));
        r48Var.setUndoStore(rhcVar);
        r48Var.setQueue(er3Var);
        r48Var.setVisibility(4);
        wb wbVar = new wb((byte) 24, context, kjbVar);
        this.p0 = wbVar;
        wbVar.setVisibility(4);
        s48 s48Var = new s48(kjbVar, context, new wr3(kjbVar, (byte) 25));
        this.r0 = s48Var;
        this.p1 = pgbVar;
        this.q1 = arrayList;
        if (this.r1 > 0 && this.s1 > 0) {
            B0();
        }
        s48Var.setVisibility(4);
        this.q0 = new g48(kjbVar, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.s0 = frameLayout;
        frameLayout.setPadding(bm.M(4.0f), bm.M(12.0f), bm.M(4.0f), bm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{1073741824, 0}));
        addView(frameLayout, k1f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.N0 = imageView;
        imageView.setImageResource(2131232557);
        imageView.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        imageView.setBackground(nwb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                kjb kjbVar2 = kjbVar;
                switch (b) {
                    case 0:
                        if (kjbVar2.b1) {
                            kjbVar2.C0(false);
                            return;
                        } else if (kjbVar2.U1) {
                            kjbVar2.m0(true);
                            return;
                        } else if (kjbVar2.k0) {
                            kjbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = kjbVar2.l1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        r48 r48Var2 = kjbVar2.o0;
                        if (r48Var2 != null && (r48Var2.getCurrentBrush() instanceof d21)) {
                            r48Var2.b();
                            kjbVar2.K0.setSelectedIndex(1);
                            kjbVar2.s((e21) e21.a.get(0));
                            return;
                        }
                        kjbVar2.d0.c();
                        return;
                    case 2:
                        r48 r48Var3 = kjbVar2.o0;
                        rhc rhcVar2 = kjbVar2.d0;
                        if (rhcVar2.a()) {
                            if (r48Var3 != null && (r48Var3.getCurrentBrush() instanceof d21)) {
                                r48Var3.b();
                                kjbVar2.K0.setSelectedIndex(1);
                                kjbVar2.s((e21) e21.a.get(0));
                            }
                            if (r48Var3 != null) {
                                r48Var3.a();
                            }
                            rhcVar2.c.clear();
                            rhcVar2.b.clear();
                            bm.f3(new psb(rhcVar2, (byte) 24));
                            kjbVar2.r0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        r64 r64Var = kjbVar2.j0;
                        if (r64Var instanceof gub) {
                            bm.w1(((gub) r64Var).getFocusedView());
                        }
                        if (kjbVar2.U1) {
                            kjbVar2.m0(false);
                        }
                        kjbVar2.v0(kjbVar2.j0);
                        kjbVar2.x0(null, true);
                        return;
                    default:
                        kjbVar2.x0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, k1f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackground(nwb.f0(822083583, 7, -1));
        linearLayout.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(kh6.M0(2131746933, null));
        linearLayout.addView(bh4.k(context, 2131232558), k1f.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, k1f.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new g20((byte) 12));
        frameLayout.addView(linearLayout, k1f.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.O0 = textView2;
        textView2.setBackground(nwb.f0(822083583, 7, -1));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setText(kh6.M0(2131746945, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                kjb kjbVar2 = kjbVar;
                switch (b) {
                    case 0:
                        if (kjbVar2.b1) {
                            kjbVar2.C0(false);
                            return;
                        } else if (kjbVar2.U1) {
                            kjbVar2.m0(true);
                            return;
                        } else if (kjbVar2.k0) {
                            kjbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = kjbVar2.l1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        r48 r48Var2 = kjbVar2.o0;
                        if (r48Var2 != null && (r48Var2.getCurrentBrush() instanceof d21)) {
                            r48Var2.b();
                            kjbVar2.K0.setSelectedIndex(1);
                            kjbVar2.s((e21) e21.a.get(0));
                            return;
                        }
                        kjbVar2.d0.c();
                        return;
                    case 2:
                        r48 r48Var3 = kjbVar2.o0;
                        rhc rhcVar2 = kjbVar2.d0;
                        if (rhcVar2.a()) {
                            if (r48Var3 != null && (r48Var3.getCurrentBrush() instanceof d21)) {
                                r48Var3.b();
                                kjbVar2.K0.setSelectedIndex(1);
                                kjbVar2.s((e21) e21.a.get(0));
                            }
                            if (r48Var3 != null) {
                                r48Var3.a();
                            }
                            rhcVar2.c.clear();
                            rhcVar2.b.clear();
                            bm.f3(new psb(rhcVar2, (byte) 24));
                            kjbVar2.r0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        r64 r64Var = kjbVar2.j0;
                        if (r64Var instanceof gub) {
                            bm.w1(((gub) r64Var).getFocusedView());
                        }
                        if (kjbVar2.U1) {
                            kjbVar2.m0(false);
                        }
                        kjbVar2.v0(kjbVar2.j0);
                        kjbVar2.x0(null, true);
                        return;
                    default:
                        kjbVar2.x0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = js8.l(frameLayout, textView2, k1f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.P0 = l;
        l.setBackground(nwb.f0(822083583, 7, -1));
        l.setText(kh6.M0(2131752059, null));
        l.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(bm.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                kjb kjbVar2 = kjbVar;
                switch (b) {
                    case 0:
                        if (kjbVar2.b1) {
                            kjbVar2.C0(false);
                            return;
                        } else if (kjbVar2.U1) {
                            kjbVar2.m0(true);
                            return;
                        } else if (kjbVar2.k0) {
                            kjbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = kjbVar2.l1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        r48 r48Var2 = kjbVar2.o0;
                        if (r48Var2 != null && (r48Var2.getCurrentBrush() instanceof d21)) {
                            r48Var2.b();
                            kjbVar2.K0.setSelectedIndex(1);
                            kjbVar2.s((e21) e21.a.get(0));
                            return;
                        }
                        kjbVar2.d0.c();
                        return;
                    case 2:
                        r48 r48Var3 = kjbVar2.o0;
                        rhc rhcVar2 = kjbVar2.d0;
                        if (rhcVar2.a()) {
                            if (r48Var3 != null && (r48Var3.getCurrentBrush() instanceof d21)) {
                                r48Var3.b();
                                kjbVar2.K0.setSelectedIndex(1);
                                kjbVar2.s((e21) e21.a.get(0));
                            }
                            if (r48Var3 != null) {
                                r48Var3.a();
                            }
                            rhcVar2.c.clear();
                            rhcVar2.b.clear();
                            bm.f3(new psb(rhcVar2, (byte) 24));
                            kjbVar2.r0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        r64 r64Var = kjbVar2.j0;
                        if (r64Var instanceof gub) {
                            bm.w1(((gub) r64Var).getFocusedView());
                        }
                        if (kjbVar2.U1) {
                            kjbVar2.m0(false);
                        }
                        kjbVar2.v0(kjbVar2.j0);
                        kjbVar2.x0(null, true);
                        return;
                    default:
                        kjbVar2.x0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = js8.l(frameLayout, l, k1f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.Q0 = l2;
        l2.setBackground(nwb.f0(822083583, 7, -1));
        l2.setText(kh6.M0(2131751312, null));
        l2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(bm.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                kjb kjbVar2 = kjbVar;
                switch (b) {
                    case 0:
                        if (kjbVar2.b1) {
                            kjbVar2.C0(false);
                            return;
                        } else if (kjbVar2.U1) {
                            kjbVar2.m0(true);
                            return;
                        } else if (kjbVar2.k0) {
                            kjbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = kjbVar2.l1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        r48 r48Var2 = kjbVar2.o0;
                        if (r48Var2 != null && (r48Var2.getCurrentBrush() instanceof d21)) {
                            r48Var2.b();
                            kjbVar2.K0.setSelectedIndex(1);
                            kjbVar2.s((e21) e21.a.get(0));
                            return;
                        }
                        kjbVar2.d0.c();
                        return;
                    case 2:
                        r48 r48Var3 = kjbVar2.o0;
                        rhc rhcVar2 = kjbVar2.d0;
                        if (rhcVar2.a()) {
                            if (r48Var3 != null && (r48Var3.getCurrentBrush() instanceof d21)) {
                                r48Var3.b();
                                kjbVar2.K0.setSelectedIndex(1);
                                kjbVar2.s((e21) e21.a.get(0));
                            }
                            if (r48Var3 != null) {
                                r48Var3.a();
                            }
                            rhcVar2.c.clear();
                            rhcVar2.b.clear();
                            bm.f3(new psb(rhcVar2, (byte) 24));
                            kjbVar2.r0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        r64 r64Var = kjbVar2.j0;
                        if (r64Var instanceof gub) {
                            bm.w1(((gub) r64Var).getFocusedView());
                        }
                        if (kjbVar2.U1) {
                            kjbVar2.m0(false);
                        }
                        kjbVar2.v0(kjbVar2.j0);
                        kjbVar2.x0(null, true);
                        return;
                    default:
                        kjbVar2.x0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, k1f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        t48 t48Var = new t48(kjbVar, context, e);
        this.t0 = t48Var;
        t48Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), 0);
        t48Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(t48Var, k1f.e(-1, 104, 80));
        i38 i38Var = new i38(context, (pgbVar == null || pgbVar.v() || pgbVar.u || bn0Var == null) ? false : true);
        this.K0 = i38Var;
        i38Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        i38Var.setDelegate(this);
        i38Var.setSelectedIndex(1);
        t48Var.addView(i38Var, k1f.c(48.0f, -1));
        f38 f38Var = new f38(context);
        this.L0 = f38Var;
        f38Var.setPadding(bm.M(16.0f), 0, bm.M(8.0f), 0);
        f38Var.setVisibility(8);
        f38Var.setDelegate(this);
        post(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i6 = i;
                kjb kjbVar2 = kjbVar;
                switch (b) {
                    case 0:
                        vob vobVar2 = kjbVar2.a1;
                        kjbVar2.z0(vobVar2);
                        ue8.e(i6).j(vobVar2.c);
                        return;
                    default:
                        kjbVar2.L0.setTypeface(ue8.e(i6).j);
                        return;
                }
            }
        });
        f38Var.setAlignment(ue8.e(i).g);
        t48Var.addView(f38Var, k1f.c(48.0f, -1));
        g48 g48Var = new g48(kjbVar, context, (byte) 0);
        this.u0 = g48Var;
        addView(g48Var, k1f.c(-1.0f, -1));
        q38 q38Var = new q38(context);
        this.M0 = q38Var;
        q38Var.setVisibility(8);
        q38Var.setOnItemClickListener(new lk4(kjbVar, (byte) 16));
        f38Var.setTypefaceListView(q38Var);
        g48Var.addView(q38Var, k1f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(nwb.w0(nwb.G8, hq5Var));
        h48 h48Var = new h48(kjbVar, context);
        this.W0 = h48Var;
        h48Var.setVisibility(8);
        h48Var.setColorPalette(ue8.e(i));
        h48Var.setColorListener(new dx(kjbVar, (byte) 11));
        t48Var.addView(h48Var, k1f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        v28 v28Var = new v28(context);
        this.a0 = v28Var;
        v28Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        v28Var.setBackground(nwb.f0(1090519039, 1, -1));
        t48Var.addView(v28Var, k1f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        v28Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                kjb kjbVar2 = kjbVar;
                switch (b) {
                    case 0:
                        if (kjbVar2.b1) {
                            kjbVar2.C0(false);
                            return;
                        } else if (kjbVar2.U1) {
                            kjbVar2.m0(true);
                            return;
                        } else if (kjbVar2.k0) {
                            kjbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = kjbVar2.l1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        r48 r48Var2 = kjbVar2.o0;
                        if (r48Var2 != null && (r48Var2.getCurrentBrush() instanceof d21)) {
                            r48Var2.b();
                            kjbVar2.K0.setSelectedIndex(1);
                            kjbVar2.s((e21) e21.a.get(0));
                            return;
                        }
                        kjbVar2.d0.c();
                        return;
                    case 2:
                        r48 r48Var3 = kjbVar2.o0;
                        rhc rhcVar2 = kjbVar2.d0;
                        if (rhcVar2.a()) {
                            if (r48Var3 != null && (r48Var3.getCurrentBrush() instanceof d21)) {
                                r48Var3.b();
                                kjbVar2.K0.setSelectedIndex(1);
                                kjbVar2.s((e21) e21.a.get(0));
                            }
                            if (r48Var3 != null) {
                                r48Var3.a();
                            }
                            rhcVar2.c.clear();
                            rhcVar2.b.clear();
                            bm.f3(new psb(rhcVar2, (byte) 24));
                            kjbVar2.r0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        r64 r64Var = kjbVar2.j0;
                        if (r64Var instanceof gub) {
                            bm.w1(((gub) r64Var).getFocusedView());
                        }
                        if (kjbVar2.U1) {
                            kjbVar2.m0(false);
                        }
                        kjbVar2.v0(kjbVar2.j0);
                        kjbVar2.x0(null, true);
                        return;
                    default:
                        kjbVar2.x0(null, true);
                        return;
                }
            }
        });
        a38 a38Var = new a38(context);
        this.b0 = a38Var;
        a38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        a38Var.setBackground(nwb.f0(1090519039, 1, -1));
        a38Var.setOnClickListener(new n15(kjbVar, context, e, (byte) 12));
        t48Var.addView(a38Var, k1f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        b58 b58Var = new b58(context);
        this.D0 = b58Var;
        b58Var.setColorSwatch(vobVar);
        b58Var.setRenderView(r48Var);
        b58Var.setValueOverride(cv4Var);
        vobVar.c = cv4Var.get();
        b58Var.setOnUpdate(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i6 = i;
                kjb kjbVar2 = kjbVar;
                switch (b) {
                    case 0:
                        vob vobVar2 = kjbVar2.a1;
                        kjbVar2.z0(vobVar2);
                        ue8.e(i6).j(vobVar2.c);
                        return;
                    default:
                        kjbVar2.L0.setTypeface(ue8.e(i6).j);
                        return;
                }
            }
        });
        addView(b58Var, k1f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.v0 = frameLayout2;
        addView(frameLayout2, k1f.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(bm.M(2.0f));
        y0(vobVar, null, false);
        s((e21) e21.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = bm.q;
            i5 = 1;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), bm.M(100.0f), (int) (point.y * 0.65d))));
        } else {
            i5 = 1;
        }
        this.o1 = new i48(kjbVar, fkbVar, new u75(kjbVar, fkbVar, (byte) 17));
        mz3.y1 = i5;
    }

    public static void A0(gub gubVar, int i) {
        int i2;
        gubVar.setAlign(i);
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
        gubVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = kh6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        gubVar.getEditText().setTextAlignment(i3);
    }

    public ViewGroup getBarView() {
        if (this.y0 == 2) {
            return this.L0;
        }
        return this.K0;
    }

    private int getFrameRotation() {
        int i = this.F0;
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

    private cva getPaintingSize() {
        cva cvaVar = this.h0;
        if (cvaVar != null) {
            return cvaVar;
        }
        cva cvaVar2 = new cva(1080.0f, 1920.0f);
        this.h0 = cvaVar2;
        return cvaVar2;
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
            s48 s48Var = this.r0;
            if (i < s48Var.getChildCount()) {
                View childAt = s48Var.getChildAt(i);
                if (childAt instanceof hcb) {
                    ImageReceiver imageReceiver = ((hcb) childAt).z0;
                    ia9 y = imageReceiver.y();
                    fn m = imageReceiver.m();
                    boolean z2 = !z;
                    imageReceiver.v0 = z2;
                    imageReceiver.u0 = z2;
                    if (y != null) {
                        if (z) {
                            y.stop();
                        } else {
                            y.start();
                        }
                    } else if (m != null) {
                        m.E = z;
                        if (z) {
                            m.x(false);
                            m.stop();
                        } else {
                            m.start();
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
        vob vobVar = this.a1;
        int i2 = vobVar.a;
        vobVar.a = i;
        y0(vobVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new bo(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.l0 = i;
        r64 r64Var = this.j0;
        if (r64Var instanceof gub) {
            ((gub) r64Var).setType(i);
        }
        ue8 e = ue8.e(this.f1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.L0.e(i, true);
    }

    public void setTextWeightRange(r64 r64Var) {
        boolean z = r64Var instanceof vd1;
        b58 b58Var = this.D0;
        if (z) {
            b58Var.b(0.3f, 1.1f);
        } else {
            b58Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.w0 = h7Var;
        h7Var.setClipToPadding(false);
        this.w0.setOrientation(0);
        this.t0.addView(this.w0, k1f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.H0 = textView;
        textView.setText(kh6.M0(2131746943, null).toUpperCase());
        TextView textView2 = this.H0;
        int i = nwb.i6;
        hq5 hq5Var = this.g1;
        lxb.R(textView2, nwb.f0(nwb.w0(i, hq5Var), 7, -1), null, lxb.M(i), hq5Var);
        this.H0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.H0.setTextColor(-1);
        this.H0.setTextSize(1, 14.0f);
        this.H0.setGravity(1);
        this.H0.setTypeface(bm.o());
        this.H0.setSingleLine();
        this.H0.setOnClickListener(new View.OnClickListener(this) {
            public final y48 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                y48 y48Var = this.b;
                switch (b) {
                    case 0:
                        y48Var.t0();
                        return;
                    case 1:
                        y48Var.L0(2);
                        if (!(y48Var.j0 instanceof gub)) {
                            y48Var.P1 = true;
                            y48Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (y48Var.k0) {
                            y48Var.x0(null, true);
                            return;
                        } else {
                            y48Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.w0.addView(this.H0, k1f.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.I0 = textView3;
        textView3.setText(kh6.M0(2131746942, null).toUpperCase());
        lxb.R(this.I0, nwb.f0(nwb.w0(i, hq5Var), 7, -1), null, lxb.M(i), hq5Var);
        this.I0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.I0.setOnClickListener(new View.OnClickListener(this) {
            public final y48 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                y48 y48Var = this.b;
                switch (b) {
                    case 0:
                        y48Var.t0();
                        return;
                    case 1:
                        y48Var.L0(2);
                        if (!(y48Var.j0 instanceof gub)) {
                            y48Var.P1 = true;
                            y48Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (y48Var.k0) {
                            y48Var.x0(null, true);
                            return;
                        } else {
                            y48Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.I0.setTextColor(-1);
        this.I0.setTextSize(1, 14.0f);
        this.I0.setGravity(1);
        this.I0.setTypeface(bm.o());
        this.I0.setAlpha(0.6f);
        this.I0.setSingleLine();
        this.w0.addView(this.I0, k1f.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.J0 = textView4;
        textView4.setText(kh6.M0(2131746941, null).toUpperCase());
        lxb.R(this.J0, nwb.f0(nwb.w0(i, hq5Var), 7, -1), null, lxb.M(i), hq5Var);
        this.J0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.J0.setTextColor(-1);
        this.J0.setTextSize(1, 14.0f);
        this.J0.setGravity(1);
        this.J0.setTypeface(bm.o());
        this.J0.setAlpha(0.6f);
        this.J0.setSingleLine();
        this.J0.setOnClickListener(new View.OnClickListener(this) {
            public final y48 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                y48 y48Var = this.b;
                switch (b) {
                    case 0:
                        y48Var.t0();
                        return;
                    case 1:
                        y48Var.L0(2);
                        if (!(y48Var.j0 instanceof gub)) {
                            y48Var.P1 = true;
                            y48Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (y48Var.k0) {
                            y48Var.x0(null, true);
                            return;
                        } else {
                            y48Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.w0.addView(this.J0, k1f.l(1.0f, 0, -2));
    }

    @Override
    public final void A(r64 r64Var) {
        I0(false);
        G0(r64Var);
    }

    public final void B0() {
        int i;
        enc encVar;
        float f;
        r64 r64Var;
        r64 r64Var2;
        ay3[] ay3VarArr;
        r64 r64Var3;
        ArrayList arrayList = this.q1;
        if (arrayList != null) {
            pgb pgbVar = this.p1;
            this.p1 = null;
            this.q1 = null;
            int size = arrayList.size();
            boolean z = false;
            vd1 vd1Var = null;
            int i2 = 0;
            while (true) {
                ?? r15 = this.r0;
                if (i2 < size) {
                    enc encVar2 = (enc) arrayList.get(i2);
                    byte b = encVar2.a;
                    if (b == 11) {
                        if (vd1Var != null) {
                            vd1Var.u(encVar2.V, encVar2.W, encVar2.j, encVar2.X);
                            i = i2;
                            i2 = i + 1;
                            z = false;
                        } else {
                            vd1 Y = Y();
                            Y.setType(encVar2.b);
                            Y.setTypeface(encVar2.n);
                            Y.setBaseFontSize(encVar2.m);
                            A0(Y, encVar2.p);
                            vob swatch = Y.getSwatch();
                            swatch.a = encVar2.l;
                            Y.setSwatch(swatch);
                            Y.u(encVar2.V, encVar2.W, encVar2.j, encVar2.X);
                            f = 1.0f;
                            i = i2;
                            vd1Var = Y;
                            r64Var3 = Y;
                            encVar = encVar2;
                            r64Var = r64Var3;
                        }
                    } else if (b == 0) {
                        p48 e0 = e0(encVar2.C, encVar2.B);
                        if ((encVar2.b & 2) != 0) {
                            e0.r(z);
                        }
                        ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                        layoutParams.width = encVar2.q;
                        layoutParams.height = encVar2.r;
                        f = 1.0f;
                        i = i2;
                        r64Var3 = e0;
                        encVar = encVar2;
                        r64Var = r64Var3;
                    } else {
                        if (b == 1) {
                            gub f0 = f0(z);
                            f0.setType(encVar2.b);
                            f0.setTypeface(encVar2.n);
                            f0.setBaseFontSize(encVar2.m);
                            SpannableString spannableString = new SpannableString(encVar2.j);
                            ArrayList arrayList2 = encVar2.k;
                            int size2 = arrayList2.size();
                            ArrayList arrayList3 = arrayList2;
                            for (int i3 = z; i3 < size2; i3++) {
                                dnc dncVar = (dnc) arrayList3.get(i3);
                                ArrayList arrayList4 = arrayList3;
                                bn bnVar = new bn(dncVar.document_id, 1.0f, f0.getFontMetricsInt());
                                int i4 = dncVar.offset;
                                spannableString.setSpan(bnVar, i4, dncVar.length + i4, 33);
                                i2 = i2;
                                arrayList3 = arrayList4;
                            }
                            i = i2;
                            CharSequence m = dy3.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (ay3VarArr = (ay3[]) ((Spanned) m).getSpans(0, m.length(), ay3.class)) != null) {
                                for (ay3 ay3Var : ay3VarArr) {
                                    ay3Var.b = 0.85f;
                                }
                            }
                            f0.setText(m);
                            A0(f0, encVar2.p);
                            vob swatch2 = f0.getSwatch();
                            swatch2.a = encVar2.l;
                            f0.setSwatch(swatch2);
                            r64Var2 = f0;
                        } else {
                            i = i2;
                            if (b == 2) {
                                qh8 b0 = b0(encVar2.j, false);
                                b0.J0 = encVar2.u;
                                b0.D0 = false;
                                if ((encVar2.b & 2) != 0) {
                                    b0.r(false);
                                }
                                if ((encVar2.b & 16) != 0) {
                                    b0.t(false);
                                }
                                ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                                layoutParams2.width = encVar2.q;
                                layoutParams2.height = encVar2.r;
                                r64Var2 = b0;
                            } else if (b == 6) {
                                ArrayList arrayList5 = pgbVar.v;
                                boolean z2 = pgbVar.K;
                                this.P1 = true;
                                f = 1.0f;
                                encVar = encVar2;
                                r64 o48Var = new o48(this, getContext(), V(), arrayList5, this.E1, z2, this.F1);
                                o48Var.setDelegate(this);
                                r15.addView(o48Var);
                                W();
                                if (encVar.q > 0 && encVar.r > 0) {
                                    ViewGroup.LayoutParams layoutParams3 = o48Var.getLayoutParams();
                                    layoutParams3.width = encVar.q;
                                    layoutParams3.height = encVar.r;
                                }
                                r64Var = o48Var;
                            } else {
                                encVar = encVar2;
                                f = 1.0f;
                                if (b == 3) {
                                    pj6 a0 = a0(encVar.O, encVar.N);
                                    int i5 = encVar.l;
                                    if (i5 != 0) {
                                        a0.setColor(i5);
                                    }
                                    a0.setType(encVar.b);
                                    r64Var = a0;
                                } else {
                                    if (b == 8) {
                                        a6d a6dVar = encVar.P;
                                        if (a6dVar != null) {
                                            d6d g0 = g0(a6dVar);
                                            int i6 = encVar.l;
                                            if (i6 != 0) {
                                                g0.setColor(i6);
                                            }
                                            g0.setType(encVar.b);
                                            r64Var = g0;
                                        }
                                    } else if (b == 7) {
                                        lc6 Z = Z(encVar.a0);
                                        ac6 ac6Var = Z.s0;
                                        int i7 = encVar.l;
                                        if (i7 != 0) {
                                            Z.setColor(i7);
                                        }
                                        boolean e = ac6Var.e();
                                        int i8 = ac6Var.h;
                                        int i9 = ac6Var.f;
                                        if (e) {
                                            ac6Var.setPreviewType(encVar.b);
                                        }
                                        byte b2 = encVar.b;
                                        if (b2 == -1) {
                                            Z.setType(3);
                                            ac6Var.d();
                                            encVar.q = ((int) Math.ceil(ac6Var.b0)) + i9 + i9;
                                            encVar.r = ((int) Math.ceil(ac6Var.c0)) + i8 + i8;
                                            PointF position = Z.getPosition();
                                            position.y = (this.s1 * 0.3f) + position.y;
                                            Z.setPosition(position);
                                        } else {
                                            Z.setType(b2);
                                            r64Var = Z;
                                        }
                                    } else if (b == 4) {
                                        zb9 c0 = c0(false);
                                        c0.s(bd9.d(encVar.N.reaction), false);
                                        if (encVar.N.flipped) {
                                            c0.r(false);
                                        }
                                        r64Var = c0;
                                        if (encVar.N.dark) {
                                            c0.q(false);
                                            r64Var = c0;
                                        }
                                    } else if (b == 5 && pgbVar.o0 != null) {
                                        nx9 d0 = d0(pgbVar.p0, false);
                                        gkb gkbVar = ((kjb) this).e2;
                                        vjb vjbVar = gkbVar.Y0;
                                        if (vjbVar != null) {
                                            vjbVar.x = d0;
                                            doc docVar = vjbVar.y;
                                            if (docVar != null) {
                                                docVar.z0(d0.w0);
                                            }
                                        }
                                        wjb wjbVar = gkbVar.d1;
                                        if (wjbVar != null) {
                                            wjbVar.setHasRoundVideo(true);
                                        }
                                        r64Var = d0;
                                        if ((encVar.b & 2) != 0) {
                                            boolean z3 = !d0.t0;
                                            d0.t0 = z3;
                                            d0.u0.f(z3, true);
                                            d0.invalidate();
                                            r64Var = d0;
                                        }
                                    }
                                    i2 = i + 1;
                                    z = false;
                                }
                            }
                        }
                        encVar = encVar2;
                        f = 1.0f;
                        r64Var = r64Var2;
                    }
                    r64Var.setX((encVar.c * this.r1) - (((f - encVar.v) * encVar.q) / 2.0f));
                    r64Var.setY((encVar.d * this.s1) - (((f - encVar.v) * encVar.r) / 2.0f));
                    r64Var.setPosition(new PointF((encVar.q / 2.0f) + r64Var.getX(), (encVar.r / 2.0f) + r64Var.getY()));
                    r64Var.setScale(encVar.v);
                    r64Var.setRotation((float) (((-encVar.e) / 3.141592653589793d) * 180.0d));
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
        if (this.b1 != z) {
            this.b1 = z;
            fya fyaVar = this.c1;
            if (fyaVar != null) {
                fyaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            fya fyaVar2 = new fya(new fo4(f));
            this.c1 = fyaVar2;
            gya gyaVar = new gya();
            if (!z) {
                f2 = 0.0f;
            }
            gyaVar.i = f2;
            gyaVar.b(1250.0f);
            gyaVar.a(1.0f);
            fyaVar2.m = gyaVar;
            if (!this.o1.c() && this.X1 <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.t0.getTranslationY();
            final float alpha = this.b0.getAlpha();
            final ViewGroup barView = getBarView();
            this.c1.b(new cv3() {
                @Override
                public final void a(fya fyaVar3, float f3, float f4) {
                    float f5;
                    int i;
                    y48 y48Var = y48.this;
                    t48 t48Var = y48Var.t0;
                    float f6 = f3 / 1000.0f;
                    y48Var.d1 = f6;
                    float f7 = 1.0f;
                    float f8 = ((1.0f - f6) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f8);
                    viewGroup.setScaleY(f8);
                    viewGroup.setTranslationY((Math.min(y48Var.d1, 0.25f) * bm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(y48Var.d1, 0.25f) / 0.25f));
                    h48 h48Var = y48Var.W0;
                    float f9 = y48Var.d1;
                    boolean z3 = z;
                    h48Var.I1(z3, f9);
                    a38 a38Var = y48Var.b0;
                    a38Var.setProgress(y48Var.d1);
                    v28 v28Var = y48Var.a0;
                    v28Var.setProgress(y48Var.d1);
                    y48Var.w0.setTranslationY(bm.M(32.0f) * y48Var.d1);
                    AnimatorSet animatorSet = y48Var.n1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f10 = y48Var.d1;
                        if (z3) {
                            f5 = 1.0f;
                        } else {
                            f10 = 1.0f - f10;
                            f5 = 0.0f;
                        }
                        float f11 = alpha;
                        a38Var.setAlpha(bm.U1(f11, f5, f10));
                        if (!z3) {
                            f7 = 0.0f;
                        }
                        v28Var.setAlpha(bm.U1(f11, f7, f10));
                        float M = bm.M(39.0f) * f10;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        t48Var.setTranslationY(translationY - (M * i));
                    }
                    t48Var.invalidate();
                    if (viewGroup == y48Var.L0) {
                        y48Var.u0.invalidate();
                    }
                }
            });
            this.c1.a(new u38(this, z, (byte) 0));
            this.c1.h();
            if (z) {
                h48 h48Var = this.W0;
                h48Var.setVisibility(0);
                h48Var.setSelectedColorIndex(ue8.e(this.f1).d());
            }
        }
    }

    @Override
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        boolean z;
        f38 f38Var = this.L0;
        i48 i48Var = this.o1;
        if (i == 1) {
            a54 a54Var = this.T1;
            if (a54Var != null && a54Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            a54 a54Var2 = this.T1;
            fkb fkbVar = this.m1;
            if (a54Var2 != null && a54Var2.d1 != njc.t0) {
                fkbVar.removeView(a54Var2);
                a54Var2 = null;
                this.T1 = null;
            }
            if (a54Var2 == null) {
                a54 a54Var3 = new a54(null, true, false, false, getContext(), false, null, null, true, this.g1, false, false);
                this.T1 = a54Var3;
                a54Var3.x2 = false;
                a54Var3.V0 = true;
                a54Var3.setVisibility(8);
                if (bm.R1()) {
                    this.T1.setForseMultiwindowLayout(true);
                }
                this.T1.setDelegate(new q48(this));
                fkbVar.addView(this.T1);
            }
            this.T1.setVisibility(0);
            this.U1 = true;
            a54 a54Var4 = this.T1;
            if (this.Z1 <= 0) {
                if (bm.R1()) {
                    this.Z1 = bm.M(150.0f);
                } else {
                    this.Z1 = xi7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i2 = this.a2;
            if (i2 <= 0) {
                if (bm.R1()) {
                    i2 = bm.M(150.0f);
                    this.a2 = i2;
                } else {
                    i2 = xi7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                    this.a2 = i2;
                }
            }
            Point point = bm.q;
            if (point.x <= point.y) {
                i2 = this.Z1;
            }
            int paddingUnderContainer = fkbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) a54Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            a54Var4.setLayoutParams(layoutParams);
            if (!bm.E && !bm.R1()) {
                r64 r64Var = this.j0;
                if (r64Var instanceof gub) {
                    bm.w1(((gub) r64Var).getEditText());
                }
            }
            this.X1 = paddingUnderContainer;
            i48Var.a();
            requestLayout();
            s02 emojiButton = f38Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(q02.d, true);
            }
            if (!z) {
                if (this.V1) {
                    this.Y1 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X1, 0.0f);
                    ofFloat.addUpdateListener(new r38(this, (byte) 1));
                    ofFloat.addListener(new l48(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                }
            }
        } else {
            s02 emojiButton2 = f38Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(q02.e, true);
            }
            a54 a54Var5 = this.T1;
            if (a54Var5 != null) {
                this.U1 = false;
                if (bm.D || bm.E) {
                    a54Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.X1 = 0;
                i48Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(lc6 lc6Var) {
        ehb ehbVar = new ehb(getContext(), this.g1, this.G1, new u75(this, lc6Var, (byte) 19));
        if (lc6Var != null) {
            zb6 zb6Var = lc6Var.w0;
            ehbVar.T1 = true;
            lw3 lw3Var = ehbVar.Q1;
            lw3 lw3Var2 = ehbVar.P1;
            if (zb6Var != null) {
                ehbVar.X1 = zb6Var.d;
                ehbVar.Y1 = false;
                lw3Var2.setText(zb6Var.c);
                lw3Var.setText(zb6Var.b);
                ehbVar.d2 = !TextUtils.isEmpty(zb6Var.b);
                ehbVar.e2 = zb6Var.f;
                ehbVar.f2 = zb6Var.e;
            } else {
                lw3Var2.setText("");
                lw3Var.setText("");
                ehbVar.e2 = true;
                ehbVar.f2 = false;
            }
            String M0 = kh6.M0(2131744228, null);
            l61 l61Var = ehbVar.S1;
            l61Var.i(M0, false, true);
            r94 r94Var = ehbVar.O1;
            if (r94Var != null) {
                r94Var.O(false);
            }
            l61Var.setEnabled(ehbVar.V0(lw3Var2.getText().toString()));
            ehbVar.T1 = false;
        }
        ehbVar.setOnDismissListener(new f48(this, (byte) 1));
        ehbVar.show();
        s0(true);
    }

    public final void F0(pj6 pj6Var, zkc zkcVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        f32 f32Var = new f32(getContext(), new n48(this, zkcVar), false, true, false, this.g1);
        f32Var.d3 = new xsf((byte) 22);
        z12 z12Var = f32Var.B2;
        if (pj6Var != null && (messageMedia = pj6Var.w0) != null && (geoPoint = messageMedia.geo) != null) {
            f32Var.z4 = new double[]{geoPoint.lat, geoPoint._long};
            f32Var.P0 = true;
            z12Var.setVisibility(8);
        } else if (this.u1) {
            f32Var.x4 = this.w1;
            f32Var.y4 = this.v1;
            f32Var.P0 = true;
            z12Var.setVisibility(8);
        } else {
            f32Var.P0 = true;
            z12Var.setVisibility(8);
        }
        f32Var.setOnDismissListener(new f48(this, (byte) 0));
        f32Var.v0();
        f32Var.show();
    }

    public final void G0(r64 r64Var) {
        if (r64Var instanceof z97) {
            o8 o8Var = this.h1;
            if (o8Var != null && o8Var.isShowing()) {
                this.h1.d(true);
                return;
            }
            return;
        }
        int[] iArr = this.S1;
        r64Var.getLocationInWindow(iArr);
        float scaleX = r64Var.getScaleX() * r64Var.getWidth();
        s48 s48Var = this.r0;
        float scaleX2 = s48Var.getScaleX() * scaleX;
        float scaleY = r64Var.getScaleY();
        float scaleY2 = s48Var.getScaleY() * scaleY * r64Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY2 / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new z38(this, r64Var, (byte) 1), this, 51, i, i2 - bm.M(32.0f), true);
    }

    public final void H0(Runnable runnable, y48 y48Var, int i, int i2, int i3, boolean z) {
        o8 o8Var = this.h1;
        if (o8Var != null && o8Var.isShowing()) {
            this.h1.d(true);
            return;
        }
        if (this.i1 == null) {
            this.j1 = new Rect();
            x48 x48Var = new x48(this, getContext());
            this.i1 = x48Var;
            x48Var.setAnimationEnabled(true);
            this.i1.setOnTouchListener(new c7(this, (byte) 12));
            this.i1.setDispatchKeyEventListener(new b48(this));
            this.i1.setShownFromBottom(true);
        }
        x48 x48Var2 = this.i1;
        x48Var2.a0 = z;
        x48Var2.d();
        runnable.run();
        if (this.h1 == null) {
            o8 o8Var2 = new o8(this.i1, -2, -2);
            this.h1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(2131755191);
            this.h1.setOutsideTouchable(true);
            this.h1.setClippingEnabled(true);
            this.h1.setInputMethodMode(2);
            this.h1.setSoftInputMode(0);
            this.h1.getContentView().setFocusableInTouchMode(true);
            this.h1.setOnDismissListener(new z6(this, (byte) 6));
        }
        this.i1.measure(View.MeasureSpec.makeMeasureSpec(bm.M(10000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(10000.0f), Integer.MIN_VALUE));
        this.h1.setFocusable(true);
        int measuredWidth = i2 - (this.i1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.i1.getMeasuredHeight();
        this.h1.showAtLocation(y48Var, i, measuredWidth, measuredHeight);
        o8.i(this.i1);
        Drawable mutate = getContext().getResources().getDrawable(2131232592).mutate();
        x48 x48Var3 = this.i1;
        if (z) {
            x48Var3.setBackgroundDrawable(new en0(new fn0(this.E1, x48Var3, 5, false), measuredWidth, measuredHeight, mutate, bm.O(8.3f)));
            return;
        }
        x48Var3.setBackgroundDrawable(mutate);
        this.i1.setBackgroundColor(-14145495);
    }

    public final void I0(boolean z) {
        if (this.C1 != z) {
            if (z || this.z1 != null) {
                this.C1 = z;
                float f = 0.0f;
                if (z) {
                    this.z1.k();
                    this.z1.setVisibility(0);
                    this.z1.setSelectedReaction(this.A1.getCurrentReaction());
                    this.z1.getParent().bringChildToFront(this.z1);
                    this.D1 = true;
                    this.m1.invalidate();
                    float f2 = this.B1;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.z1.setTransitionProgress(this.B1);
                    ofFloat.addUpdateListener(new r38(this, (byte) 2));
                    ofFloat.addListener(new si4((byte) 17, this, z));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(t63.g);
                    ofFloat.start();
                    return;
                }
                this.A1 = null;
                if (this.z1.getReactionsWindow() != null) {
                    this.z1.getReactionsWindow().e();
                }
                this.z1.animate().alpha(0.0f).setDuration(150L).setListener(new l48(this, (byte) 0)).start();
            }
        }
    }

    @Override
    public final int J() {
        return this.o1.l - this.m1.getBottomPadding2();
    }

    public final void J0(boolean z) {
        float f;
        if (this.U0 != z) {
            this.U0 = z;
            fya fyaVar = this.V0;
            if (fyaVar != null) {
                fyaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            fya fyaVar2 = new fya(new fo4(f));
            this.V0 = fyaVar2;
            gya gyaVar = new gya();
            if (!z) {
                f2 = 0.0f;
            }
            gyaVar.i = f2;
            gyaVar.b(1250.0f);
            gyaVar.a(1.0f);
            fyaVar2.m = gyaVar;
            if (z) {
                q38 q38Var = this.M0;
                q38Var.setAlpha(0.0f);
                q38Var.setVisibility(0);
            }
            this.V0.b(new q20(this, (byte) 8));
            this.V0.a(new u38(this, z, (byte) 1));
            this.V0.h();
        }
    }

    public final PointF K0(r64 r64Var) {
        float f;
        float f2;
        float f3 = 200.0f;
        zt6 zt6Var = this.f0;
        if (zt6Var != null) {
            f3 = 200.0f / zt6Var.c;
        }
        float f4 = 0.2f;
        if (r64Var != null) {
            PointF position = r64Var.getPosition();
            float min = Math.min(r64Var.getHeight(), r64Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = 100.0f;
        if (zt6Var != null) {
            f5 = 100.0f / zt6Var.c;
        }
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                s48 s48Var = this.r0;
                if (i2 >= s48Var.getChildCount()) {
                    break;
                }
                View childAt = s48Var.getChildAt(i2);
                if ((childAt instanceof r64) && !(childAt instanceof z97)) {
                    PointF position2 = ((r64) childAt).getPosition();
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
        if (this.y0 != i && this.z0 != i) {
            ValueAnimator valueAnimator = this.B0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.y0;
            ViewGroup viewGroup3 = this.L0;
            ViewGroup viewGroup4 = this.K0;
            if (i2 == 0) {
                viewGroup = viewGroup4;
            } else if (i2 == 2) {
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            this.z0 = i;
            if (i == 0) {
                viewGroup2 = viewGroup4;
            } else if (i == 2) {
                viewGroup2 = viewGroup3;
            } else {
                viewGroup2 = null;
            }
            int i3 = this.f1;
            ue8 e = ue8.e(i3);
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
            int c = ue8.e(i3).c();
            vob vobVar = this.a1;
            vobVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.J1 = z2;
            y0(vobVar, null, false);
            this.J1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.B0 = duration;
            duration.setInterpolator(t63.f);
            this.B0.addUpdateListener(new hl(this, viewGroup, viewGroup2, (byte) 3));
            this.B0.addListener(new qr1(this, viewGroup, viewGroup2, i, (byte) 4));
            this.B0.start();
        }
    }

    @Override
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > bm.M(50.0f) && this.V1 && !bm.E && !bm.R1()) {
            if (z) {
                this.a2 = i;
                xi7.d1().edit().putInt("kbd_height_land3", this.a2).commit();
            } else {
                this.Z1 = i;
                xi7.d1().edit().putInt("kbd_height", this.Z1).commit();
            }
        }
        boolean z4 = this.U1;
        i48 i48Var = this.o1;
        if (z4) {
            if (z) {
                i2 = this.a2;
            } else {
                i2 = this.Z1;
            }
            int paddingUnderContainer = this.m1.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = bm.q.x;
            if (i3 != i4 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i4;
                layoutParams.height = paddingUnderContainer;
                this.T1.setLayoutParams(layoutParams);
                this.X1 = layoutParams.height;
                i48Var.a();
                requestLayout();
            }
        }
        if (this.b2 == i && this.c2 == z) {
            return;
        }
        this.b2 = i;
        this.c2 = z;
        boolean z5 = this.V1;
        r64 r64Var = this.j0;
        if (r64Var instanceof gub) {
            if (((gub) r64Var).getEditText().isFocused() && i48Var.c()) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.V1 = z2;
        } else {
            this.V1 = false;
            z2 = false;
        }
        if (z2 && this.U1) {
            D0(0);
        }
        if (this.X1 != 0 && !(z3 = this.V1) && z3 != z5 && !this.U1) {
            this.X1 = 0;
            i48Var.a();
            requestLayout();
        }
        O0();
        if (z5 && !this.V1 && this.X1 > 0 && this.Y1) {
            this.Y1 = false;
        }
        M0();
    }

    public final void M0() {
        boolean z;
        i48 i48Var = this.o1;
        f38 f38Var = this.L0;
        if (f38Var != null) {
            if (i48Var.c()) {
                f38Var.a(2131231519);
            } else if (this.U1) {
                f38Var.a(2131231511);
            } else {
                f38Var.a(2131232052);
            }
        }
        if (!i48Var.c() && !this.U1) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        bm.R3(1.0f, this.O0, z2, false);
        bm.R3(1.0f, this.N0, z2, false);
        bm.R3(1.0f, this.Q0, z, false);
        bm.R3(1.0f, this.P0, z, false);
    }

    public final void N0() {
        float f;
        r64 r64Var;
        ObjectAnimator objectAnimator = this.I1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.o0.getParent();
        if (view == null) {
            return;
        }
        i48 i48Var = this.o1;
        if (((i48Var.c() && !i48Var.d) || this.X1 > 0) && (r64Var = this.j0) != null) {
            f = view.getScaleY() * (-(r64Var.getPosition().y - (view.getMeasuredHeight() * 0.3f)));
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, f);
        this.I1 = ofFloat;
        ofFloat.setDuration(350L);
        this.I1.setInterpolator(t63.h);
        this.I1.start();
    }

    public final void O0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y48.O0():void");
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new y38(this, view, (byte) 0)).start();
    }

    public final PointF V() {
        s48 s48Var = this.r0;
        int measuredWidth = s48Var.getMeasuredWidth();
        int measuredHeight = s48Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.r1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.s1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    public final void W() {
        bn[] bnVarArr;
        boolean z = this.w1;
        s48 s48Var = this.r0;
        boolean z2 = true;
        if (!z && !this.y1) {
            int i = 0;
            loop0: while (true) {
                if (i < s48Var.getChildCount()) {
                    View childAt = s48Var.getChildAt(i);
                    boolean z3 = childAt instanceof gub;
                    int i2 = this.f1;
                    if (z3) {
                        CharSequence text = ((gub) childAt).getText();
                        if (text instanceof Spanned) {
                            for (bn bnVar : (bn[]) ((Spanned) text).getSpans(0, text.length(), bn.class)) {
                                TLRPC.Document document = bnVar.document;
                                if (document == null) {
                                    document = qm.e(i2, bnVar.getDocumentId());
                                }
                                if (document != null) {
                                    qm.g(i2).e(document);
                                }
                                hf4.H(i2);
                                if (pgb.u(document, hf4.L(document, null, true, true).getAbsolutePath())) {
                                    break loop0;
                                }
                            }
                            continue;
                        } else {
                            continue;
                        }
                        i++;
                    } else if (childAt instanceof hcb) {
                        TLRPC.Document sticker = ((hcb) childAt).getSticker();
                        hf4.H(i2);
                        if (pgb.u(sticker, hf4.L(sticker, null, true, true).getAbsolutePath())) {
                            break;
                        }
                        i++;
                    } else if (childAt instanceof nx9) {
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
        for (int i3 = 0; i3 < s48Var.getChildCount(); i3++) {
            View childAt2 = s48Var.getChildAt(i3);
            if (childAt2 instanceof r64) {
                ((r64) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        lxb.X(textView, nwb.E8, this.g1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(bm.o());
        textView.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    public final vd1 Y() {
        cva paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        vd1 vd1Var = new vd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new vob(1.0f, this.a1.c, -1));
        float f = paintingSize.a / 9.0f;
        a48 a48Var = new a48(this, (byte) 2);
        vd1Var.y0 = (int) (0.5f * f);
        vd1Var.z0 = (int) (f * 2.0f);
        vd1Var.A0 = a48Var;
        vd1Var.B0 = true;
        vd1Var.setStickyX(2);
        vd1Var.setDelegate(this);
        vd1Var.setMaxWidth(this.r1 - bm.M(32.0f));
        vd1Var.setTypeface(ue8.e(this.f1).j);
        vd1Var.setType(3);
        qd1 qd1Var = this.K1;
        if (qd1Var != null) {
            qd1Var.b(vd1Var);
        } else {
            final so4 so4Var = this.M1;
            Objects.requireNonNull(so4Var);
            vd1Var.setPositionProvider(new dp6(so4Var, (byte) 27));
            vd1Var.setOnEditing(new glc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            so4Var.j(((Boolean) obj).booleanValue());
                            return;
                        default:
                            so4Var.T(((Long) obj).longValue());
                            return;
                    }
                }
            });
            vd1Var.setOnSeek(new glc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            so4Var.j(((Boolean) obj).booleanValue());
                            return;
                        default:
                            so4Var.T(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.r0.addView(vd1Var, k1f.c(-2.0f, -2));
        A0(vd1Var, 1);
        W();
        zt6 zt6Var = this.f0;
        if (zt6Var != null) {
            vd1Var.j(1.0f / zt6Var.c);
            vd1Var.f(-(zt6Var.k + zt6Var.d));
        }
        return vd1Var;
    }

    public final lc6 Z(zb6 zb6Var) {
        int measuredWidth;
        int i;
        this.P1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        s48 s48Var = this.r0;
        if (s48Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.r1;
        } else {
            measuredWidth = s48Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - bm.M(58.0f);
        lc6 lc6Var = new lc6(getContext(), K0, this.f1, zb6Var, f / 360.0f, M);
        if (K0.x == s48Var.getMeasuredWidth() / 2.0f) {
            lc6Var.setStickyX(2);
        }
        if (K0.y == s48Var.getMeasuredHeight() / 2.0f) {
            lc6Var.setStickyY(2);
        }
        vob vobVar = this.a1;
        if (vobVar != null && (i = vobVar.a) != -47814) {
            lc6Var.setColor(i);
        }
        lc6Var.setDelegate(this);
        lc6Var.setMaxWidth(M);
        s48Var.addView(lc6Var, k1f.c(-2.0f, -2));
        W();
        zt6 zt6Var = this.f0;
        if (zt6Var != null) {
            lc6Var.j(1.0f / zt6Var.c);
            lc6Var.f(-(zt6Var.k + zt6Var.d));
        }
        return lc6Var;
    }

    @Override
    public final void a() {
        C0(true);
    }

    public final pj6 a0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int measuredWidth;
        int i;
        this.P1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        s48 s48Var = this.r0;
        if (s48Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.r1;
        } else {
            measuredWidth = s48Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - bm.M(58.0f);
        pj6 pj6Var = new pj6(getContext(), K0, this.f1, messageMedia, mediaArea, f / 240.0f, M);
        if (K0.x == s48Var.getMeasuredWidth() / 2.0f) {
            pj6Var.setStickyX(2);
        }
        if (K0.y == s48Var.getMeasuredHeight() / 2.0f) {
            pj6Var.setStickyY(2);
        }
        vob vobVar = this.a1;
        if (vobVar != null && (i = vobVar.a) != -47814) {
            pj6Var.setColor(i);
        }
        pj6Var.setDelegate(this);
        pj6Var.setMaxWidth(M);
        s48Var.addView(pj6Var, k1f.c(-2.0f, -2));
        W();
        zt6 zt6Var = this.f0;
        if (zt6Var != null) {
            pj6Var.j(1.0f / zt6Var.c);
            pj6Var.f(-(zt6Var.k + zt6Var.d));
        }
        return pj6Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.G8));
        hashSet.add(Integer.valueOf(nwb.h5));
        hashSet.add(Integer.valueOf(nwb.j5));
        hashSet.add(Integer.valueOf(nwb.r5));
        hashSet.add(Integer.valueOf(nwb.zf));
        hashSet.add(Integer.valueOf(nwb.Cf));
        hashSet.add(Integer.valueOf(nwb.Ff));
        hashSet.add(Integer.valueOf(nwb.Jf));
        hashSet.add(Integer.valueOf(nwb.Ef));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.Bi));
        hashSet.add(Integer.valueOf(nwb.ui));
        hashSet.add(Integer.valueOf(nwb.ti));
        hashSet.add(Integer.valueOf(nwb.vi));
        hashSet.add(Integer.valueOf(nwb.wi));
        hashSet.add(Integer.valueOf(nwb.Bf));
        hashSet.add(Integer.valueOf(nwb.Af));
        hashSet.add(Integer.valueOf(nwb.a7));
    }

    @Override
    public final void b() {
        setTextType((this.l0 + 1) % 4);
    }

    public final qh8 b0(String str, boolean z) {
        float f;
        cva cvaVar;
        this.P1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            mf4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        s48 s48Var = this.r0;
        if (i > 0) {
            float floor = (float) Math.floor(Math.max(this.r1, s48Var.getMeasuredWidth()) * 0.5d);
            cvaVar = new cva(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.s1, s48Var.getMeasuredHeight()) * 0.5d);
            cvaVar = new cva(f * floor2, floor2);
        }
        cva cvaVar2 = cvaVar;
        Pair O0 = bm.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = cvaVar2.a;
            cvaVar2.a = cvaVar2.b;
            cvaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        qh8 qh8Var = new qh8(context, V, cvaVar2, str, intValue);
        qh8Var.setDelegate(this);
        s48Var.addView(qh8Var);
        W();
        return qh8Var;
    }

    @Override
    public final void c(int i) {
        r64 r64Var = this.j0;
        if (r64Var instanceof gub) {
            A0((gub) r64Var, i);
            ue8 e = ue8.e(this.f1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final zb9 c0(boolean z) {
        String str;
        cva cvaVar = new cva(bm.M(106.0f), bm.M(106.0f));
        PointF V = V();
        s48 s48Var = this.r0;
        if (s48Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < s48Var.getChildCount(); i++) {
                    View childAt = s48Var.getChildAt(i);
                    if (n2f.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < bm.M(6.0f)) {
                        break;
                    }
                }
                V.x = (s48Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (s48Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, s48Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, s48Var.getMeasuredHeight(), 0.0f);
            }
        }
        ?? r64Var = new r64(getContext(), V);
        r64Var.t0 = new nib(r64Var);
        r64Var.u0 = new nib(r64Var);
        r64Var.v0 = new wb9(r64Var);
        r64Var.w0 = new wb9(r64Var);
        gn gnVar = new gn((View) r64Var);
        r64Var.y0 = gnVar;
        gn gnVar2 = new gn((View) r64Var);
        r64Var.z0 = gnVar2;
        r64Var.B0 = 1.0f;
        r64Var.s0 = cvaVar;
        gnVar2.e(true, 1.0f);
        gnVar.e(true, 1.0f);
        ArrayList arrayList = dy6.d0(njc.t0).h;
        wb9 wb9Var = r64Var.v0;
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
        bd9 b = bd9.b(str);
        r64Var.x0 = b;
        wb9Var.e(b);
        r64Var.k();
        r64Var.setDelegate(this);
        s48Var.addView(r64Var);
        W();
        if (z) {
            u0(r64Var);
            x0(r64Var, true);
        }
        return r64Var;
    }

    public final nx9 d0(String str, boolean z) {
        float f;
        this.P1 = true;
        this.R1 = true;
        h0();
        s48 s48Var = this.r0;
        int measuredWidth = s48Var.getMeasuredWidth();
        s48Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.r1;
        }
        float floor = (float) Math.floor(0.43f * f);
        cva cvaVar = new cva(floor, floor);
        nx9 nx9Var = new nx9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - bm.M(16.0f), (cvaVar.b / 2.0f) + bm.M(72.0f)), cvaVar, str);
        nx9Var.setDelegate(this);
        s48Var.addView(nx9Var);
        W();
        if (z) {
            u0(nx9Var);
            post(new c48(this, nx9Var, (byte) 0));
        }
        this.R1 = false;
        return nx9Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.Q1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zt6 zt6Var;
        int i = 0;
        if ((view == this.o0 || view == this.p0 || view == this.r0 || view == this.q0) && (zt6Var = this.f0) != null) {
            canvas.save();
            if (!this.n0) {
                i = bm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = zt6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * zt6Var.e)) / zt6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * zt6Var.f)) / zt6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - bm.M(48.0f))) - scaleY) / 2.0f) + bm.M(8.0f) + i + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final p48 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        zt6 zt6Var = this.f0;
        if (zt6Var != null) {
            f = -(zt6Var.k + zt6Var.d);
            f2 = 0.75f / zt6Var.c;
        } else {
            f = 0.0f;
        }
        n46 n46Var = new n46(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        ?? hcbVar = new hcb(context, n46Var.a, n46Var.c, n46Var.b, new cva(floor, floor), document, obj);
        boolean C4 = pa7.C4(document);
        ImageReceiver imageReceiver = hcbVar.z0;
        if (C4) {
            imageReceiver.p1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.m0(12);
        hcbVar.setDelegate(this);
        this.r0.addView(hcbVar);
        W();
        return hcbVar;
    }

    public final gub f0(boolean z) {
        cva paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        gub gubVar = new gub(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.a1, this.l0);
        float f = paintingSize.a / 9.0f;
        a48 a48Var = new a48(this, (byte) 0);
        gubVar.y0 = (int) (0.5f * f);
        gubVar.z0 = (int) (f * 2.0f);
        gubVar.A0 = a48Var;
        float f2 = K0.x;
        s48 s48Var = this.r0;
        if (f2 == s48Var.getMeasuredWidth() / 2.0f) {
            gubVar.setStickyX(2);
        }
        if (K0.y == s48Var.getMeasuredHeight() / 2.0f) {
            gubVar.setStickyY(2);
        }
        gubVar.setDelegate(this);
        gubVar.setMaxWidth(this.r1 - bm.M(32.0f));
        int i = this.f1;
        gubVar.setTypeface(ue8.e(i).j);
        gubVar.setType(ue8.e(i).h);
        s48Var.addView(gubVar, k1f.c(-2.0f, -2));
        W();
        zt6 zt6Var = this.f0;
        if (zt6Var != null) {
            gubVar.j(1.0f / zt6Var.c);
            gubVar.f(-(zt6Var.k + zt6Var.d));
        }
        if (z) {
            u0(gubVar);
            gubVar.q();
            x0(gubVar, false);
            gubVar.getFocusedView().requestFocus();
            bm.H3(gubVar.getFocusedView());
            this.k0 = true;
            int i2 = ue8.e(i).g;
            f38 f38Var = this.L0;
            f38Var.d(i2, true);
            f38Var.setOutlineType(ue8.e(i).h);
        }
        return gubVar;
    }

    public final d6d g0(a6d a6dVar) {
        int measuredWidth;
        int i;
        this.P1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        s48 s48Var = this.r0;
        if (s48Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.r1;
        } else {
            measuredWidth = s48Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - bm.M(58.0f);
        d6d d6dVar = new d6d(getContext(), K0, this.f1, a6dVar, f / 240.0f, M);
        if (K0.x == s48Var.getMeasuredWidth() / 2.0f) {
            d6dVar.setStickyX(2);
        }
        if (K0.y == s48Var.getMeasuredHeight() / 2.0f) {
            d6dVar.setStickyY(2);
        }
        vob vobVar = this.a1;
        if (vobVar != null && (i = vobVar.a) != -47814) {
            d6dVar.setColor(i);
        }
        d6dVar.setDelegate(this);
        d6dVar.setMaxWidth(M);
        s48Var.addView(d6dVar, k1f.c(-2.0f, -2));
        W();
        zt6 zt6Var = this.f0;
        if (zt6Var != null) {
            d6dVar.j(1.0f / zt6Var.c);
            d6dVar.f(-(zt6Var.k + zt6Var.d));
        }
        return d6dVar;
    }

    public int getAdditionalBottom() {
        return bm.M(24.0f);
    }

    public int getAdditionalTop() {
        return bm.M(48.0f);
    }

    public Bitmap getBlurBitmap() {
        return this.o0.c(true, false);
    }

    public View getBottomLayout() {
        return this.t0;
    }

    public View getCancelView() {
        return this.a0;
    }

    public float getCropRotation() {
        zt6 zt6Var = this.f0;
        if (zt6Var != null) {
            return zt6Var.d + zt6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.b0;
    }

    public View getEntitiesView() {
        return this.r0;
    }

    public long getLcm() {
        return this.G0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        bn[] bnVarArr;
        s48 s48Var = this.r0;
        int childCount = s48Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = s48Var.getChildAt(i);
            if (childAt instanceof hcb) {
                TLRPC.Document sticker = ((hcb) childAt).getSticker();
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
            } else if (childAt instanceof gub) {
                CharSequence text = ((gub) childAt).getText();
                if ((text instanceof Spanned) && (bnVarArr = (bn[]) ((Spanned) text).getSpans(0, text.length(), bn.class)) != null) {
                    for (bn bnVar : bnVarArr) {
                        if (bnVar != null) {
                            TLRPC.Document document = bnVar.document;
                            if (document == null) {
                                document = qm.e(this.f1, bnVar.getDocumentId());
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
        return Arrays.asList(this.o0, this.p0, this.r0, this.q0);
    }

    public View getRenderInputView() {
        return this.p0;
    }

    public si9 getRenderView() {
        return this.o0;
    }

    public r64 getSelectedEntity() {
        return this.j0;
    }

    public View getSelectionEntitiesView() {
        return this.q0;
    }

    public View getTextDimView() {
        return this.x0;
    }

    public View getTopLayout() {
        return this.s0;
    }

    public View getWeightChooserView() {
        return this.D0;
    }

    @Override
    public final boolean h(MotionEvent motionEvent) {
        if (this.Q1) {
            return false;
        }
        if (this.j0 != null) {
            x0(null, true);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(x, y);
        this.o0.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        int i = 0;
        while (true) {
            s48 s48Var = this.r0;
            if (i < s48Var.getChildCount()) {
                View childAt = s48Var.getChildAt(i);
                if (childAt instanceof nx9) {
                    if (this.j0 == childAt) {
                        w0();
                    }
                    childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(t63.h).withEndAction(new c48(this, (nx9) childAt, (byte) 1)).start();
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean i(r64 r64Var) {
        return x0(r64Var, true);
    }

    public abstract void i0();

    public final z97 j0() {
        int i = 0;
        while (true) {
            s48 s48Var = this.r0;
            if (i < s48Var.getChildCount()) {
                View childAt = s48Var.getChildAt(i);
                if (childAt instanceof z97) {
                    return (z97) childAt;
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final android.graphics.Bitmap k0(java.util.ArrayList r38, boolean r39, boolean r40, boolean r41, boolean r42, defpackage.pgb r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y48.k0(java.util.ArrayList, boolean, boolean, boolean, boolean, pgb):android.graphics.Bitmap");
    }

    public final boolean l0() {
        if (!this.d0.a() && !this.P1) {
            return false;
        }
        return true;
    }

    public final void m0(boolean z) {
        if (this.U1) {
            D0(0);
        }
        if (z) {
            a54 a54Var = this.T1;
            if (a54Var != null && a54Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.T1.getMeasuredHeight());
                ofFloat.addUpdateListener(new r38(this, (byte) 0));
                this.W1 = true;
                ofFloat.addListener(new l48(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
                return;
            }
            n0();
        }
    }

    public final void n0() {
        a54 a54Var;
        if (!this.U1 && (a54Var = this.T1) != null && a54Var.getVisibility() != 8) {
            this.T1.setVisibility(8);
        }
        int i = this.X1;
        this.X1 = 0;
        if (i != 0) {
            this.o1.a();
        }
    }

    @Override
    public final boolean o() {
        return !(this.j0 instanceof z97);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        qd1 qd1Var = this.K1;
        if (qd1Var != null) {
            qd1Var.f(null);
            rd1 rd1Var = qd1Var.c;
            if (rd1Var != null) {
                rd1Var.e();
                qd1Var.c = null;
            }
            qd1Var.a.j(false);
        }
        this.M1.j(false);
        nc9 nc9Var = this.z1;
        if (nc9Var != null) {
            bm.E2(nc9Var);
            this.z1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ld1 ld1Var;
        this.g0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = bm.q.y;
        a.getCurrentActionBarHeight();
        getAdditionalTop();
        getAdditionalBottom();
        Bitmap bitmap = this.c0;
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        } else {
            a.getCurrentActionBarHeight();
        }
        float f = this.h0.a;
        r64 r64Var = this.j0;
        if (r64Var != null) {
            r64Var.m();
        }
        measureChild(this.t0, i, i2);
        measureChild(this.D0, i, i2);
        measureChild(this.v0, i, i2);
        qd1 qd1Var = this.K1;
        if (qd1Var != null && (ld1Var = qd1Var.e) != null) {
            ld1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.u0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.X1 - this.m1.getPaddingUnderContainer(), J()), 1073741824));
        FrameLayout frameLayout = this.s0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), bm.M(12.0f), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.g0 = false;
        if (bm.M(20.0f) >= 0 && !this.U1 && !this.W1) {
            this.g0 = true;
            n0();
            this.g0 = false;
        }
        if (bm.M(20.0f) >= 0) {
            return;
        }
        n0();
    }

    @Override
    public final boolean p() {
        return !this.k0;
    }

    public final void p0(ue8 ue8Var, Integer num) {
        ue8Var.h(num.intValue(), true);
        ue8Var.g();
        setNewColor(num.intValue());
        this.W0.setSelectedColorIndex(ue8Var.d());
        this.t1 = null;
    }

    public final void q0(Integer num) {
        setNewColor(num.intValue());
        C0(false);
    }

    public final boolean r0() {
        if (this.C1) {
            if (this.z1.getReactionsWindow() != null && !this.z1.getReactionsWindow().r) {
                this.z1.b();
                return true;
            }
            I0(false);
            return true;
        } else if (this.b1) {
            C0(false);
            return true;
        } else if (this.U1) {
            m0(true);
            return true;
        } else if (!this.k0) {
            return false;
        } else {
            if (this.m0) {
                this.m0 = false;
                this.o1.b(true);
                return false;
            }
            x0(null, true);
            return true;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.g0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(e21 e21Var) {
        boolean z = e21Var instanceof y11;
        b58 b58Var = this.D0;
        if (!z && !(e21Var instanceof a21)) {
            b58Var.b(0.05f, 1.0f);
        } else {
            b58Var.b(0.4f, 1.75f);
        }
        b58Var.setDrawCenter(!(e21Var instanceof d21));
        r48 r48Var = this.o0;
        if (r48Var.getCurrentBrush() instanceof d21) {
            this.C0 = true;
        }
        r48Var.setBrush(e21Var);
        vob vobVar = this.a1;
        int i = vobVar.a;
        vobVar.a = ue8.e(this.f1).c();
        vobVar.c = this.E0.get();
        y0(vobVar, Integer.valueOf(i), false);
        this.p0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurManager(bn0 bn0Var) {
        this.E1 = bn0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.Q1 != z) {
            this.Q1 = z;
            if (z) {
                x0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            s48 s48Var = this.r0;
            if (i < s48Var.getChildCount()) {
                View childAt = s48Var.getChildAt(i);
                if (childAt instanceof hcb) {
                    ImageReceiver imageReceiver = ((hcb) childAt).z0;
                    ia9 y = imageReceiver.y();
                    imageReceiver.m();
                    if (y != null) {
                        y.J(Math.round(((((float) j) % ((float) y.n())) / ((float) y.n())) * y.e[0]), true, false);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setHasAudio(boolean z) {
        if (z != this.y1) {
            this.y1 = z;
            W();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.l1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.k1 = runnable;
    }

    @Override
    public final void t() {
        if (!this.V1 && !this.U1) {
            this.P1 = true;
            f0(true);
            return;
        }
        if (this.U1) {
            r64 r64Var = this.j0;
            if (r64Var instanceof gub) {
                this.o1.e = true;
                bm.H3(((gub) r64Var).getEditText());
            }
        }
        D0(!this.U1 ? 1 : 0);
    }

    public final void t0() {
        int i = this.y0;
        L0(1);
        postDelayed(new lm6(this, (byte) 14), 350L);
        m48 m48Var = new m48(this, getContext(), this.g1, i);
        this.O1 = m48Var;
        fkb fkbVar = this.m1;
        Objects.requireNonNull(fkbVar);
        m48Var.s1 = new sx4(fkbVar, (byte) 28);
        boolean[] zArr = {true};
        m48Var.setOnDismissListener(new w36(this, zArr, i, (byte) 1));
        m48Var.u1 = new b48(this);
        m48Var.E0(new r(this, zArr, m48Var, (byte) 2));
        m48Var.show();
        s0(true);
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        View view;
        View view2 = (View) this.o0.getParent();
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

    public final void u0(r64 r64Var) {
        this.d0.b(r64Var.getUUID(), new z38(this, r64Var, (byte) 0));
    }

    @Override
    public final void updateColors() {
        this.e1.setColor(-15132391);
    }

    @Override
    public final int[] v(r64 r64Var) {
        int[] iArr = this.S1;
        iArr[0] = (int) r64Var.getPosition().x;
        iArr[1] = (int) r64Var.getPosition().y;
        return iArr;
    }

    public final void v0(r64 r64Var) {
        r64 r64Var2 = this.j0;
        if (r64Var == r64Var2 && r64Var2 != null) {
            r64Var2.l(r64Var2.o0, false);
            w0();
            if (r64Var instanceof gub) {
                ValueAnimator valueAnimator = this.B0;
                if (valueAnimator != null && this.z0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.r0.removeView(r64Var);
        W();
        if (r64Var != null) {
            UUID uuid = r64Var.getUUID();
            rhc rhcVar = this.d0;
            rhcVar.b.remove(uuid);
            rhcVar.c.remove(uuid);
            bm.f3(new psb(rhcVar, (byte) 24));
        }
        b58 b58Var = this.D0;
        cv4 cv4Var = this.E0;
        b58Var.setValueOverride(cv4Var);
        b58Var.setShowPreview(true);
        float f = cv4Var.get();
        vob vobVar = this.a1;
        vobVar.c = f;
        y0(vobVar, null, false);
        if (!this.R1 && (r64Var instanceof nx9)) {
            gkb gkbVar = ((kjb) this).e2;
            vjb vjbVar = gkbVar.Y0;
            if (vjbVar != null) {
                vjbVar.s(null, null, true);
            }
            kjb kjbVar = gkbVar.w1;
            if (kjbVar != null) {
                kjbVar.h0();
            }
            wjb wjbVar = gkbVar.d1;
            if (wjbVar != null) {
                wjbVar.setHasRoundVideo(false);
            }
            pgb pgbVar = gkbVar.L1;
            if (pgbVar != null) {
                File file = pgbVar.o0;
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                    pgbVar = gkbVar.L1;
                    pgbVar.o0 = null;
                }
                if (pgbVar.p0 != null) {
                    try {
                        new File(gkbVar.L1.p0).delete();
                    } catch (Exception unused2) {
                    }
                    gkbVar.L1.p0 = null;
                }
            }
        }
    }

    @Override
    public final ue8 w() {
        return ue8.e(this.f1);
    }

    public final void w0() {
        x0(null, true);
    }

    public final boolean x0(r64 r64Var, boolean z) {
        boolean z2;
        y0c y0cVar;
        y0c y0cVar2;
        nc9 nc9Var;
        int i;
        int i2;
        boolean z3 = r64Var instanceof gub;
        int i3 = 0;
        if (z3 && ((i2 = this.z0) != -1 ? i2 != 2 : this.y0 != 2)) {
            ValueAnimator valueAnimator = this.B0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.b1) {
                C0(false);
            }
            L0(2);
        }
        boolean z4 = true;
        if (z3 && z) {
            gub gubVar = (gub) r64Var;
            int gravity = gubVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            f38 f38Var = this.L0;
            f38Var.setAlignment(i);
            o38 typeface = gubVar.getTypeface();
            if (typeface != null) {
                f38Var.setTypeface(typeface.a);
            }
            f38Var.e(gubVar.getType(), true);
            this.u0.invalidate();
        }
        r64 r64Var2 = this.j0;
        if (r64Var2 != null) {
            if (r64Var2 == r64Var) {
                if (!r64Var.f0) {
                    if (r64Var instanceof pj6) {
                        pj6 pj6Var = (pj6) r64Var;
                        pj6Var.setType((pj6Var.getType() + 1) % pj6Var.getTypesCount());
                        return true;
                    } else if (r64Var instanceof d6d) {
                        d6d d6dVar = (d6d) r64Var;
                        d6dVar.setType((d6dVar.getType() + 1) % d6dVar.getTypesCount());
                        return true;
                    } else if (r64Var instanceof lc6) {
                        lc6 lc6Var = (lc6) r64Var;
                        ac6 ac6Var = lc6Var.s0;
                        if (ac6Var.e()) {
                            if (ac6Var.getPreviewType() == 0) {
                                i3 = 1;
                            }
                            ac6Var.setPreviewType(i3);
                            return true;
                        }
                        lc6Var.setType(lc6Var.getNextType());
                        return true;
                    } else if (!this.k0) {
                        if (r64Var instanceof gub) {
                            this.m0 = true;
                            i0();
                            return true;
                        } else if (r64Var instanceof zb9) {
                            zb9 zb9Var = (zb9) r64Var;
                            if (this.C1 && this.A1 == r64Var) {
                                zb9Var.q(true);
                                return true;
                            }
                            zb9 zb9Var2 = this.A1;
                            if (zb9Var2 != null && zb9Var2 != zb9Var && (nc9Var = this.z1) != null) {
                                nc9Var.animate().alpha(0.0f).setListener(new j48(nc9Var, (byte) 0));
                                this.z1 = null;
                                this.C1 = false;
                                this.B1 = 0.0f;
                            }
                            if (this.z1 == null) {
                                nc9 nc9Var2 = new nc9(2, this.f1, new yv0(new g83(), (byte) 2), getContext(), LaunchActivity.Q());
                                this.z1 = nc9Var2;
                                fn0 fn0Var = new fn0(this.E1, nc9Var2, 0, false);
                                this.z1.setPadding(0, bm.M(22.0f), 0, bm.M(22.0f));
                                this.m1.addView(this.z1, k1f.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                                Paint paint = new Paint(1);
                                paint.setColor(vo2.o(-16777216, 120));
                                this.z1.setDelegate(new k48(this, fn0Var, paint));
                                this.z1.m(null, null, true);
                            }
                            this.z1.setFragment(LaunchActivity.Q());
                            this.A1 = zb9Var;
                            I0(true);
                            return true;
                        } else {
                            G0(r64Var2);
                            return true;
                        }
                    } else if (r64Var2 instanceof gub) {
                        bm.H3(((gub) r64Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            r64Var2.l(r64Var2.o0, false);
            r64 r64Var3 = this.j0;
            if (r64Var3 instanceof gub) {
                ((gub) r64Var3).r();
                if (!z3) {
                    this.k0 = false;
                    bm.w1(((gub) this.j0).getFocusedView());
                    m0(false);
                }
            } else if ((r64Var3 instanceof nx9) && (y0cVar2 = ((kjb) this).e2.a1) != null) {
                y0cVar2.l(false);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        r64 r64Var4 = this.j0;
        this.j0 = r64Var;
        if ((r64Var4 instanceof gub) && TextUtils.isEmpty(((gub) r64Var4).getText()) && !(r64Var4 instanceof vd1)) {
            v0(r64Var4);
        }
        r64 r64Var5 = this.j0;
        if (r64Var4 != r64Var5 && (r64Var5 instanceof nx9) && (y0cVar = ((kjb) this).e2.a1) != null) {
            y0cVar.l(true);
        }
        r64 r64Var6 = this.j0;
        cv4 cv4Var = this.E0;
        vob vobVar = this.a1;
        b58 b58Var = this.D0;
        if (r64Var6 != null) {
            g48 g48Var = this.q0;
            r64Var6.o0 = g48Var;
            r64Var6.l(g48Var, true);
            r64 r64Var7 = this.j0;
            if (r64Var7 instanceof gub) {
                gub gubVar2 = (gub) r64Var7;
                gubVar2.getSwatch().c = vobVar.c;
                gubVar2.B0 = false;
                z0(gubVar2.getSwatch());
                setTextWeightRange(gubVar2);
                b58Var.setValueOverride(new a46(gubVar2, (int) (this.h0.a / 9.0f), (byte) 1));
                b58Var.setShowPreview(false);
            } else {
                b58Var.setValueOverride(cv4Var);
                b58Var.setShowPreview(true);
                vobVar.c = cv4Var.get();
                y0(vobVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.B0;
            if (valueAnimator2 != null && this.z0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.b1) {
                C0(false);
            }
            L0(0);
            b58Var.setValueOverride(cv4Var);
            b58Var.setShowPreview(true);
            vobVar.c = cv4Var.get();
            y0(vobVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(vob vobVar, Integer num, boolean z) {
        vob vobVar2 = this.a1;
        if (vobVar2 != vobVar) {
            vobVar2.a = vobVar.a;
            vobVar2.b = vobVar.b;
            vobVar2.c = vobVar.c;
            int i = this.f1;
            ue8.e(i).h(vobVar.a, true);
            ue8.e(i).j(vobVar.c);
        }
        int i2 = vobVar.a;
        r48 r48Var = this.o0;
        r48Var.setColor(i2);
        r48Var.setBrushSize(vobVar.c);
        int i3 = vobVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new q54(this, num, i3, (byte) 3));
            duration.start();
        } else {
            t48 t48Var = this.t0;
            if (t48Var != null) {
                t48Var.invalidate();
            }
        }
        r64 r64Var = this.j0;
        if (r64Var instanceof gub) {
            if (!this.J1) {
                ((gub) r64Var).setSwatch(new vob(vobVar.b, vobVar.c, vobVar.a));
            }
        } else if (z) {
            if (r64Var instanceof pj6) {
                ((pj6) r64Var).setColor(vobVar.a);
                ((pj6) this.j0).setType(3);
            } else if (r64Var instanceof d6d) {
                ((d6d) r64Var).setColor(vobVar.a);
                ((d6d) this.j0).setType(3);
            } else if (r64Var instanceof lc6) {
                ((lc6) r64Var).setColor(vobVar.a);
                ((lc6) this.j0).setType(0);
            }
        }
    }

    @Override
    public final void z() {
        H0(new a48(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(vob vobVar) {
        y0(vobVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
