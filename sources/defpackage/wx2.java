package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
public final class wx2 {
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
    public final cd7 a;
    public final esa b;
    public final ax8 c;
    public final ax8 d;
    public final Bundle e;
    public final Bundle f;
    public final lx8 g;
    public final b16 h;
    public final b16 i;
    public final MediaSession.Token j;
    public final zq9 k;

    static {
        String str = ayc.a;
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

    public wx2(cd7 cd7Var, b16 b16Var, b16 b16Var2, zq9 zq9Var, esa esaVar, ax8 ax8Var, ax8 ax8Var2, Bundle bundle, Bundle bundle2, lx8 lx8Var, MediaSession.Token token) {
        this.a = cd7Var;
        this.h = b16Var;
        this.i = b16Var2;
        this.k = zq9Var;
        this.b = esaVar;
        this.c = ax8Var;
        this.d = ax8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = lx8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        b16 b16Var = this.h;
        boolean isEmpty = b16Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(b16Var.size());
            int size = b16Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = b16Var.get(i2);
                i2++;
                arrayList.add(((ur2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        b16 b16Var2 = this.i;
        if (!b16Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(b16Var2.size());
                int size2 = b16Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = b16Var2.get(i3);
                    i3++;
                    arrayList2.add(((ur2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                zq9 f = ur2.f(b16Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                bw4 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((ur2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        zq9 zq9Var = this.k;
        if (!zq9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(zq9Var.d);
            bw4 listIterator2 = zq9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((ur2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        esa esaVar = this.b;
        esaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        fvc n2 = esaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((dsa) n2.next()).a());
        }
        bundle2.putParcelableArrayList(esa.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        ax8 ax8Var = this.c;
        bundle.putBundle(str2, ax8Var.b());
        String str3 = t;
        ax8 ax8Var2 = this.d;
        bundle.putBundle(str3, ax8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(eif.a(ax8Var, ax8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
