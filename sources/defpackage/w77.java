package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class w77 extends cg9 implements nv7 {
    public Location A0;
    public ArrayList B0;
    public HashMap C0;
    public to6 E;
    public String E0;
    public s77 F;
    public int F0;
    public String G;
    public rx6 G0;
    public u77 H;
    public gw1 H0;
    public u77 I;
    public final yxb I0;
    public ArrayList J;
    public ArrayList K;
    public final o9d K0;
    public ArrayList L;
    public Object[] L0;
    public String M;
    public ArrayList N;
    public ArrayList O;
    public String[] P;
    public ArrayList Q;
    public ArrayList R;
    public ArrayList S;
    public long T;
    public TLRPC.TL_inlineBotSwitchPM U;
    public TLRPC.TL_inlineBotWebView V;
    public final b87 W;
    public to6 X;
    public int Y;
    public int Z;
    public String a0;
    public boolean b0;
    public boolean c0;
    public int d0;
    public ArrayList e0;
    public final Context h;
    public int h0;
    public int j0;
    public int k0;
    public boolean l0;
    public TLRPC.Chat m0;
    public long n;
    public h34 o0;
    public boolean p0;
    public tn6 q0;
    public final long r;
    public String r0;
    public final boolean s;
    public String s0;
    public String t0;
    public int u0;
    public int v0;
    public TLRPC.ChatFull w;
    public boolean w0;
    public final p4a x;
    public TLRPC.User x0;
    public ArrayList y;
    public boolean y0;
    public p77 z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = dlc.t0;
    public boolean f0 = true;
    public boolean g0 = true;
    public boolean i0 = true;
    public boolean n0 = false;
    public final ArrayList D0 = new ArrayList();
    public final o77 J0 = new o77(this, new n77(this));
    public boolean M0 = false;
    public int N0 = -1;

    public w77(Context context, long j, long j2, b87 b87Var, yxb yxbVar, boolean z) {
        this.I0 = yxbVar;
        this.h = context;
        this.W = b87Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        p4a p4aVar = new p4a(true);
        this.x = p4aVar;
        p4aVar.a = new wl4(this, (byte) 20);
        o9d o9dVar = (o9d) new xv0(rv7.f(this.f), this).b;
        o9dVar.b(rv7.Z0);
        o9dVar.b(rv7.z0);
        this.K0 = o9dVar;
        o9dVar.b(rv7.a2);
        o9dVar.b(rv7.b2);
    }

    public static boolean O(TLRPC.Document document, String str) {
        int size = document.attributes.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                String str2 = documentAttribute.alt;
                if (str2 == null || !str2.contains(str)) {
                    break;
                }
                return true;
            }
            i++;
        }
        return false;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if ((this.x0 == null || this.i0) && this.B0 == null) {
            return true;
        }
        return false;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.C0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (dlc.h(this.f).p() || !ab7.Y3(document)) {
                if (this.B0 == null) {
                    this.B0 = new ArrayList();
                    this.C0 = new HashMap();
                }
                this.B0.add(new v77(str, document));
                this.C0.put(str2, document);
                h34 h34Var = this.o0;
                if (h34Var != null) {
                    h34Var.a();
                }
            }
        }
    }

    public final void F(String str, ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            Object obj = str;
            while (i < size) {
                TLRPC.Document document = (TLRPC.Document) arrayList.get(i);
                String str2 = document.dc_id + "_" + document.id;
                HashMap hashMap = this.C0;
                if ((hashMap == null || !hashMap.containsKey(str2)) && (dlc.h(this.f).p() || !ab7.Y3(document))) {
                    int size2 = document.attributes.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size2) {
                            break;
                        }
                        TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i2);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            obj = documentAttribute.stickerset;
                            break;
                        }
                        i2++;
                    }
                    if (this.B0 == null) {
                        this.B0 = new ArrayList();
                        this.C0 = new HashMap();
                    }
                    this.B0.add(new v77(obj, document));
                    this.C0.put(str2, document);
                }
                i++;
                obj = obj;
            }
        }
    }

    public final void G() {
        gw1 gw1Var = this.H0;
        if (gw1Var != null && gw1Var.getParentActivity() != null) {
            if (this.H0.getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                this.H0.getParentActivity().requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                return;
            }
            TLRPC.User user = this.x0;
            if (user != null && user.bot_inline_geo) {
                this.J0.n();
            }
        }
    }

    public final void H() {
        if (this.B0 == null) {
            return;
        }
        ArrayList arrayList = this.D0;
        arrayList.clear();
        int min = Math.min(6, this.B0.size());
        for (int i = 0; i < min; i++) {
            v77 v77Var = (v77) this.B0.get(i);
            TLRPC.PhotoSize x = wf4.x(v77Var.a.thumbs, 90, false, null, false);
            if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
                wf4.H(this.f);
                if (!wf4.L(x, "webp", true, true).exists()) {
                    arrayList.add(wf4.s("webp", x));
                    wf4.H(this.f).X(st5.c(x, v77Var.a), v77Var.b, "webp", 1, 1);
                }
            }
        }
        arrayList.isEmpty();
    }

    public final TLRPC.TL_inlineBotSwitchPM I() {
        TLRPC.User user = this.x0;
        if (user != null && user.id != this.T) {
            return null;
        }
        return this.U;
    }

    public final java.lang.Object J(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w77.J(int):java.lang.Object");
    }

    public final int K() {
        int i;
        int size;
        int size2;
        int i2 = 1;
        if (this.x0 != null && !this.i0) {
            return 1;
        }
        int i3 = 0;
        if (this.G != null) {
            i = 2;
        } else {
            i = 0;
        }
        ArrayList arrayList = this.B0;
        if (arrayList != null) {
            size2 = arrayList.size();
        } else {
            ArrayList arrayList2 = this.S;
            if (arrayList2 != null) {
                int size3 = arrayList2.size();
                if (this.U == null && this.V == null) {
                    i2 = 0;
                }
                return size3 + i2 + i;
            }
            ArrayList arrayList3 = this.y;
            if (arrayList3 != null) {
                size2 = arrayList3.size();
            } else {
                ArrayList arrayList4 = this.J;
                if (arrayList4 != null) {
                    size2 = arrayList4.size();
                } else if (this.K == null && this.N == null) {
                    ArrayList arrayList5 = this.O;
                    if (arrayList5 != null) {
                        size2 = arrayList5.size();
                    } else {
                        return i;
                    }
                } else {
                    ArrayList arrayList6 = this.N;
                    if (arrayList6 == null) {
                        size = 0;
                    } else {
                        size = arrayList6.size();
                    }
                    ArrayList arrayList7 = this.K;
                    if (arrayList7 != null) {
                        i3 = arrayList7.size();
                    }
                    return size + i3 + i;
                }
            }
        }
        return size2 + i;
    }

    public final Object L(int i) {
        if (this.G != null) {
            if (i < 2) {
                return null;
            }
            i -= 2;
        }
        ArrayList arrayList = this.B0;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return null;
        }
        return ((v77) this.B0.get(i)).b;
    }

    public final int M(int i) {
        if (this.G != null) {
            if (i < 2) {
                return 0;
            }
            i -= 2;
        }
        if (this.S != null) {
            if (this.U != null || this.V != null) {
                return i - 1;
            }
            return i;
        }
        return i;
    }

    public final boolean N() {
        if (this.B0 != null) {
            return true;
        }
        return false;
    }

    public final void P() {
        o77 o77Var = this.J0;
        if (o77Var != null) {
            o77Var.o();
        }
        p77 p77Var = this.z0;
        if (p77Var != null) {
            bm.r(p77Var);
            this.z0 = null;
        }
        if (this.u0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.u0, true);
            this.u0 = 0;
        }
        if (this.v0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.v0, true);
            this.v0 = 0;
        }
        this.x0 = null;
        this.U = null;
        this.i0 = true;
        this.r0 = null;
        this.s0 = null;
        this.w0 = false;
        this.K0.a();
    }

    public final void Q() {
        TLRPC.User user = this.x0;
        if (user != null && user.bot_inline_geo) {
            Location location = new Location("network");
            this.A0 = location;
            location.setLatitude(-1000.0d);
            this.A0.setLongitude(-1000.0d);
            T(true, this.x0, this.s0, "");
        }
    }

    public final void R(TLRPC.User user) {
        w77 w77Var;
        gw1 gw1Var;
        TLRPC.Chat chat;
        this.u0 = 0;
        this.J0.o();
        b87 b87Var = this.W;
        if (user != null && user.bot && user.bot_inline_placeholder != null) {
            this.x0 = user;
            long j = user.id;
            if (j != this.T) {
                this.U = null;
                this.T = j;
            }
            gw1 gw1Var2 = this.H0;
            if (gw1Var2 != null && (chat = gw1Var2.e) != null) {
                boolean t = bf2.t(chat);
                this.i0 = t;
                if (!t) {
                    f();
                    b87Var.a(true);
                    return;
                }
            }
            if (this.x0.bot_inline_geo) {
                SharedPreferences sharedPreferences = lj7.s1(this.f).Z3;
                if (!sharedPreferences.getBoolean("inlinegeo_" + this.x0.id, false) && (gw1Var = this.H0) != null && gw1Var.getParentActivity() != null) {
                    TLRPC.User user2 = this.x0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.H0.getParentActivity());
                    String M0 = hi6.M0(2131745057, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = hi6.M0(2131745058, null);
                    boolean[] zArr = new boolean[1];
                    w77Var = this;
                    alertDialog$Builder.j(hi6.M0(2131747473, null), new ww2(w77Var, zArr, user2, false, (byte) 19));
                    alertDialog$Builder.g(hi6.M0(2131752564, null), new gt6(w77Var, zArr, (byte) 9));
                    w77Var.H0.showDialog(deVar, new bg(w77Var, zArr, (byte) 11));
                } else {
                    w77Var = this;
                    w77Var.G();
                }
            } else {
                w77Var = this;
            }
        } else {
            w77Var = this;
            w77Var.x0 = null;
            w77Var.U = null;
            w77Var.i0 = true;
        }
        if (w77Var.x0 == null) {
            w77Var.w0 = true;
            w77Var.U = null;
            return;
        }
        if (b87Var != null) {
            b87Var.b(true);
        }
        w77Var.T(true, w77Var.x0, w77Var.s0, "");
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.x0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.s0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.x0;
            b87 b87Var = this.W;
            if (user2 != null) {
                if (!this.i0 && str != null && str2 != null) {
                    return;
                }
                b87Var.a(false);
            }
            p77 p77Var = this.z0;
            if (p77Var != null) {
                bm.r(p77Var);
                this.z0 = null;
            }
            if (TextUtils.isEmpty(str) || ((str3 = this.r0) != null && !str3.equals(str))) {
                if (this.u0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.u0, true);
                    this.u0 = 0;
                }
                if (this.v0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.v0, true);
                    this.v0 = 0;
                }
                this.x0 = null;
                this.U = null;
                this.i0 = true;
                this.r0 = null;
                this.s0 = null;
                this.J0.o();
                this.w0 = false;
                if (b87Var != null) {
                    b87Var.b(false);
                }
                if (str == null || str.length() == 0) {
                    return;
                }
            }
            if (str2 == null) {
                if (this.v0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.v0, true);
                    this.v0 = 0;
                }
                this.s0 = null;
                if (b87Var != null) {
                    b87Var.b(false);
                    return;
                }
                return;
            }
            if (b87Var != null) {
                if (this.x0 != null) {
                    b87Var.b(true);
                } else if (str.equals("gif")) {
                    this.r0 = "gif";
                    b87Var.b(false);
                }
            }
            lj7 s1 = lj7.s1(this.f);
            zl7 a0 = zl7.a0(this.f);
            this.s0 = str2;
            p77 p77Var2 = new p77(this, str2, str, s1, a0);
            this.z0 = p77Var2;
            bm.g3(p77Var2, 400L);
        }
    }

    public final void T(boolean z, TLRPC.User user, String str, String str2) {
        Object obj;
        Location location;
        if (this.v0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.v0, true);
            this.v0 = 0;
        }
        if (this.i0 && this.d) {
            if (str != null && user != null) {
                if (!user.bot_inline_geo || this.A0 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.n);
                    sb.append("_");
                    sb.append(str);
                    ct8.A("_", str2, "_", sb);
                    sb.append(this.n);
                    sb.append("_");
                    sb.append(user.id);
                    sb.append("_");
                    if (user.bot_inline_geo && this.A0.getLatitude() != -1000.0d) {
                        obj = Double.valueOf(this.A0.getLongitude() + this.A0.getLatitude());
                    } else {
                        obj = "";
                    }
                    sb.append(obj);
                    String sb2 = sb.toString();
                    zl7 a0 = zl7.a0(this.f);
                    m77 m77Var = new m77(this, str, z, user, str2, a0, sb2);
                    long j = user.id;
                    if (j != this.T) {
                        this.U = null;
                        this.T = j;
                    }
                    if (z) {
                        a0.N(sb2, m77Var);
                        return;
                    }
                    TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                    tL_messages_getInlineBotResults.bot = lj7.s1(this.f).q1(user);
                    tL_messages_getInlineBotResults.query = str;
                    tL_messages_getInlineBotResults.offset = str2;
                    if (user.bot_inline_geo && (location = this.A0) != null && location.getLatitude() != -1000.0d) {
                        tL_messages_getInlineBotResults.flags |= 1;
                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                        tL_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
                        tL_inputGeoPoint.lat = bm.c0(this.A0.getLatitude());
                        tL_messages_getInlineBotResults.geo_point._long = bm.c0(this.A0.getLongitude());
                    }
                    if (si3.B(this.n)) {
                        tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        tL_messages_getInlineBotResults.peer = lj7.s1(this.f).j1(this.n);
                    }
                    this.v0 = ConnectionsManager.getInstance(this.f).sendRequest(tL_messages_getInlineBotResults, m77Var, 2);
                    return;
                }
                return;
            }
            this.s0 = null;
            return;
        }
        b87 b87Var = this.W;
        if (b87Var != null) {
            b87Var.b(false);
        }
    }

    public final void U(java.lang.CharSequence r29, int r30, java.util.ArrayList r31, boolean r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w77.U(java.lang.CharSequence, int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void V(TLRPC.ChatFull chatFull) {
        gw1 gw1Var;
        TLRPC.Chat chat;
        this.f = dlc.t0;
        this.w = chatFull;
        if (!this.i0 && this.x0 != null && (gw1Var = this.H0) != null && (chat = gw1Var.e) != null) {
            boolean t = bf2.t(chat);
            this.i0 = t;
            if (t) {
                this.y = null;
                f();
                this.W.a(false);
                R(this.x0);
            }
        }
        String str = this.a0;
        if (str != null) {
            U(str, this.d0, this.e0, this.c0, this.b0);
        }
    }

    public final void W(to6 to6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || rlc.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.E = to6Var;
        tn6 tn6Var = this.q0;
        if (tn6Var != null) {
            bm.r(tn6Var);
            this.q0 = null;
        }
        this.S = null;
        this.B0 = null;
        if (z) {
            f();
            this.W.a(!this.y.isEmpty());
        }
    }

    @Override
    public final int b() {
        int K = K();
        this.N0 = K;
        return K;
    }

    @Override
    public final int d(int i) {
        if (this.G != null) {
            if (i < 2) {
                return 6;
            }
            i -= 2;
        }
        if (this.B0 != null) {
            return 4;
        }
        if (this.x0 != null && !this.i0) {
            return 3;
        }
        if (this.S != null) {
            if (i == 0) {
                if (this.U != null || this.V != null) {
                    return 2;
                }
                return 1;
            }
            return 1;
        }
        ArrayList arrayList = this.N;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rx6 rx6Var;
        boolean z = false;
        if (i != rv7.a2 && i != rv7.b2) {
            if (i == rv7.Z0) {
                rx6 rx6Var2 = this.G0;
                if (rx6Var2 != null) {
                    bm.f3(rx6Var2);
                    this.G0 = null;
                    return;
                }
                return;
            } else if (i == rv7.z0 && ((Integer) objArr[0]).intValue() == 0 && (rx6Var = this.G0) != null) {
                bm.f3(rx6Var);
                this.G0 = null;
                return;
            } else {
                return;
            }
        }
        ArrayList arrayList = this.B0;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = this.D0;
            if (!arrayList2.isEmpty() && this.p0) {
                arrayList2.remove((String) objArr[0]);
                if (arrayList2.isEmpty()) {
                    if (K() > 0) {
                        z = true;
                    }
                    this.W.a(z);
                }
            }
        }
    }

    @Override
    public final void f() {
        boolean z;
        ly6 ly6Var;
        String str;
        String str2;
        int i = this.N0;
        b87 b87Var = this.W;
        int i2 = 0;
        if (i != -1 && this.L0 != null) {
            int K = K();
            this.N0 = K;
            if (i != K) {
                z = true;
            } else {
                z = false;
            }
            int min = Math.min(i, K);
            Object[] objArr = new Object[K];
            for (int i3 = 0; i3 < K; i3++) {
                objArr[i3] = J(i3);
            }
            while (i2 < min) {
                if (i2 >= 0) {
                    Object[] objArr2 = this.L0;
                    if (i2 < objArr2.length && i2 < K) {
                        Object obj = objArr2[i2];
                        Object obj2 = objArr[i2];
                        if (!(obj instanceof ca9)) {
                            if (obj != obj2 && ((!(obj instanceof v77) || !(obj2 instanceof v77) || ((v77) obj).a != ((v77) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof ly6) && (obj2 instanceof ly6) && (str = (ly6Var = (ly6) obj).b) != null) {
                                    ly6 ly6Var2 = (ly6) obj2;
                                    if (str.equals(ly6Var2.b) && (str2 = ly6Var.a) != null && str2.equals(ly6Var2.a)) {
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                }
                g(i2);
                z = true;
                i2++;
            }
            q(min, i - min);
            p(min, K - min);
            if (z && b87Var != null) {
                b87Var.c();
            }
            this.L0 = objArr;
            return;
        }
        if (b87Var != null) {
            this.N0 = K();
            b87Var.c();
        }
        super.f();
        int K2 = K();
        this.N0 = K2;
        this.L0 = new Object[K2];
        while (true) {
            Object[] objArr3 = this.L0;
            if (i2 < objArr3.length) {
                objArr3[i2] = J(i2);
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        int i2;
        String str;
        TLRPC.User user;
        Boolean bool;
        gw1 gw1Var;
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        float f;
        String str3 = this.G;
        if (str3 != null) {
            i2 = i - 2;
        } else {
            i2 = i;
        }
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        if (i3 == 4) {
            rcb rcbVar = (rcb) view;
            if (i2 >= 0 && i2 < this.B0.size()) {
                v77 v77Var = (v77) this.B0.get(i2);
                TLRPC.Document document = v77Var.a;
                Object obj = v77Var.b;
                wt8 wt8Var = rcbVar.n;
                mf0 mf0Var = rcbVar.a;
                rcbVar.c = obj;
                boolean Y3 = ab7.Y3(document);
                rcbVar.s = Y3;
                if (Y3) {
                    wt8Var.setColor(cyb.v0(null, cyb.X5, false));
                    wt8Var.I = true;
                    wt8Var.J = false;
                    wt8Var.invalidate();
                }
                TLRPC.PhotoSize x = wf4.x(document.thumbs, 90, false, null, false);
                hqb f2 = ks3.f(document, cyb.U6, 1.0f, rcbVar.w);
                if (ab7.p(document)) {
                    if (f2 != null) {
                        mf0Var.o(st5.b(document), "80_80", null, f2, rcbVar.c);
                        f = 1.0f;
                    } else if (x != null) {
                        f = 1.0f;
                        mf0Var.j(st5.b(document), "80_80", st5.c(x, document), null, 0, rcbVar.c);
                    } else {
                        f = 1.0f;
                        mf0Var.o(st5.b(document), "80_80", null, null, rcbVar.c);
                    }
                } else {
                    f = 1.0f;
                    if (f2 != null) {
                        if (x != null) {
                            mf0Var.o(st5.c(x, document), null, "webp", f2, rcbVar.c);
                        } else {
                            mf0Var.o(st5.b(document), null, "webp", f2, rcbVar.c);
                        }
                    } else {
                        mf0Var.o(st5.c(x, document), null, "webp", null, rcbVar.c);
                    }
                }
                rcbVar.b = document;
                Drawable background = rcbVar.getBackground();
                if (background != null) {
                    background.setAlpha(230);
                    ezb.x(rcbVar, background, cyb.nf, null, PorterDuff.Mode.MULTIPLY);
                }
                if (rcbVar.s) {
                    rcbVar.r = true;
                } else {
                    rcbVar.r = false;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wt8Var.getLayoutParams();
                if (!dlc.h(dlc.t0).p()) {
                    int M = bm.M(24.0f);
                    layoutParams.width = M;
                    layoutParams.height = M;
                    layoutParams.gravity = 81;
                    layoutParams.rightMargin = 0;
                    layoutParams.bottomMargin = 0;
                    wt8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                } else {
                    int M2 = bm.M(16.0f);
                    layoutParams.width = M2;
                    layoutParams.height = M2;
                    layoutParams.gravity = 85;
                    layoutParams.bottomMargin = bm.M(8.0f);
                    layoutParams.rightMargin = bm.M(8.0f);
                    wt8Var.setPadding(bm.M(f), bm.M(f), bm.M(f), bm.M(f));
                }
                wt8Var.setLocked(!dlc.h(dlc.t0).p());
                bm.W3(wt8Var, rcbVar.r, 0.9f, true, false);
                rcbVar.invalidate();
                rcbVar.setClearsInputField(true);
            }
        } else if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.H0.e;
            if (chat != null) {
                if (!bf2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(hi6.M0(2131749282, null));
                } else if (bm.E1(chat.banned_rights)) {
                    textView.setText(hi6.M0(2131753952, null));
                } else {
                    textView.setText(hi6.a0("AttachInlineRestricted", null, 2131753953, hi6.v(chat.banned_rights.until_date)));
                }
            }
        } else if (i3 == 5) {
            y99 y99Var = (y99) view;
            ArrayList arrayList = this.N;
            if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
                y99Var.a((ca9) this.N.get(i2), this.M, false);
            }
        } else {
            ArrayList arrayList2 = this.S;
            if (arrayList2 != null) {
                TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = this.U;
                if (tL_inlineBotSwitchPM == null && this.V == null) {
                    z = false;
                } else {
                    z = true;
                }
                if (i3 == 2) {
                    if (z) {
                        yu0 yu0Var = (yu0) view;
                        if (tL_inlineBotSwitchPM != null) {
                            str2 = tL_inlineBotSwitchPM.text;
                        } else {
                            str2 = this.V.text;
                        }
                        yu0Var.setText(str2);
                        return;
                    }
                    return;
                }
                if (z) {
                    i2--;
                }
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    mz2 mz2Var = (mz2) view;
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) this.S.get(i2);
                    TLRPC.User user2 = this.x0;
                    boolean z4 = this.y0;
                    if (i2 != this.S.size() - 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z && i2 == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    mz2Var.e(botInlineResult, user2, z4, z2, z3, "gif".equals(this.r0));
                }
            } else if (i3 == 6) {
                u77 u77Var = (u77) view;
                int i4 = i2 + 2;
                if (i4 == 0) {
                    this.H = u77Var;
                } else {
                    this.I = u77Var;
                }
                TLRPC.Chat chat2 = this.m0;
                if (chat2 == null && (gw1Var = this.H0) != null) {
                    chat2 = gw1Var.e;
                }
                u77Var.a(i4, str3, chat2);
            } else if (i3 == 7) {
            } else {
                k77 k77Var = (k77) view;
                ArrayList arrayList3 = this.y;
                if (arrayList3 != null) {
                    TLObject tLObject = (TLObject) arrayList3.get(i2);
                    if (tLObject instanceof TLRPC.User) {
                        k77Var.setUser((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        k77Var.setChat((TLRPC.Chat) tLObject);
                    }
                } else {
                    ArrayList arrayList4 = this.J;
                    if (arrayList4 != null && i2 >= 0 && i2 < arrayList4.size()) {
                        k77Var.setText((String) this.J.get(i2));
                    } else {
                        ArrayList arrayList5 = this.O;
                        if (arrayList5 != null && i2 >= 0 && i2 < arrayList5.size()) {
                            k77Var.setEmojiSuggestion((ly6) this.O.get(i2));
                        } else {
                            ArrayList arrayList6 = this.K;
                            if (arrayList6 != null && i2 >= 0 && i2 < arrayList6.size()) {
                                ArrayList arrayList7 = this.L;
                                if (arrayList7 != null && i2 >= 0 && i2 < arrayList7.size()) {
                                    str = (String) this.L.get(i2);
                                } else {
                                    str = null;
                                }
                                ArrayList arrayList8 = this.Q;
                                if (arrayList8 != null && i2 >= 0 && i2 < arrayList8.size()) {
                                    user = (TLRPC.User) this.Q.get(i2);
                                } else {
                                    user = null;
                                }
                                ArrayList arrayList9 = this.R;
                                if (arrayList9 != null && i2 >= 0 && i2 < arrayList9.size()) {
                                    bool = (Boolean) this.R.get(i2);
                                } else {
                                    bool = null;
                                }
                                boolean booleanValue = bool.booleanValue();
                                String str4 = (String) this.K.get(i2);
                                ac acVar = k77Var.b;
                                TextView textView2 = k77Var.c;
                                ad0 ad0Var = k77Var.d;
                                k77Var.a();
                                mf0 mf0Var2 = k77Var.a;
                                if (user != null) {
                                    mf0Var2.setVisibility(0);
                                    ad0Var.q(user);
                                    TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
                                        mf0Var2.g(user, ad0Var);
                                    } else {
                                        mf0Var2.setImageDrawable(ad0Var);
                                    }
                                } else {
                                    mf0Var2.setVisibility(4);
                                }
                                textView2.setVisibility(0);
                                if (booleanValue) {
                                    ip2 ip2Var = new ip2(2131231950, 0);
                                    ip2Var.a(cyb.u6);
                                    ip2Var.n = 1;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                                    spannableStringBuilder.append((CharSequence) " *");
                                    spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    acVar.setText(spannableStringBuilder);
                                } else {
                                    acVar.setText(str4);
                                }
                                textView2.setText(qy3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        }
                    }
                }
                k77Var.setDivider(false);
            }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        mz2 mz2Var;
        int i2;
        int u0;
        yxb yxbVar = this.I0;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                int i3 = 5;
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            boolean z = this.s;
                            if (i != 6) {
                                if (i != 7) {
                                    ?? frameLayout = new FrameLayout(context);
                                    frameLayout.w = yxbVar;
                                    mf0 mf0Var = new mf0(context);
                                    frameLayout.a = mf0Var;
                                    mf0Var.setAspectFit(true);
                                    mf0Var.setLayerNum(1);
                                    frameLayout.addView(mf0Var, h3f.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                                    frameLayout.setFocusable(true);
                                    wt8 wt8Var = new wt8(1, null, context);
                                    frameLayout.n = wt8Var;
                                    wt8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                                    wt8Var.setImageReceiver(mf0Var.getImageReceiver());
                                    frameLayout.addView(wt8Var, h3f.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                                    textView = frameLayout;
                                } else {
                                    View n82Var = new n82(context, (byte) 13);
                                    if (z) {
                                        u0 = cyb.p1(0.15f, -1);
                                    } else {
                                        u0 = cyb.u0(cyb.U6, yxbVar);
                                    }
                                    ColorDrawable colorDrawable = new ColorDrawable(u0);
                                    if (!z) {
                                        ezb.x(n82Var, colorDrawable, cyb.U6, yxbVar, PorterDuff.Mode.SRC_IN);
                                    }
                                    lp2 lp2Var = new lp2(colorDrawable, cyb.V0(context, 2131231235, cyb.u0(cyb.V6, yxbVar)), 0, 0);
                                    lp2Var.x = true;
                                    n82Var.setBackground(lp2Var);
                                    textView = n82Var;
                                }
                            } else {
                                mz2Var = new u77(yxbVar, context, z);
                            }
                        } else {
                            textView = new y99(yxbVar, context, false);
                        }
                    } else {
                        TextView textView2 = new TextView(context);
                        textView2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                        textView2.setTextSize(1, 14.0f);
                        ezb.X(textView2, cyb.t6, yxbVar);
                        textView = textView2;
                    }
                } else {
                    ?? frameLayout2 = new FrameLayout(context);
                    TextView textView3 = new TextView(context);
                    frameLayout2.a = textView3;
                    textView3.setTextSize(1, 15.0f);
                    ezb.X(textView3, cyb.of, null);
                    textView3.setTypeface(bm.o());
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setMaxLines(1);
                    if (hi6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView3.setGravity(i2);
                    if (!hi6.a0) {
                        i3 = 3;
                    }
                    frameLayout2.addView(textView3, h3f.d(-2, -2.0f, i3 | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    textView = frameLayout2;
                }
            } else {
                mz2 mz2Var2 = new mz2(context);
                mz2Var2.setDelegate(new l77(this));
                mz2Var = mz2Var2;
            }
            textView = mz2Var;
        } else {
            k77 k77Var = new k77(context, yxbVar);
            k77Var.setIsDarkTheme(false);
            textView = k77Var;
        }
        return new eh9(textView);
    }
}
