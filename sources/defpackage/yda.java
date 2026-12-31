package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class yda {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final lda d;

    static {
        String str = pjf.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public yda(int i, Bundle bundle, long j, lda ldaVar) {
        boolean z = true;
        if (ldaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        a7i.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (ldaVar == null && i < 0) {
            ldaVar = new lda(i);
        }
        this.d = ldaVar;
    }

    public static yda a(Bundle bundle) {
        lda ldaVar;
        int i = bundle.getInt(e, -1);
        Bundle p = pjf.p(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(lda.d, 1000);
            String string = bundle2.getString(lda.e, "");
            Bundle p2 = pjf.p(bundle2.getBundle(lda.f));
            if (p2 == null) {
                p2 = Bundle.EMPTY;
            }
            ldaVar = new lda(string, i2, p2);
        } else if (i != 0) {
            ldaVar = new lda(i);
        } else {
            ldaVar = null;
        }
        lda ldaVar2 = ldaVar;
        if (p == null) {
            p = Bundle.EMPTY;
        }
        return new yda(i, p, j, ldaVar2);
    }

    public yda(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
