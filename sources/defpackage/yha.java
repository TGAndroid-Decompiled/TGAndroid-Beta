package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class yha {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final lha d;

    static {
        String str = nkc.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public yha(int i, Bundle bundle, long j, lha lhaVar) {
        boolean z = true;
        if (lhaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        g5f.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (lhaVar == null && i < 0) {
            lhaVar = new lha(i);
        }
        this.d = lhaVar;
    }

    public static yha a(Bundle bundle) {
        lha lhaVar;
        int i = bundle.getInt(e, -1);
        Bundle o = nkc.o(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(lha.d, 1000);
            String string = bundle2.getString(lha.e, "");
            Bundle o2 = nkc.o(bundle2.getBundle(lha.f));
            if (o2 == null) {
                o2 = Bundle.EMPTY;
            }
            lhaVar = new lha(string, i2, o2);
        } else if (i != 0) {
            lhaVar = new lha(i);
        } else {
            lhaVar = null;
        }
        lha lhaVar2 = lhaVar;
        if (o == null) {
            o = Bundle.EMPTY;
        }
        return new yha(i, o, j, lhaVar2);
    }

    public yha(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
