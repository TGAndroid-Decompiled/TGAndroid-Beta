package defpackage;

import android.text.TextUtils;
public final class zxe implements cia {
    public Object a;

    @Override
    public final void B(vga vgaVar) {
        xe1 xe1Var = (xe1) vgaVar;
    }

    @Override
    public final void C(vga vgaVar, boolean z) {
        tvf tvfVar = new tvf(new qm8(4));
        ao2 ao2Var = (ao2) this.a;
        ao2.L(ao2Var, tvfVar);
        ivf ivfVar = (ivf) ao2Var.e;
        o5f.h(ivfVar);
        ivfVar.a((xe1) vgaVar);
    }

    @Override
    public final void D(vga vgaVar, int i) {
        xe1 xe1Var = (xe1) vgaVar;
        qm8 qm8Var = new qm8(8);
        qm8Var.b = Integer.valueOf(i);
        tvf tvfVar = new tvf(qm8Var);
        ao2 ao2Var = (ao2) this.a;
        ao2.L(ao2Var, tvfVar);
        ao2Var.N();
    }

    @Override
    public final void K(vga vgaVar, int i) {
        xe1 xe1Var = (xe1) vgaVar;
        qm8 qm8Var = new qm8(5);
        qm8Var.b = Integer.valueOf(i);
        tvf tvfVar = new tvf(qm8Var);
        ao2 ao2Var = (ao2) this.a;
        ao2.L(ao2Var, tvfVar);
        ao2Var.N();
    }

    @Override
    public final void O(vga vgaVar, String str) {
        tvf tvfVar = new tvf(new qm8(7));
        ao2 ao2Var = (ao2) this.a;
        ao2.L(ao2Var, tvfVar);
        ivf ivfVar = (ivf) ao2Var.e;
        o5f.h(ivfVar);
        ivfVar.a((xe1) vgaVar);
        ivf ivfVar2 = (ivf) ao2Var.e;
        o5f.h(ivfVar2);
        String str2 = ivfVar2.k;
        if (str2 == null) {
            ivfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            ivfVar2.b(4);
        }
    }

    @Override
    public final void P(vga vgaVar, String str) {
        tvf tvfVar = new tvf(new qm8(4));
        ao2 ao2Var = (ao2) this.a;
        ao2.L(ao2Var, tvfVar);
        ivf ivfVar = (ivf) ao2Var.e;
        o5f.h(ivfVar);
        ivfVar.a((xe1) vgaVar);
        ivf ivfVar2 = (ivf) ao2Var.e;
        o5f.h(ivfVar2);
        String str2 = ivfVar2.k;
        if (str2 == null) {
            ivfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            ivfVar2.b(4);
        }
    }

    public final void a(int i, Object obj, taf tafVar) {
        gxe gxeVar = (gxe) this.a;
        lre lreVar = (lre) obj;
        gxeVar.c(i, 2);
        int c = lreVar.c();
        if (c == -1) {
            c = tafVar.zzb(lreVar);
            lreVar.b(c);
        }
        gxeVar.g(c);
        tafVar.c(lreVar, gxeVar.a);
    }

    public final void b(int i, nwe nweVar) {
        gxe gxeVar = (gxe) this.a;
        gxeVar.c(i, 2);
        gxeVar.g(nweVar.i());
        gxeVar.k(nweVar.b, nweVar.m(), nweVar.i());
    }

    public final void c(int i, Object obj, taf tafVar) {
        gxe gxeVar = (gxe) this.a;
        gxeVar.c(i, 3);
        tafVar.c((lre) obj, gxeVar.a);
        gxeVar.c(i, 4);
    }

    @Override
    public final void l(vga vgaVar, int i) {
        boolean z;
        xe1 xe1Var = (xe1) vgaVar;
        qm8 qm8Var = new qm8(9);
        qm8Var.b = Integer.valueOf(i);
        ao2 ao2Var = (ao2) this.a;
        if (((nkd) ao2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        qm8Var.c = Boolean.valueOf(z);
        ao2.L(ao2Var, new tvf(qm8Var));
        ao2Var.N();
    }

    @Override
    public final void m(vga vgaVar) {
        boolean z;
        xe1 xe1Var = (xe1) vgaVar;
        qm8 qm8Var = new qm8(2);
        ao2 ao2Var = (ao2) this.a;
        if (((nkd) ao2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        qm8Var.c = Boolean.valueOf(z);
        ao2.L(ao2Var, new tvf(qm8Var));
        ivf ivfVar = (ivf) ao2Var.e;
        o5f.h(ivfVar);
        ivfVar.a(xe1Var);
        xe1Var.l = (awd) ao2Var.f;
    }

    @Override
    public final void p(vga vgaVar, int i) {
        qm8 qm8Var = new qm8(6);
        qm8Var.b = Integer.valueOf(i);
        tvf tvfVar = new tvf(qm8Var);
        ao2 ao2Var = (ao2) this.a;
        ao2.L(ao2Var, tvfVar);
        ivf ivfVar = (ivf) ao2Var.e;
        o5f.h(ivfVar);
        ivfVar.a((xe1) vgaVar);
    }
}
