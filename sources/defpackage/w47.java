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
public final class w47 extends sb9 implements jr7 {
    public Location A0;
    public ArrayList B0;
    public HashMap C0;
    public gl6 E;
    public String E0;
    public s47 F;
    public int F0;
    public String G;
    public qu6 G0;
    public u47 H;
    public ov1 H0;
    public u47 I;
    public final ysb I0;
    public ArrayList J;
    public ArrayList K;
    public final rda K0;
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
    public final b57 W;
    public gl6 X;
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
    public q14 o0;
    public boolean p0;
    public pk6 q0;
    public final long r;
    public String r0;
    public final boolean s;
    public String s0;
    public String t0;
    public int u0;
    public int v0;
    public TLRPC.ChatFull w;
    public boolean w0;
    public final l0a x;
    public TLRPC.User x0;
    public ArrayList y;
    public boolean y0;
    public p47 z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = bgc.t0;
    public boolean f0 = true;
    public boolean g0 = true;
    public boolean i0 = true;
    public boolean n0 = false;
    public final ArrayList D0 = new ArrayList();
    public final o47 J0 = new o47(this, new n47(this));
    public boolean M0 = false;
    public int N0 = -1;

    public w47(Context context, long j, long j2, b57 b57Var, ysb ysbVar, boolean z) {
        this.I0 = ysbVar;
        this.h = context;
        this.W = b57Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        l0a l0aVar = new l0a(true);
        this.x = l0aVar;
        l0aVar.a = new uh4(this, (byte) 20);
        rda rdaVar = (rda) new av0(nr7.f(this.f), this).b;
        rdaVar.b(nr7.X0);
        rdaVar.b(nr7.x0);
        this.K0 = rdaVar;
        rdaVar.b(nr7.Y1);
        rdaVar.b(nr7.Z1);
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
    public final boolean D(yc9 yc9Var) {
        if ((this.x0 == null || this.i0) && this.B0 == null) {
            return true;
        }
        return false;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.C0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (bgc.h(this.f).p() || !a87.W3(document)) {
                if (this.B0 == null) {
                    this.B0 = new ArrayList();
                    this.C0 = new HashMap();
                }
                this.B0.add(new v47(str, document));
                this.C0.put(str2, document);
                q14 q14Var = this.o0;
                if (q14Var != null) {
                    q14Var.a();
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
                if ((hashMap == null || !hashMap.containsKey(str2)) && (bgc.h(this.f).p() || !a87.W3(document))) {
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
                    this.B0.add(new v47(obj, document));
                    this.C0.put(str2, document);
                }
                i++;
                obj = obj;
            }
        }
    }

    public final void G() {
        ov1 ov1Var = this.H0;
        if (ov1Var != null && ov1Var.getParentActivity() != null) {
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
            v47 v47Var = (v47) this.B0.get(i);
            TLRPC.PhotoSize x = vd4.x(v47Var.a.thumbs, 90, false, null, false);
            if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
                vd4.H(this.f);
                if (!vd4.L(x, "webp", true, true).exists()) {
                    arrayList.add(vd4.s("webp", x));
                    vd4.H(this.f).X(jq5.c(x, v47Var.a), v47Var.b, "webp", 1, 1);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w47.J(int):java.lang.Object");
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
        return ((v47) this.B0.get(i)).b;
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
        o47 o47Var = this.J0;
        if (o47Var != null) {
            o47Var.o();
        }
        p47 p47Var = this.z0;
        if (p47Var != null) {
            gl.r(p47Var);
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
        w47 w47Var;
        ov1 ov1Var;
        TLRPC.Chat chat;
        this.u0 = 0;
        this.J0.o();
        b57 b57Var = this.W;
        if (user != null && user.bot && user.bot_inline_placeholder != null) {
            this.x0 = user;
            long j = user.id;
            if (j != this.T) {
                this.U = null;
                this.T = j;
            }
            ov1 ov1Var2 = this.H0;
            if (ov1Var2 != null && (chat = ov1Var2.e) != null) {
                boolean t = ae2.t(chat);
                this.i0 = t;
                if (!t) {
                    f();
                    b57Var.a(true);
                    return;
                }
            }
            if (this.x0.bot_inline_geo) {
                SharedPreferences sharedPreferences = fg7.s1(this.f).X3;
                if (!sharedPreferences.getBoolean("inlinegeo_" + this.x0.id, false) && (ov1Var = this.H0) != null && ov1Var.getParentActivity() != null) {
                    TLRPC.User user2 = this.x0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.H0.getParentActivity());
                    String M0 = ve6.M0(2131745143, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = ve6.M0(2131745144, null);
                    boolean[] zArr = new boolean[1];
                    w47Var = this;
                    alertDialog$Builder.j(ve6.M0(2131747550, null), new iv2(w47Var, zArr, user2, false, (byte) 19));
                    alertDialog$Builder.g(ve6.M0(2131752562, null), new xp6(w47Var, zArr, (byte) 8));
                    w47Var.H0.showDialog(hdVar, new ff(w47Var, zArr, (byte) 11));
                } else {
                    w47Var = this;
                    w47Var.G();
                }
            } else {
                w47Var = this;
            }
        } else {
            w47Var = this;
            w47Var.x0 = null;
            w47Var.U = null;
            w47Var.i0 = true;
        }
        if (w47Var.x0 == null) {
            w47Var.w0 = true;
            w47Var.U = null;
            return;
        }
        if (b57Var != null) {
            b57Var.b(true);
        }
        w47Var.T(true, w47Var.x0, w47Var.s0, "");
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.x0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.s0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.x0;
            b57 b57Var = this.W;
            if (user2 != null) {
                if (!this.i0 && str != null && str2 != null) {
                    return;
                }
                b57Var.a(false);
            }
            p47 p47Var = this.z0;
            if (p47Var != null) {
                gl.r(p47Var);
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
                if (b57Var != null) {
                    b57Var.b(false);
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
                if (b57Var != null) {
                    b57Var.b(false);
                    return;
                }
                return;
            }
            if (b57Var != null) {
                if (this.x0 != null) {
                    b57Var.b(true);
                } else if (str.equals("gif")) {
                    this.r0 = "gif";
                    b57Var.b(false);
                }
            }
            fg7 s1 = fg7.s1(this.f);
            vi7 a0 = vi7.a0(this.f);
            this.s0 = str2;
            p47 p47Var2 = new p47(this, str2, str, s1, a0);
            this.z0 = p47Var2;
            gl.e3(p47Var2, 400L);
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
                    yo8.z("_", str2, "_", sb);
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
                    vi7 a0 = vi7.a0(this.f);
                    m47 m47Var = new m47(this, str, z, user, str2, a0, sb2);
                    long j = user.id;
                    if (j != this.T) {
                        this.U = null;
                        this.T = j;
                    }
                    if (z) {
                        a0.N(sb2, m47Var);
                        return;
                    }
                    TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                    tL_messages_getInlineBotResults.bot = fg7.s1(this.f).q1(user);
                    tL_messages_getInlineBotResults.query = str;
                    tL_messages_getInlineBotResults.offset = str2;
                    if (user.bot_inline_geo && (location = this.A0) != null && location.getLatitude() != -1000.0d) {
                        tL_messages_getInlineBotResults.flags |= 1;
                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                        tL_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
                        tL_inputGeoPoint.lat = gl.c0(this.A0.getLatitude());
                        tL_messages_getInlineBotResults.geo_point._long = gl.c0(this.A0.getLongitude());
                    }
                    if (bh3.B(this.n)) {
                        tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        tL_messages_getInlineBotResults.peer = fg7.s1(this.f).j1(this.n);
                    }
                    this.v0 = ConnectionsManager.getInstance(this.f).sendRequest(tL_messages_getInlineBotResults, m47Var, 2);
                    return;
                }
                return;
            }
            this.s0 = null;
            return;
        }
        b57 b57Var = this.W;
        if (b57Var != null) {
            b57Var.b(false);
        }
    }

    public final void U(java.lang.CharSequence r27, int r28, java.util.ArrayList r29, boolean r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w47.U(java.lang.CharSequence, int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void V(TLRPC.ChatFull chatFull) {
        ov1 ov1Var;
        TLRPC.Chat chat;
        this.f = bgc.t0;
        this.w = chatFull;
        if (!this.i0 && this.x0 != null && (ov1Var = this.H0) != null && (chat = ov1Var.e) != null) {
            boolean t = ae2.t(chat);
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

    public final void W(gl6 gl6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || ogc.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.E = gl6Var;
        pk6 pk6Var = this.q0;
        if (pk6Var != null) {
            gl.r(pk6Var);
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
        qu6 qu6Var;
        boolean z = false;
        if (i != nr7.Y1 && i != nr7.Z1) {
            if (i == nr7.X0) {
                qu6 qu6Var2 = this.G0;
                if (qu6Var2 != null) {
                    gl.d3(qu6Var2);
                    this.G0 = null;
                    return;
                }
                return;
            } else if (i == nr7.x0 && ((Integer) objArr[0]).intValue() == 0 && (qu6Var = this.G0) != null) {
                gl.d3(qu6Var);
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
        kv6 kv6Var;
        String str;
        String str2;
        int i = this.N0;
        b57 b57Var = this.W;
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
                        if (!(obj instanceof q59)) {
                            if (obj != obj2 && ((!(obj instanceof v47) || !(obj2 instanceof v47) || ((v47) obj).a != ((v47) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof kv6) && (obj2 instanceof kv6) && (str = (kv6Var = (kv6) obj).b) != null) {
                                    kv6 kv6Var2 = (kv6) obj2;
                                    if (str.equals(kv6Var2.b) && (str2 = kv6Var.a) != null && str2.equals(kv6Var2.a)) {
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
            if (z && b57Var != null) {
                b57Var.c();
            }
            this.L0 = objArr;
            return;
        }
        if (b57Var != null) {
            this.N0 = K();
            b57Var.c();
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
    public final void t(yc9 yc9Var, int i) {
        int i2;
        String str;
        TLRPC.User user;
        Boolean bool;
        ov1 ov1Var;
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
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        if (i3 == 4) {
            u7b u7bVar = (u7b) view;
            if (i2 >= 0 && i2 < this.B0.size()) {
                v47 v47Var = (v47) this.B0.get(i2);
                TLRPC.Document document = v47Var.a;
                Object obj = v47Var.b;
                sp8 sp8Var = u7bVar.n;
                ne0 ne0Var = u7bVar.a;
                u7bVar.c = obj;
                boolean W3 = a87.W3(document);
                u7bVar.s = W3;
                if (W3) {
                    sp8Var.setColor(ctb.w0(null, ctb.d6, false));
                    sp8Var.I = true;
                    sp8Var.J = false;
                    sp8Var.invalidate();
                }
                TLRPC.PhotoSize x = vd4.x(document.thumbs, 90, false, null, false);
                ilb f2 = sq3.f(document, ctb.a7, 1.0f, u7bVar.w);
                if (a87.p(document)) {
                    if (f2 != null) {
                        ne0Var.o(jq5.b(document), "80_80", null, f2, u7bVar.c);
                        f = 1.0f;
                    } else if (x != null) {
                        f = 1.0f;
                        ne0Var.j(jq5.b(document), "80_80", jq5.c(x, document), null, 0, u7bVar.c);
                    } else {
                        f = 1.0f;
                        ne0Var.o(jq5.b(document), "80_80", null, null, u7bVar.c);
                    }
                } else {
                    f = 1.0f;
                    if (f2 != null) {
                        if (x != null) {
                            ne0Var.o(jq5.c(x, document), null, "webp", f2, u7bVar.c);
                        } else {
                            ne0Var.o(jq5.b(document), null, "webp", f2, u7bVar.c);
                        }
                    } else {
                        ne0Var.o(jq5.c(x, document), null, "webp", null, u7bVar.c);
                    }
                }
                u7bVar.b = document;
                Drawable background = u7bVar.getBackground();
                if (background != null) {
                    background.setAlpha(230);
                    aub.x(u7bVar, background, ctb.tf, null, PorterDuff.Mode.MULTIPLY);
                }
                if (u7bVar.s) {
                    u7bVar.r = true;
                } else {
                    u7bVar.r = false;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sp8Var.getLayoutParams();
                if (!bgc.h(bgc.t0).p()) {
                    int M = gl.M(24.0f);
                    layoutParams.width = M;
                    layoutParams.height = M;
                    layoutParams.gravity = 81;
                    layoutParams.rightMargin = 0;
                    layoutParams.bottomMargin = 0;
                    sp8Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                } else {
                    int M2 = gl.M(16.0f);
                    layoutParams.width = M2;
                    layoutParams.height = M2;
                    layoutParams.gravity = 85;
                    layoutParams.bottomMargin = gl.M(8.0f);
                    layoutParams.rightMargin = gl.M(8.0f);
                    sp8Var.setPadding(gl.M(f), gl.M(f), gl.M(f), gl.M(f));
                }
                sp8Var.setLocked(!bgc.h(bgc.t0).p());
                gl.U3(sp8Var, u7bVar.r, 0.9f, true, false);
                u7bVar.invalidate();
                u7bVar.setClearsInputField(true);
            }
        } else if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.H0.e;
            if (chat != null) {
                if (!ae2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(ve6.M0(2131749307, null));
                } else if (gl.C1(chat.banned_rights)) {
                    textView.setText(ve6.M0(2131753952, null));
                } else {
                    textView.setText(ve6.a0("AttachInlineRestricted", null, 2131753953, ve6.v(chat.banned_rights.until_date)));
                }
            }
        } else if (i3 == 5) {
            m59 m59Var = (m59) view;
            ArrayList arrayList = this.N;
            if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
                m59Var.a((q59) this.N.get(i2), this.M, false);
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
                        bu0 bu0Var = (bu0) view;
                        if (tL_inlineBotSwitchPM != null) {
                            str2 = tL_inlineBotSwitchPM.text;
                        } else {
                            str2 = this.V.text;
                        }
                        bu0Var.setText(str2);
                        return;
                    }
                    return;
                }
                if (z) {
                    i2--;
                }
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    zx2 zx2Var = (zx2) view;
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
                    zx2Var.e(botInlineResult, user2, z4, z2, z3, "gif".equals(this.r0));
                }
            } else if (i3 == 6) {
                u47 u47Var = (u47) view;
                int i4 = i2 + 2;
                if (i4 == 0) {
                    this.H = u47Var;
                } else {
                    this.I = u47Var;
                }
                TLRPC.Chat chat2 = this.m0;
                if (chat2 == null && (ov1Var = this.H0) != null) {
                    chat2 = ov1Var.e;
                }
                u47Var.a(i4, str3, chat2);
            } else if (i3 == 7) {
            } else {
                k47 k47Var = (k47) view;
                ArrayList arrayList3 = this.y;
                if (arrayList3 != null) {
                    TLObject tLObject = (TLObject) arrayList3.get(i2);
                    if (tLObject instanceof TLRPC.User) {
                        k47Var.setUser((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        k47Var.setChat((TLRPC.Chat) tLObject);
                    }
                } else {
                    ArrayList arrayList4 = this.J;
                    if (arrayList4 != null && i2 >= 0 && i2 < arrayList4.size()) {
                        k47Var.setText((String) this.J.get(i2));
                    } else {
                        ArrayList arrayList5 = this.O;
                        if (arrayList5 != null && i2 >= 0 && i2 < arrayList5.size()) {
                            k47Var.setEmojiSuggestion((kv6) this.O.get(i2));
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
                                wb wbVar = k47Var.b;
                                TextView textView2 = k47Var.c;
                                bc0 bc0Var = k47Var.d;
                                k47Var.a();
                                ne0 ne0Var2 = k47Var.a;
                                if (user != null) {
                                    ne0Var2.setVisibility(0);
                                    bc0Var.q(user);
                                    TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
                                        ne0Var2.g(user, bc0Var);
                                    } else {
                                        ne0Var2.setImageDrawable(bc0Var);
                                    }
                                } else {
                                    ne0Var2.setVisibility(4);
                                }
                                textView2.setVisibility(0);
                                if (booleanValue) {
                                    zn2 zn2Var = new zn2(2131231949, 0);
                                    zn2Var.a(ctb.A6);
                                    zn2Var.n = 1;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                                    spannableStringBuilder.append((CharSequence) " *");
                                    spannableStringBuilder.setSpan(zn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    wbVar.setText(spannableStringBuilder);
                                } else {
                                    wbVar.setText(str4);
                                }
                                textView2.setText(zw3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        }
                    }
                }
                k47Var.setDivider(false);
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        zx2 zx2Var;
        int i2;
        int v0;
        ysb ysbVar = this.I0;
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
                                    frameLayout.w = ysbVar;
                                    ne0 ne0Var = new ne0(context);
                                    frameLayout.a = ne0Var;
                                    ne0Var.setAspectFit(true);
                                    ne0Var.setLayerNum(1);
                                    frameLayout.addView(ne0Var, uxe.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                                    frameLayout.setFocusable(true);
                                    sp8 sp8Var = new sp8(1, null, context);
                                    frameLayout.n = sp8Var;
                                    sp8Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                                    sp8Var.setImageReceiver(ne0Var.getImageReceiver());
                                    frameLayout.addView(sp8Var, uxe.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                                    textView = frameLayout;
                                } else {
                                    View u72Var = new u72(context, (byte) 13);
                                    if (z) {
                                        v0 = ctb.p1(0.15f, -1);
                                    } else {
                                        v0 = ctb.v0(ctb.a7, ysbVar);
                                    }
                                    ColorDrawable colorDrawable = new ColorDrawable(v0);
                                    if (!z) {
                                        aub.x(u72Var, colorDrawable, ctb.a7, ysbVar, PorterDuff.Mode.SRC_IN);
                                    }
                                    co2 co2Var = new co2(colorDrawable, ctb.V0(context, 2131231235, ctb.v0(ctb.b7, ysbVar)), 0, 0);
                                    co2Var.x = true;
                                    u72Var.setBackground(co2Var);
                                    textView = u72Var;
                                }
                            } else {
                                zx2Var = new u47(ysbVar, context, z);
                            }
                        } else {
                            textView = new m59(ysbVar, context, false);
                        }
                    } else {
                        TextView textView2 = new TextView(context);
                        textView2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
                        textView2.setTextSize(1, 14.0f);
                        aub.X(textView2, ctb.z6, ysbVar);
                        textView = textView2;
                    }
                } else {
                    ?? frameLayout2 = new FrameLayout(context);
                    TextView textView3 = new TextView(context);
                    frameLayout2.a = textView3;
                    textView3.setTextSize(1, 15.0f);
                    aub.X(textView3, ctb.uf, null);
                    textView3.setTypeface(gl.o());
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setMaxLines(1);
                    if (ve6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView3.setGravity(i2);
                    if (!ve6.a0) {
                        i3 = 3;
                    }
                    frameLayout2.addView(textView3, uxe.d(-2, -2.0f, i3 | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    textView = frameLayout2;
                }
            } else {
                zx2 zx2Var2 = new zx2(context);
                zx2Var2.setDelegate(new l47(this));
                zx2Var = zx2Var2;
            }
            textView = zx2Var;
        } else {
            k47 k47Var = new k47(context, ysbVar);
            k47Var.setIsDarkTheme(false);
            textView = k47Var;
        }
        return new yc9(textView);
    }
}
