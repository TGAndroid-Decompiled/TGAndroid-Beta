package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Message;
import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
public final class w55 {
    public static final int F = 0;
    public l17 A;
    public int B;
    public lp3 C;
    public w37 D;
    public final w64 E;
    public final sh3 c;
    public n27 d;
    public f27 e;
    public rrd f;
    public l27 g;
    public final Context h;
    public final jx4 n;
    public final xl4 o;
    public final boolean p;
    public final boolean q;
    public q07 r;
    public final fo8 s;
    public final gh2 t;
    public r27 u;
    public n27 v;
    public n27 w;
    public n27 x;
    public e27 y;
    public l17 z;
    public final t55 a = new t55(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public w55(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w55.<init>(android.content.Context):void");
    }

    public final void a(g27 g27Var, boolean z) {
        if (d(g27Var) == null) {
            m27 m27Var = new m27(g27Var, z);
            this.l.add(m27Var);
            this.a.b(513, m27Var);
            m(m27Var, (ds4) g27Var.n);
            p27.b();
            g27Var.f = this.o;
            g27Var.h(this.z);
        }
    }

    public final String b(m27 m27Var, String str) {
        String p;
        String flattenToShortString = ((ComponentName) m27Var.d.b).flattenToShortString();
        boolean z = m27Var.c;
        if (z) {
            p = str;
        } else {
            p = jo4.p(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((n27) arrayList.get(i)).c.equals(p)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", o40.k("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = p + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            if (((n27) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new h68(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new h68(flattenToShortString, str), p);
        return p;
    }

    public final n27 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            n27 n27Var = (n27) obj;
            if (n27Var != this.v && n27Var.c() == this.s && n27Var.m("android.media.intent.category.LIVE_AUDIO") && !n27Var.m("android.media.intent.category.LIVE_VIDEO") && n27Var.f()) {
                return n27Var;
            }
        }
        return this.v;
    }

    public final m27 d(g27 g27Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m27 m27Var = (m27) obj;
            if (m27Var.a == g27Var) {
                return m27Var;
            }
        }
        return null;
    }

    public final n27 e() {
        n27 n27Var = this.d;
        if (n27Var != null) {
            return n27Var;
        }
        trb.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            r27 r27Var = this.u;
            if (r27Var == null || r27Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<n27> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (n27 n27Var : unmodifiableList) {
                hashSet.add(n27Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    f27 f27Var = (f27) entry.getValue();
                    f27Var.h(0);
                    f27Var.d();
                    it.remove();
                }
            }
            for (n27 n27Var2 : unmodifiableList) {
                if (!hashMap.containsKey(n27Var2.c)) {
                    f27 e = n27Var2.c().e(n27Var2.b, this.d.b);
                    e.e();
                    hashMap.put(n27Var2.c, e);
                }
            }
        }
    }

    public final void h(w55 w55Var, n27 n27Var, f27 f27Var, int i, n27 n27Var2, ArrayList arrayList) {
        rrd rrdVar;
        l27 l27Var = this.g;
        if (l27Var != null) {
            l27Var.a();
            this.g = null;
        }
        l27 l27Var2 = new l27(w55Var, n27Var, f27Var, i, n27Var2, arrayList);
        this.g = l27Var2;
        if (l27Var2.b == 3 && (rrdVar = this.f) != null) {
            n27 n27Var3 = this.d;
            n27 n27Var4 = (n27) l27Var2.g;
            rrd.c.b("Prepare transfer from Route(%s) to Route(%s)", n27Var3, n27Var4);
            ?? obj = new Object();
            obj.c = new Object();
            jb1 jb1Var = new jb1(obj);
            ib1 ib1Var = jb1Var.b;
            obj.b = jb1Var;
            obj.a = sqd.class;
            try {
                obj.a = Boolean.valueOf(rrdVar.b.post(new re1(rrdVar, n27Var3, n27Var4, obj, (byte) 2)));
            } catch (Exception e) {
                ib1Var.l(e);
            }
            l27 l27Var3 = this.g;
            w55 w55Var2 = (w55) ((WeakReference) l27Var3.j).get();
            if (w55Var2 != null && w55Var2.g == l27Var3) {
                if (((jb1) l27Var3.k) == null) {
                    l27Var3.k = jb1Var;
                    k27 k27Var = new k27(l27Var3, (byte) 0);
                    t55 t55Var = w55Var2.a;
                    Objects.requireNonNull(t55Var);
                    ib1Var.b(k27Var, new wg2(t55Var, (byte) 2));
                    return;
                }
                trb.b("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            l27Var3.a();
            return;
        }
        l27Var2.b();
    }

    public final void i(n27 n27Var, int i) {
        if (!this.j.contains(n27Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + n27Var);
        } else if (!n27Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + n27Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                g27 c = n27Var.c();
                q07 q07Var = this.r;
                if (c == q07Var && this.d != n27Var) {
                    q07Var.s(n27Var.b);
                    return;
                }
            }
            j(n27Var, i);
        }
    }

    public final void j(n27 n27Var, int i) {
        ds4 ds4Var;
        if (this.d == n27Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            e27 e27Var = this.y;
            if (e27Var != null) {
                e27Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (ds4Var = n27Var.a.e) != null && ds4Var.c) {
            e27 c = n27Var.c().c(n27Var.b);
            if (c != null) {
                Executor g = td.g(this.h);
                w64 w64Var = this.E;
                synchronized (c.a) {
                    if (g != null) {
                        if (w64Var != null) {
                            c.b = g;
                            c.c = w64Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                j17 j17Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new c27(c, w64Var, j17Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = n27Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + n27Var);
        }
        f27 d = n27Var.c().d(n27Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = n27Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new h68(null, n27Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, n27Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w55.k():void");
    }

    public final void l() {
        int i;
        n27 n27Var = this.d;
        if (n27Var != null) {
            int i2 = n27Var.p;
            jx4 jx4Var = this.n;
            jx4Var.a = i2;
            jx4Var.b = n27Var.q;
            int i3 = 0;
            if (n27Var.e() && !p27.g()) {
                i = 0;
            } else {
                i = n27Var.o;
            }
            jx4Var.c = i;
            jx4Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                jx4Var.e = q07.p(this.e);
            } else {
                jx4Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                lp3 lp3Var = this.C;
                if (lp3Var != null) {
                    n27 n27Var2 = this.d;
                    n27 n27Var3 = this.v;
                    if (n27Var3 != null) {
                        if (n27Var2 != n27Var3 && n27Var2 != this.w) {
                            if (jx4Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = jx4Var.b;
                            int i6 = jx4Var.a;
                            String str = (String) jx4Var.e;
                            w37 w37Var = (w37) lp3Var.b;
                            if (w37Var != null) {
                                p14 p14Var = (p14) lp3Var.c;
                                if (p14Var != null && i4 == 0 && i5 == 0) {
                                    p14Var.c = i6;
                                    xyc.a(p14Var.b(), i6);
                                    return;
                                }
                                p14 p14Var2 = new p14(lp3Var, i4, i5, i6, str);
                                lp3Var.c = p14Var2;
                                ((j37) w37Var.b).a.setPlaybackToRemote(p14Var2.b());
                                return;
                            }
                            return;
                        }
                        lp3Var.o();
                        return;
                    }
                    trb.b("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((v55) arrayList.get(0)).getClass();
            throw null;
        }
        lp3 lp3Var2 = this.C;
        if (lp3Var2 != null) {
            lp3Var2.o();
        }
    }

    public final void m(defpackage.m27 r20, defpackage.ds4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w55.m(m27, ds4):void");
    }

    public final int n(n27 n27Var, j17 j17Var) {
        int i = n27Var.i(j17Var);
        if (i != 0) {
            int i2 = i & 1;
            t55 t55Var = this.a;
            if (i2 != 0) {
                t55Var.b(259, n27Var);
            }
            if ((i & 2) != 0) {
                t55Var.b(260, n27Var);
            }
            if ((i & 4) != 0) {
                t55Var.b(261, n27Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        n27 n27Var = this.v;
        if (n27Var != null && !n27Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        n27 n27Var2 = this.v;
        fo8 fo8Var = this.s;
        ArrayList arrayList = this.j;
        if (n27Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                n27 n27Var3 = (n27) obj;
                if (n27Var3.c() == fo8Var && n27Var3.b.equals("DEFAULT_ROUTE") && n27Var3.f()) {
                    this.v = n27Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        n27 n27Var4 = this.w;
        if (n27Var4 != null && !n27Var4.f()) {
            Log.i("GlobalMediaRouter", "Clearing the bluetooth route because it is no longer selectable: " + this.w);
            this.w = null;
        }
        if (this.w == null) {
            int size2 = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size2) {
                    break;
                }
                Object obj2 = arrayList.get(i2);
                i2++;
                n27 n27Var5 = (n27) obj2;
                if (n27Var5.c() == fo8Var && n27Var5.m("android.media.intent.category.LIVE_AUDIO") && !n27Var5.m("android.media.intent.category.LIVE_VIDEO") && n27Var5.f()) {
                    this.w = n27Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        n27 n27Var6 = this.d;
        if (n27Var6 != null && n27Var6.g) {
            if (z) {
                g();
                l();
                return;
            }
            return;
        }
        Log.i("GlobalMediaRouter", "Unselecting the current route because it is no longer selectable: " + this.d);
        j(c(), 0);
    }
}
