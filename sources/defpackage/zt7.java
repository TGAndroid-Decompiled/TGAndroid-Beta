package defpackage;
public final class zt7 implements Runnable {
    public final byte a;
    public final cu7 b;
    public final k3a c;
    public final String d;

    public zt7(cu7 cu7Var, k3a k3aVar, String str, byte b) {
        this.a = b;
        this.b = cu7Var;
        this.c = k3aVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        k3a k3aVar = this.c;
        cu7 cu7Var = this.b;
        switch (b) {
            case 0:
                k3aVar.dismiss();
                bm.g(str);
                m41.b0(cu7Var.a).i(ii6.M0(2131742754, null)).j();
                return;
            case 1:
                cu7Var.getClass();
                k3aVar.dismiss();
                bm.g("@".concat(str));
                m41.b0(cu7Var.a).i(ii6.M0(2131743223, null)).j();
                return;
            case 2:
                k3aVar.dismiss();
                bm.g(str);
                m41.b0(cu7Var.a).i(ii6.M0(2131752528, null)).j();
                return;
            default:
                k3aVar.dismiss();
                bm.g(str);
                m41.b0(cu7Var.a).i(ii6.M0(2131745977, null)).j();
                return;
        }
    }
}
