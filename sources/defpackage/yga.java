package defpackage;

import java.util.List;
public final class yga {
    public final byte a;
    public final List b;
    public final llc[] c;
    public final w35 d;

    public yga(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new llc[list.size()];
                w35 w35Var = new w35(new p0c(this, (byte) 17));
                this.d = w35Var;
                w35Var.o(3);
                return;
            default:
                this.b = list;
                this.c = new llc[list.size()];
                this.d = new w35(new zj9(this, (byte) 28));
                return;
        }
    }

    public final void a(long j, yd8 yd8Var) {
        if (yd8Var.a() >= 9) {
            int m = yd8Var.m();
            int m2 = yd8Var.m();
            int A = yd8Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, yd8Var);
            }
        }
    }

    public final void b(tf4 tf4Var, iqc iqcVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        llc[] llcVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < llcVarArr.length; i++) {
                    iqcVar.a();
                    iqcVar.b();
                    llc m1 = tf4Var.m1(iqcVar.d, 3);
                    gx4 gx4Var = (gx4) list.get(i);
                    String str = gx4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    tjf.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = gx4Var.a;
                    if (str2 == null) {
                        iqcVar.b();
                        str2 = iqcVar.e;
                    }
                    fx4 fx4Var = new fx4();
                    fx4Var.a = str2;
                    fx4Var.r = lt7.n("video/mp2t");
                    fx4Var.s = lt7.n(str);
                    fx4Var.e = gx4Var.e;
                    fx4Var.d = gx4Var.d;
                    fx4Var.S = gx4Var.T;
                    fx4Var.v = gx4Var.w;
                    bxb.t(fx4Var, m1);
                    llcVarArr[i] = m1;
                }
                return;
            default:
                for (int i2 = 0; i2 < llcVarArr.length; i2++) {
                    iqcVar.a();
                    iqcVar.b();
                    llc m12 = tf4Var.m1(iqcVar.d, 3);
                    gx4 gx4Var2 = (gx4) list.get(i2);
                    String str3 = gx4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    tjf.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    fx4 fx4Var2 = new fx4();
                    iqcVar.b();
                    fx4Var2.a = iqcVar.e;
                    fx4Var2.r = lt7.n("video/mp2t");
                    fx4Var2.s = lt7.n(str3);
                    fx4Var2.e = gx4Var2.e;
                    fx4Var2.d = gx4Var2.d;
                    fx4Var2.S = gx4Var2.T;
                    fx4Var2.v = gx4Var2.w;
                    bxb.t(fx4Var2, m12);
                    llcVarArr[i2] = m12;
                }
                return;
        }
    }
}
