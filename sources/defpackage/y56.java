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
public abstract class y56 extends pya implements u58, c74, p58, nya, tw7 {
    public final s56 A0;
    public boolean A1;
    public wzb B0;
    public final qd1 B1;
    public final t56 C0;
    public m56 C1;
    public final u56 D0;
    public final zd3 D1;
    public final t56 E0;
    public boolean E1;
    public final FrameLayout F0;
    public final gn F1;
    public h7 G0;
    public final Paint G1;
    public int H0;
    public final Paint H1;
    public int I0;
    public qm0 I1;
    public float J0;
    public final float[] J1;
    public ValueAnimator K0;
    public final int[] K1;
    public boolean L0;
    public n54 L1;
    public final o78 M0;
    public boolean M1;
    public final en4 N0;
    public boolean N1;
    public ArrayList O0;
    public boolean O1;
    public final int P0;
    public int P1;
    public BigInteger Q0;
    public int Q1;
    public TextView R0;
    public int R1;
    public TextView S0;
    public int S1;
    public TextView T0;
    public boolean T1;
    public final v58 U0;
    public final r58 V0;
    public final d68 W0;
    public final ImageView X0;
    public final LinearLayout Y0;
    public final TextView Z0;
    public final TextView a1;
    public final h58 b0;
    public final TextView b1;
    public final m58 c0;
    public final TextView c1;
    public float d0;
    public final Paint d1;
    public final Bitmap e0;
    public final Paint e1;
    public final Bitmap f0;
    public float f1;
    public final ylc g0;
    public boolean g1;
    public final xr3 h0;
    public l1b h1;
    public final ov6 i0;
    public final k56 i1;
    public float j0;
    public final Paint j1;
    public float k0;
    public final Paint k1;
    public float l0;
    public final Paint l1;
    public float m0;
    public final vsb m1;
    public float n0;
    public boolean n1;
    public float o0;
    public l1b o1;
    public float p0;
    public float p1;
    public boolean q0;
    public final Paint q1;
    public float r0;
    public final int r1;
    public jya s0;
    public final y46 s1;
    public e74 t0;
    public o8 t1;
    public boolean u0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout u1;
    public int v0;
    public Rect v1;
    public final boolean w0;
    public Runnable w1;
    public final r56 x0;
    public final hh8 x1;
    public final wb y0;
    public boolean y1;
    public final b6 z0;
    public float z1;

    public y56(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, ov6 ov6Var, gk8 gk8Var, final k0c k0cVar) {
        super(context, activity);
        qd1 qd1Var;
        boolean z;
        sm8 sm8Var;
        int i3;
        py3[] py3VarArr;
        vd1 vd1Var;
        boolean z2 = false;
        this.H0 = 0;
        this.I0 = -1;
        sm8 sm8Var2 = (sm8) this;
        this.N0 = new en4(sm8Var2, (byte) 9);
        this.d1 = new Paint(1);
        this.e1 = new Paint(1);
        this.j1 = new Paint(1);
        this.k1 = new Paint(1);
        this.l1 = new Paint(1);
        vsb vsbVar = new vsb(1.0f, 0.016773745f, -1);
        this.m1 = vsbVar;
        this.q1 = new Paint(1);
        zd3 zd3Var = new zd3(sm8Var2);
        this.D1 = zd3Var;
        this.E1 = false;
        this.F1 = new gn(350L, (View) this, a73.h);
        this.G1 = new Paint(1);
        Paint paint = new Paint(1);
        this.H1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.J1 = new float[2];
        this.K1 = new int[2];
        new gx3(sm8Var2, (byte) 20);
        setDelegate(this);
        this.r1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        if (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.U(i)) {
            qd1Var = new qd1(captionsVideoFile, zd3Var);
        } else {
            qd1Var = null;
        }
        this.B1 = qd1Var;
        if (qd1Var != null) {
            qd1Var.d = new ya5(sm8Var2, (byte) 28);
        }
        this.s1 = new k0c() {
            @Override
            public final boolean a() {
                return p0c.I.o();
            }

            @Override
            public final ColorFilter b() {
                return p0c.p3;
            }

            @Override
            public final Paint c(String str) {
                return p0c.V0(str);
            }

            @Override
            public final uja d() {
                return p0c.X;
            }

            @Override
            public final boolean e() {
                return hqa.B0;
            }

            @Override
            public final int f(int i4) {
                return h(i4);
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
            public final int h(int i4) {
                if (i4 == p0c.A8) {
                    return -14145495;
                }
                if (i4 != p0c.y8) {
                    if (i4 == p0c.b5) {
                        return -14737633;
                    }
                    if (i4 == p0c.d5) {
                        return -592138;
                    }
                    if (i4 == p0c.l5) {
                        return -8553091;
                    }
                    if (i4 != p0c.tf) {
                        if (i4 == p0c.wf) {
                            return -1610612736;
                        }
                        if (i4 == p0c.zf || i4 == p0c.Df || i4 == p0c.yf) {
                            return -9539985;
                        }
                        if (i4 != p0c.A6) {
                            int i5 = p0c.vi;
                            if (i4 == i5) {
                                return -11754001;
                            }
                            if (i4 == p0c.c6) {
                                return 536870911;
                            }
                            if (i4 != p0c.oi && i4 != p0c.ni && i4 != p0c.pi) {
                                if (i4 == p0c.qi) {
                                    return 352321535;
                                }
                                if (i4 != p0c.vf && i4 != i5) {
                                    if (i4 == p0c.uf) {
                                        return 780633991;
                                    }
                                    if (i4 == p0c.U6) {
                                        return -15921907;
                                    }
                                    if (i4 == p0c.g7) {
                                        return -12500671;
                                    }
                                    if (i4 == p0c.f7) {
                                        return -13133079;
                                    }
                                    if (i4 == p0c.h7) {
                                        return -1;
                                    }
                                    if (i4 == p0c.X5) {
                                        return -15198183;
                                    }
                                    if (i4 == p0c.X6) {
                                        return -16777216;
                                    }
                                    k0c k0cVar2 = k0c.this;
                                    if (k0cVar2 != null) {
                                        return k0cVar2.h(i4);
                                    }
                                    return p0c.v0(null, i4, false);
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
            public final int j(int i4) {
                return h(i4);
            }

            @Override
            public final void i(int i4, int i5) {
            }
        };
        this.i0 = ov6Var;
        this.w0 = context instanceof BubbleActivity;
        hh8 e = hh8.e(i);
        this.x1 = e;
        e.i(0, true);
        vsbVar.a = e.c();
        vsbVar.c = e.i;
        xr3 xr3Var = new xr3("Paint", true);
        this.h0 = xr3Var;
        this.e0 = bitmap;
        this.f0 = bitmap2;
        this.P0 = i2;
        ylc ylcVar = new ylc();
        this.g0 = ylcVar;
        byte b = 2;
        ylcVar.a = new c45(sm8Var2, (byte) 17);
        sm8 sm8Var3 = sm8Var2;
        r56 r56Var = new r56(sm8Var3, context, new v78(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.x0 = r56Var;
        r56Var.setDelegate(new xq4(sm8Var3, gk8Var, false, (byte) 6));
        r56Var.setUndoStore(ylcVar);
        r56Var.setQueue(xr3Var);
        r56Var.setVisibility(4);
        addView(r56Var, o6f.e(-1, -1, 51));
        wb wbVar = new wb((byte) 19, context, sm8Var3);
        this.y0 = wbVar;
        wbVar.setVisibility(4);
        addView(wbVar, o6f.e(-1, -1, 51));
        byte b2 = 11;
        s56 s56Var = new s56(sm8Var3, context, new pr4(sm8Var3, (byte) 11));
        this.A0 = s56Var;
        addView(s56Var);
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i4 = 0;
            vd1 vd1Var2 = null;
            while (i4 < size) {
                dsc dscVar = (dsc) arrayList.get(i4);
                byte b3 = dscVar.a;
                if (b3 == 0) {
                    ?? Y = Y(dscVar.C, dscVar.B, z2);
                    if ((dscVar.b & 2) != 0) {
                        Y.r(z2);
                    }
                    ViewGroup.LayoutParams layoutParams = Y.getLayoutParams();
                    layoutParams.width = dscVar.q;
                    layoutParams.height = dscVar.r;
                    sm8Var = sm8Var3;
                    i3 = size;
                    vd1Var = Y;
                } else if (b3 == b2) {
                    if (vd1Var2 != null) {
                        i3 = size;
                        vd1Var2.u(dscVar.V, dscVar.W, dscVar.j, dscVar.X);
                        sm8Var = sm8Var3;
                        i4++;
                        size = i3;
                        sm8Var3 = sm8Var;
                        z2 = false;
                        b2 = 11;
                        b = 2;
                    } else {
                        i3 = size;
                        vd1 W = W();
                        W.setType(dscVar.b);
                        W.setTypeface(dscVar.n);
                        W.setBaseFontSize(dscVar.m);
                        r0(W, dscVar.p);
                        vsb swatch = W.getSwatch();
                        swatch.a = dscVar.l;
                        W.setSwatch(swatch);
                        sm8Var = sm8Var3;
                        W.u(dscVar.V, dscVar.W, dscVar.j, dscVar.X);
                        vd1Var2 = W;
                        vd1Var = W;
                    }
                } else {
                    sm8Var = sm8Var3;
                    i3 = size;
                    if (b3 == 1) {
                        ?? Z = Z(z2);
                        Z.setType(dscVar.b);
                        Z.setTypeface(dscVar.n);
                        Z.setBaseFontSize(dscVar.m);
                        SpannableString spannableString = new SpannableString(dscVar.j);
                        ArrayList arrayList2 = dscVar.k;
                        int size2 = arrayList2.size();
                        ArrayList arrayList3 = arrayList2;
                        for (int i5 = z2; i5 < size2; i5++) {
                            csc cscVar = (csc) arrayList3.get(i5);
                            ArrayList arrayList4 = arrayList3;
                            bn bnVar = new bn(cscVar.document_id, Z.getFontMetricsInt());
                            int i6 = cscVar.offset;
                            spannableString.setSpan(bnVar, i6, cscVar.length + i6, 33);
                            size2 = size2;
                            arrayList3 = arrayList4;
                        }
                        CharSequence m = sy3.m(spannableString, Z.getFontMetricsInt(), false, null, 0);
                        if ((m instanceof Spanned) && (py3VarArr = (py3[]) ((Spanned) m).getSpans(0, m.length(), py3.class)) != null) {
                            for (py3 py3Var : py3VarArr) {
                                py3Var.b = 0.85f;
                            }
                        }
                        Z.setText(m);
                        r0(Z, dscVar.p);
                        vsb swatch2 = Z.getSwatch();
                        swatch2.a = dscVar.l;
                        Z.setSwatch(swatch2);
                        vd1Var = Z;
                    } else {
                        byte b4 = b;
                        if (b3 == b4) {
                            ?? X = X(dscVar.j, false);
                            X.D0 = false;
                            if ((dscVar.b & b4) != 0) {
                                X.r(false);
                            }
                            if ((dscVar.b & 16) != 0) {
                                X.t(false);
                            }
                            ViewGroup.LayoutParams layoutParams2 = X.getLayoutParams();
                            layoutParams2.width = dscVar.q;
                            layoutParams2.height = dscVar.r;
                            vd1Var = X;
                        } else {
                            i4++;
                            size = i3;
                            sm8Var3 = sm8Var;
                            z2 = false;
                            b2 = 11;
                            b = 2;
                        }
                    }
                }
                vd1Var.setX((dscVar.c * this.s0.a) - (((1.0f - dscVar.v) * dscVar.q) / 2.0f));
                vd1Var.setY((dscVar.d * this.s0.b) - (((1.0f - dscVar.v) * dscVar.r) / 2.0f));
                vd1Var.setPosition(new PointF((dscVar.q / 2.0f) + vd1Var.getX(), (dscVar.r / 2.0f) + vd1Var.getY()));
                vd1Var.setScale(dscVar.v);
                vd1Var.setRotation((float) (((-dscVar.e) / 3.141592653589793d) * 180.0d));
                i4++;
                size = i3;
                sm8Var3 = sm8Var;
                z2 = false;
                b2 = 11;
                b = 2;
            }
        }
        final sm8 sm8Var4 = sm8Var3;
        this.A0.setVisibility(4);
        b6 b6Var = new b6(context, (byte) 18);
        this.z0 = b6Var;
        addView(b6Var);
        ?? t56Var = new t56(sm8Var4, context, (byte) 0);
        this.C0 = t56Var;
        t56Var.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        t56Var.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(t56Var, o6f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(2131232561);
        imageView.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        imageView.setBackground(p0c.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                sm8 sm8Var5 = sm8Var4;
                switch (b5) {
                    case 0:
                        r56 r56Var2 = sm8Var5.x0;
                        if (r56Var2 != null && (r56Var2.getCurrentBrush() instanceof a21)) {
                            r56Var2.b();
                            sm8Var5.U0.setSelectedIndex(1);
                            sm8Var5.s((b21) b21.a.get(0));
                            return;
                        }
                        sm8Var5.g0.c();
                        return;
                    case 1:
                        r56 r56Var3 = sm8Var5.x0;
                        ylc ylcVar2 = sm8Var5.g0;
                        if (ylcVar2.a()) {
                            if (r56Var3 != null && (r56Var3.getCurrentBrush() instanceof a21)) {
                                r56Var3.b();
                                sm8Var5.U0.setSelectedIndex(1);
                                sm8Var5.s((b21) b21.a.get(0));
                            }
                            r56Var3.a();
                            ylcVar2.c.clear();
                            ylcVar2.b.clear();
                            bm.g3(new eyb(ylcVar2, (byte) 23));
                            sm8Var5.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        e74 e74Var = sm8Var5.t0;
                        if (e74Var instanceof hyb) {
                            bm.x1(((hyb) e74Var).getFocusedView());
                        }
                        if (sm8Var5.M1) {
                            sm8Var5.d0(false);
                        }
                        sm8Var5.n0(sm8Var5.t0);
                        sm8Var5.o0(null, true);
                        return;
                    default:
                        sm8Var5.o0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        t56Var.addView(imageView, o6f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(p0c.d0(822083583, 7, -1));
        linearLayout.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.Z0 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(wi6.M0(2131746860, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131232562);
        linearLayout.addView(imageView2, o6f.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, o6f.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new f20((byte) 8));
        t56Var.addView(linearLayout, o6f.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.a1 = textView2;
        textView2.setBackground(p0c.d0(822083583, 7, -1));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setText(wi6.M0(2131746872, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                sm8 sm8Var5 = sm8Var4;
                switch (b5) {
                    case 0:
                        r56 r56Var2 = sm8Var5.x0;
                        if (r56Var2 != null && (r56Var2.getCurrentBrush() instanceof a21)) {
                            r56Var2.b();
                            sm8Var5.U0.setSelectedIndex(1);
                            sm8Var5.s((b21) b21.a.get(0));
                            return;
                        }
                        sm8Var5.g0.c();
                        return;
                    case 1:
                        r56 r56Var3 = sm8Var5.x0;
                        ylc ylcVar2 = sm8Var5.g0;
                        if (ylcVar2.a()) {
                            if (r56Var3 != null && (r56Var3.getCurrentBrush() instanceof a21)) {
                                r56Var3.b();
                                sm8Var5.U0.setSelectedIndex(1);
                                sm8Var5.s((b21) b21.a.get(0));
                            }
                            r56Var3.a();
                            ylcVar2.c.clear();
                            ylcVar2.b.clear();
                            bm.g3(new eyb(ylcVar2, (byte) 23));
                            sm8Var5.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        e74 e74Var = sm8Var5.t0;
                        if (e74Var instanceof hyb) {
                            bm.x1(((hyb) e74Var).getFocusedView());
                        }
                        if (sm8Var5.M1) {
                            sm8Var5.d0(false);
                        }
                        sm8Var5.n0(sm8Var5.t0);
                        sm8Var5.o0(null, true);
                        return;
                    default:
                        sm8Var5.o0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        t56Var.addView(textView2, o6f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.b1 = textView3;
        textView3.setBackground(p0c.d0(822083583, 7, -1));
        textView3.setText(wi6.M0(2131752057, null));
        textView3.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 16.0f);
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                sm8 sm8Var5 = sm8Var4;
                switch (b5) {
                    case 0:
                        r56 r56Var2 = sm8Var5.x0;
                        if (r56Var2 != null && (r56Var2.getCurrentBrush() instanceof a21)) {
                            r56Var2.b();
                            sm8Var5.U0.setSelectedIndex(1);
                            sm8Var5.s((b21) b21.a.get(0));
                            return;
                        }
                        sm8Var5.g0.c();
                        return;
                    case 1:
                        r56 r56Var3 = sm8Var5.x0;
                        ylc ylcVar2 = sm8Var5.g0;
                        if (ylcVar2.a()) {
                            if (r56Var3 != null && (r56Var3.getCurrentBrush() instanceof a21)) {
                                r56Var3.b();
                                sm8Var5.U0.setSelectedIndex(1);
                                sm8Var5.s((b21) b21.a.get(0));
                            }
                            r56Var3.a();
                            ylcVar2.c.clear();
                            ylcVar2.b.clear();
                            bm.g3(new eyb(ylcVar2, (byte) 23));
                            sm8Var5.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        e74 e74Var = sm8Var5.t0;
                        if (e74Var instanceof hyb) {
                            bm.x1(((hyb) e74Var).getFocusedView());
                        }
                        if (sm8Var5.M1) {
                            sm8Var5.d0(false);
                        }
                        sm8Var5.n0(sm8Var5.t0);
                        sm8Var5.o0(null, true);
                        return;
                    default:
                        sm8Var5.o0(null, true);
                        return;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        t56Var.addView(textView3, o6f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.c1 = textView4;
        textView4.setBackground(p0c.d0(822083583, 7, -1));
        textView4.setText(wi6.M0(2131751310, null));
        textView4.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(bm.o());
        textView4.setTextSize(1, 16.0f);
        textView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                sm8 sm8Var5 = sm8Var4;
                switch (b5) {
                    case 0:
                        r56 r56Var2 = sm8Var5.x0;
                        if (r56Var2 != null && (r56Var2.getCurrentBrush() instanceof a21)) {
                            r56Var2.b();
                            sm8Var5.U0.setSelectedIndex(1);
                            sm8Var5.s((b21) b21.a.get(0));
                            return;
                        }
                        sm8Var5.g0.c();
                        return;
                    case 1:
                        r56 r56Var3 = sm8Var5.x0;
                        ylc ylcVar2 = sm8Var5.g0;
                        if (ylcVar2.a()) {
                            if (r56Var3 != null && (r56Var3.getCurrentBrush() instanceof a21)) {
                                r56Var3.b();
                                sm8Var5.U0.setSelectedIndex(1);
                                sm8Var5.s((b21) b21.a.get(0));
                            }
                            r56Var3.a();
                            ylcVar2.c.clear();
                            ylcVar2.b.clear();
                            bm.g3(new eyb(ylcVar2, (byte) 23));
                            sm8Var5.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        e74 e74Var = sm8Var5.t0;
                        if (e74Var instanceof hyb) {
                            bm.x1(((hyb) e74Var).getFocusedView());
                        }
                        if (sm8Var5.M1) {
                            sm8Var5.d0(false);
                        }
                        sm8Var5.n0(sm8Var5.t0);
                        sm8Var5.o0(null, true);
                        return;
                    default:
                        sm8Var5.o0(null, true);
                        return;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        t56Var.addView(textView4, o6f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        u56 u56Var = new u56(sm8Var4, context);
        this.D0 = u56Var;
        u56Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), 0);
        u56Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(u56Var, o6f.e(-1, 104, 80));
        if (bitmap2 != null) {
            z = true;
        } else {
            z = false;
        }
        v58 v58Var = new v58(context, z);
        this.U0 = v58Var;
        v58Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        v58Var.setDelegate(this);
        v58Var.setSelectedIndex(1);
        u56Var.addView(v58Var, o6f.c(48.0f, -1));
        r58 r58Var = new r58(context);
        this.V0 = r58Var;
        r58Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        r58Var.setVisibility(8);
        r58Var.setDelegate(this);
        r58Var.setAlignment(hh8.e(i).g);
        u56Var.addView(r58Var, o6f.c(48.0f, -1));
        t56 t56Var2 = new t56(sm8Var4, context, (byte) 1);
        this.E0 = t56Var2;
        addView(t56Var2, o6f.c(-1.0f, -1));
        d68 d68Var = new d68(context);
        this.W0 = d68Var;
        d68Var.setVisibility(8);
        d68Var.setOnItemClickListener(new wk4(sm8Var4, (byte) 8));
        r58Var.setTypefaceListView(d68Var);
        t56Var2.addView(d68Var, o6f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.d1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.d1.setColor(1728053247);
        this.d1.setStrokeWidth(Math.max(2, bm.M(1.0f)));
        this.e1.setColor(p0c.u0(p0c.A8, this.s1));
        k56 k56Var = new k56(sm8Var4, context);
        this.i1 = k56Var;
        k56Var.setVisibility(8);
        k56Var.setColorPalette(hh8.e(i));
        k56Var.setColorListener(new a56(sm8Var4, (byte) 0));
        u56Var.addView(k56Var, o6f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        h58 h58Var = new h58(context);
        this.b0 = h58Var;
        h58Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        h58Var.setBackground(p0c.d0(1090519039, 1, -1));
        u56Var.addView(h58Var, o6f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        m58 m58Var = new m58(context);
        this.c0 = m58Var;
        m58Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        m58Var.setBackground(p0c.d0(1090519039, 1, -1));
        m58Var.setOnClickListener(new p25(sm8Var4, context, bitmap2, (byte) 5));
        u56Var.addView(m58Var, o6f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        o78 o78Var = new o78(context);
        this.M0 = o78Var;
        o78Var.setColorSwatch(this.m1);
        o78Var.setRenderView(this.x0);
        o78Var.setValueOverride(this.N0);
        this.m1.c = this.N0.get();
        o78Var.setOnUpdate(new d33(sm8Var4, i, (byte) 18));
        addView(o78Var, o6f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.F0 = frameLayout;
        addView(frameLayout, o6f.c(-1.0f, -1));
        this.l1.setStyle(style);
        this.l1.setStrokeWidth(bm.M(2.0f));
        p0(this.m1, null);
        s((b21) b21.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = bm.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), bm.M(100.0f), (int) (point.y * 0.65d))));
        }
    }

    public ViewGroup getBarView() {
        if (this.H0 == 2) {
            return this.V0;
        }
        return this.U0;
    }

    private int getFrameRotation() {
        int i = this.P0;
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

    private jya getPaintingSize() {
        int i;
        jya jyaVar = this.s0;
        if (jyaVar != null) {
            return jyaVar;
        }
        Bitmap bitmap = this.e0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = hqa.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        jya jyaVar2 = new jya(width, height);
        float f = i;
        jyaVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        jyaVar2.b = floor;
        if (floor > f) {
            jyaVar2.b = f;
            jyaVar2.a = (float) Math.floor((f * width) / height);
        }
        this.s0 = jyaVar2;
        return jyaVar2;
    }

    public static void r0(hyb hybVar, int i) {
        int i2;
        hybVar.setAlign(i);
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
        hybVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = wi6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        hybVar.getEditText().setTextAlignment(i3);
    }

    public void setNewColor(int i) {
        vsb vsbVar = this.m1;
        int i2 = vsbVar.a;
        vsbVar.a = i;
        p0(vsbVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new co(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.v0 = i;
        e74 e74Var = this.t0;
        if (e74Var instanceof hyb) {
            ((hyb) e74Var).setType(i);
        }
        hh8 e = hh8.e(this.r1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.V0.setOutlineType(i);
    }

    public void setTextWeightRange(e74 e74Var) {
        boolean z = e74Var instanceof vd1;
        o78 o78Var = this.M0;
        if (z) {
            o78Var.b(0.3f, 1.1f);
        } else {
            o78Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.G0 = h7Var;
        h7Var.setClipToPadding(false);
        this.G0.setOrientation(0);
        this.D0.addView(this.G0, o6f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.R0 = textView;
        textView.setText(wi6.M0(2131746870, null).toUpperCase());
        TextView textView2 = this.R0;
        int i = p0c.c6;
        y46 y46Var = this.s1;
        r1c.R(textView2, p0c.d0(p0c.u0(i, y46Var), 7, -1), null, r1c.M(i), y46Var);
        this.R0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.R0.setTextColor(-1);
        this.R0.setTextSize(1, 14.0f);
        this.R0.setGravity(1);
        this.R0.setTypeface(bm.o());
        this.R0.setSingleLine();
        this.R0.setOnClickListener(new x46(this, (byte) 0));
        this.G0.addView(this.R0, o6f.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.S0 = textView3;
        textView3.setText(wi6.M0(2131746869, null).toUpperCase());
        r1c.R(this.S0, p0c.d0(p0c.u0(i, y46Var), 7, -1), null, r1c.M(i), y46Var);
        this.S0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.S0.setOnClickListener(new x46(this, (byte) 1));
        this.S0.setTextColor(-1);
        this.S0.setTextSize(1, 14.0f);
        this.S0.setGravity(1);
        this.S0.setTypeface(bm.o());
        this.S0.setAlpha(0.6f);
        this.S0.setSingleLine();
        this.G0.addView(this.S0, o6f.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.T0 = textView4;
        textView4.setText(wi6.M0(2131746868, null).toUpperCase());
        r1c.R(this.T0, p0c.d0(p0c.u0(i, y46Var), 7, -1), null, r1c.M(i), y46Var);
        this.T0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.T0.setTextColor(-1);
        this.T0.setTextSize(1, 14.0f);
        this.T0.setGravity(1);
        this.T0.setTypeface(bm.o());
        this.T0.setAlpha(0.6f);
        this.T0.setSingleLine();
        this.T0.setOnClickListener(new x46(this, (byte) 4));
        this.G0.addView(this.T0, o6f.p(0, -2, 1.0f, 16));
    }

    @Override
    public final void A(e74 e74Var) {
        int[] b0 = b0(e74Var);
        v0(new i56(this, e74Var, (byte) 2), this, 51, b0[0], b0[1] - bm.M(32.0f));
    }

    public final void A0() {
        int i = 0;
        while (true) {
            s56 s56Var = this.A0;
            if (i < s56Var.getChildCount()) {
                View childAt = s56Var.getChildAt(i);
                if (childAt != this.t0) {
                    if (childAt instanceof e74) {
                        e74 e74Var = (e74) childAt;
                        if (!e74Var.n0 && e74Var.l0 <= 0.0f) {
                        }
                    }
                    i++;
                }
                ((e74) childAt).m();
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
    public final void L(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > bm.M(50.0f) && this.N1 && !bm.E && !bm.S1()) {
            if (z) {
                this.R1 = i;
                pk7.d1().edit().putInt("kbd_height_land3", this.R1).commit();
            } else {
                this.Q1 = i;
                pk7.d1().edit().putInt("kbd_height", this.Q1).commit();
            }
        }
        if (this.M1) {
            if (z) {
                i2 = this.R1;
            } else {
                i2 = this.Q1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = bm.q.x;
            if (i3 != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.L1.setLayoutParams(layoutParams);
                this.P1 = layoutParams.height;
                requestLayout();
                r46 r46Var = ((sm8) this).V1.L1;
                if (r46Var != null) {
                    r46Var.a();
                }
                getHeight();
            }
        }
        if (this.S1 == i && this.T1 == z) {
            getHeight();
            return;
        }
        this.S1 = i;
        this.T1 = z;
        boolean z4 = this.N1;
        e74 e74Var = this.t0;
        if (e74Var instanceof hyb) {
            if (((hyb) e74Var).getEditText().isFocused() && i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.N1 = z2;
        } else {
            this.N1 = false;
            z2 = false;
        }
        if (z2 && this.M1) {
            u0(0);
        }
        if (this.P1 != 0 && !(z3 = this.N1) && z3 != z4 && !this.M1) {
            this.P1 = 0;
            requestLayout();
            r46 r46Var2 = ((sm8) this).V1.L1;
            if (r46Var2 != null) {
                r46Var2.a();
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new i56(this, (e74) view, (byte) 1)).start();
    }

    public final PointF V() {
        ov6 ov6Var;
        jya paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.i0 != null) {
            double radians = (float) Math.toRadians(-(ov6Var.k + ov6Var.d));
            float cos = (float) ((Math.cos(radians) * ov6Var.a) - (Math.sin(radians) * ov6Var.b));
            float d = (float) vu8.d(radians, ov6Var.b, Math.sin(radians) * ov6Var.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    public final vd1 W() {
        ((sm8) this).V1.h0.isFocusable();
        jya paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        vd1 vd1Var = new vd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new vsb(1.0f, this.m1.c, -1));
        float f = paintingSize.a / 9.0f;
        b56 b56Var = new b56(this, (byte) 2);
        vd1Var.y0 = (int) (0.5f * f);
        vd1Var.z0 = (int) (f * 2.0f);
        vd1Var.A0 = b56Var;
        vd1Var.B0 = true;
        vd1Var.setStickyX(2);
        vd1Var.setDelegate(this);
        vd1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        vd1Var.setTypeface(hh8.e(this.r1).j);
        vd1Var.setType(3);
        qd1 qd1Var = this.B1;
        if (qd1Var != null) {
            qd1Var.b(vd1Var);
        } else {
            final zd3 zd3Var = this.D1;
            Objects.requireNonNull(zd3Var);
            vd1Var.setPositionProvider(new c45(zd3Var, (byte) 19));
            vd1Var.setOnEditing(new cqc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            zd3Var.o(((Boolean) obj).booleanValue());
                            return;
                        default:
                            zd3Var.r0(((Long) obj).longValue());
                            return;
                    }
                }
            });
            vd1Var.setOnSeek(new cqc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            zd3Var.o(((Boolean) obj).booleanValue());
                            return;
                        default:
                            zd3Var.r0(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.A0.addView(vd1Var, o6f.c(-2.0f, -2));
        r0(vd1Var, 1);
        ov6 ov6Var = this.i0;
        if (ov6Var != null) {
            vd1Var.j(1.0f / ov6Var.c);
            vd1Var.f(-(ov6Var.k + ov6Var.d));
        }
        return vd1Var;
    }

    public final dk8 X(String str, boolean z) {
        float f;
        jya jyaVar;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            zf4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        s56 s56Var = this.A0;
        if (i > 0) {
            float floor = (float) Math.floor(s56Var.getMeasuredWidth() * 0.5d);
            jyaVar = new jya(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(s56Var.getMeasuredHeight() * 0.5d);
            jyaVar = new jya(f * floor2, floor2);
        }
        jya jyaVar2 = jyaVar;
        Pair P0 = bm.P0(str);
        if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
            float f2 = jyaVar2.a;
            jyaVar2.a = jyaVar2.b;
            jyaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) P0.first).intValue();
        ((Integer) P0.second).getClass();
        dk8 dk8Var = new dk8(context, V, jyaVar2, str, intValue);
        dk8Var.setDelegate(this);
        s56Var.addView(dk8Var);
        if (z) {
            m0(dk8Var);
            o0(dk8Var, true);
        }
        return dk8Var;
    }

    public final defpackage.o56 Y(java.lang.Object r24, org.telegram.tgnet.TLRPC.Document r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y56.Y(java.lang.Object, org.telegram.tgnet.TLRPC$Document, boolean):o56");
    }

    public final hyb Z(boolean z) {
        ((sm8) this).V1.h0.isFocusable();
        jya paintingSize = getPaintingSize();
        PointF y0 = y0(null);
        hyb hybVar = new hyb(getContext(), y0, (int) (paintingSize.a / 9.0f), "", this.m1, this.v0);
        float f = paintingSize.a / 9.0f;
        b56 b56Var = new b56(this, (byte) 3);
        hybVar.y0 = (int) (0.5f * f);
        hybVar.z0 = (int) (f * 2.0f);
        hybVar.A0 = b56Var;
        float f2 = y0.x;
        s56 s56Var = this.A0;
        if (f2 == s56Var.getMeasuredWidth() / 2.0f) {
            hybVar.setStickyX(2);
        }
        if (y0.y == s56Var.getMeasuredHeight() / 2.0f) {
            hybVar.setStickyY(2);
        }
        hybVar.setDelegate(this);
        hybVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.r1;
        hybVar.setTypeface(hh8.e(i).j);
        hybVar.setType(hh8.e(i).h);
        s56Var.addView(hybVar, o6f.c(-2.0f, -2));
        ov6 ov6Var = this.i0;
        if (ov6Var != null) {
            hybVar.j(1.0f / ov6Var.c);
            hybVar.f(-(ov6Var.k + ov6Var.d));
        }
        if (z) {
            m0(hybVar);
            hybVar.q();
            o0(hybVar, false);
            hybVar.getFocusedView().requestFocus();
            bm.I3(hybVar.getFocusedView());
            this.u0 = true;
            int i2 = hh8.e(i).g;
            r58 r58Var = this.V0;
            r58Var.d(i2, true);
            r58Var.setOutlineType(hh8.e(i).h);
        }
        return hybVar;
    }

    @Override
    public final void a() {
        t0(true);
    }

    public final void a0() {
        e74 e74Var = this.t0;
        if ((e74Var instanceof hyb) && !this.u0) {
            hyb hybVar = (hyb) e74Var;
            if (hybVar instanceof vd1) {
                vd1 vd1Var = (vd1) hybVar;
                vd1Var.z();
                if (vd1Var.E0 == null) {
                    return;
                }
            }
            this.u0 = true;
            hybVar.q();
            View focusedView = hybVar.getFocusedView();
            focusedView.requestFocus();
            bm.I3(focusedView);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.A8));
        hashSet.add(Integer.valueOf(p0c.b5));
        hashSet.add(Integer.valueOf(p0c.d5));
        hashSet.add(Integer.valueOf(p0c.l5));
        hashSet.add(Integer.valueOf(p0c.tf));
        hashSet.add(Integer.valueOf(p0c.wf));
        hashSet.add(Integer.valueOf(p0c.zf));
        hashSet.add(Integer.valueOf(p0c.Df));
        hashSet.add(Integer.valueOf(p0c.yf));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.vi));
        hashSet.add(Integer.valueOf(p0c.oi));
        hashSet.add(Integer.valueOf(p0c.ni));
        hashSet.add(Integer.valueOf(p0c.pi));
        hashSet.add(Integer.valueOf(p0c.qi));
        hashSet.add(Integer.valueOf(p0c.vf));
        hashSet.add(Integer.valueOf(p0c.uf));
        hashSet.add(Integer.valueOf(p0c.U6));
        hashSet.add(Integer.valueOf(p0c.g7));
        hashSet.add(Integer.valueOf(p0c.f7));
        hashSet.add(Integer.valueOf(p0c.h7));
        hashSet.add(Integer.valueOf(p0c.X5));
        hashSet.add(Integer.valueOf(p0c.X6));
    }

    @Override
    public final void b() {
        setTextType((this.v0 + 1) % 4);
    }

    public final int[] b0(e74 e74Var) {
        float[] fArr = this.J1;
        fArr[0] = e74Var.getWidth() / 2.0f;
        fArr[1] = e74Var.getHeight() / 2.0f;
        e74Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + e74Var.getLeft();
        fArr[1] = fArr[1] + e74Var.getTop();
        ViewParent parent = e74Var.getParent();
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
        int[] iArr = this.K1;
        iArr[0] = round;
        int round2 = Math.round(fArr[1]);
        iArr[1] = round2;
        Point point = bm.q;
        double d = iArr[0] - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.A0.getRotation());
        double d2 = round2 - (point.y / 2.0f);
        iArr[0] = (point.x / 2) + ((int) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        iArr[1] = (point.y / 2) + ((int) vu8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override
    public final void c(int i) {
        e74 e74Var = this.t0;
        if (e74Var instanceof hyb) {
            r0((hyb) e74Var, i);
            hh8 e = hh8.e(this.r1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final int c0(boolean z) {
        return this.P1;
    }

    public final void d0(boolean z) {
        if (this.M1) {
            u0(0);
        }
        if (z) {
            n54 n54Var = this.L1;
            if (n54Var != null && n54Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.L1.getMeasuredHeight());
                ofFloat.addUpdateListener(new c56(this, (byte) 0));
                this.O1 = true;
                ofFloat.addListener(new p56(this, (byte) 1));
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
        s56 s56Var;
        hyb hybVar;
        String str;
        if (i == xw7.K5 && (s56Var = this.A0) != null) {
            for (int i3 = 0; i3 < s56Var.getChildCount(); i3++) {
                View childAt = s56Var.getChildAt(i3);
                if ((childAt instanceof hyb) && (str = (hybVar = (hyb) childAt).C0) != null) {
                    hybVar.setTypeface(str);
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
        ov6 ov6Var;
        b6 b6Var;
        int i = 0;
        s56 s56Var = this.A0;
        if (view == s56Var) {
            float e = this.F1.e(this.y1);
            if (e > 0.0f) {
                int p1 = p0c.p1(e, 1090519039);
                Paint paint = this.G1;
                paint.setShadowLayer(bm.M(24.0f * e), 0.0f, 0.0f, p1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas.translate(s56Var.getX(), s56Var.getY());
                canvas.scale(s56Var.getScaleX(), s56Var.getScaleY(), s56Var.getWidth() / 2.0f, s56Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, s56Var.getWidth(), s56Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, s56Var.getWidth(), s56Var.getHeight(), this.H1);
                canvas.restore();
            }
        }
        if ((view == this.x0 || view == this.y0 || ((view == s56Var && s56Var.getClipChildren()) || (view == (b6Var = this.z0) && b6Var.getClipChildren()))) && (ov6Var = this.i0) != null) {
            canvas.save();
            if (!this.w0) {
                i = bm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = ov6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * ov6Var.e)) / ov6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * ov6Var.f)) / ov6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.m0;
            float additionalBottom = (((getAdditionalBottom() + (((getMeasuredHeight() - this.P1) - currentActionBarHeight) - bm.M(48.0f))) - scaleY) / 2.0f) + bm.M(8.0f) + i + this.n0;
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
        n54 n54Var;
        r46 r46Var;
        if (this.P1 > 0 && (r46Var = ((sm8) this).V1.L1) != null) {
            r46Var.a();
        }
        if (!this.M1 && (n54Var = this.L1) != null && n54Var.getVisibility() != 8) {
            this.L1.setVisibility(8);
        }
        this.P1 = 0;
    }

    public final void f0() {
        boolean z;
        boolean z2;
        Bitmap bitmap = this.f0;
        t43 t43Var = null;
        try {
            try {
                eb4 eb4Var = new eb4(getContext());
                eb4Var.g(1);
                eb4Var.f(1);
                eb4Var.b = false;
                fb4 a = eb4Var.a();
                if (!a.c.k()) {
                    if (l21.a) {
                        zf4.d("face detection is not operational");
                    }
                } else {
                    ue3 ue3Var = new ue3((byte) 5);
                    ae0 ae0Var = (ae0) ue3Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    ue3Var.d = bitmap;
                    ae0Var.a = width;
                    ae0Var.b = height;
                    ae0Var.c = getFrameRotation();
                    if (((ByteBuffer) ue3Var.c) == null && ((Bitmap) ue3Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(ue3Var);
                        ArrayList arrayList = new ArrayList();
                        jya paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            db4 db4Var = (db4) h.get(h.keyAt(i));
                            int i2 = this.P0;
                            if (i2 % 360 != 90 && i2 % 360 != 270) {
                                z = false;
                            } else {
                                z = true;
                            }
                            xi8 xi8Var = new xi8(db4Var, bitmap, paintingSize, z);
                            if (xi8Var.d != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList.add(xi8Var);
                            }
                        }
                        this.O0 = arrayList;
                    } catch (Throwable th) {
                        zf4.g(th, true);
                    }
                }
                a.d();
            } catch (Exception e) {
                zf4.g(e, true);
                if (0 != 0) {
                    t43Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                t43Var.d();
            }
            throw th2;
        }
    }

    public final void g0(Integer num) {
        int intValue = num.intValue();
        hh8 hh8Var = this.x1;
        hh8Var.h(intValue, true);
        hh8Var.g();
        setNewColor(num.intValue());
        int d = hh8Var.d();
        k56 k56Var = this.i1;
        k56Var.setSelectedColorIndex(d);
        k56Var.getAdapter().f();
    }

    public int getAdditionalBottom() {
        return bm.M(24.0f);
    }

    public int getAdditionalTop() {
        return bm.M(48.0f);
    }

    public View getCancelView() {
        return this.b0;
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
        ov6 ov6Var = this.i0;
        if (ov6Var != null) {
            return ov6Var.d + ov6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.c0;
    }

    public long getLcm() {
        return this.Q0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        bn[] bnVarArr;
        s56 s56Var = this.A0;
        int childCount = s56Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = s56Var.getChildAt(i);
            if (childAt instanceof rfb) {
                TLRPC.Document sticker = ((rfb) childAt).getSticker();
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
            } else if (childAt instanceof hyb) {
                CharSequence text = ((hyb) childAt).getText();
                if ((text instanceof Spanned) && (bnVarArr = (bn[]) ((Spanned) text).getSpans(0, text.length(), bn.class)) != null) {
                    for (bn bnVar : bnVarArr) {
                        if (bnVar != null) {
                            TLRPC.Document document = bnVar.document;
                            if (document == null) {
                                document = qm.e(this.r1, bnVar.getDocumentId());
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
        return this.d0;
    }

    public int getPKeyboardHeight() {
        return 0;
    }

    public ml9 getRenderView() {
        return this.x0;
    }

    public float getSelectedEntityBottom() {
        e74 e74Var = this.t0;
        s56 s56Var = this.A0;
        if (e74Var == null) {
            return getY() + s56Var.getMeasuredHeight();
        }
        int[] iArr = new int[2];
        e74Var.getLocationInWindow(iArr);
        return (s56Var.getScaleY() * this.t0.getHeight()) + iArr[1];
    }

    public wzb getThanosEffect() {
        if (!wzb.c()) {
            return null;
        }
        if (this.B0 == null) {
            wzb wzbVar = new wzb(getContext(), new b56(this, (byte) 0));
            this.B0 = wzbVar;
            addView(wzbVar);
        }
        return this.B0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.t0 != null) {
            o0(null, true);
        }
        float x = motionEvent.getX();
        r56 r56Var = this.x0;
        float translationX = ((x - r56Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / r56Var.getScaleX();
        float y = ((((motionEvent.getY() - r56Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + bm.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / r56Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-r56Var.getRotation());
        double d2 = y;
        float measuredWidth = (r56Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (r56Var.getMeasuredHeight() / 2.0f) + ((float) vu8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        r56Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0(Integer num) {
        setNewColor(num.intValue());
        t0(false);
    }

    @Override
    public final boolean i(e74 e74Var) {
        return o0(e74Var, true);
    }

    public final void i0() {
        rfb rfbVar;
        e74 e74Var = this.t0;
        if (e74Var != null) {
            PointF y0 = y0(e74Var);
            e74 e74Var2 = this.t0;
            boolean z = e74Var2 instanceof rfb;
            s56 s56Var = this.A0;
            if (z) {
                rfb rfbVar2 = new rfb(getContext(), (rfb) this.t0, y0);
                rfbVar2.setDelegate(this);
                s56Var.addView(rfbVar2);
                rfbVar = rfbVar2;
            } else if (e74Var2 instanceof hyb) {
                hyb hybVar = new hyb(getContext(), (hyb) this.t0, y0);
                hybVar.setDelegate(this);
                hybVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                s56Var.addView(hybVar, o6f.c(-2.0f, -2));
                rfbVar = hybVar;
            } else {
                rfbVar = null;
            }
            m0(rfbVar);
            o0(rfbVar, true);
        }
        o8 o8Var = this.t1;
        if (o8Var != null && o8Var.isShowing()) {
            this.t1.d(true);
        }
    }

    public final void j0(boolean z) {
        int i;
        int i2;
        if (this.H0 == 0) {
            int i3 = 0;
            if (z) {
                i = 2;
            } else {
                i = 0;
            }
            this.M0.setLayerType(i, null);
            if (z) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.D0.setLayerType(i2, null);
            if (z) {
                i3 = 2;
            }
            this.C0.setLayerType(i3, null);
        }
    }

    public final boolean k0() {
        if (this.n1) {
            t0(false);
            return true;
        } else if (this.M1) {
            d0(true);
            return true;
        } else if (!this.u0) {
            return false;
        } else {
            o0(null, true);
            return true;
        }
    }

    public abstract void l0(boolean z);

    public final void m0(e74 e74Var) {
        if (e74Var == null) {
            return;
        }
        this.g0.b(e74Var.getUUID(), new i56(this, e74Var, (byte) 0));
    }

    public final void n0(e74 e74Var) {
        e74 e74Var2 = this.t0;
        if (e74Var == e74Var2 && e74Var2 != null) {
            e74Var2.l(e74Var2.o0, false);
            this.t0 = null;
            if (e74Var instanceof hyb) {
                ValueAnimator valueAnimator = this.K0;
                if (valueAnimator != null && this.I0 != 0) {
                    valueAnimator.cancel();
                }
                z0(0);
            }
        }
        this.A0.removeView(e74Var);
        if (e74Var != null) {
            UUID uuid = e74Var.getUUID();
            ylc ylcVar = this.g0;
            ylcVar.b.remove(uuid);
            ylcVar.c.remove(uuid);
            bm.g3(new eyb(ylcVar, (byte) 23));
        }
        o78 o78Var = this.M0;
        en4 en4Var = this.N0;
        o78Var.setValueOverride(en4Var);
        o78Var.setShowPreview(true);
        float f = en4Var.get();
        vsb vsbVar = this.m1;
        vsbVar.c = f;
        p0(vsbVar, null);
    }

    @Override
    public final boolean o() {
        return true;
    }

    public final boolean o0(e74 e74Var, boolean z) {
        y56 y56Var;
        boolean z2;
        int i;
        int i2;
        boolean z3 = e74Var instanceof hyb;
        if (z3 && ((i2 = this.I0) != -1 ? i2 != 2 : this.H0 != 2)) {
            ValueAnimator valueAnimator = this.K0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.n1) {
                t0(false);
            }
            z0(2);
        }
        if (z3 && z) {
            hyb hybVar = (hyb) e74Var;
            int gravity = hybVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            r58 r58Var = this.V0;
            r58Var.setAlignment(i);
            r58Var.setTypeface(hybVar.getTypeface().a);
            r58Var.e(hybVar.getType(), true);
            this.E0.invalidate();
        }
        e74 e74Var2 = this.t0;
        if (e74Var2 != null) {
            if (e74Var2 == e74Var) {
                boolean z4 = this.u0;
                if (!z4 && (e74Var2 instanceof vd1) && !e74Var.f0) {
                    a0();
                    return true;
                } else if (!z4) {
                    int[] b0 = b0(e74Var2);
                    v0(new i56(this, e74Var2, (byte) 2), this, 51, b0[0], b0[1] - bm.M(32.0f));
                    return true;
                } else {
                    if (e74Var2 instanceof hyb) {
                        bm.I3(((hyb) e74Var2).getFocusedView());
                        d0(false);
                    }
                    return true;
                }
            }
            y56Var = this;
            e74Var2.l(e74Var2.o0, false);
            e74 e74Var3 = y56Var.t0;
            if (e74Var3 instanceof hyb) {
                ((hyb) e74Var3).r();
                if (!z3) {
                    y56Var.u0 = false;
                    bm.x1(((hyb) y56Var.t0).getFocusedView());
                    y56Var.d0(false);
                }
            }
            z2 = true;
        } else {
            y56Var = this;
            z2 = false;
        }
        e74 e74Var4 = y56Var.t0;
        y56Var.t0 = e74Var;
        if ((e74Var4 instanceof hyb) && TextUtils.isEmpty(((hyb) e74Var4).getText()) && !(e74Var4 instanceof vd1)) {
            y56Var.n0(e74Var4);
        }
        e74 e74Var5 = y56Var.t0;
        en4 en4Var = y56Var.N0;
        vsb vsbVar = y56Var.m1;
        o78 o78Var = y56Var.M0;
        if (e74Var5 != null) {
            b6 b6Var = y56Var.z0;
            e74Var5.o0 = b6Var;
            e74Var5.l(b6Var, true);
            y56Var.A0.bringChildToFront(y56Var.t0);
            e74 e74Var6 = y56Var.t0;
            if (e74Var6 instanceof hyb) {
                hyb hybVar2 = (hyb) e74Var6;
                hybVar2.B0 = false;
                hybVar2.getSwatch().c = vsbVar.c;
                y56Var.p0(hybVar2.getSwatch(), null);
                y56Var.setTextWeightRange(hybVar2);
                o78Var.setValueOverride(new l56(hybVar2, (int) (y56Var.s0.a / 9.0f), (byte) 0));
                o78Var.setShowPreview(false);
                return true;
            }
            o78Var.setValueOverride(en4Var);
            o78Var.setShowPreview(true);
            vsbVar.c = en4Var.get();
            y56Var.p0(vsbVar, null);
            return true;
        }
        ValueAnimator valueAnimator2 = y56Var.K0;
        if (valueAnimator2 != null && y56Var.I0 != 0) {
            valueAnimator2.cancel();
        }
        if (y56Var.n1) {
            y56Var.t0(false);
        }
        y56Var.z0(0);
        o78Var.setValueOverride(en4Var);
        o78Var.setShowPreview(true);
        vsbVar.c = en4Var.get();
        y56Var.p0(vsbVar, null);
        return z2;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.e().b(this, xw7.K5);
    }

    @Override
    public final void onDetachedFromWindow() {
        qd1 qd1Var = this.B1;
        if (qd1Var != null) {
            qd1Var.f(null);
            rd1 rd1Var = qd1Var.c;
            if (rd1Var != null) {
                rd1Var.e();
                qd1Var.c = null;
            }
            qd1Var.a.o(false);
        }
        super.onDetachedFromWindow();
        xw7.e().n(this, xw7.K5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int J;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        if (this.L1 != null) {
            if (bm.S1()) {
                J = i6 - this.L1.getMeasuredHeight();
            } else {
                J = (J() + i6) - this.L1.getMeasuredHeight();
            }
            n54 n54Var = this.L1;
            n54Var.layout(0, J, n54Var.getMeasuredWidth(), this.L1.getMeasuredHeight() + J);
        }
        if (!this.w0) {
            i7 = bm.m;
        }
        r56 r56Var = this.x0;
        int ceil = (int) Math.ceil((i5 - r56Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + nu9.w(8.0f, (((i6 - (a.getCurrentActionBarHeight() + i7)) - bm.M(48.0f)) - r56Var.getMeasuredHeight()) / 2, i7);
        r56Var.layout(ceil, additionalTop, r56Var.getMeasuredWidth() + ceil, r56Var.getMeasuredHeight() + additionalTop);
        wb wbVar = this.y0;
        wbVar.layout(ceil, additionalTop, wbVar.getMeasuredWidth() + ceil, wbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = r56Var.getMeasuredWidth();
        s56 s56Var = this.A0;
        int measuredWidth2 = ((measuredWidth - s56Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight = ((r56Var.getMeasuredHeight() - s56Var.getMeasuredHeight()) / 2) + additionalTop;
        s56Var.layout(measuredWidth2, measuredHeight, s56Var.getMeasuredWidth() + measuredWidth2, s56Var.getMeasuredHeight() + measuredHeight);
        wzb wzbVar = this.B0;
        if (wzbVar != null) {
            wzbVar.layout(measuredWidth2, measuredHeight, s56Var.getMeasuredWidth() + measuredWidth2, s56Var.getMeasuredHeight() + measuredHeight);
        }
        b6 b6Var = this.z0;
        b6Var.layout(ceil, additionalTop, b6Var.getMeasuredWidth() + ceil, b6Var.getMeasuredHeight() + additionalTop);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        ld1 ld1Var;
        this.q0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int currentActionBarHeight2 = (((bm.q.y - a.getCurrentActionBarHeight()) - getAdditionalTop()) - getAdditionalBottom()) - bm.M(48.0f);
        Bitmap bitmap = this.e0;
        if (bitmap != null) {
            f = bitmap.getWidth();
            currentActionBarHeight = bitmap.getHeight();
        } else {
            currentActionBarHeight = (size2 - a.getCurrentActionBarHeight()) - bm.M(48.0f);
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
        this.x0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        this.y0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        float f4 = f2 / this.s0.a;
        this.r0 = f4;
        s56 s56Var = this.A0;
        s56Var.setScaleX(f4);
        s56Var.setScaleY(this.r0);
        s56Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.s0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.s0.b, 1073741824));
        wzb wzbVar = this.B0;
        if (wzbVar != null) {
            wzbVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.s0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.s0.b, 1073741824));
            this.B0.setScaleX(this.r0);
            this.B0.setScaleY(this.r0);
        }
        A0();
        this.z0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        measureChild(this.D0, i, i2);
        measureChild(this.M0, i, i2);
        qd1 qd1Var = this.B1;
        if (qd1Var != null && (ld1Var = qd1Var.e) != null) {
            ld1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.F0, i, i2);
        measureChild(this.E0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.P1), 1073741824));
        t56 t56Var = this.C0;
        t56Var.setPadding(t56Var.getPaddingLeft(), bm.M(12.0f) + bm.m, t56Var.getPaddingRight(), t56Var.getPaddingBottom());
        measureChild(t56Var, i, i2);
        this.q0 = false;
        if (bm.M(20.0f) >= 0 && !this.M1 && !this.O1) {
            this.q0 = true;
            e0();
            this.q0 = false;
        }
        if (bm.M(20.0f) < 0) {
            e0();
        }
        n54 n54Var = this.L1;
        if (n54Var != null) {
            measureChild(n54Var, i, i2);
        }
    }

    @Override
    public final boolean p() {
        return !this.u0;
    }

    public final void p0(vsb vsbVar, Integer num) {
        vsb vsbVar2 = this.m1;
        if (vsbVar2 != vsbVar) {
            vsbVar2.a = vsbVar.a;
            vsbVar2.b = vsbVar.b;
            vsbVar2.c = vsbVar.c;
            int i = this.r1;
            hh8.e(i).h(vsbVar.a, true);
            hh8.e(i).j(vsbVar.c);
        }
        int i2 = vsbVar.a;
        r56 r56Var = this.x0;
        r56Var.setColor(i2);
        r56Var.setBrushSize(vsbVar.c);
        int i3 = vsbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new d64(this, num, i3, (byte) 2));
            duration.start();
        } else {
            u56 u56Var = this.D0;
            if (u56Var != null) {
                u56Var.invalidate();
            }
        }
        e74 e74Var = this.t0;
        if ((e74Var instanceof hyb) && !this.A1) {
            ((hyb) e74Var).setSwatch(new vsb(vsbVar.b, vsbVar.c, vsbVar.a));
        }
    }

    public final void q0(float f) {
        this.d0 = f;
        this.C0.setTranslationY(-f);
        this.D0.setTranslationY(f);
    }

    @Override
    public final void requestLayout() {
        if (this.q0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(b21 b21Var) {
        boolean z = b21Var instanceof v11;
        o78 o78Var = this.M0;
        if (!z && !(b21Var instanceof x11)) {
            o78Var.b(0.05f, 1.0f);
        } else {
            o78Var.b(0.4f, 1.75f);
        }
        o78Var.setDrawCenter(!(b21Var instanceof a21));
        r56 r56Var = this.x0;
        if (r56Var.getCurrentBrush() instanceof a21) {
            this.L0 = true;
        }
        r56Var.setBrush(b21Var);
        vsb vsbVar = this.m1;
        int i = vsbVar.a;
        vsbVar.a = hh8.e(this.r1).c();
        vsbVar.c = this.N0.get();
        p0(vsbVar, Integer.valueOf(i));
        this.y0.invalidate();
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
        this.j0 = f;
        this.o0 = f4;
        this.p0 = f5;
        this.k0 = f2;
        this.l0 = f3;
        this.m0 = f2;
        float f13 = f3 + 0.0f;
        this.n0 = f13;
        for (int i = 0; i < 4; i++) {
            if (i == 0) {
                view = this.A0;
            } else if (i == 1) {
                view = this.z0;
            } else if (i == 2) {
                view = this.x0;
            } else {
                view = this.y0;
            }
            ov6 ov6Var = this.i0;
            if (ov6Var != null) {
                float f14 = ov6Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    int i2 = ov6Var.k;
                    if (i2 == 90 || i2 == 270) {
                        measuredHeight = measuredWidth;
                        measuredWidth = measuredHeight;
                    }
                    float max = Math.max(f4 / ((int) (ov6Var.e * f11)), f5 / ((int) (ov6Var.f * f12)));
                    f7 = f14 * max;
                    float C = m0c.C(ov6Var.a, measuredWidth, f, max);
                    float f15 = ov6Var.c;
                    f8 = (C * f15) + f2;
                    f6 = 1.0f;
                    f9 = (ov6Var.b * measuredHeight * f * max * f15) + f13;
                    f10 = ov6Var.d + i2;
                } else {
                    return;
                }
            } else {
                f6 = 1.0f;
                if (i == 0) {
                    f7 = this.r0 * 1.0f;
                } else {
                    f7 = 1.0f;
                }
                f8 = f2;
                f9 = f13;
                f10 = 0.0f;
            }
            float f16 = ((-this.P1) / 2.0f) + f9;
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

    public void setBlurredBackgroundDrawableForTools(qm0 qm0Var) {
        qm0Var.r(bm.M(4.0f));
        this.I1 = qm0Var;
    }

    public void setDrawShadow(boolean z) {
        this.y1 = z;
        invalidate();
        setClipChildren(!z);
    }

    public void setOffsetTranslationX(float f) {
        if (this.H0 == 0) {
            this.M0.setTranslationX(f);
        }
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.w1 = runnable;
    }

    @Override
    public final void t() {
        r46 r46Var;
        if (!this.N1 && !this.M1) {
            Z(true);
            return;
        }
        boolean z = this.M1;
        if (z && (r46Var = ((sm8) this).V1.L1) != null) {
            r46Var.e = true;
        }
        u0(!z ? 1 : 0);
        if (z) {
            e74 e74Var = this.t0;
            if (e74Var instanceof hyb) {
                bm.I3(((hyb) e74Var).getEditText());
            }
        }
    }

    public final void t0(final boolean z) {
        float f;
        boolean z2;
        if (this.n1 != z) {
            this.n1 = z;
            l1b l1bVar = this.o1;
            if (l1bVar != null) {
                l1bVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            l1b l1bVar2 = new l1b(new to4(f));
            this.o1 = l1bVar2;
            m1b m1bVar = new m1b();
            if (!z) {
                f2 = 0.0f;
            }
            m1bVar.i = f2;
            m1bVar.b(1250.0f);
            m1bVar.a(1.0f);
            l1bVar2.m = m1bVar;
            if (!this.N1 && !this.M1) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.D0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.o1.b(new sv3() {
                @Override
                public final void a(l1b l1bVar3, float f3, float f4) {
                    int i;
                    y56 y56Var = y56.this;
                    u56 u56Var = y56Var.D0;
                    float f5 = f3 / 1000.0f;
                    y56Var.p1 = f5;
                    float f6 = ((1.0f - f5) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f6);
                    viewGroup.setScaleY(f6);
                    viewGroup.setTranslationY((Math.min(y56Var.p1, 0.25f) * bm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(y56Var.p1, 0.25f) / 0.25f));
                    k56 k56Var = y56Var.i1;
                    float f7 = y56Var.p1;
                    boolean z3 = z;
                    k56Var.J1(z3, f7);
                    y56Var.c0.setProgress(y56Var.p1);
                    y56Var.b0.setProgress(y56Var.p1);
                    y56Var.G0.setTranslationY(bm.M(32.0f) * y56Var.p1);
                    if (zArr[0]) {
                        float f8 = y56Var.p1;
                        if (!z3) {
                            f8 = 1.0f - f8;
                        }
                        float M = bm.M(40.0f) * f8;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        u56Var.setTranslationY(translationY - (M * i));
                    }
                    u56Var.invalidate();
                    if (viewGroup == y56Var.V0) {
                        y56Var.E0.invalidate();
                    }
                }
            });
            this.o1.a(new f56(this, z, (byte) 1));
            this.o1.h();
            if (z) {
                k56 k56Var = this.i1;
                k56Var.setVisibility(0);
                k56Var.setSelectedColorIndex(hh8.e(this.r1).d());
            }
        }
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        Point point = bm.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.A0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) vu8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(int i) {
        boolean z;
        r58 r58Var = this.V0;
        if (i == 1) {
            n54 n54Var = this.L1;
            if (n54Var != null && n54Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            n54 n54Var2 = this.L1;
            if (n54Var2 != null && n54Var2.d1 != znc.t0) {
                removeView(n54Var2);
                n54Var2 = null;
                this.L1 = null;
            }
            if (n54Var2 == null) {
                n54 n54Var3 = new n54(null, true, false, false, getContext(), false, null, null, true, this.s1, false, false);
                this.L1 = n54Var3;
                n54Var3.V0 = true;
                n54Var3.setVisibility(8);
                if (bm.S1()) {
                    this.L1.setForseMultiwindowLayout(true);
                }
                this.L1.setDelegate(new q56(this));
                addView(this.L1);
            }
            this.L1.setVisibility(0);
            this.M1 = true;
            n54 n54Var4 = this.L1;
            if (this.Q1 <= 0) {
                if (bm.S1()) {
                    this.Q1 = bm.M(150.0f);
                } else {
                    this.Q1 = pk7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i2 = this.R1;
            if (i2 <= 0) {
                if (bm.S1()) {
                    i2 = bm.M(150.0f);
                    this.R1 = i2;
                } else {
                    i2 = pk7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                    this.R1 = i2;
                }
            }
            Point point = bm.q;
            if (point.x <= point.y) {
                i2 = this.Q1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) n54Var4.getLayoutParams();
            layoutParams.height = i2;
            n54Var4.setLayoutParams(layoutParams);
            if (!bm.E && !bm.S1()) {
                e74 e74Var = this.t0;
                if (e74Var instanceof hyb) {
                    bm.x1(((hyb) e74Var).getEditText());
                }
            }
            this.P1 = i2;
            requestLayout();
            r46 r46Var = ((sm8) this).V1.L1;
            if (r46Var != null) {
                r46Var.a();
            }
            i02 emojiButton = r58Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(g02.d, true);
            }
            getHeight();
            if (!z && !this.N1) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.P1, 0.0f);
                ofFloat.addUpdateListener(new c56(this, (byte) 1));
                ofFloat.addListener(new p56(this, (byte) 0));
                ofFloat.start();
                return;
            }
            return;
        }
        i02 emojiButton2 = r58Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(g02.e, true);
        }
        n54 n54Var5 = this.L1;
        if (n54Var5 != null) {
            this.M1 = false;
            if (bm.D || bm.E) {
                n54Var5.setVisibility(8);
            }
        }
        if (i == 0) {
            this.P1 = 0;
        }
        r46 r46Var2 = ((sm8) this).V1.L1;
        if (r46Var2 != null) {
            r46Var2.a();
        }
        requestLayout();
        getHeight();
    }

    @Override
    public final void updateColors() {
        this.q1.setColor(-15132391);
    }

    @Override
    public final int[] v(e74 e74Var) {
        return b0(e74Var);
    }

    public final void v0(Runnable runnable, y56 y56Var, int i, int i2, int i3) {
        o8 o8Var = this.t1;
        if (o8Var != null && o8Var.isShowing()) {
            this.t1.d(true);
            return;
        }
        if (this.u1 == null) {
            this.v1 = new Rect();
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), this.s1);
            this.u1 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(true);
            this.u1.setBackgroundColor(-14145495);
            this.u1.setOnTouchListener(new c7(this, (byte) 8));
            this.u1.setDispatchKeyEventListener(new e56(this));
            this.u1.setShownFromBottom(true);
        }
        this.u1.d();
        runnable.run();
        if (this.t1 == null) {
            o8 o8Var2 = new o8(this.u1, -2, -2);
            this.t1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(2131755191);
            this.t1.setOutsideTouchable(true);
            this.t1.setClippingEnabled(true);
            this.t1.setInputMethodMode(2);
            this.t1.setSoftInputMode(0);
            this.t1.getContentView().setFocusableInTouchMode(true);
            this.t1.setOnDismissListener(new z6(this, (byte) 5));
        }
        this.u1.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
        this.t1.setFocusable(true);
        this.t1.showAtLocation(y56Var, i, i2 - (this.u1.getMeasuredWidth() / 2), i3 - this.u1.getMeasuredHeight());
        o8.i(this.u1);
    }

    @Override
    public final hh8 w() {
        return hh8.e(this.r1);
    }

    public final void w0(boolean z) {
        float f;
        if (this.g1 != z) {
            this.g1 = z;
            l1b l1bVar = this.h1;
            if (l1bVar != null) {
                l1bVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            l1b l1bVar2 = new l1b(new to4(f));
            this.h1 = l1bVar2;
            m1b m1bVar = new m1b();
            if (!z) {
                f2 = 0.0f;
            }
            m1bVar.i = f2;
            m1bVar.b(1250.0f);
            m1bVar.a(1.0f);
            l1bVar2.m = m1bVar;
            if (z) {
                d68 d68Var = this.W0;
                d68Var.setAlpha(0.0f);
                d68Var.setVisibility(0);
            }
            this.h1.b(new p20(this, (byte) 5));
            this.h1.a(new f56(this, z, (byte) 0));
            this.h1.h();
        }
    }

    public final void x0() {
        qd1 qd1Var = this.B1;
        if (qd1Var != null) {
            qd1Var.b.e();
            rd1 rd1Var = qd1Var.c;
            if (rd1Var != null) {
                rd1Var.e();
                qd1Var.c = null;
            }
        }
        this.x0.h();
        this.A0.setVisibility(8);
        this.z0.setVisibility(8);
        this.h0.postRunnable(new fp3((byte) 19));
    }

    public final PointF y0(e74 e74Var) {
        float f = 200.0f;
        ov6 ov6Var = this.i0;
        if (ov6Var != null) {
            f = 200.0f / ov6Var.c;
        }
        if (e74Var != null) {
            PointF position = e74Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = 100.0f;
        if (ov6Var != null) {
            f2 = 100.0f / ov6Var.c;
        }
        PointF V = V();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                s56 s56Var = this.A0;
                if (i >= s56Var.getChildCount()) {
                    break;
                }
                View childAt = s56Var.getChildAt(i);
                if (childAt instanceof e74) {
                    PointF position2 = ((e74) childAt).getPosition();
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
        v0(new b56(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0(int i) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        boolean z;
        if (this.H0 != i && this.I0 != i) {
            ValueAnimator valueAnimator = this.K0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.H0;
            ViewGroup viewGroup3 = this.V0;
            ViewGroup viewGroup4 = this.U0;
            if (i2 == 0) {
                viewGroup = viewGroup4;
            } else if (i2 == 2) {
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            this.I0 = i;
            if (i == 0) {
                viewGroup2 = viewGroup4;
            } else if (i == 2) {
                viewGroup2 = viewGroup3;
            } else {
                viewGroup2 = null;
            }
            int i3 = this.r1;
            hh8 e = hh8.e(i3);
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
            int c = hh8.e(i3).c();
            vsb vsbVar = this.m1;
            vsbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.A1 = z2;
            p0(vsbVar, null);
            this.A1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.K0 = duration;
            duration.setInterpolator(a73.f);
            this.K0.addUpdateListener(new hl(this, viewGroup, viewGroup2, (byte) 2));
            this.K0.addListener(new gr1(this, viewGroup, viewGroup2, i, (byte) 3));
            this.K0.start();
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
