package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;
public final class yn8 {
    public static final tc q = new tc((byte) 2);
    public final Context a;
    public final wn8 b;
    public final SparseArray c;
    public final boolean d;
    public final zf3 e;
    public final ipb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final onc i;
    public hr j = new hr();
    public kpb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public yn8(bp3 bp3Var) {
        long j;
        this.a = (Context) bp3Var.d;
        wn8 wn8Var = (wn8) bp3Var.f;
        wn8Var.getClass();
        this.b = wn8Var;
        this.c = new SparseArray();
        au5 au5Var = cu5.b;
        mh9 mh9Var = mh9.e;
        this.d = bp3Var.a;
        ipb ipbVar = (ipb) bp3Var.g;
        this.f = ipbVar;
        long j2 = bp3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.h = j;
        onc oncVar = (onc) bp3Var.h;
        this.i = oncVar;
        this.e = new zf3((nnc) bp3Var.e, oncVar, ipbVar);
        this.g = new CopyOnWriteArraySet();
        new ur4(new tr4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
