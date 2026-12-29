package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
public final class xu2 {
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
    public final f77 a;
    public final ija b;
    public final dq8 c;
    public final dq8 d;
    public final Bundle e;
    public final Bundle f;
    public final oq8 g;
    public final fv5 h;
    public final fv5 i;
    public final MediaSession.Token j;
    public final gj9 k;

    static {
        String str = lbf.a;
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

    public xu2(f77 f77Var, fv5 fv5Var, fv5 fv5Var2, gj9 gj9Var, ija ijaVar, dq8 dq8Var, dq8 dq8Var2, Bundle bundle, Bundle bundle2, oq8 oq8Var, MediaSession.Token token) {
        this.a = f77Var;
        this.h = fv5Var;
        this.i = fv5Var2;
        this.k = gj9Var;
        this.b = ijaVar;
        this.c = dq8Var;
        this.d = dq8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = oq8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        fv5 fv5Var = this.h;
        boolean isEmpty = fv5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(fv5Var.size());
            int size = fv5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = fv5Var.get(i2);
                i2++;
                arrayList.add(((yo2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        fv5 fv5Var2 = this.i;
        if (!fv5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(fv5Var2.size());
                int size2 = fv5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = fv5Var2.get(i3);
                    i3++;
                    arrayList2.add(((yo2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                gj9 f = yo2.f(fv5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                yr4 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((yo2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        gj9 gj9Var = this.k;
        if (!gj9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(gj9Var.d);
            yr4 listIterator2 = gj9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((yo2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        ija ijaVar = this.b;
        ijaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        s8f n2 = ijaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((hja) n2.next()).a());
        }
        bundle2.putParcelableArrayList(ija.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        dq8 dq8Var = this.c;
        bundle.putBundle(str2, dq8Var.b());
        String str3 = t;
        dq8 dq8Var2 = this.d;
        bundle.putBundle(str3, dq8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(wvh.a(dq8Var, dq8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
