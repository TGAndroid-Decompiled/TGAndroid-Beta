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
public final class x07 {
    public final w07 a;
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
    public sz6 u;
    public ht w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public x07(w07 w07Var, String str, String str2, boolean z) {
        this.a = w07Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static n07 a() {
        z07.b();
        o07 o07Var = z07.c().e;
        if (o07Var instanceof n07) {
            return (n07) o07Var;
        }
        return null;
    }

    public final ad3 b(x07 x07Var) {
        if (x07Var != null) {
            String str = x07Var.c;
            ht htVar = this.w;
            if (htVar == null || !htVar.containsKey(str)) {
                return null;
            }
            return new ad3((m07) this.w.get(str), (byte) 23);
        }
        i8d.i("route must not be null");
        return null;
    }

    public final p07 c() {
        z07.b();
        return this.a.a;
    }

    public final boolean d() {
        z07.b();
        x07 x07Var = z07.c().v;
        if (x07Var != null) {
            if (x07Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((xu4) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        fpb.c("There is no default route.  The media router has not yet been fully initialized.");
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
        z07.b();
        if (z07.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(r07 r07Var) {
        if (r07Var != null) {
            z07.b();
            r07Var.a();
            if (!r07Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : r07Var.b) {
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
        eg6.i("selector must not be null");
        return false;
    }

    public final int i(defpackage.sz6 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x07.i(sz6):int");
    }

    public final void j(int i) {
        o07 o07Var;
        o07 o07Var2;
        z07.b();
        z35 c = z07.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (o07Var2 = c.e) != null) {
            o07Var2.f(min);
        } else if (!hashMap.isEmpty() && (o07Var = (o07) hashMap.get(this.c)) != null) {
            o07Var.f(min);
        }
    }

    public final void k(int i) {
        o07 o07Var;
        o07 o07Var2;
        z07.b();
        if (i != 0) {
            z35 c = z07.c();
            HashMap hashMap = c.b;
            if (this == c.d && (o07Var2 = c.e) != null) {
                o07Var2.i(i);
            } else if (!hashMap.isEmpty() && (o07Var = (o07) hashMap.get(this.c)) != null) {
                o07Var.i(i);
            }
        }
    }

    public final void l() {
        z07.b();
        z07.c().i(this, 3);
    }

    public final boolean m(String str) {
        z07.b();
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
        ht htVar = this.w;
        int i = 0;
        ht htVar2 = htVar;
        if (htVar == null) {
            ?? ktaVar = new kta(0);
            this.w = ktaVar;
            htVar2 = ktaVar;
        }
        htVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m07 m07Var = (m07) obj;
            x07 a = this.a.a(m07Var.a.d());
            if (a != null) {
                this.w.put(a.c, m07Var);
                int i2 = m07Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        z07.c().a.b(259, this);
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
                    sb.append(((x07) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
