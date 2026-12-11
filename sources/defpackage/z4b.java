package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class z4b implements xkc {
    public final o5b a;
    public final long b;
    public final boolean[] c;
    public final xkc d;
    public final Context e;
    public final ewb f;
    public final boolean g;
    public final String h;
    public final ca7 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public z4b(o5b o5bVar, long j, boolean[] zArr, xkc xkcVar, Context context, ewb ewbVar, boolean z, String str, ca7 ca7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = o5bVar;
        this.b = j;
        this.c = zArr;
        this.d = xkcVar;
        this.e = context;
        this.f = ewbVar;
        this.g = z;
        this.h = str;
        this.i = ca7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        xkc xkcVar = (xkc) obj;
        o5b o5bVar = this.a;
        long j = o5bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        xkc xkcVar2 = this.d;
        ca7 ca7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean j5 = li7.s1(o5bVar.a).j5();
            Context context = this.e;
            ewb ewbVar = this.f;
            int i3 = 0;
            if (!j5) {
                if (xkcVar != null) {
                    xkcVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && xkcVar2 != null) {
                    xkcVar2.a("cancelled");
                    zArr[0] = true;
                }
                o5b.d0(context, ewbVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            i7b i7bVar = new i7b(context, ewbVar, j2, i3, this.h, new hz1(o5bVar, zArr2, ca7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, xkcVar2, xkcVar), this.m);
            i7bVar.setOnDismissListener(new vv0(o5bVar, xkcVar, zArr2, zArr, xkcVar2, (byte) 3));
            i7bVar.show();
            return;
        }
        o5bVar.Y(ca7Var, inputInvoice, tL_payments_paymentFormStars, new y3b(o5bVar, i2, xkcVar, zArr, xkcVar2));
    }
}
