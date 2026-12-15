package defpackage;
public final class wd4 implements Runnable {
    public final byte a;
    public final String b;
    public final ge4 c;

    public wd4(String str, ge4 ge4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = ge4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ge4 ge4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ie4 h = de4.h(str);
                h.b();
                ge4 ge4Var2 = h.l;
                if (ge4Var2 != null && ge4Var2.c == ge4Var.c) {
                    h.l = null;
                }
                h.b.add(ge4Var);
                h.c();
                if (h.h) {
                    de4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                return;
            default:
                ie4 h2 = de4.h(str);
                h2.b();
                h2.l = ge4Var;
                h2.c();
                return;
        }
    }
}
