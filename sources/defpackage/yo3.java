package defpackage;

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class yo3 extends bh9 {
    public String A0;
    public sp6 B0;
    public final ArrayList C0;
    public boolean D0;
    public ml4 E0;
    public int F0;
    public boolean G0;
    public String H;
    public int H0;
    public mme I0;
    public int J0;
    public boolean K0;
    public boolean L0;
    public String Q;
    public boolean R;
    public int T;
    public String V;
    public int W;
    public int X;
    public el3 Y;
    public final byte Z;
    public boolean a0;
    public boolean b0;
    public boolean d;
    public String d0;
    public final Activity e;
    public byte e0;
    public jo3 f;
    public String f0;
    public int g0;
    public jo3 h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public final int l0;
    public final re3 m0;
    public final ro3 n0;
    public ome o0;
    public final long p0;
    public qm7 r;
    public long r0;
    public View s0;
    public ah3 t0;
    public ArrayList u0;
    public final an3 v0;
    public int w;
    public final int w0;
    public int x;
    public ArrayList x0;
    public final ArrayList y0;
    public final ArrayList z0;
    public vo3 c = vo3.d;
    public int n = -1;
    public ArrayList s = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final ArrayList J = new ArrayList();
    public ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public final ArrayList O = new ArrayList();
    public final HashSet P = new HashSet();
    public int S = 0;
    public int U = 0;
    public int c0 = -1;
    public boolean q0 = false;

    public yo3(Activity activity, an3 an3Var, int i, int i2, re3 re3Var, boolean z) {
        int i3 = t9f.w0;
        this.w0 = i3;
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.A0 = null;
        this.B0 = new sp6();
        this.C0 = new ArrayList();
        this.J0 = -1;
        this.K0 = true;
        this.L0 = true;
        this.m0 = re3Var;
        this.v0 = an3Var;
        e7a e7aVar = (e7a) this;
        ro3 ro3Var = new ro3(e7aVar);
        this.n0 = ro3Var;
        ro3Var.a = new cf3(e7aVar, (byte) 2);
        ro3Var.p = z;
        this.e = activity;
        this.Z = i;
        this.l0 = i2;
        this.p0 = t9f.h(i3).e();
        if (i2 != 15) {
            cn7.c0(i3).a.b(new mu(i3, i2, new qo3(this), (byte) 5));
        }
        zz6.e0(i3).Q0(true);
    }

    public static boolean X(String str, String str2) {
        if (str2 != null && str != null) {
            String[] split = str.toLowerCase().split(" ");
            for (int i = 0; i < split.length; i++) {
                String str3 = split[i];
                if (str3 != null && (str3.startsWith(str2) || str2.startsWith(split[i]))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i != 1 && i != 4 && i != 10) {
            return true;
        }
        return false;
    }

    public final void E() {
        StringBuilder sb;
        boolean z = this.R;
        ArrayList arrayList = this.y0;
        ArrayList arrayList2 = this.z0;
        String str = null;
        if (z) {
            sb = null;
            while (arrayList2.size() > 0) {
                xo3 xo3Var = (xo3) arrayList2.remove(0);
                this.x0.remove(xo3Var);
                arrayList.remove(xo3Var);
                this.B0.l(xo3Var.c);
                if (sb == null) {
                    sb = new StringBuilder("did IN (");
                    sb.append(xo3Var.c);
                } else {
                    sb.append(", ");
                    sb.append(xo3Var.c);
                }
            }
            if (sb == null) {
                sb = new StringBuilder("1");
            } else {
                sb.append(")");
            }
        } else {
            arrayList2.clear();
            arrayList.clear();
            this.x0.clear();
            this.B0.b();
            sb = new StringBuilder("1");
        }
        String str2 = this.Q;
        if (str2 != null) {
            str = str2.trim();
        }
        G(str);
        f();
        boolean z2 = this.R;
        int i = this.w0;
        if (!z2) {
            cn7.c0(i).a.b(new wx0(i, (byte) 4));
        } else {
            cn7.c0(i).a.b(new ah3((e7a) this, sb, (byte) 12));
        }
    }

    public final boolean F(Object obj) {
        if (this.l0 != 14) {
            return true;
        }
        boolean z = obj instanceof k2d;
        an3 an3Var = this.v0;
        if (z) {
            if (((k2d) obj).bot) {
                return an3Var.F2;
            }
            return an3Var.E2;
        } else if (!(obj instanceof bxb)) {
            return false;
        } else {
            bxb bxbVar = (bxb) obj;
            if (qe2.T(bxbVar)) {
                return an3Var.D2;
            }
            if (qe2.n0(bxbVar)) {
                if (an3Var.A2 || an3Var.B2) {
                    return true;
                }
                return false;
            } else if (an3Var.A2 || an3Var.C2) {
                return true;
            } else {
                return false;
            }
        }
    }

    public final void G(String str) {
        el3 el3Var;
        String str2;
        String str3;
        this.A0 = str;
        ArrayList arrayList = this.z0;
        arrayList.clear();
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList2 = this.y0;
            arrayList2.clear();
            int size = this.x0.size();
            for (int i = 0; i < size; i++) {
                el3 el3Var2 = this.Y;
                if ((el3Var2 == null || el3Var2.a() != ((xo3) this.x0.get(i)).c) && F(((xo3) this.x0.get(i)).a)) {
                    arrayList2.add((xo3) this.x0.get(i));
                }
            }
            return;
        }
        String lowerCase = str.toLowerCase();
        int size2 = this.x0.size();
        for (int i2 = 0; i2 < size2; i2++) {
            xo3 xo3Var = (xo3) this.x0.get(i2);
            if (xo3Var != null && xo3Var.a != null && (((el3Var = this.Y) == null || el3Var.a() != xo3Var.c) && F(((xo3) this.x0.get(i2)).a))) {
                TLObject tLObject = xo3Var.a;
                if (tLObject instanceof bxb) {
                    bxb bxbVar = (bxb) tLObject;
                    if (bxbVar.monoforum) {
                        str2 = lt4.i(this.w0, bxbVar, false);
                    } else {
                        str2 = bxbVar.title;
                    }
                    str3 = ((bxb) xo3Var.a).username;
                } else if (tLObject instanceof k2d) {
                    str2 = faf.r((k2d) tLObject);
                    str3 = ((k2d) xo3Var.a).username;
                } else if (tLObject instanceof lyb) {
                    str2 = ((lyb) tLObject).title;
                    str3 = null;
                } else {
                    str2 = null;
                    str3 = null;
                }
                if ((str2 != null && X(str2.toLowerCase(), lowerCase)) || (str3 != null && X(str3.toLowerCase(), lowerCase))) {
                    arrayList.add(xo3Var);
                }
                if (arrayList.size() >= 5) {
                    return;
                }
            }
        }
    }

    public final SpannableStringBuilder H(vo3 vo3Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(vo3Var.c, null));
        spannableStringBuilder.append((CharSequence) "v");
        spannableStringBuilder.setSpan(new to2(2131230877, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public final Object I(int i) {
        int size;
        int i2;
        int size2;
        ArrayList arrayList;
        int i3;
        bxb O0;
        int i4;
        ArrayList arrayList2 = this.y;
        if (!arrayList2.isEmpty()) {
            if (i > 0 && i - 1 < arrayList2.size()) {
                return arrayList2.get(i4);
            }
            i = eu2.l(1, i, arrayList2);
        }
        ArrayList arrayList3 = this.N;
        if (!arrayList3.isEmpty()) {
            if (i > 0) {
                return arrayList3.get(i - 1);
            }
            return null;
        }
        if (O()) {
            ?? L = L();
            if (this.R) {
                arrayList = this.z0;
            } else {
                arrayList = this.y0;
            }
            if (i > L && (i3 = (i - 1) - (L == true ? 1 : 0)) < arrayList.size()) {
                TLObject tLObject = ((xo3) arrayList.get(i3)).a;
                boolean z = tLObject instanceof k2d;
                int i5 = this.w0;
                if (z) {
                    k2d b2 = mk7.w1(i5).b2(Long.valueOf(((k2d) tLObject).id));
                    if (b2 != null) {
                        return b2;
                    }
                    return tLObject;
                } else if ((tLObject instanceof bxb) && (O0 = mk7.w1(i5).O0(Long.valueOf(((bxb) tLObject).id))) != null) {
                    return O0;
                } else {
                    return tLObject;
                }
            }
            i -= J();
        }
        ArrayList arrayList4 = this.J;
        if (!arrayList4.isEmpty()) {
            if (i > 0 && i <= arrayList4.size()) {
                return arrayList4.get(i - 1);
            }
            i = eu2.l(1, i, arrayList4);
        }
        ArrayList arrayList5 = this.I;
        if (!arrayList5.isEmpty()) {
            if (i > 0 && i <= arrayList5.size()) {
                return arrayList5.get(i - 1);
            }
            i = eu2.l(1, i, arrayList5);
        }
        ro3 ro3Var = this.n0;
        ArrayList arrayList6 = ro3Var.e;
        ArrayList arrayList7 = ro3Var.d;
        ArrayList arrayList8 = ro3Var.j;
        int size3 = this.s.size();
        int size4 = arrayList7.size();
        if (size3 + size4 > 0 && (J() > 0 || !arrayList4.isEmpty() || !arrayList2.isEmpty())) {
            if (i != 0) {
                i--;
            } else {
                return null;
            }
        }
        int size5 = arrayList8.size();
        int i6 = 3;
        if (size5 > 3 && this.L0) {
            size5 = 3;
        }
        int size6 = arrayList6.size();
        if (size6 <= 3 || !this.K0) {
            i6 = size6;
        }
        boolean isEmpty = arrayList6.isEmpty();
        int i7 = 0;
        ArrayList arrayList9 = this.O;
        if (isEmpty && arrayList9.isEmpty()) {
            size = 0;
        } else {
            size = arrayList9.size() + i6 + 1;
        }
        if (i >= 0 && i < size3) {
            return this.s.get(i);
        }
        int i8 = i - size3;
        if (i8 >= 0 && i8 < size4) {
            return arrayList7.get(i8);
        }
        int i9 = i8 - size4;
        if (i9 >= 0 && i9 < size5) {
            return arrayList8.get(i9);
        }
        int i10 = i9 - size5;
        if (i10 > 0 && i10 < size) {
            int i11 = i10 - 1;
            if (i11 >= 0 && i11 < arrayList9.size()) {
                return arrayList9.get(i11);
            }
            i2 = i11 - arrayList9.size();
            if (i2 >= 0 && i2 < arrayList6.size()) {
                return arrayList6.get(i2);
            }
        } else {
            i2 = i10 - size;
        }
        ArrayList arrayList10 = this.L;
        if (arrayList10.isEmpty()) {
            size2 = 0;
        } else {
            size2 = arrayList10.size() + 1;
        }
        if (i2 > 0 && i2 <= arrayList10.size()) {
            return arrayList10.get(i2 - 1);
        }
        if (!this.b0 && !arrayList10.isEmpty()) {
            i7 = 1;
        }
        int i12 = i2 - (size2 + i7);
        ArrayList arrayList11 = this.M;
        if (!arrayList11.isEmpty()) {
            arrayList11.size();
        }
        if (i12 > 0 && i12 <= arrayList11.size()) {
            return arrayList11.get(i12 - 1);
        }
        return null;
    }

    public final int J() {
        ArrayList arrayList;
        int i;
        if (this.R) {
            arrayList = this.z0;
        } else {
            arrayList = this.y0;
        }
        if (!arrayList.isEmpty()) {
            i = arrayList.size() + 1;
        } else {
            i = 0;
        }
        return (L() ? 1 : 0) + i;
    }

    public final int K() {
        int i = 0;
        if (this.H0 == 3) {
            return 0;
        }
        ArrayList arrayList = this.y;
        if (!arrayList.isEmpty()) {
            i = arrayList.size() + 1;
        }
        ArrayList arrayList2 = this.N;
        if (!arrayList2.isEmpty()) {
            return arrayList2.size() + 1 + i;
        }
        if (O()) {
            i += J();
            if (!this.R) {
                return i;
            }
        }
        ArrayList arrayList3 = this.J;
        if (!arrayList3.isEmpty()) {
            i = i + 1 + arrayList3.size();
        }
        ArrayList arrayList4 = this.I;
        if (!arrayList4.isEmpty()) {
            i += arrayList4.size() + 1;
        }
        int size = this.s.size();
        int size2 = this.n0.d.size();
        int i2 = i + size + size2;
        if (size + size2 > 0) {
            if (J() > 0 || !arrayList3.isEmpty() || !arrayList.isEmpty()) {
                return i2 + 1;
            }
            return i2;
        }
        return i2;
    }

    public final boolean L() {
        if (!this.R && !zz6.e0(this.w0).m1.isEmpty()) {
            if (this.l0 != 14 || this.v0.E2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean M() {
        if (R() && J() > 0) {
            return true;
        }
        return false;
    }

    public final boolean N(int i) {
        int size;
        int i2;
        int i3;
        int size2;
        ArrayList arrayList;
        if (this.R && this.N.isEmpty()) {
            ArrayList arrayList2 = this.y;
            if (!arrayList2.isEmpty()) {
                i = eu2.l(1, i, arrayList2);
            }
            if (O()) {
                ?? L = L();
                if (this.R) {
                    arrayList = this.z0;
                } else {
                    arrayList = this.y0;
                }
                if (i <= L || (i - 1) - (L == true ? 1 : 0) >= arrayList.size()) {
                    i -= J();
                }
            }
            ro3 ro3Var = this.n0;
            ArrayList arrayList3 = ro3Var.e;
            ArrayList arrayList4 = ro3Var.d;
            int size3 = this.s.size();
            int size4 = arrayList4.size();
            int size5 = ro3Var.j.size();
            int i4 = 3;
            if (size5 > 3 && this.L0) {
                size5 = 3;
            }
            int size6 = arrayList3.size();
            if (size6 <= 3 || !this.K0) {
                i4 = size6;
            }
            boolean isEmpty = arrayList3.isEmpty();
            ArrayList arrayList5 = this.O;
            if (isEmpty && arrayList5.isEmpty()) {
                size = 0;
            } else {
                size = arrayList5.size() + i4 + 1;
            }
            int size7 = this.I.size();
            if (size7 > 0) {
                if (i < 0 || i >= size7) {
                    i -= size7 + 1;
                }
            }
            if (size3 + size4 > 0 && (J() > 0 || !this.J.isEmpty() || !arrayList2.isEmpty())) {
                if (i != 0) {
                    i--;
                }
            }
            if ((i < 0 || i >= size3) && (((i2 = i - size3) < 0 || i2 >= size4) && ((i3 = i2 - size4) <= 0 || i3 >= size5))) {
                int i5 = i3 - size5;
                if (i5 > 0 && i5 < size) {
                    return true;
                }
                int i6 = i5 - size;
                ArrayList arrayList6 = this.L;
                if (arrayList6.isEmpty()) {
                    size2 = 0;
                } else {
                    size2 = arrayList6.size() + 1;
                }
                if (i6 <= 0 || i6 >= size2) {
                    ArrayList arrayList7 = this.M;
                    if (!arrayList7.isEmpty()) {
                        arrayList7.size();
                    }
                    if (this.c != vo3.d || this.d) {
                        arrayList7.isEmpty();
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public final boolean O() {
        if (this.Z != 2 && M()) {
            return true;
        }
        return false;
    }

    public final void P() {
        if ((this.U != 0 && this.S != 0) || this.k0 != this.h0) {
            return;
        }
        el3 el3Var = this.Y;
        if (el3Var != null && el3Var.a() != 0 && !this.b0) {
            U(this.k0, this.d0);
            return;
        }
        V(this.k0, this.d0);
    }

    public final void Q(long j, TLObject tLObject) {
        xo3 xo3Var;
        String str;
        xo3 xo3Var2 = (xo3) this.B0.f(j);
        if (xo3Var2 == null) {
            Object obj = new Object();
            this.B0.k(j, obj);
            xo3Var = obj;
        } else {
            this.x0.remove(xo3Var2);
            xo3Var = xo3Var2;
        }
        this.x0.add(0, xo3Var);
        xo3Var.c = j;
        xo3Var.a = tLObject;
        xo3Var.b = (int) (System.currentTimeMillis() / 1000);
        String str2 = this.Q;
        if (str2 != null) {
            str = str2.trim();
        } else {
            str = null;
        }
        G(str);
        f();
        int i = this.w0;
        cn7.c0(i).a.b(new bo0(i, j, (byte) 2));
    }

    public final boolean R() {
        int i = this.l0;
        if (i != 2 && i != 4 && i != 5 && i != 6 && i != 1 && i != 11 && i != 15) {
            return true;
        }
        return false;
    }

    public final void S() {
        int K;
        ArrayList arrayList = this.O;
        if (!arrayList.isEmpty() && (K = K()) < b()) {
            int size = arrayList.size();
            arrayList.clear();
            q(K + 1, size);
            int size2 = this.n0.e.size();
            if (this.K0) {
                size2 = Math.min(3, size2);
            }
            if (size2 <= 0) {
                s(K);
            }
        }
    }

    public final void T(int r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yo3.T(int, java.lang.String):void");
    }

    public final void U(int i, String str) {
        el3 el3Var = this.Y;
        if (el3Var != null && el3Var.a() != 0 && this.Z != 0) {
            if (!TextUtils.isEmpty(this.d0) || !TextUtils.isEmpty(str)) {
                int i2 = this.U;
                int i3 = this.w0;
                if (i2 != 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(this.U, true);
                    this.U = 0;
                }
                boolean isEmpty = TextUtils.isEmpty(str);
                ArrayList arrayList = this.L;
                if (isEmpty) {
                    this.A0 = null;
                    this.M.clear();
                    arrayList.clear();
                    this.X = 0;
                    this.d0 = null;
                    this.R = false;
                    f();
                } else if (this.l0 != 15) {
                    long a = this.Y.a();
                    k5e k5eVar = new k5e();
                    k5eVar.limit = 20;
                    k5eVar.q = str;
                    k5eVar.filter = new tic((byte) 2);
                    k5eVar.peer = mk7.w1(i3).n1(a);
                    if (str.equals(this.d0) && !arrayList.isEmpty()) {
                        k5eVar.add_offset = arrayList.size();
                    }
                    this.d0 = str;
                    int i4 = 1 + this.X;
                    this.X = i4;
                    this.U = ConnectionsManager.getInstance(i3).sendRequest(k5eVar, new no3(this, str, i4, i, k5eVar, (byte) 0), 2);
                }
            }
        }
    }

    public final void V(int i, String str) {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.Z != 0) {
            if (!TextUtils.isEmpty(this.d0) || !TextUtils.isEmpty(str)) {
                int i2 = this.S;
                int i3 = this.w0;
                boolean z4 = false;
                if (i2 != 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(this.S, true);
                    this.S = 0;
                }
                boolean isEmpty = TextUtils.isEmpty(str);
                ArrayList arrayList = this.M;
                if (!isEmpty && this.Y.a() == 0) {
                    G(str);
                    this.n0.f(this.s, this.z0);
                    if (this.l0 == 15) {
                        int i4 = this.H0 - 1;
                        this.H0 = i4;
                        el3 el3Var = this.Y;
                        if (el3Var != null) {
                            if (i4 > 0) {
                                z4 = true;
                            }
                            el3Var.e(z4, true);
                            this.Y.c();
                            return;
                        }
                        return;
                    }
                    ?? tLMethod = new TLMethod();
                    byte b = this.c.a;
                    if ((b & 2) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tLMethod.broadcasts_only = z;
                    if ((b & 4) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    tLMethod.groups_only = z2;
                    if ((b & 8) != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    tLMethod.users_only = z3;
                    tLMethod.limit = 20;
                    tLMethod.q = str;
                    tLMethod.filter = new tic((byte) 2);
                    tLMethod.flags |= 1;
                    tLMethod.folder_id = this.G0 ? 1 : 0;
                    if (!str.equals(this.d0)) {
                        this.d = false;
                    }
                    if (str.equals(this.d0) && this.e0 == this.c.a && !arrayList.isEmpty() && this.k0 == this.h0) {
                        dc7 dc7Var = (dc7) h50.g(1, arrayList);
                        tLMethod.offset_id = dc7Var.j1();
                        tLMethod.offset_rate = this.g0;
                        tLMethod.offset_peer = mk7.w1(i3).n1(dc7.G1(dc7Var.k.peer_id));
                    } else {
                        tLMethod.offset_rate = 0;
                        tLMethod.offset_id = 0;
                        tLMethod.offset_peer = new TLObject();
                    }
                    this.d0 = str;
                    this.e0 = this.c.a;
                    int i5 = this.T + 1;
                    this.T = i5;
                    this.S = ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new no3(this, str, i5, i, tLMethod, (byte) 1), 2);
                    return;
                }
                this.A0 = null;
                arrayList.clear();
                this.L.clear();
                this.T = 0;
                this.d0 = null;
                this.e0 = (byte) 0;
                this.R = false;
                f();
            }
        }
    }

    public final void W(String str) {
        ArrayList arrayList = this.J;
        arrayList.clear();
        el3 el3Var = this.Y;
        if (el3Var != null && el3Var.a() != 0) {
            if (!TextUtils.isEmpty(str)) {
                ArrayList m = mk7.w1(this.w0).m4.m(-this.Y.a());
                String trim = str.trim();
                for (int i = 0; i < m.size(); i++) {
                    if (m.get(i) != null && ((TLRPC.TL_forumTopic) m.get(i)).title.toLowerCase().contains(trim)) {
                        arrayList.add((TLRPC.TL_forumTopic) m.get(i));
                        ((TLRPC.TL_forumTopic) m.get(i)).searchQuery = trim;
                    }
                }
            }
            f();
        }
    }

    @Override
    public final int b() {
        int i;
        int i2 = 0;
        int i3 = 3;
        if (this.H0 == 3) {
            return 0;
        }
        ArrayList arrayList = this.y;
        if (!arrayList.isEmpty()) {
            i = arrayList.size() + 1;
        } else {
            i = 0;
        }
        ArrayList arrayList2 = this.N;
        if (!arrayList2.isEmpty()) {
            return arrayList2.size() + 1 + i;
        }
        if (O()) {
            i += J();
            if (!this.R) {
                return i;
            }
        }
        ArrayList arrayList3 = this.J;
        if (!arrayList3.isEmpty()) {
            i = i + 1 + arrayList3.size();
        }
        ArrayList arrayList4 = this.I;
        if (!arrayList4.isEmpty()) {
            i += arrayList4.size() + 1;
        }
        int size = this.s.size();
        ro3 ro3Var = this.n0;
        int size2 = ro3Var.d.size();
        int i4 = i + size + size2;
        int size3 = ro3Var.e.size();
        if (size3 > 3 && this.K0) {
            size3 = 3;
        }
        int size4 = this.O.size() + size3;
        int size5 = ro3Var.j.size();
        if (size5 > 3 && this.L0) {
            size5 = 3;
        }
        if (size + size2 > 0 && (J() > 0 || !arrayList3.isEmpty() || !arrayList.isEmpty())) {
            i4++;
        }
        if (size4 != 0) {
            i4 += size4 + 1;
        }
        if (size5 != 0) {
            i4 += size5;
        }
        ArrayList arrayList5 = this.L;
        int size6 = arrayList5.size();
        if (size6 != 0) {
            i4 += size6 + 1 + (!this.b0 ? 1 : 0);
        }
        if (!this.b0) {
            this.c0 = i4;
        }
        ArrayList arrayList6 = this.M;
        int size7 = arrayList6.size();
        if ((this.c != vo3.d || this.d) && arrayList6.isEmpty()) {
            if (!this.d) {
                i3 = 1;
            }
            size7 = i3;
        }
        if (arrayList5.isEmpty() || this.b0) {
            i2 = size7;
        }
        if (i2 != 0) {
            i4 += i2 + 1 + (!this.a0 ? 1 : 0);
        }
        if (this.b0) {
            this.c0 = i4;
        }
        this.F0 = i4;
        return i4;
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yo3.d(int):int");
    }

    @Override
    public final void t(defpackage.ci9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yo3.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        boolean z;
        mme mmeVar;
        int i2 = this.l0;
        boolean z2 = false;
        Activity activity = this.e;
        switch (i) {
            case 0:
                l59 l59Var = new l59(activity, null);
                if (i2 == 3) {
                    z2 = true;
                }
                l59Var.p0 = z2;
                mmeVar = l59Var;
                break;
            case 1:
                mmeVar = new kd5(activity, null);
                break;
            case 2:
            case 9:
                mmeVar = new so3((byte) 0, activity, true);
                break;
            case 3:
                mmeVar = new fwe(activity);
                break;
            case 4:
                lp4 lp4Var = new lp4(activity, null);
                lp4Var.setViewType(1);
                lp4Var.setIsSingleCell(true);
                mmeVar = lp4Var;
                break;
            case 5:
                TextView textView = new TextView(activity);
                textView.setGravity(16);
                textView.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                textView.setTextSize(1, 17.0f);
                ane.X(textView, yle.A6, null);
                mmeVar = textView;
                break;
            case 6:
                ome omeVar = new ome(activity, null, (byte) 6);
                ane.l(omeVar, 20, yle.c6, null);
                omeVar.setTag(9);
                omeVar.setItemAnimator(null);
                omeVar.setLayoutAnimation(null);
                lt ltVar = new lt((byte) 5);
                ltVar.i1(0);
                omeVar.setLayoutManager(ltVar);
                if (i2 == 3) {
                    z = true;
                } else {
                    z = false;
                }
                omeVar.setAdapter(new to3(this.w0, null, this.e, false, z));
                omeVar.setOnItemClickListener(new t(this, (byte) 22));
                omeVar.setOnItemLongClickListener(new qo3(this));
                this.o0 = omeVar;
                mmeVar = omeVar;
                break;
            case 7:
            default:
                mmeVar = new pie(16, activity, false);
                break;
            case 8:
                mmeVar = new l59(activity, null);
                break;
            case 10:
                fd3 fd3Var = new fd3(this, (byte) 18);
                mme mmeVar2 = new mme(activity, (byte) 5);
                mmeVar2.setOrientation(1);
                cg0 cg0Var = new cg0(activity);
                cg0Var.setImageDrawable(new ic9(2131624332, nm.M(120.0f), nm.M(120.0f)));
                mmeVar2.addView(cg0Var, euh.t(120, 120, 1, 0, 27, 0, 0));
                TextView textView2 = new TextView(activity);
                textView2.setTextSize(1, 17.0f);
                int i3 = yle.A6;
                ane.X(textView2, i3, null);
                textView2.setTypeface(nm.o());
                textView2.setText(fj6.M0(2131745278, null));
                textView2.setGravity(17);
                mmeVar2.addView(textView2, euh.t(-1, -2, 1, 0, 8, 0, 9));
                TextView textView3 = new TextView(activity);
                mmeVar2.b = textView3;
                textView3.setTextSize(1, 14.0f);
                ane.X(textView3, i3, null);
                textView3.setText(fj6.a0(null, null, 2131745279, ""));
                textView3.setGravity(17);
                mmeVar2.addView(textView3, euh.t(-1, -2, 1, 0, 0, 0, 14));
                TextView textView4 = new TextView(activity);
                textView4.setPadding(nm.M(12.0f), nm.M(4.0f), nm.M(12.0f), nm.M(4.0f));
                eu2.q(14.0f, 1, 2131745280, textView4, null);
                int i4 = yle.xi;
                ane.X(textView4, i4, null);
                int q1 = yle.q1(0.15f, yle.v0(null, i4, false));
                qw9 h0 = yle.h0(6, 6, 6, 6, 0, q1, q1);
                wme K = ane.K(0.15f, i4);
                textView4.setBackground(h0);
                ane.j(textView4, h0, null, K, null);
                textView4.setOnClickListener(new uh3(fd3Var, (byte) 5));
                mmeVar2.addView(textView4, euh.t(-2, -2, 1, 0, 0, 0, 38));
                this.I0 = mmeVar2;
                textView3.setText(fj6.a0(null, null, 2131745279, this.d0));
                mmeVar = mmeVar2;
                break;
        }
        if (i == 5) {
            mmeVar.setLayoutParams(new oh9(-1, nm.M(86.0f)));
        } else {
            mmeVar.setLayoutParams(new oh9(-1, -2));
        }
        return new ci9(mmeVar);
    }
}
