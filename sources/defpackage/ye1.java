package defpackage;
public final class ye1 implements Runnable {
    public final byte a;
    public final jvb b;

    public ye1(jvb jvbVar, byte b) {
        this.a = b;
        this.b = jvbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jvb jvbVar = this.b;
        switch (b) {
            case 0:
                jvbVar.n();
                return;
            case 1:
                jvbVar.N0 = false;
                jvbVar.O0 = Integer.MIN_VALUE;
                jvbVar.invalidate();
                jvbVar.V0.setVisibility(0);
                jvbVar.W0.setVisibility(0);
                return;
            default:
                svb svbVar = jvbVar.V1;
                ivb ivbVar = svbVar.b1;
                if (ivbVar != null) {
                    ivbVar.S = false;
                    ivbVar.b();
                    ivb ivbVar2 = svbVar.b1;
                    ivbVar2.m(0L);
                    kdc kdcVar = ivbVar2.J;
                    if (kdcVar != null) {
                        kdcVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
