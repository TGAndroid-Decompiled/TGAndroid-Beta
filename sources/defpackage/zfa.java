package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.zip.Inflater;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zfa implements cw4, vt7, jmb, ki9 {
    public static zfa e;
    public static final String[] f = {"Connection", "Upgrade"};
    public static final String[] h = {"Upgrade", "websocket"};
    public static final String[] n = {"Sec-WebSocket-Version", "13"};
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public zfa(Typeface typeface, vk7 vk7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        this.d = typeface;
        this.a = vk7Var;
        this.c = new xk7(1024);
        int a = vk7Var.a(6);
        if (a != 0) {
            int i6 = a + vk7Var.a;
            i = vk7Var.b.getInt(vk7Var.b.getInt(i6) + i6);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = vk7Var.a(6);
        if (a2 != 0) {
            int i7 = a2 + vk7Var.a;
            i2 = vk7Var.b.getInt(vk7Var.b.getInt(i7) + i7);
        } else {
            i2 = 0;
        }
        for (int i8 = 0; i8 < i2; i8++) {
            yz3 yz3Var = new yz3(this, i8);
            uk7 b = yz3Var.b();
            int a3 = b.a(4);
            if (a3 != 0) {
                i3 = b.b.getInt(a3 + b.a);
            } else {
                i3 = 0;
            }
            Character.toChars(i3, (char[]) this.b, i8 << 1);
            uk7 b2 = yz3Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i9 = a4 + b2.a;
                i4 = b2.b.getInt(b2.b.getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            if (i4 > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                xk7 xk7Var = (xk7) this.c;
                uk7 b3 = yz3Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i10 = a5 + b3.a;
                    i5 = b3.b.getInt(b3.b.getInt(i10) + i10);
                } else {
                    i5 = 0;
                }
                xk7Var.a(yz3Var, 0, i5 - 1);
            } else {
                eg6.i("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    public static void E(long j, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            hashMap.remove(arrayList.get(i));
        }
    }

    public static synchronized zfa v() {
        zfa zfaVar;
        synchronized (zfa.class) {
            zfaVar = e;
            if (zfaVar == null) {
                zfaVar = new zfa((byte) 0);
                e = zfaVar;
            }
        }
        return zfaVar;
    }

    public final void A() {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (long[] jArr : ((LinkedHashMap) this.d).values()) {
            l(jArr, uptimeMillis);
        }
        this.d = new LinkedHashMap();
    }

    public final boolean B(h9 h9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(p(h9Var), new c77((Context) this.b, (lnb) menuItem));
    }

    public final boolean C(h9 h9Var, u67 u67Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        gnb p = p(h9Var);
        kta ktaVar = (kta) this.d;
        Menu menu = (Menu) ktaVar.get(u67Var);
        if (menu == null) {
            menu = new s77((Context) this.b, u67Var);
            ktaVar.put(u67Var, menu);
        }
        return callback.onCreateActionMode(p, menu);
    }

    public final pr3 D(String str) {
        if (str != null) {
            tr3 tr3Var = new tr3((ArrayList) this.a, (du5) this.c, (ArrayList) this.b);
            int i = 0;
            while (true) {
                int length = str.length();
                int i2 = i;
                while (true) {
                    if (i2 < length) {
                        char charAt = str.charAt(i2);
                        if (charAt == '\n' || charAt == '\r') {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 == -1) {
                    break;
                }
                tr3Var.i(str.substring(i, i2));
                i = i2 + 1;
                if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                    i = i2 + 2;
                }
            }
            if (str.length() > 0 && (i == 0 || i < str.length())) {
                tr3Var.i(str.substring(i));
            }
            tr3Var.f(tr3Var.n);
            cu5 X1 = tr3Var.j.X1(new et4(tr3Var.k, tr3Var.m, (byte) 4));
            for (y1 y1Var : tr3Var.o) {
                y1Var.g(X1);
            }
            pr3 pr3Var = (pr3) tr3Var.l.b;
            Iterator it = ((ArrayList) this.d).iterator();
            if (!it.hasNext()) {
                return pr3Var;
            }
            throw ez6.l(it);
        }
        i8d.i("input must not be null");
        return null;
    }

    public final java.lang.Object F(defpackage.cz2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zfa.F(cz2):java.lang.Object");
    }

    public final ai0 G(List list) {
        ai0 ai0Var;
        HashMap hashMap = (HashMap) this.c;
        ArrayList g = g(list);
        if (g.size() < 2) {
            return (ai0) sye.a(g, null);
        }
        Collections.sort(g, new va((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((ai0) g.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= g.size()) {
                break;
            }
            ai0 ai0Var2 = (ai0) g.get(i3);
            if (i2 != ai0Var2.c) {
                if (arrayList.size() == 1) {
                    return (ai0) g.get(0);
                }
            } else {
                arrayList.add(new Pair(ai0Var2.b, Integer.valueOf(ai0Var2.d)));
                i3++;
            }
        }
        ai0 ai0Var3 = (ai0) hashMap.get(arrayList);
        if (ai0Var3 == null) {
            List subList = g.subList(0, arrayList.size());
            int i4 = 0;
            for (int i5 = 0; i5 < subList.size(); i5++) {
                i4 += ((ai0) subList.get(i5)).d;
            }
            int nextInt = ((Random) this.d).nextInt(i4);
            int i6 = 0;
            while (true) {
                if (i < subList.size()) {
                    ai0Var = (ai0) subList.get(i);
                    i6 += ai0Var.d;
                    if (nextInt < i6) {
                        break;
                    }
                    i++;
                } else {
                    ai0Var = (ai0) sye.b(subList);
                    break;
                }
            }
            hashMap.put(arrayList, ai0Var);
            return ai0Var;
        }
        return ai0Var3;
    }

    public final synchronized void H(Exception exc) {
        CountDownLatch countDownLatch = (CountDownLatch) this.a;
        if (countDownLatch != null && ((ArrayList) this.b) != null) {
            if (((Exception) this.d) == null) {
                this.d = exc;
            }
            countDownLatch.countDown();
        } else {
            throw new IllegalStateException("Cannot set exception before awaiting!");
        }
    }

    public final Bundle I(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.c;
        if (bundle != null) {
            return (Bundle) hashMap.put(str, bundle);
        }
        return (Bundle) hashMap.remove(str);
    }

    public final synchronized void J(mva mvaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.a) != null && (arrayList = (ArrayList) this.b) != null) {
            if (((Socket) this.c) == null) {
                this.c = socket;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    mva mvaVar2 = (mva) obj;
                    if (mvaVar2 != mvaVar) {
                        mvaVar2.a(new InterruptedException());
                        mvaVar2.interrupt();
                    }
                }
            } else {
                try {
                    socket.close();
                } catch (IOException unused) {
                }
            }
            ((CountDownLatch) this.a).countDown();
        } else {
            throw new IllegalStateException("Cannot set socket before awaiting!");
        }
    }

    @Override
    public final void a() {
        io7 io7Var = (io7) this.c;
        if (((ut7) this.b) == null) {
            return;
        }
        zfa zfaVar = (zfa) this.d;
        if (zfaVar != null) {
            zfaVar.a();
            this.d = null;
        }
        int i = io7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            yt7 yt7Var = (yt7) this.a;
            ut7 ut7Var = (ut7) this.b;
            if (i2 >= 0 && i2 < io7Var.b) {
                yt7Var.n(ut7Var, io7Var.a[i2]);
            } else {
                eg6.g(io7Var.b - 1, to9.m(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        io7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final zfa b(int i) {
        if (((ut7) this.b) == null) {
            return this;
        }
        io7 io7Var = (io7) this.c;
        int i2 = io7Var.b + 1;
        int[] iArr = io7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            io7Var.a = iArr;
        }
        int i3 = io7Var.b;
        iArr[i3] = i;
        io7Var.b = i3 + 1;
        ((yt7) this.a).a((ut7) this.b, i);
        return this;
    }

    public final void c(ks4 ks4Var) {
        if (!((ArrayList) this.a).contains(ks4Var)) {
            synchronized (((ArrayList) this.a)) {
                ((ArrayList) this.a).add(ks4Var);
            }
            ks4Var.w = true;
            return;
        }
        ql4.h(ks4Var, "Fragment already added: ");
    }

    @Override
    public final void d() {
        ul.f3(new fi9((e) this.a, (Context) this.b, (nvb) this.c, (si9) this.d, (byte) 2), 200L);
    }

    public final zfa e(int i) {
        if (((ut7) this.b) == null) {
            return this;
        }
        zfa zfaVar = (zfa) this.d;
        if (zfaVar == null) {
            zfaVar = new zfa(yt7.e(), (ut7) this.b);
            this.d = zfaVar;
        }
        zfaVar.b(i);
        return this;
    }

    @Override
    public final void f() {
        ul.f3(new zy8((e) this.a, (si9) this.d, (byte) 29), 200L);
    }

    public final ArrayList g(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.a;
        E(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.b;
        E(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            ai0 ai0Var = (ai0) list.get(i);
            if (!hashMap.containsKey(ai0Var.b) && !hashMap2.containsKey(Integer.valueOf(ai0Var.c))) {
                arrayList.add(ai0Var);
            }
        }
        return arrayList;
    }

    public final u40 h() {
        j47 j47Var;
        boolean z;
        if (!((uzb) this.c).p() && (j47Var = (j47) this.d) != null) {
            if (((uzb) this.c).b(j47Var.a) != -1) {
                z = true;
            } else {
                z = false;
            }
            u4f.f(z);
        }
        return new u40(this);
    }

    public final java.lang.Object i(defpackage.cz2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zfa.i(cz2):java.lang.Object");
    }

    @Override
    public final void j() {
        e eVar = (e) this.a;
        eVar.showDialog(new tr8(eVar, 3, true));
    }

    @Override
    public final void k(Throwable th) {
        ((g47) this.d).c.remove((l17) this.a);
        h7f.a((po5) this.c);
    }

    public final void l(long[] jArr, long j) {
        long j2;
        if (j - jArr[3] >= 2000) {
            if (((HashSet) this.b).add(jArr[0] + ":" + jArr[1])) {
                long j3 = jArr[0];
                int i = (int) jArr[1];
                long j4 = jArr[3];
                int i2 = ((me) this.c).b;
                TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-j3));
                if (M0 != null && !M0.min) {
                    j2 = M0.access_hash;
                } else {
                    j2 = 0;
                }
                nd4 nd4Var = new nd4(j3, j2, i, "list_view", null, "chat_list", null, kd4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j4) / 1000)), Utilities.b.nextLong());
                nd4Var.i = Integer.valueOf((int) (j - j4));
                String i3 = kd4.i(i2);
                if (i3 != null) {
                    kd4.e.postRunnable(new dd4(i3, nd4Var, (byte) 0));
                }
            }
        }
    }

    public final ks4 m(String str) {
        cu4 cu4Var = (cu4) ((HashMap) this.b).get(str);
        if (cu4Var != null) {
            return cu4Var.c;
        }
        return null;
    }

    public final ks4 n(String str) {
        for (cu4 cu4Var : ((HashMap) this.b).values()) {
            if (cu4Var != null) {
                ks4 ks4Var = cu4Var.c;
                if (!str.equals(ks4Var.e)) {
                    ks4Var = ks4Var.M.c.n(str);
                }
                if (ks4Var != null) {
                    return ks4Var;
                }
            }
        }
        return null;
    }

    @Override
    public final zlb o(int i, int i2, byte[] bArr) {
        return to9.c(this, bArr, i2);
    }

    @Override
    public final void onSuccess(Object obj) {
        j17 j17Var = (j17) obj;
        po5 po5Var = (po5) this.c;
        m27 m27Var = (m27) this.b;
        g47 g47Var = (g47) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = g47Var.c;
        f27 f27Var = g47Var.b;
        l17 l17Var = (l17) this.a;
        copyOnWriteArraySet.remove(l17Var);
        boolean z = false;
        try {
            if (!m27Var.i()) {
                z37 z37Var = (z37) l17Var.e;
                z37Var.getClass();
                IBinder asBinder = z37Var.a.asBinder();
                j17Var.getClass();
                if (f27Var.Y(l17Var)) {
                    vnd.f("MediaSessionStub", "Controller " + l17Var + " has sent connection request multiple times");
                }
                f27Var.a(asBinder, l17Var, j17Var.a, j17Var.b);
                zz0 S = f27Var.S(l17Var);
                if (S == null) {
                    vnd.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    m27Var.t();
                    in8 in8Var = m27Var.t;
                    en8 en8Var = m27Var.s;
                    m27Var.t();
                    tm8 tm8Var = j17Var.b;
                    en8 a0 = g47Var.a0(g47Var.b0(en8Var));
                    if (f27Var.Y(l17Var)) {
                        uzb uzbVar = a0.j;
                        x9c x9cVar = a0.F;
                        f27Var.E0();
                        uu2 uu2Var = (uu2) ((ht) f27Var.c).get(l17Var);
                        if (uu2Var != null) {
                            uu2Var.h = uzbVar;
                            uu2Var.i = x9cVar;
                        }
                    }
                    MediaSession.Token token = ((u17) m27Var.h.p.b).c.b;
                    m27Var.t();
                    ys5 ys5Var = j17Var.c;
                    if (ys5Var == null) {
                        m27Var.t();
                        ys5Var = m27Var.y;
                    }
                    ys5 ys5Var2 = j17Var.d;
                    if (ys5Var2 == null) {
                        m27Var.t();
                        ys5Var2 = m27Var.z;
                    }
                    m27Var.t();
                    ys5 ys5Var3 = ys5Var;
                    ig9 ig9Var = m27Var.r;
                    ys5 ys5Var4 = ys5Var2;
                    nga ngaVar = j17Var.a;
                    tm8 q = in8Var.q();
                    Bundle bundle = new Bundle(m27Var.j.a.d);
                    Bundle bundle2 = j17Var.e;
                    if (bundle2 == null) {
                        m27Var.t();
                        bundle2 = m27Var.A;
                    }
                    xu2 xu2Var = new xu2(g47Var, ys5Var3, ys5Var4, ig9Var, ngaVar, tm8Var, q, bundle, bundle2, a0, token);
                    if (!m27Var.i()) {
                        try {
                            ((oo5) po5Var).a(S.d(), xu2Var.a(l17Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (z) {
                            if (!m27Var.x || !m27.j(l17Var)) {
                                m27Var.e.getClass();
                                return;
                            }
                            return;
                        }
                        h7f.a(po5Var);
                        return;
                    }
                }
            }
            h7f.a(po5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                h7f.a(po5Var);
            }
            throw th;
        }
    }

    public final gnb p(h9 h9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            gnb gnbVar = (gnb) arrayList.get(i);
            if (gnbVar != null && gnbVar.b == h9Var) {
                return gnbVar;
            }
        }
        gnb gnbVar2 = new gnb((Context) this.b, h9Var);
        arrayList.add(gnbVar2);
        return gnbVar2;
    }

    public final ArrayList q() {
        ArrayList arrayList = new ArrayList();
        for (cu4 cu4Var : ((HashMap) this.b).values()) {
            if (cu4Var != null) {
                arrayList.add(cu4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList r() {
        ArrayList arrayList = new ArrayList();
        for (cu4 cu4Var : ((HashMap) this.b).values()) {
            if (cu4Var != null) {
                arrayList.add(cu4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    @Override
    public final void s(byte[] bArr, int i, int i2, imb imbVar, ov2 ov2Var) {
        p63 p63Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        td8 td8Var = (td8) this.c;
        int[] iArr = td8Var.b;
        r48 r48Var = td8Var.a;
        r48 r48Var2 = (r48) this.b;
        r48 r48Var3 = (r48) this.a;
        r48Var3.L(i + i2, bArr);
        r48Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (dkc.R(r48Var3, r48Var2, inflater)) {
            r48Var3.L(r48Var2.c, r48Var2.a);
        }
        int i8 = 0;
        td8Var.d = 0;
        td8Var.e = 0;
        td8Var.f = 0;
        td8Var.g = 0;
        td8Var.h = 0;
        td8Var.i = 0;
        r48Var.K(0);
        td8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (r48Var3.a() >= 3) {
            int i9 = r48Var3.c;
            int A2 = r48Var3.A();
            int H = r48Var3.H();
            int i10 = r48Var3.b + H;
            if (i10 > i9) {
                r48Var3.N(i9);
                i3 = i8;
                p63Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                r48Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = r48Var3.A();
                                    char c2 = c;
                                    double A4 = r48Var3.A();
                                    double A5 = r48Var3.A() - 128;
                                    double A6 = r48Var3.A() - 128;
                                    iArr[A3] = (r48Var3.A() << 24) | (dkc.i((int) ((1.402d * A5) + A4), 0, 255) << 16) | (dkc.i((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | dkc.i((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    td8Var = td8Var;
                                }
                                td8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                r48Var3.O(3);
                                if ((r48Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = r48Var3.D()) >= 4) {
                                        td8Var.h = r48Var3.H();
                                        td8Var.i = r48Var3.H();
                                        r48Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = r48Var.b;
                                int i15 = r48Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    r48Var3.k(i14, min, r48Var.a);
                                    r48Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                td8Var.d = r48Var3.H();
                                td8Var.e = r48Var3.H();
                                r48Var3.O(11);
                                td8Var.f = r48Var3.H();
                                td8Var.g = r48Var3.H();
                                break;
                            }
                            break;
                    }
                    p63Var = null;
                    i3 = 0;
                } else {
                    if (td8Var.d != 0 && td8Var.e != 0 && td8Var.h != 0 && td8Var.i != 0 && (i4 = r48Var.c) != 0 && r48Var.b == i4 && td8Var.c) {
                        r48Var.N(0);
                        int i16 = td8Var.h * td8Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = r48Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = r48Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | r48Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[r48Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, td8Var.h, td8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = td8Var.d;
                        float f3 = td8Var.e;
                        p63Var = new p63(null, null, null, createBitmap, td8Var.g / f3, 0, 0, td8Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, td8Var.h / f2, td8Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        p63Var = null;
                    }
                    i3 = 0;
                    td8Var.d = 0;
                    td8Var.e = 0;
                    td8Var.f = 0;
                    td8Var.g = 0;
                    td8Var.h = 0;
                    td8Var.i = 0;
                    r48Var.K(0);
                    td8Var.c = false;
                }
                r48Var3.N(i10);
            }
            if (p63Var != null) {
                arrayList.add(p63Var);
            }
            i8 = i3;
        }
        ov2Var.accept(new s63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final List t() {
        ArrayList arrayList;
        if (((ArrayList) this.a).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.a)) {
            arrayList = new ArrayList((ArrayList) this.a);
        }
        return arrayList;
    }

    @Override
    public final int u() {
        return 2;
    }

    public final boolean w(Context context) {
        boolean z;
        if (((Boolean) this.c) == null) {
            if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            this.c = Boolean.valueOf(z);
        }
        if (!((Boolean) this.b).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.c).booleanValue();
    }

    public final boolean x(Context context) {
        boolean z;
        Boolean bool = (Boolean) this.b;
        if (bool == null) {
            if (context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0) {
                z = true;
            } else {
                z = false;
            }
            bool = Boolean.valueOf(z);
            this.b = bool;
        }
        if (!bool.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.b).booleanValue();
    }

    public final void y(cu4 cu4Var) {
        ks4 ks4Var = cu4Var.c;
        String str = ks4Var.e;
        HashMap hashMap = (HashMap) this.b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(ks4Var.e, cu4Var);
        if (pt4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + ks4Var);
        }
    }

    public final void z(cu4 cu4Var) {
        HashMap hashMap = (HashMap) this.b;
        ks4 ks4Var = cu4Var.c;
        if (ks4Var.T) {
            ((st4) this.d).f(ks4Var);
        }
        if (hashMap.get(ks4Var.e) == cu4Var && ((cu4) hashMap.put(ks4Var.e, null)) != null && pt4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + ks4Var);
        }
    }

    @Override
    public final void reset() {
    }

    public zfa(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public zfa(byte b) {
        switch (b) {
            case 3:
                Random random = new Random();
                this.c = new HashMap();
                this.d = random;
                this.a = new HashMap();
                this.b = new HashMap();
                return;
            case 6:
                this.a = new ArrayList();
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            case 12:
                this.a = new r48();
                this.b = new r48();
                this.c = new td8();
                return;
            default:
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = new ArrayDeque();
                return;
        }
    }

    public zfa(or4 or4Var) {
        this.a = or4Var;
        this.b = null;
        this.c = uzb.a;
        this.d = null;
    }

    public zfa(yt7 yt7Var, ut7 ut7Var) {
        ?? obj = new Object();
        obj.a = new int[16];
        this.c = obj;
        this.a = yt7Var;
        this.b = ut7Var;
    }
}
