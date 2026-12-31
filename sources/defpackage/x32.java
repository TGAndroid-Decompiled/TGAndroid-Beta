package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class x32 extends mb9 {
    public yj4 H;
    public long I;
    public long J;
    public int K;
    public String M;
    public String N;
    public String O;
    public boolean W;
    public int X;
    public boolean Z;
    public final y32 b0;
    public final Context r;
    public s32 w;
    public ay1 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final bj4 L = new bj4(0, 0);
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public final ArrayList R = new ArrayList();
    public final SparseArray S = new SparseArray();
    public final ArrayList T = new ArrayList();
    public final HashMap U = new HashMap();
    public final ArrayList V = new ArrayList();
    public final ep Y = new ep((int[]) null);
    public final o1 a0 = new o1(this, (byte) 18);

    public x32(y32 y32Var, Context context) {
        this.b0 = y32Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(rb9 rb9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        if (i == 0) {
            return this.s.size();
        }
        int i2 = i - 1;
        ArrayList arrayList = this.T;
        int i3 = 1;
        if (i2 >= arrayList.size()) {
            return 1;
        }
        ArrayList arrayList2 = (ArrayList) this.U.get(arrayList.get(i2));
        if (arrayList2 == null) {
            return 0;
        }
        int size = arrayList2.size();
        if (i2 == 0 && this.s.isEmpty()) {
            i3 = 0;
        }
        return size + i3;
    }

    @Override
    public final Object O(int i, int i2) {
        ArrayList arrayList;
        int i3;
        if (i == 0) {
            if (i2 < this.s.size()) {
                return this.s.get(i2);
            }
            return null;
        }
        int i4 = i - 1;
        ArrayList arrayList2 = this.T;
        if (i4 < arrayList2.size() && (arrayList = (ArrayList) this.U.get(arrayList2.get(i4))) != null) {
            if (i4 == 0 && this.s.isEmpty()) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            int i5 = i2 - i3;
            if (i5 >= 0 && i5 < arrayList.size()) {
                return arrayList.get(i5);
            }
            return null;
        }
        return null;
    }

    @Override
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i == R() - 1) {
            return 3;
        }
        int i3 = i - 1;
        if (i3 < this.T.size()) {
            if ((i3 != 0 || !this.s.isEmpty()) && i2 == 0) {
                return 0;
            }
            return 4;
        }
        return 2;
    }

    @Override
    public final int R() {
        ArrayList arrayList = this.T;
        if (arrayList.isEmpty()) {
            return 2;
        }
        return arrayList.size() + (!this.Z ? 1 : 0) + 2;
    }

    @Override
    public final View T(int i, View view) {
        String e0;
        wue wueVar = this.b0.c;
        qa5 qa5Var = (qa5) view;
        if (qa5Var == null) {
            qa5Var = new qa5(this.r, wueVar);
            qa5Var.setBackgroundColor(ave.u0(ave.Y6, wueVar) & (-218103809));
        }
        if (i != 0 && (i != 1 || !this.s.isEmpty())) {
            int i2 = i - 1;
            ArrayList arrayList = this.T;
            if (i2 < arrayList.size()) {
                qa5Var.setAlpha(1.0f);
                ArrayList arrayList2 = (ArrayList) this.U.get((String) arrayList.get(i2));
                if (arrayList2 != null) {
                    z77 z77Var = (z77) arrayList2.get(0);
                    if (i2 == 0 && !this.s.isEmpty()) {
                        e0 = rf6.M0(2131749194, null);
                    } else {
                        e0 = rf6.e0(z77Var.k.date, false);
                    }
                    qa5Var.setText(e0);
                }
            }
            return view;
        }
        qa5Var.setAlpha(0.0f);
        return qa5Var;
    }

    @Override
    public final void W(int i, int i2, rc9 rc9Var) {
        String e0;
        boolean z;
        int i3 = i2;
        int i4 = rc9Var.f;
        View view = rc9Var.a;
        if (i4 != 2 && i4 != 3) {
            HashMap hashMap = this.U;
            ArrayList arrayList = this.T;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1 || i4 == 4) {
                    qia qiaVar = (qia) view;
                    if (i == 0) {
                        r32 r32Var = (r32) O(S(i3), Q(i3));
                        int i5 = r32Var.a;
                        if (i5 != 0) {
                            qiaVar.d(r32Var.b, r32Var.c, null, null, i5, false);
                        } else {
                            qiaVar.d(r32Var.b, r32Var.c, r32Var.d.toUpperCase().substring(0, Math.min(r32Var.d.length(), 4)), r32Var.e, 0, false);
                        }
                        File file = r32Var.f;
                        y32 y32Var = this.b0;
                        if (file != null) {
                            qiaVar.b(y32Var.j0.containsKey(file.toString()), !y32Var.m0);
                            return;
                        } else {
                            qiaVar.b(false, !y32Var.m0);
                            return;
                        }
                    }
                    int i6 = i - 1;
                    if (i6 != 0 || !this.s.isEmpty()) {
                        i3--;
                    }
                    ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i6));
                    if (arrayList2 != null) {
                        z77 z77Var = (z77) arrayList2.get(i3);
                        if (qiaVar.getMessage() != null && qiaVar.getMessage().j1() == z77Var.j1()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i3 != arrayList2.size() - 1 || (i6 == arrayList.size() - 1 && this.W)) {
                            z2 = true;
                        }
                        qiaVar.c(z77Var, z2);
                        qiaVar.getViewTreeObserver().addOnPreDrawListener(new w32(this, qiaVar, z77Var, z, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            int i7 = i - 1;
            ArrayList arrayList3 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList3 != null) {
                z77 z77Var2 = (z77) arrayList3.get(0);
                if (i7 == 0 && !this.s.isEmpty()) {
                    e0 = rf6.M0(2131749194, null);
                } else {
                    e0 = rf6.e0(z77Var2.k.date, false);
                }
                ((qa5) view).setText(e0);
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        y32 y32Var = this.b0;
        q32 q32Var = y32Var.P;
        m32 m32Var = y32Var.N;
        ay1 ay1Var = this.x;
        if (ay1Var != null) {
            pm.r(ay1Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (m32Var.getAdapter() != q32Var) {
                m32Var.setAdapter(q32Var);
            }
            f();
        } else {
            ay1 ay1Var2 = new ay1(this, str, (byte) 15);
            this.x = ay1Var2;
            pm.i3(ay1Var2, 300L);
        }
        if (!y32Var.o0 && q32Var.f.isEmpty()) {
            int i = 0;
            long j2 = 0;
            long j3 = 0;
            long j4 = 0;
            while (true) {
                ArrayList arrayList = this.V;
                if (i < arrayList.size()) {
                    yj4 yj4Var = (yj4) arrayList.get(i);
                    byte b = yj4Var.d;
                    if (b == 4) {
                        TLObject tLObject = yj4Var.f;
                        if (tLObject instanceof s8d) {
                            j = ((s8d) tLObject).id;
                        } else if (tLObject instanceof iqb) {
                            j = -((iqb) tLObject).id;
                        }
                        j2 = j;
                    } else if (b == 6) {
                        wj4 wj4Var = yj4Var.g;
                        j3 = wj4Var.b;
                        j4 = wj4Var.c;
                    }
                    i++;
                } else {
                    Z(j2, j3, j4, ak4.n3[2], str, z);
                    return;
                }
            }
        }
    }

    public final void Z(final long j, final long j2, final long j3, yj4 yj4Var, final String str, boolean z) {
        final boolean z2;
        boolean z3;
        long j4;
        y32 y32Var = this.b0;
        m32 m32Var = y32Var.N;
        l32 l32Var = y32Var.d0;
        Locale locale = Locale.ENGLISH;
        byte b = yj4Var.d;
        final String str2 = j + j2 + j3 + ((int) b) + str;
        String str3 = this.M;
        if (str3 != null && str3.equals(str2)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && z) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.H = yj4Var;
        this.y = j;
        this.I = j2;
        this.J = j3;
        s32 s32Var = this.w;
        if (s32Var != null) {
            pm.r(s32Var);
        }
        o1 o1Var = this.a0;
        pm.r(o1Var);
        if (z2 && z) {
            return;
        }
        ArrayList arrayList = this.Q;
        ArrayList arrayList2 = this.P;
        ArrayList arrayList3 = this.R;
        if (z3) {
            arrayList3.clear();
            this.T.clear();
            this.U.clear();
            this.W = true;
            l32Var.setVisibility(0);
            f();
            this.X++;
            if (m32Var.getPinnedHeader() != null) {
                m32Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.W = true;
        f();
        if (!z2) {
            o1Var.run();
            l32Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.X;
        this.X = i;
        final l5 a = l5.a(zhf.w0);
        ?? r0 = new Runnable() {
            @Override
            public final void run() {
                l5 l5Var;
                int i2;
                long j5;
                final ArrayList arrayList4;
                long j6;
                lee leeVar;
                l5 l5Var2 = a;
                int i3 = l5Var2.a;
                final x32 x32Var = x32.this;
                ArrayList arrayList5 = x32Var.R;
                final long j7 = j;
                int i4 = (j7 > 0L ? 1 : (j7 == 0L ? 0 : -1));
                final String str4 = str;
                final long j8 = j2;
                long j9 = j3;
                final boolean z4 = z2;
                if (i4 != 0) {
                    lee leeVar2 = new lee();
                    leeVar2.q = str4;
                    leeVar2.limit = 20;
                    leeVar2.filter = x32Var.H.e;
                    leeVar2.peer = gg7.w1(i3).n1(j7);
                    if (j8 > 0) {
                        leeVar2.min_date = (int) (j8 / 1000);
                    }
                    if (j9 > 0) {
                        leeVar2.max_date = (int) (j9 / 1000);
                    }
                    if (z4 && str4.equals(x32Var.N) && !arrayList5.isEmpty()) {
                        leeVar2.offset_id = ((z77) c50.g(1, arrayList5)).j1();
                    } else {
                        leeVar2.offset_id = 0;
                    }
                    l5Var = l5Var2;
                    arrayList4 = null;
                    leeVar = leeVar2;
                } else {
                    if (!TextUtils.isEmpty(str4)) {
                        ArrayList arrayList6 = new ArrayList();
                        j5 = j9;
                        l5Var = l5Var2;
                        i2 = 20;
                        wi7.c0(i3).R0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    } else {
                        l5Var = l5Var2;
                        i2 = 20;
                        j5 = j9;
                        arrayList4 = null;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.limit = i2;
                    tLMethod.q = str4;
                    tLMethod.filter = x32Var.H.e;
                    if (j8 > 0) {
                        tLMethod.min_date = (int) (j8 / 1000);
                    }
                    if (j5 > 0) {
                        tLMethod.max_date = (int) (j5 / 1000);
                    }
                    if (z4 && str4.equals(x32Var.N) && !arrayList5.isEmpty()) {
                        z77 z77Var = (z77) c50.g(1, arrayList5);
                        tLMethod.offset_id = z77Var.j1();
                        tLMethod.offset_rate = x32Var.K;
                        bnc bncVar = z77Var.k.peer_id;
                        long j10 = bncVar.channel_id;
                        if (j10 == 0) {
                            j10 = bncVar.chat_id;
                            if (j10 == 0) {
                                j6 = bncVar.user_id;
                                tLMethod.offset_peer = gg7.w1(i3).n1(j6);
                                leeVar = tLMethod;
                            }
                        }
                        j6 = -j10;
                        tLMethod.offset_peer = gg7.w1(i3).n1(j6);
                        leeVar = tLMethod;
                    } else {
                        tLMethod.offset_rate = 0;
                        tLMethod.offset_id = 0;
                        tLMethod.offset_peer = new TLObject();
                        leeVar = tLMethod;
                    }
                }
                x32Var.N = str4;
                x32Var.M = str2;
                final ArrayList arrayList7 = new ArrayList();
                ak4.K1(x32Var.N, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i5 = i;
                final l5 l5Var3 = l5Var;
                connectionsManager.sendRequest(leeVar, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, jxb jxbVar) {
                        ArrayList arrayList8 = new ArrayList();
                        l5 l5Var4 = l5Var3;
                        String str5 = str4;
                        if (jxbVar == null) {
                            pnd pndVar = (pnd) tLObject;
                            int size = pndVar.messages.size();
                            for (int i6 = 0; i6 < size; i6++) {
                                z77 z77Var2 = new z77(l5Var4.a, pndVar.messages.get(i6), false, true);
                                z77Var2.a6(str5, true);
                                arrayList8.add(z77Var2);
                            }
                        }
                        pm.h3(new ah1(x32.this, i5, jxbVar, tLObject, l5Var4, z4, str5, arrayList8, j7, j8, arrayList4, arrayList7));
                    }
                });
            }
        };
        this.w = r0;
        if (z2 && !arrayList3.isEmpty()) {
            j4 = 0;
        } else {
            j4 = 350;
        }
        pm.i3(r0, j4);
        y32Var.b0.setViewType(3);
    }

    public final void a0(java.util.ArrayList r12, java.util.ArrayList r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x32.a0(java.util.ArrayList, java.util.ArrayList, boolean):void");
    }

    @Override
    public final void f() {
        X(false);
        this.b0.l0();
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        qa5 qa5Var;
        View view;
        wue wueVar = this.b0.c;
        Context context = this.r;
        if (i != 0) {
            int i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        view = new View(context);
                        view.setTag(-33024);
                        return zo6.j(view, view, -1, -2);
                    }
                } else {
                    zm4 zm4Var = new zm4(context, wueVar);
                    zm4Var.setViewType(3);
                    zm4Var.setIsSingleCell(true);
                    qa5Var = zm4Var;
                }
            }
            if (i == 1) {
                i2 = 1;
            }
            qia qiaVar = new qia(i2, wueVar, context);
            qiaVar.setDrawDownloadIcon(false);
            view = qiaVar;
            return zo6.j(view, view, -1, -2);
        }
        qa5Var = new qa5(context, wueVar);
        view = qa5Var;
        return zo6.j(view, view, -1, -2);
    }
}
