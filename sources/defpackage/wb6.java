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
public abstract class wb6 extends k5b implements hb8, fb4, db8, i5b, r28 {
    public final pb6 A0;
    public final vm8 A1;
    public final wb B0;
    public boolean B1;
    public final b6 C0;
    public float C1;
    public final qb6 D0;
    public boolean D1;
    public m6c E0;
    public final if1 E1;
    public final rb6 F0;
    public kb6 F1;
    public final sb6 G0;
    public final jo4 G1;
    public final rb6 H0;
    public boolean H1;
    public final FrameLayout I0;
    public final io I1;
    public h7 J0;
    public final Paint J1;
    public int K0;
    public final Paint K1;
    public int L0;
    public ho0 L1;
    public float M0;
    public final float[] M1;
    public ValueAnimator N0;
    public final int[] N1;
    public boolean O0;
    public n94 O1;
    public final ad8 P0;
    public boolean P1;
    public final mo4 Q0;
    public boolean Q1;
    public ArrayList R0;
    public boolean R1;
    public final int S0;
    public int S1;
    public BigInteger T0;
    public int T1;
    public TextView U0;
    public int U1;
    public TextView V0;
    public int V1;
    public TextView W0;
    public boolean W1;
    public final ib8 X0;
    public final fb8 Y0;
    public final qb8 Z0;
    public final ImageView a1;
    public final LinearLayout b1;
    public final TextView c1;
    public final TextView d1;
    public final va8 e0;
    public final TextView e1;
    public final ab8 f0;
    public final TextView f1;
    public float g0;
    public final Paint g1;
    public final Bitmap h0;
    public final Paint h1;
    public final Bitmap i0;
    public float i1;
    public final ysc j0;
    public boolean j1;
    public final ov3 k0;
    public h8b k1;
    public final d17 l0;
    public final ib6 l1;
    public float m0;
    public final Paint m1;
    public float n0;
    public final Paint n1;
    public float o0;
    public final Paint o1;
    public float p0;
    public final lzb p1;
    public float q0;
    public boolean q1;
    public float r0;
    public h8b r1;
    public float s0;
    public float s1;
    public boolean t0;
    public final Paint t1;
    public float u0;
    public final int u1;
    public d5b v0;
    public final wa6 v1;
    public hb4 w0;
    public o8 w1;
    public boolean x0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout x1;
    public int y0;
    public Rect y1;
    public final boolean z0;
    public Runnable z1;

    public wb6(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, d17 d17Var, vp8 vp8Var, final z6c z6cVar) {
        super(context, activity);
        byte b;
        if1 if1Var;
        boolean z;
        p24[] p24VarArr;
        nf1 nf1Var;
        ArrayList arrayList2 = arrayList;
        boolean z2 = false;
        this.K0 = 0;
        this.L0 = -1;
        final fs8 fs8Var = (fs8) this;
        this.Q0 = new mo4(fs8Var, (byte) 12);
        this.g1 = new Paint(1);
        this.h1 = new Paint(1);
        this.m1 = new Paint(1);
        this.n1 = new Paint(1);
        this.o1 = new Paint(1);
        lzb lzbVar = new lzb(1.0f, 0.016773745f, -1);
        this.p1 = lzbVar;
        this.t1 = new Paint(1);
        jo4 jo4Var = new jo4(fs8Var, (byte) 13);
        this.G1 = jo4Var;
        this.H1 = false;
        this.I1 = new io(350L, (View) this, k93.h);
        this.J1 = new Paint(1);
        Paint paint = new Paint(1);
        this.K1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.M1 = new float[2];
        this.N1 = new int[2];
        new x04(fs8Var, (byte) 20);
        setDelegate(this);
        this.u1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        if (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.U(i)) {
            b = 2;
            if1Var = new if1(captionsVideoFile, jo4Var);
        } else {
            b = 2;
            if1Var = null;
        }
        this.E1 = if1Var;
        if (if1Var != null) {
            if1Var.d = new q46(fs8Var, (byte) 6);
        }
        this.v1 = new z6c() {
            @Override
            public final boolean a() {
                return d7c.I.o();
            }

            @Override
            public final ColorFilter b() {
                return d7c.p3;
            }

            @Override
            public final Paint c(String str) {
                return d7c.W0(str);
            }

            @Override
            public final mqa d() {
                return d7c.X;
            }

            @Override
            public final boolean e() {
                return xwa.B0;
            }

            @Override
            public final int f(int i3) {
                return h(i3);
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
            public final int h(int i3) {
                if (i3 == d7c.A8) {
                    return -14145495;
                }
                if (i3 != d7c.y8) {
                    if (i3 == d7c.b5) {
                        return -14737633;
                    }
                    if (i3 == d7c.d5) {
                        return -592138;
                    }
                    if (i3 == d7c.l5) {
                        return -8553091;
                    }
                    if (i3 != d7c.tf) {
                        if (i3 == d7c.wf) {
                            return -1610612736;
                        }
                        if (i3 == d7c.zf || i3 == d7c.Df || i3 == d7c.yf) {
                            return -9539985;
                        }
                        if (i3 != d7c.A6) {
                            int i4 = d7c.vi;
                            if (i3 == i4) {
                                return -11754001;
                            }
                            if (i3 == d7c.c6) {
                                return 536870911;
                            }
                            if (i3 != d7c.oi && i3 != d7c.ni && i3 != d7c.pi) {
                                if (i3 == d7c.qi) {
                                    return 352321535;
                                }
                                if (i3 != d7c.vf && i3 != i4) {
                                    if (i3 == d7c.uf) {
                                        return 780633991;
                                    }
                                    if (i3 == d7c.U6) {
                                        return -15921907;
                                    }
                                    if (i3 == d7c.g7) {
                                        return -12500671;
                                    }
                                    if (i3 == d7c.f7) {
                                        return -13133079;
                                    }
                                    if (i3 == d7c.h7) {
                                        return -1;
                                    }
                                    if (i3 == d7c.X5) {
                                        return -15198183;
                                    }
                                    if (i3 == d7c.X6) {
                                        return -16777216;
                                    }
                                    z6c z6cVar2 = z6c.this;
                                    if (z6cVar2 != null) {
                                        return z6cVar2.h(i3);
                                    }
                                    return d7c.v0(null, i3, false);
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
            public final int j(int i3) {
                return h(i3);
            }

            @Override
            public final void i(int i3, int i4) {
            }
        };
        this.l0 = d17Var;
        this.z0 = context instanceof BubbleActivity;
        vm8 e = vm8.e(i);
        this.A1 = e;
        e.i(0, true);
        lzbVar.a = e.c();
        lzbVar.c = e.i;
        ov3 ov3Var = new ov3("Paint", true);
        this.k0 = ov3Var;
        this.h0 = bitmap;
        this.i0 = bitmap2;
        this.S0 = i2;
        ysc yscVar = new ysc();
        this.j0 = yscVar;
        yscVar.a = new w55(fs8Var, (byte) 20);
        pb6 pb6Var = new pb6(fs8Var, context, new hd8(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.A0 = pb6Var;
        pb6Var.setDelegate(new yi4(fs8Var, vp8Var, false, (byte) 9));
        pb6Var.setUndoStore(yscVar);
        pb6Var.setQueue(ov3Var);
        pb6Var.setVisibility(4);
        addView(pb6Var, eff.e(-1, -1, 51));
        wb wbVar = new wb((byte) 19, context, fs8Var);
        this.B0 = wbVar;
        wbVar.setVisibility(4);
        addView(wbVar, eff.e(-1, -1, 51));
        qb6 qb6Var = new qb6(fs8Var, context, new ci3(fs8Var));
        this.D0 = qb6Var;
        addView(qb6Var);
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i3 = 0;
            nf1 nf1Var2 = null;
            while (i3 < size) {
                zyc zycVar = (zyc) arrayList2.get(i3);
                byte b2 = zycVar.a;
                if (b2 == 0) {
                    ?? Y = Y(zycVar.C, zycVar.B, z2);
                    if ((zycVar.b & 2) != 0) {
                        Y.r(z2);
                    }
                    ViewGroup.LayoutParams layoutParams = Y.getLayoutParams();
                    layoutParams.width = zycVar.q;
                    layoutParams.height = zycVar.r;
                    nf1Var = Y;
                } else if (b2 == 11) {
                    if (nf1Var2 != null) {
                        nf1Var2.u(zycVar.V, zycVar.W, zycVar.j, zycVar.X);
                        i3++;
                        arrayList2 = arrayList;
                        z2 = false;
                        b = 2;
                    } else {
                        nf1 W = W();
                        W.setType(zycVar.b);
                        W.setTypeface(zycVar.n);
                        W.setBaseFontSize(zycVar.m);
                        r0(W, zycVar.p);
                        lzb swatch = W.getSwatch();
                        swatch.a = zycVar.l;
                        W.setSwatch(swatch);
                        W.u(zycVar.V, zycVar.W, zycVar.j, zycVar.X);
                        nf1 nf1Var3 = W;
                        nf1Var2 = nf1Var3;
                        nf1Var = nf1Var3;
                    }
                } else if (b2 == 1) {
                    ?? Z = Z(false);
                    Z.setType(zycVar.b);
                    Z.setTypeface(zycVar.n);
                    Z.setBaseFontSize(zycVar.m);
                    SpannableString spannableString = new SpannableString(zycVar.j);
                    ArrayList arrayList3 = zycVar.k;
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = arrayList3.get(i4);
                        i4++;
                        yyc yycVar = (yyc) obj;
                        ArrayList arrayList4 = arrayList3;
                        co coVar = new co(yycVar.document_id, Z.getFontMetricsInt());
                        int i5 = yycVar.offset;
                        spannableString.setSpan(coVar, i5, yycVar.length + i5, 33);
                        size2 = size2;
                        arrayList3 = arrayList4;
                    }
                    CharSequence m = s24.m(spannableString, Z.getFontMetricsInt(), false, null, 0);
                    if ((m instanceof Spanned) && (p24VarArr = (p24[]) ((Spanned) m).getSpans(0, m.length(), p24.class)) != null) {
                        for (p24 p24Var : p24VarArr) {
                            p24Var.b = 0.85f;
                        }
                    }
                    Z.setText(m);
                    r0(Z, zycVar.p);
                    lzb swatch2 = Z.getSwatch();
                    swatch2.a = zycVar.l;
                    Z.setSwatch(swatch2);
                    nf1Var = Z;
                } else {
                    byte b3 = b;
                    if (b2 == b3) {
                        ?? X = X(zycVar.j, false);
                        X.G0 = false;
                        if ((zycVar.b & b3) != 0) {
                            X.r(false);
                        }
                        if ((zycVar.b & 16) != 0) {
                            X.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = X.getLayoutParams();
                        layoutParams2.width = zycVar.q;
                        layoutParams2.height = zycVar.r;
                        nf1Var = X;
                    } else {
                        i3++;
                        arrayList2 = arrayList;
                        z2 = false;
                        b = 2;
                    }
                }
                nf1Var.setX((zycVar.c * this.v0.a) - (((1.0f - zycVar.v) * zycVar.q) / 2.0f));
                nf1Var.setY((zycVar.d * this.v0.b) - (((1.0f - zycVar.v) * zycVar.r) / 2.0f));
                nf1Var.setPosition(new PointF((zycVar.q / 2.0f) + nf1Var.getX(), (zycVar.r / 2.0f) + nf1Var.getY()));
                nf1Var.setScale(zycVar.v);
                nf1Var.setRotation((float) (((-zycVar.e) / 3.141592653589793d) * 180.0d));
                i3++;
                arrayList2 = arrayList;
                z2 = false;
                b = 2;
            }
        }
        this.D0.setVisibility(4);
        b6 b6Var = new b6(context, (byte) 18);
        this.C0 = b6Var;
        addView(b6Var);
        ?? rb6Var = new rb6(fs8Var, context, (byte) 0);
        this.F0 = rb6Var;
        rb6Var.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        rb6Var.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(rb6Var, eff.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.a1 = imageView;
        imageView.setImageResource(2131232562);
        imageView.setPadding(cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
        imageView.setBackground(d7c.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                fs8 fs8Var2 = fs8Var;
                switch (b4) {
                    case 0:
                        pb6 pb6Var2 = fs8Var2.A0;
                        if (pb6Var2 != null && (pb6Var2.getCurrentBrush() instanceof s31)) {
                            pb6Var2.b();
                            fs8Var2.X0.setSelectedIndex(1);
                            fs8Var2.s((t31) t31.a.get(0));
                            return;
                        }
                        fs8Var2.j0.c();
                        return;
                    case 1:
                        pb6 pb6Var3 = fs8Var2.A0;
                        ysc yscVar2 = fs8Var2.j0;
                        if (yscVar2.a()) {
                            if (pb6Var3 != null && (pb6Var3.getCurrentBrush() instanceof s31)) {
                                pb6Var3.b();
                                fs8Var2.X0.setSelectedIndex(1);
                                fs8Var2.s((t31) t31.a.get(0));
                            }
                            pb6Var3.a();
                            yscVar2.c.clear();
                            yscVar2.b.clear();
                            cn.g3(new ulc(yscVar2, (byte) 7));
                            fs8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        hb4 hb4Var = fs8Var2.w0;
                        if (hb4Var instanceof w4c) {
                            cn.x1(((w4c) hb4Var).getFocusedView());
                        }
                        if (fs8Var2.P1) {
                            fs8Var2.d0(false);
                        }
                        fs8Var2.n0(fs8Var2.w0);
                        fs8Var2.o0(null, true);
                        return;
                    default:
                        fs8Var2.o0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        rb6Var.addView(imageView, eff.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(d7c.d0(822083583, 7, -1));
        linearLayout.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.c1 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(uo6.M0(2131746832, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131232563);
        linearLayout.addView(imageView2, eff.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, eff.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new q30((byte) 8));
        rb6Var.addView(linearLayout, eff.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.d1 = textView2;
        textView2.setBackground(d7c.d0(822083583, 7, -1));
        textView2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        textView2.setText(uo6.M0(2131746844, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(cn.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                fs8 fs8Var2 = fs8Var;
                switch (b4) {
                    case 0:
                        pb6 pb6Var2 = fs8Var2.A0;
                        if (pb6Var2 != null && (pb6Var2.getCurrentBrush() instanceof s31)) {
                            pb6Var2.b();
                            fs8Var2.X0.setSelectedIndex(1);
                            fs8Var2.s((t31) t31.a.get(0));
                            return;
                        }
                        fs8Var2.j0.c();
                        return;
                    case 1:
                        pb6 pb6Var3 = fs8Var2.A0;
                        ysc yscVar2 = fs8Var2.j0;
                        if (yscVar2.a()) {
                            if (pb6Var3 != null && (pb6Var3.getCurrentBrush() instanceof s31)) {
                                pb6Var3.b();
                                fs8Var2.X0.setSelectedIndex(1);
                                fs8Var2.s((t31) t31.a.get(0));
                            }
                            pb6Var3.a();
                            yscVar2.c.clear();
                            yscVar2.b.clear();
                            cn.g3(new ulc(yscVar2, (byte) 7));
                            fs8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        hb4 hb4Var = fs8Var2.w0;
                        if (hb4Var instanceof w4c) {
                            cn.x1(((w4c) hb4Var).getFocusedView());
                        }
                        if (fs8Var2.P1) {
                            fs8Var2.d0(false);
                        }
                        fs8Var2.n0(fs8Var2.w0);
                        fs8Var2.o0(null, true);
                        return;
                    default:
                        fs8Var2.o0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        rb6Var.addView(textView2, eff.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.e1 = textView3;
        textView3.setBackground(d7c.d0(822083583, 7, -1));
        textView3.setText(uo6.M0(2131752024, null));
        textView3.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(cn.o());
        textView3.setTextSize(1, 16.0f);
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                fs8 fs8Var2 = fs8Var;
                switch (b4) {
                    case 0:
                        pb6 pb6Var2 = fs8Var2.A0;
                        if (pb6Var2 != null && (pb6Var2.getCurrentBrush() instanceof s31)) {
                            pb6Var2.b();
                            fs8Var2.X0.setSelectedIndex(1);
                            fs8Var2.s((t31) t31.a.get(0));
                            return;
                        }
                        fs8Var2.j0.c();
                        return;
                    case 1:
                        pb6 pb6Var3 = fs8Var2.A0;
                        ysc yscVar2 = fs8Var2.j0;
                        if (yscVar2.a()) {
                            if (pb6Var3 != null && (pb6Var3.getCurrentBrush() instanceof s31)) {
                                pb6Var3.b();
                                fs8Var2.X0.setSelectedIndex(1);
                                fs8Var2.s((t31) t31.a.get(0));
                            }
                            pb6Var3.a();
                            yscVar2.c.clear();
                            yscVar2.b.clear();
                            cn.g3(new ulc(yscVar2, (byte) 7));
                            fs8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        hb4 hb4Var = fs8Var2.w0;
                        if (hb4Var instanceof w4c) {
                            cn.x1(((w4c) hb4Var).getFocusedView());
                        }
                        if (fs8Var2.P1) {
                            fs8Var2.d0(false);
                        }
                        fs8Var2.n0(fs8Var2.w0);
                        fs8Var2.o0(null, true);
                        return;
                    default:
                        fs8Var2.o0(null, true);
                        return;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        rb6Var.addView(textView3, eff.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.f1 = textView4;
        textView4.setBackground(d7c.d0(822083583, 7, -1));
        textView4.setText(uo6.M0(2131751277, null));
        textView4.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(cn.o());
        textView4.setTextSize(1, 16.0f);
        textView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                fs8 fs8Var2 = fs8Var;
                switch (b4) {
                    case 0:
                        pb6 pb6Var2 = fs8Var2.A0;
                        if (pb6Var2 != null && (pb6Var2.getCurrentBrush() instanceof s31)) {
                            pb6Var2.b();
                            fs8Var2.X0.setSelectedIndex(1);
                            fs8Var2.s((t31) t31.a.get(0));
                            return;
                        }
                        fs8Var2.j0.c();
                        return;
                    case 1:
                        pb6 pb6Var3 = fs8Var2.A0;
                        ysc yscVar2 = fs8Var2.j0;
                        if (yscVar2.a()) {
                            if (pb6Var3 != null && (pb6Var3.getCurrentBrush() instanceof s31)) {
                                pb6Var3.b();
                                fs8Var2.X0.setSelectedIndex(1);
                                fs8Var2.s((t31) t31.a.get(0));
                            }
                            pb6Var3.a();
                            yscVar2.c.clear();
                            yscVar2.b.clear();
                            cn.g3(new ulc(yscVar2, (byte) 7));
                            fs8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        hb4 hb4Var = fs8Var2.w0;
                        if (hb4Var instanceof w4c) {
                            cn.x1(((w4c) hb4Var).getFocusedView());
                        }
                        if (fs8Var2.P1) {
                            fs8Var2.d0(false);
                        }
                        fs8Var2.n0(fs8Var2.w0);
                        fs8Var2.o0(null, true);
                        return;
                    default:
                        fs8Var2.o0(null, true);
                        return;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        rb6Var.addView(textView4, eff.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        sb6 sb6Var = new sb6(fs8Var, context);
        this.G0 = sb6Var;
        sb6Var.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), 0);
        sb6Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(sb6Var, eff.e(-1, 104, 80));
        if (bitmap2 != null) {
            z = true;
        } else {
            z = false;
        }
        ib8 ib8Var = new ib8(context, z);
        this.X0 = ib8Var;
        ib8Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        ib8Var.setDelegate(this);
        ib8Var.setSelectedIndex(1);
        sb6Var.addView(ib8Var, eff.c(48.0f, -1));
        fb8 fb8Var = new fb8(context);
        this.Y0 = fb8Var;
        fb8Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        fb8Var.setVisibility(8);
        fb8Var.setDelegate(this);
        fb8Var.setAlignment(vm8.e(i).g);
        sb6Var.addView(fb8Var, eff.c(48.0f, -1));
        rb6 rb6Var2 = new rb6(fs8Var, context, (byte) 1);
        this.H0 = rb6Var2;
        addView(rb6Var2, eff.c(-1.0f, -1));
        qb8 qb8Var = new qb8(context);
        this.Z0 = qb8Var;
        qb8Var.setVisibility(8);
        qb8Var.setOnItemClickListener(new cp4(fs8Var, (byte) 9));
        fb8Var.setTypefaceListView(qb8Var);
        rb6Var2.addView(qb8Var, eff.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.g1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.g1.setColor(1728053247);
        this.g1.setStrokeWidth(Math.max(2, cn.M(1.0f)));
        this.h1.setColor(d7c.u0(d7c.A8, this.v1));
        ib6 ib6Var = new ib6(fs8Var, context);
        this.l1 = ib6Var;
        ib6Var.setVisibility(8);
        ib6Var.setColorPalette(vm8.e(i));
        ib6Var.setColorListener(new ya6(fs8Var, (byte) 0));
        sb6Var.addView(ib6Var, eff.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        va8 va8Var = new va8(context);
        this.e0 = va8Var;
        va8Var.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        va8Var.setBackground(d7c.d0(1090519039, 1, -1));
        sb6Var.addView(va8Var, eff.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        ab8 ab8Var = new ab8(context);
        this.f0 = ab8Var;
        ab8Var.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        ab8Var.setBackground(d7c.d0(1090519039, 1, -1));
        ab8Var.setOnClickListener(new o75(fs8Var, context, bitmap2, (byte) 5));
        sb6Var.addView(ab8Var, eff.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        ad8 ad8Var = new ad8(context);
        this.P0 = ad8Var;
        ad8Var.setColorSwatch(this.p1);
        ad8Var.setRenderView(this.A0);
        ad8Var.setValueOverride(this.Q0);
        this.p1.c = this.Q0.get();
        ad8Var.setOnUpdate(new l53(fs8Var, i, (byte) 18));
        addView(ad8Var, eff.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I0 = frameLayout;
        addView(frameLayout, eff.c(-1.0f, -1));
        this.o1.setStyle(style);
        this.o1.setStrokeWidth(cn.M(2.0f));
        p0(this.p1, null);
        s((t31) t31.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = cn.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), cn.M(100.0f), (int) (point.y * 0.65d))));
        }
    }

    public ViewGroup getBarView() {
        if (this.K0 == 2) {
            return this.Y0;
        }
        return this.X0;
    }

    private int getFrameRotation() {
        int i = this.S0;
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
        int i;
        d5b d5bVar = this.v0;
        if (d5bVar != null) {
            return d5bVar;
        }
        Bitmap bitmap = this.h0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = xwa.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        d5b d5bVar2 = new d5b(width, height);
        float f = i;
        d5bVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        d5bVar2.b = floor;
        if (floor > f) {
            d5bVar2.b = f;
            d5bVar2.a = (float) Math.floor((f * width) / height);
        }
        this.v0 = d5bVar2;
        return d5bVar2;
    }

    public static void r0(w4c w4cVar, int i) {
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

    public void setNewColor(int i) {
        lzb lzbVar = this.p1;
        int i2 = lzbVar.a;
        lzbVar.a = i;
        p0(lzbVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new ep(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.y0 = i;
        hb4 hb4Var = this.w0;
        if (hb4Var instanceof w4c) {
            ((w4c) hb4Var).setType(i);
        }
        vm8 e = vm8.e(this.u1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.Y0.setOutlineType(i);
    }

    public void setTextWeightRange(hb4 hb4Var) {
        boolean z = hb4Var instanceof nf1;
        ad8 ad8Var = this.P0;
        if (z) {
            ad8Var.b(0.3f, 1.1f);
        } else {
            ad8Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.J0 = h7Var;
        h7Var.setClipToPadding(false);
        this.J0.setOrientation(0);
        this.G0.addView(this.J0, eff.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.U0 = textView;
        textView.setText(uo6.M0(2131746842, null).toUpperCase());
        TextView textView2 = this.U0;
        int i = d7c.c6;
        wa6 wa6Var = this.v1;
        f8c.R(textView2, d7c.d0(d7c.u0(i, wa6Var), 7, -1), null, f8c.M(i), wa6Var);
        this.U0.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        this.U0.setTextColor(-1);
        this.U0.setTextSize(1, 14.0f);
        this.U0.setGravity(1);
        this.U0.setTypeface(cn.o());
        this.U0.setSingleLine();
        this.U0.setOnClickListener(new va6(this, (byte) 0));
        this.J0.addView(this.U0, eff.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.V0 = textView3;
        textView3.setText(uo6.M0(2131746841, null).toUpperCase());
        f8c.R(this.V0, d7c.d0(d7c.u0(i, wa6Var), 7, -1), null, f8c.M(i), wa6Var);
        this.V0.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        this.V0.setOnClickListener(new va6(this, (byte) 1));
        this.V0.setTextColor(-1);
        this.V0.setTextSize(1, 14.0f);
        this.V0.setGravity(1);
        this.V0.setTypeface(cn.o());
        this.V0.setAlpha(0.6f);
        this.V0.setSingleLine();
        this.J0.addView(this.V0, eff.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.W0 = textView4;
        textView4.setText(uo6.M0(2131746840, null).toUpperCase());
        f8c.R(this.W0, d7c.d0(d7c.u0(i, wa6Var), 7, -1), null, f8c.M(i), wa6Var);
        this.W0.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        this.W0.setTextColor(-1);
        this.W0.setTextSize(1, 14.0f);
        this.W0.setGravity(1);
        this.W0.setTypeface(cn.o());
        this.W0.setAlpha(0.6f);
        this.W0.setSingleLine();
        this.W0.setOnClickListener(new va6(this, (byte) 4));
        this.J0.addView(this.W0, eff.p(0, -2, 1.0f, 16));
    }

    @Override
    public final void A(hb4 hb4Var) {
        int[] b0 = b0(hb4Var);
        v0(new gb6(this, hb4Var, (byte) 2), this, 51, b0[0], b0[1] - cn.M(32.0f));
    }

    public final void A0() {
        int i = 0;
        while (true) {
            qb6 qb6Var = this.D0;
            if (i < qb6Var.getChildCount()) {
                View childAt = qb6Var.getChildAt(i);
                if (childAt != this.w0) {
                    if (childAt instanceof hb4) {
                        hb4 hb4Var = (hb4) childAt;
                        if (!hb4Var.q0 && hb4Var.o0 <= 0.0f) {
                        }
                    }
                    i++;
                }
                ((hb4) childAt).m();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void D() {
        w0(true);
    }

    @Override
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > cn.M(50.0f) && this.Q1 && !cn.E && !cn.S1()) {
            if (z) {
                this.U1 = i;
                cq7.f1().edit().putInt("kbd_height_land3", this.U1).commit();
            } else {
                this.T1 = i;
                cq7.f1().edit().putInt("kbd_height", this.T1).commit();
            }
        }
        if (this.P1) {
            if (z) {
                i2 = this.U1;
            } else {
                i2 = this.T1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = cn.q.x;
            if (i3 != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.O1.setLayoutParams(layoutParams);
                this.S1 = layoutParams.height;
                requestLayout();
                pa6 pa6Var = ((fs8) this).Y1.O1;
                if (pa6Var != null) {
                    pa6Var.a();
                }
                getHeight();
            }
        }
        if (this.V1 == i && this.W1 == z) {
            getHeight();
            return;
        }
        this.V1 = i;
        this.W1 = z;
        boolean z4 = this.Q1;
        hb4 hb4Var = this.w0;
        if (hb4Var instanceof w4c) {
            if (((w4c) hb4Var).getEditText().isFocused() && i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.Q1 = z2;
        } else {
            this.Q1 = false;
            z2 = false;
        }
        if (z2 && this.P1) {
            u0(0);
        }
        if (this.S1 != 0 && !(z3 = this.Q1) && z3 != z4 && !this.P1) {
            this.S1 = 0;
            requestLayout();
            pa6 pa6Var2 = ((fs8) this).Y1.O1;
            if (pa6Var2 != null) {
                pa6Var2.a();
            }
        }
        getHeight();
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new gb6(this, (hb4) view, (byte) 1)).start();
    }

    public final PointF V() {
        d17 d17Var;
        d5b paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.l0 != null) {
            double radians = (float) Math.toRadians(-(d17Var.k + d17Var.d));
            float cos = (float) ((Math.cos(radians) * d17Var.a) - (Math.sin(radians) * d17Var.b));
            float d = (float) k09.d(radians, d17Var.b, Math.sin(radians) * d17Var.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    public final nf1 W() {
        ((fs8) this).Y1.k0.isFocusable();
        d5b paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        nf1 nf1Var = new nf1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new lzb(1.0f, this.p1.c, -1));
        float f = paintingSize.a / 9.0f;
        za6 za6Var = new za6(this, (byte) 2);
        nf1Var.B0 = (int) (0.5f * f);
        nf1Var.C0 = (int) (f * 2.0f);
        nf1Var.D0 = za6Var;
        nf1Var.E0 = true;
        nf1Var.setStickyX(2);
        nf1Var.setDelegate(this);
        nf1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        nf1Var.setTypeface(vm8.e(this.u1).j);
        nf1Var.setType(3);
        if1 if1Var = this.E1;
        if (if1Var != null) {
            if1Var.b(nf1Var);
        } else {
            final jo4 jo4Var = this.G1;
            Objects.requireNonNull(jo4Var);
            nf1Var.setPositionProvider(new w55(jo4Var, (byte) 22));
            nf1Var.setOnEditing(new cxc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            jo4Var.o(((Boolean) obj).booleanValue());
                            return;
                        default:
                            jo4Var.y0(((Long) obj).longValue());
                            return;
                    }
                }
            });
            nf1Var.setOnSeek(new cxc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            jo4Var.o(((Boolean) obj).booleanValue());
                            return;
                        default:
                            jo4Var.y0(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.D0.addView(nf1Var, eff.c(-2.0f, -2));
        r0(nf1Var, 1);
        d17 d17Var = this.l0;
        if (d17Var != null) {
            nf1Var.j(1.0f / d17Var.c);
            nf1Var.f(-(d17Var.k + d17Var.d));
        }
        return nf1Var;
    }

    public final sp8 X(String str, boolean z) {
        float f;
        d5b d5bVar;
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
        qb6 qb6Var = this.D0;
        if (i > 0) {
            float floor = (float) Math.floor(qb6Var.getMeasuredWidth() * 0.5d);
            d5bVar = new d5b(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(qb6Var.getMeasuredHeight() * 0.5d);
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
        qb6Var.addView(sp8Var);
        if (z) {
            m0(sp8Var);
            o0(sp8Var, true);
        }
        return sp8Var;
    }

    public final defpackage.mb6 Y(java.lang.Object r24, org.telegram.tgnet.TLRPC.Document r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wb6.Y(java.lang.Object, org.telegram.tgnet.TLRPC$Document, boolean):mb6");
    }

    public final w4c Z(boolean z) {
        ((fs8) this).Y1.k0.isFocusable();
        d5b paintingSize = getPaintingSize();
        PointF y0 = y0(null);
        w4c w4cVar = new w4c(getContext(), y0, (int) (paintingSize.a / 9.0f), "", this.p1, this.y0);
        float f = paintingSize.a / 9.0f;
        za6 za6Var = new za6(this, (byte) 3);
        w4cVar.B0 = (int) (0.5f * f);
        w4cVar.C0 = (int) (f * 2.0f);
        w4cVar.D0 = za6Var;
        float f2 = y0.x;
        qb6 qb6Var = this.D0;
        if (f2 == qb6Var.getMeasuredWidth() / 2.0f) {
            w4cVar.setStickyX(2);
        }
        if (y0.y == qb6Var.getMeasuredHeight() / 2.0f) {
            w4cVar.setStickyY(2);
        }
        w4cVar.setDelegate(this);
        w4cVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.u1;
        w4cVar.setTypeface(vm8.e(i).j);
        w4cVar.setType(vm8.e(i).h);
        qb6Var.addView(w4cVar, eff.c(-2.0f, -2));
        d17 d17Var = this.l0;
        if (d17Var != null) {
            w4cVar.j(1.0f / d17Var.c);
            w4cVar.f(-(d17Var.k + d17Var.d));
        }
        if (z) {
            m0(w4cVar);
            w4cVar.q();
            o0(w4cVar, false);
            w4cVar.getFocusedView().requestFocus();
            cn.I3(w4cVar.getFocusedView());
            this.x0 = true;
            int i2 = vm8.e(i).g;
            fb8 fb8Var = this.Y0;
            fb8Var.d(i2, true);
            fb8Var.setOutlineType(vm8.e(i).h);
        }
        return w4cVar;
    }

    @Override
    public final void a() {
        t0(true);
    }

    public final void a0() {
        hb4 hb4Var = this.w0;
        if ((hb4Var instanceof w4c) && !this.x0) {
            w4c w4cVar = (w4c) hb4Var;
            if (w4cVar instanceof nf1) {
                nf1 nf1Var = (nf1) w4cVar;
                nf1Var.z();
                if (nf1Var.H0 == null) {
                    return;
                }
            }
            this.x0 = true;
            w4cVar.q();
            View focusedView = w4cVar.getFocusedView();
            focusedView.requestFocus();
            cn.I3(focusedView);
        }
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
        hashSet.add(Integer.valueOf(d7c.g7));
        hashSet.add(Integer.valueOf(d7c.f7));
        hashSet.add(Integer.valueOf(d7c.h7));
        hashSet.add(Integer.valueOf(d7c.X5));
        hashSet.add(Integer.valueOf(d7c.X6));
    }

    @Override
    public final void b() {
        setTextType((this.y0 + 1) % 4);
    }

    public final int[] b0(hb4 hb4Var) {
        float[] fArr = this.M1;
        fArr[0] = hb4Var.getWidth() / 2.0f;
        fArr[1] = hb4Var.getHeight() / 2.0f;
        hb4Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + hb4Var.getLeft();
        fArr[1] = fArr[1] + hb4Var.getTop();
        ViewParent parent = hb4Var.getParent();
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
        int[] iArr = this.N1;
        iArr[0] = round;
        int round2 = Math.round(fArr[1]);
        iArr[1] = round2;
        Point point = cn.q;
        double d = iArr[0] - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.D0.getRotation());
        double d2 = round2 - (point.y / 2.0f);
        iArr[0] = (point.x / 2) + ((int) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        iArr[1] = (point.y / 2) + ((int) k09.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override
    public final void c(int i) {
        hb4 hb4Var = this.w0;
        if (hb4Var instanceof w4c) {
            r0((w4c) hb4Var, i);
            vm8 e = vm8.e(this.u1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final int c0(boolean z) {
        return this.S1;
    }

    public final void d0(boolean z) {
        if (this.P1) {
            u0(0);
        }
        if (z) {
            n94 n94Var = this.O1;
            if (n94Var != null && n94Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.O1.getMeasuredHeight());
                ofFloat.addUpdateListener(new ab6(this, (byte) 0));
                this.R1 = true;
                ofFloat.addListener(new nb6(this, (byte) 1));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
                return;
            }
            e0();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qb6 qb6Var;
        w4c w4cVar;
        String str;
        if (i == v28.L5 && (qb6Var = this.D0) != null) {
            for (int i3 = 0; i3 < qb6Var.getChildCount(); i3++) {
                View childAt = qb6Var.getChildAt(i3);
                if ((childAt instanceof w4c) && (str = (w4cVar = (w4c) childAt).F0) != null) {
                    w4cVar.setTypeface(str);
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
        d17 d17Var;
        b6 b6Var;
        int i = 0;
        qb6 qb6Var = this.D0;
        if (view == qb6Var) {
            float e = this.I1.e(this.B1);
            if (e > 0.0f) {
                int q1 = d7c.q1(e, 1090519039);
                Paint paint = this.J1;
                paint.setShadowLayer(cn.M(24.0f * e), 0.0f, 0.0f, q1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas.translate(qb6Var.getX(), qb6Var.getY());
                canvas.scale(qb6Var.getScaleX(), qb6Var.getScaleY(), qb6Var.getWidth() / 2.0f, qb6Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, qb6Var.getWidth(), qb6Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, qb6Var.getWidth(), qb6Var.getHeight(), this.K1);
                canvas.restore();
            }
        }
        if ((view == this.A0 || view == this.B0 || ((view == qb6Var && qb6Var.getClipChildren()) || (view == (b6Var = this.C0) && b6Var.getClipChildren()))) && (d17Var = this.l0) != null) {
            canvas.save();
            if (!this.z0) {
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
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.p0;
            float additionalBottom = (((getAdditionalBottom() + (((getMeasuredHeight() - this.S1) - currentActionBarHeight) - cn.M(48.0f))) - scaleY) / 2.0f) + cn.M(8.0f) + i + this.q0;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final void e0() {
        n94 n94Var;
        pa6 pa6Var;
        if (this.S1 > 0 && (pa6Var = ((fs8) this).Y1.O1) != null) {
            pa6Var.a();
        }
        if (!this.P1 && (n94Var = this.O1) != null && n94Var.getVisibility() != 8) {
            this.O1.setVisibility(8);
        }
        this.S1 = 0;
    }

    public final void f0() {
        boolean z;
        boolean z2;
        Bitmap bitmap = this.i0;
        d73 d73Var = null;
        try {
            try {
                wf4 wf4Var = new wf4(getContext());
                wf4Var.g(1);
                wf4Var.f(1);
                wf4Var.b = false;
                xf4 a = wf4Var.a();
                if (!a.c.k()) {
                    if (e41.a) {
                        rk4.d("face detection is not operational");
                    }
                } else {
                    z63 z63Var = new z63((byte) 9);
                    lf0 lf0Var = (lf0) z63Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    z63Var.d = bitmap;
                    lf0Var.a = width;
                    lf0Var.b = height;
                    lf0Var.c = getFrameRotation();
                    if (((ByteBuffer) z63Var.c) == null && ((Bitmap) z63Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(z63Var);
                        ArrayList arrayList = new ArrayList();
                        d5b paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            vf4 vf4Var = (vf4) h.get(h.keyAt(i));
                            int i2 = this.S0;
                            if (i2 % 360 != 90 && i2 % 360 != 270) {
                                z = false;
                            } else {
                                z = true;
                            }
                            ko8 ko8Var = new ko8(vf4Var, bitmap, paintingSize, z);
                            if (ko8Var.d != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList.add(ko8Var);
                            }
                        }
                        this.R0 = arrayList;
                    } catch (Throwable th) {
                        rk4.g(th, true);
                    }
                }
                a.d();
            } catch (Exception e) {
                rk4.g(e, true);
                if (0 != 0) {
                    d73Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                d73Var.d();
            }
            throw th2;
        }
    }

    public final void g0(Integer num) {
        int intValue = num.intValue();
        vm8 vm8Var = this.A1;
        vm8Var.h(intValue, true);
        vm8Var.g();
        setNewColor(num.intValue());
        int d = vm8Var.d();
        ib6 ib6Var = this.l1;
        ib6Var.setSelectedColorIndex(d);
        ib6Var.getAdapter().f();
    }

    public int getAdditionalBottom() {
        return cn.M(24.0f);
    }

    public int getAdditionalTop() {
        return cn.M(48.0f);
    }

    public View getCancelView() {
        return this.e0;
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
        d17 d17Var = this.l0;
        if (d17Var != null) {
            return d17Var.d + d17Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.f0;
    }

    public long getLcm() {
        return this.T0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        co[] coVarArr;
        qb6 qb6Var = this.D0;
        int childCount = qb6Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = qb6Var.getChildAt(i);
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
                                document = rn.e(this.u1, coVar.getDocumentId());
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
        return this.g0;
    }

    public int getPKeyboardHeight() {
        return 0;
    }

    public fr9 getRenderView() {
        return this.A0;
    }

    public float getSelectedEntityBottom() {
        hb4 hb4Var = this.w0;
        qb6 qb6Var = this.D0;
        if (hb4Var == null) {
            return getY() + qb6Var.getMeasuredHeight();
        }
        int[] iArr = new int[2];
        hb4Var.getLocationInWindow(iArr);
        return (qb6Var.getScaleY() * this.w0.getHeight()) + iArr[1];
    }

    public m6c getThanosEffect() {
        if (!m6c.c()) {
            return null;
        }
        if (this.E0 == null) {
            m6c m6cVar = new m6c(getContext(), new za6(this, (byte) 0));
            this.E0 = m6cVar;
            addView(m6cVar);
        }
        return this.E0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.w0 != null) {
            o0(null, true);
        }
        float x = motionEvent.getX();
        pb6 pb6Var = this.A0;
        float translationX = ((x - pb6Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / pb6Var.getScaleX();
        float y = ((((motionEvent.getY() - pb6Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + cn.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / pb6Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-pb6Var.getRotation());
        double d2 = y;
        float measuredWidth = (pb6Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (pb6Var.getMeasuredHeight() / 2.0f) + ((float) k09.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        pb6Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0(Integer num) {
        setNewColor(num.intValue());
        t0(false);
    }

    @Override
    public final boolean i(hb4 hb4Var) {
        return o0(hb4Var, true);
    }

    public final void i0() {
        nmb nmbVar;
        hb4 hb4Var = this.w0;
        if (hb4Var != null) {
            PointF y0 = y0(hb4Var);
            hb4 hb4Var2 = this.w0;
            boolean z = hb4Var2 instanceof nmb;
            qb6 qb6Var = this.D0;
            if (z) {
                nmb nmbVar2 = new nmb(getContext(), (nmb) this.w0, y0);
                nmbVar2.setDelegate(this);
                qb6Var.addView(nmbVar2);
                nmbVar = nmbVar2;
            } else if (hb4Var2 instanceof w4c) {
                w4c w4cVar = new w4c(getContext(), (w4c) this.w0, y0);
                w4cVar.setDelegate(this);
                w4cVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                qb6Var.addView(w4cVar, eff.c(-2.0f, -2));
                nmbVar = w4cVar;
            } else {
                nmbVar = null;
            }
            m0(nmbVar);
            o0(nmbVar, true);
        }
        o8 o8Var = this.w1;
        if (o8Var != null && o8Var.isShowing()) {
            this.w1.d(true);
        }
    }

    public final void j0(boolean z) {
        int i;
        int i2;
        if (this.K0 == 0) {
            int i3 = 0;
            if (z) {
                i = 2;
            } else {
                i = 0;
            }
            this.P0.setLayerType(i, null);
            if (z) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.G0.setLayerType(i2, null);
            if (z) {
                i3 = 2;
            }
            this.F0.setLayerType(i3, null);
        }
    }

    public final boolean k0() {
        if (this.q1) {
            t0(false);
            return true;
        } else if (this.P1) {
            d0(true);
            return true;
        } else if (!this.x0) {
            return false;
        } else {
            o0(null, true);
            return true;
        }
    }

    public abstract void l0(boolean z);

    public final void m0(hb4 hb4Var) {
        if (hb4Var == null) {
            return;
        }
        this.j0.b(hb4Var.getUUID(), new gb6(this, hb4Var, (byte) 0));
    }

    public final void n0(hb4 hb4Var) {
        hb4 hb4Var2 = this.w0;
        if (hb4Var == hb4Var2 && hb4Var2 != null) {
            hb4Var2.l(hb4Var2.r0, false);
            this.w0 = null;
            if (hb4Var instanceof w4c) {
                ValueAnimator valueAnimator = this.N0;
                if (valueAnimator != null && this.L0 != 0) {
                    valueAnimator.cancel();
                }
                z0(0);
            }
        }
        this.D0.removeView(hb4Var);
        if (hb4Var != null) {
            UUID uuid = hb4Var.getUUID();
            ysc yscVar = this.j0;
            yscVar.b.remove(uuid);
            yscVar.c.remove(uuid);
            cn.g3(new ulc(yscVar, (byte) 7));
        }
        ad8 ad8Var = this.P0;
        mo4 mo4Var = this.Q0;
        ad8Var.setValueOverride(mo4Var);
        ad8Var.setShowPreview(true);
        float f = mo4Var.get();
        lzb lzbVar = this.p1;
        lzbVar.c = f;
        p0(lzbVar, null);
    }

    @Override
    public final boolean o() {
        return true;
    }

    public final boolean o0(hb4 hb4Var, boolean z) {
        wb6 wb6Var;
        boolean z2;
        int i;
        int i2;
        boolean z3 = hb4Var instanceof w4c;
        if (z3 && ((i2 = this.L0) != -1 ? i2 != 2 : this.K0 != 2)) {
            ValueAnimator valueAnimator = this.N0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.q1) {
                t0(false);
            }
            z0(2);
        }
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
            fb8 fb8Var = this.Y0;
            fb8Var.setAlignment(i);
            fb8Var.setTypeface(w4cVar.getTypeface().a);
            fb8Var.e(w4cVar.getType(), true);
            this.H0.invalidate();
        }
        hb4 hb4Var2 = this.w0;
        if (hb4Var2 != null) {
            if (hb4Var2 == hb4Var) {
                boolean z4 = this.x0;
                if (!z4 && (hb4Var2 instanceof nf1) && !hb4Var.i0) {
                    a0();
                    return true;
                } else if (!z4) {
                    int[] b0 = b0(hb4Var2);
                    v0(new gb6(this, hb4Var2, (byte) 2), this, 51, b0[0], b0[1] - cn.M(32.0f));
                    return true;
                } else {
                    if (hb4Var2 instanceof w4c) {
                        cn.I3(((w4c) hb4Var2).getFocusedView());
                        d0(false);
                    }
                    return true;
                }
            }
            wb6Var = this;
            hb4Var2.l(hb4Var2.r0, false);
            hb4 hb4Var3 = wb6Var.w0;
            if (hb4Var3 instanceof w4c) {
                ((w4c) hb4Var3).r();
                if (!z3) {
                    wb6Var.x0 = false;
                    cn.x1(((w4c) wb6Var.w0).getFocusedView());
                    wb6Var.d0(false);
                }
            }
            z2 = true;
        } else {
            wb6Var = this;
            z2 = false;
        }
        hb4 hb4Var4 = wb6Var.w0;
        wb6Var.w0 = hb4Var;
        if ((hb4Var4 instanceof w4c) && TextUtils.isEmpty(((w4c) hb4Var4).getText()) && !(hb4Var4 instanceof nf1)) {
            wb6Var.n0(hb4Var4);
        }
        hb4 hb4Var5 = wb6Var.w0;
        mo4 mo4Var = wb6Var.Q0;
        lzb lzbVar = wb6Var.p1;
        ad8 ad8Var = wb6Var.P0;
        if (hb4Var5 != null) {
            b6 b6Var = wb6Var.C0;
            hb4Var5.r0 = b6Var;
            hb4Var5.l(b6Var, true);
            wb6Var.D0.bringChildToFront(wb6Var.w0);
            hb4 hb4Var6 = wb6Var.w0;
            if (hb4Var6 instanceof w4c) {
                w4c w4cVar2 = (w4c) hb4Var6;
                w4cVar2.E0 = false;
                w4cVar2.getSwatch().c = lzbVar.c;
                wb6Var.p0(w4cVar2.getSwatch(), null);
                wb6Var.setTextWeightRange(w4cVar2);
                ad8Var.setValueOverride(new jb6(w4cVar2, (int) (wb6Var.v0.a / 9.0f), (byte) 0));
                ad8Var.setShowPreview(false);
                return true;
            }
            ad8Var.setValueOverride(mo4Var);
            ad8Var.setShowPreview(true);
            lzbVar.c = mo4Var.get();
            wb6Var.p0(lzbVar, null);
            return true;
        }
        ValueAnimator valueAnimator2 = wb6Var.N0;
        if (valueAnimator2 != null && wb6Var.L0 != 0) {
            valueAnimator2.cancel();
        }
        if (wb6Var.q1) {
            wb6Var.t0(false);
        }
        wb6Var.z0(0);
        ad8Var.setValueOverride(mo4Var);
        ad8Var.setShowPreview(true);
        lzbVar.c = mo4Var.get();
        wb6Var.p0(lzbVar, null);
        return z2;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.e().b(this, v28.L5);
    }

    @Override
    public final void onDetachedFromWindow() {
        if1 if1Var = this.E1;
        if (if1Var != null) {
            if1Var.f(null);
            jf1 jf1Var = if1Var.c;
            if (jf1Var != null) {
                jf1Var.e();
                if1Var.c = null;
            }
            if1Var.a.o(false);
        }
        super.onDetachedFromWindow();
        v28.e().n(this, v28.L5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int J;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        if (this.O1 != null) {
            if (cn.S1()) {
                J = i6 - this.O1.getMeasuredHeight();
            } else {
                J = (J() + i6) - this.O1.getMeasuredHeight();
            }
            n94 n94Var = this.O1;
            n94Var.layout(0, J, n94Var.getMeasuredWidth(), this.O1.getMeasuredHeight() + J);
        }
        if (!this.z0) {
            i7 = cn.m;
        }
        pb6 pb6Var = this.A0;
        int ceil = (int) Math.ceil((i5 - pb6Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + hd9.v(8.0f, (((i6 - (a.getCurrentActionBarHeight() + i7)) - cn.M(48.0f)) - pb6Var.getMeasuredHeight()) / 2, i7);
        pb6Var.layout(ceil, additionalTop, pb6Var.getMeasuredWidth() + ceil, pb6Var.getMeasuredHeight() + additionalTop);
        wb wbVar = this.B0;
        wbVar.layout(ceil, additionalTop, wbVar.getMeasuredWidth() + ceil, wbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = pb6Var.getMeasuredWidth();
        qb6 qb6Var = this.D0;
        int measuredWidth2 = ((measuredWidth - qb6Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight = ((pb6Var.getMeasuredHeight() - qb6Var.getMeasuredHeight()) / 2) + additionalTop;
        qb6Var.layout(measuredWidth2, measuredHeight, qb6Var.getMeasuredWidth() + measuredWidth2, qb6Var.getMeasuredHeight() + measuredHeight);
        m6c m6cVar = this.E0;
        if (m6cVar != null) {
            m6cVar.layout(measuredWidth2, measuredHeight, qb6Var.getMeasuredWidth() + measuredWidth2, qb6Var.getMeasuredHeight() + measuredHeight);
        }
        b6 b6Var = this.C0;
        b6Var.layout(ceil, additionalTop, b6Var.getMeasuredWidth() + ceil, b6Var.getMeasuredHeight() + additionalTop);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        df1 df1Var;
        this.t0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int currentActionBarHeight2 = (((cn.q.y - a.getCurrentActionBarHeight()) - getAdditionalTop()) - getAdditionalBottom()) - cn.M(48.0f);
        Bitmap bitmap = this.h0;
        if (bitmap != null) {
            f = bitmap.getWidth();
            currentActionBarHeight = bitmap.getHeight();
        } else {
            currentActionBarHeight = (size2 - a.getCurrentActionBarHeight()) - cn.M(48.0f);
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
        this.A0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        this.B0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        float f4 = f2 / this.v0.a;
        this.u0 = f4;
        qb6 qb6Var = this.D0;
        qb6Var.setScaleX(f4);
        qb6Var.setScaleY(this.u0);
        qb6Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.v0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.v0.b, 1073741824));
        m6c m6cVar = this.E0;
        if (m6cVar != null) {
            m6cVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.v0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.v0.b, 1073741824));
            this.E0.setScaleX(this.u0);
            this.E0.setScaleY(this.u0);
        }
        A0();
        this.C0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        measureChild(this.G0, i, i2);
        measureChild(this.P0, i, i2);
        if1 if1Var = this.E1;
        if (if1Var != null && (df1Var = if1Var.e) != null) {
            df1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.I0, i, i2);
        measureChild(this.H0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.S1), 1073741824));
        rb6 rb6Var = this.F0;
        rb6Var.setPadding(rb6Var.getPaddingLeft(), cn.M(12.0f) + cn.m, rb6Var.getPaddingRight(), rb6Var.getPaddingBottom());
        measureChild(rb6Var, i, i2);
        this.t0 = false;
        if (cn.M(20.0f) >= 0 && !this.P1 && !this.R1) {
            this.t0 = true;
            e0();
            this.t0 = false;
        }
        if (cn.M(20.0f) < 0) {
            e0();
        }
        n94 n94Var = this.O1;
        if (n94Var != null) {
            measureChild(n94Var, i, i2);
        }
    }

    @Override
    public final boolean p() {
        return !this.x0;
    }

    public final void p0(lzb lzbVar, Integer num) {
        lzb lzbVar2 = this.p1;
        if (lzbVar2 != lzbVar) {
            lzbVar2.a = lzbVar.a;
            lzbVar2.b = lzbVar.b;
            lzbVar2.c = lzbVar.c;
            int i = this.u1;
            vm8.e(i).h(lzbVar.a, true);
            vm8.e(i).j(lzbVar.c);
        }
        int i2 = lzbVar.a;
        pb6 pb6Var = this.A0;
        pb6Var.setColor(i2);
        pb6Var.setBrushSize(lzbVar.c);
        int i3 = lzbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new da4(this, num, i3, (byte) 2));
            duration.start();
        } else {
            sb6 sb6Var = this.G0;
            if (sb6Var != null) {
                sb6Var.invalidate();
            }
        }
        hb4 hb4Var = this.w0;
        if ((hb4Var instanceof w4c) && !this.D1) {
            ((w4c) hb4Var).setSwatch(new lzb(lzbVar.b, lzbVar.c, lzbVar.a));
        }
    }

    public final void q0(float f) {
        this.g0 = f;
        this.F0.setTranslationY(-f);
        this.G0.setTranslationY(f);
    }

    @Override
    public final void requestLayout() {
        if (this.t0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(t31 t31Var) {
        boolean z = t31Var instanceof n31;
        ad8 ad8Var = this.P0;
        if (!z && !(t31Var instanceof p31)) {
            ad8Var.b(0.05f, 1.0f);
        } else {
            ad8Var.b(0.4f, 1.75f);
        }
        ad8Var.setDrawCenter(!(t31Var instanceof s31));
        pb6 pb6Var = this.A0;
        if (pb6Var.getCurrentBrush() instanceof s31) {
            this.O0 = true;
        }
        pb6Var.setBrush(t31Var);
        lzb lzbVar = this.p1;
        int i = lzbVar.a;
        lzbVar.a = vm8.e(this.u1).c();
        lzbVar.c = this.Q0.get();
        p0(lzbVar, Integer.valueOf(i));
        this.B0.invalidate();
    }

    public final void s0(float f, float f2, float f3, float f4, float f5) {
        View view;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        this.m0 = f;
        this.r0 = f4;
        this.s0 = f5;
        this.n0 = f2;
        this.o0 = f3;
        this.p0 = f2;
        float f13 = f3 + 0.0f;
        this.q0 = f13;
        for (int i = 0; i < 4; i++) {
            if (i == 0) {
                view = this.D0;
            } else if (i == 1) {
                view = this.C0;
            } else if (i == 2) {
                view = this.A0;
            } else {
                view = this.B0;
            }
            d17 d17Var = this.l0;
            if (d17Var != null) {
                float f14 = d17Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    int i2 = d17Var.k;
                    if (i2 == 90 || i2 == 270) {
                        measuredHeight = measuredWidth;
                        measuredWidth = measuredHeight;
                    }
                    float max = Math.max(f4 / ((int) (d17Var.e * f11)), f5 / ((int) (d17Var.f * f12)));
                    f7 = f14 * max;
                    float C = bxb.C(d17Var.a, measuredWidth, f, max);
                    float f15 = d17Var.c;
                    f8 = (C * f15) + f2;
                    f6 = 1.0f;
                    f9 = (d17Var.b * measuredHeight * f * max * f15) + f13;
                    f10 = d17Var.d + i2;
                } else {
                    return;
                }
            } else {
                f6 = 1.0f;
                if (i == 0) {
                    f7 = this.u0 * 1.0f;
                } else {
                    f7 = 1.0f;
                }
                f8 = f2;
                f9 = f13;
                f10 = 0.0f;
            }
            float f16 = ((-this.S1) / 2.0f) + f9;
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
        A0();
        invalidate();
    }

    public void setBlurredBackgroundDrawableForTools(ho0 ho0Var) {
        ho0Var.r(cn.M(4.0f));
        this.L1 = ho0Var;
    }

    public void setDrawShadow(boolean z) {
        this.B1 = z;
        invalidate();
        setClipChildren(!z);
    }

    public void setOffsetTranslationX(float f) {
        if (this.K0 == 0) {
            this.P0.setTranslationX(f);
        }
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.z1 = runnable;
    }

    @Override
    public final void t() {
        pa6 pa6Var;
        if (!this.Q1 && !this.P1) {
            Z(true);
            return;
        }
        boolean z = this.P1;
        if (z && (pa6Var = ((fs8) this).Y1.O1) != null) {
            pa6Var.e = true;
        }
        u0(!z ? 1 : 0);
        if (z) {
            hb4 hb4Var = this.w0;
            if (hb4Var instanceof w4c) {
                cn.I3(((w4c) hb4Var).getEditText());
            }
        }
    }

    public final void t0(final boolean z) {
        float f;
        boolean z2;
        if (this.q1 != z) {
            this.q1 = z;
            h8b h8bVar = this.r1;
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
            this.r1 = h8bVar2;
            i8b i8bVar = new i8b();
            if (!z) {
                f2 = 0.0f;
            }
            i8bVar.i = f2;
            i8bVar.b(1250.0f);
            i8bVar.a(1.0f);
            h8bVar2.m = i8bVar;
            if (!this.Q1 && !this.P1) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.G0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.r1.b(new kz3() {
                @Override
                public final void a(h8b h8bVar3, float f3, float f4) {
                    int i;
                    wb6 wb6Var = wb6.this;
                    sb6 sb6Var = wb6Var.G0;
                    float f5 = f3 / 1000.0f;
                    wb6Var.s1 = f5;
                    float f6 = ((1.0f - f5) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f6);
                    viewGroup.setScaleY(f6);
                    viewGroup.setTranslationY((Math.min(wb6Var.s1, 0.25f) * cn.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(wb6Var.s1, 0.25f) / 0.25f));
                    ib6 ib6Var = wb6Var.l1;
                    float f7 = wb6Var.s1;
                    boolean z3 = z;
                    ib6Var.K1(z3, f7);
                    wb6Var.f0.setProgress(wb6Var.s1);
                    wb6Var.e0.setProgress(wb6Var.s1);
                    wb6Var.J0.setTranslationY(cn.M(32.0f) * wb6Var.s1);
                    if (zArr[0]) {
                        float f8 = wb6Var.s1;
                        if (!z3) {
                            f8 = 1.0f - f8;
                        }
                        float M = cn.M(40.0f) * f8;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        sb6Var.setTranslationY(translationY - (M * i));
                    }
                    sb6Var.invalidate();
                    if (viewGroup == wb6Var.Y0) {
                        wb6Var.H0.invalidate();
                    }
                }
            });
            this.r1.a(new db6(this, z, (byte) 1));
            this.r1.h();
            if (z) {
                ib6 ib6Var = this.l1;
                ib6Var.setVisibility(0);
                ib6Var.setSelectedColorIndex(vm8.e(this.u1).d());
            }
        }
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        Point point = cn.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.D0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) k09.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(int i) {
        boolean z;
        fb8 fb8Var = this.Y0;
        if (i == 1) {
            n94 n94Var = this.O1;
            if (n94Var != null && n94Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            n94 n94Var2 = this.O1;
            if (n94Var2 != null && n94Var2.g1 != yuc.w0) {
                removeView(n94Var2);
                n94Var2 = null;
                this.O1 = null;
            }
            if (n94Var2 == null) {
                n94 n94Var3 = new n94(null, true, false, false, getContext(), false, null, null, true, this.v1, false, false);
                this.O1 = n94Var3;
                n94Var3.Y0 = true;
                n94Var3.setVisibility(8);
                if (cn.S1()) {
                    this.O1.setForseMultiwindowLayout(true);
                }
                this.O1.setDelegate(new ob6(this));
                addView(this.O1);
            }
            this.O1.setVisibility(0);
            this.P1 = true;
            n94 n94Var4 = this.O1;
            if (this.T1 <= 0) {
                if (cn.S1()) {
                    this.T1 = cn.M(150.0f);
                } else {
                    this.T1 = cq7.f1().getInt("kbd_height", cn.M(200.0f));
                }
            }
            int i2 = this.U1;
            if (i2 <= 0) {
                if (cn.S1()) {
                    i2 = cn.M(150.0f);
                    this.U1 = i2;
                } else {
                    i2 = cq7.f1().getInt("kbd_height_land3", cn.M(200.0f));
                    this.U1 = i2;
                }
            }
            Point point = cn.q;
            if (point.x <= point.y) {
                i2 = this.T1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) n94Var4.getLayoutParams();
            layoutParams.height = i2;
            n94Var4.setLayoutParams(layoutParams);
            if (!cn.E && !cn.S1()) {
                hb4 hb4Var = this.w0;
                if (hb4Var instanceof w4c) {
                    cn.x1(((w4c) hb4Var).getEditText());
                }
            }
            this.S1 = i2;
            requestLayout();
            pa6 pa6Var = ((fs8) this).Y1.O1;
            if (pa6Var != null) {
                pa6Var.a();
            }
            m22 emojiButton = fb8Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(k22.d, true);
            }
            getHeight();
            if (!z && !this.Q1) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.S1, 0.0f);
                ofFloat.addUpdateListener(new ab6(this, (byte) 1));
                ofFloat.addListener(new nb6(this, (byte) 0));
                ofFloat.start();
                return;
            }
            return;
        }
        m22 emojiButton2 = fb8Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(k22.e, true);
        }
        n94 n94Var5 = this.O1;
        if (n94Var5 != null) {
            this.P1 = false;
            if (cn.D || cn.E) {
                n94Var5.setVisibility(8);
            }
        }
        if (i == 0) {
            this.S1 = 0;
        }
        pa6 pa6Var2 = ((fs8) this).Y1.O1;
        if (pa6Var2 != null) {
            pa6Var2.a();
        }
        requestLayout();
        getHeight();
    }

    @Override
    public final void updateColors() {
        this.t1.setColor(-15132391);
    }

    @Override
    public final int[] v(hb4 hb4Var) {
        return b0(hb4Var);
    }

    public final void v0(Runnable runnable, wb6 wb6Var, int i, int i2, int i3) {
        o8 o8Var = this.w1;
        if (o8Var != null && o8Var.isShowing()) {
            this.w1.d(true);
            return;
        }
        if (this.x1 == null) {
            this.y1 = new Rect();
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), this.v1);
            this.x1 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(true);
            this.x1.setBackgroundColor(-14145495);
            this.x1.setOnTouchListener(new c7(this, (byte) 7));
            this.x1.setDispatchKeyEventListener(new cb6(this));
            this.x1.setShownFromBottom(true);
        }
        this.x1.d();
        runnable.run();
        if (this.w1 == null) {
            o8 o8Var2 = new o8(this.x1, -2, -2);
            this.w1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(2131755191);
            this.w1.setOutsideTouchable(true);
            this.w1.setClippingEnabled(true);
            this.w1.setInputMethodMode(2);
            this.w1.setSoftInputMode(0);
            this.w1.getContentView().setFocusableInTouchMode(true);
            this.w1.setOnDismissListener(new z6(this, (byte) 5));
        }
        this.x1.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE));
        this.w1.setFocusable(true);
        this.w1.showAtLocation(wb6Var, i, i2 - (this.x1.getMeasuredWidth() / 2), i3 - this.x1.getMeasuredHeight());
        o8.i(this.x1);
    }

    @Override
    public final vm8 w() {
        return vm8.e(this.u1);
    }

    public final void w0(boolean z) {
        float f;
        if (this.j1 != z) {
            this.j1 = z;
            h8b h8bVar = this.k1;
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
            this.k1 = h8bVar2;
            i8b i8bVar = new i8b();
            if (!z) {
                f2 = 0.0f;
            }
            i8bVar.i = f2;
            i8bVar.b(1250.0f);
            i8bVar.a(1.0f);
            h8bVar2.m = i8bVar;
            if (z) {
                qb8 qb8Var = this.Z0;
                qb8Var.setAlpha(0.0f);
                qb8Var.setVisibility(0);
            }
            this.k1.b(new a40(this, (byte) 5));
            this.k1.a(new db6(this, z, (byte) 0));
            this.k1.h();
        }
    }

    public final void x0() {
        if1 if1Var = this.E1;
        if (if1Var != null) {
            if1Var.b.e();
            jf1 jf1Var = if1Var.c;
            if (jf1Var != null) {
                jf1Var.e();
                if1Var.c = null;
            }
        }
        this.A0.h();
        this.D0.setVisibility(8);
        this.C0.setVisibility(8);
        this.k0.postRunnable(new vs3((byte) 19));
    }

    public final PointF y0(hb4 hb4Var) {
        float f = 200.0f;
        d17 d17Var = this.l0;
        if (d17Var != null) {
            f = 200.0f / d17Var.c;
        }
        if (hb4Var != null) {
            PointF position = hb4Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = 100.0f;
        if (d17Var != null) {
            f2 = 100.0f / d17Var.c;
        }
        PointF V = V();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                qb6 qb6Var = this.D0;
                if (i >= qb6Var.getChildCount()) {
                    break;
                }
                View childAt = qb6Var.getChildAt(i);
                if (childAt instanceof hb4) {
                    PointF position2 = ((hb4) childAt).getPosition();
                    if (((float) Math.sqrt(Math.pow(position2.y - V.y, 2.0d) + Math.pow(position2.x - V.x, 2.0d))) < f2) {
                        z = true;
                    }
                }
                i++;
            }
            if (!z) {
                return V;
            }
            V = new PointF(V.x + f, V.y + f);
        }
    }

    @Override
    public final void z() {
        v0(new za6(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0(int i) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        boolean z;
        if (this.K0 != i && this.L0 != i) {
            ValueAnimator valueAnimator = this.N0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.K0;
            ViewGroup viewGroup3 = this.Y0;
            ViewGroup viewGroup4 = this.X0;
            if (i2 == 0) {
                viewGroup = viewGroup4;
            } else if (i2 == 2) {
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            this.L0 = i;
            if (i == 0) {
                viewGroup2 = viewGroup4;
            } else if (i == 2) {
                viewGroup2 = viewGroup3;
            } else {
                viewGroup2 = null;
            }
            int i3 = this.u1;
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
            lzb lzbVar = this.p1;
            lzbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.D1 = z2;
            p0(lzbVar, null);
            this.D1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.N0 = duration;
            duration.setInterpolator(k93.f);
            this.N0.addUpdateListener(new im(this, viewGroup, viewGroup2, (byte) 2));
            this.N0.addListener(new ct1(this, viewGroup, viewGroup2, i, (byte) 3));
            this.N0.start();
        }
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
