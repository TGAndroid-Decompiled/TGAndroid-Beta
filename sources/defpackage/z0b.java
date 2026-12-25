package defpackage;

import android.content.Context;
public final class z0b {
    public final int a;
    public final int b;
    public final y0b c;
    public final a1b d;

    public z0b(a1b a1bVar, Context context, int i) {
        this.d = a1bVar;
        this.b = i;
        int i2 = a1bVar.d2;
        a1bVar.d2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new y0b(this, context, i);
    }
}
