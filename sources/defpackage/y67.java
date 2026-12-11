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
public final class y67 extends xe9 implements nu7 {
    public Location A0;
    public ArrayList B0;
    public HashMap C0;
    public vn6 E;
    public String E0;
    public u67 F;
    public int F0;
    public String G;
    public tw6 G0;
    public w67 H;
    public hw1 H0;
    public w67 I;
    public final ewb I0;
    public ArrayList J;
    public ArrayList K;
    public final k7d K0;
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
    public final d77 W;
    public vn6 X;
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
    public r24 o0;
    public boolean p0;
    public vm6 q0;
    public final long r;
    public String r0;
    public final boolean s;
    public String s0;
    public String t0;
    public int u0;
    public int v0;
    public TLRPC.ChatFull w;
    public boolean w0;
    public final g3a x;
    public TLRPC.User x0;
    public ArrayList y;
    public boolean y0;
    public r67 z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = djc.t0;
    public boolean f0 = true;
    public boolean g0 = true;
    public boolean i0 = true;
    public boolean n0 = false;
    public final ArrayList D0 = new ArrayList();
    public final q67 J0 = new q67(this, new p67(this));
    public boolean M0 = false;
    public int N0 = -1;

    public y67(Context context, long j, long j2, d77 d77Var, ewb ewbVar, boolean z) {
        this.I0 = ewbVar;
        this.h = context;
        this.W = d77Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        g3a g3aVar = new g3a(true);
        this.x = g3aVar;
        g3aVar.a = new dd3(this, (byte) 24);
        k7d k7dVar = (k7d) new xv0(ru7.f(this.f), this).b;
        k7dVar.b(ru7.Z0);
        k7dVar.b(ru7.z0);
        this.K0 = k7dVar;
        k7dVar.b(ru7.a2);
        k7dVar.b(ru7.b2);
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
    public final boolean D(zf9 zf9Var) {
        if ((this.x0 == null || this.i0) && this.B0 == null) {
            return true;
        }
        return false;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.C0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (djc.h(this.f).p() || !ca7.X3(document)) {
                if (this.B0 == null) {
                    this.B0 = new ArrayList();
                    this.C0 = new HashMap();
                }
                this.B0.add(new x67(str, document));
                this.C0.put(str2, document);
                r24 r24Var = this.o0;
                if (r24Var != null) {
                    r24Var.a();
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
                if ((hashMap == null || !hashMap.containsKey(str2)) && (djc.h(this.f).p() || !ca7.X3(document))) {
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
                    this.B0.add(new x67(obj, document));
                    this.C0.put(str2, document);
                }
                i++;
                obj = obj;
            }
        }
    }

    public final void G() {
        hw1 hw1Var = this.H0;
        if (hw1Var != null && hw1Var.getParentActivity() != null) {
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
            x67 x67Var = (x67) this.B0.get(i);
            TLRPC.PhotoSize x = gf4.x(x67Var.a.thumbs, 90, false, null, false);
            if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
                gf4.H(this.f);
                if (!gf4.L(x, "webp", true, true).exists()) {
                    arrayList.add(gf4.s("webp", x));
                    gf4.H(this.f).X(vs5.c(x, x67Var.a), x67Var.b, "webp", 1, 1);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y67.J(int):java.lang.Object");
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
        return ((x67) this.B0.get(i)).b;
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
        q67 q67Var = this.J0;
        if (q67Var != null) {
            q67Var.o();
        }
        r67 r67Var = this.z0;
        if (r67Var != null) {
            am.r(r67Var);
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
        y67 y67Var;
        hw1 hw1Var;
        TLRPC.Chat chat;
        this.u0 = 0;
        this.J0.o();
        d77 d77Var = this.W;
        if (user != null && user.bot && user.bot_inline_placeholder != null) {
            this.x0 = user;
            long j = user.id;
            if (j != this.T) {
                this.U = null;
                this.T = j;
            }
            hw1 hw1Var2 = this.H0;
            if (hw1Var2 != null && (chat = hw1Var2.e) != null) {
                boolean t = ve2.t(chat);
                this.i0 = t;
                if (!t) {
                    f();
                    d77Var.a(true);
                    return;
                }
            }
            if (this.x0.bot_inline_geo) {
                SharedPreferences sharedPreferences = li7.s1(this.f).Z3;
                if (!sharedPreferences.getBoolean("inlinegeo_" + this.x0.id, false) && (hw1Var = this.H0) != null && hw1Var.getParentActivity() != null) {
                    TLRPC.User user2 = this.x0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.H0.getParentActivity());
                    String M0 = jh6.M0(2131745073, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M0;
                    ceVar.U = jh6.M0(2131745074, null);
                    boolean[] zArr = new boolean[1];
                    y67Var = this;
                    alertDialog$Builder.j(jh6.M0(2131747489, null), new jw2(y67Var, zArr, user2, false, (byte) 19));
                    alertDialog$Builder.g(jh6.M0(2131752564, null), new ms6(y67Var, zArr, (byte) 8));
                    y67Var.H0.showDialog(ceVar, new ag(y67Var, zArr, (byte) 11));
                } else {
                    y67Var = this;
                    y67Var.G();
                }
            } else {
                y67Var = this;
            }
        } else {
            y67Var = this;
            y67Var.x0 = null;
            y67Var.U = null;
            y67Var.i0 = true;
        }
        if (y67Var.x0 == null) {
            y67Var.w0 = true;
            y67Var.U = null;
            return;
        }
        if (d77Var != null) {
            d77Var.b(true);
        }
        y67Var.T(true, y67Var.x0, y67Var.s0, "");
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.x0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.s0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.x0;
            d77 d77Var = this.W;
            if (user2 != null) {
                if (!this.i0 && str != null && str2 != null) {
                    return;
                }
                d77Var.a(false);
            }
            r67 r67Var = this.z0;
            if (r67Var != null) {
                am.r(r67Var);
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
                if (d77Var != null) {
                    d77Var.b(false);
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
                if (d77Var != null) {
                    d77Var.b(false);
                    return;
                }
                return;
            }
            if (d77Var != null) {
                if (this.x0 != null) {
                    d77Var.b(true);
                } else if (str.equals("gif")) {
                    this.r0 = "gif";
                    d77Var.b(false);
                }
            }
            li7 s1 = li7.s1(this.f);
            zk7 a0 = zk7.a0(this.f);
            this.s0 = str2;
            r67 r67Var2 = new r67(this, str2, str, s1, a0);
            this.z0 = r67Var2;
            am.g3(r67Var2, 400L);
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
                    zr8.z("_", str2, "_", sb);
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
                    zk7 a0 = zk7.a0(this.f);
                    o67 o67Var = new o67(this, str, z, user, str2, a0, sb2);
                    long j = user.id;
                    if (j != this.T) {
                        this.U = null;
                        this.T = j;
                    }
                    if (z) {
                        a0.N(sb2, o67Var);
                        return;
                    }
                    TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                    tL_messages_getInlineBotResults.bot = li7.s1(this.f).q1(user);
                    tL_messages_getInlineBotResults.query = str;
                    tL_messages_getInlineBotResults.offset = str2;
                    if (user.bot_inline_geo && (location = this.A0) != null && location.getLatitude() != -1000.0d) {
                        tL_messages_getInlineBotResults.flags |= 1;
                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                        tL_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
                        tL_inputGeoPoint.lat = am.c0(this.A0.getLatitude());
                        tL_messages_getInlineBotResults.geo_point._long = am.c0(this.A0.getLongitude());
                    }
                    if (fi3.B(this.n)) {
                        tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        tL_messages_getInlineBotResults.peer = li7.s1(this.f).j1(this.n);
                    }
                    this.v0 = ConnectionsManager.getInstance(this.f).sendRequest(tL_messages_getInlineBotResults, o67Var, 2);
                    return;
                }
                return;
            }
            this.s0 = null;
            return;
        }
        d77 d77Var = this.W;
        if (d77Var != null) {
            d77Var.b(false);
        }
    }

    public final void U(java.lang.CharSequence r29, int r30, java.util.ArrayList r31, boolean r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y67.U(java.lang.CharSequence, int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void V(TLRPC.ChatFull chatFull) {
        hw1 hw1Var;
        TLRPC.Chat chat;
        this.f = djc.t0;
        this.w = chatFull;
        if (!this.i0 && this.x0 != null && (hw1Var = this.H0) != null && (chat = hw1Var.e) != null) {
            boolean t = ve2.t(chat);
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

    public final void W(vn6 vn6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || rjc.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.E = vn6Var;
        vm6 vm6Var = this.q0;
        if (vm6Var != null) {
            am.r(vm6Var);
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
        tw6 tw6Var;
        boolean z = false;
        if (i != ru7.a2 && i != ru7.b2) {
            if (i == ru7.Z0) {
                tw6 tw6Var2 = this.G0;
                if (tw6Var2 != null) {
                    am.f3(tw6Var2);
                    this.G0 = null;
                    return;
                }
                return;
            } else if (i == ru7.z0 && ((Integer) objArr[0]).intValue() == 0 && (tw6Var = this.G0) != null) {
                am.f3(tw6Var);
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
        nx6 nx6Var;
        String str;
        String str2;
        int i = this.N0;
        d77 d77Var = this.W;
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
                        if (!(obj instanceof y89)) {
                            if (obj != obj2 && ((!(obj instanceof x67) || !(obj2 instanceof x67) || ((x67) obj).a != ((x67) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof nx6) && (obj2 instanceof nx6) && (str = (nx6Var = (nx6) obj).b) != null) {
                                    nx6 nx6Var2 = (nx6) obj2;
                                    if (str.equals(nx6Var2.b) && (str2 = nx6Var.a) != null && str2.equals(nx6Var2.a)) {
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
            if (z && d77Var != null) {
                d77Var.c();
            }
            this.L0 = objArr;
            return;
        }
        if (d77Var != null) {
            this.N0 = K();
            d77Var.c();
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
    public final void t(zf9 zf9Var, int i) {
        int i2;
        String str;
        TLRPC.User user;
        Boolean bool;
        hw1 hw1Var;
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
        int i3 = zf9Var.f;
        View view = zf9Var.a;
        if (i3 == 4) {
            bbb bbbVar = (bbb) view;
            if (i2 >= 0 && i2 < this.B0.size()) {
                x67 x67Var = (x67) this.B0.get(i2);
                TLRPC.Document document = x67Var.a;
                Object obj = x67Var.b;
                ts8 ts8Var = bbbVar.n;
                lf0 lf0Var = bbbVar.a;
                bbbVar.c = obj;
                boolean X3 = ca7.X3(document);
                bbbVar.s = X3;
                if (X3) {
                    ts8Var.setColor(jwb.x0(null, jwb.d6, false));
                    ts8Var.I = true;
                    ts8Var.J = false;
                    ts8Var.invalidate();
                }
                TLRPC.PhotoSize x = gf4.x(document.thumbs, 90, false, null, false);
                pob f2 = ur3.f(document, jwb.a7, 1.0f, bbbVar.w);
                if (ca7.p(document)) {
                    if (f2 != null) {
                        lf0Var.o(vs5.b(document), "80_80", null, f2, bbbVar.c);
                        f = 1.0f;
                    } else if (x != null) {
                        f = 1.0f;
                        lf0Var.j(vs5.b(document), "80_80", vs5.c(x, document), null, 0, bbbVar.c);
                    } else {
                        f = 1.0f;
                        lf0Var.o(vs5.b(document), "80_80", null, null, bbbVar.c);
                    }
                } else {
                    f = 1.0f;
                    if (f2 != null) {
                        if (x != null) {
                            lf0Var.o(vs5.c(x, document), null, "webp", f2, bbbVar.c);
                        } else {
                            lf0Var.o(vs5.b(document), null, "webp", f2, bbbVar.c);
                        }
                    } else {
                        lf0Var.o(vs5.c(x, document), null, "webp", null, bbbVar.c);
                    }
                }
                bbbVar.b = document;
                Drawable background = bbbVar.getBackground();
                if (background != null) {
                    background.setAlpha(230);
                    hxb.x(bbbVar, background, jwb.tf, null, PorterDuff.Mode.MULTIPLY);
                }
                if (bbbVar.s) {
                    bbbVar.r = true;
                } else {
                    bbbVar.r = false;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ts8Var.getLayoutParams();
                if (!djc.h(djc.t0).p()) {
                    int M = am.M(24.0f);
                    layoutParams.width = M;
                    layoutParams.height = M;
                    layoutParams.gravity = 81;
                    layoutParams.rightMargin = 0;
                    layoutParams.bottomMargin = 0;
                    ts8Var.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
                } else {
                    int M2 = am.M(16.0f);
                    layoutParams.width = M2;
                    layoutParams.height = M2;
                    layoutParams.gravity = 85;
                    layoutParams.bottomMargin = am.M(8.0f);
                    layoutParams.rightMargin = am.M(8.0f);
                    ts8Var.setPadding(am.M(f), am.M(f), am.M(f), am.M(f));
                }
                ts8Var.setLocked(!djc.h(djc.t0).p());
                am.W3(ts8Var, bbbVar.r, 0.9f, true, false);
                bbbVar.invalidate();
                bbbVar.setClearsInputField(true);
            }
        } else if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.H0.e;
            if (chat != null) {
                if (!ve2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(jh6.M0(2131749291, null));
                } else if (am.E1(chat.banned_rights)) {
                    textView.setText(jh6.M0(2131753952, null));
                } else {
                    textView.setText(jh6.a0("AttachInlineRestricted", null, 2131753953, jh6.v(chat.banned_rights.until_date)));
                }
            }
        } else if (i3 == 5) {
            u89 u89Var = (u89) view;
            ArrayList arrayList = this.N;
            if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
                u89Var.a((y89) this.N.get(i2), this.M, false);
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
                    zy2 zy2Var = (zy2) view;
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
                    zy2Var.e(botInlineResult, user2, z4, z2, z3, "gif".equals(this.r0));
                }
            } else if (i3 == 6) {
                w67 w67Var = (w67) view;
                int i4 = i2 + 2;
                if (i4 == 0) {
                    this.H = w67Var;
                } else {
                    this.I = w67Var;
                }
                TLRPC.Chat chat2 = this.m0;
                if (chat2 == null && (hw1Var = this.H0) != null) {
                    chat2 = hw1Var.e;
                }
                w67Var.a(i4, str3, chat2);
            } else if (i3 == 7) {
            } else {
                m67 m67Var = (m67) view;
                ArrayList arrayList3 = this.y;
                if (arrayList3 != null) {
                    TLObject tLObject = (TLObject) arrayList3.get(i2);
                    if (tLObject instanceof TLRPC.User) {
                        m67Var.setUser((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        m67Var.setChat((TLRPC.Chat) tLObject);
                    }
                } else {
                    ArrayList arrayList4 = this.J;
                    if (arrayList4 != null && i2 >= 0 && i2 < arrayList4.size()) {
                        m67Var.setText((String) this.J.get(i2));
                    } else {
                        ArrayList arrayList5 = this.O;
                        if (arrayList5 != null && i2 >= 0 && i2 < arrayList5.size()) {
                            m67Var.setEmojiSuggestion((nx6) this.O.get(i2));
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
                                zb zbVar = m67Var.b;
                                TextView textView2 = m67Var.c;
                                zc0 zc0Var = m67Var.d;
                                m67Var.a();
                                lf0 lf0Var2 = m67Var.a;
                                if (user != null) {
                                    lf0Var2.setVisibility(0);
                                    zc0Var.q(user);
                                    TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
                                        lf0Var2.g(user, zc0Var);
                                    } else {
                                        lf0Var2.setImageDrawable(zc0Var);
                                    }
                                } else {
                                    lf0Var2.setVisibility(4);
                                }
                                textView2.setVisibility(0);
                                if (booleanValue) {
                                    wo2 wo2Var = new wo2(2131231950, 0);
                                    wo2Var.a(jwb.A6);
                                    wo2Var.n = 1;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                                    spannableStringBuilder.append((CharSequence) " *");
                                    spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    zbVar.setText(spannableStringBuilder);
                                } else {
                                    zbVar.setText(str4);
                                }
                                textView2.setText(ay3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        }
                    }
                }
                m67Var.setDivider(false);
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        zy2 zy2Var;
        int i2;
        int w0;
        ewb ewbVar = this.I0;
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
                                    frameLayout.w = ewbVar;
                                    lf0 lf0Var = new lf0(context);
                                    frameLayout.a = lf0Var;
                                    lf0Var.setAspectFit(true);
                                    lf0Var.setLayerNum(1);
                                    frameLayout.addView(lf0Var, b1f.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                                    frameLayout.setFocusable(true);
                                    ts8 ts8Var = new ts8(1, null, context);
                                    frameLayout.n = ts8Var;
                                    ts8Var.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
                                    ts8Var.setImageReceiver(lf0Var.getImageReceiver());
                                    frameLayout.addView(ts8Var, b1f.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                                    textView = frameLayout;
                                } else {
                                    View n82Var = new n82(context, (byte) 13);
                                    if (z) {
                                        w0 = jwb.r1(0.15f, -1);
                                    } else {
                                        w0 = jwb.w0(jwb.a7, ewbVar);
                                    }
                                    ColorDrawable colorDrawable = new ColorDrawable(w0);
                                    if (!z) {
                                        hxb.x(n82Var, colorDrawable, jwb.a7, ewbVar, PorterDuff.Mode.SRC_IN);
                                    }
                                    zo2 zo2Var = new zo2(colorDrawable, jwb.W0(context, 2131231235, jwb.w0(jwb.b7, ewbVar)), 0, 0);
                                    zo2Var.x = true;
                                    n82Var.setBackground(zo2Var);
                                    textView = n82Var;
                                }
                            } else {
                                zy2Var = new w67(ewbVar, context, z);
                            }
                        } else {
                            textView = new u89(ewbVar, context, false);
                        }
                    } else {
                        TextView textView2 = new TextView(context);
                        textView2.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
                        textView2.setTextSize(1, 14.0f);
                        hxb.X(textView2, jwb.z6, ewbVar);
                        textView = textView2;
                    }
                } else {
                    ?? frameLayout2 = new FrameLayout(context);
                    TextView textView3 = new TextView(context);
                    frameLayout2.a = textView3;
                    textView3.setTextSize(1, 15.0f);
                    hxb.X(textView3, jwb.uf, null);
                    textView3.setTypeface(am.o());
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setMaxLines(1);
                    if (jh6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView3.setGravity(i2);
                    if (!jh6.a0) {
                        i3 = 3;
                    }
                    frameLayout2.addView(textView3, b1f.d(-2, -2.0f, i3 | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    textView = frameLayout2;
                }
            } else {
                zy2 zy2Var2 = new zy2(context);
                zy2Var2.setDelegate(new n67(this));
                zy2Var = zy2Var2;
            }
            textView = zy2Var;
        } else {
            m67 m67Var = new m67(context, ewbVar);
            m67Var.setIsDarkTheme(false);
            textView = m67Var;
        }
        return new zf9(textView);
    }
}
