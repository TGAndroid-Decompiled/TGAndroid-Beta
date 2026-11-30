package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class zda {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final mda d;

    static {
        String str = egc.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public zda(int i, Bundle bundle, long j, mda mdaVar) {
        boolean z = true;
        if (mdaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        u0f.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (mdaVar == null && i < 0) {
            mdaVar = new mda(i);
        }
        this.d = mdaVar;
    }

    public static zda a(Bundle bundle) {
        mda mdaVar;
        int i = bundle.getInt(e, -1);
        Bundle o = egc.o(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(mda.d, 1000);
            String string = bundle2.getString(mda.e, "");
            Bundle o2 = egc.o(bundle2.getBundle(mda.f));
            if (o2 == null) {
                o2 = Bundle.EMPTY;
            }
            mdaVar = new mda(string, i2, o2);
        } else if (i != 0) {
            mdaVar = new mda(i);
        } else {
            mdaVar = null;
        }
        mda mdaVar2 = mdaVar;
        if (o == null) {
            o = Bundle.EMPTY;
        }
        return new zda(i, o, j, mdaVar2);
    }

    public zda(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
