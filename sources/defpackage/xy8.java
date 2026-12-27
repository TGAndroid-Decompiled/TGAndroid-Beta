package defpackage;
public final class xy8 implements Runnable {
    public final byte a;
    public final fz8 b;

    public xy8(fz8 fz8Var, boolean z) {
        this.a = (byte) 0;
        this.b = fz8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fz8 fz8Var = this.b;
        switch (b) {
            case 0:
                an.h3(new xy8(fz8Var, (byte) 3));
                wf2 wf2Var = fz8Var.P;
                if (wf2Var != null) {
                    wf2Var.setVisibility(0);
                    wf2 wf2Var2 = fz8Var.P;
                    wf2Var2.j6 = null;
                    wf2Var2.invalidate();
                }
                jw1 jw1Var = fz8Var.i0;
                if (jw1Var != null) {
                    an.h3(jw1Var);
                    fz8Var.i0 = null;
                    return;
                }
                return;
            case 1:
                fz8Var.b(false);
                return;
            case 2:
                fz8Var.b(false);
                return;
            default:
                fz8Var.c();
                return;
        }
    }

    public xy8(fz8 fz8Var, byte b) {
        this.a = b;
        this.b = fz8Var;
    }
}
