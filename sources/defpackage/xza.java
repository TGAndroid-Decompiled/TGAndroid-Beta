package defpackage;

import android.content.Context;
public final class xza implements yjf {
    public final l0b a;
    public final long b;
    public final boolean[] c;
    public final yjf d;
    public final Context e;
    public final wue f;
    public final boolean g;
    public final String h;
    public final z77 i;
    public final g2c j;
    public final kqd k;
    public final int l;
    public final long m;

    public xza(l0b l0bVar, long j, boolean[] zArr, yjf yjfVar, Context context, wue wueVar, boolean z, String str, z77 z77Var, g2c g2cVar, kqd kqdVar, int i, long j2) {
        this.a = l0bVar;
        this.b = j;
        this.c = zArr;
        this.d = yjfVar;
        this.e = context;
        this.f = wueVar;
        this.g = z;
        this.h = str;
        this.i = z77Var;
        this.j = g2cVar;
        this.k = kqdVar;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        yjf yjfVar = (yjf) obj;
        l0b l0bVar = this.a;
        long j = l0bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        yjf yjfVar2 = this.d;
        z77 z77Var = this.i;
        g2c g2cVar = this.j;
        kqd kqdVar = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean n5 = gg7.w1(l0bVar.a).n5();
            Context context = this.e;
            wue wueVar = this.f;
            int i3 = 0;
            if (!n5) {
                if (yjfVar != null) {
                    yjfVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && yjfVar2 != null) {
                    yjfVar2.a("cancelled");
                    zArr[0] = true;
                }
                l0b.d0(context, wueVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            c2b c2bVar = new c2b(context, wueVar, j2, i3, this.h, new ey1(l0bVar, zArr2, z77Var, g2cVar, kqdVar, zArr, i2, yjfVar2, yjfVar), this.m);
            c2bVar.setOnDismissListener(new sv0(l0bVar, yjfVar, zArr2, zArr, yjfVar2, (byte) 3));
            c2bVar.show();
            return;
        }
        l0bVar.Y(z77Var, g2cVar, kqdVar, new xya(l0bVar, i2, yjfVar, zArr, yjfVar2));
    }
}
