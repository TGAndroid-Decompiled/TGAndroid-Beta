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
public final class y55 {
    public static final int F = 0;
    public n17 A;
    public int B;
    public lp3 C;
    public y37 D;
    public final w64 E;
    public final sh3 c;
    public p27 d;
    public h27 e;
    public trd f;
    public n27 g;
    public final Context h;
    public final lx4 n;
    public final xl4 o;
    public final boolean p;
    public final boolean q;
    public s07 r;
    public final ho8 s;
    public final gh2 t;
    public t27 u;
    public p27 v;
    public p27 w;
    public p27 x;
    public g27 y;
    public n17 z;
    public final v55 a = new v55(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public y55(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y55.<init>(android.content.Context):void");
    }

    public final void a(i27 i27Var, boolean z) {
        if (d(i27Var) == null) {
            o27 o27Var = new o27(i27Var, z);
            this.l.add(o27Var);
            this.a.b(513, o27Var);
            m(o27Var, (ds4) i27Var.n);
            r27.b();
            i27Var.f = this.o;
            i27Var.h(this.z);
        }
    }

    public final String b(o27 o27Var, String str) {
        String p;
        String flattenToShortString = ((ComponentName) o27Var.d.b).flattenToShortString();
        boolean z = o27Var.c;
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
                    if (((p27) arrayList.get(i)).c.equals(p)) {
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
                            if (((p27) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new j68(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new j68(flattenToShortString, str), p);
        return p;
    }

    public final p27 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p27 p27Var = (p27) obj;
            if (p27Var != this.v && p27Var.c() == this.s && p27Var.m("android.media.intent.category.LIVE_AUDIO") && !p27Var.m("android.media.intent.category.LIVE_VIDEO") && p27Var.f()) {
                return p27Var;
            }
        }
        return this.v;
    }

    public final o27 d(i27 i27Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o27 o27Var = (o27) obj;
            if (o27Var.a == i27Var) {
                return o27Var;
            }
        }
        return null;
    }

    public final p27 e() {
        p27 p27Var = this.d;
        if (p27Var != null) {
            return p27Var;
        }
        vrb.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            t27 t27Var = this.u;
            if (t27Var == null || t27Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<p27> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (p27 p27Var : unmodifiableList) {
                hashSet.add(p27Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    h27 h27Var = (h27) entry.getValue();
                    h27Var.h(0);
                    h27Var.d();
                    it.remove();
                }
            }
            for (p27 p27Var2 : unmodifiableList) {
                if (!hashMap.containsKey(p27Var2.c)) {
                    h27 e = p27Var2.c().e(p27Var2.b, this.d.b);
                    e.e();
                    hashMap.put(p27Var2.c, e);
                }
            }
        }
    }

    public final void h(y55 y55Var, p27 p27Var, h27 h27Var, int i, p27 p27Var2, ArrayList arrayList) {
        trd trdVar;
        n27 n27Var = this.g;
        if (n27Var != null) {
            n27Var.a();
            this.g = null;
        }
        n27 n27Var2 = new n27(y55Var, p27Var, h27Var, i, p27Var2, arrayList);
        this.g = n27Var2;
        if (n27Var2.b == 3 && (trdVar = this.f) != null) {
            p27 p27Var3 = this.d;
            p27 p27Var4 = (p27) n27Var2.g;
            trd.c.b("Prepare transfer from Route(%s) to Route(%s)", p27Var3, p27Var4);
            ?? obj = new Object();
            obj.c = new Object();
            jb1 jb1Var = new jb1(obj);
            ib1 ib1Var = jb1Var.b;
            obj.b = jb1Var;
            obj.a = uqd.class;
            try {
                obj.a = Boolean.valueOf(trdVar.b.post(new re1(trdVar, p27Var3, p27Var4, obj, (byte) 2)));
            } catch (Exception e) {
                ib1Var.l(e);
            }
            n27 n27Var3 = this.g;
            y55 y55Var2 = (y55) ((WeakReference) n27Var3.j).get();
            if (y55Var2 != null && y55Var2.g == n27Var3) {
                if (((jb1) n27Var3.k) == null) {
                    n27Var3.k = jb1Var;
                    m27 m27Var = new m27(n27Var3, (byte) 0);
                    v55 v55Var = y55Var2.a;
                    Objects.requireNonNull(v55Var);
                    ib1Var.b(m27Var, new wg2(v55Var, (byte) 2));
                    return;
                }
                vrb.b("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            n27Var3.a();
            return;
        }
        n27Var2.b();
    }

    public final void i(p27 p27Var, int i) {
        if (!this.j.contains(p27Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + p27Var);
        } else if (!p27Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + p27Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                i27 c = p27Var.c();
                s07 s07Var = this.r;
                if (c == s07Var && this.d != p27Var) {
                    s07Var.s(p27Var.b);
                    return;
                }
            }
            j(p27Var, i);
        }
    }

    public final void j(p27 p27Var, int i) {
        ds4 ds4Var;
        if (this.d == p27Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            g27 g27Var = this.y;
            if (g27Var != null) {
                g27Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (ds4Var = p27Var.a.e) != null && ds4Var.c) {
            g27 c = p27Var.c().c(p27Var.b);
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
                                l17 l17Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new e27(c, w64Var, l17Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = p27Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + p27Var);
        }
        h27 d = p27Var.c().d(p27Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = p27Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new j68(null, p27Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, p27Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y55.k():void");
    }

    public final void l() {
        int i;
        p27 p27Var = this.d;
        if (p27Var != null) {
            int i2 = p27Var.p;
            lx4 lx4Var = this.n;
            lx4Var.a = i2;
            lx4Var.b = p27Var.q;
            int i3 = 0;
            if (p27Var.e() && !r27.g()) {
                i = 0;
            } else {
                i = p27Var.o;
            }
            lx4Var.c = i;
            lx4Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                lx4Var.e = s07.p(this.e);
            } else {
                lx4Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                lp3 lp3Var = this.C;
                if (lp3Var != null) {
                    p27 p27Var2 = this.d;
                    p27 p27Var3 = this.v;
                    if (p27Var3 != null) {
                        if (p27Var2 != p27Var3 && p27Var2 != this.w) {
                            if (lx4Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = lx4Var.b;
                            int i6 = lx4Var.a;
                            String str = (String) lx4Var.e;
                            y37 y37Var = (y37) lp3Var.b;
                            if (y37Var != null) {
                                p14 p14Var = (p14) lp3Var.c;
                                if (p14Var != null && i4 == 0 && i5 == 0) {
                                    p14Var.c = i6;
                                    zyc.a(p14Var.b(), i6);
                                    return;
                                }
                                p14 p14Var2 = new p14(lp3Var, i4, i5, i6, str);
                                lp3Var.c = p14Var2;
                                ((l37) y37Var.b).a.setPlaybackToRemote(p14Var2.b());
                                return;
                            }
                            return;
                        }
                        lp3Var.o();
                        return;
                    }
                    vrb.b("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((x55) arrayList.get(0)).getClass();
            throw null;
        }
        lp3 lp3Var2 = this.C;
        if (lp3Var2 != null) {
            lp3Var2.o();
        }
    }

    public final void m(defpackage.o27 r20, defpackage.ds4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y55.m(o27, ds4):void");
    }

    public final int n(p27 p27Var, l17 l17Var) {
        int i = p27Var.i(l17Var);
        if (i != 0) {
            int i2 = i & 1;
            v55 v55Var = this.a;
            if (i2 != 0) {
                v55Var.b(259, p27Var);
            }
            if ((i & 2) != 0) {
                v55Var.b(260, p27Var);
            }
            if ((i & 4) != 0) {
                v55Var.b(261, p27Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        p27 p27Var = this.v;
        if (p27Var != null && !p27Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        p27 p27Var2 = this.v;
        ho8 ho8Var = this.s;
        ArrayList arrayList = this.j;
        if (p27Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                p27 p27Var3 = (p27) obj;
                if (p27Var3.c() == ho8Var && p27Var3.b.equals("DEFAULT_ROUTE") && p27Var3.f()) {
                    this.v = p27Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        p27 p27Var4 = this.w;
        if (p27Var4 != null && !p27Var4.f()) {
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
                p27 p27Var5 = (p27) obj2;
                if (p27Var5.c() == ho8Var && p27Var5.m("android.media.intent.category.LIVE_AUDIO") && !p27Var5.m("android.media.intent.category.LIVE_VIDEO") && p27Var5.f()) {
                    this.w = p27Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        p27 p27Var6 = this.d;
        if (p27Var6 != null && p27Var6.g) {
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
