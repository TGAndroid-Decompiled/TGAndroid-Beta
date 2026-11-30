package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;
public final class zh8 {
    public static final hc q = new hc((byte) 2);
    public final Context a;
    public final xh8 b;
    public final SparseArray c;
    public final boolean d;
    public final yd3 e;
    public final ljb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final mhc i;
    public iq j = new iq();
    public njb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public zh8(bn3 bn3Var) {
        long j;
        this.a = (Context) bn3Var.d;
        xh8 xh8Var = (xh8) bn3Var.f;
        xh8Var.getClass();
        this.b = xh8Var;
        this.c = new SparseArray();
        mp5 mp5Var = op5.b;
        rb9 rb9Var = rb9.e;
        this.d = bn3Var.a;
        ljb ljbVar = (ljb) bn3Var.g;
        this.f = ljbVar;
        long j2 = bn3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.h = j;
        mhc mhcVar = (mhc) bn3Var.h;
        this.i = mhcVar;
        this.e = new yd3((lhc) bn3Var.e, mhcVar, ljbVar);
        this.g = new CopyOnWriteArraySet();
        new ip4(new hp4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
