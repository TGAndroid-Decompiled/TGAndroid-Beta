package defpackage;
public final class wpc implements Runnable {
    public final byte a;
    public final jgc b;
    public final kc3 c;

    public wpc(jgc jgcVar, kc3 kc3Var, byte b) {
        this.a = b;
        this.b = jgcVar;
        this.c = kc3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                jgc jgcVar = this.b;
                kc3 kc3Var = this.c;
                String str = gmc.a;
                zc3 zc3Var = ((j94) ((xpc) jgcVar.c)).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1015, new vc3(U, kc3Var, (byte) 24));
                return;
            default:
                jgc jgcVar2 = this.b;
                kc3 kc3Var2 = this.c;
                synchronized (kc3Var2) {
                }
                String str2 = gmc.a;
                o94 o94Var = ((j94) ((xpc) jgcVar2.c)).a;
                zc3 zc3Var2 = o94Var.s;
                ok R = zc3Var2.R((w57) zc3Var2.d.e);
                zc3Var2.V(R, 1020, new ow2(R, kc3Var2, (byte) 16));
                o94Var.S = null;
                return;
        }
    }
}
