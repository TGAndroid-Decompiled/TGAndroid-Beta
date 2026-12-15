package defpackage;
public final class zhb implements Runnable {
    public final byte a;
    public final fib b;

    public zhb(fib fibVar, byte b) {
        this.a = b;
        this.b = fibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fib fibVar = this.b;
        switch (b) {
            case 0:
                fibVar.b();
                return;
            case 1:
                bm.f3(new zhb(fibVar, (byte) 0));
                return;
            case 2:
                fibVar.dismiss();
                return;
            default:
                kq9 kq9Var = fibVar.I;
                if (kq9Var != null) {
                    kq9Var.a(null);
                    fibVar.I = null;
                }
                fibVar.dismiss();
                return;
        }
    }
}
