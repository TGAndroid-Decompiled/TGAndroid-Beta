package defpackage;
public final class zq7 implements Runnable {
    public final byte a;
    public final sca b;
    public final ny9 c;
    public final String d;

    public zq7(sca scaVar, ny9 ny9Var, String str, byte b) {
        this.a = b;
        this.b = scaVar;
        this.c = ny9Var;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ny9 ny9Var = this.c;
        sca scaVar = this.b;
        switch (b) {
            case 0:
                ny9Var.dismiss();
                pm.g(str);
                scaVar.h().i(rf6.M0(2131745866, null)).j();
                return;
            case 1:
                ny9Var.dismiss();
                pm.g(str);
                scaVar.h().i(rf6.M0(2131742608, null)).j();
                return;
            case 2:
                ny9Var.dismiss();
                pm.g(str);
                scaVar.h().i(rf6.M0(2131752496, null)).j();
                return;
            default:
                scaVar.getClass();
                ny9Var.dismiss();
                pm.g("@".concat(str));
                scaVar.h().i(rf6.M0(2131743078, null)).j();
                return;
        }
    }
}
