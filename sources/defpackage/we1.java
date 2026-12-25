package defpackage;
public final class we1 implements Runnable {
    public final byte a;
    public final kub b;

    public we1(kub kubVar, byte b) {
        this.a = b;
        this.b = kubVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kub kubVar = this.b;
        switch (b) {
            case 0:
                kubVar.n();
                return;
            case 1:
                kubVar.N0 = false;
                kubVar.O0 = Integer.MIN_VALUE;
                kubVar.invalidate();
                kubVar.V0.setVisibility(0);
                kubVar.W0.setVisibility(0);
                return;
            default:
                uub uubVar = kubVar.V1;
                jub jubVar = uubVar.b1;
                if (jubVar != null) {
                    jubVar.S = false;
                    jubVar.b();
                    jub jubVar2 = uubVar.b1;
                    jubVar2.m(0L);
                    acc accVar = jubVar2.J;
                    if (accVar != null) {
                        accVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
