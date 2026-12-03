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
public final class x71 extends e implements zr7 {
    public static volatile boolean i0 = false;
    public static long j0;
    public static Long k0;
    public static Long l0;
    public static Long m0;
    public long E;
    public long F;
    public long G;
    public long H;
    public long I;
    public long J;
    public final long K;
    public boolean L;
    public boolean M;
    public j71 N;
    public FrameLayout O;
    public View P;
    public int Q;
    public int R;
    public int S;
    public cn0 T;
    public cn0 U;
    public int[] V;
    public float[] W;
    public u71 X;
    public l71 Y;
    public p71 Z;
    public v71 a;
    public bh3 a0;
    public ru b;
    public long b0;
    public pd c;
    public mqa c0;
    public final boolean[] d;
    public a8 d0;
    public long e;
    public b81 e0;
    public long f;
    public final ArrayList f0;
    public final ArrayList g0;
    public long h;
    public boolean h0;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;
    public long y;

    public x71() {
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
        this.E = -1L;
        this.F = -1L;
        this.G = -1L;
        this.H = -1L;
        this.I = -1L;
        this.J = -1L;
        this.K = -1L;
        this.L = true;
        this.M = true;
        this.S = -1;
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
    }

    public static ara Z(x71 x71Var) {
        return x71Var.simpleActionBar;
    }

    public static ara a0(x71 x71Var) {
        return x71Var.simpleActionBar;
    }

    public static ara b0(x71 x71Var) {
        return x71Var.simpleActionBar;
    }

    public static ara c0(x71 x71Var) {
        return x71Var.simpleActionBar;
    }

    public static void d0(pic picVar) {
        Long l = k0;
        if (l != null) {
            picVar.a(l);
            if (System.currentTimeMillis() - j0 < 5000) {
                return;
            }
        }
        Utilities.f.c(new go0(picVar, (byte) 3));
    }

    public static void e0(java.lang.String r12, int r13, int[] r14, defpackage.g71 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x71.e0(java.lang.String, int, int[], g71):void");
    }

    public static int j0(int r12, java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x71.j0(int, java.lang.String):int");
    }

    public static String l0(float f) {
        if (f < 0.001f) {
            return String.format("<%.1f%%", Float.valueOf(0.1f));
        }
        float round = Math.round(f * 100.0f);
        if (round <= 0.0f) {
            return String.format("<%d%%", 1);
        }
        return String.format("%d%%", Integer.valueOf((int) round));
    }

    public static void m0(ba2 ba2Var) {
        Long l;
        Long l2 = l0;
        if (l2 != null && (l = m0) != null) {
            ba2Var.a(l2, l);
        } else {
            Utilities.f.c(new ss0(ba2Var, (byte) 14));
        }
    }

    public static long n0(File file, int i) {
        if (file != null && !i0) {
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

    public static boolean t0(int i, String str) {
        if (str != null && pe4.k(i) != null) {
            return str.contains(pe4.k(i).getAbsolutePath());
        }
        return false;
    }

    public final void A0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x71.A0(boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.I6));
        hashSet.add(Integer.valueOf(wtb.N6));
        hashSet.add(Integer.valueOf(wtb.M6));
        hashSet.add(Integer.valueOf(wtb.Mj));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setBackButtonDrawable(new de0(false));
        this.simpleActionBar.setTitle(of6.M0(2131744459, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 14));
        this.simpleActionBar.z().b(1, 0, of6.M0(2131752622, null), null, 0, null).getTextView().setTextColor(wtb.w0(null, wtb.Fi, false));
        a8 e = this.simpleActionBar.E().a(2, 2131231250).e(3, 2131232116, of6.M0(2131752033, null));
        this.d0 = e;
        int i = wtb.p7;
        e.setIconColor(wtb.w0(null, i, false));
        this.d0.setTextColor(wtb.w0(null, wtb.q7, false));
        this.d0.h(0.12f, i);
        boolean z = d21.a;
        if (this.d0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) of6.M0(2131752033, null));
            this.d0.setText(spannableStringBuilder);
        }
        this.a = new v71(this, context, (byte) 0);
        mqa mqaVar = new mqa(context);
        this.c0 = mqaVar;
        mqaVar.setDebugLoggingEnabled(true);
        this.c0.setCommonInsetsManagedExternally(true);
        this.c0.setGeometry(new ks9(this, (byte) 12));
        mqa mqaVar2 = this.c0;
        this.fragmentView = mqaVar2;
        uub.h(wtb.a7, null, mqaVar2);
        ru ruVar = new ru((byte) 3, context, this);
        this.b = ruVar;
        ruVar.y1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        ru ruVar2 = this.b;
        mqa mqaVar3 = this.c0;
        mqaVar3.getClass();
        ruVar2.setLayoutManager(new eh2((Object) mqaVar3, (byte) 5));
        this.c0.v(this.b, new d71(this, (byte) 2));
        this.b.setAdapter(this.a);
        i71 i71Var = new i71(this);
        i71Var.n(350L);
        j63 j63Var = j63.h;
        i71Var.o(j63Var);
        i71Var.C = false;
        i71Var.m = false;
        this.b.setItemAnimator(i71Var);
        this.b.setOnItemClickListener(new d71(this, (byte) 3));
        this.b.j(new y(this, (byte) 11));
        View view = new View(context);
        this.P = view;
        mqaVar2.addView(view, sye.e(-1, 0, 48));
        this.T = new cn0(0, new d71(this, (byte) 4), j63Var, 380L, false);
        this.U = new cn0(1, new d71(this, (byte) 5), j63Var, 380L, false);
        z0();
        getBaseSimpleGlass().j(mqaVar2, this.b, this.simpleActionBar, this.resourceProvider);
        j71 j71Var = new j71(this, context, this, this.glassEngine, this.c0);
        this.N = j71Var;
        j71Var.E = true;
        FrameLayout frameLayout = j71Var.c;
        ol.C2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.O = frameLayout;
        gm0 c = getBaseSimpleGlass().c.c(this.O, null, false);
        c.q(h0e.l(this.resourceProvider));
        c.r(ol.M(9.66f));
        c.s(ol.M(18.0f));
        frameLayout.setBackground(c);
        mqa mqaVar4 = this.c0;
        j71 j71Var2 = this.N;
        voc viewPager = j71Var2.getViewPager();
        j71 j71Var3 = this.N;
        Objects.requireNonNull(j71Var3);
        mqaVar4.y(j71Var2, viewPager, new ah0(j71Var3, (byte) 22));
        this.c0.z(this.O);
        this.O.setLayoutParams(sye.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.O.bringToFront();
        this.N.setDelegate(new uu2(this));
        this.N.setCacheModel(this.e0);
        ah0 ah0Var = new ah0(mqaVar2, (byte) 21);
        getBaseSimpleGlass().o = new bh0(this, ah0Var, (byte) 3);
        this.P.setBackground(getBaseSimpleGlass().b(this.P));
        this.simpleActionBar.setBackground(null);
        u0(this.Q, this.R);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.O4) {
            try {
                pd pdVar = this.c;
                if (pdVar != null) {
                    pdVar.dismiss();
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = oj7.a0(this.currentAccount).S();
                if (this.d0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) of6.M0(2131752033, null));
                    this.d0.setText(spannableStringBuilder);
                }
                A0(true);
            }
        }
    }

    public final void f0(r71 r71Var, b75[] b75VarArr, b81 b81Var) {
        s71 s71Var;
        HashSet hashSet;
        long j;
        char c;
        long j2;
        b75 b75Var;
        pd pdVar = new pd(3, null, getParentActivity());
        pdVar.j0 = false;
        pdVar.q(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.H;
        int i = 0;
        while (i < 8) {
            if ((b75VarArr != null && ((b75Var = b75VarArr[i]) == null || !b75Var.b)) || (s71Var = (s71) r71Var.d.get(i)) == null) {
                hashSet = hashSet2;
            } else {
                hashSet2.addAll(s71Var.b);
                hashSet = hashSet2;
                long j4 = r71Var.c;
                long j5 = s71Var.a;
                r71Var.c = j4 - j5;
                this.H -= j5;
                this.J += j5;
                r71Var.d.delete(i);
                if (i == 0) {
                    this.y -= s71Var.a;
                } else if (i == 1) {
                    this.E -= s71Var.a;
                } else if (i == 2) {
                    this.r -= s71Var.a;
                } else if (i == 3) {
                    this.x -= s71Var.a;
                } else if (i == 4) {
                    this.s -= s71Var.a;
                } else if (i == 5) {
                    this.G -= s71Var.a;
                } else {
                    char c2 = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < s71Var.b.size()) {
                            a81 a81Var = (a81) s71Var.b.get(i2);
                            String absolutePath = ((a81) s71Var.b.get(i2)).a.getAbsolutePath();
                            if (t0(6, absolutePath)) {
                                c = c2;
                            } else if (t0(0, absolutePath) || t0(100, absolutePath)) {
                                c = 0;
                            } else if (t0(2, absolutePath) || t0(101, absolutePath)) {
                                c = 1;
                            } else {
                                c = 6;
                            }
                            int i3 = i2;
                            if (c == c2) {
                                j2 = j3;
                                this.w -= a81Var.c;
                            } else {
                                j2 = j3;
                                if (c == 0) {
                                    this.y -= a81Var.c;
                                } else if (c == 1) {
                                    this.E -= a81Var.c;
                                } else {
                                    this.f -= a81Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c2 = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= s71Var.a;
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
        if (r71Var.d.size() == 0) {
            this.e0.b.remove(r71Var);
        }
        A0(true);
        if (b81Var != null) {
            Iterator it = b81Var.j.iterator();
            while (it.hasNext()) {
                a81 a81Var2 = (a81) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(a81Var2)) {
                    long j7 = this.H;
                    long j8 = a81Var2.c;
                    this.H = j7 - j8;
                    this.J += j8;
                    hashSet4.add(a81Var2);
                    r71Var.b(a81Var2);
                    byte b = a81Var2.d;
                    if (b == 0) {
                        this.y -= a81Var2.c;
                    } else if (b == 1) {
                        this.E -= a81Var2.c;
                    } else if (b == 2) {
                        this.r -= a81Var2.c;
                    } else if (b == 3) {
                        this.x -= a81Var2.c;
                    } else if (b == 4) {
                        this.s -= a81Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            a81 a81Var3 = (a81) it2.next();
            b81 b81Var2 = this.e0;
            if (b81Var2.j.remove(a81Var3)) {
                b81Var2.k -= a81Var3.c;
            }
            ArrayList e = b81Var2.e(a81Var3.d);
            if (e != null) {
                e.remove(a81Var3);
            }
        }
        t31 Q = b41.b0(this).Q(2131624052, 36, of6.a0(null, null, 2131752618, ol.j0(j6 - this.H, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        af4 af4Var = getFileLoader().d;
        af4Var.getClass();
        af4Var.h(new c24(af4Var, arrayList, (byte) 21));
        getFileLoader().c();
        getFileLoader().getClass();
        pe4.K.c(new rv0(this, arrayList, pdVar, (byte) 9));
    }

    public final void g0(defpackage.p r25, defpackage.n71 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x71.g0(p, n71):void");
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        r10 r10Var = new r10(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.b, 16, new Class[]{nsb.class, rsa.class, yab.class, fj5.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        arrayList.add(new wub(this.b, 0, new Class[]{yab.class}, new String[]{"paintFill"}, (Drawable[]) null, (vub) null, wtb.Kj));
        int i = wtb.y6;
        arrayList.add(new wub(this.b, 0, new Class[]{yab.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, wtb.h5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Yj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Zj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.ak));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.bk));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.ck));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.dk));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.ek));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.fk));
        return arrayList;
    }

    public final void h0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = of6.M0(2131748514, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) of6.M0(2131748516, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        my6.s("LocalDatabaseClearText2", null, 2131748515, new Object[]{ol.j0(this.e, false, false)}, spannableStringBuilder);
        pdVar.U = spannableStringBuilder;
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        alertDialog$Builder.j(of6.M0(2131752622, null), new r51((byte) 1, this, z));
        showDialog(pdVar);
        TextView textView = (TextView) pdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, null);
        }
    }

    public final void i0() {
        if (this.e0.j.size() != 0 && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = of6.M0(2131752055, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.M0(2131752052, null);
            alertDialog$Builder.j(of6.M0(2131752058, null), new d71(this, (byte) 0));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            showDialog(pdVar);
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, null);
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.h0) {
            return super.isLightStatusBar();
        }
        if (ol.B(wtb.w0(null, wtb.a7, false)) <= 0.721f) {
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
        mqa mqaVar;
        if (this.N == null || motionEvent == null || (mqaVar = this.c0) == null || !mqaVar.c() || this.c0.o(motionEvent.getX(), motionEvent.getY()) || this.N.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    public final void k0(File file, int i, LongSparseArray longSparseArray, b81 b81Var) {
        File[] listFiles;
        int i2;
        if (file != null && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (!i0) {
                    if (file2.isDirectory()) {
                        k0(file2, i, longSparseArray, b81Var);
                    } else if (!file2.getName().equals(".nomedia")) {
                        ze4 e = getFileLoader().d.e(file2, null);
                        String lowerCase = file2.getName().toLowerCase();
                        if (!lowerCase.endsWith(".mp3") && !lowerCase.endsWith(".m4a")) {
                            i2 = i;
                        } else {
                            i2 = 3;
                        }
                        a81 a81Var = new a81(file2);
                        long length = file2.length();
                        a81Var.c = length;
                        byte b = i2;
                        if (e != null) {
                            a81Var.b = e.a;
                            a81Var.g = e.b;
                            int i3 = e.c;
                            a81Var.h = i3;
                            b = i2;
                            if (i3 == 23) {
                                b = i2;
                                if (length > 0) {
                                    b = 7;
                                }
                            }
                        }
                        a81Var.d = b;
                        long j = a81Var.b;
                        if (j != 0) {
                            r71 r71Var = (r71) longSparseArray.get(j, null);
                            r71 r71Var2 = r71Var;
                            if (r71Var == null) {
                                r71 r71Var3 = new r71(a81Var.b);
                                longSparseArray.put(a81Var.b, r71Var3);
                                r71Var2 = r71Var3;
                            }
                            r71Var2.a(a81Var, b);
                        }
                        if (b != 6) {
                            b81Var.e(b).add(a81Var);
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final boolean o0() {
        int i;
        boolean[] zArr = this.d;
        int length = zArr.length;
        boolean[] zArr2 = new boolean[length];
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.g0;
            if (i2 >= arrayList.size()) {
                break;
            }
            t71 t71Var = (t71) arrayList.get(i2);
            if (t71Var.a == 11 && !t71Var.i && (i = t71Var.f) >= 0) {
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

    @Override
    public final boolean onBackPressed(boolean z) {
        b81 b81Var = this.e0;
        if (b81Var != null && !b81Var.j.isEmpty()) {
            if (z) {
                this.e0.d();
                j71 j71Var = this.N;
                if (j71Var != null) {
                    j71Var.f(false);
                    this.N.e();
                }
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        i0 = false;
        getNotificationCenter().b(this, ds7.O4);
        this.e = oj7.a0(this.currentAccount).S();
        Utilities.e.c(new c71(this, (byte) 2));
        this.b0 = System.currentTimeMillis();
        A0(false);
        y0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ds7.O4);
        try {
            pd pdVar = this.c;
            if (pdVar != null) {
                pdVar.dismiss();
            }
        } catch (Exception unused) {
        }
        this.c = null;
        i0 = true;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        u0(i2, i4);
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        xb0 xb0Var;
        if (i == 4) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 30 && (xb0Var = FilesMigrationService.e) != null) {
                xb0Var.y0();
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
            a8 a8Var = this.d0;
            if (a8Var != null) {
                a8Var.setIconColor(wtb.w0(null, wtb.p7, false));
            }
            bh3 bh3Var = this.a0;
            if (bh3Var != null) {
                bh3Var.o0(wtb.w0(null, wtb.h5, false));
            }
            try {
                a8 a8Var2 = this.d0;
                if (a8Var2 != null) {
                    a8Var2.setTextColor(wtb.w0(null, wtb.q7, false));
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.h0) {
            this.h0 = true;
            ds7.e().k(ds7.u4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0(pd pdVar) {
        pe4.H(this.currentAccount).j();
        try {
            pdVar.dismiss();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void q0(boolean z, long j, n71 n71Var) {
        if (z) {
            br5.z().f();
        }
        try {
            pd pdVar = this.c;
            if (pdVar != null) {
                pdVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
        getMediaDataController().A0.b();
        ol.e3(new vt(this, j, (byte) 5), 150L);
        gw6.d0(this.currentAccount).w(true);
        af4 af4Var = getFileLoader().d;
        af4Var.d();
        af4Var.a.c(new c71(this, (byte) 1));
        n71Var.run();
    }

    public final void r0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        pd pdVar = new pd(3, null, getParentActivity());
        this.c = pdVar;
        pdVar.j0 = false;
        pdVar.q(500L);
        yg7 s1 = yg7.s1(this.currentAccount);
        s1.G1.b();
        s1.C1.b();
        s1.D1.b();
        s1.E1.b();
        s1.F1.b();
        if (z) {
            oj7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new kh7(messagesStorage, (byte) 17));
            return;
        }
        oj7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.a.c(new kh7(messagesStorage2, (byte) 21));
    }

    public final void s0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        z0();
        this.fragmentView.invalidate();
    }

    public final void u0(int i, int i2) {
        this.Q = i;
        this.R = i2;
        ru ruVar = this.b;
        if (ruVar != null) {
            int y = z00.y(48.0f, i, -ol.M(8.0f));
            int y2 = z00.y(48.0f, i2, -ol.M(8.0f));
            ol.w3(ruVar, 0, y, 0, y2);
            ruVar.setPadding(0, ((a.getCurrentActionBarHeight() / 2) + i) - y, 0, i2 - y2);
            View view = this.P;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = ol.M(44.0f) + a.getCurrentActionBarHeight() + i;
                this.P.setLayoutParams(layoutParams);
                z0();
            }
            if (this.c0 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                this.c0.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                mqa mqaVar = this.c0;
                mqaVar.C();
                mqaVar.requestLayout();
                mqaVar.invalidate();
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final long v0(int i) {
        switch (i) {
            case 0:
                return this.y;
            case 1:
                return this.E;
            case 2:
                return this.r;
            case 3:
                return this.x;
            case 4:
                return this.s;
            case 5:
                return this.w;
            case 6:
                return this.G;
            case 7:
                return this.f;
            case 8:
                return this.n;
            case 9:
                return this.F;
            default:
                return 0L;
        }
    }

    public final void w0(View view) {
        int i;
        int i2;
        int i3;
        boolean o0 = o0();
        boolean[] zArr = this.d;
        ArrayList arrayList = this.g0;
        if (o0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                t71 t71Var = (t71) arrayList.get(i4);
                if (t71Var.a != 11 || t71Var.i || (i3 = t71Var.f) < 0 || !zArr[i3]) {
                }
            }
            vx0.APP_ERROR.a();
            if (view != null) {
                ol.B3(-3.0f, view, null);
                return;
            }
            return;
        }
        if (this.M) {
            int length = zArr.length;
            boolean[] zArr2 = new boolean[length];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                t71 t71Var2 = (t71) arrayList.get(i5);
                if (t71Var2.a == 11 && !t71Var2.i && (i2 = t71Var2.f) >= 0) {
                    zArr2[i2] = true;
                }
            }
            for (int i6 = 0; i6 < length; i6++) {
                if (!zArr2[i6]) {
                    zArr[i6] = !o0;
                }
            }
        } else {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                t71 t71Var3 = (t71) arrayList.get(i7);
                if (t71Var3.a == 11 && t71Var3.i && (i = t71Var3.f) >= 0) {
                    zArr[i] = !o0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof ii2) {
                this.b.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0) {
                    t71 t71Var4 = (t71) arrayList.get(S);
                    if (t71Var4.a == 11) {
                        int i9 = t71Var4.f;
                        if (i9 < 0) {
                            ((ii2) childAt).c(!o0, true);
                        } else {
                            ((ii2) childAt).c(zArr[i9], true);
                        }
                    }
                }
            }
        }
        y0();
    }

    public final void x0() {
        String G;
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        int size = this.e0.j.size();
        j71 j71Var = this.N;
        boolean z4 = false;
        if (size > 0) {
            if (j71Var != null) {
                boolean isEmpty = this.e0.l.isEmpty();
                b81 b81Var = this.e0;
                if (!isEmpty) {
                    ArrayList arrayList = b81Var.b;
                    int size2 = arrayList.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        r71 r71Var = (r71) obj;
                        if (this.e0.l.contains(Long.valueOf(r71Var.a))) {
                            i += r71Var.b;
                        }
                    }
                    int size3 = this.e0.j.size() - i;
                    b81 b81Var2 = this.e0;
                    if (size3 > 0) {
                        G = ig4.y(of6.G(b81Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size())), ", ", of6.G(size3, "Files", Integer.valueOf(size3)));
                    } else {
                        G = of6.G(b81Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size()));
                    }
                } else {
                    G = of6.G(b81Var.j.size(), "Files", Integer.valueOf(this.e0.j.size()));
                }
                String j02 = ol.j0(this.e0.k, false, false);
                ara araVar = this.simpleActionBar;
                boolean z5 = of6.a0;
                araVar.z();
                un unVar = araVar.f;
                if (!z5 && araVar.O() && araVar.O) {
                    z = true;
                } else {
                    z = false;
                }
                unVar.c(j02, z, true);
                ara araVar2 = this.simpleActionBar;
                boolean z6 = of6.a0;
                araVar2.z();
                if (araVar2.h == null) {
                    if (!TextUtils.isEmpty(G)) {
                        un unVar2 = new un(araVar2.getContext(), true, true, true);
                        araVar2.h = unVar2;
                        unVar2.setTextSize(ol.M(14.0f));
                        araVar2.h.setTextColor(araVar2.q0);
                        araVar2.h.setGravity(19);
                        araVar2.h.setEllipsizeByGradient(true);
                        araVar2.h.b(0.35f, 320L, j63.h);
                        araVar2.addView(araVar2.h, araVar2.indexOfChild(araVar2.b), sye.e(-1, 18, 51));
                        araVar2.r();
                    }
                    this.N.f(true);
                    return;
                }
                un unVar3 = araVar2.h;
                if (unVar3 != null && unVar3.getTag() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                un unVar4 = araVar2.h;
                if (!z6 && araVar2.O() && araVar2.O) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                unVar4.c(G, z3, true);
                un unVar5 = araVar2.h;
                if (TextUtils.isEmpty(G)) {
                    num = null;
                } else {
                    num = 1;
                }
                unVar5.setTag(num);
                un unVar6 = araVar2.h;
                if (unVar6 != null && unVar6.getTag() != null) {
                    z4 = true;
                }
                if (z2 != z4) {
                    araVar2.requestLayout();
                }
                this.N.f(true);
                return;
            }
            return;
        }
        j71Var.f(false);
    }

    public final void y0() {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        u71 u71Var = this.X;
        long j10 = 0;
        boolean z = false;
        if (u71Var != null) {
            if (!this.L) {
                if (this.H > 0) {
                    w61[] w61VarArr = new w61[11];
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.g0;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        t71 t71Var = (t71) arrayList.get(i);
                        if (t71Var.a == 11) {
                            int i2 = t71Var.f;
                            boolean[] zArr = this.d;
                            if (i2 < 0) {
                                if (this.M) {
                                    long j11 = t71Var.g;
                                    boolean z2 = zArr[10];
                                    ?? obj = new Object();
                                    obj.c = j11;
                                    obj.b = z2;
                                    w61VarArr[10] = obj;
                                }
                            } else {
                                long j12 = t71Var.g;
                                boolean z3 = zArr[i2];
                                ?? obj2 = new Object();
                                obj2.c = j12;
                                obj2.b = z3;
                                w61VarArr[i2] = obj2;
                            }
                        }
                        i++;
                    }
                    if (System.currentTimeMillis() - this.b0 < 80) {
                        this.X.n.e(true, 0.0f);
                    }
                    this.X.e(this.H, true, w61VarArr);
                } else {
                    u71Var.e(0L, true, new w61[0]);
                }
            } else {
                u71Var.e(-1L, true, new w61[0]);
            }
        }
        p71 p71Var = this.Z;
        if (p71Var != null && !this.L) {
            x71 x71Var = p71Var.d;
            boolean[] zArr2 = x71Var.d;
            if (zArr2[0]) {
                j = x71Var.y;
            } else {
                j = 0;
            }
            if (zArr2[1]) {
                j2 = x71Var.E;
            } else {
                j2 = 0;
            }
            long j13 = j + j2;
            if (zArr2[2]) {
                j3 = x71Var.r;
            } else {
                j3 = 0;
            }
            long j14 = j13 + j3;
            if (zArr2[3]) {
                j4 = x71Var.x;
            } else {
                j4 = 0;
            }
            long j15 = j14 + j4;
            if (zArr2[4]) {
                j5 = x71Var.s;
            } else {
                j5 = 0;
            }
            long j16 = j15 + j5;
            if (zArr2[5]) {
                j6 = x71Var.w;
            } else {
                j6 = 0;
            }
            long j17 = j16 + j6;
            if (zArr2[6]) {
                j7 = x71Var.G;
            } else {
                j7 = 0;
            }
            long j18 = j17 + j7;
            if (zArr2[7]) {
                j8 = x71Var.f;
            } else {
                j8 = 0;
            }
            long j19 = j18 + j8;
            if (zArr2[8]) {
                j9 = x71Var.n;
            } else {
                j9 = 0;
            }
            long j20 = j19 + j9;
            if (zArr2[9]) {
                j10 = x71Var.F;
            }
            long j21 = j20 + j10;
            ArrayList arrayList2 = x71Var.g0;
            int i3 = 0;
            while (true) {
                if (i3 < arrayList2.size()) {
                    t71 t71Var2 = (t71) arrayList2.get(i3);
                    if (t71Var2.a == 11) {
                        int i4 = t71Var2.f;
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
            p71Var.a(j21, z);
        }
    }

    public final void z0() {
        float f;
        View view = this.P;
        if (view == null) {
            return;
        }
        cn0 cn0Var = this.T;
        float f2 = 0.0f;
        if (cn0Var == null) {
            f = 0.0f;
        } else {
            f = cn0Var.e;
        }
        cn0 cn0Var2 = this.U;
        if (cn0Var2 != null) {
            f2 = cn0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * a.getCurrentActionBarHeight()) - ((1.0f - f2) * ol.M(44.0f)));
    }
}
