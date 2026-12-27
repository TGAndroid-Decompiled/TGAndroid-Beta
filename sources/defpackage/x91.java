package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class x91 extends e implements a38 {
    public static volatile boolean l0 = false;
    public static long m0;
    public static Long n0;
    public static Long o0;
    public static Long p0;
    public long H;
    public long I;
    public long J;
    public long K;
    public long L;
    public long M;
    public final long N;
    public boolean O;
    public boolean P;
    public i91 Q;
    public FrameLayout R;
    public View S;
    public int T;
    public int U;
    public int V;
    public bp0 W;
    public bp0 X;
    public int[] Y;
    public float[] Z;
    public v91 a;
    public u91 a0;
    public cw b;
    public k91 b0;
    public df c;
    public o91 c0;
    public final boolean[] d;
    public kl3 d0;
    public long e;
    public long e0;
    public long f;
    public k3b f0;
    public c8 g0;
    public long h;
    public ba1 h0;
    public final ArrayList i0;
    public final ArrayList j0;
    public boolean k0;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;
    public long y;

    public x91() {
        super(null);
        this.d = new boolean[]{true, true, true, true, true, true, true, true, true, true, true};
        this.e = -1L;
        this.f = -1L;
        this.h = -1L;
        this.n = -1L;
        this.r = -1L;
        this.s = -1L;
        this.w = -1L;
        this.x = -1L;
        this.y = -1L;
        this.H = -1L;
        this.I = -1L;
        this.J = -1L;
        this.K = -1L;
        this.L = -1L;
        this.M = -1L;
        this.N = -1L;
        this.O = true;
        this.P = true;
        this.V = -1;
        this.i0 = new ArrayList();
        this.j0 = new ArrayList();
    }

    public static boolean B0(int i, String str) {
        if (str != null && hk4.k(i) != null) {
            return str.contains(hk4.k(i).getAbsolutePath());
        }
        return false;
    }

    public static n4b h0(x91 x91Var) {
        return x91Var.simpleActionBar;
    }

    public static n4b i0(x91 x91Var) {
        return x91Var.simpleActionBar;
    }

    public static n4b j0(x91 x91Var) {
        return x91Var.simpleActionBar;
    }

    public static n4b k0(x91 x91Var) {
        return x91Var.simpleActionBar;
    }

    public static void l0(qhe qheVar) {
        Long l = n0;
        if (l != null) {
            qheVar.a(l);
            if (System.currentTimeMillis() - m0 < 5000) {
                return;
            }
        }
        Utilities.f.b(new eq0(qheVar, (byte) 3));
    }

    public static void m0(java.lang.String r12, int r13, int[] r14, defpackage.f91 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x91.m0(java.lang.String, int, int[], f91):void");
    }

    public static int r0(int r12, java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x91.r0(int, java.lang.String):int");
    }

    public static String t0(float f) {
        if (f < 0.001f) {
            return String.format("<%.1f%%", Float.valueOf(0.1f));
        }
        float round = Math.round(f * 100.0f);
        if (round <= 0.0f) {
            return String.format("<%d%%", 1);
        }
        return String.format("%d%%", Integer.valueOf((int) round));
    }

    public static void u0(hc2 hc2Var) {
        Long l;
        Long l2 = o0;
        if (l2 != null && (l = p0) != null) {
            hc2Var.a(l2, l);
        } else {
            Utilities.f.b(new lu0(hc2Var, (byte) 16));
        }
    }

    public static long v0(File file, int i) {
        if (file != null && !l0) {
            if (file.isDirectory()) {
                return Utilities.getDirSize(file.getAbsolutePath(), i, false);
            }
            if (file.isFile()) {
                return file.length();
            }
            return 0L;
        }
        return 0L;
    }

    public final void A0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        H0();
        this.fragmentView.invalidate();
    }

    public final void C0(int i, int i2) {
        this.T = i;
        this.U = i2;
        cw cwVar = this.b;
        if (cwVar != null) {
            int z = w50.z(48.0f, i, -an.M(8.0f));
            int z2 = w50.z(48.0f, i2, -an.M(8.0f));
            an.A3(cwVar, 0, z, 0, z2);
            cwVar.setPadding(0, ((a.getCurrentActionBarHeight() / 2) + i) - z, 0, i2 - z2);
            View view = this.S;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = an.M(44.0f) + a.getCurrentActionBarHeight() + i;
                this.S.setLayoutParams(layoutParams);
                H0();
            }
            if (this.f0 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                this.f0.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                k3b k3bVar = this.f0;
                k3bVar.C();
                k3bVar.requestLayout();
                k3bVar.invalidate();
            }
        }
    }

    public final long D0(int i) {
        switch (i) {
            case 0:
                return this.y;
            case 1:
                return this.H;
            case 2:
                return this.r;
            case 3:
                return this.x;
            case 4:
                return this.s;
            case 5:
                return this.w;
            case 6:
                return this.J;
            case 7:
                return this.f;
            case 8:
                return this.n;
            case 9:
                return this.I;
            default:
                return 0L;
        }
    }

    public final void E0(View view) {
        int i;
        int i2;
        int i3;
        boolean w0 = w0();
        boolean[] zArr = this.d;
        ArrayList arrayList = this.j0;
        if (w0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                s91 s91Var = (s91) arrayList.get(i4);
                if (s91Var.a != 11 || s91Var.i || (i3 = s91Var.f) < 0 || !zArr[i3]) {
                }
            }
            oz0.APP_ERROR.a();
            if (view != null) {
                an.F3(-3.0f, view, null);
                return;
            }
            return;
        }
        if (this.P) {
            int length = zArr.length;
            boolean[] zArr2 = new boolean[length];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                s91 s91Var2 = (s91) arrayList.get(i5);
                if (s91Var2.a == 11 && !s91Var2.i && (i2 = s91Var2.f) >= 0) {
                    zArr2[i2] = true;
                }
            }
            for (int i6 = 0; i6 < length; i6++) {
                if (!zArr2[i6]) {
                    zArr[i6] = !w0;
                }
            }
        } else {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                s91 s91Var3 = (s91) arrayList.get(i7);
                if (s91Var3.a == 11 && s91Var3.i && (i = s91Var3.f) >= 0) {
                    zArr[i] = !w0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof al2) {
                this.b.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    s91 s91Var4 = (s91) arrayList.get(U);
                    if (s91Var4.a == 11) {
                        int i9 = s91Var4.f;
                        if (i9 < 0) {
                            ((al2) childAt).c(!w0, true);
                        } else {
                            ((al2) childAt).c(zArr[i9], true);
                        }
                    }
                }
            }
        }
        G0();
    }

    public final void F0() {
        String G;
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        int size = this.h0.j.size();
        i91 i91Var = this.Q;
        boolean z4 = false;
        if (size > 0) {
            if (i91Var != null) {
                boolean isEmpty = this.h0.l.isEmpty();
                ba1 ba1Var = this.h0;
                if (!isEmpty) {
                    ArrayList arrayList = ba1Var.b;
                    int size2 = arrayList.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        q91 q91Var = (q91) obj;
                        if (this.h0.l.contains(Long.valueOf(q91Var.a))) {
                            i += q91Var.b;
                        }
                    }
                    int size3 = this.h0.j.size() - i;
                    ba1 ba1Var2 = this.h0;
                    if (size3 > 0) {
                        G = qz6.n(qo6.G(ba1Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size())), ", ", qo6.G(size3, "Files", Integer.valueOf(size3)));
                    } else {
                        G = qo6.G(ba1Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size()));
                    }
                } else {
                    G = qo6.G(ba1Var.j.size(), "Files", Integer.valueOf(this.h0.j.size()));
                }
                String j0 = an.j0(this.h0.k, false, false);
                n4b n4bVar = this.simpleActionBar;
                boolean z5 = qo6.a0;
                n4bVar.B();
                ip ipVar = n4bVar.f;
                if (!z5 && n4bVar.N() && n4bVar.R) {
                    z = true;
                } else {
                    z = false;
                }
                ipVar.c(j0, z, true);
                n4b n4bVar2 = this.simpleActionBar;
                boolean z6 = qo6.a0;
                n4bVar2.B();
                if (n4bVar2.h == null) {
                    if (!TextUtils.isEmpty(G)) {
                        ip ipVar2 = new ip(n4bVar2.getContext(), true, true, true);
                        n4bVar2.h = ipVar2;
                        ipVar2.setTextSize(an.M(14.0f));
                        n4bVar2.h.setTextColor(n4bVar2.t0);
                        n4bVar2.h.setGravity(19);
                        n4bVar2.h.setEllipsizeByGradient(true);
                        n4bVar2.h.b(0.35f, 320L, d93.h);
                        n4bVar2.addView(n4bVar2.h, n4bVar2.indexOfChild(n4bVar2.b), tzg.e(-1, 18, 51));
                        n4bVar2.t();
                    }
                    this.Q.f(true);
                    return;
                }
                ip ipVar3 = n4bVar2.h;
                if (ipVar3 != null && ipVar3.getTag() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ip ipVar4 = n4bVar2.h;
                if (!z6 && n4bVar2.N() && n4bVar2.R) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ipVar4.c(G, z3, true);
                ip ipVar5 = n4bVar2.h;
                if (TextUtils.isEmpty(G)) {
                    num = null;
                } else {
                    num = 1;
                }
                ipVar5.setTag(num);
                ip ipVar6 = n4bVar2.h;
                if (ipVar6 != null && ipVar6.getTag() != null) {
                    z4 = true;
                }
                if (z2 != z4) {
                    n4bVar2.requestLayout();
                }
                this.Q.f(true);
                return;
            }
            return;
        }
        i91Var.f(false);
    }

    public final void G0() {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        u91 u91Var = this.a0;
        long j10 = 0;
        boolean z = false;
        if (u91Var != null) {
            if (!this.O) {
                if (this.K > 0) {
                    v81[] v81VarArr = new v81[11];
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.j0;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        s91 s91Var = (s91) arrayList.get(i);
                        if (s91Var.a == 11) {
                            int i2 = s91Var.f;
                            boolean[] zArr = this.d;
                            if (i2 < 0) {
                                if (this.P) {
                                    long j11 = s91Var.g;
                                    boolean z2 = zArr[10];
                                    ?? obj = new Object();
                                    obj.c = j11;
                                    obj.b = z2;
                                    v81VarArr[10] = obj;
                                }
                            } else {
                                long j12 = s91Var.g;
                                boolean z3 = zArr[i2];
                                ?? obj2 = new Object();
                                obj2.c = j12;
                                obj2.b = z3;
                                v81VarArr[i2] = obj2;
                            }
                        }
                        i++;
                    }
                    if (System.currentTimeMillis() - this.e0 < 80) {
                        this.a0.n.f(true, 0.0f);
                    }
                    this.a0.e(this.K, true, v81VarArr);
                } else {
                    u91Var.e(0L, true, new v81[0]);
                }
            } else {
                u91Var.e(-1L, true, new v81[0]);
            }
        }
        o91 o91Var = this.c0;
        if (o91Var != null && !this.O) {
            x91 x91Var = o91Var.d;
            boolean[] zArr2 = x91Var.d;
            if (zArr2[0]) {
                j = x91Var.y;
            } else {
                j = 0;
            }
            if (zArr2[1]) {
                j2 = x91Var.H;
            } else {
                j2 = 0;
            }
            long j13 = j + j2;
            if (zArr2[2]) {
                j3 = x91Var.r;
            } else {
                j3 = 0;
            }
            long j14 = j13 + j3;
            if (zArr2[3]) {
                j4 = x91Var.x;
            } else {
                j4 = 0;
            }
            long j15 = j14 + j4;
            if (zArr2[4]) {
                j5 = x91Var.s;
            } else {
                j5 = 0;
            }
            long j16 = j15 + j5;
            if (zArr2[5]) {
                j6 = x91Var.w;
            } else {
                j6 = 0;
            }
            long j17 = j16 + j6;
            if (zArr2[6]) {
                j7 = x91Var.J;
            } else {
                j7 = 0;
            }
            long j18 = j17 + j7;
            if (zArr2[7]) {
                j8 = x91Var.f;
            } else {
                j8 = 0;
            }
            long j19 = j18 + j8;
            if (zArr2[8]) {
                j9 = x91Var.n;
            } else {
                j9 = 0;
            }
            long j20 = j19 + j9;
            if (zArr2[9]) {
                j10 = x91Var.I;
            }
            long j21 = j20 + j10;
            ArrayList arrayList2 = x91Var.j0;
            int i3 = 0;
            while (true) {
                if (i3 < arrayList2.size()) {
                    s91 s91Var2 = (s91) arrayList2.get(i3);
                    if (s91Var2.a == 11) {
                        int i4 = s91Var2.f;
                        if (i4 < 0) {
                            i4 = zArr2.length - 1;
                        }
                        if (!zArr2[i4]) {
                            break;
                        }
                    }
                    i3++;
                } else {
                    z = true;
                    break;
                }
            }
            o91Var.a(j21, z);
        }
    }

    public final void H0() {
        float f;
        View view = this.S;
        if (view == null) {
            return;
        }
        bp0 bp0Var = this.W;
        float f2 = 0.0f;
        if (bp0Var == null) {
            f = 0.0f;
        } else {
            f = bp0Var.e;
        }
        bp0 bp0Var2 = this.X;
        if (bp0Var2 != null) {
            f2 = bp0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * a.getCurrentActionBarHeight()) - ((1.0f - f2) * an.M(44.0f)));
    }

    public final void I0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x91.I0(boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.H6));
        hashSet.add(Integer.valueOf(ord.G6));
        hashSet.add(Integer.valueOf(ord.Ej));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setTitle(qo6.M0(2131744269, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 15));
        this.simpleActionBar.B().b(1, 0, qo6.M0(2131752592, null), null, 0, null).getTextView().setTextColor(ord.v0(null, ord.xi, false));
        c8 e = this.simpleActionBar.E().a(2, 2131231253).e(3, 2131232123, qo6.M0(2131751999, null));
        this.g0 = e;
        int i = ord.j7;
        e.setIconColor(ord.v0(null, i, false));
        this.g0.setTextColor(ord.v0(null, ord.k7, false));
        this.g0.i(0.12f, i);
        boolean z = a41.a;
        if (this.g0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) qo6.M0(2131751999, null));
            this.g0.setText(spannableStringBuilder);
        }
        this.a = new v91(this, context, (byte) 0);
        k3b k3bVar = new k3b(context);
        this.f0 = k3bVar;
        k3bVar.setDebugLoggingEnabled(true);
        this.f0.setCommonInsetsManagedExternally(true);
        this.f0.setGeometry(new g4a(this, (byte) 14));
        k3b k3bVar2 = this.f0;
        this.fragmentView = k3bVar2;
        qsd.h(ord.U6, null, k3bVar2);
        cw cwVar = new cw((byte) 3, context, this);
        this.b = cwVar;
        cwVar.z1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        cw cwVar2 = this.b;
        k3b k3bVar3 = this.f0;
        k3bVar3.getClass();
        cwVar2.setLayoutManager(new uj2((Object) k3bVar3, (byte) 5));
        this.f0.v(this.b, new c91(this, (byte) 2));
        this.b.setAdapter(this.a);
        h91 h91Var = new h91(this);
        h91Var.n(350L);
        d93 d93Var = d93.h;
        h91Var.o(d93Var);
        h91Var.C = false;
        h91Var.m = false;
        this.b.setItemAnimator(h91Var);
        this.b.setOnItemClickListener(new c91(this, (byte) 3));
        this.b.l(new x(this, (byte) 12));
        View view = new View(context);
        this.S = view;
        k3bVar2.addView(view, tzg.e(-1, 0, 48));
        this.W = new bp0(0, new c91(this, (byte) 4), d93Var, 380L, false);
        this.X = new bp0(1, new c91(this, (byte) 5), d93Var, 380L, false);
        H0();
        getBaseSimpleGlass().j(k3bVar2, this.b, this.simpleActionBar, this.resourceProvider);
        i91 i91Var = new i91(this, context, this, this.glassEngine, this.f0);
        this.Q = i91Var;
        i91Var.H = true;
        FrameLayout frameLayout = i91Var.c;
        an.F2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.R = frameLayout;
        eo0 c = getBaseSimpleGlass().c.c(this.R, null, false);
        c.q(r1g.m(this.resourceProvider));
        c.r(an.M(9.66f));
        c.s(an.M(18.0f));
        frameLayout.setBackground(c);
        k3b k3bVar4 = this.f0;
        i91 i91Var2 = this.Q;
        fpe viewPager = i91Var2.getViewPager();
        i91 i91Var3 = this.Q;
        Objects.requireNonNull(i91Var3);
        k3bVar4.y(i91Var2, viewPager, new tg0(i91Var3, (byte) 24));
        this.f0.z(this.R);
        this.R.setLayoutParams(tzg.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.R.bringToFront();
        this.Q.setDelegate(new kb5(this));
        this.Q.setCacheModel(this.h0);
        tg0 tg0Var = new tg0(k3bVar2, (byte) 23);
        getBaseSimpleGlass().p = new vi0(this, tg0Var, (byte) 3);
        this.S.setBackground(getBaseSimpleGlass().b(this.S));
        this.simpleActionBar.setBackground(null);
        C0(this.T, this.U);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.U4) {
            try {
                df dfVar = this.c;
                if (dfVar != null) {
                    dfVar.dismiss();
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = at7.b0(this.currentAccount).T();
                if (this.g0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) qo6.M0(2131751999, null));
                    this.g0.setText(spannableStringBuilder);
                }
                I0(true);
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        k30 k30Var = new k30(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.b, 16, new Class[]{fqd.class, e6b.class, oob.class, or5.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        arrayList.add(new ssd(this.b, 0, new Class[]{oob.class}, new String[]{"paintFill"}, (Drawable[]) null, (rsd) null, ord.Cj));
        int i = ord.s6;
        arrayList.add(new ssd(this.b, 0, new Class[]{oob.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, ord.b5));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Qj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Rj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Sj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Tj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Uj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Vj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Wj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Xj));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.k0) {
            return super.isLightStatusBar();
        }
        if (an.B(ord.v0(null, ord.U6, false)) <= 0.721f) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        k3b k3bVar;
        if (this.Q == null || motionEvent == null || (k3bVar = this.f0) == null || !k3bVar.c() || this.f0.o(motionEvent.getX(), motionEvent.getY()) || this.Q.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    public final void n0(q91 q91Var, gf5[] gf5VarArr, ba1 ba1Var) {
        r91 r91Var;
        HashSet hashSet;
        long j;
        char c;
        long j2;
        gf5 gf5Var;
        df dfVar = new df(3, null, getParentActivity());
        dfVar.m0 = false;
        dfVar.r(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.K;
        int i = 0;
        while (i < 8) {
            if ((gf5VarArr != null && ((gf5Var = gf5VarArr[i]) == null || !gf5Var.b)) || (r91Var = (r91) q91Var.d.get(i)) == null) {
                hashSet = hashSet2;
            } else {
                hashSet2.addAll(r91Var.b);
                hashSet = hashSet2;
                long j4 = q91Var.c;
                long j5 = r91Var.a;
                q91Var.c = j4 - j5;
                this.K -= j5;
                this.M += j5;
                q91Var.d.delete(i);
                if (i == 0) {
                    this.y -= r91Var.a;
                } else if (i == 1) {
                    this.H -= r91Var.a;
                } else if (i == 2) {
                    this.r -= r91Var.a;
                } else if (i == 3) {
                    this.x -= r91Var.a;
                } else if (i == 4) {
                    this.s -= r91Var.a;
                } else if (i == 5) {
                    this.J -= r91Var.a;
                } else {
                    char c2 = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < r91Var.b.size()) {
                            aa1 aa1Var = (aa1) r91Var.b.get(i2);
                            String absolutePath = ((aa1) r91Var.b.get(i2)).a.getAbsolutePath();
                            if (B0(6, absolutePath)) {
                                c = c2;
                            } else if (B0(0, absolutePath) || B0(100, absolutePath)) {
                                c = 0;
                            } else if (B0(2, absolutePath) || B0(101, absolutePath)) {
                                c = 1;
                            } else {
                                c = 6;
                            }
                            int i3 = i2;
                            if (c == c2) {
                                j2 = j3;
                                this.w -= aa1Var.c;
                            } else {
                                j2 = j3;
                                if (c == 0) {
                                    this.y -= aa1Var.c;
                                } else if (c == 1) {
                                    this.H -= aa1Var.c;
                                } else {
                                    this.f -= aa1Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c2 = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= r91Var.a;
                        i++;
                        hashSet2 = hashSet;
                        j3 = j;
                    }
                }
            }
            j = j3;
            i++;
            hashSet2 = hashSet;
            j3 = j;
        }
        HashSet hashSet3 = hashSet2;
        long j6 = j3;
        if (q91Var.d.size() == 0) {
            this.h0.b.remove(q91Var);
        }
        I0(true);
        if (ba1Var != null) {
            Iterator it = ba1Var.j.iterator();
            while (it.hasNext()) {
                aa1 aa1Var2 = (aa1) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(aa1Var2)) {
                    long j7 = this.K;
                    long j8 = aa1Var2.c;
                    this.K = j7 - j8;
                    this.M += j8;
                    hashSet4.add(aa1Var2);
                    q91Var.b(aa1Var2);
                    byte b = aa1Var2.d;
                    if (b == 0) {
                        this.y -= aa1Var2.c;
                    } else if (b == 1) {
                        this.H -= aa1Var2.c;
                    } else if (b == 2) {
                        this.r -= aa1Var2.c;
                    } else if (b == 3) {
                        this.x -= aa1Var2.c;
                    } else if (b == 4) {
                        this.s -= aa1Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            aa1 aa1Var3 = (aa1) it2.next();
            ba1 ba1Var2 = this.h0;
            if (ba1Var2.j.remove(aa1Var3)) {
                ba1Var2.k -= aa1Var3.c;
            }
            ArrayList e = ba1Var2.e(aa1Var3.d);
            if (e != null) {
                e.remove(aa1Var3);
            }
        }
        q51 Q = x51.b0(this).Q(2131624068, 36, qo6.a0(null, null, 2131752588, an.j0(j6 - this.K, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        uk4 uk4Var = getFileLoader().d;
        uk4Var.getClass();
        uk4Var.i(new e34(uk4Var, arrayList, (byte) 26));
        getFileLoader().c();
        getFileLoader().getClass();
        hk4.N.b(new fy0(this, arrayList, dfVar, (byte) 8));
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(defpackage.o r25, defpackage.m91 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x91.o0(o, m91):void");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        ba1 ba1Var = this.h0;
        if (ba1Var != null && !ba1Var.j.isEmpty()) {
            if (z) {
                this.h0.d();
                i91 i91Var = this.Q;
                if (i91Var != null) {
                    i91Var.f(false);
                    this.Q.e();
                }
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        l0 = false;
        getNotificationCenter().b(this, e38.U4);
        this.e = at7.b0(this.currentAccount).T();
        Utilities.e.b(new b91(this, (byte) 2));
        this.e0 = System.currentTimeMillis();
        I0(false);
        G0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, e38.U4);
        try {
            df dfVar = this.c;
            if (dfVar != null) {
                dfVar.dismiss();
            }
        } catch (Exception unused) {
        }
        this.c = null;
        l0 = true;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        C0(i2, i4);
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        td0 td0Var;
        if (i == 4) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 30 && (td0Var = FilesMigrationService.e) != null) {
                td0Var.z0();
            }
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.a.f();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            c8 c8Var = this.g0;
            if (c8Var != null) {
                c8Var.setIconColor(ord.v0(null, ord.j7, false));
            }
            kl3 kl3Var = this.d0;
            if (kl3Var != null) {
                kl3Var.p0(ord.v0(null, ord.b5, false));
            }
            try {
                c8 c8Var2 = this.g0;
                if (c8Var2 != null) {
                    c8Var2.setTextColor(ord.v0(null, ord.k7, false));
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.k0) {
            this.k0 = true;
            e38.e().k(e38.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qo6.M0(2131748410, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) qo6.M0(2131748412, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        qz6.u("LocalDatabaseClearText2", null, 2131748411, new Object[]{an.j0(this.e, false, false)}, spannableStringBuilder);
        dfVar.X = spannableStringBuilder;
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.j(qo6.M0(2131752592, null), new n71((byte) 1, this, z));
        showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, null);
        }
    }

    public final void q0() {
        if (this.h0.j.size() != 0 && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = qo6.M0(2131752021, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131752018, null);
            alertDialog$Builder.j(qo6.M0(2131752024, null), new c91(this, (byte) 0));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                qsd.X(textView, ord.k7, null);
            }
        }
    }

    public final void s0(File file, int i, LongSparseArray longSparseArray, ba1 ba1Var) {
        File[] listFiles;
        int i2;
        if (file != null && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (!l0) {
                    if (file2.isDirectory()) {
                        s0(file2, i, longSparseArray, ba1Var);
                    } else if (!file2.getName().equals(".nomedia")) {
                        tk4 f = getFileLoader().d.f(file2, null);
                        String lowerCase = file2.getName().toLowerCase();
                        if (!lowerCase.endsWith(".mp3") && !lowerCase.endsWith(".m4a")) {
                            i2 = i;
                        } else {
                            i2 = 3;
                        }
                        aa1 aa1Var = new aa1(file2);
                        long length = file2.length();
                        aa1Var.c = length;
                        byte b = i2;
                        if (f != null) {
                            aa1Var.b = f.a;
                            aa1Var.g = f.b;
                            int i3 = f.c;
                            aa1Var.h = i3;
                            b = i2;
                            if (i3 == 23) {
                                b = i2;
                                if (length > 0) {
                                    b = 7;
                                }
                            }
                        }
                        aa1Var.d = b;
                        long j = aa1Var.b;
                        if (j != 0) {
                            q91 q91Var = (q91) longSparseArray.get(j, null);
                            q91 q91Var2 = q91Var;
                            if (q91Var == null) {
                                q91 q91Var3 = new q91(aa1Var.b);
                                longSparseArray.put(aa1Var.b, q91Var3);
                                q91Var2 = q91Var3;
                            }
                            q91Var2.a(aa1Var, b);
                        }
                        if (b != 6) {
                            ba1Var.e(b).add(aa1Var);
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final boolean w0() {
        int i;
        boolean[] zArr = this.d;
        int length = zArr.length;
        boolean[] zArr2 = new boolean[length];
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.j0;
            if (i2 >= arrayList.size()) {
                break;
            }
            s91 s91Var = (s91) arrayList.get(i2);
            if (s91Var.a == 11 && !s91Var.i && (i = s91Var.f) >= 0) {
                zArr2[i] = true;
            }
            i2++;
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (!zArr2[i3] && !zArr[i3]) {
                return false;
            }
        }
        return true;
    }

    public final void x0(df dfVar) {
        hk4.I(this.currentAccount).j();
        try {
            dfVar.dismiss();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void y0(boolean z, long j, m91 m91Var) {
        if (z) {
            nz5.z().f();
        }
        try {
            df dfVar = this.c;
            if (dfVar != null) {
                dfVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        getMediaDataController().D0.b();
        an.i3(new hv(this, j, (byte) 5), 150L);
        q57.e0(this.currentAccount).x(true);
        uk4 uk4Var = getFileLoader().d;
        uk4Var.d();
        uk4Var.a.b(new b91(this, (byte) 1));
        m91Var.run();
    }

    public final void z0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        df dfVar = new df(3, null, getParentActivity());
        this.c = dfVar;
        dfVar.m0 = false;
        dfVar.r(500L);
        kq7 w1 = kq7.w1(this.currentAccount);
        w1.L1.b();
        w1.H1.b();
        w1.I1.b();
        w1.J1.b();
        w1.K1.b();
        if (z) {
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new xq7(messagesStorage, (byte) 19));
            return;
        }
        at7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.a.b(new xq7(messagesStorage2, (byte) 23));
    }
}
