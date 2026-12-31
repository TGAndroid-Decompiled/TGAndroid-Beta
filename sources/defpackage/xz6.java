package defpackage;

import android.content.ComponentName;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
public final class xz6 {
    public final wz6 a;
    public final String b;
    public final String c;
    public String d;
    public String e;
    public Uri f;
    public boolean g;
    public final boolean h;
    public int i;
    public boolean j;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public Bundle s;
    public IntentSender t;
    public ty6 u;
    public cu w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public xz6(wz6 wz6Var, String str, String str2, boolean z) {
        this.a = wz6Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static oz6 a() {
        zz6.b();
        pz6 pz6Var = zz6.c().e;
        if (pz6Var instanceof oz6) {
            return (oz6) pz6Var;
        }
        return null;
    }

    public final ej4 b(xz6 xz6Var) {
        if (xz6Var != null) {
            String str = xz6Var.c;
            cu cuVar = this.w;
            if (cuVar == null || !cuVar.containsKey(str)) {
                return null;
            }
            return new ej4((nz6) this.w.get(str), (byte) 17);
        }
        scg.i("route must not be null");
        return null;
    }

    public final qz6 c() {
        zz6.b();
        return this.a.a;
    }

    public final boolean d() {
        zz6.b();
        xz6 xz6Var = zz6.c().v;
        if (xz6Var != null) {
            if (xz6Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((lh3) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        une.b("There is no default route.  The media router has not yet been fully initialized.");
        return false;
    }

    public final boolean e() {
        if (DesugarCollections.unmodifiableList(this.v).size() >= 1) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        if (this.u != null && this.g) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        zz6.b();
        if (zz6.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(rz6 rz6Var) {
        if (rz6Var != null) {
            zz6.b();
            rz6Var.a();
            if (!rz6Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : rz6Var.b) {
                            if (intentFilter.hasCategory(str)) {
                                return true;
                            }
                        }
                        continue;
                    }
                }
            }
            return false;
        }
        qf6.j("selector must not be null");
        return false;
    }

    public final int i(defpackage.ty6 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz6.i(ty6):int");
    }

    public final void j(int i) {
        pz6 pz6Var;
        pz6 pz6Var2;
        zz6.b();
        t45 c = zz6.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (pz6Var2 = c.e) != null) {
            pz6Var2.f(min);
        } else if (!hashMap.isEmpty() && (pz6Var = (pz6) hashMap.get(this.c)) != null) {
            pz6Var.f(min);
        }
    }

    public final void k(int i) {
        pz6 pz6Var;
        pz6 pz6Var2;
        zz6.b();
        if (i != 0) {
            t45 c = zz6.c();
            HashMap hashMap = c.b;
            if (this == c.d && (pz6Var2 = c.e) != null) {
                pz6Var2.i(i);
            } else if (!hashMap.isEmpty() && (pz6Var = (pz6) hashMap.get(this.c)) != null) {
                pz6Var.i(i);
            }
        }
    }

    public final void l() {
        zz6.b();
        zz6.c().i(this, 3);
    }

    public final boolean m(String str) {
        zz6.b();
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((IntentFilter) obj).hasCategory(str)) {
                return true;
            }
        }
        return false;
    }

    public final void n(ArrayList arrayList) {
        this.v.clear();
        cu cuVar = this.w;
        int i = 0;
        cu cuVar2 = cuVar;
        if (cuVar == null) {
            ?? zoaVar = new zoa(0);
            this.w = zoaVar;
            cuVar2 = zoaVar;
        }
        cuVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nz6 nz6Var = (nz6) obj;
            xz6 a = this.a.a(nz6Var.a.d());
            if (a != null) {
                this.w.put(a.c, nz6Var);
                int i2 = nz6Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        zz6.c().a.b(259, this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaRouter.RouteInfo{ uniqueId=");
        sb.append(this.c);
        sb.append(", name=");
        sb.append(this.d);
        sb.append(", description=");
        sb.append(this.e);
        sb.append(", iconUri=");
        sb.append(this.f);
        sb.append(", enabled=");
        sb.append(this.g);
        sb.append(", isSystemRoute=");
        sb.append(this.h);
        sb.append(", connectionState=");
        sb.append(this.i);
        sb.append(", canDisconnect=");
        sb.append(this.j);
        sb.append(", playbackType=");
        sb.append(this.l);
        sb.append(", playbackStream=");
        sb.append(this.m);
        sb.append(", deviceType=");
        sb.append(this.n);
        sb.append(", volumeHandling=");
        sb.append(this.o);
        sb.append(", volume=");
        sb.append(this.p);
        sb.append(", volumeMax=");
        sb.append(this.q);
        sb.append(", presentationDisplayId=");
        sb.append(this.r);
        sb.append(", extras=");
        sb.append(this.s);
        sb.append(", settingsIntent=");
        sb.append(this.t);
        sb.append(", providerPackageName=");
        sb.append(((ComponentName) this.a.d.b).getPackageName());
        if (e()) {
            sb.append(", members=[");
            int size = this.v.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                if (this.v.get(i) != this) {
                    sb.append(((xz6) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
