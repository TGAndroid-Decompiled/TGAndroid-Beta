package defpackage;
public final class y88 implements rjf {
    public final byte a;
    public final nxc b;
    public final long c;
    public final ss7 d;
    public final Object e;
    public final Object f;

    public y88(ss7 ss7Var, Object obj, nxc nxcVar, long j, Object obj2, byte b) {
        this.a = b;
        this.d = ss7Var;
        this.e = obj;
        this.b = nxcVar;
        this.c = j;
        this.f = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        ss7 ss7Var = this.d;
        switch (b) {
            case 0:
                ((w98) ss7Var).P0((boolean[]) obj4, this.b, this.c, (v88) obj3, (dxa) obj, (t11) obj2);
                return;
            default:
                zxa zxaVar = (zxa) ss7Var;
                q05 q05Var = (q05) obj3;
                String str = (String) obj2;
                ((t11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    mwa mwaVar = zxaVar.O2;
                    if (mwaVar != null) {
                        if (q05Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        mwaVar.a(this.b, this.c, z);
                    }
                    if (q05Var != null) {
                        pm.h3(new i05(q05Var, (byte) 3));
                        zxaVar.P0 = true;
                    }
                    zxaVar.dismiss();
                    return;
                }
                return;
        }
    }
}
