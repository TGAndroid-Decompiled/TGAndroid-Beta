package defpackage;

import android.content.Context;
public final class xma {
    public final int a;
    public final int b;
    public final wma c;
    public final vma d;
    public final yma e;

    public xma(yma ymaVar, Context context, int i) {
        this.e = ymaVar;
        this.b = i;
        int i2 = ymaVar.o2;
        ymaVar.o2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new wma(this, context, i);
        this.d = new vma(ymaVar, context, i, false);
    }
}
