package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class z3b implements fkc {
    public final o4b a;
    public final long b;
    public final boolean[] c;
    public final fkc d;
    public final Context e;
    public final hvb f;
    public final boolean g;
    public final String h;
    public final e97 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public z3b(o4b o4bVar, long j, boolean[] zArr, fkc fkcVar, Context context, hvb hvbVar, boolean z, String str, e97 e97Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = o4bVar;
        this.b = j;
        this.c = zArr;
        this.d = fkcVar;
        this.e = context;
        this.f = hvbVar;
        this.g = z;
        this.h = str;
        this.i = e97Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        fkc fkcVar = (fkc) obj;
        o4b o4bVar = this.a;
        long j = o4bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        fkc fkcVar2 = this.d;
        e97 e97Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean j5 = kh7.s1(o4bVar.a).j5();
            Context context = this.e;
            hvb hvbVar = this.f;
            int i3 = 0;
            if (!j5) {
                if (fkcVar != null) {
                    fkcVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && fkcVar2 != null) {
                    fkcVar2.a("cancelled");
                    zArr[0] = true;
                }
                o4b.d0(context, hvbVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            h6b h6bVar = new h6b(context, hvbVar, j2, i3, this.h, new bz1(o4bVar, zArr2, e97Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, fkcVar2, fkcVar), this.m);
            h6bVar.setOnDismissListener(new lv0(o4bVar, fkcVar, zArr2, zArr, fkcVar2, (byte) 3));
            h6bVar.show();
            return;
        }
        o4bVar.Y(e97Var, inputInvoice, tL_payments_paymentFormStars, new y2b(o4bVar, i2, fkcVar, zArr, fkcVar2));
    }
}
