package defpackage;
public final class wy4 implements Runnable {
    public final byte a;
    public final yy4 b;

    public wy4(yy4 yy4Var, byte b) {
        this.a = b;
        this.b = yy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yy4 yy4Var = this.b;
        switch (b) {
            case 0:
                yy4Var.E();
                return;
            default:
                jl3 jl3Var = new jl3(of4.l(3, "onlySelect", "dialogsType", true));
                jl3Var.H2 = new sv3(yy4Var, "https://t.me/giftcode/" + yy4Var.h, (byte) 7);
                yy4Var.e.presentFragment(jl3Var);
                ((zy4) yy4Var).r.dismiss();
                return;
        }
    }
}
