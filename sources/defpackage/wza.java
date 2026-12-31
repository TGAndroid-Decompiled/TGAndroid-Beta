package defpackage;

import android.content.Context;
public final class wza implements yjf {
    public final l0b a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final rjf e;
    public final Context f;
    public final wue g;
    public final bsb h;
    public final String i;

    public wza(l0b l0bVar, long j, int i, boolean[] zArr, rjf rjfVar, Context context, wue wueVar, bsb bsbVar, String str) {
        this.a = l0bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = rjfVar;
        this.f = context;
        this.g = wueVar;
        this.h = bsbVar;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        yjf yjfVar = (yjf) obj;
        l0b l0bVar = this.a;
        long j = l0bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        rjf rjfVar = this.e;
        bsb bsbVar = this.h;
        String str = this.i;
        if (i < 0) {
            boolean n5 = gg7.w1(this.c).n5();
            Context context = this.f;
            wue wueVar = this.g;
            if (!n5) {
                if (yjfVar != null) {
                    yjfVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    rjfVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                l0b.d0(context, wueVar);
                return;
            }
            boolean[] zArr2 = {false};
            c2b c2bVar = new c2b(context, wueVar, j2, 1, bsbVar.title, new yd7(l0bVar, zArr2, str, bsbVar, zArr, rjfVar, yjfVar, (byte) 19), 0L);
            c2bVar.setOnDismissListener(new sv0(l0bVar, yjfVar, zArr2, zArr, rjfVar, (byte) 2));
            c2bVar.show();
            return;
        }
        l0bVar.Z(str, bsbVar, new pya(yjfVar, zArr, rjfVar));
    }
}
