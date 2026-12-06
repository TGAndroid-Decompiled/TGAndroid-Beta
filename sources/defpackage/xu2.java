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
    public final g47 a;
    public final nga b;
    public final tm8 c;
    public final tm8 d;
    public final Bundle e;
    public final Bundle f;
    public final en8 g;
    public final ys5 h;
    public final ys5 i;
    public final MediaSession.Token j;
    public final ig9 k;

    static {
        String str = dkc.a;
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

    public xu2(g47 g47Var, ys5 ys5Var, ys5 ys5Var2, ig9 ig9Var, nga ngaVar, tm8 tm8Var, tm8 tm8Var2, Bundle bundle, Bundle bundle2, en8 en8Var, MediaSession.Token token) {
        this.a = g47Var;
        this.h = ys5Var;
        this.i = ys5Var2;
        this.k = ig9Var;
        this.b = ngaVar;
        this.c = tm8Var;
        this.d = tm8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = en8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        ys5 ys5Var = this.h;
        boolean isEmpty = ys5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(ys5Var.size());
            int size = ys5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = ys5Var.get(i2);
                i2++;
                arrayList.add(((wo2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        ys5 ys5Var2 = this.i;
        if (!ys5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(ys5Var2.size());
                int size2 = ys5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = ys5Var2.get(i3);
                    i3++;
                    arrayList2.add(((wo2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                ig9 f = wo2.f(ys5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                ws5 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((wo2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        ig9 ig9Var = this.k;
        if (!ig9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(ig9Var.d);
            ws5 listIterator2 = ig9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((wo2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        nga ngaVar = this.b;
        ngaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        rhc n2 = ngaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((mga) n2.next()).a());
        }
        bundle2.putParcelableArrayList(nga.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        tm8 tm8Var = this.c;
        bundle.putBundle(str2, tm8Var.b());
        String str3 = t;
        tm8 tm8Var2 = this.d;
        bundle.putBundle(str3, tm8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(e2f.a(tm8Var, tm8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
