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
public abstract class y16 extends tra implements tz7, m54, pz7, rra, gr7 {
    public float A0;
    public final hlb A1;
    public float B0;
    public boolean B1;
    public float C0;
    public qua C1;
    public float D0;
    public float D1;
    public float E0;
    public final Paint E1;
    public boolean F0;
    public final int F1;
    public float G0;
    public final z06 G1;
    public mra H0;
    public m8 H1;
    public o54 I0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout I1;
    public boolean J0;
    public Rect J1;
    public int K0;
    public Runnable K1;
    public final boolean L0;
    public final gb8 L1;
    public final r16 M0;
    public boolean M1;
    public final sb N0;
    public float N1;
    public final b6 O0;
    public boolean O1;
    public final s16 P0;
    public final tc1 P1;
    public hsb Q0;
    public m16 Q1;
    public final FrameLayout R0;
    public final eo3 R1;
    public final u16 S0;
    public boolean S1;
    public final yc T0;
    public final lm T1;
    public final FrameLayout U0;
    public final Paint U1;
    public f7 V0;
    public final Paint V1;
    public int W0;
    public ul0 W1;
    public int X0;
    public final float[] X1;
    public float Y0;
    public final int[] Y1;
    public ValueAnimator Z0;
    public w34 Z1;
    public boolean a1;
    public boolean a2;
    public final l18 b1;
    public boolean b2;
    public final sq3 c1;
    public boolean c2;
    public ArrayList d1;
    public int d2;
    public final int e1;
    public int e2;
    public BigInteger f1;
    public int f2;
    public TextView g1;
    public int g2;
    public TextView h1;
    public boolean h2;
    public TextView i1;
    public final uz7 j1;
    public final rz7 k1;
    public final c08 l1;
    public final ImageView m1;
    public final LinearLayout n1;
    public final TextView o1;
    public final TextView p1;
    public final hz7 q0;
    public final TextView q1;
    public final mz7 r0;
    public final Paint r1;
    public float s0;
    public final Paint s1;
    public final Bitmap t0;
    public float t1;
    public final Bitmap u0;
    public boolean u1;
    public final bec v0;
    public qua v1;
    public final aq3 w0;
    public final t16 w1;
    public final jr6 x0;
    public final Paint x1;
    public float y0;
    public final Paint y1;
    public float z0;
    public final Paint z1;

    public y16(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, jr6 jr6Var, fe8 fe8Var, final vsb vsbVar) {
        super(context, activity);
        tc1 tc1Var;
        boolean z;
        float f;
        int i3;
        qg8 qg8Var;
        int i4;
        yc1 yc1Var;
        vw3[] vw3VarArr;
        boolean z2 = false;
        this.W0 = 0;
        this.X0 = -1;
        qg8 qg8Var2 = (qg8) this;
        this.c1 = new sq3(qg8Var2);
        byte b = 1;
        this.r1 = new Paint(1);
        this.s1 = new Paint(1);
        this.x1 = new Paint(1);
        this.y1 = new Paint(1);
        this.z1 = new Paint(1);
        hlb hlbVar = new hlb(1.0f, 0.016773745f, -1);
        this.A1 = hlbVar;
        this.E1 = new Paint(1);
        eo3 eo3Var = new eo3(qg8Var2, (byte) 14);
        this.R1 = eo3Var;
        this.S1 = false;
        this.T1 = new lm(350L, (View) this, q53.h);
        this.U1 = new Paint(1);
        Paint paint = new Paint(1);
        this.V1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.X1 = new float[2];
        this.Y1 = new int[2];
        new lv3(qg8Var2, (byte) 20);
        setDelegate(this);
        this.F1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        if (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.x(i) && wo3.h()) {
            tc1Var = new tc1(captionsVideoFile, eo3Var);
        } else {
            tc1Var = null;
        }
        this.P1 = tc1Var;
        if (tc1Var != null) {
            tc1Var.d = new tb5(qg8Var2, (byte) 25);
        }
        this.G1 = new vsb() {
            @Override
            public final boolean b() {
                return zsb.I.o();
            }

            @Override
            public final void c(float f2, float f3, int i5, int i6) {
                zsb.q(f2, f3, i5, i6);
            }

            @Override
            public final ColorFilter d() {
                return zsb.v3;
            }

            @Override
            public final Paint e(String str) {
                return zsb.T0(str);
            }

            @Override
            public final boolean f() {
                return sja.D0;
            }

            @Override
            public final int g(int i5) {
                return i(i5);
            }

            @Override
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override
            public final boolean h() {
                return false;
            }

            @Override
            public final int i(int i5) {
                if (i5 == zsb.G8) {
                    return -14145495;
                }
                if (i5 != zsb.E8) {
                    if (i5 == zsb.h5) {
                        return -14737633;
                    }
                    if (i5 == zsb.j5) {
                        return -592138;
                    }
                    if (i5 == zsb.r5) {
                        return -8553091;
                    }
                    if (i5 != zsb.zf) {
                        if (i5 == zsb.Cf) {
                            return -1610612736;
                        }
                        if (i5 == zsb.Ff || i5 == zsb.Jf || i5 == zsb.Ef) {
                            return -9539985;
                        }
                        if (i5 != zsb.G6) {
                            int i6 = zsb.Di;
                            if (i5 == i6) {
                                return -11754001;
                            }
                            if (i5 == zsb.i6) {
                                return 536870911;
                            }
                            if (i5 != zsb.wi && i5 != zsb.vi && i5 != zsb.xi) {
                                if (i5 == zsb.yi) {
                                    return 352321535;
                                }
                                if (i5 != zsb.Bf && i5 != i6) {
                                    if (i5 == zsb.Af) {
                                        return 780633991;
                                    }
                                    if (i5 == zsb.a7) {
                                        return -15921907;
                                    }
                                    if (i5 == zsb.m7) {
                                        return -12500671;
                                    }
                                    if (i5 == zsb.l7) {
                                        return -13133079;
                                    }
                                    if (i5 == zsb.n7) {
                                        return -1;
                                    }
                                    if (i5 == zsb.d6) {
                                        return -15198183;
                                    }
                                    if (i5 == zsb.d7) {
                                        return -16777216;
                                    }
                                    vsb vsbVar2 = vsb.this;
                                    if (vsbVar2 != null) {
                                        return vsbVar2.i(i5);
                                    }
                                    return zsb.w0(null, i5, false);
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
            public final int k(int i5) {
                return i(i5);
            }

            @Override
            public final void j(int i5, int i6) {
            }
        };
        this.x0 = jr6Var;
        this.L0 = context instanceof BubbleActivity;
        gb8 e = gb8.e(i);
        this.L1 = e;
        e.i(0, true);
        hlbVar.a = e.c();
        hlbVar.c = e.i;
        aq3 aq3Var = new aq3("Paint", true);
        this.w0 = aq3Var;
        this.t0 = bitmap;
        this.u0 = bitmap2;
        this.e1 = i2;
        bec becVar = new bec();
        this.v0 = becVar;
        byte b2 = 2;
        becVar.a = new t25(qg8Var2, (byte) 16);
        qg8 qg8Var3 = qg8Var2;
        r16 r16Var = new r16(qg8Var3, context, new s18(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.M0 = r16Var;
        r16Var.setDelegate(new zo4(qg8Var3, fe8Var, false, (byte) 6));
        r16Var.setUndoStore(becVar);
        r16Var.setQueue(aq3Var);
        r16Var.setVisibility(4);
        addView(r16Var, rxe.e(-1, -1, 51));
        sb sbVar = new sb((byte) 19, context, qg8Var3);
        this.N0 = sbVar;
        sbVar.setVisibility(4);
        addView(sbVar, rxe.e(-1, -1, 51));
        s16 s16Var = new s16(qg8Var3, context, new th4(qg8Var3, (byte) 13));
        this.P0 = s16Var;
        addView(s16Var);
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i5 = 0;
            yc1 yc1Var2 = null;
            while (i5 < size) {
                njc njcVar = (njc) arrayList.get(i5);
                byte b3 = njcVar.a;
                if (b3 == 0) {
                    f = 2.0f;
                    ?? e0 = e0(njcVar.C, njcVar.B, z2);
                    if ((njcVar.b & 2) != 0) {
                        e0.r(z2);
                    }
                    ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                    layoutParams.width = njcVar.q;
                    layoutParams.height = njcVar.r;
                    i3 = size;
                    i4 = i5;
                    qg8Var = qg8Var3;
                    yc1Var = e0;
                } else {
                    f = 2.0f;
                    i3 = size;
                    if (b3 == 11) {
                        if (yc1Var2 != null) {
                            yc1Var2.u(njcVar.V, njcVar.W, njcVar.j, njcVar.X);
                            qg8Var = qg8Var3;
                            i4 = i5;
                            i5 = i4 + 1;
                            qg8Var3 = qg8Var;
                            z2 = false;
                            b = 1;
                            b2 = 2;
                            size = i3;
                        } else {
                            yc1 c0 = c0();
                            c0.setType(njcVar.b);
                            c0.setTypeface(njcVar.n);
                            c0.setBaseFontSize(njcVar.m);
                            w0(c0, njcVar.p);
                            hlb swatch = c0.getSwatch();
                            swatch.a = njcVar.l;
                            c0.setSwatch(swatch);
                            qg8Var = qg8Var3;
                            c0.u(njcVar.V, njcVar.W, njcVar.j, njcVar.X);
                            i4 = i5;
                            yc1 yc1Var3 = c0;
                            yc1Var2 = yc1Var3;
                            yc1Var = yc1Var3;
                        }
                    } else {
                        qg8Var = qg8Var3;
                        if (b3 == b) {
                            ?? f0 = f0(false);
                            f0.setType(njcVar.b);
                            f0.setTypeface(njcVar.n);
                            f0.setBaseFontSize(njcVar.m);
                            SpannableString spannableString = new SpannableString(njcVar.j);
                            ArrayList arrayList2 = njcVar.k;
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (i6 < size2) {
                                Object obj = arrayList2.get(i6);
                                i6++;
                                mjc mjcVar = (mjc) obj;
                                ArrayList arrayList3 = arrayList2;
                                gm gmVar = new gm(mjcVar.document_id, f0.getFontMetricsInt());
                                int i7 = mjcVar.offset;
                                spannableString.setSpan(gmVar, i7, mjcVar.length + i7, 33);
                                i5 = i5;
                                arrayList2 = arrayList3;
                            }
                            i4 = i5;
                            CharSequence m = yw3.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (vw3VarArr = (vw3[]) ((Spanned) m).getSpans(0, m.length(), vw3.class)) != null) {
                                for (vw3 vw3Var : vw3VarArr) {
                                    vw3Var.b = 0.85f;
                                }
                            }
                            f0.setText(m);
                            w0(f0, njcVar.p);
                            hlb swatch2 = f0.getSwatch();
                            swatch2.a = njcVar.l;
                            f0.setSwatch(swatch2);
                            yc1Var = f0;
                        } else {
                            i4 = i5;
                            byte b4 = b2;
                            if (b3 == b4) {
                                ?? d0 = d0(njcVar.j, false);
                                d0.D0 = false;
                                if ((njcVar.b & b4) != 0) {
                                    d0.r(false);
                                }
                                if ((njcVar.b & 16) != 0) {
                                    d0.t(false);
                                }
                                ViewGroup.LayoutParams layoutParams2 = d0.getLayoutParams();
                                layoutParams2.width = njcVar.q;
                                layoutParams2.height = njcVar.r;
                                yc1Var = d0;
                            } else {
                                i5 = i4 + 1;
                                qg8Var3 = qg8Var;
                                z2 = false;
                                b = 1;
                                b2 = 2;
                                size = i3;
                            }
                        }
                    }
                }
                yc1Var.setX((njcVar.c * this.H0.a) - (((1.0f - njcVar.v) * njcVar.q) / f));
                yc1Var.setY((njcVar.d * this.H0.b) - (((1.0f - njcVar.v) * njcVar.r) / f));
                yc1Var.setPosition(new PointF((njcVar.q / f) + yc1Var.getX(), (njcVar.r / f) + yc1Var.getY()));
                yc1Var.setScale(njcVar.v);
                yc1Var.setRotation((float) (((-njcVar.e) / 3.141592653589793d) * 180.0d));
                i5 = i4 + 1;
                qg8Var3 = qg8Var;
                z2 = false;
                b = 1;
                b2 = 2;
                size = i3;
            }
        }
        final qg8 qg8Var4 = qg8Var3;
        this.P0.setVisibility(4);
        b6 b6Var = new b6(context, (byte) 18);
        this.O0 = b6Var;
        addView(b6Var);
        ?? frameLayout = new FrameLayout(context);
        this.R0 = frameLayout;
        frameLayout.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(frameLayout, rxe.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.m1 = imageView;
        imageView.setImageResource(2131232550);
        imageView.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
        imageView.setBackground(zsb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                qg8 qg8Var5 = qg8Var4;
                switch (b5) {
                    case 0:
                        r16 r16Var2 = qg8Var5.M0;
                        if (r16Var2 != null && (r16Var2.getCurrentBrush() instanceof g11)) {
                            r16Var2.b();
                            qg8Var5.j1.setSelectedIndex(1);
                            qg8Var5.s((h11) h11.a.get(0));
                            return;
                        }
                        qg8Var5.v0.c();
                        return;
                    case 1:
                        r16 r16Var3 = qg8Var5.M0;
                        bec becVar2 = qg8Var5.v0;
                        if (becVar2.a()) {
                            if (r16Var3 != null && (r16Var3.getCurrentBrush() instanceof g11)) {
                                r16Var3.b();
                                qg8Var5.j1.setSelectedIndex(1);
                                qg8Var5.s((h11) h11.a.get(0));
                            }
                            r16Var3.a();
                            becVar2.c.clear();
                            becVar2.b.clear();
                            gl.d3(new cxb(becVar2, (byte) 14));
                            qg8Var5.P0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        o54 o54Var = qg8Var5.I0;
                        if (o54Var instanceof sqb) {
                            gl.u1(((sqb) o54Var).getFocusedView());
                        }
                        if (qg8Var5.a2) {
                            qg8Var5.i0(false);
                        }
                        qg8Var5.s0(qg8Var5.I0);
                        qg8Var5.t0(null, true);
                        return;
                    default:
                        qg8Var5.t0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, rxe.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(zsb.f0(822083583, 7, -1));
        linearLayout.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(ue6.M0(2131746986, null));
        linearLayout.addView(nf4.k(context, 2131232551), rxe.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, rxe.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new i10((byte) 8));
        frameLayout.addView(linearLayout, rxe.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.o1 = textView2;
        textView2.setBackground(zsb.f0(822083583, 7, -1));
        textView2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        textView2.setText(ue6.M0(2131746998, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(gl.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                qg8 qg8Var5 = qg8Var4;
                switch (b5) {
                    case 0:
                        r16 r16Var2 = qg8Var5.M0;
                        if (r16Var2 != null && (r16Var2.getCurrentBrush() instanceof g11)) {
                            r16Var2.b();
                            qg8Var5.j1.setSelectedIndex(1);
                            qg8Var5.s((h11) h11.a.get(0));
                            return;
                        }
                        qg8Var5.v0.c();
                        return;
                    case 1:
                        r16 r16Var3 = qg8Var5.M0;
                        bec becVar2 = qg8Var5.v0;
                        if (becVar2.a()) {
                            if (r16Var3 != null && (r16Var3.getCurrentBrush() instanceof g11)) {
                                r16Var3.b();
                                qg8Var5.j1.setSelectedIndex(1);
                                qg8Var5.s((h11) h11.a.get(0));
                            }
                            r16Var3.a();
                            becVar2.c.clear();
                            becVar2.b.clear();
                            gl.d3(new cxb(becVar2, (byte) 14));
                            qg8Var5.P0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        o54 o54Var = qg8Var5.I0;
                        if (o54Var instanceof sqb) {
                            gl.u1(((sqb) o54Var).getFocusedView());
                        }
                        if (qg8Var5.a2) {
                            qg8Var5.i0(false);
                        }
                        qg8Var5.s0(qg8Var5.I0);
                        qg8Var5.t0(null, true);
                        return;
                    default:
                        qg8Var5.t0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = vo8.l(frameLayout, textView2, rxe.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.p1 = l;
        l.setBackground(zsb.f0(822083583, 7, -1));
        l.setText(ue6.M0(2131752058, null));
        l.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(gl.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                qg8 qg8Var5 = qg8Var4;
                switch (b5) {
                    case 0:
                        r16 r16Var2 = qg8Var5.M0;
                        if (r16Var2 != null && (r16Var2.getCurrentBrush() instanceof g11)) {
                            r16Var2.b();
                            qg8Var5.j1.setSelectedIndex(1);
                            qg8Var5.s((h11) h11.a.get(0));
                            return;
                        }
                        qg8Var5.v0.c();
                        return;
                    case 1:
                        r16 r16Var3 = qg8Var5.M0;
                        bec becVar2 = qg8Var5.v0;
                        if (becVar2.a()) {
                            if (r16Var3 != null && (r16Var3.getCurrentBrush() instanceof g11)) {
                                r16Var3.b();
                                qg8Var5.j1.setSelectedIndex(1);
                                qg8Var5.s((h11) h11.a.get(0));
                            }
                            r16Var3.a();
                            becVar2.c.clear();
                            becVar2.b.clear();
                            gl.d3(new cxb(becVar2, (byte) 14));
                            qg8Var5.P0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        o54 o54Var = qg8Var5.I0;
                        if (o54Var instanceof sqb) {
                            gl.u1(((sqb) o54Var).getFocusedView());
                        }
                        if (qg8Var5.a2) {
                            qg8Var5.i0(false);
                        }
                        qg8Var5.s0(qg8Var5.I0);
                        qg8Var5.t0(null, true);
                        return;
                    default:
                        qg8Var5.t0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = vo8.l(frameLayout, l, rxe.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.q1 = l2;
        l2.setBackground(zsb.f0(822083583, 7, -1));
        l2.setText(ue6.M0(2131751311, null));
        l2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(gl.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                qg8 qg8Var5 = qg8Var4;
                switch (b5) {
                    case 0:
                        r16 r16Var2 = qg8Var5.M0;
                        if (r16Var2 != null && (r16Var2.getCurrentBrush() instanceof g11)) {
                            r16Var2.b();
                            qg8Var5.j1.setSelectedIndex(1);
                            qg8Var5.s((h11) h11.a.get(0));
                            return;
                        }
                        qg8Var5.v0.c();
                        return;
                    case 1:
                        r16 r16Var3 = qg8Var5.M0;
                        bec becVar2 = qg8Var5.v0;
                        if (becVar2.a()) {
                            if (r16Var3 != null && (r16Var3.getCurrentBrush() instanceof g11)) {
                                r16Var3.b();
                                qg8Var5.j1.setSelectedIndex(1);
                                qg8Var5.s((h11) h11.a.get(0));
                            }
                            r16Var3.a();
                            becVar2.c.clear();
                            becVar2.b.clear();
                            gl.d3(new cxb(becVar2, (byte) 14));
                            qg8Var5.P0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        o54 o54Var = qg8Var5.I0;
                        if (o54Var instanceof sqb) {
                            gl.u1(((sqb) o54Var).getFocusedView());
                        }
                        if (qg8Var5.a2) {
                            qg8Var5.i0(false);
                        }
                        qg8Var5.s0(qg8Var5.I0);
                        qg8Var5.t0(null, true);
                        return;
                    default:
                        qg8Var5.t0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, rxe.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        u16 u16Var = new u16(qg8Var4, context);
        this.S0 = u16Var;
        u16Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), 0);
        u16Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(u16Var, rxe.e(-1, 104, 80));
        if (bitmap2 != null) {
            z = true;
        } else {
            z = false;
        }
        uz7 uz7Var = new uz7(context, z);
        this.j1 = uz7Var;
        uz7Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        uz7Var.setDelegate(this);
        uz7Var.setSelectedIndex(1);
        u16Var.addView(uz7Var, rxe.c(48.0f, -1));
        rz7 rz7Var = new rz7(context);
        this.k1 = rz7Var;
        rz7Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        rz7Var.setVisibility(8);
        rz7Var.setDelegate(this);
        rz7Var.setAlignment(gb8.e(i).g);
        u16Var.addView(rz7Var, rxe.c(48.0f, -1));
        yc ycVar = new yc(qg8Var4, context);
        this.T0 = ycVar;
        addView(ycVar, rxe.c(-1.0f, -1));
        c08 c08Var = new c08(context);
        this.l1 = c08Var;
        c08Var.setVisibility(8);
        c08Var.setOnItemClickListener(new aj4(qg8Var4, (byte) 7));
        rz7Var.setTypefaceListView(c08Var);
        ycVar.addView(c08Var, rxe.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.r1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.r1.setColor(1728053247);
        this.r1.setStrokeWidth(Math.max(2, gl.M(1.0f)));
        this.s1.setColor(zsb.v0(zsb.G8, this.G1));
        t16 t16Var = new t16(qg8Var4, context);
        this.w1 = t16Var;
        t16Var.setVisibility(8);
        t16Var.setColorPalette(gb8.e(i));
        t16Var.setColorListener(new b16(qg8Var4, (byte) 0));
        u16Var.addView(t16Var, rxe.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        hz7 hz7Var = new hz7(context);
        this.q0 = hz7Var;
        hz7Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        hz7Var.setBackground(zsb.f0(1090519039, 1, -1));
        u16Var.addView(hz7Var, rxe.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        mz7 mz7Var = new mz7(context);
        this.r0 = mz7Var;
        mz7Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        mz7Var.setBackground(zsb.f0(1090519039, 1, -1));
        mz7Var.setOnClickListener(new zy4(qg8Var4, context, bitmap2, (byte) 5));
        u16Var.addView(mz7Var, rxe.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        l18 l18Var = new l18(context);
        this.b1 = l18Var;
        l18Var.setColorSwatch(this.A1);
        l18Var.setRenderView(this.M0);
        l18Var.setValueOverride(this.c1);
        this.A1.c = this.c1.get();
        l18Var.setOnUpdate(new lm3(qg8Var4, i, (byte) 17));
        addView(l18Var, rxe.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.U0 = frameLayout2;
        addView(frameLayout2, rxe.c(-1.0f, -1));
        this.z1.setStyle(style);
        this.z1.setStrokeWidth(gl.M(2.0f));
        u0(this.A1, null);
        s((h11) h11.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = gl.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), gl.M(100.0f), (int) (point.y * 0.65d))));
        }
    }

    public ViewGroup getBarView() {
        if (this.W0 == 2) {
            return this.k1;
        }
        return this.j1;
    }

    private int getFrameRotation() {
        int i = this.e1;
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

    private mra getPaintingSize() {
        int i;
        mra mraVar = this.H0;
        if (mraVar != null) {
            return mraVar;
        }
        Bitmap bitmap = this.t0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = sja.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        mra mraVar2 = new mra(width, height);
        float f = i;
        mraVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        mraVar2.b = floor;
        if (floor > f) {
            mraVar2.b = f;
            mraVar2.a = (float) Math.floor((f * width) / height);
        }
        this.H0 = mraVar2;
        return mraVar2;
    }

    public void setNewColor(int i) {
        hlb hlbVar = this.A1;
        int i2 = hlbVar.a;
        hlbVar.a = i;
        u0(hlbVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new bn(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.K0 = i;
        o54 o54Var = this.I0;
        if (o54Var instanceof sqb) {
            ((sqb) o54Var).setType(i);
        }
        gb8 e = gb8.e(this.F1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.k1.setOutlineType(i);
    }

    public void setTextWeightRange(o54 o54Var) {
        boolean z = o54Var instanceof yc1;
        l18 l18Var = this.b1;
        if (z) {
            l18Var.b(0.3f, 1.1f);
        } else {
            l18Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        f7 f7Var = new f7(this, context);
        this.V0 = f7Var;
        f7Var.setClipToPadding(false);
        this.V0.setOrientation(0);
        this.S0.addView(this.V0, rxe.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.g1 = textView;
        textView.setText(ue6.M0(2131746996, null).toUpperCase());
        TextView textView2 = this.g1;
        int i = zsb.i6;
        z06 z06Var = this.G1;
        xtb.R(textView2, zsb.f0(zsb.v0(i, z06Var), 7, -1), null, xtb.M(i), z06Var);
        this.g1.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        this.g1.setTextColor(-1);
        this.g1.setTextSize(1, 14.0f);
        this.g1.setGravity(1);
        this.g1.setTypeface(gl.o());
        this.g1.setSingleLine();
        this.g1.setOnClickListener(new y06(this, (byte) 0));
        this.V0.addView(this.g1, rxe.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.h1 = textView3;
        textView3.setText(ue6.M0(2131746995, null).toUpperCase());
        xtb.R(this.h1, zsb.f0(zsb.v0(i, z06Var), 7, -1), null, xtb.M(i), z06Var);
        this.h1.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        this.h1.setOnClickListener(new y06(this, (byte) 1));
        this.h1.setTextColor(-1);
        this.h1.setTextSize(1, 14.0f);
        this.h1.setGravity(1);
        this.h1.setTypeface(gl.o());
        this.h1.setAlpha(0.6f);
        this.h1.setSingleLine();
        this.V0.addView(this.h1, rxe.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.i1 = textView4;
        textView4.setText(ue6.M0(2131746994, null).toUpperCase());
        xtb.R(this.i1, zsb.f0(zsb.v0(i, z06Var), 7, -1), null, xtb.M(i), z06Var);
        this.i1.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        this.i1.setTextColor(-1);
        this.i1.setTextSize(1, 14.0f);
        this.i1.setGravity(1);
        this.i1.setTypeface(gl.o());
        this.i1.setAlpha(0.6f);
        this.i1.setSingleLine();
        this.i1.setOnClickListener(new y06(this, (byte) 4));
        this.V0.addView(this.i1, rxe.l(1.0f, 0, -2));
    }

    public static void w0(sqb sqbVar, int i) {
        int i2;
        sqbVar.setAlign(i);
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
        sqbVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = ue6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        sqbVar.getEditText().setTextAlignment(i3);
    }

    @Override
    public final void A(o54 o54Var) {
        int[] h0 = h0(o54Var);
        A0(new j16(this, o54Var, (byte) 2), this, 51, h0[0], h0[1] - gl.M(32.0f));
    }

    public final void A0(Runnable runnable, y16 y16Var, int i, int i2, int i3) {
        m8 m8Var = this.H1;
        if (m8Var != null && m8Var.isShowing()) {
            this.H1.d(true);
            return;
        }
        if (this.I1 == null) {
            this.J1 = new Rect();
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), this.G1);
            this.I1 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(true);
            this.I1.setBackgroundColor(-14145495);
            this.I1.setOnTouchListener(new a7(this, (byte) 8));
            this.I1.setDispatchKeyEventListener(new f16(this));
            this.I1.setShownFromBottom(true);
        }
        this.I1.d();
        runnable.run();
        if (this.H1 == null) {
            m8 m8Var2 = new m8(this.I1, -2, -2);
            this.H1 = m8Var2;
            m8Var2.b = true;
            m8Var2.setAnimationStyle(2131755191);
            this.H1.setOutsideTouchable(true);
            this.H1.setClippingEnabled(true);
            this.H1.setInputMethodMode(2);
            this.H1.setSoftInputMode(0);
            this.H1.getContentView().setFocusableInTouchMode(true);
            this.H1.setOnDismissListener(new x6(this, (byte) 5));
        }
        this.I1.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE));
        this.H1.setFocusable(true);
        this.H1.showAtLocation(y16Var, i, i2 - (this.I1.getMeasuredWidth() / 2), i3 - this.I1.getMeasuredHeight());
        m8.i(this.I1);
    }

    public final void B0(boolean z) {
        float f;
        if (this.u1 != z) {
            this.u1 = z;
            qua quaVar = this.v1;
            if (quaVar != null) {
                quaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            qua quaVar2 = new qua(new vm4(f));
            this.v1 = quaVar2;
            rua ruaVar = new rua();
            if (!z) {
                f2 = 0.0f;
            }
            ruaVar.i = f2;
            ruaVar.b(1250.0f);
            ruaVar.a(1.0f);
            quaVar2.m = ruaVar;
            if (z) {
                c08 c08Var = this.l1;
                c08Var.setAlpha(0.0f);
                c08Var.setVisibility(0);
            }
            this.v1.b(new s10(this, (byte) 5));
            this.v1.a(new g16(this, z, (byte) 0));
            this.v1.h();
        }
    }

    public final void C0() {
        tc1 tc1Var = this.P1;
        if (tc1Var != null) {
            tc1Var.b.c();
            uc1 uc1Var = tc1Var.c;
            if (uc1Var != null) {
                uc1Var.e();
                tc1Var.c = null;
            }
        }
        this.M0.h();
        this.P0.setVisibility(8);
        this.O0.setVisibility(8);
        this.w0.postRunnable(new on3((byte) 20));
    }

    @Override
    public final void D() {
        B0(true);
    }

    public final PointF D0(o54 o54Var) {
        float f = 200.0f;
        jr6 jr6Var = this.x0;
        if (jr6Var != null) {
            f = 200.0f / jr6Var.c;
        }
        if (o54Var != null) {
            PointF position = o54Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = 100.0f;
        if (jr6Var != null) {
            f2 = 100.0f / jr6Var.c;
        }
        PointF b0 = b0();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                s16 s16Var = this.P0;
                if (i >= s16Var.getChildCount()) {
                    break;
                }
                View childAt = s16Var.getChildAt(i);
                if (childAt instanceof o54) {
                    PointF position2 = ((o54) childAt).getPosition();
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
        if (this.W0 != i && this.X0 != i) {
            ValueAnimator valueAnimator = this.Z0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.W0;
            ViewGroup viewGroup3 = this.k1;
            ViewGroup viewGroup4 = this.j1;
            if (i2 == 0) {
                viewGroup = viewGroup4;
            } else if (i2 == 2) {
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            this.X0 = i;
            if (i == 0) {
                viewGroup2 = viewGroup4;
            } else if (i == 2) {
                viewGroup2 = viewGroup3;
            } else {
                viewGroup2 = null;
            }
            int i3 = this.F1;
            gb8 e = gb8.e(i3);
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
            int c = gb8.e(i3).c();
            hlb hlbVar = this.A1;
            hlbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.O1 = z2;
            u0(hlbVar, null);
            this.O1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.Z0 = duration;
            duration.setInterpolator(q53.f);
            this.Z0.addUpdateListener(new mk(this, viewGroup, viewGroup2, (byte) 2));
            this.Z0.addListener(new sq1(this, viewGroup, viewGroup2, i, (byte) 3));
            this.Z0.start();
        }
    }

    public final void F0() {
        int i = 0;
        while (true) {
            s16 s16Var = this.P0;
            if (i < s16Var.getChildCount()) {
                View childAt = s16Var.getChildAt(i);
                if (childAt != this.I0) {
                    if (childAt instanceof o54) {
                        o54 o54Var = (o54) childAt;
                        if (!o54Var.n0 && o54Var.l0 <= 0.0f) {
                        }
                    }
                    i++;
                }
                ((o54) childAt).m();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void L(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > gl.M(50.0f) && this.b2 && !gl.E && !gl.P1()) {
            if (z) {
                this.f2 = i;
                fg7.d1().edit().putInt("kbd_height_land3", this.f2).commit();
            } else {
                this.e2 = i;
                fg7.d1().edit().putInt("kbd_height", this.e2).commit();
            }
        }
        if (this.a2) {
            if (z) {
                i2 = this.f2;
            } else {
                i2 = this.e2;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = gl.q.x;
            if (i3 != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.Z1.setLayoutParams(layoutParams);
                this.d2 = layoutParams.height;
                requestLayout();
                s06 s06Var = ((qg8) this).j2.L1;
                if (s06Var != null) {
                    s06Var.a();
                }
                getHeight();
            }
        }
        if (this.g2 == i && this.h2 == z) {
            getHeight();
            return;
        }
        this.g2 = i;
        this.h2 = z;
        boolean z4 = this.b2;
        o54 o54Var = this.I0;
        if (o54Var instanceof sqb) {
            if (((sqb) o54Var).getEditText().isFocused() && i > 0) {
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
            z0(0);
        }
        if (this.d2 != 0 && !(z3 = this.b2) && z3 != z4 && !this.a2) {
            this.d2 = 0;
            requestLayout();
            s06 s06Var2 = ((qg8) this).j2.L1;
            if (s06Var2 != null) {
                s06Var2.a();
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new j16(this, (o54) view, (byte) 1)).start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.G8));
        hashSet.add(Integer.valueOf(zsb.h5));
        hashSet.add(Integer.valueOf(zsb.j5));
        hashSet.add(Integer.valueOf(zsb.r5));
        hashSet.add(Integer.valueOf(zsb.zf));
        hashSet.add(Integer.valueOf(zsb.Cf));
        hashSet.add(Integer.valueOf(zsb.Ff));
        hashSet.add(Integer.valueOf(zsb.Jf));
        hashSet.add(Integer.valueOf(zsb.Ef));
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.Di));
        hashSet.add(Integer.valueOf(zsb.wi));
        hashSet.add(Integer.valueOf(zsb.vi));
        hashSet.add(Integer.valueOf(zsb.xi));
        hashSet.add(Integer.valueOf(zsb.yi));
        hashSet.add(Integer.valueOf(zsb.Bf));
        hashSet.add(Integer.valueOf(zsb.Af));
        hashSet.add(Integer.valueOf(zsb.a7));
        hashSet.add(Integer.valueOf(zsb.m7));
        hashSet.add(Integer.valueOf(zsb.l7));
        hashSet.add(Integer.valueOf(zsb.n7));
        hashSet.add(Integer.valueOf(zsb.d6));
        hashSet.add(Integer.valueOf(zsb.d7));
    }

    @Override
    public final void b() {
        setTextType((this.K0 + 1) % 4);
    }

    public final PointF b0() {
        jr6 jr6Var;
        mra paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.x0 != null) {
            double radians = (float) Math.toRadians(-(jr6Var.k + jr6Var.d));
            float cos = (float) ((Math.cos(radians) * jr6Var.a) - (Math.sin(radians) * jr6Var.b));
            float d = (float) vo8.d(radians, jr6Var.b, Math.sin(radians) * jr6Var.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    @Override
    public final void c(int i) {
        o54 o54Var = this.I0;
        if (o54Var instanceof sqb) {
            w0((sqb) o54Var, i);
            gb8 e = gb8.e(this.F1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final yc1 c0() {
        ((qg8) this).j2.h0.isFocusable();
        mra paintingSize = getPaintingSize();
        PointF b0 = b0();
        b0.y *= 1.5f;
        yc1 yc1Var = new yc1(getContext(), b0, (int) ((paintingSize.a / 9.0f) * 0.5f), new hlb(1.0f, this.A1.c, -1));
        float f = paintingSize.a / 9.0f;
        c16 c16Var = new c16(this, (byte) 2);
        yc1Var.y0 = (int) (0.5f * f);
        yc1Var.z0 = (int) (f * 2.0f);
        yc1Var.A0 = c16Var;
        yc1Var.B0 = true;
        yc1Var.setStickyX(2);
        yc1Var.setDelegate(this);
        yc1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        yc1Var.setTypeface(gb8.e(this.F1).j);
        yc1Var.setType(3);
        tc1 tc1Var = this.P1;
        if (tc1Var != null) {
            tc1Var.b(yc1Var);
        } else {
            final eo3 eo3Var = this.R1;
            Objects.requireNonNull(eo3Var);
            yc1Var.setPositionProvider(new t25(eo3Var, (byte) 18));
            yc1Var.setOnEditing(new phc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            eo3Var.f(((Boolean) obj).booleanValue());
                            return;
                        default:
                            eo3Var.H(((Long) obj).longValue());
                            return;
                    }
                }
            });
            yc1Var.setOnSeek(new phc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            eo3Var.f(((Boolean) obj).booleanValue());
                            return;
                        default:
                            eo3Var.H(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.P0.addView(yc1Var, rxe.c(-2.0f, -2));
        w0(yc1Var, 1);
        jr6 jr6Var = this.x0;
        if (jr6Var != null) {
            yc1Var.j(1.0f / jr6Var.c);
            yc1Var.f(-(jr6Var.k + jr6Var.d));
        }
        return yc1Var;
    }

    public final ce8 d0(String str, boolean z) {
        float f;
        mra mraVar;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            zd4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        s16 s16Var = this.P0;
        if (i > 0) {
            float floor = (float) Math.floor(s16Var.getMeasuredWidth() * 0.5d);
            mraVar = new mra(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(s16Var.getMeasuredHeight() * 0.5d);
            mraVar = new mra(f * floor2, floor2);
        }
        mra mraVar2 = mraVar;
        Pair O0 = gl.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = mraVar2.a;
            mraVar2.a = mraVar2.b;
            mraVar2.b = f2;
        }
        Context context = getContext();
        PointF b0 = b0();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        ce8 ce8Var = new ce8(context, b0, mraVar2, str, intValue);
        ce8Var.setDelegate(this);
        s16Var.addView(ce8Var);
        if (z) {
            r0(ce8Var);
            t0(ce8Var, true);
        }
        return ce8Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        s16 s16Var;
        sqb sqbVar;
        String str;
        if (i == kr7.F5 && (s16Var = this.P0) != null) {
            for (int i3 = 0; i3 < s16Var.getChildCount(); i3++) {
                View childAt = s16Var.getChildAt(i3);
                if ((childAt instanceof sqb) && (str = (sqbVar = (sqb) childAt).C0) != null) {
                    sqbVar.setTypeface(str);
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
        jr6 jr6Var;
        b6 b6Var;
        int i = 0;
        s16 s16Var = this.P0;
        if (view == s16Var) {
            float d = this.T1.d(this.M1);
            if (d > 0.0f) {
                int p1 = zsb.p1(d, 1090519039);
                Paint paint = this.U1;
                paint.setShadowLayer(gl.M(24.0f * d), 0.0f, 0.0f, p1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas.translate(s16Var.getX(), s16Var.getY());
                canvas.scale(s16Var.getScaleX(), s16Var.getScaleY(), s16Var.getWidth() / 2.0f, s16Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, s16Var.getWidth(), s16Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, s16Var.getWidth(), s16Var.getHeight(), this.V1);
                canvas.restore();
            }
        }
        if ((view == this.M0 || view == this.N0 || ((view == s16Var && s16Var.getClipChildren()) || (view == (b6Var = this.O0) && b6Var.getClipChildren()))) && (jr6Var = this.x0) != null) {
            canvas.save();
            if (!this.L0) {
                i = gl.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = jr6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * jr6Var.e)) / jr6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * jr6Var.f)) / jr6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.B0;
            float additionalBottom = (((getAdditionalBottom() + (((getMeasuredHeight() - this.d2) - currentActionBarHeight) - gl.M(48.0f))) - scaleY) / 2.0f) + gl.M(8.0f) + i + this.C0;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final defpackage.o16 e0(java.lang.Object r24, org.telegram.tgnet.TLRPC.Document r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y16.e0(java.lang.Object, org.telegram.tgnet.TLRPC$Document, boolean):o16");
    }

    public final sqb f0(boolean z) {
        ((qg8) this).j2.h0.isFocusable();
        mra paintingSize = getPaintingSize();
        PointF D0 = D0(null);
        sqb sqbVar = new sqb(getContext(), D0, (int) (paintingSize.a / 9.0f), "", this.A1, this.K0);
        float f = paintingSize.a / 9.0f;
        c16 c16Var = new c16(this, (byte) 3);
        sqbVar.y0 = (int) (0.5f * f);
        sqbVar.z0 = (int) (f * 2.0f);
        sqbVar.A0 = c16Var;
        float f2 = D0.x;
        s16 s16Var = this.P0;
        if (f2 == s16Var.getMeasuredWidth() / 2.0f) {
            sqbVar.setStickyX(2);
        }
        if (D0.y == s16Var.getMeasuredHeight() / 2.0f) {
            sqbVar.setStickyY(2);
        }
        sqbVar.setDelegate(this);
        sqbVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.F1;
        sqbVar.setTypeface(gb8.e(i).j);
        sqbVar.setType(gb8.e(i).h);
        s16Var.addView(sqbVar, rxe.c(-2.0f, -2));
        jr6 jr6Var = this.x0;
        if (jr6Var != null) {
            sqbVar.j(1.0f / jr6Var.c);
            sqbVar.f(-(jr6Var.k + jr6Var.d));
        }
        if (z) {
            r0(sqbVar);
            sqbVar.q();
            t0(sqbVar, false);
            sqbVar.getFocusedView().requestFocus();
            gl.F3(sqbVar.getFocusedView());
            this.J0 = true;
            int i2 = gb8.e(i).g;
            rz7 rz7Var = this.k1;
            rz7Var.d(i2, true);
            rz7Var.setOutlineType(gb8.e(i).h);
        }
        return sqbVar;
    }

    public final void g0() {
        o54 o54Var = this.I0;
        if ((o54Var instanceof sqb) && !this.J0) {
            sqb sqbVar = (sqb) o54Var;
            if (sqbVar instanceof yc1) {
                yc1 yc1Var = (yc1) sqbVar;
                yc1Var.z();
                if (yc1Var.E0 == null) {
                    return;
                }
            }
            this.J0 = true;
            sqbVar.q();
            View focusedView = sqbVar.getFocusedView();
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
        return this.q0;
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
        jr6 jr6Var = this.x0;
        if (jr6Var != null) {
            return jr6Var.d + jr6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.r0;
    }

    public long getLcm() {
        return this.f1.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        gm[] gmVarArr;
        s16 s16Var = this.P0;
        int childCount = s16Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = s16Var.getChildAt(i);
            if (childAt instanceof t8b) {
                TLRPC.Document sticker = ((t8b) childAt).getSticker();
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
            } else if (childAt instanceof sqb) {
                CharSequence text = ((sqb) childAt).getText();
                if ((text instanceof Spanned) && (gmVarArr = (gm[]) ((Spanned) text).getSpans(0, text.length(), gm.class)) != null) {
                    for (gm gmVar : gmVarArr) {
                        if (gmVar != null) {
                            TLRPC.Document document = gmVar.document;
                            if (document == null) {
                                document = vl.e(this.F1, gmVar.getDocumentId());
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
        return this.s0;
    }

    public int getPKeyboardHeight() {
        return 0;
    }

    public ff9 getRenderView() {
        return this.M0;
    }

    public float getSelectedEntityBottom() {
        o54 o54Var = this.I0;
        s16 s16Var = this.P0;
        if (o54Var == null) {
            return getY() + s16Var.getMeasuredHeight();
        }
        int[] iArr = new int[2];
        o54Var.getLocationInWindow(iArr);
        return (s16Var.getScaleY() * this.I0.getHeight()) + iArr[1];
    }

    public hsb getThanosEffect() {
        if (!hsb.c()) {
            return null;
        }
        if (this.Q0 == null) {
            hsb hsbVar = new hsb(getContext(), new c16(this, (byte) 0));
            this.Q0 = hsbVar;
            addView(hsbVar);
        }
        return this.Q0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.I0 != null) {
            t0(null, true);
        }
        float x = motionEvent.getX();
        r16 r16Var = this.M0;
        float translationX = ((x - r16Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / r16Var.getScaleX();
        float y = ((((motionEvent.getY() - r16Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + gl.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / r16Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-r16Var.getRotation());
        double d2 = y;
        float measuredWidth = (r16Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (r16Var.getMeasuredHeight() / 2.0f) + ((float) vo8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        r16Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final int[] h0(o54 o54Var) {
        float[] fArr = this.X1;
        fArr[0] = o54Var.getWidth() / 2.0f;
        fArr[1] = o54Var.getHeight() / 2.0f;
        o54Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + o54Var.getLeft();
        fArr[1] = fArr[1] + o54Var.getTop();
        ViewParent parent = o54Var.getParent();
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
        int[] iArr = this.Y1;
        iArr[0] = round;
        int round2 = Math.round(fArr[1]);
        iArr[1] = round2;
        Point point = gl.q;
        double d = iArr[0] - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.P0.getRotation());
        double d2 = round2 - (point.y / 2.0f);
        iArr[0] = (point.x / 2) + ((int) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        iArr[1] = (point.y / 2) + ((int) vo8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override
    public final boolean i(o54 o54Var) {
        return t0(o54Var, true);
    }

    public final void i0(boolean z) {
        if (this.a2) {
            z0(0);
        }
        if (z) {
            w34 w34Var = this.Z1;
            if (w34Var != null && w34Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Z1.getMeasuredHeight());
                ofFloat.addUpdateListener(new d16(this, (byte) 0));
                this.c2 = true;
                ofFloat.addListener(new p16(this, (byte) 1));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(gb.w);
                ofFloat.start();
                return;
            }
            j0();
        }
    }

    public final void j0() {
        w34 w34Var;
        s06 s06Var;
        if (this.d2 > 0 && (s06Var = ((qg8) this).j2.L1) != null) {
            s06Var.a();
        }
        if (!this.a2 && (w34Var = this.Z1) != null && w34Var.getVisibility() != 8) {
            this.Z1.setVisibility(8);
        }
        this.d2 = 0;
    }

    public final void k0() {
        boolean z;
        boolean z2;
        Bitmap bitmap = this.u0;
        i33 i33Var = null;
        try {
            try {
                p94 p94Var = new p94(getContext());
                p94Var.g(1);
                p94Var.f(1);
                p94Var.b = false;
                q94 a = p94Var.a();
                if (!a.c.k()) {
                    if (r11.a) {
                        zd4.d("face detection is not operational");
                    }
                } else {
                    un3 un3Var = new un3((byte) 4);
                    bd0 bd0Var = (bd0) un3Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    un3Var.d = bitmap;
                    bd0Var.a = width;
                    bd0Var.b = height;
                    bd0Var.c = getFrameRotation();
                    if (((ByteBuffer) un3Var.c) == null && ((Bitmap) un3Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(un3Var);
                        ArrayList arrayList = new ArrayList();
                        mra paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            o94 o94Var = (o94) h.get(h.keyAt(i));
                            int i2 = this.e1;
                            if (i2 % 360 != 90 && i2 % 360 != 270) {
                                z = false;
                            } else {
                                z = true;
                            }
                            wc8 wc8Var = new wc8(o94Var, bitmap, paintingSize, z);
                            if (wc8Var.d != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList.add(wc8Var);
                            }
                        }
                        this.d1 = arrayList;
                    } catch (Throwable th) {
                        zd4.g(th, true);
                    }
                }
                a.d();
            } catch (Exception e) {
                zd4.g(e, true);
                if (0 != 0) {
                    i33Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                i33Var.d();
            }
            throw th2;
        }
    }

    public final void l0(Integer num) {
        int intValue = num.intValue();
        gb8 gb8Var = this.L1;
        gb8Var.h(intValue, true);
        gb8Var.g();
        setNewColor(num.intValue());
        int d = gb8Var.d();
        t16 t16Var = this.w1;
        t16Var.setSelectedColorIndex(d);
        t16Var.getAdapter().f();
    }

    public final void m0(Integer num) {
        setNewColor(num.intValue());
        y0(false);
    }

    public final void n0() {
        t8b t8bVar;
        o54 o54Var = this.I0;
        if (o54Var != null) {
            PointF D0 = D0(o54Var);
            o54 o54Var2 = this.I0;
            boolean z = o54Var2 instanceof t8b;
            s16 s16Var = this.P0;
            if (z) {
                t8b t8bVar2 = new t8b(getContext(), (t8b) this.I0, D0);
                t8bVar2.setDelegate(this);
                s16Var.addView(t8bVar2);
                t8bVar = t8bVar2;
            } else if (o54Var2 instanceof sqb) {
                sqb sqbVar = new sqb(getContext(), (sqb) this.I0, D0);
                sqbVar.setDelegate(this);
                sqbVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                s16Var.addView(sqbVar, rxe.c(-2.0f, -2));
                t8bVar = sqbVar;
            } else {
                t8bVar = null;
            }
            r0(t8bVar);
            t0(t8bVar, true);
        }
        m8 m8Var = this.H1;
        if (m8Var != null && m8Var.isShowing()) {
            this.H1.d(true);
        }
    }

    @Override
    public final boolean o() {
        return true;
    }

    public final void o0(boolean z) {
        int i;
        int i2;
        if (this.W0 == 0) {
            int i3 = 0;
            if (z) {
                i = 2;
            } else {
                i = 0;
            }
            this.b1.setLayerType(i, null);
            if (z) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.S0.setLayerType(i2, null);
            if (z) {
                i3 = 2;
            }
            this.R0.setLayerType(i3, null);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kr7.e().b(this, kr7.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        tc1 tc1Var = this.P1;
        if (tc1Var != null) {
            tc1Var.f(null);
            uc1 uc1Var = tc1Var.c;
            if (uc1Var != null) {
                uc1Var.e();
                tc1Var.c = null;
            }
            tc1Var.a.f(false);
        }
        super.onDetachedFromWindow();
        kr7.e().n(this, kr7.F5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int Q;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        if (this.Z1 != null) {
            if (gl.P1()) {
                Q = i6 - this.Z1.getMeasuredHeight();
            } else {
                Q = (Q() + i6) - this.Z1.getMeasuredHeight();
            }
            w34 w34Var = this.Z1;
            w34Var.layout(0, Q, w34Var.getMeasuredWidth(), this.Z1.getMeasuredHeight() + Q);
        }
        if (!this.L0) {
            i7 = gl.m;
        }
        r16 r16Var = this.M0;
        int ceil = (int) Math.ceil((i5 - r16Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + jm9.v(8.0f, (((i6 - (a.getCurrentActionBarHeight() + i7)) - gl.M(48.0f)) - r16Var.getMeasuredHeight()) / 2, i7);
        r16Var.layout(ceil, additionalTop, r16Var.getMeasuredWidth() + ceil, r16Var.getMeasuredHeight() + additionalTop);
        sb sbVar = this.N0;
        sbVar.layout(ceil, additionalTop, sbVar.getMeasuredWidth() + ceil, sbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = r16Var.getMeasuredWidth();
        s16 s16Var = this.P0;
        int measuredWidth2 = ((measuredWidth - s16Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight = ((r16Var.getMeasuredHeight() - s16Var.getMeasuredHeight()) / 2) + additionalTop;
        s16Var.layout(measuredWidth2, measuredHeight, s16Var.getMeasuredWidth() + measuredWidth2, s16Var.getMeasuredHeight() + measuredHeight);
        hsb hsbVar = this.Q0;
        if (hsbVar != null) {
            hsbVar.layout(measuredWidth2, measuredHeight, s16Var.getMeasuredWidth() + measuredWidth2, s16Var.getMeasuredHeight() + measuredHeight);
        }
        b6 b6Var = this.O0;
        b6Var.layout(ceil, additionalTop, b6Var.getMeasuredWidth() + ceil, b6Var.getMeasuredHeight() + additionalTop);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        oc1 oc1Var;
        this.F0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int currentActionBarHeight2 = (((gl.q.y - a.getCurrentActionBarHeight()) - getAdditionalTop()) - getAdditionalBottom()) - gl.M(48.0f);
        Bitmap bitmap = this.t0;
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
        this.M0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        this.N0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        float f4 = f2 / this.H0.a;
        this.G0 = f4;
        s16 s16Var = this.P0;
        s16Var.setScaleX(f4);
        s16Var.setScaleY(this.G0);
        s16Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.H0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.H0.b, 1073741824));
        hsb hsbVar = this.Q0;
        if (hsbVar != null) {
            hsbVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.H0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.H0.b, 1073741824));
            this.Q0.setScaleX(this.G0);
            this.Q0.setScaleY(this.G0);
        }
        F0();
        this.O0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        measureChild(this.S0, i, i2);
        measureChild(this.b1, i, i2);
        tc1 tc1Var = this.P1;
        if (tc1Var != null && (oc1Var = tc1Var.e) != null) {
            oc1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.U0, i, i2);
        measureChild(this.T0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.d2), 1073741824));
        FrameLayout frameLayout = this.R0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), gl.M(12.0f) + gl.m, frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.F0 = false;
        if (gl.M(20.0f) >= 0 && !this.a2 && !this.c2) {
            this.F0 = true;
            j0();
            this.F0 = false;
        }
        if (gl.M(20.0f) < 0) {
            j0();
        }
        w34 w34Var = this.Z1;
        if (w34Var != null) {
            measureChild(w34Var, i, i2);
        }
    }

    @Override
    public final boolean p() {
        return !this.J0;
    }

    public final boolean p0() {
        if (this.B1) {
            y0(false);
            return true;
        } else if (this.a2) {
            i0(true);
            return true;
        } else if (!this.J0) {
            return false;
        } else {
            t0(null, true);
            return true;
        }
    }

    public abstract void q0(boolean z);

    public final void r0(o54 o54Var) {
        if (o54Var == null) {
            return;
        }
        this.v0.b(o54Var.getUUID(), new j16(this, o54Var, (byte) 0));
    }

    @Override
    public final void requestLayout() {
        if (this.F0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(h11 h11Var) {
        boolean z = h11Var instanceof b11;
        l18 l18Var = this.b1;
        if (!z && !(h11Var instanceof d11)) {
            l18Var.b(0.05f, 1.0f);
        } else {
            l18Var.b(0.4f, 1.75f);
        }
        l18Var.setDrawCenter(!(h11Var instanceof g11));
        r16 r16Var = this.M0;
        if (r16Var.getCurrentBrush() instanceof g11) {
            this.a1 = true;
        }
        r16Var.setBrush(h11Var);
        hlb hlbVar = this.A1;
        int i = hlbVar.a;
        hlbVar.a = gb8.e(this.F1).c();
        hlbVar.c = this.c1.get();
        u0(hlbVar, Integer.valueOf(i));
        this.N0.invalidate();
    }

    public final void s0(o54 o54Var) {
        o54 o54Var2 = this.I0;
        if (o54Var == o54Var2 && o54Var2 != null) {
            o54Var2.l(o54Var2.o0, false);
            this.I0 = null;
            if (o54Var instanceof sqb) {
                ValueAnimator valueAnimator = this.Z0;
                if (valueAnimator != null && this.X0 != 0) {
                    valueAnimator.cancel();
                }
                E0(0);
            }
        }
        this.P0.removeView(o54Var);
        if (o54Var != null) {
            UUID uuid = o54Var.getUUID();
            bec becVar = this.v0;
            becVar.b.remove(uuid);
            becVar.c.remove(uuid);
            gl.d3(new cxb(becVar, (byte) 14));
        }
        l18 l18Var = this.b1;
        sq3 sq3Var = this.c1;
        l18Var.setValueOverride(sq3Var);
        l18Var.setShowPreview(true);
        float f = sq3Var.get();
        hlb hlbVar = this.A1;
        hlbVar.c = f;
        u0(hlbVar, null);
    }

    public void setBlurredBackgroundDrawableForTools(ul0 ul0Var) {
        ul0Var.r(gl.M(4.0f));
        this.W1 = ul0Var;
    }

    public void setDrawShadow(boolean z) {
        this.M1 = z;
        invalidate();
        setClipChildren(!z);
    }

    public void setOffsetTranslationX(float f) {
        if (this.W0 == 0) {
            this.b1.setTranslationX(f);
        }
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.K1 = runnable;
    }

    @Override
    public final void t() {
        s06 s06Var;
        if (!this.b2 && !this.a2) {
            f0(true);
            return;
        }
        boolean z = this.a2;
        if (z && (s06Var = ((qg8) this).j2.L1) != null) {
            s06Var.e = true;
        }
        z0(!z ? 1 : 0);
        if (z) {
            o54 o54Var = this.I0;
            if (o54Var instanceof sqb) {
                gl.F3(((sqb) o54Var).getEditText());
            }
        }
    }

    public final boolean t0(o54 o54Var, boolean z) {
        y16 y16Var;
        boolean z2;
        int i;
        int i2;
        boolean z3 = o54Var instanceof sqb;
        if (z3 && ((i2 = this.X0) != -1 ? i2 != 2 : this.W0 != 2)) {
            ValueAnimator valueAnimator = this.Z0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.B1) {
                y0(false);
            }
            E0(2);
        }
        if (z3 && z) {
            sqb sqbVar = (sqb) o54Var;
            int gravity = sqbVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            rz7 rz7Var = this.k1;
            rz7Var.setAlignment(i);
            rz7Var.setTypeface(sqbVar.getTypeface().a);
            rz7Var.e(sqbVar.getType(), true);
            this.T0.invalidate();
        }
        o54 o54Var2 = this.I0;
        if (o54Var2 != null) {
            if (o54Var2 == o54Var) {
                boolean z4 = this.J0;
                if (!z4 && (o54Var2 instanceof yc1) && !o54Var.f0) {
                    g0();
                    return true;
                } else if (!z4) {
                    int[] h0 = h0(o54Var2);
                    A0(new j16(this, o54Var2, (byte) 2), this, 51, h0[0], h0[1] - gl.M(32.0f));
                    return true;
                } else {
                    if (o54Var2 instanceof sqb) {
                        gl.F3(((sqb) o54Var2).getFocusedView());
                        i0(false);
                    }
                    return true;
                }
            }
            y16Var = this;
            o54Var2.l(o54Var2.o0, false);
            o54 o54Var3 = y16Var.I0;
            if (o54Var3 instanceof sqb) {
                ((sqb) o54Var3).r();
                if (!z3) {
                    y16Var.J0 = false;
                    gl.u1(((sqb) y16Var.I0).getFocusedView());
                    y16Var.i0(false);
                }
            }
            z2 = true;
        } else {
            y16Var = this;
            z2 = false;
        }
        o54 o54Var4 = y16Var.I0;
        y16Var.I0 = o54Var;
        if ((o54Var4 instanceof sqb) && TextUtils.isEmpty(((sqb) o54Var4).getText()) && !(o54Var4 instanceof yc1)) {
            y16Var.s0(o54Var4);
        }
        o54 o54Var5 = y16Var.I0;
        sq3 sq3Var = y16Var.c1;
        hlb hlbVar = y16Var.A1;
        l18 l18Var = y16Var.b1;
        if (o54Var5 != null) {
            b6 b6Var = y16Var.O0;
            o54Var5.o0 = b6Var;
            o54Var5.l(b6Var, true);
            y16Var.P0.bringChildToFront(y16Var.I0);
            o54 o54Var6 = y16Var.I0;
            if (o54Var6 instanceof sqb) {
                sqb sqbVar2 = (sqb) o54Var6;
                sqbVar2.B0 = false;
                sqbVar2.getSwatch().c = hlbVar.c;
                y16Var.u0(sqbVar2.getSwatch(), null);
                y16Var.setTextWeightRange(sqbVar2);
                l18Var.setValueOverride(new l16(sqbVar2, (int) (y16Var.H0.a / 9.0f), (byte) 0));
                l18Var.setShowPreview(false);
                return true;
            }
            l18Var.setValueOverride(sq3Var);
            l18Var.setShowPreview(true);
            hlbVar.c = sq3Var.get();
            y16Var.u0(hlbVar, null);
            return true;
        }
        ValueAnimator valueAnimator2 = y16Var.Z0;
        if (valueAnimator2 != null && y16Var.X0 != 0) {
            valueAnimator2.cancel();
        }
        if (y16Var.B1) {
            y16Var.y0(false);
        }
        y16Var.E0(0);
        l18Var.setValueOverride(sq3Var);
        l18Var.setShowPreview(true);
        hlbVar.c = sq3Var.get();
        y16Var.u0(hlbVar, null);
        return z2;
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        Point point = gl.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.P0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) vo8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(hlb hlbVar, Integer num) {
        hlb hlbVar2 = this.A1;
        if (hlbVar2 != hlbVar) {
            hlbVar2.a = hlbVar.a;
            hlbVar2.b = hlbVar.b;
            hlbVar2.c = hlbVar.c;
            int i = this.F1;
            gb8.e(i).h(hlbVar.a, true);
            gb8.e(i).j(hlbVar.c);
        }
        int i2 = hlbVar.a;
        r16 r16Var = this.M0;
        r16Var.setColor(i2);
        r16Var.setBrushSize(hlbVar.c);
        int i3 = hlbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new m44(this, num, i3, (byte) 1));
            duration.start();
        } else {
            u16 u16Var = this.S0;
            if (u16Var != null) {
                u16Var.invalidate();
            }
        }
        o54 o54Var = this.I0;
        if ((o54Var instanceof sqb) && !this.O1) {
            ((sqb) o54Var).setSwatch(new hlb(hlbVar.b, hlbVar.c, hlbVar.a));
        }
    }

    @Override
    public final void updateColors() {
        this.E1.setColor(-15132391);
    }

    @Override
    public final int[] v(o54 o54Var) {
        return h0(o54Var);
    }

    public final void v0(float f) {
        this.s0 = f;
        this.R0.setTranslationY(-f);
        this.S0.setTranslationY(f);
    }

    @Override
    public final gb8 w() {
        return gb8.e(this.F1);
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
        this.y0 = f;
        this.D0 = f4;
        this.E0 = f5;
        this.z0 = f2;
        this.A0 = f3;
        this.B0 = f2;
        float f13 = f3 + 0.0f;
        this.C0 = f13;
        for (int i = 0; i < 4; i++) {
            if (i == 0) {
                view = this.P0;
            } else if (i == 1) {
                view = this.O0;
            } else if (i == 2) {
                view = this.M0;
            } else {
                view = this.N0;
            }
            jr6 jr6Var = this.x0;
            if (jr6Var != null) {
                float f14 = jr6Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    int i2 = jr6Var.k;
                    if (i2 == 90 || i2 == 270) {
                        measuredHeight = measuredWidth;
                        measuredWidth = measuredHeight;
                    }
                    float max = Math.max(f4 / ((int) (jr6Var.e * f11)), f5 / ((int) (jr6Var.f * f12)));
                    f7 = f14 * max;
                    float C = ksb.C(jr6Var.a, measuredWidth, f, max);
                    float f15 = jr6Var.c;
                    f8 = (C * f15) + f2;
                    f6 = 1.0f;
                    f9 = (jr6Var.b * measuredHeight * f * max * f15) + f13;
                    f10 = jr6Var.d + i2;
                } else {
                    return;
                }
            } else {
                f6 = 1.0f;
                if (i == 0) {
                    f7 = this.G0 * 1.0f;
                } else {
                    f7 = 1.0f;
                }
                f8 = f2;
                f9 = f13;
                f10 = 0.0f;
            }
            float f16 = ((-this.d2) / 2.0f) + f9;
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
        if (this.B1 != z) {
            this.B1 = z;
            qua quaVar = this.C1;
            if (quaVar != null) {
                quaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            qua quaVar2 = new qua(new vm4(f));
            this.C1 = quaVar2;
            rua ruaVar = new rua();
            if (!z) {
                f2 = 0.0f;
            }
            ruaVar.i = f2;
            ruaVar.b(1250.0f);
            ruaVar.a(1.0f);
            quaVar2.m = ruaVar;
            if (!this.b2 && !this.a2) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.S0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.C1.b(new yt3() {
                @Override
                public final void a(qua quaVar3, float f3, float f4) {
                    int i;
                    y16 y16Var = y16.this;
                    u16 u16Var = y16Var.S0;
                    float f5 = f3 / 1000.0f;
                    y16Var.D1 = f5;
                    float f6 = ((1.0f - f5) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f6);
                    viewGroup.setScaleY(f6);
                    viewGroup.setTranslationY((Math.min(y16Var.D1, 0.25f) * gl.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(y16Var.D1, 0.25f) / 0.25f));
                    t16 t16Var = y16Var.w1;
                    float f7 = y16Var.D1;
                    boolean z3 = z;
                    t16Var.H1(z3, f7);
                    y16Var.r0.setProgress(y16Var.D1);
                    y16Var.q0.setProgress(y16Var.D1);
                    y16Var.V0.setTranslationY(gl.M(32.0f) * y16Var.D1);
                    if (zArr[0]) {
                        float f8 = y16Var.D1;
                        if (!z3) {
                            f8 = 1.0f - f8;
                        }
                        float M = gl.M(40.0f) * f8;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        u16Var.setTranslationY(translationY - (M * i));
                    }
                    u16Var.invalidate();
                    if (viewGroup == y16Var.k1) {
                        y16Var.T0.invalidate();
                    }
                }
            });
            this.C1.a(new g16(this, z, (byte) 1));
            this.C1.h();
            if (z) {
                t16 t16Var = this.w1;
                t16Var.setVisibility(0);
                t16Var.setSelectedColorIndex(gb8.e(this.F1).d());
            }
        }
    }

    @Override
    public final void z() {
        A0(new c16(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0(int i) {
        boolean z;
        rz7 rz7Var = this.k1;
        if (i == 1) {
            w34 w34Var = this.Z1;
            if (w34Var != null && w34Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            w34 w34Var2 = this.Z1;
            if (w34Var2 != null && w34Var2.d1 != yfc.t0) {
                removeView(w34Var2);
                w34Var2 = null;
                this.Z1 = null;
            }
            if (w34Var2 == null) {
                w34 w34Var3 = new w34(null, true, false, false, getContext(), false, null, null, true, this.G1, false, false);
                this.Z1 = w34Var3;
                w34Var3.V0 = true;
                w34Var3.setVisibility(8);
                if (gl.P1()) {
                    this.Z1.setForseMultiwindowLayout(true);
                }
                this.Z1.setDelegate(new q16(this));
                addView(this.Z1);
            }
            this.Z1.setVisibility(0);
            this.a2 = true;
            w34 w34Var4 = this.Z1;
            if (this.e2 <= 0) {
                if (gl.P1()) {
                    this.e2 = gl.M(150.0f);
                } else {
                    this.e2 = fg7.d1().getInt("kbd_height", gl.M(200.0f));
                }
            }
            int i2 = this.f2;
            if (i2 <= 0) {
                if (gl.P1()) {
                    i2 = gl.M(150.0f);
                    this.f2 = i2;
                } else {
                    i2 = fg7.d1().getInt("kbd_height_land3", gl.M(200.0f));
                    this.f2 = i2;
                }
            }
            Point point = gl.q;
            if (point.x <= point.y) {
                i2 = this.e2;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w34Var4.getLayoutParams();
            layoutParams.height = i2;
            w34Var4.setLayoutParams(layoutParams);
            if (!gl.E && !gl.P1()) {
                o54 o54Var = this.I0;
                if (o54Var instanceof sqb) {
                    gl.u1(((sqb) o54Var).getEditText());
                }
            }
            this.d2 = i2;
            requestLayout();
            s06 s06Var = ((qg8) this).j2.L1;
            if (s06Var != null) {
                s06Var.a();
            }
            wz1 emojiButton = rz7Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(uz1.d, true);
            }
            getHeight();
            if (!z && !this.b2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d2, 0.0f);
                ofFloat.addUpdateListener(new d16(this, (byte) 1));
                ofFloat.addListener(new p16(this, (byte) 0));
                ofFloat.start();
                return;
            }
            return;
        }
        wz1 emojiButton2 = rz7Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(uz1.e, true);
        }
        w34 w34Var5 = this.Z1;
        if (w34Var5 != null) {
            this.a2 = false;
            if (gl.D || gl.E) {
                w34Var5.setVisibility(8);
            }
        }
        if (i == 0) {
            this.d2 = 0;
        }
        s06 s06Var2 = ((qg8) this).j2.L1;
        if (s06Var2 != null) {
            s06Var2.a();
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
