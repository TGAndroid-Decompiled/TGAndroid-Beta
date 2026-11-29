package defpackage;

import android.content.Context;
public final class yla {
    public final int a;
    public final int b;
    public final xla c;
    public final wla d;
    public final zla e;

    public yla(zla zlaVar, Context context, int i) {
        this.e = zlaVar;
        this.b = i;
        int i2 = zlaVar.o2;
        zlaVar.o2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new xla(this, context, i);
        this.d = new wla(zlaVar, context, i, false);
    }
}
