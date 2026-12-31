package defpackage;

import android.content.Context;
public final class x88 implements yjf {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final long d;
    public final Object e;
    public final Object f;

    public x88(w98 w98Var, xk xkVar, nxc nxcVar, long j, v88 v88Var) {
        this.e = w98Var;
        this.b = xkVar;
        this.c = nxcVar;
        this.d = j;
        this.f = v88Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((w98) obj5).O0((xk) obj4, (nxc) obj3, this.d, (v88) obj2, (jqd) obj);
                return;
            case 1:
                th9 th9Var = (th9) obj5;
                xk xkVar = (xk) obj4;
                nxc nxcVar = (nxc) obj3;
                jqd jqdVar = (jqd) obj;
                ((bf) obj2).dismiss();
                if (jqdVar != null) {
                    dxa dxaVar = new dxa(xkVar, jqdVar);
                    Context context = th9Var.getContext();
                    wue wueVar = th9Var.K0;
                    int i = th9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(nxcVar.title);
                    sb.append(" #");
                    String m = zo6.m(nxcVar.num, ',', sb);
                    long j = this.d;
                    new exa(context, wueVar, nxcVar, dxaVar, i, j, m, true, new ly4(th9Var, nxcVar, j, (byte) 5)).b();
                    return;
                }
                return;
            default:
                long longValue = ((Long) obj3).longValue();
                long j2 = this.d;
                ((zxa) obj5).i1(j2, (drd) obj4, longValue, (t11) obj, (i15) obj2);
                return;
        }
    }

    public x88(th9 th9Var, bf bfVar, xk xkVar, nxc nxcVar, long j) {
        this.e = th9Var;
        this.f = bfVar;
        this.b = xkVar;
        this.c = nxcVar;
        this.d = j;
    }

    public x88(zxa zxaVar, long j, drd drdVar, Long l, i15 i15Var) {
        this.e = zxaVar;
        this.d = j;
        this.b = drdVar;
        this.c = l;
        this.f = i15Var;
    }
}
