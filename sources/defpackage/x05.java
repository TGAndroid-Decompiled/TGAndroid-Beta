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
public final class x05 {
    public static final int F = 0;
    public kw6 A;
    public int B;
    public zm3 C;
    public vy6 D;
    public final e44 E;
    public final hf3 c;
    public nx6 d;
    public ex6 e;
    public ljd f;
    public lx6 g;
    public final Context h;
    public final aj6 n;
    public final ui4 o;
    public final boolean p;
    public final boolean q;
    public ov6 r;
    public final mh8 s;
    public final if2 t;
    public rx6 u;
    public nx6 v;
    public nx6 w;
    public nx6 x;
    public dx6 y;
    public kw6 z;
    public final u05 a = new u05(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public x05(android.content.Context r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x05.<init>(android.content.Context):void");
    }

    public final void a(fx6 fx6Var, boolean z) {
        if (d(fx6Var) == null) {
            mx6 mx6Var = new mx6(fx6Var, z);
            this.l.add(mx6Var);
            this.a.b(513, mx6Var);
            m(mx6Var, (dp4) fx6Var.n);
            px6.b();
            fx6Var.f = this.o;
            fx6Var.h(this.z);
        }
    }

    public final String b(mx6 mx6Var, String str) {
        String p;
        String flattenToShortString = ((ComponentName) mx6Var.d.b).flattenToShortString();
        boolean z = mx6Var.c;
        if (z) {
            p = str;
        } else {
            p = me4.p(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((nx6) arrayList.get(i)).c.equals(p)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", b00.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = p + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            if (((nx6) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new pz7(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new pz7(flattenToShortString, str), p);
        return p;
    }

    public final nx6 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nx6 nx6Var = (nx6) obj;
            if (nx6Var != this.v && nx6Var.c() == this.s && nx6Var.m("android.media.intent.category.LIVE_AUDIO") && !nx6Var.m("android.media.intent.category.LIVE_VIDEO") && nx6Var.f()) {
                return nx6Var;
            }
        }
        return this.v;
    }

    public final mx6 d(fx6 fx6Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mx6 mx6Var = (mx6) obj;
            if (mx6Var.a == fx6Var) {
                return mx6Var;
            }
        }
        return null;
    }

    public final nx6 e() {
        nx6 nx6Var = this.d;
        if (nx6Var != null) {
            return nx6Var;
        }
        wtb.i("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            rx6 rx6Var = this.u;
            if (rx6Var == null || rx6Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<nx6> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (nx6 nx6Var : unmodifiableList) {
                hashSet.add(nx6Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    ex6 ex6Var = (ex6) entry.getValue();
                    ex6Var.h(0);
                    ex6Var.d();
                    it.remove();
                }
            }
            for (nx6 nx6Var2 : unmodifiableList) {
                if (!hashMap.containsKey(nx6Var2.c)) {
                    ex6 e = nx6Var2.c().e(nx6Var2.b, this.d.b);
                    e.e();
                    hashMap.put(nx6Var2.c, e);
                }
            }
        }
    }

    public final void h(x05 x05Var, nx6 nx6Var, ex6 ex6Var, int i, nx6 nx6Var2, ArrayList arrayList) {
        ljd ljdVar;
        lx6 lx6Var = this.g;
        if (lx6Var != null) {
            lx6Var.e();
            this.g = null;
        }
        lx6 lx6Var2 = new lx6(x05Var, nx6Var, ex6Var, i, nx6Var2, arrayList);
        this.g = lx6Var2;
        if (lx6Var2.b == 3 && (ljdVar = this.f) != null) {
            nx6 nx6Var3 = this.d;
            nx6 nx6Var4 = (nx6) lx6Var2.h;
            ljd.c.b("Prepare transfer from Route(%s) to Route(%s)", nx6Var3, nx6Var4);
            ?? obj = new Object();
            obj.c = new Object();
            x91 x91Var = new x91(obj);
            w91 w91Var = x91Var.b;
            obj.b = x91Var;
            obj.a = mid.class;
            try {
                obj.a = Boolean.valueOf(ljdVar.b.post(new fd1(ljdVar, nx6Var3, nx6Var4, obj, (byte) 1)));
            } catch (Exception e) {
                w91Var.l(e);
            }
            lx6 lx6Var3 = this.g;
            x05 x05Var2 = (x05) ((WeakReference) lx6Var3.s).get();
            if (x05Var2 != null && x05Var2.g == lx6Var3) {
                if (((x91) lx6Var3.w) == null) {
                    lx6Var3.w = x91Var;
                    kx6 kx6Var = new kx6(lx6Var3, (byte) 0);
                    u05 u05Var = x05Var2.a;
                    Objects.requireNonNull(u05Var);
                    w91Var.b(kx6Var, new ye2(u05Var, (byte) 2));
                    return;
                }
                wtb.i("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            lx6Var3.e();
            return;
        }
        lx6Var2.j();
    }

    public final void i(nx6 nx6Var, int i) {
        if (!this.j.contains(nx6Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + nx6Var);
        } else if (!nx6Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + nx6Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                fx6 c = nx6Var.c();
                ov6 ov6Var = this.r;
                if (c == ov6Var && this.d != nx6Var) {
                    ov6Var.s(nx6Var.b);
                    return;
                }
            }
            j(nx6Var, i);
        }
    }

    public final void j(nx6 nx6Var, int i) {
        dp4 dp4Var;
        if (this.d == nx6Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            dx6 dx6Var = this.y;
            if (dx6Var != null) {
                dx6Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (dp4Var = nx6Var.a.e) != null && dp4Var.c) {
            dx6 c = nx6Var.c().c(nx6Var.b);
            if (c != null) {
                Executor g = rr.g(this.h);
                e44 e44Var = this.E;
                synchronized (c.a) {
                    if (g != null) {
                        if (e44Var != null) {
                            c.b = g;
                            c.c = e44Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                iw6 iw6Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new bx6(c, e44Var, iw6Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = nx6Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + nx6Var);
        }
        ex6 d = nx6Var.c().d(nx6Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = nx6Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new pz7(null, nx6Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, nx6Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x05.k():void");
    }

    public final void l() {
        int i;
        nx6 nx6Var = this.d;
        if (nx6Var != null) {
            int i2 = nx6Var.p;
            aj6 aj6Var = this.n;
            aj6Var.a = i2;
            aj6Var.b = nx6Var.q;
            int i3 = 0;
            if (nx6Var.e() && !px6.g()) {
                i = 0;
            } else {
                i = nx6Var.o;
            }
            aj6Var.c = i;
            aj6Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                aj6Var.e = ov6.p(this.e);
            } else {
                aj6Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                zm3 zm3Var = this.C;
                if (zm3Var != null) {
                    nx6 nx6Var2 = this.d;
                    nx6 nx6Var3 = this.v;
                    if (nx6Var3 != null) {
                        if (nx6Var2 != nx6Var3 && nx6Var2 != this.w) {
                            if (aj6Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = aj6Var.b;
                            int i6 = aj6Var.a;
                            String str = (String) aj6Var.e;
                            vy6 vy6Var = (vy6) zm3Var.b;
                            if (vy6Var != null) {
                                xy3 xy3Var = (xy3) zm3Var.c;
                                if (xy3Var != null && i4 == 0 && i5 == 0) {
                                    xy3Var.c = i6;
                                    crc.a(xy3Var.b(), i6);
                                    return;
                                }
                                xy3 xy3Var2 = new xy3(zm3Var, i4, i5, i6, str);
                                zm3Var.c = xy3Var2;
                                ((iy6) vy6Var.b).a.setPlaybackToRemote(xy3Var2.b());
                                return;
                            }
                            return;
                        }
                        zm3Var.o();
                        return;
                    }
                    wtb.i("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((w05) arrayList.get(0)).getClass();
            throw null;
        }
        zm3 zm3Var2 = this.C;
        if (zm3Var2 != null) {
            zm3Var2.o();
        }
    }

    public final void m(defpackage.mx6 r20, defpackage.dp4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x05.m(mx6, dp4):void");
    }

    public final int n(nx6 nx6Var, iw6 iw6Var) {
        int i = nx6Var.i(iw6Var);
        if (i != 0) {
            int i2 = i & 1;
            u05 u05Var = this.a;
            if (i2 != 0) {
                u05Var.b(259, nx6Var);
            }
            if ((i & 2) != 0) {
                u05Var.b(260, nx6Var);
            }
            if ((i & 4) != 0) {
                u05Var.b(261, nx6Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        nx6 nx6Var = this.v;
        if (nx6Var != null && !nx6Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        nx6 nx6Var2 = this.v;
        mh8 mh8Var = this.s;
        ArrayList arrayList = this.j;
        if (nx6Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                nx6 nx6Var3 = (nx6) obj;
                if (nx6Var3.c() == mh8Var && nx6Var3.b.equals("DEFAULT_ROUTE") && nx6Var3.f()) {
                    this.v = nx6Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        nx6 nx6Var4 = this.w;
        if (nx6Var4 != null && !nx6Var4.f()) {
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
                nx6 nx6Var5 = (nx6) obj2;
                if (nx6Var5.c() == mh8Var && nx6Var5.m("android.media.intent.category.LIVE_AUDIO") && !nx6Var5.m("android.media.intent.category.LIVE_VIDEO") && nx6Var5.f()) {
                    this.w = nx6Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        nx6 nx6Var6 = this.d;
        if (nx6Var6 != null && nx6Var6.g) {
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
