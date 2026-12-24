package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.zip.Inflater;
import org.telegram.ui.ActionBar.e;
public final class xcd implements v79, cx4, uw7, frb, im9 {
    public static volatile xcd e;
    public static final b88 f = new Object();
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public xcd(Typeface typeface, tn7 tn7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        this.d = typeface;
        this.a = tn7Var;
        this.c = new vn7(1024);
        int a = tn7Var.a(6);
        if (a != 0) {
            int i6 = a + tn7Var.a;
            i = tn7Var.b.getInt(tn7Var.b.getInt(i6) + i6);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = tn7Var.a(6);
        if (a2 != 0) {
            int i7 = a2 + tn7Var.a;
            i2 = tn7Var.b.getInt(tn7Var.b.getInt(i7) + i7);
        } else {
            i2 = 0;
        }
        for (int i8 = 0; i8 < i2; i8++) {
            r04 r04Var = new r04(this, i8);
            sn7 b = r04Var.b();
            int a3 = b.a(4);
            if (a3 != 0) {
                i3 = b.b.getInt(a3 + b.a);
            } else {
                i3 = 0;
            }
            Character.toChars(i3, (char[]) this.b, i8 << 1);
            sn7 b2 = r04Var.b();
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
                vn7 vn7Var = (vn7) this.c;
                sn7 b3 = r04Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i10 = a5 + b3.a;
                    i5 = b3.b.getInt(b3.b.getInt(i10) + i10);
                } else {
                    i5 = 0;
                }
                vn7Var.a(r04Var, 0, i5 - 1);
            } else {
                vi6.i("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    @Override
    public final void a() {
        gr7 gr7Var = (gr7) this.c;
        if (((tw7) this.b) == null) {
            return;
        }
        xcd xcdVar = (xcd) this.d;
        if (xcdVar != null) {
            xcdVar.a();
            this.d = null;
        }
        int i = gr7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            xw7 xw7Var = (xw7) this.a;
            tw7 tw7Var = (tw7) this.b;
            if (i2 >= 0 && i2 < gr7Var.b) {
                xw7Var.n(tw7Var, gr7Var.a[i2]);
            } else {
                vi6.g(gr7Var.b - 1, nu9.m(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        gr7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final xcd b(int i) {
        if (((tw7) this.b) == null) {
            return this;
        }
        gr7 gr7Var = (gr7) this.c;
        int i2 = gr7Var.b + 1;
        int[] iArr = gr7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            gr7Var.a = iArr;
        }
        int i3 = gr7Var.b;
        iArr[i3] = i;
        gr7Var.b = i3 + 1;
        ((xw7) this.a).a((tw7) this.b, i);
        return this;
    }

    public final xcd c(int i) {
        if (((tw7) this.b) == null) {
            return this;
        }
        xcd xcdVar = (xcd) this.d;
        if (xcdVar == null) {
            xcdVar = new xcd(xw7.e(), (tw7) this.b);
            this.d = xcdVar;
        }
        xcdVar.b(i);
        return this;
    }

    @Override
    public final void d() {
        bm.h3(new dm9((e) this.a, (Context) this.b, (k0c) this.c, (ay9) this.d, (byte) 2), 200L);
    }

    public final void e(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.c;
        canvas.clipRect(0, 0, i, bm.M(14.66f));
        RectF rectF = bm.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, bm.M(14.66f));
        canvas.saveLayerAlpha(rectF, 255, 31);
        if (wi6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - bm.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            ji3 ji3Var = (ji3) arrayList.get(i2);
            M = vu8.C(4.0f, ji3Var.g, M);
            if (M < 0) {
                break;
            }
            if (wi6.a0) {
                canvas.translate(-ji3Var.g, 0.0f);
                ji3Var.a(canvas);
                canvas.translate(-bm.M(4.0f), 0.0f);
            } else {
                ji3Var.a(canvas);
                canvas.translate(bm.M(4.0f) + ji3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            ji3 ji3Var2 = (ji3) this.d;
            if (ji3Var2 == null || ji3Var2.a != size) {
                ?? obj = new Object();
                obj.a = size;
                dxb dxbVar = new dxb(nu9.k(size, "+"), 10.0f, bm.o());
                dxbVar.q((ii3) this.a);
                obj.c = dxbVar;
                int M2 = bm.M(9.32f);
                dxb dxbVar2 = obj.c;
                obj.g = M2 + ((int) dxbVar2.c);
                dxbVar2.h();
                int i3 = p0c.h8;
                obj.f = i3;
                obj.e = true;
                obj.d = p0c.v0(null, i3, false);
                this.d = obj;
                ji3Var2 = obj;
            }
            if (wi6.a0) {
                canvas.translate(-ji3Var2.g, 0.0f);
                ((ji3) this.d).a(canvas);
                canvas.translate(-bm.M(4.0f), 0.0f);
            } else {
                ji3Var2.a(canvas);
                canvas.translate(bm.M(4.0f) + ((ji3) this.d).g, 0.0f);
            }
        }
        canvas.restore();
    }

    public final void f(wcd wcdVar) {
        if (((wcd) this.b) != wcdVar) {
            return;
        }
        ucd ucdVar = (ucd) this.c;
        if (ucdVar != null) {
            bm.r(ucdVar);
            this.c = null;
        }
        ucd ucdVar2 = (ucd) this.d;
        if (ucdVar2 != null) {
            bm.r(ucdVar2);
            this.d = null;
        }
        synchronized (bdd.y) {
            bdd bddVar = bdd.A;
            if (bddVar != null) {
                bddVar.q();
                bdd.A = null;
            }
        }
        this.b = null;
        wcdVar.c.run(-1L);
        r();
    }

    @Override
    public final void g() {
        bm.h3(new yc9((e) this.a, (ay9) this.d, (byte) 8), 200L);
    }

    @Override
    public final Object mo8get() {
        return new an4((dm4) ((kx5) this.a).a, (hma) ((v79) this.b).mo8get(), (a03) ((kx5) this.c).a, (fma) ((v79) this.d).mo8get());
    }

    public final csb h(i9 i9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            csb csbVar = (csb) arrayList.get(i);
            if (csbVar != null && csbVar.b == i9Var) {
                return csbVar;
            }
        }
        csb csbVar2 = new csb((Context) this.b, i9Var);
        arrayList.add(csbVar2);
        return csbVar2;
    }

    public final boolean i() {
        return ((ArrayList) this.c).isEmpty();
    }

    public final boolean j(i9 i9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(h(i9Var), new x97((Context) this.b, (hsb) menuItem));
    }

    @Override
    public final vqb k(int i, int i2, byte[] bArr) {
        return nu9.c(this, bArr, i2);
    }

    @Override
    public final void l() {
        e eVar = (e) this.a;
        eVar.showDialog(new lv8(eVar, 3, true));
    }

    @Override
    public final void m(Throwable th) {
        ((c77) this.d).c.remove((g47) this.a);
        hdf.a((dr5) this.c);
    }

    @Override
    public final void n(byte[] bArr, int i, int i2, erb erbVar, cw2 cw2Var) {
        c73 c73Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        lh8 lh8Var = (lh8) this.c;
        int[] iArr = lh8Var.b;
        m88 m88Var = lh8Var.a;
        m88 m88Var2 = (m88) this.b;
        m88 m88Var3 = (m88) this.a;
        m88Var3.L(i + i2, bArr);
        m88Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (spc.R(m88Var3, m88Var2, inflater)) {
            m88Var3.L(m88Var2.c, m88Var2.a);
        }
        int i8 = 0;
        lh8Var.d = 0;
        lh8Var.e = 0;
        lh8Var.f = 0;
        lh8Var.g = 0;
        lh8Var.h = 0;
        lh8Var.i = 0;
        m88Var.K(0);
        lh8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (m88Var3.a() >= 3) {
            int i9 = m88Var3.c;
            int A2 = m88Var3.A();
            int H = m88Var3.H();
            int i10 = m88Var3.b + H;
            if (i10 > i9) {
                m88Var3.N(i9);
                i3 = i8;
                c73Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                m88Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = m88Var3.A();
                                    char c2 = c;
                                    double A4 = m88Var3.A();
                                    double A5 = m88Var3.A() - 128;
                                    double A6 = m88Var3.A() - 128;
                                    iArr[A3] = (m88Var3.A() << 24) | (spc.i((int) ((1.402d * A5) + A4), 0, 255) << 16) | (spc.i((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | spc.i((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    lh8Var = lh8Var;
                                }
                                lh8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                m88Var3.O(3);
                                if ((m88Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = m88Var3.D()) >= 4) {
                                        lh8Var.h = m88Var3.H();
                                        lh8Var.i = m88Var3.H();
                                        m88Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = m88Var.b;
                                int i15 = m88Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    m88Var3.k(i14, min, m88Var.a);
                                    m88Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                lh8Var.d = m88Var3.H();
                                lh8Var.e = m88Var3.H();
                                m88Var3.O(11);
                                lh8Var.f = m88Var3.H();
                                lh8Var.g = m88Var3.H();
                                break;
                            }
                            break;
                    }
                    c73Var = null;
                    i3 = 0;
                } else {
                    if (lh8Var.d != 0 && lh8Var.e != 0 && lh8Var.h != 0 && lh8Var.i != 0 && (i4 = m88Var.c) != 0 && m88Var.b == i4 && lh8Var.c) {
                        m88Var.N(0);
                        int i16 = lh8Var.h * lh8Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = m88Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = m88Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | m88Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[m88Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, lh8Var.h, lh8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = lh8Var.d;
                        float f3 = lh8Var.e;
                        c73Var = new c73(null, null, null, createBitmap, lh8Var.g / f3, 0, 0, lh8Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, lh8Var.h / f2, lh8Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        c73Var = null;
                    }
                    i3 = 0;
                    lh8Var.d = 0;
                    lh8Var.e = 0;
                    lh8Var.f = 0;
                    lh8Var.g = 0;
                    lh8Var.h = 0;
                    lh8Var.i = 0;
                    m88Var.K(0);
                    lh8Var.c = false;
                }
                m88Var3.N(i10);
            }
            if (c73Var != null) {
                arrayList.add(c73Var);
            }
            i8 = i3;
        }
        cw2Var.accept(new f73(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final int o() {
        return 2;
    }

    @Override
    public final void onSuccess(Object obj) {
        e47 e47Var = (e47) obj;
        dr5 dr5Var = (dr5) this.c;
        i57 i57Var = (i57) this.b;
        c77 c77Var = (c77) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = c77Var.c;
        b57 b57Var = c77Var.b;
        g47 g47Var = (g47) this.a;
        copyOnWriteArraySet.remove(g47Var);
        boolean z = false;
        try {
            if (!i57Var.i()) {
                v67 v67Var = (v67) g47Var.e;
                v67Var.getClass();
                IBinder asBinder = v67Var.a.asBinder();
                e47Var.getClass();
                if (b57Var.Z(g47Var)) {
                    rtd.f("MediaSessionStub", "Controller " + g47Var + " has sent connection request multiple times");
                }
                b57Var.a(asBinder, g47Var, e47Var.a, e47Var.b);
                a01 S = b57Var.S(g47Var);
                if (S == null) {
                    rtd.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    i57Var.t();
                    br8 br8Var = i57Var.t;
                    xq8 xq8Var = i57Var.s;
                    i57Var.t();
                    mq8 mq8Var = e47Var.b;
                    xq8 a0 = c77Var.a0(c77Var.b0(xq8Var));
                    if (b57Var.Z(g47Var)) {
                        y4c y4cVar = a0.j;
                        dfc dfcVar = a0.F;
                        b57Var.C0();
                        iv2 iv2Var = (iv2) ((pt) b57Var.c).get(g47Var);
                        if (iv2Var != null) {
                            iv2Var.h = y4cVar;
                            iv2Var.i = dfcVar;
                        }
                    }
                    MediaSession.Token token = ((q47) i57Var.h.p.b).c.b;
                    i57Var.t();
                    lv5 lv5Var = e47Var.c;
                    if (lv5Var == null) {
                        i57Var.t();
                        lv5Var = i57Var.y;
                    }
                    lv5 lv5Var2 = e47Var.d;
                    if (lv5Var2 == null) {
                        i57Var.t();
                        lv5Var2 = i57Var.z;
                    }
                    i57Var.t();
                    lv5 lv5Var3 = lv5Var;
                    gk9 gk9Var = i57Var.r;
                    lv5 lv5Var4 = lv5Var2;
                    mka mkaVar = e47Var.a;
                    mq8 q = br8Var.q();
                    Bundle bundle = new Bundle(i57Var.j.a.d);
                    Bundle bundle2 = e47Var.e;
                    if (bundle2 == null) {
                        i57Var.t();
                        bundle2 = i57Var.A;
                    }
                    lv2 lv2Var = new lv2(c77Var, lv5Var3, lv5Var4, gk9Var, mkaVar, mq8Var, q, bundle, bundle2, a0, token);
                    if (!i57Var.i()) {
                        try {
                            ((cr5) dr5Var).a(S.d(), lv2Var.a(g47Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (z) {
                            if (!i57Var.x || !i57.j(g47Var)) {
                                i57Var.e.getClass();
                                return;
                            }
                            return;
                        }
                        hdf.a(dr5Var);
                        return;
                    }
                }
            }
            hdf.a(dr5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                hdf.a(dr5Var);
            }
            throw th;
        }
    }

    public final boolean p(i9 i9Var, p97 p97Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        csb h = h(i9Var);
        nxa nxaVar = (nxa) this.d;
        Menu menu = (Menu) nxaVar.get(p97Var);
        if (menu == null) {
            menu = new na7((Context) this.b, p97Var);
            nxaVar.put(p97Var, menu);
        }
        return callback.onCreateActionMode(h, menu);
    }

    public final ls3 q(String str) {
        if (str != null) {
            ps3 ps3Var = new ps3((ArrayList) this.a, (qw5) this.c, (ArrayList) this.b);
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
                ps3Var.i(str.substring(i, i2));
                i = i2 + 1;
                if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                    i = i2 + 2;
                }
            }
            if (str.length() > 0 && (i == 0 || i < str.length())) {
                ps3Var.i(str.substring(i));
            }
            ps3Var.f(ps3Var.n);
            pw5 f1 = ps3Var.j.f1(new xq4(ps3Var.k, ps3Var.m, (byte) 5));
            for (y1 y1Var : ps3Var.o) {
                y1Var.g(f1);
            }
            ls3 ls3Var = (ls3) ps3Var.l.b;
            Iterator it = ((ArrayList) this.d).iterator();
            if (!it.hasNext()) {
                return ls3Var;
            }
            throw j47.l(it);
        }
        hed.f("input must not be null");
        return null;
    }

    public final void r() {
        boolean z;
        if (((wcd) this.b) == null) {
            wcd wcdVar = (wcd) ((ArrayDeque) this.a).pollFirst();
            this.b = wcdVar;
            if (wcdVar != null) {
                int i = 0;
                ucd ucdVar = new ucd(this, wcdVar, (byte) 0);
                this.c = ucdVar;
                bm.h3(ucdVar, 10000L);
                l89 l89Var = wcdVar.b;
                String str = l89Var.b;
                String str2 = l89Var.f;
                vcd vcdVar = new vcd(this, wcdVar);
                lp3 k = bdd.k(str);
                byte[] f2 = bdd.f(str2);
                if (k != null && f2 != null) {
                    try {
                        z = ndd.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        zf4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (bdd.y) {
                            bdd bddVar = bdd.A;
                            if (bddVar != null) {
                                bddVar.q();
                                bdd.A = null;
                            }
                            try {
                                bdd bddVar2 = new bdd(k, str2, f2);
                                bdd.A = bddVar2;
                                bddVar2.x = vcdVar;
                                ts tsVar = ts.f;
                                if (tsVar != null) {
                                    tsVar.d.add(bddVar2);
                                }
                                bddVar2.j.execute(new ycd(bddVar2, (byte) 1));
                                bm.g3(new ycd(bddVar2, (byte) 2));
                                i = bdd.A.i.getLocalPort();
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                                bdd bddVar3 = bdd.A;
                                if (bddVar3 != null) {
                                    bddVar3.q();
                                    bdd.A = null;
                                }
                            }
                        }
                    }
                }
                wcdVar.d = i;
                if (i == 0) {
                    f(wcdVar);
                }
            }
        }
    }

    public final synchronized void s(Exception exc) {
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

    public final synchronized void t(pza pzaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.a) != null && (arrayList = (ArrayList) this.b) != null) {
            if (((Socket) this.c) == null) {
                this.c = socket;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    pza pzaVar2 = (pza) obj;
                    if (pzaVar2 != pzaVar) {
                        pzaVar2.a(new InterruptedException());
                        pzaVar2.interrupt();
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
    public final void reset() {
    }

    public xcd(byte b) {
        switch (b) {
            case 12:
                this.a = new m88();
                this.b = new m88();
                this.c = new lh8();
                return;
            default:
                this.a = new ArrayDeque();
                return;
        }
    }

    public xcd(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public xcd(xw7 xw7Var, tw7 tw7Var) {
        ?? obj = new Object();
        obj.a = new int[16];
        this.c = obj;
        this.a = xw7Var;
        this.b = tw7Var;
    }
}
