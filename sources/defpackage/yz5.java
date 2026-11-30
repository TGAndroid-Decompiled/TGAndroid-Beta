package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.io.File;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Dictation.DictationAsr;
public abstract class yz5 extends kpa implements lx7, o44, hx7, ipa, ap7 {
    public float A0;
    public final zy5 A1;
    public cpa B0;
    public m8 B1;
    public q44 C0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout C1;
    public boolean D0;
    public Rect D1;
    public int E0;
    public Runnable E1;
    public final boolean F0;
    public final y88 F1;
    public final rz5 G0;
    public boolean G1;
    public final sb H0;
    public float H1;
    public final b6 I0;
    public boolean I1;
    public final sz5 J0;
    public final ic1 J1;
    public xpb K0;
    public mz5 K1;
    public final FrameLayout L0;
    public final jj3 L1;
    public final uz5 M0;
    public boolean M1;
    public final yc N0;
    public final lm N1;
    public final FrameLayout O0;
    public final Paint O1;
    public f7 P0;
    public final Paint P1;
    public int Q0;
    public jl0 Q1;
    public int R0;
    public final float[] R1;
    public float S0;
    public final int[] S1;
    public ValueAnimator T0;
    public x24 T1;
    public boolean U0;
    public boolean U1;
    public final dz7 V0;
    public boolean V1;
    public final e44 W0;
    public boolean W1;
    public ArrayList X0;
    public int X1;
    public final int Y0;
    public int Y1;
    public BigInteger Z0;
    public int Z1;
    public TextView a1;
    public int a2;
    public TextView b1;
    public boolean b2;
    public TextView c1;
    public final mx7 d1;
    public final jx7 e1;
    public final ux7 f1;
    public final ImageView g1;
    public final LinearLayout h1;
    public final TextView i1;
    public final TextView j1;
    public final zw7 k0;
    public final TextView k1;
    public final ex7 l0;
    public final Paint l1;
    public float m0;
    public final Paint m1;
    public final Bitmap n0;
    public float n1;
    public final Bitmap o0;
    public boolean o1;
    public final sbc p0;
    public hsa p1;
    public final ep3 q0;
    public final tz5 q1;
    public final jp6 r0;
    public final Paint r1;
    public float s0;
    public final Paint s1;
    public float t0;
    public final Paint t1;
    public float u0;
    public final yib u1;
    public float v0;
    public boolean v1;
    public float w0;
    public hsa w1;
    public float x0;
    public float x1;
    public float y0;
    public final Paint y1;
    public boolean z0;
    public final int z1;

    public yz5(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, jp6 jp6Var, yb8 yb8Var, final kqb kqbVar) {
        super(context, activity);
        ic1 ic1Var;
        boolean z;
        int i3;
        int i4;
        vv3[] vv3VarArr;
        mc1 mc1Var;
        ArrayList arrayList2 = arrayList;
        boolean z2 = false;
        this.Q0 = 0;
        this.R0 = -1;
        final he8 he8Var = (he8) this;
        this.W0 = new e44(he8Var, (byte) 10);
        byte b = 1;
        this.l1 = new Paint(1);
        this.m1 = new Paint(1);
        this.r1 = new Paint(1);
        this.s1 = new Paint(1);
        this.t1 = new Paint(1);
        yib yibVar = new yib(1.0f, 0.016773745f, -1);
        this.u1 = yibVar;
        this.y1 = new Paint(1);
        jj3 jj3Var = new jj3(he8Var, (byte) 15);
        this.L1 = jj3Var;
        this.M1 = false;
        this.N1 = new lm(350L, (View) this, t43.h);
        this.O1 = new Paint(1);
        Paint paint = new Paint(1);
        this.P1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.R1 = new float[2];
        this.S1 = new int[2];
        new i04(he8Var, (byte) 18);
        setDelegate(this);
        this.z1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        if (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.x(i) && ao3.h()) {
            ic1Var = new ic1(captionsVideoFile, jj3Var);
        } else {
            ic1Var = null;
        }
        this.J1 = ic1Var;
        if (ic1Var != null) {
            ic1Var.d = new ib5(he8Var, (byte) 20);
        }
        this.A1 = new kqb() {
            @Override
            public final boolean a() {
                return pqb.I.o();
            }

            @Override
            public final void b(float f, float f2, int i5, int i6) {
                pqb.q(f, f2, i5, i6);
            }

            @Override
            public final ColorFilter c() {
                return pqb.v3;
            }

            @Override
            public final Paint d(String str) {
                return pqb.T0(str);
            }

            @Override
            public final boolean e() {
                return kha.D0;
            }

            @Override
            public final int f(int i5) {
                return h(i5);
            }

            @Override
            public final boolean g() {
                return false;
            }

            @Override
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override
            public final int h(int i5) {
                if (i5 == pqb.G8) {
                    return -14145495;
                }
                if (i5 != pqb.E8) {
                    if (i5 == pqb.h5) {
                        return -14737633;
                    }
                    if (i5 == pqb.j5) {
                        return -592138;
                    }
                    if (i5 == pqb.r5) {
                        return -8553091;
                    }
                    if (i5 != pqb.zf) {
                        if (i5 == pqb.Cf) {
                            return -1610612736;
                        }
                        if (i5 == pqb.Ff || i5 == pqb.Jf || i5 == pqb.Ef) {
                            return -9539985;
                        }
                        if (i5 != pqb.G6) {
                            int i6 = pqb.Di;
                            if (i5 == i6) {
                                return -11754001;
                            }
                            if (i5 == pqb.i6) {
                                return 536870911;
                            }
                            if (i5 != pqb.wi && i5 != pqb.vi && i5 != pqb.xi) {
                                if (i5 == pqb.yi) {
                                    return 352321535;
                                }
                                if (i5 != pqb.Bf && i5 != i6) {
                                    if (i5 == pqb.Af) {
                                        return 780633991;
                                    }
                                    if (i5 == pqb.a7) {
                                        return -15921907;
                                    }
                                    if (i5 == pqb.m7) {
                                        return -12500671;
                                    }
                                    if (i5 == pqb.l7) {
                                        return -13133079;
                                    }
                                    if (i5 == pqb.n7) {
                                        return -1;
                                    }
                                    if (i5 == pqb.d6) {
                                        return -15198183;
                                    }
                                    if (i5 == pqb.d7) {
                                        return -16777216;
                                    }
                                    kqb kqbVar2 = kqb.this;
                                    if (kqbVar2 != null) {
                                        return kqbVar2.h(i5);
                                    }
                                    return pqb.w0(null, i5, false);
                                }
                                return -7895161;
                            }
                            return -1;
                        }
                        return -1;
                    }
                    return -16777216;
                }
                return -1;
            }

            @Override
            public final int j(int i5) {
                return h(i5);
            }

            @Override
            public final void i(int i5, int i6) {
            }
        };
        this.r0 = jp6Var;
        this.F0 = context instanceof BubbleActivity;
        y88 e = y88.e(i);
        this.F1 = e;
        e.i(0, true);
        yibVar.a = e.c();
        yibVar.c = e.i;
        ep3 ep3Var = new ep3("Paint", true);
        this.q0 = ep3Var;
        this.n0 = bitmap;
        this.o0 = bitmap2;
        this.Y0 = i2;
        sbc sbcVar = new sbc();
        this.p0 = sbcVar;
        byte b2 = 2;
        sbcVar.a = new b15(he8Var, (byte) 16);
        rz5 rz5Var = new rz5(he8Var, context, new kz7(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.G0 = rz5Var;
        rz5Var.setDelegate(new rn4(he8Var, yb8Var, false, (byte) 7));
        rz5Var.setUndoStore(sbcVar);
        rz5Var.setQueue(ep3Var);
        rz5Var.setVisibility(4);
        addView(rz5Var, que.e(-1, -1, 51));
        sb sbVar = new sb((byte) 19, context, he8Var);
        this.H0 = sbVar;
        sbVar.setVisibility(4);
        addView(sbVar, que.e(-1, -1, 51));
        byte b3 = 11;
        sz5 sz5Var = new sz5(he8Var, context, new hk4(he8Var, (byte) 11));
        this.J0 = sz5Var;
        addView(sz5Var);
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i5 = 0;
            mc1 mc1Var2 = null;
            while (i5 < size) {
                dhc dhcVar = (dhc) arrayList2.get(i5);
                byte b4 = dhcVar.a;
                if (b4 == 0) {
                    ?? e0 = e0(dhcVar.C, dhcVar.B, z2);
                    if ((dhcVar.b & 2) != 0) {
                        e0.r(z2);
                    }
                    ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                    layoutParams.width = dhcVar.q;
                    layoutParams.height = dhcVar.r;
                    i4 = size;
                    i3 = i5;
                    mc1Var = e0;
                } else if (b4 == b3) {
                    if (mc1Var2 != null) {
                        mc1Var2.u(dhcVar.V, dhcVar.W, dhcVar.j, dhcVar.X);
                        i3 = i5;
                        i4 = size;
                        i5 = i3 + 1;
                        arrayList2 = arrayList;
                        size = i4;
                        z2 = false;
                        b = 1;
                        b3 = 11;
                        b2 = 2;
                    } else {
                        mc1 c0 = c0();
                        c0.setType(dhcVar.b);
                        c0.setTypeface(dhcVar.n);
                        c0.setBaseFontSize(dhcVar.m);
                        w0(c0, dhcVar.p);
                        yib swatch = c0.getSwatch();
                        swatch.a = dhcVar.l;
                        c0.setSwatch(swatch);
                        i3 = i5;
                        c0.u(dhcVar.V, dhcVar.W, dhcVar.j, dhcVar.X);
                        i4 = size;
                        mc1 mc1Var3 = c0;
                        mc1Var2 = mc1Var3;
                        mc1Var = mc1Var3;
                    }
                } else {
                    i3 = i5;
                    if (b4 == b) {
                        ?? f0 = f0(false);
                        f0.setType(dhcVar.b);
                        f0.setTypeface(dhcVar.n);
                        f0.setBaseFontSize(dhcVar.m);
                        SpannableString spannableString = new SpannableString(dhcVar.j);
                        ArrayList arrayList3 = dhcVar.k;
                        int size2 = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList3.get(i6);
                            i6++;
                            chc chcVar = (chc) obj;
                            gm gmVar = new gm(chcVar.document_id, f0.getFontMetricsInt());
                            int i7 = chcVar.offset;
                            spannableString.setSpan(gmVar, i7, chcVar.length + i7, 33);
                            size = size;
                        }
                        i4 = size;
                        CharSequence m = yv3.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                        if ((m instanceof Spanned) && (vv3VarArr = (vv3[]) ((Spanned) m).getSpans(0, m.length(), vv3.class)) != null) {
                            for (vv3 vv3Var : vv3VarArr) {
                                vv3Var.b = 0.85f;
                            }
                        }
                        f0.setText(m);
                        w0(f0, dhcVar.p);
                        yib swatch2 = f0.getSwatch();
                        swatch2.a = dhcVar.l;
                        f0.setSwatch(swatch2);
                        mc1Var = f0;
                    } else {
                        i4 = size;
                        byte b5 = b2;
                        if (b4 == b5) {
                            ?? d0 = d0(dhcVar.j, false);
                            d0.D0 = false;
                            if ((dhcVar.b & b5) != 0) {
                                d0.r(false);
                            }
                            if ((dhcVar.b & 16) != 0) {
                                d0.t(false);
                            }
                            ViewGroup.LayoutParams layoutParams2 = d0.getLayoutParams();
                            layoutParams2.width = dhcVar.q;
                            layoutParams2.height = dhcVar.r;
                            mc1Var = d0;
                        } else {
                            i5 = i3 + 1;
                            arrayList2 = arrayList;
                            size = i4;
                            z2 = false;
                            b = 1;
                            b3 = 11;
                            b2 = 2;
                        }
                    }
                }
                mc1Var.setX((dhcVar.c * this.B0.a) - (((1.0f - dhcVar.v) * dhcVar.q) / 2.0f));
                mc1Var.setY((dhcVar.d * this.B0.b) - (((1.0f - dhcVar.v) * dhcVar.r) / 2.0f));
                mc1Var.setPosition(new PointF((dhcVar.q / 2.0f) + mc1Var.getX(), (dhcVar.r / 2.0f) + mc1Var.getY()));
                mc1Var.setScale(dhcVar.v);
                mc1Var.setRotation((float) (((-dhcVar.e) / 3.141592653589793d) * 180.0d));
                i5 = i3 + 1;
                arrayList2 = arrayList;
                size = i4;
                z2 = false;
                b = 1;
                b3 = 11;
                b2 = 2;
            }
        }
        this.J0.setVisibility(4);
        b6 b6Var = new b6(context, (byte) 18);
        this.I0 = b6Var;
        addView(b6Var);
        ?? frameLayout = new FrameLayout(context);
        this.L0 = frameLayout;
        frameLayout.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(frameLayout, que.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.g1 = imageView;
        imageView.setImageResource(2131232550);
        imageView.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
        imageView.setBackground(pqb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b6 = r2;
                he8 he8Var2 = he8Var;
                switch (b6) {
                    case 0:
                        rz5 rz5Var2 = he8Var2.G0;
                        if (rz5Var2 != null && (rz5Var2.getCurrentBrush() instanceof v01)) {
                            rz5Var2.b();
                            he8Var2.d1.setSelectedIndex(1);
                            he8Var2.s((w01) w01.a.get(0));
                            return;
                        }
                        he8Var2.p0.c();
                        return;
                    case 1:
                        rz5 rz5Var3 = he8Var2.G0;
                        sbc sbcVar2 = he8Var2.p0;
                        if (sbcVar2.a()) {
                            if (rz5Var3 != null && (rz5Var3.getCurrentBrush() instanceof v01)) {
                                rz5Var3.b();
                                he8Var2.d1.setSelectedIndex(1);
                                he8Var2.s((w01) w01.a.get(0));
                            }
                            rz5Var3.a();
                            sbcVar2.c.clear();
                            sbcVar2.b.clear();
                            gl.d3(new l1c(sbcVar2, (byte) 8));
                            he8Var2.J0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        q44 q44Var = he8Var2.C0;
                        if (q44Var instanceof hob) {
                            gl.u1(((hob) q44Var).getFocusedView());
                        }
                        if (he8Var2.U1) {
                            he8Var2.i0(false);
                        }
                        he8Var2.s0(he8Var2.C0);
                        he8Var2.t0(null, true);
                        return;
                    default:
                        he8Var2.t0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, que.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(pqb.f0(822083583, 7, -1));
        linearLayout.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(sc6.M0(2131746986, null));
        linearLayout.addView(me4.k(context, 2131232551), que.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, que.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new x00((byte) 8));
        frameLayout.addView(linearLayout, que.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.i1 = textView2;
        textView2.setBackground(pqb.f0(822083583, 7, -1));
        textView2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        textView2.setText(sc6.M0(2131746998, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(gl.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b6 = r2;
                he8 he8Var2 = he8Var;
                switch (b6) {
                    case 0:
                        rz5 rz5Var2 = he8Var2.G0;
                        if (rz5Var2 != null && (rz5Var2.getCurrentBrush() instanceof v01)) {
                            rz5Var2.b();
                            he8Var2.d1.setSelectedIndex(1);
                            he8Var2.s((w01) w01.a.get(0));
                            return;
                        }
                        he8Var2.p0.c();
                        return;
                    case 1:
                        rz5 rz5Var3 = he8Var2.G0;
                        sbc sbcVar2 = he8Var2.p0;
                        if (sbcVar2.a()) {
                            if (rz5Var3 != null && (rz5Var3.getCurrentBrush() instanceof v01)) {
                                rz5Var3.b();
                                he8Var2.d1.setSelectedIndex(1);
                                he8Var2.s((w01) w01.a.get(0));
                            }
                            rz5Var3.a();
                            sbcVar2.c.clear();
                            sbcVar2.b.clear();
                            gl.d3(new l1c(sbcVar2, (byte) 8));
                            he8Var2.J0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        q44 q44Var = he8Var2.C0;
                        if (q44Var instanceof hob) {
                            gl.u1(((hob) q44Var).getFocusedView());
                        }
                        if (he8Var2.U1) {
                            he8Var2.i0(false);
                        }
                        he8Var2.s0(he8Var2.C0);
                        he8Var2.t0(null, true);
                        return;
                    default:
                        he8Var2.t0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = km8.l(frameLayout, textView2, que.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.j1 = l;
        l.setBackground(pqb.f0(822083583, 7, -1));
        l.setText(sc6.M0(2131752058, null));
        l.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(gl.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b6 = r2;
                he8 he8Var2 = he8Var;
                switch (b6) {
                    case 0:
                        rz5 rz5Var2 = he8Var2.G0;
                        if (rz5Var2 != null && (rz5Var2.getCurrentBrush() instanceof v01)) {
                            rz5Var2.b();
                            he8Var2.d1.setSelectedIndex(1);
                            he8Var2.s((w01) w01.a.get(0));
                            return;
                        }
                        he8Var2.p0.c();
                        return;
                    case 1:
                        rz5 rz5Var3 = he8Var2.G0;
                        sbc sbcVar2 = he8Var2.p0;
                        if (sbcVar2.a()) {
                            if (rz5Var3 != null && (rz5Var3.getCurrentBrush() instanceof v01)) {
                                rz5Var3.b();
                                he8Var2.d1.setSelectedIndex(1);
                                he8Var2.s((w01) w01.a.get(0));
                            }
                            rz5Var3.a();
                            sbcVar2.c.clear();
                            sbcVar2.b.clear();
                            gl.d3(new l1c(sbcVar2, (byte) 8));
                            he8Var2.J0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        q44 q44Var = he8Var2.C0;
                        if (q44Var instanceof hob) {
                            gl.u1(((hob) q44Var).getFocusedView());
                        }
                        if (he8Var2.U1) {
                            he8Var2.i0(false);
                        }
                        he8Var2.s0(he8Var2.C0);
                        he8Var2.t0(null, true);
                        return;
                    default:
                        he8Var2.t0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = km8.l(frameLayout, l, que.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.k1 = l2;
        l2.setBackground(pqb.f0(822083583, 7, -1));
        l2.setText(sc6.M0(2131751311, null));
        l2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(gl.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b6 = r2;
                he8 he8Var2 = he8Var;
                switch (b6) {
                    case 0:
                        rz5 rz5Var2 = he8Var2.G0;
                        if (rz5Var2 != null && (rz5Var2.getCurrentBrush() instanceof v01)) {
                            rz5Var2.b();
                            he8Var2.d1.setSelectedIndex(1);
                            he8Var2.s((w01) w01.a.get(0));
                            return;
                        }
                        he8Var2.p0.c();
                        return;
                    case 1:
                        rz5 rz5Var3 = he8Var2.G0;
                        sbc sbcVar2 = he8Var2.p0;
                        if (sbcVar2.a()) {
                            if (rz5Var3 != null && (rz5Var3.getCurrentBrush() instanceof v01)) {
                                rz5Var3.b();
                                he8Var2.d1.setSelectedIndex(1);
                                he8Var2.s((w01) w01.a.get(0));
                            }
                            rz5Var3.a();
                            sbcVar2.c.clear();
                            sbcVar2.b.clear();
                            gl.d3(new l1c(sbcVar2, (byte) 8));
                            he8Var2.J0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        q44 q44Var = he8Var2.C0;
                        if (q44Var instanceof hob) {
                            gl.u1(((hob) q44Var).getFocusedView());
                        }
                        if (he8Var2.U1) {
                            he8Var2.i0(false);
                        }
                        he8Var2.s0(he8Var2.C0);
                        he8Var2.t0(null, true);
                        return;
                    default:
                        he8Var2.t0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, que.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        uz5 uz5Var = new uz5(he8Var, context);
        this.M0 = uz5Var;
        uz5Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), 0);
        uz5Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(uz5Var, que.e(-1, 104, 80));
        if (bitmap2 != null) {
            z = true;
        } else {
            z = false;
        }
        mx7 mx7Var = new mx7(context, z);
        this.d1 = mx7Var;
        mx7Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        mx7Var.setDelegate(this);
        mx7Var.setSelectedIndex(1);
        uz5Var.addView(mx7Var, que.c(48.0f, -1));
        jx7 jx7Var = new jx7(context);
        this.e1 = jx7Var;
        jx7Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        jx7Var.setVisibility(8);
        jx7Var.setDelegate(this);
        jx7Var.setAlignment(y88.e(i).g);
        uz5Var.addView(jx7Var, que.c(48.0f, -1));
        yc ycVar = new yc(he8Var, context);
        this.N0 = ycVar;
        addView(ycVar, que.c(-1.0f, -1));
        ux7 ux7Var = new ux7(context);
        this.f1 = ux7Var;
        ux7Var.setVisibility(8);
        ux7Var.setOnItemClickListener(new wh4(he8Var, (byte) 7));
        jx7Var.setTypefaceListView(ux7Var);
        ycVar.addView(ux7Var, que.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.l1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.l1.setColor(1728053247);
        this.l1.setStrokeWidth(Math.max(2, gl.M(1.0f)));
        this.m1.setColor(pqb.v0(pqb.G8, this.A1));
        tz5 tz5Var = new tz5(he8Var, context);
        this.q1 = tz5Var;
        tz5Var.setVisibility(8);
        tz5Var.setColorPalette(y88.e(i));
        tz5Var.setColorListener(new bz5(he8Var, (byte) 0));
        uz5Var.addView(tz5Var, que.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        zw7 zw7Var = new zw7(context);
        this.k0 = zw7Var;
        zw7Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        zw7Var.setBackground(pqb.f0(1090519039, 1, -1));
        uz5Var.addView(zw7Var, que.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        ex7 ex7Var = new ex7(context);
        this.l0 = ex7Var;
        ex7Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        ex7Var.setBackground(pqb.f0(1090519039, 1, -1));
        ex7Var.setOnClickListener(new ix4(he8Var, context, bitmap2, (byte) 5));
        uz5Var.addView(ex7Var, que.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        dz7 dz7Var = new dz7(context);
        this.V0 = dz7Var;
        dz7Var.setColorSwatch(this.u1);
        dz7Var.setRenderView(this.G0);
        dz7Var.setValueOverride(this.W0);
        this.u1.c = this.W0.get();
        dz7Var.setOnUpdate(new rl3(he8Var, i, (byte) 17));
        addView(dz7Var, que.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.O0 = frameLayout2;
        addView(frameLayout2, que.c(-1.0f, -1));
        this.t1.setStyle(style);
        this.t1.setStrokeWidth(gl.M(2.0f));
        u0(this.u1, null);
        s((w01) w01.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = gl.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), gl.M(100.0f), (int) (point.y * 0.65d))));
        }
    }

    public ViewGroup getBarView() {
        if (this.Q0 == 2) {
            return this.e1;
        }
        return this.d1;
    }

    private int getFrameRotation() {
        int i = this.Y0;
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

    private cpa getPaintingSize() {
        int i;
        cpa cpaVar = this.B0;
        if (cpaVar != null) {
            return cpaVar;
        }
        Bitmap bitmap = this.n0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = kha.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        cpa cpaVar2 = new cpa(width, height);
        float f = i;
        cpaVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        cpaVar2.b = floor;
        if (floor > f) {
            cpaVar2.b = f;
            cpaVar2.a = (float) Math.floor((f * width) / height);
        }
        this.B0 = cpaVar2;
        return cpaVar2;
    }

    public void setNewColor(int i) {
        yib yibVar = this.u1;
        int i2 = yibVar.a;
        yibVar.a = i;
        u0(yibVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new bn(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.E0 = i;
        q44 q44Var = this.C0;
        if (q44Var instanceof hob) {
            ((hob) q44Var).setType(i);
        }
        y88 e = y88.e(this.z1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.e1.setOutlineType(i);
    }

    public void setTextWeightRange(q44 q44Var) {
        boolean z = q44Var instanceof mc1;
        dz7 dz7Var = this.V0;
        if (z) {
            dz7Var.b(0.3f, 1.1f);
        } else {
            dz7Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        f7 f7Var = new f7(this, context);
        this.P0 = f7Var;
        f7Var.setClipToPadding(false);
        this.P0.setOrientation(0);
        this.M0.addView(this.P0, que.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a1 = textView;
        textView.setText(sc6.M0(2131746996, null).toUpperCase());
        TextView textView2 = this.a1;
        int i = pqb.i6;
        zy5 zy5Var = this.A1;
        nrb.R(textView2, pqb.f0(pqb.v0(i, zy5Var), 7, -1), null, nrb.M(i), zy5Var);
        this.a1.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        this.a1.setTextColor(-1);
        this.a1.setTextSize(1, 14.0f);
        this.a1.setGravity(1);
        this.a1.setTypeface(gl.o());
        this.a1.setSingleLine();
        this.a1.setOnClickListener(new yy5(this, (byte) 0));
        this.P0.addView(this.a1, que.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.b1 = textView3;
        textView3.setText(sc6.M0(2131746995, null).toUpperCase());
        nrb.R(this.b1, pqb.f0(pqb.v0(i, zy5Var), 7, -1), null, nrb.M(i), zy5Var);
        this.b1.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        this.b1.setOnClickListener(new yy5(this, (byte) 1));
        this.b1.setTextColor(-1);
        this.b1.setTextSize(1, 14.0f);
        this.b1.setGravity(1);
        this.b1.setTypeface(gl.o());
        this.b1.setAlpha(0.6f);
        this.b1.setSingleLine();
        this.P0.addView(this.b1, que.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.c1 = textView4;
        textView4.setText(sc6.M0(2131746994, null).toUpperCase());
        nrb.R(this.c1, pqb.f0(pqb.v0(i, zy5Var), 7, -1), null, nrb.M(i), zy5Var);
        this.c1.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        this.c1.setTextColor(-1);
        this.c1.setTextSize(1, 14.0f);
        this.c1.setGravity(1);
        this.c1.setTypeface(gl.o());
        this.c1.setAlpha(0.6f);
        this.c1.setSingleLine();
        this.c1.setOnClickListener(new yy5(this, (byte) 4));
        this.P0.addView(this.c1, que.l(1.0f, 0, -2));
    }

    public static void w0(hob hobVar, int i) {
        int i2;
        hobVar.setAlign(i);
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
        hobVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = sc6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        hobVar.getEditText().setTextAlignment(i3);
    }

    @Override
    public final void A(q44 q44Var) {
        int[] h0 = h0(q44Var);
        A0(new jz5(this, q44Var, (byte) 2), this, 51, h0[0], h0[1] - gl.M(32.0f));
    }

    public final void A0(Runnable runnable, yz5 yz5Var, int i, int i2, int i3) {
        m8 m8Var = this.B1;
        if (m8Var != null && m8Var.isShowing()) {
            this.B1.d(true);
            return;
        }
        if (this.C1 == null) {
            this.D1 = new Rect();
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), this.A1);
            this.C1 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(true);
            this.C1.setBackgroundColor(-14145495);
            this.C1.setOnTouchListener(new a7(this, (byte) 8));
            this.C1.setDispatchKeyEventListener(new fz5(this));
            this.C1.setShownFromBottom(true);
        }
        this.C1.d();
        runnable.run();
        if (this.B1 == null) {
            m8 m8Var2 = new m8(this.C1, -2, -2);
            this.B1 = m8Var2;
            m8Var2.b = true;
            m8Var2.setAnimationStyle(2131755191);
            this.B1.setOutsideTouchable(true);
            this.B1.setClippingEnabled(true);
            this.B1.setInputMethodMode(2);
            this.B1.setSoftInputMode(0);
            this.B1.getContentView().setFocusableInTouchMode(true);
            this.B1.setOnDismissListener(new x6(this, (byte) 5));
        }
        this.C1.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE));
        this.B1.setFocusable(true);
        this.B1.showAtLocation(yz5Var, i, i2 - (this.C1.getMeasuredWidth() / 2), i3 - this.C1.getMeasuredHeight());
        m8.i(this.C1);
    }

    public final void B0(boolean z) {
        float f;
        if (this.o1 != z) {
            this.o1 = z;
            hsa hsaVar = this.p1;
            if (hsaVar != null) {
                hsaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            hsa hsaVar2 = new hsa(new tl4(f));
            this.p1 = hsaVar2;
            isa isaVar = new isa();
            if (!z) {
                f2 = 0.0f;
            }
            isaVar.i = f2;
            isaVar.b(1250.0f);
            isaVar.a(1.0f);
            hsaVar2.m = isaVar;
            if (z) {
                ux7 ux7Var = this.f1;
                ux7Var.setAlpha(0.0f);
                ux7Var.setVisibility(0);
            }
            this.p1.b(new h10(this, (byte) 6));
            this.p1.a(new gz5(this, z, (byte) 0));
            this.p1.h();
        }
    }

    public final void C0() {
        ic1 ic1Var = this.J1;
        if (ic1Var != null) {
            ic1Var.b.c();
            ce4 ce4Var = ic1Var.c;
            if (ce4Var != null) {
                ce4Var.f = null;
                w21 w21Var = (w21) ce4Var.g;
                if (w21Var != null) {
                    w21Var.b();
                    ce4Var.g = null;
                }
                ic1Var.c = null;
            }
        }
        this.G0.h();
        this.J0.setVisibility(8);
        this.I0.setVisibility(8);
        this.q0.postRunnable(new tm3((byte) 20));
    }

    @Override
    public final void D() {
        B0(true);
    }

    public final PointF D0(q44 q44Var) {
        float f = 200.0f;
        jp6 jp6Var = this.r0;
        if (jp6Var != null) {
            f = 200.0f / jp6Var.c;
        }
        if (q44Var != null) {
            PointF position = q44Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = 100.0f;
        if (jp6Var != null) {
            f2 = 100.0f / jp6Var.c;
        }
        PointF b0 = b0();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                sz5 sz5Var = this.J0;
                if (i >= sz5Var.getChildCount()) {
                    break;
                }
                View childAt = sz5Var.getChildAt(i);
                if (childAt instanceof q44) {
                    PointF position2 = ((q44) childAt).getPosition();
                    if (((float) Math.sqrt(Math.pow(position2.y - b0.y, 2.0d) + Math.pow(position2.x - b0.x, 2.0d))) < f2) {
                        z = true;
                    }
                }
                i++;
            }
            if (!z) {
                return b0;
            }
            b0 = new PointF(b0.x + f, b0.y + f);
        }
    }

    public final void E0(int i) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        boolean z;
        if (this.Q0 != i && this.R0 != i) {
            ValueAnimator valueAnimator = this.T0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.Q0;
            ViewGroup viewGroup3 = this.e1;
            ViewGroup viewGroup4 = this.d1;
            if (i2 == 0) {
                viewGroup = viewGroup4;
            } else if (i2 == 2) {
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            this.R0 = i;
            if (i == 0) {
                viewGroup2 = viewGroup4;
            } else if (i == 2) {
                viewGroup2 = viewGroup3;
            } else {
                viewGroup2 = null;
            }
            int i3 = this.z1;
            y88 e = y88.e(i3);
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
            int c = y88.e(i3).c();
            yib yibVar = this.u1;
            yibVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.I1 = z2;
            u0(yibVar, null);
            this.I1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.T0 = duration;
            duration.setInterpolator(t43.f);
            this.T0.addUpdateListener(new mk(this, viewGroup, viewGroup2, (byte) 2));
            this.T0.addListener(new gq1(this, viewGroup, viewGroup2, i, (byte) 3));
            this.T0.start();
        }
    }

    public final void F0() {
        int i = 0;
        while (true) {
            sz5 sz5Var = this.J0;
            if (i < sz5Var.getChildCount()) {
                View childAt = sz5Var.getChildAt(i);
                if (childAt != this.C0) {
                    if (childAt instanceof q44) {
                        q44 q44Var = (q44) childAt;
                        if (!q44Var.n0 && q44Var.l0 <= 0.0f) {
                        }
                    }
                    i++;
                }
                ((q44) childAt).m();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void K(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > gl.M(50.0f) && this.V1 && !gl.E && !gl.P1()) {
            if (z) {
                this.Z1 = i;
                ce7.d1().edit().putInt("kbd_height_land3", this.Z1).commit();
            } else {
                this.Y1 = i;
                ce7.d1().edit().putInt("kbd_height", this.Y1).commit();
            }
        }
        if (this.U1) {
            if (z) {
                i2 = this.Z1;
            } else {
                i2 = this.Y1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = gl.q.x;
            if (i3 != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.T1.setLayoutParams(layoutParams);
                this.X1 = layoutParams.height;
                requestLayout();
                sy5 sy5Var = ((he8) this).d2.L1;
                if (sy5Var != null) {
                    sy5Var.a();
                }
                getHeight();
            }
        }
        if (this.a2 == i && this.b2 == z) {
            getHeight();
            return;
        }
        this.a2 = i;
        this.b2 = z;
        boolean z4 = this.V1;
        q44 q44Var = this.C0;
        if (q44Var instanceof hob) {
            if (((hob) q44Var).getEditText().isFocused() && i > 0) {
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
            z0(0);
        }
        if (this.X1 != 0 && !(z3 = this.V1) && z3 != z4 && !this.U1) {
            this.X1 = 0;
            requestLayout();
            sy5 sy5Var2 = ((he8) this).d2.L1;
            if (sy5Var2 != null) {
                sy5Var2.a();
            }
        }
        getHeight();
    }

    @Override
    public final void a() {
        y0(true);
    }

    public final void a0(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new jz5(this, (q44) view, (byte) 1)).start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.G8));
        hashSet.add(Integer.valueOf(pqb.h5));
        hashSet.add(Integer.valueOf(pqb.j5));
        hashSet.add(Integer.valueOf(pqb.r5));
        hashSet.add(Integer.valueOf(pqb.zf));
        hashSet.add(Integer.valueOf(pqb.Cf));
        hashSet.add(Integer.valueOf(pqb.Ff));
        hashSet.add(Integer.valueOf(pqb.Jf));
        hashSet.add(Integer.valueOf(pqb.Ef));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.Di));
        hashSet.add(Integer.valueOf(pqb.wi));
        hashSet.add(Integer.valueOf(pqb.vi));
        hashSet.add(Integer.valueOf(pqb.xi));
        hashSet.add(Integer.valueOf(pqb.yi));
        hashSet.add(Integer.valueOf(pqb.Bf));
        hashSet.add(Integer.valueOf(pqb.Af));
        hashSet.add(Integer.valueOf(pqb.a7));
        hashSet.add(Integer.valueOf(pqb.m7));
        hashSet.add(Integer.valueOf(pqb.l7));
        hashSet.add(Integer.valueOf(pqb.n7));
        hashSet.add(Integer.valueOf(pqb.d6));
        hashSet.add(Integer.valueOf(pqb.d7));
    }

    @Override
    public final void b() {
        setTextType((this.E0 + 1) % 4);
    }

    public final PointF b0() {
        jp6 jp6Var;
        cpa paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.r0 != null) {
            double radians = (float) Math.toRadians(-(jp6Var.k + jp6Var.d));
            float cos = (float) ((Math.cos(radians) * jp6Var.a) - (Math.sin(radians) * jp6Var.b));
            float d = (float) km8.d(radians, jp6Var.b, Math.sin(radians) * jp6Var.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    @Override
    public final void c(int i) {
        q44 q44Var = this.C0;
        if (q44Var instanceof hob) {
            w0((hob) q44Var, i);
            y88 e = y88.e(this.z1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final mc1 c0() {
        ((he8) this).d2.h0.isFocusable();
        cpa paintingSize = getPaintingSize();
        PointF b0 = b0();
        b0.y *= 1.5f;
        mc1 mc1Var = new mc1(getContext(), b0, (int) ((paintingSize.a / 9.0f) * 0.5f), new yib(1.0f, this.u1.c, -1));
        float f = paintingSize.a / 9.0f;
        cz5 cz5Var = new cz5(this, (byte) 2);
        mc1Var.y0 = (int) (0.5f * f);
        mc1Var.z0 = (int) (f * 2.0f);
        mc1Var.A0 = cz5Var;
        mc1Var.B0 = true;
        mc1Var.setStickyX(2);
        mc1Var.setDelegate(this);
        mc1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        mc1Var.setTypeface(y88.e(this.z1).j);
        mc1Var.setType(3);
        ic1 ic1Var = this.J1;
        if (ic1Var != null) {
            ic1Var.b(mc1Var);
        } else {
            final jj3 jj3Var = this.L1;
            Objects.requireNonNull(jj3Var);
            mc1Var.setPositionProvider(new b15(jj3Var, (byte) 18));
            mc1Var.setOnEditing(new gfc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            jj3Var.i(((Boolean) obj).booleanValue());
                            return;
                        default:
                            jj3Var.M(((Long) obj).longValue());
                            return;
                    }
                }
            });
            mc1Var.setOnSeek(new gfc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            jj3Var.i(((Boolean) obj).booleanValue());
                            return;
                        default:
                            jj3Var.M(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.J0.addView(mc1Var, que.c(-2.0f, -2));
        w0(mc1Var, 1);
        jp6 jp6Var = this.r0;
        if (jp6Var != null) {
            mc1Var.j(1.0f / jp6Var.c);
            mc1Var.f(-(jp6Var.k + jp6Var.d));
        }
        return mc1Var;
    }

    public final vb8 d0(String str, boolean z) {
        float f;
        cpa cpaVar;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            yc4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        sz5 sz5Var = this.J0;
        if (i > 0) {
            float floor = (float) Math.floor(sz5Var.getMeasuredWidth() * 0.5d);
            cpaVar = new cpa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(sz5Var.getMeasuredHeight() * 0.5d);
            cpaVar = new cpa(f * floor2, floor2);
        }
        cpa cpaVar2 = cpaVar;
        Pair O0 = gl.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = cpaVar2.a;
            cpaVar2.a = cpaVar2.b;
            cpaVar2.b = f2;
        }
        Context context = getContext();
        PointF b0 = b0();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        vb8 vb8Var = new vb8(context, b0, cpaVar2, str, intValue);
        vb8Var.setDelegate(this);
        sz5Var.addView(vb8Var);
        if (z) {
            r0(vb8Var);
            t0(vb8Var, true);
        }
        return vb8Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        sz5 sz5Var;
        hob hobVar;
        String str;
        if (i == ep7.F5 && (sz5Var = this.J0) != null) {
            for (int i3 = 0; i3 < sz5Var.getChildCount(); i3++) {
                View childAt = sz5Var.getChildAt(i3);
                if ((childAt instanceof hob) && (str = (hobVar = (hob) childAt).C0) != null) {
                    hobVar.setTypeface(str);
                }
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!super.dispatchTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jp6 jp6Var;
        b6 b6Var;
        int i = 0;
        sz5 sz5Var = this.J0;
        if (view == sz5Var) {
            float d = this.N1.d(this.G1);
            if (d > 0.0f) {
                int p1 = pqb.p1(d, 1090519039);
                Paint paint = this.O1;
                paint.setShadowLayer(gl.M(24.0f * d), 0.0f, 0.0f, p1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas.translate(sz5Var.getX(), sz5Var.getY());
                canvas.scale(sz5Var.getScaleX(), sz5Var.getScaleY(), sz5Var.getWidth() / 2.0f, sz5Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, sz5Var.getWidth(), sz5Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, sz5Var.getWidth(), sz5Var.getHeight(), this.P1);
                canvas.restore();
            }
        }
        if ((view == this.G0 || view == this.H0 || ((view == sz5Var && sz5Var.getClipChildren()) || (view == (b6Var = this.I0) && b6Var.getClipChildren()))) && (jp6Var = this.r0) != null) {
            canvas.save();
            if (!this.F0) {
                i = gl.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = jp6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * jp6Var.e)) / jp6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * jp6Var.f)) / jp6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.v0;
            float additionalBottom = (((getAdditionalBottom() + (((getMeasuredHeight() - this.X1) - currentActionBarHeight) - gl.M(48.0f))) - scaleY) / 2.0f) + gl.M(8.0f) + i + this.w0;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final defpackage.oz5 e0(java.lang.Object r24, org.telegram.tgnet.TLRPC.Document r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz5.e0(java.lang.Object, org.telegram.tgnet.TLRPC$Document, boolean):oz5");
    }

    public final hob f0(boolean z) {
        ((he8) this).d2.h0.isFocusable();
        cpa paintingSize = getPaintingSize();
        PointF D0 = D0(null);
        hob hobVar = new hob(getContext(), D0, (int) (paintingSize.a / 9.0f), "", this.u1, this.E0);
        float f = paintingSize.a / 9.0f;
        cz5 cz5Var = new cz5(this, (byte) 3);
        hobVar.y0 = (int) (0.5f * f);
        hobVar.z0 = (int) (f * 2.0f);
        hobVar.A0 = cz5Var;
        float f2 = D0.x;
        sz5 sz5Var = this.J0;
        if (f2 == sz5Var.getMeasuredWidth() / 2.0f) {
            hobVar.setStickyX(2);
        }
        if (D0.y == sz5Var.getMeasuredHeight() / 2.0f) {
            hobVar.setStickyY(2);
        }
        hobVar.setDelegate(this);
        hobVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.z1;
        hobVar.setTypeface(y88.e(i).j);
        hobVar.setType(y88.e(i).h);
        sz5Var.addView(hobVar, que.c(-2.0f, -2));
        jp6 jp6Var = this.r0;
        if (jp6Var != null) {
            hobVar.j(1.0f / jp6Var.c);
            hobVar.f(-(jp6Var.k + jp6Var.d));
        }
        if (z) {
            r0(hobVar);
            hobVar.q();
            t0(hobVar, false);
            hobVar.getFocusedView().requestFocus();
            gl.F3(hobVar.getFocusedView());
            this.D0 = true;
            int i2 = y88.e(i).g;
            jx7 jx7Var = this.e1;
            jx7Var.d(i2, true);
            jx7Var.setOutlineType(y88.e(i).h);
        }
        return hobVar;
    }

    public final void g0() {
        q44 q44Var = this.C0;
        if ((q44Var instanceof hob) && !this.D0) {
            hob hobVar = (hob) q44Var;
            if (hobVar instanceof mc1) {
                mc1 mc1Var = (mc1) hobVar;
                mc1Var.z();
                if (mc1Var.E0 == null) {
                    return;
                }
            }
            this.D0 = true;
            hobVar.q();
            View focusedView = hobVar.getFocusedView();
            focusedView.requestFocus();
            gl.F3(focusedView);
        }
    }

    public int getAdditionalBottom() {
        return gl.M(24.0f);
    }

    public int getAdditionalTop() {
        return gl.M(48.0f);
    }

    public View getCancelView() {
        return this.k0;
    }

    public long getCaptionsTrimEnd() {
        return 0L;
    }

    public long getCaptionsTrimStart() {
        return 0L;
    }

    public File getCaptionsVideoFile() {
        return null;
    }

    public long getCaptionsVideoPosition() {
        return 0L;
    }

    public float getCropRotation() {
        jp6 jp6Var = this.r0;
        if (jp6Var != null) {
            return jp6Var.d + jp6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.l0;
    }

    public long getLcm() {
        return this.Z0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        gm[] gmVarArr;
        sz5 sz5Var = this.J0;
        int childCount = sz5Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = sz5Var.getChildAt(i);
            if (childAt instanceof l6b) {
                TLRPC.Document sticker = ((l6b) childAt).getSticker();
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
            } else if (childAt instanceof hob) {
                CharSequence text = ((hob) childAt).getText();
                if ((text instanceof Spanned) && (gmVarArr = (gm[]) ((Spanned) text).getSpans(0, text.length(), gm.class)) != null) {
                    for (gm gmVar : gmVarArr) {
                        if (gmVar != null) {
                            TLRPC.Document document = gmVar.document;
                            if (document == null) {
                                document = vl.e(this.z1, gmVar.getDocumentId());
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
        return this.m0;
    }

    public int getPKeyboardHeight() {
        return 0;
    }

    public xc9 getRenderView() {
        return this.G0;
    }

    public float getSelectedEntityBottom() {
        q44 q44Var = this.C0;
        sz5 sz5Var = this.J0;
        if (q44Var == null) {
            return getY() + sz5Var.getMeasuredHeight();
        }
        int[] iArr = new int[2];
        q44Var.getLocationInWindow(iArr);
        return (sz5Var.getScaleY() * this.C0.getHeight()) + iArr[1];
    }

    public xpb getThanosEffect() {
        if (!xpb.c()) {
            return null;
        }
        if (this.K0 == null) {
            xpb xpbVar = new xpb(getContext(), new cz5(this, (byte) 0));
            this.K0 = xpbVar;
            addView(xpbVar);
        }
        return this.K0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.C0 != null) {
            t0(null, true);
        }
        float x = motionEvent.getX();
        rz5 rz5Var = this.G0;
        float translationX = ((x - rz5Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / rz5Var.getScaleX();
        float y = ((((motionEvent.getY() - rz5Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + gl.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / rz5Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-rz5Var.getRotation());
        double d2 = y;
        float measuredWidth = (rz5Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (rz5Var.getMeasuredHeight() / 2.0f) + ((float) km8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        rz5Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final int[] h0(q44 q44Var) {
        float[] fArr = this.R1;
        fArr[0] = q44Var.getWidth() / 2.0f;
        fArr[1] = q44Var.getHeight() / 2.0f;
        q44Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + q44Var.getLeft();
        fArr[1] = fArr[1] + q44Var.getTop();
        ViewParent parent = q44Var.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            fArr[0] = fArr[0] - view.getScrollX();
            fArr[1] = fArr[1] - view.getScrollY();
            view.getMatrix().mapPoints(fArr);
            fArr[0] = fArr[0] + view.getLeft();
            fArr[1] = fArr[1] + view.getTop();
            parent = view.getParent();
        }
        int round = Math.round(fArr[0]);
        int[] iArr = this.S1;
        iArr[0] = round;
        int round2 = Math.round(fArr[1]);
        iArr[1] = round2;
        Point point = gl.q;
        double d = iArr[0] - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.J0.getRotation());
        double d2 = round2 - (point.y / 2.0f);
        iArr[0] = (point.x / 2) + ((int) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        iArr[1] = (point.y / 2) + ((int) km8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override
    public final boolean i(q44 q44Var) {
        return t0(q44Var, true);
    }

    public final void i0(boolean z) {
        if (this.U1) {
            z0(0);
        }
        if (z) {
            x24 x24Var = this.T1;
            if (x24Var != null && x24Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.T1.getMeasuredHeight());
                ofFloat.addUpdateListener(new dz5(this, (byte) 0));
                this.W1 = true;
                ofFloat.addListener(new pz5(this, (byte) 1));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(gb.w);
                ofFloat.start();
                return;
            }
            j0();
        }
    }

    public final void j0() {
        x24 x24Var;
        sy5 sy5Var;
        if (this.X1 > 0 && (sy5Var = ((he8) this).d2.L1) != null) {
            sy5Var.a();
        }
        if (!this.U1 && (x24Var = this.T1) != null && x24Var.getVisibility() != 8) {
            this.T1.setVisibility(8);
        }
        this.X1 = 0;
    }

    public final void k0() {
        boolean z;
        boolean z2;
        Bitmap bitmap = this.o0;
        n23 n23Var = null;
        try {
            try {
                s84 s84Var = new s84(getContext());
                s84Var.g(1);
                s84Var.f(1);
                s84Var.b = false;
                t84 a = s84Var.a();
                if (!a.c.k()) {
                    if (g11.a) {
                        yc4.d("face detection is not operational");
                    }
                } else {
                    zm3 zm3Var = new zm3((byte) 4);
                    rc0 rc0Var = (rc0) zm3Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    zm3Var.d = bitmap;
                    rc0Var.a = width;
                    rc0Var.b = height;
                    rc0Var.c = getFrameRotation();
                    if (((ByteBuffer) zm3Var.c) == null && ((Bitmap) zm3Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(zm3Var);
                        ArrayList arrayList = new ArrayList();
                        cpa paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            r84 r84Var = (r84) h.get(h.keyAt(i));
                            int i2 = this.Y0;
                            if (i2 % 360 != 90 && i2 % 360 != 270) {
                                z = false;
                            } else {
                                z = true;
                            }
                            pa8 pa8Var = new pa8(r84Var, bitmap, paintingSize, z);
                            if (pa8Var.d != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList.add(pa8Var);
                            }
                        }
                        this.X0 = arrayList;
                    } catch (Throwable th) {
                        yc4.g(th, true);
                    }
                }
                a.d();
            } catch (Exception e) {
                yc4.g(e, true);
                if (0 != 0) {
                    n23Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                n23Var.d();
            }
            throw th2;
        }
    }

    public final void l0(Integer num) {
        int intValue = num.intValue();
        y88 y88Var = this.F1;
        y88Var.h(intValue, true);
        y88Var.g();
        setNewColor(num.intValue());
        int d = y88Var.d();
        tz5 tz5Var = this.q1;
        tz5Var.setSelectedColorIndex(d);
        tz5Var.getAdapter().f();
    }

    public final void m0(Integer num) {
        setNewColor(num.intValue());
        y0(false);
    }

    public final void n0() {
        l6b l6bVar;
        q44 q44Var = this.C0;
        if (q44Var != null) {
            PointF D0 = D0(q44Var);
            q44 q44Var2 = this.C0;
            boolean z = q44Var2 instanceof l6b;
            sz5 sz5Var = this.J0;
            if (z) {
                l6b l6bVar2 = new l6b(getContext(), (l6b) this.C0, D0);
                l6bVar2.setDelegate(this);
                sz5Var.addView(l6bVar2);
                l6bVar = l6bVar2;
            } else if (q44Var2 instanceof hob) {
                hob hobVar = new hob(getContext(), (hob) this.C0, D0);
                hobVar.setDelegate(this);
                hobVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                sz5Var.addView(hobVar, que.c(-2.0f, -2));
                l6bVar = hobVar;
            } else {
                l6bVar = null;
            }
            r0(l6bVar);
            t0(l6bVar, true);
        }
        m8 m8Var = this.B1;
        if (m8Var != null && m8Var.isShowing()) {
            this.B1.d(true);
        }
    }

    @Override
    public final boolean o() {
        return true;
    }

    public final void o0(boolean z) {
        int i;
        int i2;
        if (this.Q0 == 0) {
            int i3 = 0;
            if (z) {
                i = 2;
            } else {
                i = 0;
            }
            this.V0.setLayerType(i, null);
            if (z) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.M0.setLayerType(i2, null);
            if (z) {
                i3 = 2;
            }
            this.L0.setLayerType(i3, null);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.e().b(this, ep7.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        ic1 ic1Var = this.J1;
        if (ic1Var != null) {
            ic1Var.f(null);
            ce4 ce4Var = ic1Var.c;
            if (ce4Var != null) {
                ce4Var.f = null;
                w21 w21Var = (w21) ce4Var.g;
                if (w21Var != null) {
                    w21Var.b();
                    ce4Var.g = null;
                }
                ic1Var.c = null;
            }
            ic1Var.a.i(false);
        }
        super.onDetachedFromWindow();
        ep7.e().n(this, ep7.F5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int Q;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        if (this.T1 != null) {
            if (gl.P1()) {
                Q = i6 - this.T1.getMeasuredHeight();
            } else {
                Q = (Q() + i6) - this.T1.getMeasuredHeight();
            }
            x24 x24Var = this.T1;
            x24Var.layout(0, Q, x24Var.getMeasuredWidth(), this.T1.getMeasuredHeight() + Q);
        }
        if (!this.F0) {
            i7 = gl.m;
        }
        rz5 rz5Var = this.G0;
        int ceil = (int) Math.ceil((i5 - rz5Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + ck9.w(8.0f, (((i6 - (a.getCurrentActionBarHeight() + i7)) - gl.M(48.0f)) - rz5Var.getMeasuredHeight()) / 2, i7);
        rz5Var.layout(ceil, additionalTop, rz5Var.getMeasuredWidth() + ceil, rz5Var.getMeasuredHeight() + additionalTop);
        sb sbVar = this.H0;
        sbVar.layout(ceil, additionalTop, sbVar.getMeasuredWidth() + ceil, sbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = rz5Var.getMeasuredWidth();
        sz5 sz5Var = this.J0;
        int measuredWidth2 = ((measuredWidth - sz5Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight = ((rz5Var.getMeasuredHeight() - sz5Var.getMeasuredHeight()) / 2) + additionalTop;
        sz5Var.layout(measuredWidth2, measuredHeight, sz5Var.getMeasuredWidth() + measuredWidth2, sz5Var.getMeasuredHeight() + measuredHeight);
        xpb xpbVar = this.K0;
        if (xpbVar != null) {
            xpbVar.layout(measuredWidth2, measuredHeight, sz5Var.getMeasuredWidth() + measuredWidth2, sz5Var.getMeasuredHeight() + measuredHeight);
        }
        b6 b6Var = this.I0;
        b6Var.layout(ceil, additionalTop, b6Var.getMeasuredWidth() + ceil, b6Var.getMeasuredHeight() + additionalTop);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        dc1 dc1Var;
        this.z0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int currentActionBarHeight2 = (((gl.q.y - a.getCurrentActionBarHeight()) - getAdditionalTop()) - getAdditionalBottom()) - gl.M(48.0f);
        Bitmap bitmap = this.n0;
        if (bitmap != null) {
            f = bitmap.getWidth();
            currentActionBarHeight = bitmap.getHeight();
        } else {
            currentActionBarHeight = (size2 - a.getCurrentActionBarHeight()) - gl.M(48.0f);
            f = size;
        }
        float f2 = size;
        float floor = (float) Math.floor((f2 * currentActionBarHeight) / f);
        float f3 = currentActionBarHeight2;
        if (floor > f3) {
            f2 = (float) Math.floor((f * f3) / currentActionBarHeight);
            floor = f3;
        }
        int i3 = (int) f2;
        int i4 = (int) floor;
        this.G0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        this.H0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        float f4 = f2 / this.B0.a;
        this.A0 = f4;
        sz5 sz5Var = this.J0;
        sz5Var.setScaleX(f4);
        sz5Var.setScaleY(this.A0);
        sz5Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.B0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.B0.b, 1073741824));
        xpb xpbVar = this.K0;
        if (xpbVar != null) {
            xpbVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.B0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.B0.b, 1073741824));
            this.K0.setScaleX(this.A0);
            this.K0.setScaleY(this.A0);
        }
        F0();
        this.I0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        measureChild(this.M0, i, i2);
        measureChild(this.V0, i, i2);
        ic1 ic1Var = this.J1;
        if (ic1Var != null && (dc1Var = ic1Var.e) != null) {
            dc1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.O0, i, i2);
        measureChild(this.N0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.X1), 1073741824));
        FrameLayout frameLayout = this.L0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), gl.M(12.0f) + gl.m, frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.z0 = false;
        if (gl.M(20.0f) >= 0 && !this.U1 && !this.W1) {
            this.z0 = true;
            j0();
            this.z0 = false;
        }
        if (gl.M(20.0f) < 0) {
            j0();
        }
        x24 x24Var = this.T1;
        if (x24Var != null) {
            measureChild(x24Var, i, i2);
        }
    }

    @Override
    public final boolean p() {
        return !this.D0;
    }

    public final boolean p0() {
        if (this.v1) {
            y0(false);
            return true;
        } else if (this.U1) {
            i0(true);
            return true;
        } else if (!this.D0) {
            return false;
        } else {
            t0(null, true);
            return true;
        }
    }

    public abstract void q0(boolean z);

    public final void r0(q44 q44Var) {
        if (q44Var == null) {
            return;
        }
        this.p0.b(q44Var.getUUID(), new jz5(this, q44Var, (byte) 0));
    }

    @Override
    public final void requestLayout() {
        if (this.z0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(w01 w01Var) {
        boolean z = w01Var instanceof q01;
        dz7 dz7Var = this.V0;
        if (!z && !(w01Var instanceof s01)) {
            dz7Var.b(0.05f, 1.0f);
        } else {
            dz7Var.b(0.4f, 1.75f);
        }
        dz7Var.setDrawCenter(!(w01Var instanceof v01));
        rz5 rz5Var = this.G0;
        if (rz5Var.getCurrentBrush() instanceof v01) {
            this.U0 = true;
        }
        rz5Var.setBrush(w01Var);
        yib yibVar = this.u1;
        int i = yibVar.a;
        yibVar.a = y88.e(this.z1).c();
        yibVar.c = this.W0.get();
        u0(yibVar, Integer.valueOf(i));
        this.H0.invalidate();
    }

    public final void s0(q44 q44Var) {
        q44 q44Var2 = this.C0;
        if (q44Var == q44Var2 && q44Var2 != null) {
            q44Var2.l(q44Var2.o0, false);
            this.C0 = null;
            if (q44Var instanceof hob) {
                ValueAnimator valueAnimator = this.T0;
                if (valueAnimator != null && this.R0 != 0) {
                    valueAnimator.cancel();
                }
                E0(0);
            }
        }
        this.J0.removeView(q44Var);
        if (q44Var != null) {
            UUID uuid = q44Var.getUUID();
            sbc sbcVar = this.p0;
            sbcVar.b.remove(uuid);
            sbcVar.c.remove(uuid);
            gl.d3(new l1c(sbcVar, (byte) 8));
        }
        dz7 dz7Var = this.V0;
        e44 e44Var = this.W0;
        dz7Var.setValueOverride(e44Var);
        dz7Var.setShowPreview(true);
        float f = e44Var.get();
        yib yibVar = this.u1;
        yibVar.c = f;
        u0(yibVar, null);
    }

    public void setBlurredBackgroundDrawableForTools(jl0 jl0Var) {
        jl0Var.r(gl.M(4.0f));
        this.Q1 = jl0Var;
    }

    public void setDrawShadow(boolean z) {
        this.G1 = z;
        invalidate();
        setClipChildren(!z);
    }

    public void setOffsetTranslationX(float f) {
        if (this.Q0 == 0) {
            this.V0.setTranslationX(f);
        }
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.E1 = runnable;
    }

    @Override
    public final void t() {
        sy5 sy5Var;
        if (!this.V1 && !this.U1) {
            f0(true);
            return;
        }
        boolean z = this.U1;
        if (z && (sy5Var = ((he8) this).d2.L1) != null) {
            sy5Var.e = true;
        }
        z0(!z ? 1 : 0);
        if (z) {
            q44 q44Var = this.C0;
            if (q44Var instanceof hob) {
                gl.F3(((hob) q44Var).getEditText());
            }
        }
    }

    public final boolean t0(q44 q44Var, boolean z) {
        yz5 yz5Var;
        boolean z2;
        int i;
        int i2;
        boolean z3 = q44Var instanceof hob;
        if (z3 && ((i2 = this.R0) != -1 ? i2 != 2 : this.Q0 != 2)) {
            ValueAnimator valueAnimator = this.T0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.v1) {
                y0(false);
            }
            E0(2);
        }
        if (z3 && z) {
            hob hobVar = (hob) q44Var;
            int gravity = hobVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            jx7 jx7Var = this.e1;
            jx7Var.setAlignment(i);
            jx7Var.setTypeface(hobVar.getTypeface().a);
            jx7Var.e(hobVar.getType(), true);
            this.N0.invalidate();
        }
        q44 q44Var2 = this.C0;
        if (q44Var2 != null) {
            if (q44Var2 == q44Var) {
                boolean z4 = this.D0;
                if (!z4 && (q44Var2 instanceof mc1) && !q44Var.f0) {
                    g0();
                    return true;
                } else if (!z4) {
                    int[] h0 = h0(q44Var2);
                    A0(new jz5(this, q44Var2, (byte) 2), this, 51, h0[0], h0[1] - gl.M(32.0f));
                    return true;
                } else {
                    if (q44Var2 instanceof hob) {
                        gl.F3(((hob) q44Var2).getFocusedView());
                        i0(false);
                    }
                    return true;
                }
            }
            yz5Var = this;
            q44Var2.l(q44Var2.o0, false);
            q44 q44Var3 = yz5Var.C0;
            if (q44Var3 instanceof hob) {
                ((hob) q44Var3).r();
                if (!z3) {
                    yz5Var.D0 = false;
                    gl.u1(((hob) yz5Var.C0).getFocusedView());
                    yz5Var.i0(false);
                }
            }
            z2 = true;
        } else {
            yz5Var = this;
            z2 = false;
        }
        q44 q44Var4 = yz5Var.C0;
        yz5Var.C0 = q44Var;
        if ((q44Var4 instanceof hob) && TextUtils.isEmpty(((hob) q44Var4).getText()) && !(q44Var4 instanceof mc1)) {
            yz5Var.s0(q44Var4);
        }
        q44 q44Var5 = yz5Var.C0;
        e44 e44Var = yz5Var.W0;
        yib yibVar = yz5Var.u1;
        dz7 dz7Var = yz5Var.V0;
        if (q44Var5 != null) {
            b6 b6Var = yz5Var.I0;
            q44Var5.o0 = b6Var;
            q44Var5.l(b6Var, true);
            yz5Var.J0.bringChildToFront(yz5Var.C0);
            q44 q44Var6 = yz5Var.C0;
            if (q44Var6 instanceof hob) {
                hob hobVar2 = (hob) q44Var6;
                hobVar2.B0 = false;
                hobVar2.getSwatch().c = yibVar.c;
                yz5Var.u0(hobVar2.getSwatch(), null);
                yz5Var.setTextWeightRange(hobVar2);
                dz7Var.setValueOverride(new lz5(hobVar2, (int) (yz5Var.B0.a / 9.0f), (byte) 0));
                dz7Var.setShowPreview(false);
                return true;
            }
            dz7Var.setValueOverride(e44Var);
            dz7Var.setShowPreview(true);
            yibVar.c = e44Var.get();
            yz5Var.u0(yibVar, null);
            return true;
        }
        ValueAnimator valueAnimator2 = yz5Var.T0;
        if (valueAnimator2 != null && yz5Var.R0 != 0) {
            valueAnimator2.cancel();
        }
        if (yz5Var.v1) {
            yz5Var.y0(false);
        }
        yz5Var.E0(0);
        dz7Var.setValueOverride(e44Var);
        dz7Var.setShowPreview(true);
        yibVar.c = e44Var.get();
        yz5Var.u0(yibVar, null);
        return z2;
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        Point point = gl.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.J0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) km8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(yib yibVar, Integer num) {
        yib yibVar2 = this.u1;
        if (yibVar2 != yibVar) {
            yibVar2.a = yibVar.a;
            yibVar2.b = yibVar.b;
            yibVar2.c = yibVar.c;
            int i = this.z1;
            y88.e(i).h(yibVar.a, true);
            y88.e(i).j(yibVar.c);
        }
        int i2 = yibVar.a;
        rz5 rz5Var = this.G0;
        rz5Var.setColor(i2);
        rz5Var.setBrushSize(yibVar.c);
        int i3 = yibVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new n34(this, num, i3, (byte) 1));
            duration.start();
        } else {
            uz5 uz5Var = this.M0;
            if (uz5Var != null) {
                uz5Var.invalidate();
            }
        }
        q44 q44Var = this.C0;
        if ((q44Var instanceof hob) && !this.I1) {
            ((hob) q44Var).setSwatch(new yib(yibVar.b, yibVar.c, yibVar.a));
        }
    }

    @Override
    public final void updateColors() {
        this.y1.setColor(-15132391);
    }

    @Override
    public final int[] v(q44 q44Var) {
        return h0(q44Var);
    }

    public final void v0(float f) {
        this.m0 = f;
        this.L0.setTranslationY(-f);
        this.M0.setTranslationY(f);
    }

    @Override
    public final y88 w() {
        return y88.e(this.z1);
    }

    public final void x0(float f, float f2, float f3, float f4, float f5) {
        View view;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        this.s0 = f;
        this.x0 = f4;
        this.y0 = f5;
        this.t0 = f2;
        this.u0 = f3;
        this.v0 = f2;
        float f13 = f3 + 0.0f;
        this.w0 = f13;
        for (int i = 0; i < 4; i++) {
            if (i == 0) {
                view = this.J0;
            } else if (i == 1) {
                view = this.I0;
            } else if (i == 2) {
                view = this.G0;
            } else {
                view = this.H0;
            }
            jp6 jp6Var = this.r0;
            if (jp6Var != null) {
                float f14 = jp6Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    int i2 = jp6Var.k;
                    if (i2 == 90 || i2 == 270) {
                        measuredHeight = measuredWidth;
                        measuredWidth = measuredHeight;
                    }
                    float max = Math.max(f4 / ((int) (jp6Var.e * f11)), f5 / ((int) (jp6Var.f * f12)));
                    f7 = f14 * max;
                    float C = mqb.C(jp6Var.a, measuredWidth, f, max);
                    float f15 = jp6Var.c;
                    f8 = (C * f15) + f2;
                    f6 = 1.0f;
                    f9 = (jp6Var.b * measuredHeight * f * max * f15) + f13;
                    f10 = jp6Var.d + i2;
                } else {
                    return;
                }
            } else {
                f6 = 1.0f;
                if (i == 0) {
                    f7 = this.A0 * 1.0f;
                } else {
                    f7 = 1.0f;
                }
                f8 = f2;
                f9 = f13;
                f10 = 0.0f;
            }
            float f16 = ((-this.X1) / 2.0f) + f9;
            float f17 = f * f7;
            if (Float.isNaN(f17)) {
                f17 = f6;
            }
            view.setScaleX(f17);
            view.setScaleY(f17);
            view.setTranslationX(f8);
            view.setTranslationY(f16);
            view.setRotation(f10);
            view.invalidate();
        }
        F0();
        invalidate();
    }

    public final void y0(final boolean z) {
        float f;
        boolean z2;
        if (this.v1 != z) {
            this.v1 = z;
            hsa hsaVar = this.w1;
            if (hsaVar != null) {
                hsaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            hsa hsaVar2 = new hsa(new tl4(f));
            this.w1 = hsaVar2;
            isa isaVar = new isa();
            if (!z) {
                f2 = 0.0f;
            }
            isaVar.i = f2;
            isaVar.b(1250.0f);
            isaVar.a(1.0f);
            hsaVar2.m = isaVar;
            if (!this.V1 && !this.U1) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.M0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.w1.b(new at3() {
                @Override
                public final void a(hsa hsaVar3, float f3, float f4) {
                    int i;
                    yz5 yz5Var = yz5.this;
                    uz5 uz5Var = yz5Var.M0;
                    float f5 = f3 / 1000.0f;
                    yz5Var.x1 = f5;
                    float f6 = ((1.0f - f5) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f6);
                    viewGroup.setScaleY(f6);
                    viewGroup.setTranslationY((Math.min(yz5Var.x1, 0.25f) * gl.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(yz5Var.x1, 0.25f) / 0.25f));
                    tz5 tz5Var = yz5Var.q1;
                    float f7 = yz5Var.x1;
                    boolean z3 = z;
                    tz5Var.E1(z3, f7);
                    yz5Var.l0.setProgress(yz5Var.x1);
                    yz5Var.k0.setProgress(yz5Var.x1);
                    yz5Var.P0.setTranslationY(gl.M(32.0f) * yz5Var.x1);
                    if (zArr[0]) {
                        float f8 = yz5Var.x1;
                        if (!z3) {
                            f8 = 1.0f - f8;
                        }
                        float M = gl.M(40.0f) * f8;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        uz5Var.setTranslationY(translationY - (M * i));
                    }
                    uz5Var.invalidate();
                    if (viewGroup == yz5Var.e1) {
                        yz5Var.N0.invalidate();
                    }
                }
            });
            this.w1.a(new gz5(this, z, (byte) 1));
            this.w1.h();
            if (z) {
                tz5 tz5Var = this.q1;
                tz5Var.setVisibility(0);
                tz5Var.setSelectedColorIndex(y88.e(this.z1).d());
            }
        }
    }

    @Override
    public final void z() {
        A0(new cz5(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0(int i) {
        boolean z;
        jx7 jx7Var = this.e1;
        if (i == 1) {
            x24 x24Var = this.T1;
            if (x24Var != null && x24Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            x24 x24Var2 = this.T1;
            if (x24Var2 != null && x24Var2.d1 != pdc.t0) {
                removeView(x24Var2);
                x24Var2 = null;
                this.T1 = null;
            }
            if (x24Var2 == null) {
                x24 x24Var3 = new x24(null, true, false, false, getContext(), false, null, null, true, this.A1, false, false);
                this.T1 = x24Var3;
                x24Var3.V0 = true;
                x24Var3.setVisibility(8);
                if (gl.P1()) {
                    this.T1.setForseMultiwindowLayout(true);
                }
                this.T1.setDelegate(new qz5(this));
                addView(this.T1);
            }
            this.T1.setVisibility(0);
            this.U1 = true;
            x24 x24Var4 = this.T1;
            if (this.Y1 <= 0) {
                if (gl.P1()) {
                    this.Y1 = gl.M(150.0f);
                } else {
                    this.Y1 = ce7.d1().getInt("kbd_height", gl.M(200.0f));
                }
            }
            int i2 = this.Z1;
            if (i2 <= 0) {
                if (gl.P1()) {
                    i2 = gl.M(150.0f);
                    this.Z1 = i2;
                } else {
                    i2 = ce7.d1().getInt("kbd_height_land3", gl.M(200.0f));
                    this.Z1 = i2;
                }
            }
            Point point = gl.q;
            if (point.x <= point.y) {
                i2 = this.Y1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) x24Var4.getLayoutParams();
            layoutParams.height = i2;
            x24Var4.setLayoutParams(layoutParams);
            if (!gl.E && !gl.P1()) {
                q44 q44Var = this.C0;
                if (q44Var instanceof hob) {
                    gl.u1(((hob) q44Var).getEditText());
                }
            }
            this.X1 = i2;
            requestLayout();
            sy5 sy5Var = ((he8) this).d2.L1;
            if (sy5Var != null) {
                sy5Var.a();
            }
            lz1 emojiButton = jx7Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(jz1.d, true);
            }
            getHeight();
            if (!z && !this.V1) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X1, 0.0f);
                ofFloat.addUpdateListener(new dz5(this, (byte) 1));
                ofFloat.addListener(new pz5(this, (byte) 0));
                ofFloat.start();
                return;
            }
            return;
        }
        lz1 emojiButton2 = jx7Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(jz1.e, true);
        }
        x24 x24Var5 = this.T1;
        if (x24Var5 != null) {
            this.U1 = false;
            if (gl.D || gl.E) {
                x24Var5.setVisibility(8);
            }
        }
        if (i == 0) {
            this.X1 = 0;
        }
        sy5 sy5Var2 = ((he8) this).d2.L1;
        if (sy5Var2 != null) {
            sy5Var2.a();
        }
        requestLayout();
        getHeight();
    }

    @Override
    public final void C() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void g() {
    }

    public FrameLayout getCaptionsBulletinContainer() {
        return this;
    }

    public View getView() {
        return this;
    }

    @Override
    public final void x() {
    }

    @Override
    public final void B(boolean z) {
    }

    @Override
    public final void d(boolean z) {
    }

    @Override
    public final void e(boolean z) {
    }

    @Override
    public final void j(boolean z) {
    }
}
