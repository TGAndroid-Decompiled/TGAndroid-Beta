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
import org.telegram.tgnet.TLRPC;
public final class y62 extends jo9 {
    public eq4 H;
    public long I;
    public long J;
    public int K;
    public String M;
    public String N;
    public String O;
    public boolean W;
    public int X;
    public boolean Z;
    public final z62 b0;
    public final Context r;
    public t62 w;
    public v02 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final gp4 L = new gp4(0, 0);
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public final ArrayList R = new ArrayList();
    public final SparseArray S = new SparseArray();
    public final ArrayList T = new ArrayList();
    public final HashMap U = new HashMap();
    public final ArrayList V = new ArrayList();
    public final pp Y = new pp((int[]) null);
    public final o1 a0 = new o1(this, (byte) 17);

    public y62(z62 z62Var, Context context) {
        this.b0 = z62Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(oo9 oo9Var, float f, int[] iArr) {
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
        krd krdVar = this.b0.c;
        mh5 mh5Var = (mh5) view;
        if (mh5Var == null) {
            mh5Var = new mh5(this.r, krdVar);
            mh5Var.setBackgroundColor(ord.u0(ord.Y6, krdVar) & (-218103809));
        }
        if (i != 0 && (i != 1 || !this.s.isEmpty())) {
            int i2 = i - 1;
            ArrayList arrayList = this.T;
            if (i2 < arrayList.size()) {
                mh5Var.setAlpha(1.0f);
                ArrayList arrayList2 = (ArrayList) this.U.get((String) arrayList.get(i2));
                if (arrayList2 != null) {
                    vh7 vh7Var = (vh7) arrayList2.get(0);
                    if (i2 == 0 && !this.s.isEmpty()) {
                        e0 = qo6.M0(2131749194, null);
                    } else {
                        e0 = qo6.e0(vh7Var.k.date, false);
                    }
                    mh5Var.setText(e0);
                }
            }
            return view;
        }
        mh5Var.setAlpha(0.0f);
        return mh5Var;
    }

    @Override
    public final void W(int i, int i2, pp9 pp9Var) {
        String e0;
        boolean z;
        int i3 = i2;
        int i4 = pp9Var.f;
        View view = pp9Var.a;
        if (i4 != 2 && i4 != 3) {
            HashMap hashMap = this.U;
            ArrayList arrayList = this.T;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1 || i4 == 4) {
                    rxa rxaVar = (rxa) view;
                    if (i == 0) {
                        s62 s62Var = (s62) O(S(i3), Q(i3));
                        int i5 = s62Var.a;
                        if (i5 != 0) {
                            rxaVar.d(s62Var.b, s62Var.c, null, null, i5, false);
                        } else {
                            rxaVar.d(s62Var.b, s62Var.c, s62Var.d.toUpperCase().substring(0, Math.min(s62Var.d.length(), 4)), s62Var.e, 0, false);
                        }
                        File file = s62Var.f;
                        z62 z62Var = this.b0;
                        if (file != null) {
                            rxaVar.b(z62Var.j0.containsKey(file.toString()), !z62Var.m0);
                            return;
                        } else {
                            rxaVar.b(false, !z62Var.m0);
                            return;
                        }
                    }
                    int i6 = i - 1;
                    if (i6 != 0 || !this.s.isEmpty()) {
                        i3--;
                    }
                    ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i6));
                    if (arrayList2 != null) {
                        vh7 vh7Var = (vh7) arrayList2.get(i3);
                        if (rxaVar.getMessage() != null && rxaVar.getMessage().i1() == vh7Var.i1()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i3 != arrayList2.size() - 1 || (i6 == arrayList.size() - 1 && this.W)) {
                            z2 = true;
                        }
                        rxaVar.c(vh7Var, z2);
                        rxaVar.getViewTreeObserver().addOnPreDrawListener(new x62(this, rxaVar, vh7Var, z, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            int i7 = i - 1;
            ArrayList arrayList3 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList3 != null) {
                vh7 vh7Var2 = (vh7) arrayList3.get(0);
                if (i7 == 0 && !this.s.isEmpty()) {
                    e0 = qo6.M0(2131749194, null);
                } else {
                    e0 = qo6.e0(vh7Var2.k.date, false);
                }
                ((mh5) view).setText(e0);
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        z62 z62Var = this.b0;
        r62 r62Var = z62Var.P;
        n62 n62Var = z62Var.N;
        v02 v02Var = this.x;
        if (v02Var != null) {
            an.r(v02Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (n62Var.getAdapter() != r62Var) {
                n62Var.setAdapter(r62Var);
            }
            f();
        } else {
            v02 v02Var2 = new v02(this, str, (byte) 15);
            this.x = v02Var2;
            an.i3(v02Var2, 300L);
        }
        if (!z62Var.o0 && r62Var.f.isEmpty()) {
            int i = 0;
            long j2 = 0;
            long j3 = 0;
            long j4 = 0;
            while (true) {
                ArrayList arrayList = this.V;
                if (i < arrayList.size()) {
                    eq4 eq4Var = (eq4) arrayList.get(i);
                    byte b = eq4Var.d;
                    if (b == 4) {
                        TLObject tLObject = eq4Var.f;
                        if (tLObject instanceof TLRPC.User) {
                            j = ((TLRPC.User) tLObject).id;
                        } else if (tLObject instanceof TLRPC.Chat) {
                            j = -((TLRPC.Chat) tLObject).id;
                        }
                        j2 = j;
                    } else if (b == 6) {
                        cq4 cq4Var = eq4Var.g;
                        j3 = cq4Var.b;
                        j4 = cq4Var.c;
                    }
                    i++;
                } else {
                    Z(j2, j3, j4, gq4.n3[2], str, z);
                    return;
                }
            }
        }
    }

    public final void Z(final long j, final long j2, final long j3, eq4 eq4Var, final String str, boolean z) {
        final boolean z2;
        boolean z3;
        long j4;
        z62 z62Var = this.b0;
        n62 n62Var = z62Var.N;
        m62 m62Var = z62Var.d0;
        Locale locale = Locale.ENGLISH;
        byte b = eq4Var.d;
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
        this.H = eq4Var;
        this.y = j;
        this.I = j2;
        this.J = j3;
        t62 t62Var = this.w;
        if (t62Var != null) {
            an.r(t62Var);
        }
        o1 o1Var = this.a0;
        an.r(o1Var);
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
            m62Var.setVisibility(0);
            f();
            this.X++;
            if (n62Var.getPinnedHeader() != null) {
                n62Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.W = true;
        f();
        if (!z2) {
            o1Var.run();
            m62Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.X;
        this.X = i;
        final k5 a = k5.a(mfe.w0);
        ?? r0 = new Runnable() {
            @Override
            public final void run() {
                k5 k5Var;
                int i2;
                long j5;
                final ArrayList arrayList4;
                long j6;
                pad padVar;
                k5 k5Var2 = a;
                int i3 = k5Var2.a;
                final y62 y62Var = y62.this;
                ArrayList arrayList5 = y62Var.R;
                final long j7 = j;
                int i4 = (j7 > 0L ? 1 : (j7 == 0L ? 0 : -1));
                final String str4 = str;
                final long j8 = j2;
                long j9 = j3;
                final boolean z4 = z2;
                if (i4 != 0) {
                    pad padVar2 = new pad();
                    padVar2.q = str4;
                    padVar2.limit = 20;
                    padVar2.filter = y62Var.H.e;
                    padVar2.peer = kq7.w1(i3).n1(j7);
                    if (j8 > 0) {
                        padVar2.min_date = (int) (j8 / 1000);
                    }
                    if (j9 > 0) {
                        padVar2.max_date = (int) (j9 / 1000);
                    }
                    if (z4 && str4.equals(y62Var.N) && !arrayList5.isEmpty()) {
                        padVar2.offset_id = ((vh7) w50.g(1, arrayList5)).i1();
                    } else {
                        padVar2.offset_id = 0;
                    }
                    k5Var = k5Var2;
                    arrayList4 = null;
                    padVar = padVar2;
                } else {
                    if (!TextUtils.isEmpty(str4)) {
                        ArrayList arrayList6 = new ArrayList();
                        j5 = j9;
                        k5Var = k5Var2;
                        i2 = 20;
                        at7.b0(i3).Q0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    } else {
                        k5Var = k5Var2;
                        i2 = 20;
                        j5 = j9;
                        arrayList4 = null;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.limit = i2;
                    tLMethod.q = str4;
                    tLMethod.filter = y62Var.H.e;
                    if (j8 > 0) {
                        tLMethod.min_date = (int) (j8 / 1000);
                    }
                    if (j5 > 0) {
                        tLMethod.max_date = (int) (j5 / 1000);
                    }
                    if (z4 && str4.equals(y62Var.N) && !arrayList5.isEmpty()) {
                        vh7 vh7Var = (vh7) w50.g(1, arrayList5);
                        tLMethod.offset_id = vh7Var.i1();
                        tLMethod.offset_rate = y62Var.K;
                        TLRPC.Peer peer = vh7Var.k.peer_id;
                        long j10 = peer.channel_id;
                        if (j10 == 0) {
                            j10 = peer.chat_id;
                            if (j10 == 0) {
                                j6 = peer.user_id;
                                tLMethod.offset_peer = kq7.w1(i3).n1(j6);
                                padVar = tLMethod;
                            }
                        }
                        j6 = -j10;
                        tLMethod.offset_peer = kq7.w1(i3).n1(j6);
                        padVar = tLMethod;
                    } else {
                        tLMethod.offset_rate = 0;
                        tLMethod.offset_id = 0;
                        tLMethod.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        padVar = tLMethod;
                    }
                }
                y62Var.N = str4;
                y62Var.M = str2;
                final ArrayList arrayList7 = new ArrayList();
                gq4.K1(y62Var.N, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i5 = i;
                final k5 k5Var3 = k5Var;
                connectionsManager.sendRequest(padVar, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList8 = new ArrayList();
                        k5 k5Var4 = k5Var3;
                        String str5 = str4;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            int size = messages_messages.messages.size();
                            for (int i6 = 0; i6 < size; i6++) {
                                vh7 vh7Var2 = new vh7(k5Var4.a, messages_messages.messages.get(i6), false, true);
                                vh7Var2.Y5(str5, true);
                                arrayList8.add(vh7Var2);
                            }
                        }
                        an.h3(new bj1(y62.this, i5, tL_error, tLObject, k5Var4, z4, str5, arrayList8, j7, j8, arrayList4, arrayList7));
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
        an.i3(r0, j4);
        z62Var.b0.setViewType(3);
    }

    public final void a0(java.util.ArrayList r12, java.util.ArrayList r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y62.a0(java.util.ArrayList, java.util.ArrayList, boolean):void");
    }

    @Override
    public final void f() {
        X(false);
        this.b0.m0();
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        mh5 mh5Var;
        View view;
        krd krdVar = this.b0.c;
        Context context = this.r;
        if (i != 0) {
            int i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        view = new View(context);
                        view.setTag(-33024);
                        return qz6.h(view, view, -1, -2);
                    }
                } else {
                    it4 it4Var = new it4(context, krdVar);
                    it4Var.setViewType(3);
                    it4Var.setIsSingleCell(true);
                    mh5Var = it4Var;
                }
            }
            if (i == 1) {
                i2 = 1;
            }
            rxa rxaVar = new rxa(i2, krdVar, context);
            rxaVar.setDrawDownloadIcon(false);
            view = rxaVar;
            return qz6.h(view, view, -1, -2);
        }
        mh5Var = new mh5(context, krdVar);
        view = mh5Var;
        return qz6.h(view, view, -1, -2);
    }
}
