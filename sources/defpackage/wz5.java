package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class wz5 implements ic6 {
    public final xz5 a;

    public wz5(xz5 xz5Var) {
        this.a = xz5Var;
    }

    @Override
    public final void c() {
        c06 c06Var = this.a.c;
        e eVar = c06Var.N1;
        if (eVar instanceof sr6) {
            sr6 sr6Var = (sr6) eVar;
            o2c o2cVar = c06Var.k1;
            wc6 wc6Var = new wc6(1, sr6Var.n);
            wc6Var.W = sr6Var.w0;
            wc6Var.l0(o2cVar);
            sr6Var.presentFragment(wc6Var);
        } else {
            wc6 wc6Var2 = new wc6(1, c06Var.Z1);
            wc6Var2.l0(c06Var.k1);
            wc6Var2.W = new zd3(this, (byte) 20);
            c06Var.N1.presentFragment(wc6Var2);
        }
        c06Var.dismiss();
    }

    @Override
    public final void e() {
        c06 c06Var = this.a.c;
        e eVar = c06Var.N1;
        if (eVar instanceof sr6) {
            ((sr6) eVar).r0(c06Var.k1);
        } else {
            ?? tLMethod = new TLMethod();
            tLMethod.link = c06Var.k1.link;
            tLMethod.revoked = true;
            tLMethod.peer = mk7.w1(c06Var.a).n1(-c06Var.Z1);
            ConnectionsManager.getInstance(c06Var.a).sendRequest(tLMethod, new vz5(this, (byte) 0));
        }
        c06Var.dismiss();
    }

    @Override
    public final void m() {
        c06 c06Var = this.a.c;
        e eVar = c06Var.N1;
        if (eVar instanceof sr6) {
            ((sr6) eVar).m0(c06Var.k1);
        } else {
            ?? tLMethod = new TLMethod();
            tLMethod.link = c06Var.k1.link;
            tLMethod.peer = mk7.w1(c06Var.a).n1(-c06Var.Z1);
            ConnectionsManager.getInstance(c06Var.a).sendRequest(tLMethod, new vz5(this, (byte) 1));
        }
        c06Var.dismiss();
    }

    @Override
    public final void i() {
    }
}
