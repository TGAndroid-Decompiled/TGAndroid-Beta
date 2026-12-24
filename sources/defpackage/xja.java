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
public abstract class xja extends FrameLayout implements f38, e8c {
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
    public cja K;
    public final ArrayList K0;
    public boolean K1;
    public vja L;
    public final ArrayList L0;
    public boolean L1;
    public boolean M;
    public final ArrayList M0;
    public ValueAnimator M1;
    public HashSet N;
    public ArrayList N0;
    public aia N1;
    public final HashSet O;
    public final ArrayList O0;
    public wb7 O1;
    public final Paint P;
    public ArrayList P0;
    public boolean P1;
    public final Paint Q;
    public final ArrayList Q0;
    public boolean Q1;
    public Drawable R;
    public final boolean R0;
    public View R1;
    public hja S;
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
    public ojb V1;
    public final ArrayList W;
    public hja W0;
    public final aia W1;
    public boolean X0;
    public final aia X1;
    public float Y0;
    public nja Y1;
    public final ImageReceiver Z0;
    public ValueAnimator Z1;
    public int a;
    public boolean a0;
    public rn a1;
    public ValueAnimator a2;
    public int b;
    public yia b0;
    public nia b1;
    public final rp b2;
    public int c;
    public final int c0;
    public final Integer c1;
    public final Paint c2;
    public int d;
    public final int d0;
    public final h8c d1;
    public Integer d2;
    public int e;
    public final sia e0;
    public float e1;
    public int f;
    public final eb1 f0;
    public float f1;
    public final a64[] g0;
    public final e g1;
    public int h;
    public a64 h0;
    public final byte h1;
    public final qia i0;
    public final wia i1;
    public final pia j0;
    public int j1;
    public final p89 k0;
    public boolean k1;
    public final via l0;
    public boolean l1;
    public final kia m0;
    public ValueAnimator m1;
    public int n;
    public final FrameLayout n0;
    public Drawable n1;
    public final wga o0;
    public PorterDuffColorFilter o1;
    public final yg0 p0;
    public final boolean p1;
    public final View q0;
    public float q1;
    public int r;
    public final na2 r0;
    public int r1;
    public int s;
    public final View s0;
    public pn s1;
    public final xia t0;
    public Rect t1;
    public final ija u0;
    public View u1;
    public final lia v0;
    public float v1;
    public int w;
    public final r97 w0;
    public hja w1;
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

    public xja(e eVar, Context context, boolean z, Integer num, int i, boolean z2, h8c h8cVar, int i2, int i3) {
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
        this.c0 = hwc.w0;
        this.g0 = new a64[2];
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
        this.W1 = new aia(this, (byte) 3);
        this.X1 = new aia(this, (byte) 4);
        this.b2 = new rp((int[]) null);
        this.c2 = new Paint();
        this.d1 = h8cVar;
        this.d0 = i6;
        this.R0 = z;
        this.g1 = eVar;
        SharedPreferences f1 = pq7.f1();
        StringBuilder sb = new StringBuilder("emoji");
        sb.append((i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10) ? "status" : "reaction");
        sb.append("usehint");
        this.S0 = f1.getInt(sb.toString(), 0) < 3;
        this.j1 = i7;
        this.p1 = i7 == l8c.u0(l8c.p6, h8cVar);
        paint.setColor(l8c.u0(l8c.c6, h8cVar));
        paint2.setColor(or2.p(i7, 30));
        this.o1 = new PorterDuffColorFilter(i7, PorterDuff.Mode.SRC_IN);
        this.c1 = num;
        Integer valueOf = num == null ? null : Integer.valueOf(qhf.b(num.intValue(), cn.M(26.0f), cn.M(292.0f)));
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
            n9c.x(this, mutate, l8c.A8, h8cVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(mutate);
            addView(view, mgf.d(10, 10.0f, (l() ? 80 : 48) | 3, (valueOf.intValue() / cn.p) + (z6 ? -12 : 4), l() ? (byte) 0 : this.h1, 0.0f, l() ? this.h1 : (byte) 0));
        }
        eb1 eb1Var = new eb1(this, context, h8cVar, (byte) 16);
        this.f0 = eb1Var;
        boolean z7 = i6 == 3 || i6 == 4;
        Integer num5 = valueOf;
        sia siaVar = new sia(this, context, z7, z7, h8cVar, num5);
        Integer num6 = num5;
        h8c h8cVar2 = h8cVar;
        this.e0 = siaVar;
        if (!z7) {
            siaVar.setOutlineProvider(new tia(this, num6));
            siaVar.setClipToOutline(true);
            if (z7) {
                siaVar.setElevation(2.0f);
            }
        }
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 15) {
            siaVar.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        }
        siaVar.addView(eb1Var, mgf.c(-1.0f, -1));
        addView(siaVar, mgf.d(-1, -1.0f, 119, 0.0f, (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 2 || i6 == 7) ? this.h1 + 6 : 0.0f, 0.0f, l() ? this.h1 + 6 : 0.0f));
        if (num6 != null) {
            na2 na2Var = new na2(context, (byte) 24);
            this.r0 = na2Var;
            Drawable drawable = getResources().getDrawable(2131232757);
            n9c.x(this, drawable, l8c.A8, h8cVar2, PorterDuff.Mode.MULTIPLY);
            na2Var.setBackground(drawable);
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
            addView(na2Var, mgf.d(17, 9.0f, i8, intValue, f4, 0.0f, f3));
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
            h8c h8cVar3 = h8cVar2;
            int i11 = i6;
            uia uiaVar = new uia(this, context, h8cVar3, z4, z5, i11, z8 ? new aha(this, eVar, (byte) 1) : null, i7, i);
            x54 x54Var = uiaVar.y;
            if (x54Var != null) {
                x54Var.setOnLongClickListener(new av(this, (byte) 16));
            }
            uiaVar.a0 = false;
            if (i11 == 4) {
                uiaVar.setAnimatedEmojiCacheType(13);
            } else {
                uiaVar.setAnimatedEmojiCacheType((i11 == 0 || i11 == 12 || i11 == 2) ? 6 : 5);
            }
            uiaVar.R = num8 == null;
            uiaVar.setPaddingLeft(i11 == 6 ? 10.0f : 5.0f);
            if (i11 != 14 && i11 != 8 && i11 != 13) {
                this.e0.addView(uiaVar, mgf.c(36.0f, -1));
            }
            this.g0[i10] = uiaVar;
            i6 = i11;
            i5 = 14;
            i7 = i3;
            h8cVar2 = h8cVar3;
            i9 = i10 + 1;
            num6 = num8;
        }
        Integer num9 = num6;
        h8c h8cVar4 = h8cVar2;
        int i12 = i6;
        int i13 = i5;
        a64[] a64VarArr = this.g0;
        this.h0 = a64VarArr[0];
        a64VarArr[1].setVisibility(8);
        qia qiaVar = new qia(context, num9, (byte) 1);
        this.i0 = qiaVar;
        n9c.h(l8c.X6, h8cVar4, qiaVar);
        if (i12 == i13 || i12 == 8 || i12 == 13) {
            f = 1.0f;
        } else {
            f = 1.0f;
            this.e0.addView(qiaVar, mgf.d(-1, 1.0f / cn.p, 48, 0.0f, 36.0f, 0.0f, 0.0f));
        }
        cn.X3(qiaVar, true, f, true, false);
        via viaVar = new via(this, context, i12);
        this.l0 = viaVar;
        ?? th3Var = new th3();
        this.i1 = th3Var;
        th3Var.c = (short) 220;
        th3Var.e = (short) 260;
        th3Var.f = (short) 160;
        th3Var.g = (short) 160;
        th3Var.m = false;
        m93 m93Var = m93.h;
        th3Var.i = m93Var;
        th3Var.C = false;
        viaVar.setItemAnimator(th3Var);
        float f5 = f;
        viaVar.setPadding(cn.M(5.0f), cn.M(2.0f), cn.M(5.0f), cn.M(38.0f));
        xia xiaVar = new xia(this);
        this.t0 = xiaVar;
        viaVar.setAdapter(xiaVar);
        lia liaVar = new lia(this, (byte) 1);
        this.v0 = liaVar;
        viaVar.setLayoutManager(liaVar);
        liaVar.O = new jia(this, (byte) 0);
        p89 p89Var = new p89(context, (byte) 5);
        this.k0 = p89Var;
        wga wgaVar = new wga(this, context);
        this.o0 = wgaVar;
        wgaVar.addView(viaVar, mgf.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        p89Var.addView(wgaVar, mgf.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        kia kiaVar = new kia(this, context);
        this.m0 = kiaVar;
        if (kiaVar.getItemAnimator() != null) {
            num2 = num9;
            kiaVar.getItemAnimator().n(180L);
            kiaVar.getItemAnimator().i = m93Var;
        } else {
            num2 = num9;
        }
        TextView textView = new TextView(context);
        if (i12 == 4) {
            textView.setText(xo6.M0(2131747778, null));
        } else if (i12 == 0 || i12 == 13 || i12 == 12 || i12 == 11 || i12 == 9 || i12 == 10) {
            textView.setText(xo6.M0(2131747779, null));
        } else if (i12 == 1 || i12 == 2) {
            textView.setText(xo6.M0(2131747740, null));
        } else if (i12 == i13) {
            textView.setText(xo6.M0(2131747780, null));
        } else {
            textView.setText(xo6.M0(2131747769, null));
        }
        textView.setTextSize(1, 14.0f);
        n9c.X(textView, l8c.xf, h8cVar4);
        yg0 yg0Var = new yg0(context);
        this.p0 = yg0Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.n0 = frameLayout;
        frameLayout.addView(yg0Var, mgf.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        frameLayout.addView(textView, mgf.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        p89Var.addView(frameLayout, mgf.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        kiaVar.setPadding(cn.M(5.0f), cn.M(54.0f), cn.M(5.0f), cn.M(38.0f));
        ija ijaVar = new ija(this);
        this.u0 = ijaVar;
        kiaVar.setAdapter(ijaVar);
        lia liaVar2 = new lia(this, (byte) 0);
        kiaVar.setLayoutManager(liaVar2);
        liaVar2.O = new jia(this, (byte) 1);
        kiaVar.setVisibility(8);
        p89Var.addView(kiaVar, mgf.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.addView(p89Var, mgf.d(-1, -1.0f, 48, 0.0f, (i12 == 8 || i12 == 13 || i12 == i13) ? 0.0f : (f5 / cn.p) + 36.0f, 0.0f, 0.0f));
        r97 r97Var = new r97(viaVar, liaVar);
        this.w0 = r97Var;
        r97Var.i = new e34(this, (byte) 3);
        r97Var.h = new bia(this);
        oia oiaVar = new oia(this, i12, context, h8cVar4, num);
        viaVar.a1 = oiaVar;
        q45 q45Var = (q45) viaVar.O1.b;
        q45Var.t = true;
        q45Var.u = ViewConfiguration.getLongPressTimeout() * 0.25f;
        kiaVar.a1 = oiaVar;
        q45 q45Var2 = (q45) kiaVar.O1.b;
        q45Var2.t = true;
        q45Var2.u = ViewConfiguration.getLongPressTimeout() * 0.25f;
        aea aeaVar = new aea(this, i12, (byte) 1);
        viaVar.setOnItemClickListener(aeaVar);
        kiaVar.setOnItemClickListener(aeaVar);
        pia piaVar = new pia(this, context, z2);
        this.j0 = piaVar;
        piaVar.setTranslationY(-cn.M(52.0f));
        piaVar.setVisibility(4);
        p89Var.addView(piaVar, mgf.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
        qia qiaVar2 = new qia(context, num2, (byte) 0);
        Drawable drawable2 = getResources().getDrawable(2131231237);
        int i14 = l8c.A8;
        j9c K = n9c.K(0.8f, i14);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        n9c.k(qiaVar2, drawable2, K.a, -1, 2, K.d, h8cVar, mode);
        qiaVar2.setBackground(drawable2);
        qiaVar2.setAlpha(0.0f);
        this.e0.addView(qiaVar2, mgf.d(-1, 20.0f, 55, 0.0f, (f5 / cn.p) + 36.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.s0 = view2;
        Drawable drawable3 = getResources().getDrawable(2131231234);
        n9c.x(this, drawable3, i14, h8cVar, mode);
        if (i12 == i13) {
            view2.setBackground(drawable3);
        }
        view2.setAlpha(0.0f);
        this.e0.addView(view2, mgf.e(-1, 20, 87));
        View view3 = new View(context);
        this.x0 = view3;
        view3.setAlpha(0.0f);
        view3.setBackgroundColor(-16777216);
        this.e0.addView(view3, mgf.c(-1.0f, -1));
        int i15 = this.c0;
        x57.e0(i15);
        x57.e0(i15).E(5);
        if (i12 == i13) {
            pq7.v1(this.c0).F0();
        } else if (i12 == 1 || i12 == 11 || i12 == 2 || i12 == 6 || i12 == 13) {
            x57.e0(i15).D();
        } else if (i12 == 9 || i12 == 10) {
            if (pq7.v1(i15).d4.getBoolean("resetemojipacks", true)) {
                x57.e0(i15).d1(5, false, false);
                pq7.v1(i15).d4.edit().putBoolean("resetemojipacks", false).commit();
            }
            x57.e0(i15).O(2, false);
            x57.e0(i15).b1();
            x57.e0(i15).o0(new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), false);
        } else if (i12 == 0 || i12 == 12) {
            x57.e0(i15).O(0, true);
            x57.e0(i15).o0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        } else if (i12 == 3) {
            x57.e0(i15).y();
        } else if (i12 == 4) {
            x57.e0(i15).Z0(false, true, false, 0);
            x57.e0(i15).E(0);
        }
        this.Z0.l0(7);
        int i16 = this.d0;
        if (i16 == 3 || i16 == 4 || i16 == 6) {
            z3 = true;
        } else {
            q13 q13Var = wz5.z().p;
            if (((CountDownLatch) q13Var.c) == null) {
                z3 = true;
                q13Var.c = new CountDownLatch(1);
            } else {
                z3 = true;
            }
            cv5.g = z3;
        }
        A(z3, false, z3);
    }

    public static void C(int i, yg0 yg0Var) {
        List list;
        xz5 b;
        String str;
        if (yg0Var != null) {
            ArrayList arrayList = new ArrayList(x57.e0(i).w0[1]);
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
                        if (document2 != null && list.contains(fi7.W(document2, null, null))) {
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
                ArrayList arrayList3 = new ArrayList(x57.e0(i).u0(5));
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
                            if (document3 != null && list.contains(fi7.W(document3, null, null))) {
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
                q0c d = hw3.d(document.thumbs, l8c.g6, 0.2f, false);
                TLRPC.PhotoSize y = ok4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = xz5.b(document);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && fi7.U2(document, false)) {
                        d.d = 512;
                        d.e = 512;
                    }
                    b = xz5.b(document);
                    str = "36_36";
                }
                yg0Var.setLayerNum(7);
                yg0Var.setRoundRadius(cn.M(4.0f));
                yg0Var.k(b, str, xz5.c(y, document), "36_36", d, document);
            }
        }
    }

    public static void c(xja xjaVar, rn rnVar) {
        xjaVar.setBigReactionAnimatedEmoji(rnVar);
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
        String c = u24.c(str);
        int i = 0;
        while (true) {
            if (i < tL_messages_stickerSet.packs.size()) {
                if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(u24.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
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
            x57.e0(i);
            zArr[i] = true;
            x57.e0(i).E(5);
            x57.e0(i).O(0, true);
            x57.e0(i).D();
            x57.e0(i).o0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
            x57.e0(i).S();
            x57.e0(i).y();
            imb.I3.c(i, 1, new tm3(i, (byte) 1));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xja.A(boolean, boolean, boolean):void");
    }

    public final void B() {
        pia piaVar = this.j0;
        if (piaVar == null) {
            return;
        }
        if (this.D1) {
            piaVar.clearAnimation();
            piaVar.setVisibility(0);
            piaVar.animate().translationY(0.0f).start();
            return;
        }
        via viaVar = this.l0;
        if (viaVar.getChildCount() > 0) {
            View childAt = viaVar.getChildAt(0);
            if (RecyclerView.U(childAt) == this.a && "searchbox".equals(childAt.getTag())) {
                piaVar.setVisibility(0);
                piaVar.setTranslationY(childAt.getY());
                return;
            }
            piaVar.setTranslationY(-cn.M(52.0f));
            return;
        }
        piaVar.setTranslationY(-cn.M(52.0f));
    }

    public final void D(float f) {
        int i;
        int i2 = -1;
        View view = this.q0;
        if (view != null) {
            float interpolation = m93.g.getInterpolation(qhf.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            if (l()) {
                i = -1;
            } else {
                i = 1;
            }
            view.setScaleY(interpolation * i);
        }
        na2 na2Var = this.r0;
        if (na2Var != null) {
            float a = qhf.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            na2Var.setAlpha(a);
            na2Var.setScaleX(a);
            if (!l()) {
                i2 = 1;
            }
            na2Var.setScaleY(a * i2);
        }
        float f3 = 800.0f * f;
        float f4 = f3 - 40.0f;
        float a2 = qhf.a(f4 / 700.0f, 0.0f, 1.0f);
        float a3 = qhf.a((f3 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = qhf.a(f4 / 750.0f, 0.0f, 1.0f);
        float a5 = qhf.a((f3 - 30.0f) / 120.0f, 0.0f, 1.0f);
        m93 m93Var = m93.h;
        float interpolation2 = m93Var.getInterpolation(a2);
        float interpolation3 = m93Var.getInterpolation(a3);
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
        sia siaVar = this.e0;
        siaVar.setTranslationY(cn.M(-5.0f) * f5);
        if (na2Var != null) {
            na2Var.setTranslationY(cn.M(-5.0f) * f5);
        }
        this.e1 = (interpolation2 * 0.85f) + 0.15f;
        this.f1 = (interpolation3 * 0.925f) + 0.075f;
        siaVar.invalidateOutline();
        if (na2Var != null) {
            na2Var.setAlpha(a5);
        }
        qia qiaVar = this.i0;
        qiaVar.setAlpha(a5);
        qiaVar.setScaleX(Math.min(this.e1, 1.0f));
        float pivotX = qiaVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(siaVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(siaVar.getHeight(), 2.0d) + Math.pow(siaVar.getWidth() - pivotX, 2.0d)));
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
            via viaVar = this.l0;
            if (i3 < viaVar.getChildCount()) {
                View childAt2 = viaVar.getChildAt(i3);
                if (childAt2 instanceof hja) {
                    hja hjaVar = (hja) childAt2;
                    float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                    float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                    if (l()) {
                        height2 = getMeasuredHeight() - height2;
                    }
                    float s2 = cn.s(a4, (float) Math.sqrt(y50.y(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                    if (Float.isNaN(s2)) {
                        s2 = 0.0f;
                    }
                    hjaVar.setAnimatedScale(s2);
                }
                i3++;
            } else {
                this.o0.invalidate();
                viaVar.invalidate();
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
        int i3 = j38.z0;
        aia aiaVar = this.X1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.U)) {
                cn.r(aiaVar);
                cn.g3(aiaVar);
            }
        } else if (i == j38.C0) {
            cn.r(aiaVar);
            cn.g3(aiaVar);
        } else if (i == j38.E1) {
            cn.r(aiaVar);
            cn.g3(aiaVar);
        } else if (i == j38.D0) {
            cn.r(aiaVar);
            cn.g3(aiaVar);
        } else if (i == j38.r4) {
            ap0 ap0Var = new ap0((byte) 12);
            via viaVar = this.l0;
            cn.e0(viaVar, ap0Var);
            if (viaVar != null) {
                viaVar.invalidate();
            }
        } else if (i == j38.M3 && ((Long) objArr[0]).longValue() == hwc.h(this.c0).e()) {
            cn.r(aiaVar);
            cn.g3(aiaVar);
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
        hja hjaVar = this.w1;
        if (hjaVar != null && this.x1 != null && hjaVar.H != null) {
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.w1.H.setAlpha((int) (this.v1 * 255.0f));
            this.w1.H.setBounds(this.x1);
            this.w1.H.setColorFilter(new PorterDuffColorFilter(or2.f(1.0f - this.q1, this.j1, this.r1), PorterDuff.Mode.SRC_IN));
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
            j19.t(animate, f, 200L);
        }
    }

    public final void g(int r9, android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xja.g(int, android.view.View):void");
    }

    public ojb getCollectionParticles() {
        ojb ojbVar = this.V1;
        if (ojbVar == null) {
            ojb ojbVar2 = new ojb(1, 8);
            this.V1 = ojbVar2;
            return ojbVar2;
        }
        return ojbVar;
    }

    public long getDialogId() {
        return hwc.h(this.c0).e();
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
            int i2 = pq7.f1().getInt(k, 0);
            if (i2 <= 3) {
                pq7.f1().edit().putInt(k, i2 + 1).apply();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xja.m(android.view.View, co):void");
    }

    public abstract void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num);

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        int i = this.c0;
        j38.f(i).b(this, j38.C0);
        j38.f(i).b(this, j38.z0);
        j38.f(i).b(this, j38.E1);
        j38.f(i).b(this, j38.D0);
        j38.e().b(this, j38.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            j38.f(i).b(this, j38.M3);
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
        j38.f(i).n(this, j38.C0);
        j38.f(i).n(this, j38.z0);
        j38.f(i).n(this, j38.E1);
        j38.f(i).n(this, j38.D0);
        j38.e().n(this, j38.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            j38.f(i).n(this, j38.M3);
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

    public final void q(nja njaVar) {
        Integer num = this.d2;
        if (num != null) {
            Parcelable parcelable = (Parcelable) h2.get(num);
        }
        this.Y1 = njaVar;
        boolean z = this.U0;
        via viaVar = this.l0;
        if (!z) {
            f();
            for (int i = 0; i < viaVar.getChildCount(); i++) {
                View childAt = viaVar.getChildAt(i);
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
            ofFloat.addUpdateListener(new zha(this, (byte) 0));
            this.Z1.addListener(new j59(this, (byte) 18));
            aia aiaVar = new aia(this, (byte) 0);
            cv5.f = true;
            cv5.e = true;
            cv5.g = false;
            if (cv5.d) {
                cv5.d = false;
            }
            cv5.c = aiaVar;
            j38.e().k(j38.l1, 512);
            this.b2.d();
            this.Z1.setDuration(800L);
            viaVar.setLayerType(2, null);
            this.j0.setLayerType(2, null);
            this.i0.setLayerType(2, null);
            this.f0.setLayerType(2, null);
            na2 na2Var = this.r0;
            if (na2Var != null) {
                na2Var.setLayerType(2, null);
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

    public void setBackgroundDelegate(yia yiaVar) {
        this.b0 = yiaVar;
    }

    public void setDrawBackground(boolean z) {
        this.U0 = z;
        this.e0.setClipToOutline(z);
        eb1 eb1Var = this.f0;
        if (!z) {
            eb1Var.setVisibility(8);
        } else {
            eb1Var.setVisibility(0);
        }
    }

    public void setEnterAnimationInProgress(boolean z) {
        if (this.a0 != z) {
            this.a0 = z;
            if (!z) {
                cn.e0(this.l0, new ap0((byte) 25));
                int i = 0;
                while (true) {
                    int childCount = this.h0.b.getChildCount();
                    a64 a64Var = this.h0;
                    if (i < childCount) {
                        View childAt = a64Var.b.getChildAt(i);
                        childAt.setScaleX(1.0f);
                        childAt.setScaleY(1.0f);
                        i++;
                    } else {
                        a64Var.b.invalidate();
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
        hja hjaVar = this.S;
        if (hjaVar != null) {
            hjaVar.f.f0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.l1 = z;
    }

    public void setOnLongPressedListener(vja vjaVar) {
        this.L = vjaVar;
    }

    public void setRecentReactions(List<pm9> list) {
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
        via viaVar = this.l0;
        if (viaVar != null) {
            for (int i = 0; i < viaVar.getChildCount(); i++) {
                if (viaVar.getChildAt(i) instanceof hja) {
                    hja hjaVar = (hja) viaVar.getChildAt(i);
                    co coVar = hjaVar.e;
                    if (coVar != null) {
                        hjaVar.d(hashSet.contains(Long.valueOf(coVar.getDocumentId())), true);
                    } else {
                        hjaVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            viaVar.invalidate();
        }
    }

    public void setSelectedReaction(pm9 pm9Var) {
        this.N.clear();
        this.N.add(pm9Var);
        via viaVar = this.l0;
        if (viaVar != null) {
            for (int i = 0; i < viaVar.getChildCount(); i++) {
                if (viaVar.getChildAt(i) instanceof hja) {
                    hja hjaVar = (hja) viaVar.getChildAt(i);
                    hjaVar.d(this.N.contains(hjaVar.x), true);
                }
            }
            viaVar.invalidate();
        }
        kia kiaVar = this.m0;
        if (kiaVar != null) {
            for (int i2 = 0; i2 < kiaVar.getChildCount(); i2++) {
                if (kiaVar.getChildAt(i2) instanceof hja) {
                    hja hjaVar2 = (hja) kiaVar.getChildAt(i2);
                    hjaVar2.d(this.N.contains(hjaVar2.x), true);
                }
            }
            kiaVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.N.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.N.add(pm9.b(str));
        }
        via viaVar = this.l0;
        if (viaVar != null) {
            for (int i2 = 0; i2 < viaVar.getChildCount(); i2++) {
                if (viaVar.getChildAt(i2) instanceof hja) {
                    hja hjaVar = (hja) viaVar.getChildAt(i2);
                    hjaVar.d(this.N.contains(hjaVar.x), true);
                }
            }
            viaVar.invalidate();
        }
    }

    public final void t(int i, int i2) {
        int i3;
        lia liaVar = this.v0;
        View m = liaVar.m(i);
        int K0 = liaVar.K0();
        if ((m == null && Math.abs(i - K0) > 72.0f) || !yxa.c()) {
            if (liaVar.K0() < i) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            r97 r97Var = this.w0;
            r97Var.b = i3;
            r97Var.d(i, i2, false, false);
            return;
        }
        f34 f34Var = new f34((byte) 4, this.l0.getContext(), this);
        f34Var.a = i;
        f34Var.p = i2;
        liaVar.v0(f34Var);
    }

    public final void u(String str, boolean z, boolean z2) {
        long j;
        aia aiaVar = this.N1;
        if (aiaVar != null) {
            cn.r(aiaVar);
            this.N1 = null;
        }
        wb7 wb7Var = this.O1;
        if (wb7Var != null) {
            cn.r(wb7Var);
            this.O1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        ija ijaVar = this.u0;
        pia piaVar = this.j0;
        if (isEmpty) {
            this.C1 = false;
            this.D1 = false;
            y(false, z);
            if (piaVar != null) {
                piaVar.d(true);
                piaVar.c(false);
            }
            ijaVar.E(true);
            this.E1 = null;
        } else {
            boolean z3 = this.C1;
            boolean z4 = !z3;
            this.C1 = true;
            this.D1 = false;
            if (piaVar != null) {
                piaVar.f.b(2);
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
                ijaVar.E(false);
            } else if (!str.equals(this.E1)) {
                aia aiaVar2 = new aia(this, (byte) 1);
                this.N1 = aiaVar2;
                cn.h3(aiaVar2, 120L);
            }
            this.E1 = str;
            String[] H0 = cn.H0();
            if (!Arrays.equals(H0, f2)) {
                x57.e0(this.c0).P(H0, false);
            }
            f2 = H0;
            wb7 wb7Var2 = new wb7(this, str, z, z4, H0, (byte) 4);
            this.O1 = wb7Var2;
            if (z2) {
                j = 425;
            } else {
                j = 0;
            }
            cn.h3(wb7Var2, j);
            if (piaVar != null) {
                piaVar.f.b(2);
                piaVar.c(z);
            }
        }
        B();
    }

    @Override
    public final void updateColors() {
        int u0;
        try {
            if (!this.p1 || (u0 = l8c.u0(l8c.p6, this.d1)) == this.j1) {
                return;
            }
            this.j1 = u0;
            this.Q.setColor(or2.p(u0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.j1, PorterDuff.Mode.SRC_IN);
            this.o1 = porterDuffColorFilter;
            rn rnVar = this.a1;
            if (rnVar != null) {
                rnVar.setColorFilter(porterDuffColorFilter);
            }
            via viaVar = this.l0;
            if (viaVar != null) {
                viaVar.invalidate();
            }
            kia kiaVar = this.m0;
            if (kiaVar != null) {
                kiaVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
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
        ofFloat.addUpdateListener(new zha(this, (byte) 3));
        this.m1.setDuration(200L);
        this.m1.setInterpolator(m93.f);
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
        via viaVar = this.l0;
        if (viaVar != null) {
            for (int i = 0; i < viaVar.getChildCount(); i++) {
                if (viaVar.getChildAt(i) instanceof hja) {
                    hja hjaVar = (hja) viaVar.getChildAt(i);
                    co coVar = hjaVar.e;
                    if (coVar != null && coVar.getDocumentId() == l.longValue()) {
                        hjaVar.e(z2, z);
                    } else {
                        TLRPC.Document document = hjaVar.d;
                        if (document != null && document.id == l.longValue()) {
                            hjaVar.e(z2, z);
                        }
                    }
                }
            }
            viaVar.invalidate();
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
        via viaVar = this.l0;
        viaVar.setVisibility(0);
        kia kiaVar = this.m0;
        kiaVar.setVisibility(0);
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
        ofFloat.addUpdateListener(new dia(this, z, (byte) 0));
        this.J1.addListener(new ria(this, z, (byte) 0));
        this.J1.setDuration(320L);
        this.J1.setInterpolator(m93.h);
        this.J1.start();
        ViewPropertyAnimator animate = ((View) viaVar.getParent()).animate();
        if (this.K1 && z2) {
            f = -cn.M(36.0f);
        } else {
            f = 0.0f;
        }
        j19.u(animate.translationY(f).setUpdateListener(new zha(this, (byte) 2)), m93.f, 160L);
        if (this.K1 && z2) {
            kiaVar.setPadding(cn.M(5.0f), cn.M(54.0f), cn.M(5.0f), cn.M(38.0f));
        } else {
            kiaVar.setPadding(cn.M(5.0f), cn.M(54.0f), cn.M(5.0f), cn.M(38.0f));
        }
        f();
    }

    public final void z(Long l) {
        this.O.remove(l);
        via viaVar = this.l0;
        if (viaVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < viaVar.getChildCount(); i2++) {
                if (viaVar.getChildAt(i2) instanceof hja) {
                    hja hjaVar = (hja) viaVar.getChildAt(i2);
                    co coVar = hjaVar.e;
                    if (coVar != null && coVar.getDocumentId() == l.longValue()) {
                        hjaVar.f();
                    } else {
                        TLRPC.Document document = hjaVar.d;
                        if (document != null && document.id == l.longValue()) {
                            hjaVar.f();
                        }
                    }
                    z = true;
                }
            }
            viaVar.invalidate();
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
                xia xiaVar = this.t0;
                if (xiaVar != null) {
                    xiaVar.g(i);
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

    public void setOnRecentClearedListener(wja wjaVar) {
    }

    @Override
    public void setPressed(boolean z) {
    }

    public void p(hja hjaVar, pm9 pm9Var) {
    }

    public void setSelectedReactions(HashSet<pm9> hashSet) {
        this.N = hashSet;
        HashSet hashSet2 = this.O;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((pm9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((pm9) arrayList.get(i)).g));
            }
        }
    }

    public xja(e eVar, Context context, boolean z, Integer num, int i, boolean z2, h8c h8cVar, int i2) {
        this(eVar, context, z, num, i, z2, h8cVar, i2, l8c.u0(l8c.p6, h8cVar));
    }

    public xja(e eVar, Context context, boolean z, Integer num, int i, h8c h8cVar) {
        this(eVar, context, z, num, i, true, h8cVar, 16);
    }
}
