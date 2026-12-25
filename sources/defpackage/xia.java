package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public abstract class xia extends FrameLayout implements r28, w6c {
    public static String[] f2;
    public final SparseIntArray A0;
    public boolean A1;
    public final SparseIntArray B0;
    public boolean B1;
    public final SparseIntArray C0;
    public boolean C1;
    public final SparseIntArray D0;
    public boolean D1;
    public final ArrayList E0;
    public String E1;
    public final ArrayList F0;
    public ArrayList F1;
    public boolean G0;
    public ArrayList G1;
    public int H;
    public final ArrayList H0;
    public ArrayList H1;
    public int I;
    public final ArrayList I0;
    public ArrayList I1;
    public int J;
    public final ArrayList J0;
    public ValueAnimator J1;
    public bia K;
    public final ArrayList K0;
    public boolean K1;
    public via L;
    public final ArrayList L0;
    public boolean L1;
    public boolean M;
    public final ArrayList M0;
    public ValueAnimator M1;
    public HashSet N;
    public ArrayList N0;
    public aha N1;
    public final HashSet O;
    public final ArrayList O0;
    public hb7 O1;
    public final Paint P;
    public ArrayList P0;
    public boolean P1;
    public final Paint Q;
    public final ArrayList Q0;
    public boolean Q1;
    public Drawable R;
    public final boolean R0;
    public View R1;
    public gia S;
    public boolean S0;
    public int S1;
    public boolean T;
    public Integer T0;
    public int T1;
    public boolean U;
    public boolean U0;
    public long U1;
    public boolean V;
    public List V0;
    public pib V1;
    public final ArrayList W;
    public gia W0;
    public final aha W1;
    public boolean X0;
    public final aha X1;
    public float Y0;
    public nia Y1;
    public final ImageReceiver Z0;
    public ValueAnimator Z1;
    public int a;
    public boolean a0;
    public rn a1;
    public ValueAnimator a2;
    public int b;
    public xha b0;
    public mha b1;
    public final rp b2;
    public int c;
    public final int c0;
    public final Integer c1;
    public final Paint c2;
    public int d;
    public final int d0;
    public final z6c d1;
    public Integer d2;
    public int e;
    public final rha e0;
    public float e1;
    public int f;
    public final cb1 f0;
    public float f1;
    public final y54[] g0;
    public final e g1;
    public int h;
    public y54 h0;
    public final byte h1;
    public final pha i0;
    public final vha i1;
    public final oha j0;
    public int j1;
    public final s79 k0;
    public boolean k1;
    public final uha l0;
    public boolean l1;
    public final kha m0;
    public ValueAnimator m1;
    public int n;
    public final FrameLayout n0;
    public Drawable n1;
    public final xfa o0;
    public PorterDuffColorFilter o1;
    public final yg0 p0;
    public final boolean p1;
    public final View q0;
    public float q1;
    public int r;
    public final la2 r0;
    public int r1;
    public int s;
    public final View s0;
    public pn s1;
    public final wha t0;
    public Rect t1;
    public final hia u0;
    public View u1;
    public final lha v0;
    public float v1;
    public int w;
    public final c97 w0;
    public gia w1;
    public int x;
    public final View x0;
    public Rect x1;
    public int y;
    public int y0;
    public final OvershootInterpolator y1;
    public final ArrayList z0;
    public ValueAnimator z1;
    public static final List e2 = Arrays.asList("😖", "😫", "🫠", "😨", "❓");
    public static final boolean[] g2 = new boolean[4];
    public static final HashMap h2 = new HashMap();

    public xia(e eVar, Context context, boolean z, Integer num, int i, boolean z2, z6c z6cVar, int i2, int i3) {
        super(context);
        int i4;
        int i5;
        float f;
        Integer num2;
        boolean z3;
        Integer num3;
        boolean z4;
        Integer num4;
        boolean z5;
        float f3;
        int i6 = i;
        int i7 = i3;
        this.N = new HashSet();
        this.O = new HashSet();
        Paint paint = new Paint(1);
        this.P = paint;
        Paint paint2 = new Paint(1);
        this.Q = paint2;
        this.W = new ArrayList();
        this.c0 = yuc.w0;
        this.g0 = new y54[2];
        this.z0 = new ArrayList();
        this.A0 = new SparseIntArray();
        this.B0 = new SparseIntArray();
        this.C0 = new SparseIntArray();
        this.D0 = new SparseIntArray();
        this.E0 = new ArrayList();
        this.F0 = new ArrayList();
        this.G0 = false;
        this.H0 = new ArrayList();
        this.I0 = new ArrayList();
        this.J0 = new ArrayList();
        this.K0 = new ArrayList();
        this.L0 = new ArrayList();
        this.M0 = new ArrayList();
        this.N0 = new ArrayList();
        this.O0 = new ArrayList();
        this.P0 = new ArrayList();
        this.Q0 = new ArrayList();
        this.R0 = false;
        this.S0 = false;
        this.U0 = true;
        this.Z0 = new ImageReceiver(null);
        this.l1 = true;
        this.q1 = 1.0f;
        this.v1 = 1.0f;
        this.y1 = new OvershootInterpolator(2.0f);
        this.A1 = false;
        this.B1 = false;
        this.C1 = false;
        this.D1 = false;
        this.K1 = false;
        this.L1 = false;
        this.P1 = false;
        this.Q1 = false;
        this.S1 = -1;
        this.T1 = -1;
        this.U1 = -1L;
        this.W1 = new aha(this, (byte) 3);
        this.X1 = new aha(this, (byte) 4);
        this.b2 = new rp((int[]) null);
        this.c2 = new Paint();
        this.d1 = z6cVar;
        this.d0 = i6;
        this.R0 = z;
        this.g1 = eVar;
        SharedPreferences g1 = cq7.g1();
        StringBuilder sb = new StringBuilder("emoji");
        sb.append((i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10) ? "status" : "reaction");
        sb.append("usehint");
        this.S0 = g1.getInt(sb.toString(), 0) < 3;
        this.j1 = i7;
        this.p1 = i7 == d7c.u0(d7c.p6, z6cVar);
        paint.setColor(d7c.u0(d7c.c6, z6cVar));
        paint2.setColor(mr2.p(i7, 30));
        this.o1 = new PorterDuffColorFilter(i7, PorterDuff.Mode.SRC_IN);
        this.c1 = num;
        Integer valueOf = num == null ? null : Integer.valueOf(igf.b(num.intValue(), cn.M(26.0f), cn.M(292.0f)));
        boolean z6 = valueOf != null && valueOf.intValue() > cn.M(170.0f);
        setFocusableInTouchMode(true);
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 7) {
            this.h1 = i2;
            setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
            setOnTouchListener(new c7(this, (byte) 14));
        }
        if (valueOf != null) {
            View view = new View(context);
            this.q0 = view;
            Drawable mutate = getResources().getDrawable(2131232756).mutate();
            f8c.x(this, mutate, d7c.A8, z6cVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(mutate);
            addView(view, eff.d(10, 10.0f, (l() ? 80 : 48) | 3, (valueOf.intValue() / cn.p) + (z6 ? -12 : 4), l() ? (byte) 0 : this.h1, 0.0f, l() ? this.h1 : (byte) 0));
        }
        cb1 cb1Var = new cb1(this, context, z6cVar, (byte) 16);
        this.f0 = cb1Var;
        boolean z7 = i6 == 3 || i6 == 4;
        Integer num5 = valueOf;
        rha rhaVar = new rha(this, context, z7, z7, z6cVar, num5);
        Integer num6 = num5;
        z6c z6cVar2 = z6cVar;
        this.e0 = rhaVar;
        if (!z7) {
            rhaVar.setOutlineProvider(new sha(this, num6));
            rhaVar.setClipToOutline(true);
            if (z7) {
                rhaVar.setElevation(2.0f);
            }
        }
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 15) {
            rhaVar.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        }
        rhaVar.addView(cb1Var, eff.c(-1.0f, -1));
        addView(rhaVar, eff.d(-1, -1.0f, 119, 0.0f, (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 2 || i6 == 7) ? this.h1 + 6 : 0.0f, 0.0f, l() ? this.h1 + 6 : 0.0f));
        if (num6 != null) {
            la2 la2Var = new la2(context, (byte) 24);
            this.r0 = la2Var;
            Drawable drawable = getResources().getDrawable(2131232757);
            f8c.x(this, drawable, d7c.A8, z6cVar2, PorterDuff.Mode.MULTIPLY);
            la2Var.setBackground(drawable);
            i4 = 3;
            int i8 = (l() ? 80 : 48) | 3;
            float intValue = (num6.intValue() / cn.p) + (z6 ? -25 : 10);
            float f4 = l() ? 0.0f : this.h1 + 5;
            if (l()) {
                i5 = 14;
                f3 = this.h1 + 14;
            } else {
                i5 = 14;
                f3 = 0.0f;
            }
            addView(la2Var, eff.d(17, 9.0f, i8, intValue, f4, 0.0f, f3));
        } else {
            i4 = 3;
            i5 = 14;
        }
        boolean z8 = (eVar == null || i6 == i4 || i6 == 6 || i6 == 5 || i6 == 7 || i6 == 4 || i6 == 9 || i6 == 10 || !z2) ? false : true;
        int i9 = 0;
        while (true) {
            if (i9 >= 2) {
                break;
            }
            Integer num7 = num6;
            if (i6 != 4) {
                num3 = num7;
                z4 = true;
            } else {
                num3 = num7;
                z4 = false;
            }
            if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10) {
                num4 = num3;
                z5 = true;
            } else {
                num4 = num3;
                z5 = false;
            }
            Integer num8 = num4;
            int i10 = i9;
            z6c z6cVar3 = z6cVar2;
            int i11 = i6;
            tha thaVar = new tha(this, context, z6cVar3, z4, z5, i11, z8 ? new qy9(this, eVar, (byte) 27) : null, i7, i);
            v54 v54Var = thaVar.y;
            if (v54Var != null) {
                v54Var.setOnLongClickListener(new av(this, (byte) 16));
            }
            thaVar.a0 = false;
            if (i11 == 4) {
                thaVar.setAnimatedEmojiCacheType(13);
            } else {
                thaVar.setAnimatedEmojiCacheType((i11 == 0 || i11 == 12 || i11 == 2) ? 6 : 5);
            }
            thaVar.R = num8 == null;
            thaVar.setPaddingLeft(i11 == 6 ? 10.0f : 5.0f);
            if (i11 != 14 && i11 != 8 && i11 != 13) {
                this.e0.addView(thaVar, eff.c(36.0f, -1));
            }
            this.g0[i10] = thaVar;
            i6 = i11;
            i5 = 14;
            i7 = i3;
            z6cVar2 = z6cVar3;
            i9 = i10 + 1;
            num6 = num8;
        }
        Integer num9 = num6;
        z6c z6cVar4 = z6cVar2;
        int i12 = i6;
        int i13 = i5;
        y54[] y54VarArr = this.g0;
        this.h0 = y54VarArr[0];
        y54VarArr[1].setVisibility(8);
        pha phaVar = new pha(context, num9, (byte) 1);
        this.i0 = phaVar;
        f8c.h(d7c.X6, z6cVar4, phaVar);
        if (i12 == i13 || i12 == 8 || i12 == 13) {
            f = 1.0f;
        } else {
            f = 1.0f;
            this.e0.addView(phaVar, eff.d(-1, 1.0f / cn.p, 48, 0.0f, 36.0f, 0.0f, 0.0f));
        }
        cn.X3(phaVar, true, f, true, false);
        uha uhaVar = new uha(this, context, i12);
        this.l0 = uhaVar;
        ?? rh3Var = new rh3();
        this.i1 = rh3Var;
        rh3Var.c = (short) 220;
        rh3Var.e = (short) 260;
        rh3Var.f = (short) 160;
        rh3Var.g = (short) 160;
        rh3Var.m = false;
        k93 k93Var = k93.h;
        rh3Var.i = k93Var;
        rh3Var.C = false;
        uhaVar.setItemAnimator(rh3Var);
        float f5 = f;
        uhaVar.setPadding(cn.M(5.0f), cn.M(2.0f), cn.M(5.0f), cn.M(38.0f));
        wha whaVar = new wha(this);
        this.t0 = whaVar;
        uhaVar.setAdapter(whaVar);
        lha lhaVar = new lha(this, (byte) 1);
        this.v0 = lhaVar;
        uhaVar.setLayoutManager(lhaVar);
        lhaVar.O = new jha(this, (byte) 0);
        s79 s79Var = new s79(context, (byte) 5);
        this.k0 = s79Var;
        xfa xfaVar = new xfa(this, context);
        this.o0 = xfaVar;
        xfaVar.addView(uhaVar, eff.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        s79Var.addView(xfaVar, eff.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        kha khaVar = new kha(this, context);
        this.m0 = khaVar;
        if (khaVar.getItemAnimator() != null) {
            num2 = num9;
            khaVar.getItemAnimator().n(180L);
            khaVar.getItemAnimator().i = k93Var;
        } else {
            num2 = num9;
        }
        TextView textView = new TextView(context);
        if (i12 == 4) {
            textView.setText(uo6.M0(2131747781, null));
        } else if (i12 == 0 || i12 == 13 || i12 == 12 || i12 == 11 || i12 == 9 || i12 == 10) {
            textView.setText(uo6.M0(2131747782, null));
        } else if (i12 == 1 || i12 == 2) {
            textView.setText(uo6.M0(2131747743, null));
        } else if (i12 == i13) {
            textView.setText(uo6.M0(2131747783, null));
        } else {
            textView.setText(uo6.M0(2131747772, null));
        }
        textView.setTextSize(1, 14.0f);
        f8c.X(textView, d7c.xf, z6cVar4);
        yg0 yg0Var = new yg0(context);
        this.p0 = yg0Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.n0 = frameLayout;
        frameLayout.addView(yg0Var, eff.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        frameLayout.addView(textView, eff.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        s79Var.addView(frameLayout, eff.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        khaVar.setPadding(cn.M(5.0f), cn.M(54.0f), cn.M(5.0f), cn.M(38.0f));
        hia hiaVar = new hia(this);
        this.u0 = hiaVar;
        khaVar.setAdapter(hiaVar);
        lha lhaVar2 = new lha(this, (byte) 0);
        khaVar.setLayoutManager(lhaVar2);
        lhaVar2.O = new jha(this, (byte) 1);
        khaVar.setVisibility(8);
        s79Var.addView(khaVar, eff.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.addView(s79Var, eff.d(-1, -1.0f, 48, 0.0f, (i12 == 8 || i12 == 13 || i12 == i13) ? 0.0f : (f5 / cn.p) + 36.0f, 0.0f, 0.0f));
        c97 c97Var = new c97(uhaVar, lhaVar);
        this.w0 = c97Var;
        c97Var.i = new c34(this, (byte) 3);
        c97Var.h = new bha(this);
        nha nhaVar = new nha(this, i12, context, z6cVar4, num);
        uhaVar.a1 = nhaVar;
        o45 o45Var = (o45) uhaVar.O1.b;
        o45Var.t = true;
        o45Var.u = ViewConfiguration.getLongPressTimeout() * 0.25f;
        khaVar.a1 = nhaVar;
        o45 o45Var2 = (o45) khaVar.O1.b;
        o45Var2.t = true;
        o45Var2.u = ViewConfiguration.getLongPressTimeout() * 0.25f;
        ada adaVar = new ada(this, i12, (byte) 1);
        uhaVar.setOnItemClickListener(adaVar);
        khaVar.setOnItemClickListener(adaVar);
        oha ohaVar = new oha(this, context, z2);
        this.j0 = ohaVar;
        ohaVar.setTranslationY(-cn.M(52.0f));
        ohaVar.setVisibility(4);
        s79Var.addView(ohaVar, eff.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
        pha phaVar2 = new pha(context, num2, (byte) 0);
        Drawable drawable2 = getResources().getDrawable(2131231237);
        int i14 = d7c.A8;
        b8c K = f8c.K(0.8f, i14);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f8c.k(phaVar2, drawable2, K.a, -1, 2, K.d, z6cVar, mode);
        phaVar2.setBackground(drawable2);
        phaVar2.setAlpha(0.0f);
        this.e0.addView(phaVar2, eff.d(-1, 20.0f, 55, 0.0f, (f5 / cn.p) + 36.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.s0 = view2;
        Drawable drawable3 = getResources().getDrawable(2131231234);
        f8c.x(this, drawable3, i14, z6cVar, mode);
        if (i12 == i13) {
            view2.setBackground(drawable3);
        }
        view2.setAlpha(0.0f);
        this.e0.addView(view2, eff.e(-1, 20, 87));
        View view3 = new View(context);
        this.x0 = view3;
        view3.setAlpha(0.0f);
        view3.setBackgroundColor(-16777216);
        this.e0.addView(view3, eff.c(-1.0f, -1));
        int i15 = this.c0;
        i57.e0(i15);
        i57.e0(i15).E(5);
        if (i12 == i13) {
            cq7.w1(this.c0).G0();
        } else if (i12 == 1 || i12 == 11 || i12 == 2 || i12 == 6 || i12 == 13) {
            i57.e0(i15).D();
        } else if (i12 == 9 || i12 == 10) {
            if (cq7.w1(i15).d4.getBoolean("resetemojipacks", true)) {
                i57.e0(i15).d1(5, false, false);
                cq7.w1(i15).d4.edit().putBoolean("resetemojipacks", false).commit();
            }
            i57.e0(i15).O(2, false);
            i57.e0(i15).b1();
            i57.e0(i15).o0(new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), false);
        } else if (i12 == 0 || i12 == 12) {
            i57.e0(i15).O(0, true);
            i57.e0(i15).o0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        } else if (i12 == 3) {
            i57.e0(i15).y();
        } else if (i12 == 4) {
            i57.e0(i15).Z0(false, true, false, 0);
            i57.e0(i15).E(0);
        }
        this.Z0.l0(7);
        int i16 = this.d0;
        if (i16 == 3 || i16 == 4 || i16 == 6) {
            z3 = true;
        } else {
            o13 o13Var = sz5.z().p;
            if (((CountDownLatch) o13Var.c) == null) {
                z3 = true;
                o13Var.c = new CountDownLatch(1);
            } else {
                z3 = true;
            }
            yu5.g = z3;
        }
        A(z3, false, z3);
    }

    public static void C(int i, yg0 yg0Var) {
        List list;
        tz5 b;
        String str;
        if (yg0Var != null) {
            ArrayList arrayList = new ArrayList(i57.e0(i).w0[1]);
            Collections.shuffle(arrayList);
            int round = (int) Math.round(Math.random() * 10.0d);
            TLRPC.Document document = null;
            int i2 = 0;
            while (true) {
                int size = arrayList.size();
                list = e2;
                if (i2 >= size) {
                    break;
                }
                if ((arrayList.get(i2) instanceof TLRPC.TL_stickerSetFullCovered) && ((TLRPC.TL_stickerSetFullCovered) arrayList.get(i2)).documents != null) {
                    ArrayList arrayList2 = new ArrayList(((TLRPC.TL_stickerSetFullCovered) arrayList.get(i2)).documents);
                    Collections.shuffle(arrayList2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        TLRPC.Document document2 = (TLRPC.Document) arrayList2.get(i3);
                        if (document2 != null && list.contains(qh7.W(document2, null, null))) {
                            int i4 = round - 1;
                            if (round <= 0) {
                                round = i4;
                                document = document2;
                                break;
                            }
                            round = i4;
                            document = document2;
                        }
                        i3++;
                    }
                }
                if (document != null && round <= 0) {
                    break;
                }
                i2++;
            }
            if (document == null || round > 0) {
                ArrayList arrayList3 = new ArrayList(i57.e0(i).u0(5));
                Collections.shuffle(arrayList3);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    if (arrayList3.get(i5) != null && ((TLRPC.TL_messages_stickerSet) arrayList3.get(i5)).documents != null) {
                        ArrayList arrayList4 = new ArrayList(((TLRPC.TL_messages_stickerSet) arrayList3.get(i5)).documents);
                        Collections.shuffle(arrayList4);
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList4.size()) {
                                break;
                            }
                            TLRPC.Document document3 = (TLRPC.Document) arrayList4.get(i6);
                            if (document3 != null && list.contains(qh7.W(document3, null, null))) {
                                int i7 = round - 1;
                                if (round <= 0) {
                                    round = i7;
                                    document = document3;
                                    break;
                                }
                                round = i7;
                                document = document3;
                            }
                            i6++;
                        }
                    }
                    if (document != null && round <= 0) {
                        break;
                    }
                }
            }
            if (document != null) {
                jzb d = fw3.d(document.thumbs, d7c.g6, 0.2f, false);
                TLRPC.PhotoSize y = mk4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = tz5.b(document);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && qh7.U2(document, false)) {
                        d.d = 512;
                        d.e = 512;
                    }
                    b = tz5.b(document);
                    str = "36_36";
                }
                yg0Var.setLayerNum(7);
                yg0Var.setRoundRadius(cn.M(4.0f));
                yg0Var.k(b, str, tz5.c(y, document), "36_36", d, document);
            }
        }
    }

    public static void c(xia xiaVar, rn rnVar) {
        xiaVar.setBigReactionAnimatedEmoji(rnVar);
    }

    public int getCacheType() {
        int i = 13;
        int i2 = this.d0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return rn.f();
            }
            if (i2 != 3 && i2 != 4) {
                i = 2;
                if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10 && i2 != 2) {
                    return 3;
                }
            }
        }
        return i;
    }

    public Drawable getPremiumStar() {
        Drawable e;
        if (this.n1 == null) {
            int i = this.d0;
            if (i != 5 && i != 9 && i != 10 && i != 7) {
                e = y50.e(a.b, 2131232377);
                this.n1 = e;
            } else {
                e = y50.e(a.b, 2131232148);
                this.n1 = e;
            }
            e.setColorFilter(this.o1);
        }
        return this.n1;
    }

    public static ArrayList h(ArrayList arrayList, HashSet hashSet) {
        if (hashSet == null) {
            return arrayList;
        }
        int i = 0;
        while (i < arrayList.size()) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i);
            if (document == null || hashSet.contains(Long.valueOf(document.id))) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        return arrayList;
    }

    public static TLRPC.Document i(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, String str) {
        long j;
        if (tL_messages_stickerSet == null) {
            return null;
        }
        String c = s24.c(str);
        int i = 0;
        while (true) {
            if (i < tL_messages_stickerSet.packs.size()) {
                if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(s24.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
                    j = tL_messages_stickerSet.packs.get(i).documents.get(0).longValue();
                    break;
                }
                i++;
            } else {
                j = 0;
                break;
            }
        }
        if (j == 0) {
            return null;
        }
        for (int i2 = 0; i2 < tL_messages_stickerSet.documents.size(); i2++) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(i2);
            if (document.id == j) {
                return document;
            }
        }
        return null;
    }

    public static void r(int i) {
        boolean[] zArr = g2;
        if (!zArr[i]) {
            i57.e0(i);
            zArr[i] = true;
            i57.e0(i).E(5);
            i57.e0(i).O(0, true);
            i57.e0(i).D();
            i57.e0(i).o0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
            i57.e0(i).S();
            i57.e0(i).y();
            jlb.I3.c(i, 1, new rm3(i, (byte) 1));
        }
    }

    public void setBigReactionAnimatedEmoji(rn rnVar) {
        rn rnVar2;
        if (this.M && (rnVar2 = this.a1) != rnVar) {
            if (rnVar2 != null) {
                rnVar2.o(this);
            }
            this.a1 = rnVar;
            if (rnVar != null) {
                rnVar.setColorFilter(this.o1);
                this.a1.b(this);
            }
        }
    }

    public final void A(boolean r47, boolean r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xia.A(boolean, boolean, boolean):void");
    }

    public final void B() {
        oha ohaVar = this.j0;
        if (ohaVar == null) {
            return;
        }
        if (this.D1) {
            ohaVar.clearAnimation();
            ohaVar.setVisibility(0);
            ohaVar.animate().translationY(0.0f).start();
            return;
        }
        uha uhaVar = this.l0;
        if (uhaVar.getChildCount() > 0) {
            View childAt = uhaVar.getChildAt(0);
            if (RecyclerView.U(childAt) == this.a && "searchbox".equals(childAt.getTag())) {
                ohaVar.setVisibility(0);
                ohaVar.setTranslationY(childAt.getY());
                return;
            }
            ohaVar.setTranslationY(-cn.M(52.0f));
            return;
        }
        ohaVar.setTranslationY(-cn.M(52.0f));
    }

    public final void D(float f) {
        int i;
        int i2 = -1;
        View view = this.q0;
        if (view != null) {
            float interpolation = k93.g.getInterpolation(igf.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            if (l()) {
                i = -1;
            } else {
                i = 1;
            }
            view.setScaleY(interpolation * i);
        }
        la2 la2Var = this.r0;
        if (la2Var != null) {
            float a = igf.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            la2Var.setAlpha(a);
            la2Var.setScaleX(a);
            if (!l()) {
                i2 = 1;
            }
            la2Var.setScaleY(a * i2);
        }
        float f3 = 800.0f * f;
        float f4 = f3 - 40.0f;
        float a2 = igf.a(f4 / 700.0f, 0.0f, 1.0f);
        float a3 = igf.a((f3 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = igf.a(f4 / 750.0f, 0.0f, 1.0f);
        float a5 = igf.a((f3 - 30.0f) / 120.0f, 0.0f, 1.0f);
        k93 k93Var = k93.h;
        float interpolation2 = k93Var.getInterpolation(a2);
        float interpolation3 = k93Var.getInterpolation(a3);
        this.f0.setAlpha(a5);
        this.j0.setAlpha(a5);
        int i3 = 0;
        for (int i4 = 0; i4 < this.h0.b.getChildCount(); i4++) {
            this.h0.b.getChildAt(i4).setAlpha(a5);
        }
        if (this.s1 != null) {
            invalidate();
        }
        float f5 = 1.0f - a5;
        rha rhaVar = this.e0;
        rhaVar.setTranslationY(cn.M(-5.0f) * f5);
        if (la2Var != null) {
            la2Var.setTranslationY(cn.M(-5.0f) * f5);
        }
        this.e1 = (interpolation2 * 0.85f) + 0.15f;
        this.f1 = (interpolation3 * 0.925f) + 0.075f;
        rhaVar.invalidateOutline();
        if (la2Var != null) {
            la2Var.setAlpha(a5);
        }
        pha phaVar = this.i0;
        phaVar.setAlpha(a5);
        phaVar.setScaleX(Math.min(this.e1, 1.0f));
        float pivotX = phaVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(rhaVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(rhaVar.getHeight(), 2.0d) + Math.pow(rhaVar.getWidth() - pivotX, 2.0d)));
        for (int i5 = 0; i5 < this.h0.b.getChildCount(); i5++) {
            View childAt = this.h0.b.getChildAt(i5);
            if (f == 0.0f) {
                childAt.setLayerType(2, null);
            } else if (f == 1.0f) {
                childAt.setLayerType(0, null);
            }
            float width = ((childAt.getWidth() / 2.0f) + childAt.getLeft()) - pivotX;
            float height = (childAt.getHeight() / 2.0f) + childAt.getTop();
            if (l()) {
                height = getMeasuredHeight() - height;
            }
            float s = cn.s(a4, (float) Math.sqrt(y50.y(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            uha uhaVar = this.l0;
            if (i3 < uhaVar.getChildCount()) {
                View childAt2 = uhaVar.getChildAt(i3);
                if (childAt2 instanceof gia) {
                    gia giaVar = (gia) childAt2;
                    float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                    float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                    if (l()) {
                        height2 = getMeasuredHeight() - height2;
                    }
                    float s2 = cn.s(a4, (float) Math.sqrt(y50.y(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                    if (Float.isNaN(s2)) {
                        s2 = 0.0f;
                    }
                    giaVar.setAnimatedScale(s2);
                }
                i3++;
            } else {
                this.o0.invalidate();
                uhaVar.invalidate();
                return;
            }
        }
    }

    public boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return true;
    }

    public final long d() {
        return Math.max(450L, Math.min(55, this.T1 - this.S1) * 30);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.z0;
        aha ahaVar = this.X1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.U)) {
                cn.r(ahaVar);
                cn.g3(ahaVar);
            }
        } else if (i == v28.C0) {
            cn.r(ahaVar);
            cn.g3(ahaVar);
        } else if (i == v28.E1) {
            cn.r(ahaVar);
            cn.g3(ahaVar);
        } else if (i == v28.D0) {
            cn.r(ahaVar);
            cn.g3(ahaVar);
        } else if (i == v28.r4) {
            zo0 zo0Var = new zo0((byte) 12);
            uha uhaVar = this.l0;
            cn.e0(uhaVar, zo0Var);
            if (uhaVar != null) {
                uhaVar.invalidate();
            }
        } else if (i == v28.M3 && ((Long) objArr[0]).longValue() == yuc.h(this.c0).e()) {
            cn.r(ahaVar);
            cn.g3(ahaVar);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        float scaleY;
        int i;
        float pivotY;
        float measuredHeight;
        pn pnVar = this.s1;
        if (pnVar != null && (num = this.c1) != null) {
            Rect bounds = pnVar.getBounds();
            View view = this.u1;
            if (view == null) {
                scaleY = 1.0f;
            } else {
                scaleY = view.getScaleY();
            }
            int alpha = this.s1.getAlpha();
            View view2 = this.u1;
            if (view2 == null) {
                bounds.height();
            } else {
                view2.getHeight();
            }
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.s1.w = (int) (Math.pow(this.e0.getAlpha(), 0.25d) * alpha * this.q1);
            if (this.t1 == null) {
                this.t1 = new Rect();
            }
            if (scaleY > 1.0f && scaleY < 1.5f) {
                i = 2;
            } else {
                i = 0;
            }
            float f = i;
            View view3 = this.u1;
            if (view3 == null) {
                pivotY = 0.0f;
            } else {
                pivotY = view3.getPivotY();
            }
            float intValue = num.intValue() + f;
            float centerY = (scaleY - 1.0f) * (bounds.centerY() - pivotY);
            boolean l = l();
            byte b = this.h1;
            if (!l) {
                measuredHeight = cn.M(b);
            } else {
                measuredHeight = getMeasuredHeight() - (cn.M(b) / 2.0f);
            }
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + centerY + measuredHeight;
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.t1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            pn pnVar2 = this.s1;
            Rect rect = this.t1;
            int i2 = rect.left;
            Rect rect2 = this.t1;
            pnVar2.setBounds(i2, rect.top, (int) ((rect.width() / scaleY) + i2), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.t1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.s1.draw(canvas);
            pn pnVar3 = this.s1;
            pnVar3.w = alpha;
            pnVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        gia giaVar = this.w1;
        if (giaVar != null && this.x1 != null && giaVar.H != null) {
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.w1.H.setAlpha((int) (this.v1 * 255.0f));
            this.w1.H.setBounds(this.x1);
            this.w1.H.setColorFilter(new PorterDuffColorFilter(mr2.f(1.0f - this.q1, this.j1, this.r1), PorterDuff.Mode.SRC_IN));
            this.w1.H.draw(canvas);
            canvas.restore();
        }
    }

    public final long e() {
        return Math.max(300L, Math.min(45, this.T1 - this.S1) * 25) + d() + 16;
    }

    public final void f() {
        View view;
        float f;
        if (this.K1) {
            view = this.m0;
        } else {
            view = this.l0;
        }
        boolean canScrollVertically = view.canScrollVertically(1);
        if (canScrollVertically != this.A1) {
            this.A1 = canScrollVertically;
            ViewPropertyAnimator animate = this.s0.animate();
            if (canScrollVertically) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            k09.t(animate, f, 200L);
        }
    }

    public final void g(int r9, android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xia.g(int, android.view.View):void");
    }

    public pib getCollectionParticles() {
        pib pibVar = this.V1;
        if (pibVar == null) {
            pib pibVar2 = new pib(1, 8);
            this.V1 = pibVar2;
            return pibVar2;
        }
        return pibVar;
    }

    public long getDialogId() {
        return yuc.h(this.c0).e();
    }

    public float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    public final void j() {
        String str;
        int i = this.d0;
        if (i != 2) {
            StringBuilder sb = new StringBuilder("emoji");
            if (i != 0 && i != 12 && i != 9 && i != 10) {
                str = "reaction";
            } else {
                str = "status";
            }
            String k = y50.k(sb, str, "usehint");
            int i2 = cq7.g1().getInt(k, 0);
            if (i2 <= 3) {
                cq7.g1().edit().putInt(k, i2 + 1).apply();
            }
        }
    }

    public final boolean l() {
        int i = this.d0;
        if (i != 5 && i != 10 && i != 12 && i != 15) {
            return false;
        }
        return true;
    }

    public final void m(android.view.View r14, defpackage.co r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xia.m(android.view.View, co):void");
    }

    public abstract void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num);

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        int i = this.c0;
        v28.f(i).b(this, v28.C0);
        v28.f(i).b(this, v28.z0);
        v28.f(i).b(this, v28.E1);
        v28.f(i).b(this, v28.D0);
        v28.e().b(this, v28.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            v28.f(i).b(this, v28.M3);
        }
        pn pnVar = this.s1;
        if (pnVar != null) {
            pnVar.n = this;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.M = false;
        int i = this.c0;
        v28.f(i).n(this, v28.C0);
        v28.f(i).n(this, v28.z0);
        v28.f(i).n(this, v28.E1);
        v28.f(i).n(this, v28.D0);
        v28.e().n(this, v28.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            v28.f(i).n(this, v28.M3);
        }
        pn pnVar = this.s1;
        if (pnVar != null) {
            pnVar.n = null;
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.d0 == 6) {
            this.v0.x1((getMeasuredWidth() / cn.M(42.0f)) * 5);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.U0;
        int i3 = this.d0;
        if (z && i3 != 3 && i3 != 4) {
            Point point = cn.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(cn.M(324.0f), point.x * 0.95f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.min(cn.M(330.0f), point.y * 0.75f), Integer.MIN_VALUE));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (cn.q.y * 0.35f), Integer.MIN_VALUE));
        } else {
            super.onMeasure(i, i2);
        }
    }

    public final void q(nia niaVar) {
        Integer num = this.d2;
        if (num != null) {
            Parcelable parcelable = (Parcelable) h2.get(num);
        }
        this.Y1 = niaVar;
        boolean z = this.U0;
        uha uhaVar = this.l0;
        if (!z) {
            f();
            for (int i = 0; i < uhaVar.getChildCount(); i++) {
                View childAt = uhaVar.getChildAt(i);
                childAt.setScaleX(1.0f);
                childAt.setScaleY(1.0f);
            }
            return;
        }
        ValueAnimator valueAnimator = this.Z1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Z1 = null;
        }
        ValueAnimator valueAnimator2 = this.a2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.a2 = null;
        }
        int i2 = this.d0;
        if (i2 != 3 && i2 != 4 && i2 != 6) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.Z1 = ofFloat;
            ofFloat.addUpdateListener(new zga(this, (byte) 0));
            this.Z1.addListener(new k49(this, (byte) 18));
            aha ahaVar = new aha(this, (byte) 0);
            yu5.f = true;
            yu5.e = true;
            yu5.g = false;
            if (yu5.d) {
                yu5.d = false;
            }
            yu5.c = ahaVar;
            v28.e().k(v28.l1, 512);
            this.b2.d();
            this.Z1.setDuration(800L);
            uhaVar.setLayerType(2, null);
            this.j0.setLayerType(2, null);
            this.i0.setLayerType(2, null);
            this.f0.setLayerType(2, null);
            la2 la2Var = this.r0;
            if (la2Var != null) {
                la2Var.setLayerType(2, null);
            }
            View view = this.q0;
            if (view != null) {
                view.setLayerType(2, null);
            }
            this.h0.m(true);
            D(0.0f);
            return;
        }
        f();
        D(1.0f);
    }

    public boolean s() {
        return false;
    }

    public void setAnimationsEnabled(boolean z) {
        this.T = z;
    }

    public void setBackgroundDelegate(xha xhaVar) {
        this.b0 = xhaVar;
    }

    public void setDrawBackground(boolean z) {
        this.U0 = z;
        this.e0.setClipToOutline(z);
        cb1 cb1Var = this.f0;
        if (!z) {
            cb1Var.setVisibility(8);
        } else {
            cb1Var.setVisibility(0);
        }
    }

    public void setEnterAnimationInProgress(boolean z) {
        if (this.a0 != z) {
            this.a0 = z;
            if (!z) {
                cn.e0(this.l0, new zo0((byte) 25));
                int i = 0;
                while (true) {
                    int childCount = this.h0.b.getChildCount();
                    y54 y54Var = this.h0;
                    if (i < childCount) {
                        View childAt = y54Var.b.getChildAt(i);
                        childAt.setScaleX(1.0f);
                        childAt.setScaleY(1.0f);
                        i++;
                    } else {
                        y54Var.b.invalidate();
                        return;
                    }
                }
            }
        }
    }

    public void setExpireDateHint(int i) {
        if (i <= 0) {
            return;
        }
        this.S0 = true;
        this.T0 = Integer.valueOf(i);
        A(true, false, true);
    }

    public void setForUser(boolean z) {
        this.V = z;
        A(false, false, true);
    }

    public void setForumIconDrawable(Drawable drawable) {
        this.R = drawable;
        gia giaVar = this.S;
        if (giaVar != null) {
            giaVar.f.f0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.l1 = z;
    }

    public void setOnLongPressedListener(via viaVar) {
        this.L = viaVar;
    }

    public void setRecentReactions(List<pl9> list) {
        this.V0 = list;
        A(false, true, true);
    }

    public void setSaveState(int i) {
        this.d2 = Integer.valueOf(i);
    }

    public void setSelected(Long l) {
        HashSet hashSet = this.O;
        hashSet.clear();
        hashSet.add(l);
        uha uhaVar = this.l0;
        if (uhaVar != null) {
            for (int i = 0; i < uhaVar.getChildCount(); i++) {
                if (uhaVar.getChildAt(i) instanceof gia) {
                    gia giaVar = (gia) uhaVar.getChildAt(i);
                    co coVar = giaVar.e;
                    if (coVar != null) {
                        giaVar.d(hashSet.contains(Long.valueOf(coVar.getDocumentId())), true);
                    } else {
                        giaVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            uhaVar.invalidate();
        }
    }

    public void setSelectedReaction(pl9 pl9Var) {
        this.N.clear();
        this.N.add(pl9Var);
        uha uhaVar = this.l0;
        if (uhaVar != null) {
            for (int i = 0; i < uhaVar.getChildCount(); i++) {
                if (uhaVar.getChildAt(i) instanceof gia) {
                    gia giaVar = (gia) uhaVar.getChildAt(i);
                    giaVar.d(this.N.contains(giaVar.x), true);
                }
            }
            uhaVar.invalidate();
        }
        kha khaVar = this.m0;
        if (khaVar != null) {
            for (int i2 = 0; i2 < khaVar.getChildCount(); i2++) {
                if (khaVar.getChildAt(i2) instanceof gia) {
                    gia giaVar2 = (gia) khaVar.getChildAt(i2);
                    giaVar2.d(this.N.contains(giaVar2.x), true);
                }
            }
            khaVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.N.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.N.add(pl9.b(str));
        }
        uha uhaVar = this.l0;
        if (uhaVar != null) {
            for (int i2 = 0; i2 < uhaVar.getChildCount(); i2++) {
                if (uhaVar.getChildAt(i2) instanceof gia) {
                    gia giaVar = (gia) uhaVar.getChildAt(i2);
                    giaVar.d(this.N.contains(giaVar.x), true);
                }
            }
            uhaVar.invalidate();
        }
    }

    public final void t(int i, int i2) {
        int i3;
        lha lhaVar = this.v0;
        View m = lhaVar.m(i);
        int K0 = lhaVar.K0();
        if ((m == null && Math.abs(i - K0) > 72.0f) || !xwa.c()) {
            if (lhaVar.K0() < i) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            c97 c97Var = this.w0;
            c97Var.b = i3;
            c97Var.d(i, i2, false, false);
            return;
        }
        d34 d34Var = new d34((byte) 4, this.l0.getContext(), this);
        d34Var.a = i;
        d34Var.p = i2;
        lhaVar.v0(d34Var);
    }

    public final void u(String str, boolean z, boolean z2) {
        long j;
        aha ahaVar = this.N1;
        if (ahaVar != null) {
            cn.r(ahaVar);
            this.N1 = null;
        }
        hb7 hb7Var = this.O1;
        if (hb7Var != null) {
            cn.r(hb7Var);
            this.O1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        hia hiaVar = this.u0;
        oha ohaVar = this.j0;
        if (isEmpty) {
            this.C1 = false;
            this.D1 = false;
            y(false, z);
            if (ohaVar != null) {
                ohaVar.d(true);
                ohaVar.c(false);
            }
            hiaVar.E(true);
            this.E1 = null;
        } else {
            boolean z3 = this.C1;
            boolean z4 = !z3;
            this.C1 = true;
            this.D1 = false;
            if (ohaVar != null) {
                ohaVar.f.b(2);
            }
            if (!z3) {
                ArrayList arrayList = this.F1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = this.G1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = this.I1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                hiaVar.E(false);
            } else if (!str.equals(this.E1)) {
                aha ahaVar2 = new aha(this, (byte) 1);
                this.N1 = ahaVar2;
                cn.h3(ahaVar2, 120L);
            }
            this.E1 = str;
            String[] H0 = cn.H0();
            if (!Arrays.equals(H0, f2)) {
                i57.e0(this.c0).P(H0, false);
            }
            f2 = H0;
            hb7 hb7Var2 = new hb7(this, str, z, z4, H0, (byte) 4);
            this.O1 = hb7Var2;
            if (z2) {
                j = 425;
            } else {
                j = 0;
            }
            cn.h3(hb7Var2, j);
            if (ohaVar != null) {
                ohaVar.f.b(2);
                ohaVar.c(z);
            }
        }
        B();
    }

    @Override
    public final void updateColors() {
        int u0;
        try {
            if (!this.p1 || (u0 = d7c.u0(d7c.p6, this.d1)) == this.j1) {
                return;
            }
            this.j1 = u0;
            this.Q.setColor(mr2.p(u0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.j1, PorterDuff.Mode.SRC_IN);
            this.o1 = porterDuffColorFilter;
            rn rnVar = this.a1;
            if (rnVar != null) {
                rnVar.setColorFilter(porterDuffColorFilter);
            }
            uha uhaVar = this.l0;
            if (uhaVar != null) {
                uhaVar.invalidate();
            }
            kha khaVar = this.m0;
            if (khaVar != null) {
                khaVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void v(float f) {
        ValueAnimator valueAnimator = this.m1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.m1 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x0.getAlpha(), f * 0.25f);
        this.m1 = ofFloat;
        ofFloat.addUpdateListener(new zga(this, (byte) 3));
        this.m1.setDuration(200L);
        this.m1.setInterpolator(k93.f);
        this.m1.start();
    }

    public final void w(Long l, boolean z) {
        boolean z2;
        HashSet hashSet = this.O;
        if (!hashSet.contains(l)) {
            hashSet.add(l);
            z2 = true;
        } else {
            hashSet.remove(l);
            z2 = false;
        }
        uha uhaVar = this.l0;
        if (uhaVar != null) {
            for (int i = 0; i < uhaVar.getChildCount(); i++) {
                if (uhaVar.getChildAt(i) instanceof gia) {
                    gia giaVar = (gia) uhaVar.getChildAt(i);
                    co coVar = giaVar.e;
                    if (coVar != null && coVar.getDocumentId() == l.longValue()) {
                        giaVar.e(z2, z);
                    } else {
                        TLRPC.Document document = giaVar.d;
                        if (document != null && document.id == l.longValue()) {
                            giaVar.e(z2, z);
                        }
                    }
                }
            }
            uhaVar.invalidate();
        }
    }

    public final void x(pn pnVar, View view) {
        int i;
        Integer num;
        if (pnVar != null && (num = pnVar.J) != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        this.r1 = i;
        this.s1 = pnVar;
        this.u1 = view;
        if (this.M && pnVar != null) {
            pnVar.n = this;
        }
        invalidate();
    }

    public final void y(boolean z, boolean z2) {
        float f;
        if (this.K1 == z) {
            return;
        }
        this.K1 = z;
        uha uhaVar = this.l0;
        uhaVar.setVisibility(0);
        kha khaVar = this.m0;
        khaVar.setVisibility(0);
        ValueAnimator valueAnimator = this.J1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.M1;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.M1 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.J1 = ofFloat;
        ofFloat.addUpdateListener(new dha(this, z, (byte) 0));
        this.J1.addListener(new qha(this, z, (byte) 0));
        this.J1.setDuration(320L);
        this.J1.setInterpolator(k93.h);
        this.J1.start();
        ViewPropertyAnimator animate = ((View) uhaVar.getParent()).animate();
        if (this.K1 && z2) {
            f = -cn.M(36.0f);
        } else {
            f = 0.0f;
        }
        k09.u(animate.translationY(f).setUpdateListener(new zga(this, (byte) 2)), k93.f, 160L);
        if (this.K1 && z2) {
            khaVar.setPadding(cn.M(5.0f), cn.M(54.0f), cn.M(5.0f), cn.M(38.0f));
        } else {
            khaVar.setPadding(cn.M(5.0f), cn.M(54.0f), cn.M(5.0f), cn.M(38.0f));
        }
        f();
    }

    public final void z(Long l) {
        this.O.remove(l);
        uha uhaVar = this.l0;
        if (uhaVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < uhaVar.getChildCount(); i2++) {
                if (uhaVar.getChildAt(i2) instanceof gia) {
                    gia giaVar = (gia) uhaVar.getChildAt(i2);
                    co coVar = giaVar.e;
                    if (coVar != null && coVar.getDocumentId() == l.longValue()) {
                        giaVar.f();
                    } else {
                        TLRPC.Document document = giaVar.d;
                        if (document != null && document.id == l.longValue()) {
                            giaVar.f();
                        }
                    }
                    z = true;
                }
            }
            uhaVar.invalidate();
            if (!z) {
                while (true) {
                    ArrayList arrayList = this.z0;
                    if (i < arrayList.size()) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (longValue == (l.longValue() * 13) + 62425 || longValue == (l.longValue() * 13) + 3212) {
                            break;
                        }
                        i++;
                    } else {
                        return;
                    }
                }
                wha whaVar = this.t0;
                if (whaVar != null) {
                    whaVar.g(i);
                }
            }
        }
    }

    public void k() {
    }

    public void o() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setOnRecentClearedListener(wia wiaVar) {
    }

    @Override
    public void setPressed(boolean z) {
    }

    public void p(gia giaVar, pl9 pl9Var) {
    }

    public void setSelectedReactions(HashSet<pl9> hashSet) {
        this.N = hashSet;
        HashSet hashSet2 = this.O;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((pl9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((pl9) arrayList.get(i)).g));
            }
        }
    }

    public xia(e eVar, Context context, boolean z, Integer num, int i, boolean z2, z6c z6cVar, int i2) {
        this(eVar, context, z, num, i, z2, z6cVar, i2, d7c.u0(d7c.p6, z6cVar));
    }

    public xia(e eVar, Context context, boolean z, Integer num, int i, z6c z6cVar) {
        this(eVar, context, z, num, i, true, z6cVar, 16);
    }
}
