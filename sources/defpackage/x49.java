package defpackage;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class x49 implements ss7 {
    public static final LongSparseArray[] M = new LongSparseArray[4];
    public boolean H;
    public boolean I;
    public qvc L;
    public final int a;
    public final h59 b;
    public final v49 c;
    public boolean e;
    public rxb f;
    public long h;
    public int n;
    public pxb r;
    public long s;
    public qvc w;
    public int x;
    public boolean y;
    public byte d = 0;
    public final u49 J = new Runnable(this) {
        public final x49 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            x49 x49Var = this.b;
            switch (b) {
                case 0:
                    x49Var.p();
                    return;
                default:
                    x49Var.o();
                    return;
            }
        }
    };
    public final u49 K = new Runnable(this) {
        public final x49 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            x49 x49Var = this.b;
            switch (b) {
                case 0:
                    x49Var.p();
                    return;
                default:
                    x49Var.o();
                    return;
            }
        }
    };

    public x49(int i, h59 h59Var, v49 v49Var) {
        this.a = i;
        this.b = h59Var;
        this.c = v49Var;
    }

    public static LongSparseArray h(int i) {
        LongSparseArray[] longSparseArrayArr = M;
        if (longSparseArrayArr[i] == null) {
            longSparseArrayArr[i] = new LongSparseArray();
        }
        return longSparseArrayArr[i];
    }

    public static byte[] q(TLObject tLObject) {
        try {
            SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            return byteArray;
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    public final void a(qvc qvcVar) {
        ArrayList<qqc> arrayList;
        float f;
        this.L = qvcVar;
        boolean z = qvcVar instanceof yvc;
        boolean z2 = false;
        h59 h59Var = this.b;
        if (z) {
            fwc fwcVar = ((yvc) qvcVar).stargift;
            if (fwcVar instanceof nxc) {
                nxc nxcVar = (nxc) fwcVar;
                ArrayList arrayList2 = h59Var.z1;
                int i = 0;
                while (true) {
                    if (i < arrayList2.size()) {
                        if (((nxc) arrayList2.get(i)).id == nxcVar.id) {
                            break;
                        }
                        i++;
                    } else {
                        i = -1;
                        break;
                    }
                }
                if (i < 0) {
                    arrayList2.add(0, nxcVar);
                    i = 0;
                }
                e59 e59Var = h59Var.J;
                if (e59Var.a == 2 && e59Var.q == i) {
                    return;
                }
                h59Var.j2 = true;
                h59Var.M.clear();
                Runnable runnable = h59Var.i2;
                if (runnable != null) {
                    runnable.run();
                }
                h59Var.U7 = i;
                if (h59Var.k2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                h59Var.W7 = f;
                h59Var.X7 = 1.0f;
                h59Var.I0(h59Var.getWidth() / 2.0f, (h59Var.l() / 2.0f) + h59Var.m(), i);
                h59Var.j2 = false;
                return;
            }
        }
        if (qvcVar instanceof xvc) {
            xvc xvcVar = (xvc) qvcVar;
            int i2 = xvcVar.flags;
            if ((i2 & 1) != 0) {
                z2 = true;
            }
            int i3 = xvcVar.backdrop_id;
            if ((i2 & 2) != 0) {
                arrayList = xvcVar.emojis;
            } else {
                arrayList = null;
            }
            h59Var.e(i3, arrayList, z2);
            return;
        }
        h59Var.d(h59.O9);
    }

    public final void b() {
        this.w = null;
        pm.r(this.K);
        int i = this.a;
        LongSparseArray h = h(i);
        long j = this.c.f;
        w49 w49Var = (w49) h.get(j);
        if (w49Var != null && w49Var.b == 0) {
            h(i).remove(j);
        }
    }

    public final sxb c() {
        String string = f().getString("qrNoPaidToken", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        ?? tLObject = new TLObject();
        tLObject.token = string;
        tLObject.url = f().getString("qrNoPaidUrl", null);
        return tLObject;
    }

    public final String d(rxb rxbVar) {
        v49 v49Var = this.c;
        String str = v49Var.a;
        if (TextUtils.isEmpty(rxbVar.url) && str != null && !v49Var.d) {
            return str + "?free=" + rxbVar.token;
        } else if (TextUtils.isEmpty(rxbVar.url)) {
            return null;
        } else {
            return rxbVar.url;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lqb lqbVar;
        long j = this.c.f;
        if (i == ws7.m0) {
            r();
        } else if (i == ws7.G0) {
            if (((Long) objArr[0]).longValue() == j) {
                i(((t8d) objArr[1]).share_theme);
            }
        } else if (i == ws7.V && (lqbVar = (lqb) objArr[0]) != null && (-lqbVar.id) == j) {
            i(lqbVar.share_theme);
        }
    }

    public final h4c e() {
        v49 v49Var = this.c;
        if (v49Var.e) {
            return new TLObject();
        }
        h4c n1 = gg7.w1(this.a).n1(v49Var.f);
        if (n1 instanceof p4c) {
            return null;
        }
        return n1;
    }

    public final SharedPreferences f() {
        return gg7.w1(this.a).d4;
    }

    public final void g() {
        int i = this.a;
        gg7 w1 = gg7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            s8d b2 = w1.b2(Long.valueOf(j));
            if (b2 != null) {
                ws7.f(i).b(this, ws7.G0);
                w1.r3(0, b2, true);
                return;
            }
            return;
        }
        iqb O0 = w1.O0(Long.valueOf(-j));
        if (O0 == null) {
            return;
        }
        ws7.f(i).b(this, ws7.V);
        wi7.c0(i).J0(O0.id, gd2.T(O0), null, true, false, 0);
    }

    public final void i(qvc qvcVar) {
        long j = this.c.f;
        qvc qvcVar2 = qvcVar;
        if (!this.I) {
            if (qvcVar == null) {
                qvcVar2 = new TLObject();
            }
            int i = this.a;
            w49 w49Var = (w49) h(i).get(j);
            if (w49Var != null) {
                qvc qvcVar3 = w49Var.a;
                byte[] q = q(qvcVar2);
                byte[] q2 = q(qvcVar3);
                if (q != null && Arrays.equals(q, q2)) {
                    h(i).remove(j);
                } else if (w49Var.b != 0 && SystemClock.elapsedRealtime() - w49Var.b >= 10000) {
                    h(i).remove(j);
                } else {
                    k(w49Var.a);
                    return;
                }
            }
            if (!this.y) {
                qvc qvcVar4 = this.L;
                if (qvcVar4 == null) {
                    h59 h59Var = this.b;
                    h59Var.setInstantTheme(true);
                    a(qvcVar2);
                    h59Var.setInstantTheme(false);
                    return;
                }
                byte[] q3 = q(qvcVar2);
                byte[] q4 = q(qvcVar4);
                if (q3 != null && Arrays.equals(q3, q4)) {
                    return;
                }
                a(qvcVar2);
            }
        }
    }

    public final void j() {
        xvc xvcVar;
        this.y = true;
        boolean z = false;
        this.H = false;
        v49 v49Var = this.c;
        if (!v49Var.g) {
            return;
        }
        h59 h59Var = this.b;
        nxc themeGift = h59Var.getThemeGift();
        ArrayList<qqc> pickedEmoji = h59Var.getPickedEmoji();
        qvc qvcVar = null;
        r6 = null;
        r6 = null;
        y5c y5cVar = null;
        qvcVar = null;
        if (themeGift != null) {
            if (v49Var.e) {
                if (!TextUtils.isEmpty(themeGift.slug)) {
                    ?? tLObject = new TLObject();
                    tLObject.slug = themeGift.slug;
                    y5cVar = tLObject;
                }
            } else {
                long themeGiftSavedId = h59Var.getThemeGiftSavedId();
                h4c e = e();
                if (themeGiftSavedId != 0 && e != null) {
                    ?? tLObject2 = new TLObject();
                    tLObject2.peer = e;
                    tLObject2.saved_id = themeGiftSavedId;
                    y5cVar = tLObject2;
                }
            }
            if (y5cVar == null) {
                b();
                return;
            }
            ?? tLObject3 = new TLObject();
            tLObject3.stargift = y5cVar;
            ?? tLObject4 = new TLObject();
            tLObject4.stargift = themeGift;
            xvcVar = tLObject3;
            qvcVar = tLObject4;
        } else {
            int themeBackdropIndex = h59Var.getThemeBackdropIndex();
            if (themeBackdropIndex >= 0 && themeBackdropIndex != h59.O9) {
                z = true;
            }
            if (z) {
                if (k41.h == null) {
                    b();
                    this.H = true;
                    return;
                }
            } else if (pickedEmoji.isEmpty()) {
                xvcVar = new TLObject();
            }
            xvc xvcVar2 = new xvc();
            if (z) {
                xvcVar2.flags |= 1;
                xvcVar2.backdrop_id = k41.h[themeBackdropIndex];
            }
            if (!pickedEmoji.isEmpty()) {
                xvcVar2.flags |= 2;
                xvcVar2.emojis = pickedEmoji;
            }
            xvcVar = xvcVar2;
        }
        if (qvcVar == null) {
            qvcVar = xvcVar;
        }
        this.L = qvcVar;
        ?? obj = new Object();
        obj.a = qvcVar;
        h(this.a).put(v49Var.f, obj);
        k(this.L);
        this.w = xvcVar;
        u49 u49Var = this.K;
        pm.r(u49Var);
        pm.i3(u49Var, 700L);
    }

    public final void k(qvc qvcVar) {
        int i = this.a;
        gg7 w1 = gg7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            t8d c2 = w1.c2(j);
            if (c2 != null) {
                c2.share_theme = qvcVar;
                wi7.c0(i).r2(c2, false);
                return;
            }
            return;
        }
        lqb P0 = w1.P0(-j);
        if (P0 != null) {
            P0.share_theme = qvcVar;
            wi7.c0(i).U1(P0, false);
        }
    }

    public final void l() {
        this.I = true;
        int i = this.a;
        ws7.f(i).n(this, ws7.m0);
        ws7.f(i).n(this, ws7.G0);
        ws7.f(i).n(this, ws7.V);
        pm.r(this.J);
        pm.r(this.K);
        o();
        if (this.n != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.n, true);
            this.n = 0;
        }
    }

    public final void m() {
        this.s = SystemClock.elapsedRealtime();
        gg7 w1 = gg7.w1(this.a);
        i87 i87Var = new i87(this, (byte) 23);
        if (w1.U4) {
            return;
        }
        pxb pxbVar = w1.V4;
        if (pxbVar != null && pxbVar.expires > System.currentTimeMillis() / 1000) {
            i87Var.a(w1.V4);
            return;
        }
        w1.U4 = true;
        w1.getConnectionsManager().sendRequest(new ewd((byte) 21), new ec7(w1, i87Var, System.currentTimeMillis(), (byte) 9));
    }

    public final void n(boolean z, boolean z2) {
        int i = this.n;
        int i2 = this.a;
        if (i != 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.n, true);
        }
        ?? tLMethod = new TLMethod();
        tLMethod.revoke = z;
        tLMethod.temporary = z2;
        int sendRequestTyped = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new mc((byte) 0), new ze2(this, r6, z2, (byte) 2));
        this.n = sendRequestTyped;
        int[] iArr = {sendRequestTyped};
    }

    public final void o() {
        if (this.w != null) {
            ?? tLMethod = new TLMethod();
            h4c e = e();
            tLMethod.peer = e;
            tLMethod.theme = this.w;
            this.w = null;
            if (e == null) {
                return;
            }
            int i = this.x;
            int i2 = this.a;
            if (i != 0) {
                ConnectionsManager.getInstance(i2).cancelRequest(this.x, true);
            }
            LongSparseArray h = h(i2);
            v49 v49Var = this.c;
            w49 w49Var = (w49) h.get(v49Var.f);
            long j = v49Var.f;
            int i3 = this.a;
            int sendRequestTyped = ConnectionsManager.getInstance(i3).sendRequestTyped(tLMethod, new mc((byte) 0), new ii(this, r7, w49Var, i3, j));
            this.x = sendRequestTyped;
            int[] iArr = {sendRequestTyped};
        }
    }

    public final void p() {
        rxb rxbVar;
        u49 u49Var = this.J;
        pm.r(u49Var);
        if (this.I) {
            return;
        }
        if (this.d == 1 && this.n == 0 && (this.f == null || SystemClock.elapsedRealtime() - this.h >= 30000 || ((rxbVar = this.f) != null && rxbVar.expires != 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.f.expires - 5))) {
            n(false, true);
        }
        if (this.c.d && ((this.r == null || System.currentTimeMillis() / 1000 >= this.r.expires) && SystemClock.elapsedRealtime() - this.s >= 5000)) {
            m();
        }
        pm.i3(u49Var, 1000L);
    }

    public final void r() {
        long j;
        int i = this.a;
        qyb qybVar = uv2.r(i).b0;
        if (qybVar == null) {
            uv2.r(i).B();
            j = 0;
        } else {
            j = qybVar.noncontact_peers_paid_stars;
        }
        h59 h59Var = this.b;
        h59Var.setFeeStars(j);
        if (j > 0 && !this.e) {
            this.e = true;
            if (!this.c.d && this.d == 0 && f().getBoolean("qrNoPaidPermanent", false)) {
                this.d = (byte) 2;
                h59Var.z0 = true;
                h59Var.A0 = false;
                h59Var.F0 = 1.0f;
                h59Var.H0 = 1.0f;
                h59Var.G0 = 1.0f;
                h59Var.J0 = true;
                h59Var.K0 = 1.0f;
                h59Var.J2 = null;
                h59Var.K2 = -1;
                h59Var.t1(false);
                h59Var.invalidate();
                sxb c = c();
                this.f = c;
                if (c != null) {
                    h59Var.setFreeLink(d(c));
                }
                n(false, false);
            }
        }
    }
}
