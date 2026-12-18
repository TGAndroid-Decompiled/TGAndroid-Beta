package defpackage;
public final class y9b implements Runnable {
    public final byte a;
    public final pcb b;
    public final zw1 c;
    public final long d;

    public y9b(pcb pcbVar, zw1 zw1Var, long j, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = zw1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        zw1 zw1Var = this.c;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                w41 I = d51.b0(zw1Var).I(2131624029, on6.M0(2131749810, null), cm.V2(on6.a0(null, null, 2131749811, pcbVar.p1(), gl3.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                w41 I2 = d51.b0(zw1Var).I(2131624029, on6.M0(2131749810, null), cm.V2(on6.a0(null, null, 2131749811, pcbVar.p1(), gl3.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}
