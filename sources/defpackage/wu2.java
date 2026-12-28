package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
public final class wu2 {
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public final x57 a;
    public final oha b;
    public final lo8 c;
    public final lo8 d;
    public final Bundle e;
    public final Bundle f;
    public final wo8 g;
    public final dv5 h;
    public final dv5 i;
    public final MediaSession.Token j;
    public final oh9 k;

    static {
        String str = t7f.a;
        l = "0";
        m = "1";
        n = "2";
        o = "9";
        p = "e";
        q = "d";
        r = "3";
        s = "4";
        t = "5";
        u = "6";
        v = "b";
        w = "7";
        x = "8";
        y = "c";
    }

    public wu2(x57 x57Var, dv5 dv5Var, dv5 dv5Var2, oh9 oh9Var, oha ohaVar, lo8 lo8Var, lo8 lo8Var2, Bundle bundle, Bundle bundle2, wo8 wo8Var, MediaSession.Token token) {
        this.a = x57Var;
        this.h = dv5Var;
        this.i = dv5Var2;
        this.k = oh9Var;
        this.b = ohaVar;
        this.c = lo8Var;
        this.d = lo8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = wo8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        dv5 dv5Var = this.h;
        boolean isEmpty = dv5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(dv5Var.size());
            int size = dv5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = dv5Var.get(i2);
                i2++;
                arrayList.add(((xo2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        dv5 dv5Var2 = this.i;
        if (!dv5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(dv5Var2.size());
                int size2 = dv5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = dv5Var2.get(i3);
                    i3++;
                    arrayList2.add(((xo2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                oh9 f = xo2.f(dv5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                xr4 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((xo2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        oh9 oh9Var = this.k;
        if (!oh9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(oh9Var.d);
            xr4 listIterator2 = oh9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((xo2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        oha ohaVar = this.b;
        ohaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        b5f n2 = ohaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((nha) n2.next()).a());
        }
        bundle2.putParcelableArrayList(oha.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        lo8 lo8Var = this.c;
        bundle.putBundle(str2, lo8Var.b());
        String str3 = t;
        lo8 lo8Var2 = this.d;
        bundle.putBundle(str3, lo8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(dsh.a(lo8Var, lo8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
