package defpackage;
public final class zza implements Runnable {
    public final byte a;
    public final c3b b;
    public final f35 c;

    public zza(c3b c3bVar, f35 f35Var, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = f35Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f35 f35Var = this.c;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                if (f35Var != null) {
                    f35Var.dismiss();
                    c3bVar.P0 = true;
                }
                c3bVar.dismiss();
                return;
            default:
                if (f35Var != null) {
                    f35Var.dismiss();
                    c3bVar.P0 = true;
                }
                c3bVar.dismiss();
                return;
        }
    }
}
