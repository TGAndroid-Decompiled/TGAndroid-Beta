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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class x77 extends jf9 implements uv7 {
    public qzc A0;
    public boolean B0;
    public q77 C0;
    public Location D0;
    public ArrayList E0;
    public HashMap F0;
    public xo6 H;
    public String H0;
    public t77 I;
    public int I0;
    public String J;
    public sx6 J0;
    public v77 K;
    public yv1 K0;
    public v77 L;
    public final wie L0;
    public ArrayList M;
    public ArrayList N;
    public final fha N0;
    public ArrayList O;
    public Object[] O0;
    public String P;
    public ArrayList Q;
    public ArrayList R;
    public String[] S;
    public ArrayList T;
    public ArrayList U;
    public ArrayList V;
    public long W;
    public n1c X;
    public o1c Y;
    public final jf4 Z;
    public xo6 a0;
    public int b0;
    public int c0;
    public String d0;
    public boolean e0;
    public boolean f0;
    public int g0;
    public final Context h;
    public ArrayList h0;
    public int k0;
    public int m0;
    public long n;
    public int n0;
    public boolean o0;
    public tub p0;
    public final long r;
    public s34 r0;
    public final boolean s;
    public boolean s0;
    public in6 t0;
    public String u0;
    public String v0;
    public vub w;
    public String w0;
    public final v3a x;
    public int x0;
    public ArrayList y;
    public int y0;
    public boolean z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = b6f.w0;
    public boolean i0 = true;
    public boolean j0 = true;
    public boolean l0 = true;
    public boolean q0 = false;
    public final ArrayList G0 = new ArrayList();
    public final o77 M0 = new o77(this, new bf3(this, (byte) 23));
    public boolean P0 = false;
    public int Q0 = -1;

    public x77(Context context, long j, long j2, jf4 jf4Var, wie wieVar, boolean z) {
        this.L0 = wieVar;
        this.h = context;
        this.Z = jf4Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        v3a v3aVar = new v3a(true);
        this.x = v3aVar;
        v3aVar.a = new p77(this, (byte) 0);
        fha fhaVar = (fha) new fw0(yv7.f(this.f), this).b;
        fhaVar.b(yv7.Z0);
        fhaVar.b(yv7.z0);
        this.N0 = fhaVar;
        fhaVar.b(yv7.a2);
        fhaVar.b(yv7.b2);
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
    public final boolean D(kg9 kg9Var) {
        if ((this.A0 == null || this.l0) && this.E0 == null) {
            return true;
        }
        return false;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.F0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (b6f.h(this.f).p() || !xa7.j4(document)) {
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new w77(str, document));
                this.F0.put(str2, document);
                s34 s34Var = this.r0;
                if (s34Var != null) {
                    s34Var.a();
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
                HashMap hashMap = this.F0;
                if ((hashMap == null || !hashMap.containsKey(str2)) && (b6f.h(this.f).p() || !xa7.j4(document))) {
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
                    if (this.E0 == null) {
                        this.E0 = new ArrayList();
                        this.F0 = new HashMap();
                    }
                    this.E0.add(new w77(obj, document));
                    this.F0.put(str2, document);
                }
                i++;
                obj = obj;
            }
        }
    }

    public final void G() {
        yv1 yv1Var = this.K0;
        if (yv1Var != null && yv1Var.getParentActivity() != null) {
            if (this.K0.getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                this.K0.getParentActivity().requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                return;
            }
            qzc qzcVar = this.A0;
            if (qzcVar != null && qzcVar.bot_inline_geo) {
                this.M0.p();
            }
        }
    }

    public final void H() {
        if (this.E0 == null) {
            return;
        }
        ArrayList arrayList = this.G0;
        arrayList.clear();
        int min = Math.min(6, this.E0.size());
        for (int i = 0; i < min; i++) {
            w77 w77Var = (w77) this.E0.get(i);
            TLRPC.PhotoSize y = og4.y(w77Var.a.thumbs, 90, false, null, false);
            if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive)) {
                og4.I(this.f);
                if (!og4.M(y, "webp", true, true).exists()) {
                    arrayList.add(og4.t("webp", y));
                    og4.I(this.f).Y(yt5.c(y, w77Var.a), w77Var.b, "webp", 1, 1);
                }
            }
        }
        arrayList.isEmpty();
    }

    public final n1c I() {
        qzc qzcVar = this.A0;
        if (qzcVar != null && qzcVar.id != this.W) {
            return null;
        }
        return this.X;
    }

    public final java.lang.Object J(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x77.J(int):java.lang.Object");
    }

    public final int K() {
        int i;
        int size;
        int size2;
        int i2 = 1;
        if (this.A0 != null && !this.l0) {
            return 1;
        }
        int i3 = 0;
        if (this.J != null) {
            i = 2;
        } else {
            i = 0;
        }
        ArrayList arrayList = this.E0;
        if (arrayList != null) {
            size2 = arrayList.size();
        } else {
            ArrayList arrayList2 = this.V;
            if (arrayList2 != null) {
                int size3 = arrayList2.size();
                if (this.X == null && this.Y == null) {
                    i2 = 0;
                }
                return size3 + i2 + i;
            }
            ArrayList arrayList3 = this.y;
            if (arrayList3 != null) {
                size2 = arrayList3.size();
            } else {
                ArrayList arrayList4 = this.M;
                if (arrayList4 != null) {
                    size2 = arrayList4.size();
                } else if (this.N == null && this.Q == null) {
                    ArrayList arrayList5 = this.R;
                    if (arrayList5 != null) {
                        size2 = arrayList5.size();
                    } else {
                        return i;
                    }
                } else {
                    ArrayList arrayList6 = this.Q;
                    if (arrayList6 == null) {
                        size = 0;
                    } else {
                        size = arrayList6.size();
                    }
                    ArrayList arrayList7 = this.N;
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
        if (this.J != null) {
            if (i < 2) {
                return null;
            }
            i -= 2;
        }
        ArrayList arrayList = this.E0;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return null;
        }
        return ((w77) this.E0.get(i)).b;
    }

    public final int M(int i) {
        if (this.J != null) {
            if (i < 2) {
                return 0;
            }
            i -= 2;
        }
        if (this.V != null) {
            if (this.X != null || this.Y != null) {
                return i - 1;
            }
            return i;
        }
        return i;
    }

    public final boolean N() {
        if (this.E0 != null) {
            return true;
        }
        return false;
    }

    public final void P() {
        o77 o77Var = this.M0;
        if (o77Var != null) {
            o77Var.q();
        }
        q77 q77Var = this.C0;
        if (q77Var != null) {
            nm.r(q77Var);
            this.C0 = null;
        }
        if (this.x0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.x0, true);
            this.x0 = 0;
        }
        if (this.y0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
            this.y0 = 0;
        }
        this.A0 = null;
        this.X = null;
        this.l0 = true;
        this.u0 = null;
        this.v0 = null;
        this.z0 = false;
        this.N0.a();
    }

    public final void Q() {
        qzc qzcVar = this.A0;
        if (qzcVar != null && qzcVar.bot_inline_geo) {
            Location location = new Location("network");
            this.D0 = location;
            location.setLatitude(-1000.0d);
            this.D0.setLongitude(-1000.0d);
            T(true, this.A0, this.v0, "");
        }
    }

    public final void R(qzc qzcVar) {
        x77 x77Var;
        yv1 yv1Var;
        tub tubVar;
        this.x0 = 0;
        this.M0.q();
        jf4 jf4Var = this.Z;
        if (qzcVar != null && qzcVar.bot && qzcVar.bot_inline_placeholder != null) {
            this.A0 = qzcVar;
            long j = qzcVar.id;
            if (j != this.W) {
                this.X = null;
                this.W = j;
            }
            yv1 yv1Var2 = this.K0;
            if (yv1Var2 != null && (tubVar = yv1Var2.e) != null) {
                boolean t = pe2.t(tubVar);
                this.l0 = t;
                if (!t) {
                    f();
                    jf4Var.O(true);
                    return;
                }
            }
            if (this.A0.bot_inline_geo) {
                SharedPreferences sharedPreferences = gj7.w1(this.f).c4;
                if (!sharedPreferences.getBoolean("inlinegeo_" + this.A0.id, false) && (yv1Var = this.K0) != null && yv1Var.getParentActivity() != null) {
                    qzc qzcVar2 = this.A0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.K0.getParentActivity());
                    String M0 = ki6.M0(2131744979, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = ki6.M0(2131744980, null);
                    boolean[] zArr = new boolean[1];
                    x77Var = this;
                    alertDialog$Builder.j(ki6.M0(2131747396, null), new ew2(x77Var, zArr, qzcVar2, false, (byte) 19));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), new ln6(x77Var, zArr, (byte) 12));
                    x77Var.K0.showDialog(zeVar, new yg(x77Var, zArr, (byte) 11));
                } else {
                    x77Var = this;
                    x77Var.G();
                }
            } else {
                x77Var = this;
            }
        } else {
            x77Var = this;
            x77Var.A0 = null;
            x77Var.X = null;
            x77Var.l0 = true;
        }
        if (x77Var.A0 == null) {
            x77Var.z0 = true;
            x77Var.X = null;
            return;
        }
        if (jf4Var != null) {
            jf4Var.P(true);
        }
        x77Var.T(true, x77Var.A0, x77Var.v0, "");
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        qzc qzcVar = this.A0;
        if (qzcVar == null || (str4 = qzcVar.username) == null || !str4.equals(str) || (str5 = this.v0) == null || !str5.equals(str2)) {
            qzc qzcVar2 = this.A0;
            jf4 jf4Var = this.Z;
            if (qzcVar2 != null) {
                if (!this.l0 && str != null && str2 != null) {
                    return;
                }
                jf4Var.O(false);
            }
            q77 q77Var = this.C0;
            if (q77Var != null) {
                nm.r(q77Var);
                this.C0 = null;
            }
            if (TextUtils.isEmpty(str) || ((str3 = this.u0) != null && !str3.equals(str))) {
                if (this.x0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.x0, true);
                    this.x0 = 0;
                }
                if (this.y0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
                    this.y0 = 0;
                }
                this.A0 = null;
                this.X = null;
                this.l0 = true;
                this.u0 = null;
                this.v0 = null;
                this.M0.q();
                this.z0 = false;
                if (jf4Var != null) {
                    jf4Var.P(false);
                }
                if (str == null || str.length() == 0) {
                    return;
                }
            }
            if (str2 == null) {
                if (this.y0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
                    this.y0 = 0;
                }
                this.v0 = null;
                if (jf4Var != null) {
                    jf4Var.P(false);
                    return;
                }
                return;
            }
            if (jf4Var != null) {
                if (this.A0 != null) {
                    jf4Var.P(true);
                } else if (str.equals("gif")) {
                    this.u0 = "gif";
                    jf4Var.P(false);
                }
            }
            gj7 w1 = gj7.w1(this.f);
            xl7 b0 = xl7.b0(this.f);
            this.v0 = str2;
            q77 q77Var2 = new q77(this, str2, str, w1, b0);
            this.C0 = q77Var2;
            nm.i3(q77Var2, 400L);
        }
    }

    public final void T(boolean z, qzc qzcVar, String str, String str2) {
        Object obj;
        Location location;
        if (this.y0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
            this.y0 = 0;
        }
        if (this.l0 && this.d) {
            if (str != null && qzcVar != null) {
                if (!qzcVar.bot_inline_geo || this.D0 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.n);
                    sb.append("_");
                    sb.append(str);
                    vs8.A("_", str2, "_", sb);
                    sb.append(this.n);
                    sb.append("_");
                    sb.append(qzcVar.id);
                    sb.append("_");
                    if (qzcVar.bot_inline_geo && this.D0.getLatitude() != -1000.0d) {
                        obj = Double.valueOf(this.D0.getLongitude() + this.D0.getLatitude());
                    } else {
                        obj = "";
                    }
                    sb.append(obj);
                    String sb2 = sb.toString();
                    xl7 b0 = xl7.b0(this.f);
                    jn6 jn6Var = new jn6(this, str, z, qzcVar, str2, b0, sb2);
                    long j = qzcVar.id;
                    if (j != this.W) {
                        this.X = null;
                        this.W = j;
                    }
                    if (z) {
                        b0.O(sb2, jn6Var);
                        return;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = gj7.w1(this.f).u1(qzcVar);
                    tLMethod.query = str;
                    tLMethod.offset = str2;
                    if (qzcVar.bot_inline_geo && (location = this.D0) != null && location.getLatitude() != -1000.0d) {
                        g4c g4cVar = new g4c((byte) 0);
                        tLMethod.geo_point = g4cVar;
                        g4cVar.lat = nm.c0(this.D0.getLatitude());
                        tLMethod.geo_point._long = nm.c0(this.D0.getLongitude());
                    }
                    if (fj3.B(this.n)) {
                        tLMethod.peer = new TLObject();
                    } else {
                        tLMethod.peer = gj7.w1(this.f).n1(this.n);
                    }
                    this.y0 = ConnectionsManager.getInstance(this.f).sendRequest(tLMethod, jn6Var, 2);
                    return;
                }
                return;
            }
            this.v0 = null;
            return;
        }
        jf4 jf4Var = this.Z;
        if (jf4Var != null) {
            jf4Var.P(false);
        }
    }

    public final void U(java.lang.CharSequence r29, int r30, java.util.ArrayList r31, boolean r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x77.U(java.lang.CharSequence, int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void V(vub vubVar) {
        yv1 yv1Var;
        tub tubVar;
        this.f = b6f.w0;
        this.w = vubVar;
        if (!this.l0 && this.A0 != null && (yv1Var = this.K0) != null && (tubVar = yv1Var.e) != null) {
            boolean t = pe2.t(tubVar);
            this.l0 = t;
            if (t) {
                this.y = null;
                f();
                this.Z.O(false);
                R(this.A0);
            }
        }
        String str = this.d0;
        if (str != null) {
            U(str, this.g0, this.h0, this.f0, this.e0);
        }
    }

    public final void W(xo6 xo6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof tub) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof qzc) {
                    qzc qzcVar = (qzc) tLObject;
                    if (qzcVar.bot || n6f.C(qzcVar.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.H = xo6Var;
        in6 in6Var = this.t0;
        if (in6Var != null) {
            nm.r(in6Var);
            this.t0 = null;
        }
        this.V = null;
        this.E0 = null;
        if (z) {
            f();
            this.Z.O(!this.y.isEmpty());
        }
    }

    @Override
    public final int b() {
        int K = K();
        this.Q0 = K;
        return K;
    }

    @Override
    public final int d(int i) {
        if (this.J != null) {
            if (i < 2) {
                return 6;
            }
            i -= 2;
        }
        if (this.E0 != null) {
            return 4;
        }
        if (this.A0 != null && !this.l0) {
            return 3;
        }
        if (this.V != null) {
            if (i == 0) {
                if (this.X != null || this.Y != null) {
                    return 2;
                }
                return 1;
            }
            return 1;
        }
        ArrayList arrayList = this.Q;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        sx6 sx6Var;
        boolean z = false;
        if (i != yv7.a2 && i != yv7.b2) {
            if (i == yv7.Z0) {
                sx6 sx6Var2 = this.J0;
                if (sx6Var2 != null) {
                    nm.h3(sx6Var2);
                    this.J0 = null;
                    return;
                }
                return;
            } else if (i == yv7.z0 && ((Integer) objArr[0]).intValue() == 0 && (sx6Var = this.J0) != null) {
                nm.h3(sx6Var);
                this.J0 = null;
                return;
            } else {
                return;
            }
        }
        ArrayList arrayList = this.E0;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = this.G0;
            if (!arrayList2.isEmpty() && this.s0) {
                arrayList2.remove((String) objArr[0]);
                if (arrayList2.isEmpty()) {
                    if (K() > 0) {
                        z = true;
                    }
                    this.Z.O(z);
                }
            }
        }
    }

    @Override
    public final void f() {
        boolean z;
        oy6 oy6Var;
        String str;
        String str2;
        int i = this.Q0;
        jf4 jf4Var = this.Z;
        int i2 = 0;
        if (i != -1 && this.O0 != null) {
            int K = K();
            this.Q0 = K;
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
                    Object[] objArr2 = this.O0;
                    if (i2 < objArr2.length && i2 < K) {
                        Object obj = objArr2[i2];
                        Object obj2 = objArr[i2];
                        if (!(obj instanceof p99)) {
                            if (obj != obj2 && ((!(obj instanceof w77) || !(obj2 instanceof w77) || ((w77) obj).a != ((w77) obj2).a) && ((!(obj instanceof qzc) || !(obj2 instanceof qzc) || ((qzc) obj).id != ((qzc) obj2).id) && ((!(obj instanceof tub) || !(obj2 instanceof tub) || ((tub) obj).id != ((tub) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof oy6) && (obj2 instanceof oy6) && (str = (oy6Var = (oy6) obj).b) != null) {
                                    oy6 oy6Var2 = (oy6) obj2;
                                    if (str.equals(oy6Var2.b) && (str2 = oy6Var.a) != null && str2.equals(oy6Var2.a)) {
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
            if (z && jf4Var != null) {
                jf4Var.R();
            }
            this.O0 = objArr;
            return;
        }
        if (jf4Var != null) {
            this.Q0 = K();
            jf4Var.R();
        }
        super.f();
        int K2 = K();
        this.Q0 = K2;
        this.O0 = new Object[K2];
        while (true) {
            Object[] objArr3 = this.O0;
            if (i2 < objArr3.length) {
                objArr3[i2] = J(i2);
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        int i2;
        String str;
        qzc qzcVar;
        Boolean bool;
        yv1 yv1Var;
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        float f;
        String str3 = this.J;
        if (str3 != null) {
            i2 = i - 2;
        } else {
            i2 = i;
        }
        int i3 = kg9Var.f;
        View view = kg9Var.a;
        if (i3 == 4) {
            uab uabVar = (uab) view;
            if (i2 >= 0 && i2 < this.E0.size()) {
                w77 w77Var = (w77) this.E0.get(i2);
                TLRPC.Document document = w77Var.a;
                Object obj = w77Var.b;
                qt8 qt8Var = uabVar.n;
                cg0 cg0Var = uabVar.a;
                uabVar.c = obj;
                boolean j4 = xa7.j4(document);
                uabVar.s = j4;
                if (j4) {
                    qt8Var.setColor(aje.v0(null, aje.X5, false));
                    qt8Var.L = true;
                    qt8Var.M = false;
                    qt8Var.invalidate();
                }
                TLRPC.PhotoSize y = og4.y(document.thumbs, 90, false, null, false);
                lob f2 = at3.f(document, aje.U6, 1.0f, uabVar.w);
                if (xa7.p(document)) {
                    if (f2 != null) {
                        cg0Var.o(yt5.b(document), "80_80", null, f2, uabVar.c);
                        f = 1.0f;
                    } else if (y != null) {
                        f = 1.0f;
                        cg0Var.i(yt5.b(document), "80_80", yt5.c(y, document), null, 0, uabVar.c);
                    } else {
                        f = 1.0f;
                        cg0Var.o(yt5.b(document), "80_80", null, null, uabVar.c);
                    }
                } else {
                    f = 1.0f;
                    if (f2 != null) {
                        if (y != null) {
                            cg0Var.o(yt5.c(y, document), null, "webp", f2, uabVar.c);
                        } else {
                            cg0Var.o(yt5.b(document), null, "webp", f2, uabVar.c);
                        }
                    } else {
                        cg0Var.o(yt5.c(y, document), null, "webp", null, uabVar.c);
                    }
                }
                uabVar.b = document;
                Drawable background = uabVar.getBackground();
                if (background != null) {
                    background.setAlpha(230);
                    cke.x(uabVar, background, aje.nf, null, PorterDuff.Mode.MULTIPLY);
                }
                if (uabVar.s) {
                    uabVar.r = true;
                } else {
                    uabVar.r = false;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qt8Var.getLayoutParams();
                if (!b6f.h(b6f.w0).p()) {
                    int M = nm.M(24.0f);
                    layoutParams.width = M;
                    layoutParams.height = M;
                    layoutParams.gravity = 81;
                    layoutParams.rightMargin = 0;
                    layoutParams.bottomMargin = 0;
                    qt8Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
                } else {
                    int M2 = nm.M(16.0f);
                    layoutParams.width = M2;
                    layoutParams.height = M2;
                    layoutParams.gravity = 85;
                    layoutParams.bottomMargin = nm.M(8.0f);
                    layoutParams.rightMargin = nm.M(8.0f);
                    qt8Var.setPadding(nm.M(f), nm.M(f), nm.M(f), nm.M(f));
                }
                qt8Var.setLocked(!b6f.h(b6f.w0).p());
                nm.Y3(qt8Var, uabVar.r, 0.9f, true, false);
                uabVar.invalidate();
                uabVar.setClearsInputField(true);
            }
        } else if (i3 == 3) {
            TextView textView = (TextView) view;
            tub tubVar = this.K0.e;
            if (tubVar != null) {
                if (!pe2.N(tubVar) && (tL_chatBannedRights = tubVar.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(ki6.M0(2131749203, null));
                } else if (nm.F1(tubVar.banned_rights)) {
                    textView.setText(ki6.M0(2131753920, null));
                } else {
                    textView.setText(ki6.a0("AttachInlineRestricted", null, 2131753921, ki6.v(tubVar.banned_rights.until_date)));
                }
            }
        } else if (i3 == 5) {
            l99 l99Var = (l99) view;
            ArrayList arrayList = this.Q;
            if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
                l99Var.a((p99) this.Q.get(i2), this.P, false);
            }
        } else {
            ArrayList arrayList2 = this.V;
            if (arrayList2 != null) {
                n1c n1cVar = this.X;
                if (n1cVar == null && this.Y == null) {
                    z = false;
                } else {
                    z = true;
                }
                if (i3 == 2) {
                    if (z) {
                        gv0 gv0Var = (gv0) view;
                        if (n1cVar != null) {
                            str2 = n1cVar.text;
                        } else {
                            str2 = this.Y.text;
                        }
                        gv0Var.setText(str2);
                        return;
                    }
                    return;
                }
                if (z) {
                    i2--;
                }
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    qy2 qy2Var = (qy2) view;
                    frb frbVar = (frb) this.V.get(i2);
                    qzc qzcVar2 = this.A0;
                    boolean z4 = this.B0;
                    if (i2 != this.V.size() - 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z && i2 == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    qy2Var.e(frbVar, qzcVar2, z4, z2, z3, "gif".equals(this.u0));
                }
            } else if (i3 == 6) {
                v77 v77Var = (v77) view;
                int i4 = i2 + 2;
                if (i4 == 0) {
                    this.K = v77Var;
                } else {
                    this.L = v77Var;
                }
                tub tubVar2 = this.p0;
                if (tubVar2 == null && (yv1Var = this.K0) != null) {
                    tubVar2 = yv1Var.e;
                }
                v77Var.a(i4, str3, tubVar2);
            } else if (i3 == 7) {
            } else {
                m77 m77Var = (m77) view;
                ArrayList arrayList3 = this.y;
                if (arrayList3 != null) {
                    TLObject tLObject = (TLObject) arrayList3.get(i2);
                    if (tLObject instanceof qzc) {
                        m77Var.setUser((qzc) tLObject);
                    } else if (tLObject instanceof tub) {
                        m77Var.setChat((tub) tLObject);
                    }
                } else {
                    ArrayList arrayList4 = this.M;
                    if (arrayList4 != null && i2 >= 0 && i2 < arrayList4.size()) {
                        m77Var.setText((String) this.M.get(i2));
                    } else {
                        ArrayList arrayList5 = this.R;
                        if (arrayList5 != null && i2 >= 0 && i2 < arrayList5.size()) {
                            m77Var.setEmojiSuggestion((oy6) this.R.get(i2));
                        } else {
                            ArrayList arrayList6 = this.N;
                            if (arrayList6 != null && i2 >= 0 && i2 < arrayList6.size()) {
                                ArrayList arrayList7 = this.O;
                                if (arrayList7 != null && i2 >= 0 && i2 < arrayList7.size()) {
                                    str = (String) this.O.get(i2);
                                } else {
                                    str = null;
                                }
                                ArrayList arrayList8 = this.T;
                                if (arrayList8 != null && i2 >= 0 && i2 < arrayList8.size()) {
                                    qzcVar = (qzc) this.T.get(i2);
                                } else {
                                    qzcVar = null;
                                }
                                ArrayList arrayList9 = this.U;
                                if (arrayList9 != null && i2 >= 0 && i2 < arrayList9.size()) {
                                    bool = (Boolean) this.U.get(i2);
                                } else {
                                    bool = null;
                                }
                                boolean booleanValue = bool.booleanValue();
                                String str4 = (String) this.N.get(i2);
                                l77 l77Var = m77Var.b;
                                TextView textView2 = m77Var.c;
                                sd0 sd0Var = m77Var.d;
                                m77Var.a();
                                cg0 cg0Var2 = m77Var.a;
                                if (qzcVar != null) {
                                    cg0Var2.setVisibility(0);
                                    sd0Var.p(qzcVar);
                                    TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
                                        cg0Var2.g(qzcVar, sd0Var);
                                    } else {
                                        cg0Var2.setImageDrawable(sd0Var);
                                    }
                                } else {
                                    cg0Var2.setVisibility(4);
                                }
                                textView2.setVisibility(0);
                                if (booleanValue) {
                                    so2 so2Var = new so2(2131231955, 0);
                                    so2Var.a(aje.u6);
                                    so2Var.n = 1;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                                    spannableStringBuilder.append((CharSequence) " *");
                                    spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    l77Var.setText(spannableStringBuilder);
                                } else {
                                    l77Var.setText(str4);
                                }
                                textView2.setText(nz3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        }
                    }
                }
                m77Var.setDivider(false);
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        qy2 qy2Var;
        int i2;
        int u0;
        wie wieVar = this.L0;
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
                                    frameLayout.w = wieVar;
                                    cg0 cg0Var = new cg0(context);
                                    frameLayout.a = cg0Var;
                                    cg0Var.setAspectFit(true);
                                    cg0Var.setLayerNum(1);
                                    frameLayout.addView(cg0Var, nqh.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                                    frameLayout.setFocusable(true);
                                    qt8 qt8Var = new qt8(1, null, context);
                                    frameLayout.n = qt8Var;
                                    qt8Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
                                    qt8Var.setImageReceiver(cg0Var.getImageReceiver());
                                    frameLayout.addView(qt8Var, nqh.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                                    textView = frameLayout;
                                } else {
                                    View g82Var = new g82(context, (byte) 14);
                                    if (z) {
                                        u0 = aje.q1(0.15f, -1);
                                    } else {
                                        u0 = aje.u0(aje.U6, wieVar);
                                    }
                                    ColorDrawable colorDrawable = new ColorDrawable(u0);
                                    if (!z) {
                                        cke.x(g82Var, colorDrawable, aje.U6, wieVar, PorterDuff.Mode.SRC_IN);
                                    }
                                    vo2 vo2Var = new vo2(colorDrawable, aje.X0(context, 2131231238, aje.u0(aje.V6, wieVar)), 0, 0);
                                    vo2Var.x = true;
                                    g82Var.setBackground(vo2Var);
                                    textView = g82Var;
                                }
                            } else {
                                qy2Var = new v77(wieVar, context, z);
                            }
                        } else {
                            textView = new l99(wieVar, context, false);
                        }
                    } else {
                        TextView textView2 = new TextView(context);
                        textView2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                        textView2.setTextSize(1, 14.0f);
                        cke.X(textView2, aje.t6, wieVar);
                        textView = textView2;
                    }
                } else {
                    ?? frameLayout2 = new FrameLayout(context);
                    TextView textView3 = new TextView(context);
                    frameLayout2.a = textView3;
                    textView3.setTextSize(1, 15.0f);
                    cke.X(textView3, aje.of, null);
                    textView3.setTypeface(nm.o());
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setMaxLines(1);
                    if (ki6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView3.setGravity(i2);
                    if (!ki6.a0) {
                        i3 = 3;
                    }
                    frameLayout2.addView(textView3, nqh.d(-2, -2.0f, i3 | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    textView = frameLayout2;
                }
            } else {
                qy2 qy2Var2 = new qy2(context);
                qy2Var2.setDelegate(new n77(this));
                qy2Var = qy2Var2;
            }
            textView = qy2Var;
        } else {
            m77 m77Var = new m77(context, wieVar);
            m77Var.setIsDarkTheme(false);
            textView = m77Var;
        }
        return new kg9(textView);
    }
}
