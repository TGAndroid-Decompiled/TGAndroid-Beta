package defpackage;
public final class yn2 implements ph7 {
    public final byte a;
    public final id b;
    public final long c;
    public final boolean d;
    public final hq7 e;

    public yn2(hq7 hq7Var, id idVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = hq7Var;
        this.b = idVar;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        id idVar = this.b;
        hq7 hq7Var = this.e;
        switch (b) {
            case 0:
                ao2 ao2Var = (ao2) hq7Var;
                idVar.dismiss();
                if (j != 0) {
                    ao2Var.b = -j;
                    ao2Var.c = ao2Var.getMessagesController().M0(Long.valueOf(j));
                    ao2Var.Z(j2, z);
                    return;
                }
                return;
            default:
                hp2 hp2Var = (hp2) hq7Var;
                idVar.dismiss();
                if (j != 0) {
                    hp2Var.G0(ef7.s1(hp2Var.a).M0(Long.valueOf(j)), j2, z);
                    return;
                }
                return;
        }
    }
}
