package defpackage;
public final class web implements Runnable {
    public final byte a;
    public final yeb b;

    public web(yeb yebVar, byte b) {
        this.a = b;
        this.b = yebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yeb yebVar = this.b;
        switch (b) {
            case 0:
                yebVar.b();
                return;
            case 1:
                yebVar.a();
                return;
            default:
                w41 w41Var = yebVar.d;
                afb afbVar = yebVar.q;
                web webVar = yebVar.p;
                ug7 ug7Var = yebVar.b;
                if (!yebVar.l) {
                    yebVar.l = true;
                    ug7Var.f((int) yebVar.k, yebVar.c(), true);
                    long j = afbVar.g;
                    int i = afbVar.a;
                    afbVar.g = j + yebVar.k;
                    v18.f(i).k(225, new Object[0]);
                    yebVar.k = 0L;
                    v18.f(i).k(106, Long.valueOf(ug7.B0(ug7Var.k)), Integer.valueOf(ug7Var.f1()), ug7Var.k.reactions);
                }
                if (!yebVar.m) {
                    yebVar.m = true;
                    yebVar.f.b = 5000L;
                    cm.r(webVar);
                    cm.g3(webVar, 5000L);
                    w41Var.k(true);
                    w41Var.w = webVar;
                }
                yebVar.e.b.setText(yebVar.d());
                return;
        }
    }
}
