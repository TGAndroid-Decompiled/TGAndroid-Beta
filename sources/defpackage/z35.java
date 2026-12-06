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
public final class z35 {
    public static final int F = 0;
    public uz6 A;
    public int B;
    public uo3 C;
    public f27 D;
    public final pm4 E;
    public final ch3 c;
    public x07 d;
    public o07 e;
    public bpd f;
    public v07 g;
    public final Context h;
    public final qw4 n;
    public final kt4 o;
    public final boolean p;
    public final boolean q;
    public yy6 r;
    public final em8 s;
    public final ug2 t;
    public b17 u;
    public x07 v;
    public x07 w;
    public x07 x;
    public n07 y;
    public uz6 z;
    public final w35 a = new w35(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public z35(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z35.<init>(android.content.Context):void");
    }

    public final void a(p07 p07Var, boolean z) {
        if (d(p07Var) == null) {
            w07 w07Var = new w07(p07Var, z);
            this.l.add(w07Var);
            this.a.b(513, w07Var);
            m(w07Var, (jr4) p07Var.n);
            z07.b();
            p07Var.f = this.o;
            p07Var.h(this.z);
        }
    }

    public final String b(w07 w07Var, String str) {
        String p;
        String flattenToShortString = ((ComponentName) w07Var.d.b).flattenToShortString();
        boolean z = w07Var.c;
        if (z) {
            p = str;
        } else {
            p = xg4.p(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((x07) arrayList.get(i)).c.equals(p)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", f10.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = p + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            if (((x07) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new f48(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new f48(flattenToShortString, str), p);
        return p;
    }

    public final x07 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            x07 x07Var = (x07) obj;
            if (x07Var != this.v && x07Var.c() == this.s && x07Var.m("android.media.intent.category.LIVE_AUDIO") && !x07Var.m("android.media.intent.category.LIVE_VIDEO") && x07Var.f()) {
                return x07Var;
            }
        }
        return this.v;
    }

    public final w07 d(p07 p07Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            w07 w07Var = (w07) obj;
            if (w07Var.a == p07Var) {
                return w07Var;
            }
        }
        return null;
    }

    public final x07 e() {
        x07 x07Var = this.d;
        if (x07Var != null) {
            return x07Var;
        }
        fpb.c("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            b17 b17Var = this.u;
            if (b17Var == null || b17Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<x07> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (x07 x07Var : unmodifiableList) {
                hashSet.add(x07Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    o07 o07Var = (o07) entry.getValue();
                    o07Var.h(0);
                    o07Var.d();
                    it.remove();
                }
            }
            for (x07 x07Var2 : unmodifiableList) {
                if (!hashMap.containsKey(x07Var2.c)) {
                    o07 e = x07Var2.c().e(x07Var2.b, this.d.b);
                    e.e();
                    hashMap.put(x07Var2.c, e);
                }
            }
        }
    }

    public final void h(z35 z35Var, x07 x07Var, o07 o07Var, int i, x07 x07Var2, ArrayList arrayList) {
        bpd bpdVar;
        v07 v07Var = this.g;
        if (v07Var != null) {
            v07Var.f();
            this.g = null;
        }
        v07 v07Var2 = new v07(z35Var, x07Var, o07Var, i, x07Var2, arrayList);
        this.g = v07Var2;
        if (v07Var2.b == 3 && (bpdVar = this.f) != null) {
            x07 x07Var3 = this.d;
            x07 x07Var4 = (x07) v07Var2.h;
            bpd.c.b("Prepare transfer from Route(%s) to Route(%s)", x07Var3, x07Var4);
            ?? obj = new Object();
            obj.c = new Object();
            bb1 bb1Var = new bb1(obj);
            ab1 ab1Var = bb1Var.b;
            obj.b = bb1Var;
            obj.a = cod.class;
            try {
                obj.a = Boolean.valueOf(bpdVar.b.post(new je1(bpdVar, x07Var3, x07Var4, obj, (byte) 2)));
            } catch (Exception e) {
                ab1Var.l(e);
            }
            v07 v07Var3 = this.g;
            z35 z35Var2 = (z35) ((WeakReference) v07Var3.s).get();
            if (z35Var2 != null && z35Var2.g == v07Var3) {
                if (((bb1) v07Var3.w) == null) {
                    v07Var3.w = bb1Var;
                    u07 u07Var = new u07(v07Var3, (byte) 0);
                    w35 w35Var = z35Var2.a;
                    Objects.requireNonNull(w35Var);
                    ab1Var.b(u07Var, new kg2(w35Var, (byte) 2));
                    return;
                }
                fpb.c("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            v07Var3.f();
            return;
        }
        v07Var2.m();
    }

    public final void i(x07 x07Var, int i) {
        if (!this.j.contains(x07Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + x07Var);
        } else if (!x07Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + x07Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                p07 c = x07Var.c();
                yy6 yy6Var = this.r;
                if (c == yy6Var && this.d != x07Var) {
                    yy6Var.s(x07Var.b);
                    return;
                }
            }
            j(x07Var, i);
        }
    }

    public final void j(x07 x07Var, int i) {
        jr4 jr4Var;
        if (this.d == x07Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            n07 n07Var = this.y;
            if (n07Var != null) {
                n07Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (jr4Var = x07Var.a.e) != null && jr4Var.c) {
            n07 c = x07Var.c().c(x07Var.b);
            if (c != null) {
                Executor g = js.g(this.h);
                pm4 pm4Var = this.E;
                synchronized (c.a) {
                    if (g != null) {
                        if (pm4Var != null) {
                            c.b = g;
                            c.c = pm4Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                sz6 sz6Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new l07(c, pm4Var, sz6Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = x07Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + x07Var);
        }
        o07 d = x07Var.c().d(x07Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = x07Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new f48(null, x07Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, x07Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z35.k():void");
    }

    public final void l() {
        int i;
        x07 x07Var = this.d;
        if (x07Var != null) {
            int i2 = x07Var.p;
            qw4 qw4Var = this.n;
            qw4Var.a = i2;
            qw4Var.b = x07Var.q;
            int i3 = 0;
            if (x07Var.e() && !z07.g()) {
                i = 0;
            } else {
                i = x07Var.o;
            }
            qw4Var.c = i;
            qw4Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                qw4Var.e = yy6.p(this.e);
            } else {
                qw4Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                uo3 uo3Var = this.C;
                if (uo3Var != null) {
                    x07 x07Var2 = this.d;
                    x07 x07Var3 = this.v;
                    if (x07Var3 != null) {
                        if (x07Var2 != x07Var3 && x07Var2 != this.w) {
                            if (qw4Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = qw4Var.b;
                            int i6 = qw4Var.a;
                            String str = (String) qw4Var.e;
                            f27 f27Var = (f27) uo3Var.b;
                            if (f27Var != null) {
                                w04 w04Var = (w04) uo3Var.c;
                                if (w04Var != null && i4 == 0 && i5 == 0) {
                                    w04Var.c = i6;
                                    iwc.a(w04Var.b(), i6);
                                    return;
                                }
                                w04 w04Var2 = new w04(uo3Var, i4, i5, i6, str);
                                uo3Var.c = w04Var2;
                                ((s17) f27Var.b).a.setPlaybackToRemote(w04Var2.b());
                                return;
                            }
                            return;
                        }
                        uo3Var.o();
                        return;
                    }
                    fpb.c("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((y35) arrayList.get(0)).getClass();
            throw null;
        }
        uo3 uo3Var2 = this.C;
        if (uo3Var2 != null) {
            uo3Var2.o();
        }
    }

    public final void m(defpackage.w07 r20, defpackage.jr4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z35.m(w07, jr4):void");
    }

    public final int n(x07 x07Var, sz6 sz6Var) {
        int i = x07Var.i(sz6Var);
        if (i != 0) {
            int i2 = i & 1;
            w35 w35Var = this.a;
            if (i2 != 0) {
                w35Var.b(259, x07Var);
            }
            if ((i & 2) != 0) {
                w35Var.b(260, x07Var);
            }
            if ((i & 4) != 0) {
                w35Var.b(261, x07Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        x07 x07Var = this.v;
        if (x07Var != null && !x07Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        x07 x07Var2 = this.v;
        em8 em8Var = this.s;
        ArrayList arrayList = this.j;
        if (x07Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                x07 x07Var3 = (x07) obj;
                if (x07Var3.c() == em8Var && x07Var3.b.equals("DEFAULT_ROUTE") && x07Var3.f()) {
                    this.v = x07Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        x07 x07Var4 = this.w;
        if (x07Var4 != null && !x07Var4.f()) {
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
                x07 x07Var5 = (x07) obj2;
                if (x07Var5.c() == em8Var && x07Var5.m("android.media.intent.category.LIVE_AUDIO") && !x07Var5.m("android.media.intent.category.LIVE_VIDEO") && x07Var5.f()) {
                    this.w = x07Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        x07 x07Var6 = this.d;
        if (x07Var6 != null && x07Var6.g) {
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
