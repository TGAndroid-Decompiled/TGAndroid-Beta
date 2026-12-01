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
public abstract class z16 extends wra implements wz7, n54, sz7, ura, jr7 {
    public float A0;
    public final klb A1;
    public float B0;
    public boolean B1;
    public float C0;
    public tua C1;
    public float D0;
    public float D1;
    public float E0;
    public final Paint E1;
    public boolean F0;
    public final int F1;
    public float G0;
    public final a16 G1;
    public pra H0;
    public m8 H1;
    public p54 I0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout I1;
    public boolean J0;
    public Rect J1;
    public int K0;
    public Runnable K1;
    public final boolean L0;
    public final jb8 L1;
    public final s16 M0;
    public boolean M1;
    public final sb N0;
    public float N1;
    public final b6 O0;
    public boolean O1;
    public final t16 P0;
    public final tc1 P1;
    public ksb Q0;
    public n16 Q1;
    public final FrameLayout R0;
    public final fo3 R1;
    public final v16 S0;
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
    public x34 Z1;
    public boolean a1;
    public boolean a2;
    public final o18 b1;
    public boolean b2;
    public final tq3 c1;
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
    public final xz7 j1;
    public final uz7 k1;
    public final f08 l1;
    public final ImageView m1;
    public final LinearLayout n1;
    public final TextView o1;
    public final TextView p1;
    public final kz7 q0;
    public final TextView q1;
    public final pz7 r0;
    public final Paint r1;
    public float s0;
    public final Paint s1;
    public final Bitmap t0;
    public float t1;
    public final Bitmap u0;
    public boolean u1;
    public final eec v0;
    public tua v1;
    public final bq3 w0;
    public final u16 w1;
    public final kr6 x0;
    public final Paint x1;
    public float y0;
    public final Paint y1;
    public float z0;
    public final Paint z1;

    public z16(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, kr6 kr6Var, ie8 ie8Var, final ysb ysbVar) {
        super(context, activity);
        tc1 tc1Var;
        boolean z;
        float f;
        int i3;
        tg8 tg8Var;
        int i4;
        yc1 yc1Var;
        ww3[] ww3VarArr;
        boolean z2 = false;
        this.W0 = 0;
        this.X0 = -1;
        tg8 tg8Var2 = (tg8) this;
        this.c1 = new tq3(tg8Var2);
        byte b = 1;
        this.r1 = new Paint(1);
        this.s1 = new Paint(1);
        this.x1 = new Paint(1);
        this.y1 = new Paint(1);
        this.z1 = new Paint(1);
        klb klbVar = new klb(1.0f, 0.016773745f, -1);
        this.A1 = klbVar;
        this.E1 = new Paint(1);
        fo3 fo3Var = new fo3(tg8Var2, (byte) 14);
        this.R1 = fo3Var;
        this.S1 = false;
        this.T1 = new lm(350L, (View) this, q53.h);
        this.U1 = new Paint(1);
        Paint paint = new Paint(1);
        this.V1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.X1 = new float[2];
        this.Y1 = new int[2];
        new mv3(tg8Var2, (byte) 20);
        setDelegate(this);
        this.F1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        if (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.x(i) && xo3.h()) {
            tc1Var = new tc1(captionsVideoFile, fo3Var);
        } else {
            tc1Var = null;
        }
        this.P1 = tc1Var;
        if (tc1Var != null) {
            tc1Var.d = new kc5(tg8Var2, (byte) 23);
        }
        this.G1 = new ysb() {
            @Override
            public final boolean b() {
                return ctb.I.o();
            }

            @Override
            public final void c(float f2, float f3, int i5, int i6) {
                ctb.q(f2, f3, i5, i6);
            }

            @Override
            public final ColorFilter d() {
                return ctb.v3;
            }

            @Override
            public final Paint e(String str) {
                return ctb.T0(str);
            }

            @Override
            public final boolean f() {
                return vja.D0;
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
                if (i5 == ctb.G8) {
                    return -14145495;
                }
                if (i5 != ctb.E8) {
                    if (i5 == ctb.h5) {
                        return -14737633;
                    }
                    if (i5 == ctb.j5) {
                        return -592138;
                    }
                    if (i5 == ctb.r5) {
                        return -8553091;
                    }
                    if (i5 != ctb.zf) {
                        if (i5 == ctb.Cf) {
                            return -1610612736;
                        }
                        if (i5 == ctb.Ff || i5 == ctb.Jf || i5 == ctb.Ef) {
                            return -9539985;
                        }
                        if (i5 != ctb.G6) {
                            int i6 = ctb.Di;
                            if (i5 == i6) {
                                return -11754001;
                            }
                            if (i5 == ctb.i6) {
                                return 536870911;
                            }
                            if (i5 != ctb.wi && i5 != ctb.vi && i5 != ctb.xi) {
                                if (i5 == ctb.yi) {
                                    return 352321535;
                                }
                                if (i5 != ctb.Bf && i5 != i6) {
                                    if (i5 == ctb.Af) {
                                        return 780633991;
                                    }
                                    if (i5 == ctb.a7) {
                                        return -15921907;
                                    }
                                    if (i5 == ctb.m7) {
                                        return -12500671;
                                    }
                                    if (i5 == ctb.l7) {
                                        return -13133079;
                                    }
                                    if (i5 == ctb.n7) {
                                        return -1;
                                    }
                                    if (i5 == ctb.d6) {
                                        return -15198183;
                                    }
                                    if (i5 == ctb.d7) {
                                        return -16777216;
                                    }
                                    ysb ysbVar2 = ysb.this;
                                    if (ysbVar2 != null) {
                                        return ysbVar2.i(i5);
                                    }
                                    return ctb.w0(null, i5, false);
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
        this.x0 = kr6Var;
        this.L0 = context instanceof BubbleActivity;
        jb8 e = jb8.e(i);
        this.L1 = e;
        e.i(0, true);
        klbVar.a = e.c();
        klbVar.c = e.i;
        bq3 bq3Var = new bq3("Paint", true);
        this.w0 = bq3Var;
        this.t0 = bitmap;
        this.u0 = bitmap2;
        this.e1 = i2;
        eec eecVar = new eec();
        this.v0 = eecVar;
        byte b2 = 2;
        eecVar.a = new u25(tg8Var2, (byte) 16);
        tg8 tg8Var3 = tg8Var2;
        s16 s16Var = new s16(tg8Var3, context, new v18(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.M0 = s16Var;
        s16Var.setDelegate(new ap4(tg8Var3, ie8Var, false, (byte) 6));
        s16Var.setUndoStore(eecVar);
        s16Var.setQueue(bq3Var);
        s16Var.setVisibility(4);
        addView(s16Var, uxe.e(-1, -1, 51));
        sb sbVar = new sb((byte) 19, context, tg8Var3);
        this.N0 = sbVar;
        sbVar.setVisibility(4);
        addView(sbVar, uxe.e(-1, -1, 51));
        t16 t16Var = new t16(tg8Var3, context, new uh4(tg8Var3, (byte) 13));
        this.P0 = t16Var;
        addView(t16Var);
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i5 = 0;
            yc1 yc1Var2 = null;
            while (i5 < size) {
                qjc qjcVar = (qjc) arrayList.get(i5);
                byte b3 = qjcVar.a;
                if (b3 == 0) {
                    f = 2.0f;
                    ?? e0 = e0(qjcVar.C, qjcVar.B, z2);
                    if ((qjcVar.b & 2) != 0) {
                        e0.r(z2);
                    }
                    ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                    layoutParams.width = qjcVar.q;
                    layoutParams.height = qjcVar.r;
                    i3 = size;
                    i4 = i5;
                    tg8Var = tg8Var3;
                    yc1Var = e0;
                } else {
                    f = 2.0f;
                    i3 = size;
                    if (b3 == 11) {
                        if (yc1Var2 != null) {
                            yc1Var2.u(qjcVar.V, qjcVar.W, qjcVar.j, qjcVar.X);
                            tg8Var = tg8Var3;
                            i4 = i5;
                            i5 = i4 + 1;
                            tg8Var3 = tg8Var;
                            z2 = false;
                            b = 1;
                            b2 = 2;
                            size = i3;
                        } else {
                            yc1 c0 = c0();
                            c0.setType(qjcVar.b);
                            c0.setTypeface(qjcVar.n);
                            c0.setBaseFontSize(qjcVar.m);
                            x0(c0, qjcVar.p);
                            klb swatch = c0.getSwatch();
                            swatch.a = qjcVar.l;
                            c0.setSwatch(swatch);
                            tg8Var = tg8Var3;
                            c0.u(qjcVar.V, qjcVar.W, qjcVar.j, qjcVar.X);
                            i4 = i5;
                            yc1 yc1Var3 = c0;
                            yc1Var2 = yc1Var3;
                            yc1Var = yc1Var3;
                        }
                    } else {
                        tg8Var = tg8Var3;
                        if (b3 == b) {
                            ?? f0 = f0(false);
                            f0.setType(qjcVar.b);
                            f0.setTypeface(qjcVar.n);
                            f0.setBaseFontSize(qjcVar.m);
                            SpannableString spannableString = new SpannableString(qjcVar.j);
                            ArrayList arrayList2 = qjcVar.k;
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (i6 < size2) {
                                Object obj = arrayList2.get(i6);
                                i6++;
                                pjc pjcVar = (pjc) obj;
                                ArrayList arrayList3 = arrayList2;
                                gm gmVar = new gm(pjcVar.document_id, f0.getFontMetricsInt());
                                int i7 = pjcVar.offset;
                                spannableString.setSpan(gmVar, i7, pjcVar.length + i7, 33);
                                i5 = i5;
                                arrayList2 = arrayList3;
                            }
                            i4 = i5;
                            CharSequence m = zw3.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (ww3VarArr = (ww3[]) ((Spanned) m).getSpans(0, m.length(), ww3.class)) != null) {
                                for (ww3 ww3Var : ww3VarArr) {
                                    ww3Var.b = 0.85f;
                                }
                            }
                            f0.setText(m);
                            x0(f0, qjcVar.p);
                            klb swatch2 = f0.getSwatch();
                            swatch2.a = qjcVar.l;
                            f0.setSwatch(swatch2);
                            yc1Var = f0;
                        } else {
                            i4 = i5;
                            byte b4 = b2;
                            if (b3 == b4) {
                                ?? d0 = d0(qjcVar.j, false);
                                d0.D0 = false;
                                if ((qjcVar.b & b4) != 0) {
                                    d0.r(false);
                                }
                                if ((qjcVar.b & 16) != 0) {
                                    d0.t(false);
                                }
                                ViewGroup.LayoutParams layoutParams2 = d0.getLayoutParams();
                                layoutParams2.width = qjcVar.q;
                                layoutParams2.height = qjcVar.r;
                                yc1Var = d0;
                            } else {
                                i5 = i4 + 1;
                                tg8Var3 = tg8Var;
                                z2 = false;
                                b = 1;
                                b2 = 2;
                                size = i3;
                            }
                        }
                    }
                }
                yc1Var.setX((qjcVar.c * this.H0.a) - (((1.0f - qjcVar.v) * qjcVar.q) / f));
                yc1Var.setY((qjcVar.d * this.H0.b) - (((1.0f - qjcVar.v) * qjcVar.r) / f));
                yc1Var.setPosition(new PointF((qjcVar.q / f) + yc1Var.getX(), (qjcVar.r / f) + yc1Var.getY()));
                yc1Var.setScale(qjcVar.v);
                yc1Var.setRotation((float) (((-qjcVar.e) / 3.141592653589793d) * 180.0d));
                i5 = i4 + 1;
                tg8Var3 = tg8Var;
                z2 = false;
                b = 1;
                b2 = 2;
                size = i3;
            }
        }
        final tg8 tg8Var4 = tg8Var3;
        this.P0.setVisibility(4);
        b6 b6Var = new b6(context, (byte) 18);
        this.O0 = b6Var;
        addView(b6Var);
        ?? frameLayout = new FrameLayout(context);
        this.R0 = frameLayout;
        frameLayout.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(frameLayout, uxe.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.m1 = imageView;
        imageView.setImageResource(2131232550);
        imageView.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
        imageView.setBackground(ctb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                tg8 tg8Var5 = tg8Var4;
                switch (b5) {
                    case 0:
                        s16 s16Var2 = tg8Var5.M0;
                        if (s16Var2 != null && (s16Var2.getCurrentBrush() instanceof g11)) {
                            s16Var2.b();
                            tg8Var5.j1.setSelectedIndex(1);
                            tg8Var5.s((h11) h11.a.get(0));
                            return;
                        }
                        tg8Var5.v0.c();
                        return;
                    case 1:
                        s16 s16Var3 = tg8Var5.M0;
                        eec eecVar2 = tg8Var5.v0;
                        if (eecVar2.a()) {
                            if (s16Var3 != null && (s16Var3.getCurrentBrush() instanceof g11)) {
                                s16Var3.b();
                                tg8Var5.j1.setSelectedIndex(1);
                                tg8Var5.s((h11) h11.a.get(0));
                            }
                            s16Var3.a();
                            eecVar2.c.clear();
                            eecVar2.b.clear();
                            gl.d3(new ixb(eecVar2, (byte) 12));
                            tg8Var5.P0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        p54 p54Var = tg8Var5.I0;
                        if (p54Var instanceof vqb) {
                            gl.u1(((vqb) p54Var).getFocusedView());
                        }
                        if (tg8Var5.a2) {
                            tg8Var5.j0(false);
                        }
                        tg8Var5.t0(tg8Var5.I0);
                        tg8Var5.u0(null, true);
                        return;
                    default:
                        tg8Var5.u0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, uxe.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(ctb.f0(822083583, 7, -1));
        linearLayout.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(ve6.M0(2131746986, null));
        linearLayout.addView(of4.k(context, 2131232551), uxe.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, uxe.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new i10((byte) 8));
        frameLayout.addView(linearLayout, uxe.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.o1 = textView2;
        textView2.setBackground(ctb.f0(822083583, 7, -1));
        textView2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        textView2.setText(ve6.M0(2131746998, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(gl.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                tg8 tg8Var5 = tg8Var4;
                switch (b5) {
                    case 0:
                        s16 s16Var2 = tg8Var5.M0;
                        if (s16Var2 != null && (s16Var2.getCurrentBrush() instanceof g11)) {
                            s16Var2.b();
                            tg8Var5.j1.setSelectedIndex(1);
                            tg8Var5.s((h11) h11.a.get(0));
                            return;
                        }
                        tg8Var5.v0.c();
                        return;
                    case 1:
                        s16 s16Var3 = tg8Var5.M0;
                        eec eecVar2 = tg8Var5.v0;
                        if (eecVar2.a()) {
                            if (s16Var3 != null && (s16Var3.getCurrentBrush() instanceof g11)) {
                                s16Var3.b();
                                tg8Var5.j1.setSelectedIndex(1);
                                tg8Var5.s((h11) h11.a.get(0));
                            }
                            s16Var3.a();
                            eecVar2.c.clear();
                            eecVar2.b.clear();
                            gl.d3(new ixb(eecVar2, (byte) 12));
                            tg8Var5.P0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        p54 p54Var = tg8Var5.I0;
                        if (p54Var instanceof vqb) {
                            gl.u1(((vqb) p54Var).getFocusedView());
                        }
                        if (tg8Var5.a2) {
                            tg8Var5.j0(false);
                        }
                        tg8Var5.t0(tg8Var5.I0);
                        tg8Var5.u0(null, true);
                        return;
                    default:
                        tg8Var5.u0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = yo8.l(frameLayout, textView2, uxe.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.p1 = l;
        l.setBackground(ctb.f0(822083583, 7, -1));
        l.setText(ve6.M0(2131752058, null));
        l.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(gl.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                tg8 tg8Var5 = tg8Var4;
                switch (b5) {
                    case 0:
                        s16 s16Var2 = tg8Var5.M0;
                        if (s16Var2 != null && (s16Var2.getCurrentBrush() instanceof g11)) {
                            s16Var2.b();
                            tg8Var5.j1.setSelectedIndex(1);
                            tg8Var5.s((h11) h11.a.get(0));
                            return;
                        }
                        tg8Var5.v0.c();
                        return;
                    case 1:
                        s16 s16Var3 = tg8Var5.M0;
                        eec eecVar2 = tg8Var5.v0;
                        if (eecVar2.a()) {
                            if (s16Var3 != null && (s16Var3.getCurrentBrush() instanceof g11)) {
                                s16Var3.b();
                                tg8Var5.j1.setSelectedIndex(1);
                                tg8Var5.s((h11) h11.a.get(0));
                            }
                            s16Var3.a();
                            eecVar2.c.clear();
                            eecVar2.b.clear();
                            gl.d3(new ixb(eecVar2, (byte) 12));
                            tg8Var5.P0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        p54 p54Var = tg8Var5.I0;
                        if (p54Var instanceof vqb) {
                            gl.u1(((vqb) p54Var).getFocusedView());
                        }
                        if (tg8Var5.a2) {
                            tg8Var5.j0(false);
                        }
                        tg8Var5.t0(tg8Var5.I0);
                        tg8Var5.u0(null, true);
                        return;
                    default:
                        tg8Var5.u0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = yo8.l(frameLayout, l, uxe.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.q1 = l2;
        l2.setBackground(ctb.f0(822083583, 7, -1));
        l2.setText(ve6.M0(2131751311, null));
        l2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(gl.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                tg8 tg8Var5 = tg8Var4;
                switch (b5) {
                    case 0:
                        s16 s16Var2 = tg8Var5.M0;
                        if (s16Var2 != null && (s16Var2.getCurrentBrush() instanceof g11)) {
                            s16Var2.b();
                            tg8Var5.j1.setSelectedIndex(1);
                            tg8Var5.s((h11) h11.a.get(0));
                            return;
                        }
                        tg8Var5.v0.c();
                        return;
                    case 1:
                        s16 s16Var3 = tg8Var5.M0;
                        eec eecVar2 = tg8Var5.v0;
                        if (eecVar2.a()) {
                            if (s16Var3 != null && (s16Var3.getCurrentBrush() instanceof g11)) {
                                s16Var3.b();
                                tg8Var5.j1.setSelectedIndex(1);
                                tg8Var5.s((h11) h11.a.get(0));
                            }
                            s16Var3.a();
                            eecVar2.c.clear();
                            eecVar2.b.clear();
                            gl.d3(new ixb(eecVar2, (byte) 12));
                            tg8Var5.P0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        p54 p54Var = tg8Var5.I0;
                        if (p54Var instanceof vqb) {
                            gl.u1(((vqb) p54Var).getFocusedView());
                        }
                        if (tg8Var5.a2) {
                            tg8Var5.j0(false);
                        }
                        tg8Var5.t0(tg8Var5.I0);
                        tg8Var5.u0(null, true);
                        return;
                    default:
                        tg8Var5.u0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, uxe.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        v16 v16Var = new v16(tg8Var4, context);
        this.S0 = v16Var;
        v16Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), 0);
        v16Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(v16Var, uxe.e(-1, 104, 80));
        if (bitmap2 != null) {
            z = true;
        } else {
            z = false;
        }
        xz7 xz7Var = new xz7(context, z);
        this.j1 = xz7Var;
        xz7Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        xz7Var.setDelegate(this);
        xz7Var.setSelectedIndex(1);
        v16Var.addView(xz7Var, uxe.c(48.0f, -1));
        uz7 uz7Var = new uz7(context);
        this.k1 = uz7Var;
        uz7Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        uz7Var.setVisibility(8);
        uz7Var.setDelegate(this);
        uz7Var.setAlignment(jb8.e(i).g);
        v16Var.addView(uz7Var, uxe.c(48.0f, -1));
        yc ycVar = new yc(tg8Var4, context);
        this.T0 = ycVar;
        addView(ycVar, uxe.c(-1.0f, -1));
        f08 f08Var = new f08(context);
        this.l1 = f08Var;
        f08Var.setVisibility(8);
        f08Var.setOnItemClickListener(new bj4(tg8Var4, (byte) 7));
        uz7Var.setTypefaceListView(f08Var);
        ycVar.addView(f08Var, uxe.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.r1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.r1.setColor(1728053247);
        this.r1.setStrokeWidth(Math.max(2, gl.M(1.0f)));
        this.s1.setColor(ctb.v0(ctb.G8, this.G1));
        u16 u16Var = new u16(tg8Var4, context);
        this.w1 = u16Var;
        u16Var.setVisibility(8);
        u16Var.setColorPalette(jb8.e(i));
        u16Var.setColorListener(new c16(tg8Var4, (byte) 0));
        v16Var.addView(u16Var, uxe.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        kz7 kz7Var = new kz7(context);
        this.q0 = kz7Var;
        kz7Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        kz7Var.setBackground(ctb.f0(1090519039, 1, -1));
        v16Var.addView(kz7Var, uxe.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        pz7 pz7Var = new pz7(context);
        this.r0 = pz7Var;
        pz7Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        pz7Var.setBackground(ctb.f0(1090519039, 1, -1));
        pz7Var.setOnClickListener(new az4(tg8Var4, context, bitmap2, (byte) 5));
        v16Var.addView(pz7Var, uxe.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        o18 o18Var = new o18(context);
        this.b1 = o18Var;
        o18Var.setColorSwatch(this.A1);
        o18Var.setRenderView(this.M0);
        o18Var.setValueOverride(this.c1);
        this.A1.c = this.c1.get();
        o18Var.setOnUpdate(new lm3(tg8Var4, i, (byte) 17));
        addView(o18Var, uxe.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.U0 = frameLayout2;
        addView(frameLayout2, uxe.c(-1.0f, -1));
        this.z1.setStyle(style);
        this.z1.setStrokeWidth(gl.M(2.0f));
        v0(this.A1, null);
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

    private pra getPaintingSize() {
        int i;
        pra praVar = this.H0;
        if (praVar != null) {
            return praVar;
        }
        Bitmap bitmap = this.t0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = vja.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        pra praVar2 = new pra(width, height);
        float f = i;
        praVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        praVar2.b = floor;
        if (floor > f) {
            praVar2.b = f;
            praVar2.a = (float) Math.floor((f * width) / height);
        }
        this.H0 = praVar2;
        return praVar2;
    }

    public void setNewColor(int i) {
        klb klbVar = this.A1;
        int i2 = klbVar.a;
        klbVar.a = i;
        v0(klbVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new bn(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.K0 = i;
        p54 p54Var = this.I0;
        if (p54Var instanceof vqb) {
            ((vqb) p54Var).setType(i);
        }
        jb8 e = jb8.e(this.F1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.k1.setOutlineType(i);
    }

    public void setTextWeightRange(p54 p54Var) {
        boolean z = p54Var instanceof yc1;
        o18 o18Var = this.b1;
        if (z) {
            o18Var.b(0.3f, 1.1f);
        } else {
            o18Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        f7 f7Var = new f7(this, context);
        this.V0 = f7Var;
        f7Var.setClipToPadding(false);
        this.V0.setOrientation(0);
        this.S0.addView(this.V0, uxe.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.g1 = textView;
        textView.setText(ve6.M0(2131746996, null).toUpperCase());
        TextView textView2 = this.g1;
        int i = ctb.i6;
        a16 a16Var = this.G1;
        aub.R(textView2, ctb.f0(ctb.v0(i, a16Var), 7, -1), null, aub.M(i), a16Var);
        this.g1.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        this.g1.setTextColor(-1);
        this.g1.setTextSize(1, 14.0f);
        this.g1.setGravity(1);
        this.g1.setTypeface(gl.o());
        this.g1.setSingleLine();
        this.g1.setOnClickListener(new z06(this, (byte) 0));
        this.V0.addView(this.g1, uxe.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.h1 = textView3;
        textView3.setText(ve6.M0(2131746995, null).toUpperCase());
        aub.R(this.h1, ctb.f0(ctb.v0(i, a16Var), 7, -1), null, aub.M(i), a16Var);
        this.h1.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        this.h1.setOnClickListener(new z06(this, (byte) 1));
        this.h1.setTextColor(-1);
        this.h1.setTextSize(1, 14.0f);
        this.h1.setGravity(1);
        this.h1.setTypeface(gl.o());
        this.h1.setAlpha(0.6f);
        this.h1.setSingleLine();
        this.V0.addView(this.h1, uxe.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.i1 = textView4;
        textView4.setText(ve6.M0(2131746994, null).toUpperCase());
        aub.R(this.i1, ctb.f0(ctb.v0(i, a16Var), 7, -1), null, aub.M(i), a16Var);
        this.i1.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        this.i1.setTextColor(-1);
        this.i1.setTextSize(1, 14.0f);
        this.i1.setGravity(1);
        this.i1.setTypeface(gl.o());
        this.i1.setAlpha(0.6f);
        this.i1.setSingleLine();
        this.i1.setOnClickListener(new z06(this, (byte) 4));
        this.V0.addView(this.i1, uxe.l(1.0f, 0, -2));
    }

    public static void x0(vqb vqbVar, int i) {
        int i2;
        vqbVar.setAlign(i);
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
        vqbVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = ve6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        vqbVar.getEditText().setTextAlignment(i3);
    }

    @Override
    public final void A(p54 p54Var) {
        int[] h0 = h0(p54Var);
        B0(new k16(this, p54Var, (byte) 2), this, 51, h0[0], h0[1] - gl.M(32.0f));
    }

    public final void A0(int i) {
        boolean z;
        uz7 uz7Var = this.k1;
        if (i == 1) {
            x34 x34Var = this.Z1;
            if (x34Var != null && x34Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            x34 x34Var2 = this.Z1;
            if (x34Var2 != null && x34Var2.d1 != bgc.t0) {
                removeView(x34Var2);
                x34Var2 = null;
                this.Z1 = null;
            }
            if (x34Var2 == null) {
                x34 x34Var3 = new x34(null, true, false, false, getContext(), false, null, null, true, this.G1, false, false);
                this.Z1 = x34Var3;
                x34Var3.V0 = true;
                x34Var3.setVisibility(8);
                if (gl.P1()) {
                    this.Z1.setForseMultiwindowLayout(true);
                }
                this.Z1.setDelegate(new r16(this));
                addView(this.Z1);
            }
            this.Z1.setVisibility(0);
            this.a2 = true;
            x34 x34Var4 = this.Z1;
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
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) x34Var4.getLayoutParams();
            layoutParams.height = i2;
            x34Var4.setLayoutParams(layoutParams);
            if (!gl.E && !gl.P1()) {
                p54 p54Var = this.I0;
                if (p54Var instanceof vqb) {
                    gl.u1(((vqb) p54Var).getEditText());
                }
            }
            this.d2 = i2;
            requestLayout();
            t06 t06Var = ((tg8) this).j2.L1;
            if (t06Var != null) {
                t06Var.a();
            }
            wz1 emojiButton = uz7Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(uz1.d, true);
            }
            getHeight();
            if (!z && !this.b2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d2, 0.0f);
                ofFloat.addUpdateListener(new e16(this, (byte) 1));
                ofFloat.addListener(new q16(this, (byte) 0));
                ofFloat.start();
                return;
            }
            return;
        }
        wz1 emojiButton2 = uz7Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(uz1.e, true);
        }
        x34 x34Var5 = this.Z1;
        if (x34Var5 != null) {
            this.a2 = false;
            if (gl.D || gl.E) {
                x34Var5.setVisibility(8);
            }
        }
        if (i == 0) {
            this.d2 = 0;
        }
        t06 t06Var2 = ((tg8) this).j2.L1;
        if (t06Var2 != null) {
            t06Var2.a();
        }
        requestLayout();
        getHeight();
    }

    public final void B0(Runnable runnable, z16 z16Var, int i, int i2, int i3) {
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
            this.I1.setDispatchKeyEventListener(new g16(this));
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
        this.H1.showAtLocation(z16Var, i, i2 - (this.I1.getMeasuredWidth() / 2), i3 - this.I1.getMeasuredHeight());
        m8.i(this.I1);
    }

    public final void C0(boolean z) {
        float f;
        if (this.u1 != z) {
            this.u1 = z;
            tua tuaVar = this.v1;
            if (tuaVar != null) {
                tuaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            tua tuaVar2 = new tua(new wm4(f));
            this.v1 = tuaVar2;
            uua uuaVar = new uua();
            if (!z) {
                f2 = 0.0f;
            }
            uuaVar.i = f2;
            uuaVar.b(1250.0f);
            uuaVar.a(1.0f);
            tuaVar2.m = uuaVar;
            if (z) {
                f08 f08Var = this.l1;
                f08Var.setAlpha(0.0f);
                f08Var.setVisibility(0);
            }
            this.v1.b(new s10(this, (byte) 5));
            this.v1.a(new h16(this, z, (byte) 0));
            this.v1.h();
        }
    }

    @Override
    public final void D() {
        C0(true);
    }

    public final void D0() {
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
        this.w0.postRunnable(new pn3((byte) 20));
    }

    public final PointF E0(p54 p54Var) {
        float f = 200.0f;
        kr6 kr6Var = this.x0;
        if (kr6Var != null) {
            f = 200.0f / kr6Var.c;
        }
        if (p54Var != null) {
            PointF position = p54Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = 100.0f;
        if (kr6Var != null) {
            f2 = 100.0f / kr6Var.c;
        }
        PointF b0 = b0();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                t16 t16Var = this.P0;
                if (i >= t16Var.getChildCount()) {
                    break;
                }
                View childAt = t16Var.getChildAt(i);
                if (childAt instanceof p54) {
                    PointF position2 = ((p54) childAt).getPosition();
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

    public final void F0(int i) {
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
            jb8 e = jb8.e(i3);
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
            int c = jb8.e(i3).c();
            klb klbVar = this.A1;
            klbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.O1 = z2;
            v0(klbVar, null);
            this.O1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.Z0 = duration;
            duration.setInterpolator(q53.f);
            this.Z0.addUpdateListener(new mk(this, viewGroup, viewGroup2, (byte) 2));
            this.Z0.addListener(new sq1(this, viewGroup, viewGroup2, i, (byte) 3));
            this.Z0.start();
        }
    }

    public final void G0() {
        int i = 0;
        while (true) {
            t16 t16Var = this.P0;
            if (i < t16Var.getChildCount()) {
                View childAt = t16Var.getChildAt(i);
                if (childAt != this.I0) {
                    if (childAt instanceof p54) {
                        p54 p54Var = (p54) childAt;
                        if (!p54Var.n0 && p54Var.l0 <= 0.0f) {
                        }
                    }
                    i++;
                }
                ((p54) childAt).m();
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
                t06 t06Var = ((tg8) this).j2.L1;
                if (t06Var != null) {
                    t06Var.a();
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
        p54 p54Var = this.I0;
        if (p54Var instanceof vqb) {
            if (((vqb) p54Var).getEditText().isFocused() && i > 0) {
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
            A0(0);
        }
        if (this.d2 != 0 && !(z3 = this.b2) && z3 != z4 && !this.a2) {
            this.d2 = 0;
            requestLayout();
            t06 t06Var2 = ((tg8) this).j2.L1;
            if (t06Var2 != null) {
                t06Var2.a();
            }
        }
        getHeight();
    }

    @Override
    public final void a() {
        z0(true);
    }

    public final void a0(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new k16(this, (p54) view, (byte) 1)).start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.G8));
        hashSet.add(Integer.valueOf(ctb.h5));
        hashSet.add(Integer.valueOf(ctb.j5));
        hashSet.add(Integer.valueOf(ctb.r5));
        hashSet.add(Integer.valueOf(ctb.zf));
        hashSet.add(Integer.valueOf(ctb.Cf));
        hashSet.add(Integer.valueOf(ctb.Ff));
        hashSet.add(Integer.valueOf(ctb.Jf));
        hashSet.add(Integer.valueOf(ctb.Ef));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.Di));
        hashSet.add(Integer.valueOf(ctb.wi));
        hashSet.add(Integer.valueOf(ctb.vi));
        hashSet.add(Integer.valueOf(ctb.xi));
        hashSet.add(Integer.valueOf(ctb.yi));
        hashSet.add(Integer.valueOf(ctb.Bf));
        hashSet.add(Integer.valueOf(ctb.Af));
        hashSet.add(Integer.valueOf(ctb.a7));
        hashSet.add(Integer.valueOf(ctb.m7));
        hashSet.add(Integer.valueOf(ctb.l7));
        hashSet.add(Integer.valueOf(ctb.n7));
        hashSet.add(Integer.valueOf(ctb.d6));
        hashSet.add(Integer.valueOf(ctb.d7));
    }

    @Override
    public final void b() {
        setTextType((this.K0 + 1) % 4);
    }

    public final PointF b0() {
        kr6 kr6Var;
        pra paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.x0 != null) {
            double radians = (float) Math.toRadians(-(kr6Var.k + kr6Var.d));
            float cos = (float) ((Math.cos(radians) * kr6Var.a) - (Math.sin(radians) * kr6Var.b));
            float d = (float) yo8.d(radians, kr6Var.b, Math.sin(radians) * kr6Var.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    @Override
    public final void c(int i) {
        p54 p54Var = this.I0;
        if (p54Var instanceof vqb) {
            x0((vqb) p54Var, i);
            jb8 e = jb8.e(this.F1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final yc1 c0() {
        ((tg8) this).j2.h0.isFocusable();
        pra paintingSize = getPaintingSize();
        PointF b0 = b0();
        b0.y *= 1.5f;
        yc1 yc1Var = new yc1(getContext(), b0, (int) ((paintingSize.a / 9.0f) * 0.5f), new klb(1.0f, this.A1.c, -1));
        float f = paintingSize.a / 9.0f;
        d16 d16Var = new d16(this, (byte) 2);
        yc1Var.y0 = (int) (0.5f * f);
        yc1Var.z0 = (int) (f * 2.0f);
        yc1Var.A0 = d16Var;
        yc1Var.B0 = true;
        yc1Var.setStickyX(2);
        yc1Var.setDelegate(this);
        yc1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        yc1Var.setTypeface(jb8.e(this.F1).j);
        yc1Var.setType(3);
        tc1 tc1Var = this.P1;
        if (tc1Var != null) {
            tc1Var.b(yc1Var);
        } else {
            final fo3 fo3Var = this.R1;
            Objects.requireNonNull(fo3Var);
            yc1Var.setPositionProvider(new u25(fo3Var, (byte) 18));
            yc1Var.setOnEditing(new shc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            fo3Var.f(((Boolean) obj).booleanValue());
                            return;
                        default:
                            fo3Var.H(((Long) obj).longValue());
                            return;
                    }
                }
            });
            yc1Var.setOnSeek(new shc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            fo3Var.f(((Boolean) obj).booleanValue());
                            return;
                        default:
                            fo3Var.H(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.P0.addView(yc1Var, uxe.c(-2.0f, -2));
        x0(yc1Var, 1);
        kr6 kr6Var = this.x0;
        if (kr6Var != null) {
            yc1Var.j(1.0f / kr6Var.c);
            yc1Var.f(-(kr6Var.k + kr6Var.d));
        }
        return yc1Var;
    }

    public final fe8 d0(String str, boolean z) {
        float f;
        pra praVar;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            ae4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        t16 t16Var = this.P0;
        if (i > 0) {
            float floor = (float) Math.floor(t16Var.getMeasuredWidth() * 0.5d);
            praVar = new pra(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(t16Var.getMeasuredHeight() * 0.5d);
            praVar = new pra(f * floor2, floor2);
        }
        pra praVar2 = praVar;
        Pair O0 = gl.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = praVar2.a;
            praVar2.a = praVar2.b;
            praVar2.b = f2;
        }
        Context context = getContext();
        PointF b0 = b0();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        fe8 fe8Var = new fe8(context, b0, praVar2, str, intValue);
        fe8Var.setDelegate(this);
        t16Var.addView(fe8Var);
        if (z) {
            s0(fe8Var);
            u0(fe8Var, true);
        }
        return fe8Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        t16 t16Var;
        vqb vqbVar;
        String str;
        if (i == nr7.F5 && (t16Var = this.P0) != null) {
            for (int i3 = 0; i3 < t16Var.getChildCount(); i3++) {
                View childAt = t16Var.getChildAt(i3);
                if ((childAt instanceof vqb) && (str = (vqbVar = (vqb) childAt).C0) != null) {
                    vqbVar.setTypeface(str);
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
        kr6 kr6Var;
        b6 b6Var;
        int i = 0;
        t16 t16Var = this.P0;
        if (view == t16Var) {
            float d = this.T1.d(this.M1);
            if (d > 0.0f) {
                int p1 = ctb.p1(d, 1090519039);
                Paint paint = this.U1;
                paint.setShadowLayer(gl.M(24.0f * d), 0.0f, 0.0f, p1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas.translate(t16Var.getX(), t16Var.getY());
                canvas.scale(t16Var.getScaleX(), t16Var.getScaleY(), t16Var.getWidth() / 2.0f, t16Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, t16Var.getWidth(), t16Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, t16Var.getWidth(), t16Var.getHeight(), this.V1);
                canvas.restore();
            }
        }
        if ((view == this.M0 || view == this.N0 || ((view == t16Var && t16Var.getClipChildren()) || (view == (b6Var = this.O0) && b6Var.getClipChildren()))) && (kr6Var = this.x0) != null) {
            canvas.save();
            if (!this.L0) {
                i = gl.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = kr6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * kr6Var.e)) / kr6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * kr6Var.f)) / kr6Var.c);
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

    public final defpackage.p16 e0(java.lang.Object r24, org.telegram.tgnet.TLRPC.Document r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z16.e0(java.lang.Object, org.telegram.tgnet.TLRPC$Document, boolean):p16");
    }

    public final vqb f0(boolean z) {
        ((tg8) this).j2.h0.isFocusable();
        pra paintingSize = getPaintingSize();
        PointF E0 = E0(null);
        vqb vqbVar = new vqb(getContext(), E0, (int) (paintingSize.a / 9.0f), "", this.A1, this.K0);
        float f = paintingSize.a / 9.0f;
        d16 d16Var = new d16(this, (byte) 3);
        vqbVar.y0 = (int) (0.5f * f);
        vqbVar.z0 = (int) (f * 2.0f);
        vqbVar.A0 = d16Var;
        float f2 = E0.x;
        t16 t16Var = this.P0;
        if (f2 == t16Var.getMeasuredWidth() / 2.0f) {
            vqbVar.setStickyX(2);
        }
        if (E0.y == t16Var.getMeasuredHeight() / 2.0f) {
            vqbVar.setStickyY(2);
        }
        vqbVar.setDelegate(this);
        vqbVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.F1;
        vqbVar.setTypeface(jb8.e(i).j);
        vqbVar.setType(jb8.e(i).h);
        t16Var.addView(vqbVar, uxe.c(-2.0f, -2));
        kr6 kr6Var = this.x0;
        if (kr6Var != null) {
            vqbVar.j(1.0f / kr6Var.c);
            vqbVar.f(-(kr6Var.k + kr6Var.d));
        }
        if (z) {
            s0(vqbVar);
            vqbVar.q();
            u0(vqbVar, false);
            vqbVar.getFocusedView().requestFocus();
            gl.F3(vqbVar.getFocusedView());
            this.J0 = true;
            int i2 = jb8.e(i).g;
            uz7 uz7Var = this.k1;
            uz7Var.d(i2, true);
            uz7Var.setOutlineType(jb8.e(i).h);
        }
        return vqbVar;
    }

    public final void g0() {
        p54 p54Var = this.I0;
        if ((p54Var instanceof vqb) && !this.J0) {
            vqb vqbVar = (vqb) p54Var;
            if (vqbVar instanceof yc1) {
                yc1 yc1Var = (yc1) vqbVar;
                yc1Var.z();
                if (yc1Var.E0 == null) {
                    return;
                }
            }
            this.J0 = true;
            vqbVar.q();
            View focusedView = vqbVar.getFocusedView();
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
        kr6 kr6Var = this.x0;
        if (kr6Var != null) {
            return kr6Var.d + kr6Var.k;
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
        t16 t16Var = this.P0;
        int childCount = t16Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = t16Var.getChildAt(i);
            if (childAt instanceof w8b) {
                TLRPC.Document sticker = ((w8b) childAt).getSticker();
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
            } else if (childAt instanceof vqb) {
                CharSequence text = ((vqb) childAt).getText();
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

    public if9 getRenderView() {
        return this.M0;
    }

    public float getSelectedEntityBottom() {
        p54 p54Var = this.I0;
        t16 t16Var = this.P0;
        if (p54Var == null) {
            return getY() + t16Var.getMeasuredHeight();
        }
        int[] iArr = new int[2];
        p54Var.getLocationInWindow(iArr);
        return (t16Var.getScaleY() * this.I0.getHeight()) + iArr[1];
    }

    public ksb getThanosEffect() {
        if (!ksb.c()) {
            return null;
        }
        if (this.Q0 == null) {
            ksb ksbVar = new ksb(getContext(), new d16(this, (byte) 0));
            this.Q0 = ksbVar;
            addView(ksbVar);
        }
        return this.Q0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.I0 != null) {
            u0(null, true);
        }
        float x = motionEvent.getX();
        s16 s16Var = this.M0;
        float translationX = ((x - s16Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / s16Var.getScaleX();
        float y = ((((motionEvent.getY() - s16Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + gl.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / s16Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-s16Var.getRotation());
        double d2 = y;
        float measuredWidth = (s16Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (s16Var.getMeasuredHeight() / 2.0f) + ((float) yo8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        s16Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final int[] h0(p54 p54Var) {
        float[] fArr = this.X1;
        fArr[0] = p54Var.getWidth() / 2.0f;
        fArr[1] = p54Var.getHeight() / 2.0f;
        p54Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + p54Var.getLeft();
        fArr[1] = fArr[1] + p54Var.getTop();
        ViewParent parent = p54Var.getParent();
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
        iArr[1] = (point.y / 2) + ((int) yo8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override
    public final boolean i(p54 p54Var) {
        return u0(p54Var, true);
    }

    public final int i0(boolean z) {
        return this.d2;
    }

    public final void j0(boolean z) {
        if (this.a2) {
            A0(0);
        }
        if (z) {
            x34 x34Var = this.Z1;
            if (x34Var != null && x34Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Z1.getMeasuredHeight());
                ofFloat.addUpdateListener(new e16(this, (byte) 0));
                this.c2 = true;
                ofFloat.addListener(new q16(this, (byte) 1));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(gb.w);
                ofFloat.start();
                return;
            }
            k0();
        }
    }

    public final void k0() {
        x34 x34Var;
        t06 t06Var;
        if (this.d2 > 0 && (t06Var = ((tg8) this).j2.L1) != null) {
            t06Var.a();
        }
        if (!this.a2 && (x34Var = this.Z1) != null && x34Var.getVisibility() != 8) {
            this.Z1.setVisibility(8);
        }
        this.d2 = 0;
    }

    public final void l0() {
        boolean z;
        boolean z2;
        Bitmap bitmap = this.u0;
        i33 i33Var = null;
        try {
            try {
                q94 q94Var = new q94(getContext());
                q94Var.g(1);
                q94Var.f(1);
                q94Var.b = false;
                r94 a = q94Var.a();
                if (!a.c.k()) {
                    if (r11.a) {
                        ae4.d("face detection is not operational");
                    }
                } else {
                    vn3 vn3Var = new vn3((byte) 4);
                    bd0 bd0Var = (bd0) vn3Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    vn3Var.d = bitmap;
                    bd0Var.a = width;
                    bd0Var.b = height;
                    bd0Var.c = getFrameRotation();
                    if (((ByteBuffer) vn3Var.c) == null && ((Bitmap) vn3Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(vn3Var);
                        ArrayList arrayList = new ArrayList();
                        pra paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            p94 p94Var = (p94) h.get(h.keyAt(i));
                            int i2 = this.e1;
                            if (i2 % 360 != 90 && i2 % 360 != 270) {
                                z = false;
                            } else {
                                z = true;
                            }
                            zc8 zc8Var = new zc8(p94Var, bitmap, paintingSize, z);
                            if (zc8Var.d != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList.add(zc8Var);
                            }
                        }
                        this.d1 = arrayList;
                    } catch (Throwable th) {
                        ae4.g(th, true);
                    }
                }
                a.d();
            } catch (Exception e) {
                ae4.g(e, true);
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

    public final void m0(Integer num) {
        int intValue = num.intValue();
        jb8 jb8Var = this.L1;
        jb8Var.h(intValue, true);
        jb8Var.g();
        setNewColor(num.intValue());
        int d = jb8Var.d();
        u16 u16Var = this.w1;
        u16Var.setSelectedColorIndex(d);
        u16Var.getAdapter().f();
    }

    public final void n0(Integer num) {
        setNewColor(num.intValue());
        z0(false);
    }

    @Override
    public final boolean o() {
        return true;
    }

    public final void o0() {
        w8b w8bVar;
        p54 p54Var = this.I0;
        if (p54Var != null) {
            PointF E0 = E0(p54Var);
            p54 p54Var2 = this.I0;
            boolean z = p54Var2 instanceof w8b;
            t16 t16Var = this.P0;
            if (z) {
                w8b w8bVar2 = new w8b(getContext(), (w8b) this.I0, E0);
                w8bVar2.setDelegate(this);
                t16Var.addView(w8bVar2);
                w8bVar = w8bVar2;
            } else if (p54Var2 instanceof vqb) {
                vqb vqbVar = new vqb(getContext(), (vqb) this.I0, E0);
                vqbVar.setDelegate(this);
                vqbVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                t16Var.addView(vqbVar, uxe.c(-2.0f, -2));
                w8bVar = vqbVar;
            } else {
                w8bVar = null;
            }
            s0(w8bVar);
            u0(w8bVar, true);
        }
        m8 m8Var = this.H1;
        if (m8Var != null && m8Var.isShowing()) {
            this.H1.d(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.e().b(this, nr7.F5);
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
        nr7.e().n(this, nr7.F5);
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
            x34 x34Var = this.Z1;
            x34Var.layout(0, Q, x34Var.getMeasuredWidth(), this.Z1.getMeasuredHeight() + Q);
        }
        if (!this.L0) {
            i7 = gl.m;
        }
        s16 s16Var = this.M0;
        int ceil = (int) Math.ceil((i5 - s16Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + mm9.v(8.0f, (((i6 - (a.getCurrentActionBarHeight() + i7)) - gl.M(48.0f)) - s16Var.getMeasuredHeight()) / 2, i7);
        s16Var.layout(ceil, additionalTop, s16Var.getMeasuredWidth() + ceil, s16Var.getMeasuredHeight() + additionalTop);
        sb sbVar = this.N0;
        sbVar.layout(ceil, additionalTop, sbVar.getMeasuredWidth() + ceil, sbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = s16Var.getMeasuredWidth();
        t16 t16Var = this.P0;
        int measuredWidth2 = ((measuredWidth - t16Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight = ((s16Var.getMeasuredHeight() - t16Var.getMeasuredHeight()) / 2) + additionalTop;
        t16Var.layout(measuredWidth2, measuredHeight, t16Var.getMeasuredWidth() + measuredWidth2, t16Var.getMeasuredHeight() + measuredHeight);
        ksb ksbVar = this.Q0;
        if (ksbVar != null) {
            ksbVar.layout(measuredWidth2, measuredHeight, t16Var.getMeasuredWidth() + measuredWidth2, t16Var.getMeasuredHeight() + measuredHeight);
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
        t16 t16Var = this.P0;
        t16Var.setScaleX(f4);
        t16Var.setScaleY(this.G0);
        t16Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.H0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.H0.b, 1073741824));
        ksb ksbVar = this.Q0;
        if (ksbVar != null) {
            ksbVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.H0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.H0.b, 1073741824));
            this.Q0.setScaleX(this.G0);
            this.Q0.setScaleY(this.G0);
        }
        G0();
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
            k0();
            this.F0 = false;
        }
        if (gl.M(20.0f) < 0) {
            k0();
        }
        x34 x34Var = this.Z1;
        if (x34Var != null) {
            measureChild(x34Var, i, i2);
        }
    }

    @Override
    public final boolean p() {
        return !this.J0;
    }

    public final void p0(boolean z) {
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

    public final boolean q0() {
        if (this.B1) {
            z0(false);
            return true;
        } else if (this.a2) {
            j0(true);
            return true;
        } else if (!this.J0) {
            return false;
        } else {
            u0(null, true);
            return true;
        }
    }

    public abstract void r0(boolean z);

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
        o18 o18Var = this.b1;
        if (!z && !(h11Var instanceof d11)) {
            o18Var.b(0.05f, 1.0f);
        } else {
            o18Var.b(0.4f, 1.75f);
        }
        o18Var.setDrawCenter(!(h11Var instanceof g11));
        s16 s16Var = this.M0;
        if (s16Var.getCurrentBrush() instanceof g11) {
            this.a1 = true;
        }
        s16Var.setBrush(h11Var);
        klb klbVar = this.A1;
        int i = klbVar.a;
        klbVar.a = jb8.e(this.F1).c();
        klbVar.c = this.c1.get();
        v0(klbVar, Integer.valueOf(i));
        this.N0.invalidate();
    }

    public final void s0(p54 p54Var) {
        if (p54Var == null) {
            return;
        }
        this.v0.b(p54Var.getUUID(), new k16(this, p54Var, (byte) 0));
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
        t06 t06Var;
        if (!this.b2 && !this.a2) {
            f0(true);
            return;
        }
        boolean z = this.a2;
        if (z && (t06Var = ((tg8) this).j2.L1) != null) {
            t06Var.e = true;
        }
        A0(!z ? 1 : 0);
        if (z) {
            p54 p54Var = this.I0;
            if (p54Var instanceof vqb) {
                gl.F3(((vqb) p54Var).getEditText());
            }
        }
    }

    public final void t0(p54 p54Var) {
        p54 p54Var2 = this.I0;
        if (p54Var == p54Var2 && p54Var2 != null) {
            p54Var2.l(p54Var2.o0, false);
            this.I0 = null;
            if (p54Var instanceof vqb) {
                ValueAnimator valueAnimator = this.Z0;
                if (valueAnimator != null && this.X0 != 0) {
                    valueAnimator.cancel();
                }
                F0(0);
            }
        }
        this.P0.removeView(p54Var);
        if (p54Var != null) {
            UUID uuid = p54Var.getUUID();
            eec eecVar = this.v0;
            eecVar.b.remove(uuid);
            eecVar.c.remove(uuid);
            gl.d3(new ixb(eecVar, (byte) 12));
        }
        o18 o18Var = this.b1;
        tq3 tq3Var = this.c1;
        o18Var.setValueOverride(tq3Var);
        o18Var.setShowPreview(true);
        float f = tq3Var.get();
        klb klbVar = this.A1;
        klbVar.c = f;
        v0(klbVar, null);
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        Point point = gl.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.P0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) yo8.d(radians, d2, Math.sin(radians) * d));
    }

    public final boolean u0(p54 p54Var, boolean z) {
        z16 z16Var;
        boolean z2;
        int i;
        int i2;
        boolean z3 = p54Var instanceof vqb;
        if (z3 && ((i2 = this.X0) != -1 ? i2 != 2 : this.W0 != 2)) {
            ValueAnimator valueAnimator = this.Z0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.B1) {
                z0(false);
            }
            F0(2);
        }
        if (z3 && z) {
            vqb vqbVar = (vqb) p54Var;
            int gravity = vqbVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            uz7 uz7Var = this.k1;
            uz7Var.setAlignment(i);
            uz7Var.setTypeface(vqbVar.getTypeface().a);
            uz7Var.e(vqbVar.getType(), true);
            this.T0.invalidate();
        }
        p54 p54Var2 = this.I0;
        if (p54Var2 != null) {
            if (p54Var2 == p54Var) {
                boolean z4 = this.J0;
                if (!z4 && (p54Var2 instanceof yc1) && !p54Var.f0) {
                    g0();
                    return true;
                } else if (!z4) {
                    int[] h0 = h0(p54Var2);
                    B0(new k16(this, p54Var2, (byte) 2), this, 51, h0[0], h0[1] - gl.M(32.0f));
                    return true;
                } else {
                    if (p54Var2 instanceof vqb) {
                        gl.F3(((vqb) p54Var2).getFocusedView());
                        j0(false);
                    }
                    return true;
                }
            }
            z16Var = this;
            p54Var2.l(p54Var2.o0, false);
            p54 p54Var3 = z16Var.I0;
            if (p54Var3 instanceof vqb) {
                ((vqb) p54Var3).r();
                if (!z3) {
                    z16Var.J0 = false;
                    gl.u1(((vqb) z16Var.I0).getFocusedView());
                    z16Var.j0(false);
                }
            }
            z2 = true;
        } else {
            z16Var = this;
            z2 = false;
        }
        p54 p54Var4 = z16Var.I0;
        z16Var.I0 = p54Var;
        if ((p54Var4 instanceof vqb) && TextUtils.isEmpty(((vqb) p54Var4).getText()) && !(p54Var4 instanceof yc1)) {
            z16Var.t0(p54Var4);
        }
        p54 p54Var5 = z16Var.I0;
        tq3 tq3Var = z16Var.c1;
        klb klbVar = z16Var.A1;
        o18 o18Var = z16Var.b1;
        if (p54Var5 != null) {
            b6 b6Var = z16Var.O0;
            p54Var5.o0 = b6Var;
            p54Var5.l(b6Var, true);
            z16Var.P0.bringChildToFront(z16Var.I0);
            p54 p54Var6 = z16Var.I0;
            if (p54Var6 instanceof vqb) {
                vqb vqbVar2 = (vqb) p54Var6;
                vqbVar2.B0 = false;
                vqbVar2.getSwatch().c = klbVar.c;
                z16Var.v0(vqbVar2.getSwatch(), null);
                z16Var.setTextWeightRange(vqbVar2);
                o18Var.setValueOverride(new m16(vqbVar2, (int) (z16Var.H0.a / 9.0f), (byte) 0));
                o18Var.setShowPreview(false);
                return true;
            }
            o18Var.setValueOverride(tq3Var);
            o18Var.setShowPreview(true);
            klbVar.c = tq3Var.get();
            z16Var.v0(klbVar, null);
            return true;
        }
        ValueAnimator valueAnimator2 = z16Var.Z0;
        if (valueAnimator2 != null && z16Var.X0 != 0) {
            valueAnimator2.cancel();
        }
        if (z16Var.B1) {
            z16Var.z0(false);
        }
        z16Var.F0(0);
        o18Var.setValueOverride(tq3Var);
        o18Var.setShowPreview(true);
        klbVar.c = tq3Var.get();
        z16Var.v0(klbVar, null);
        return z2;
    }

    @Override
    public final void updateColors() {
        this.E1.setColor(-15132391);
    }

    @Override
    public final int[] v(p54 p54Var) {
        return h0(p54Var);
    }

    public final void v0(klb klbVar, Integer num) {
        klb klbVar2 = this.A1;
        if (klbVar2 != klbVar) {
            klbVar2.a = klbVar.a;
            klbVar2.b = klbVar.b;
            klbVar2.c = klbVar.c;
            int i = this.F1;
            jb8.e(i).h(klbVar.a, true);
            jb8.e(i).j(klbVar.c);
        }
        int i2 = klbVar.a;
        s16 s16Var = this.M0;
        s16Var.setColor(i2);
        s16Var.setBrushSize(klbVar.c);
        int i3 = klbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new n44(this, num, i3, (byte) 1));
            duration.start();
        } else {
            v16 v16Var = this.S0;
            if (v16Var != null) {
                v16Var.invalidate();
            }
        }
        p54 p54Var = this.I0;
        if ((p54Var instanceof vqb) && !this.O1) {
            ((vqb) p54Var).setSwatch(new klb(klbVar.b, klbVar.c, klbVar.a));
        }
    }

    @Override
    public final jb8 w() {
        return jb8.e(this.F1);
    }

    public final void w0(float f) {
        this.s0 = f;
        this.R0.setTranslationY(-f);
        this.S0.setTranslationY(f);
    }

    public final void y0(float f, float f2, float f3, float f4, float f5) {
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
            kr6 kr6Var = this.x0;
            if (kr6Var != null) {
                float f14 = kr6Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    int i2 = kr6Var.k;
                    if (i2 == 90 || i2 == 270) {
                        measuredHeight = measuredWidth;
                        measuredWidth = measuredHeight;
                    }
                    float max = Math.max(f4 / ((int) (kr6Var.e * f11)), f5 / ((int) (kr6Var.f * f12)));
                    f7 = f14 * max;
                    float C = nsb.C(kr6Var.a, measuredWidth, f, max);
                    float f15 = kr6Var.c;
                    f8 = (C * f15) + f2;
                    f6 = 1.0f;
                    f9 = (kr6Var.b * measuredHeight * f * max * f15) + f13;
                    f10 = kr6Var.d + i2;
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
        G0();
        invalidate();
    }

    @Override
    public final void z() {
        B0(new d16(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0(final boolean z) {
        float f;
        boolean z2;
        if (this.B1 != z) {
            this.B1 = z;
            tua tuaVar = this.C1;
            if (tuaVar != null) {
                tuaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            tua tuaVar2 = new tua(new wm4(f));
            this.C1 = tuaVar2;
            uua uuaVar = new uua();
            if (!z) {
                f2 = 0.0f;
            }
            uuaVar.i = f2;
            uuaVar.b(1250.0f);
            uuaVar.a(1.0f);
            tuaVar2.m = uuaVar;
            if (!this.b2 && !this.a2) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.S0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.C1.b(new zt3() {
                @Override
                public final void a(tua tuaVar3, float f3, float f4) {
                    int i;
                    z16 z16Var = z16.this;
                    v16 v16Var = z16Var.S0;
                    float f5 = f3 / 1000.0f;
                    z16Var.D1 = f5;
                    float f6 = ((1.0f - f5) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f6);
                    viewGroup.setScaleY(f6);
                    viewGroup.setTranslationY((Math.min(z16Var.D1, 0.25f) * gl.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(z16Var.D1, 0.25f) / 0.25f));
                    u16 u16Var = z16Var.w1;
                    float f7 = z16Var.D1;
                    boolean z3 = z;
                    u16Var.H1(z3, f7);
                    z16Var.r0.setProgress(z16Var.D1);
                    z16Var.q0.setProgress(z16Var.D1);
                    z16Var.V0.setTranslationY(gl.M(32.0f) * z16Var.D1);
                    if (zArr[0]) {
                        float f8 = z16Var.D1;
                        if (!z3) {
                            f8 = 1.0f - f8;
                        }
                        float M = gl.M(40.0f) * f8;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        v16Var.setTranslationY(translationY - (M * i));
                    }
                    v16Var.invalidate();
                    if (viewGroup == z16Var.k1) {
                        z16Var.T0.invalidate();
                    }
                }
            });
            this.C1.a(new h16(this, z, (byte) 1));
            this.C1.h();
            if (z) {
                u16 u16Var = this.w1;
                u16Var.setVisibility(0);
                u16Var.setSelectedColorIndex(jb8.e(this.F1).d());
            }
        }
    }

    @Override
    public final void B(boolean z) {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void d(boolean z) {
    }

    @Override
    public final void e(boolean z) {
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
    public final void j(boolean z) {
    }

    @Override
    public final void x() {
    }
}
