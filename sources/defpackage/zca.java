package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class zca {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final mca d;

    static {
        String str = ifc.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public zca(int i, Bundle bundle, long j, mca mcaVar) {
        boolean z = true;
        if (mcaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        kze.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (mcaVar == null && i < 0) {
            mcaVar = new mca(i);
        }
        this.d = mcaVar;
    }

    public static zca a(Bundle bundle) {
        mca mcaVar;
        int i = bundle.getInt(e, -1);
        Bundle o = ifc.o(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(mca.d, 1000);
            String string = bundle2.getString(mca.e, "");
            Bundle o2 = ifc.o(bundle2.getBundle(mca.f));
            if (o2 == null) {
                o2 = Bundle.EMPTY;
            }
            mcaVar = new mca(string, i2, o2);
        } else if (i != 0) {
            mcaVar = new mca(i);
        } else {
            mcaVar = null;
        }
        mca mcaVar2 = mcaVar;
        if (o == null) {
            o = Bundle.EMPTY;
        }
        return new zca(i, o, j, mcaVar2);
    }

    public zca(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
