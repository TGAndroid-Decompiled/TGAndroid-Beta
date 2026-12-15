package defpackage;
public final class xd4 implements Runnable {
    public final byte a;
    public final String b;
    public final he4 c;

    public xd4(String str, he4 he4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = he4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        he4 he4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                je4 h = ee4.h(str);
                h.b();
                he4 he4Var2 = h.l;
                if (he4Var2 != null && he4Var2.c == he4Var.c) {
                    h.l = null;
                }
                h.b.add(he4Var);
                h.c();
                if (h.h) {
                    ee4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                return;
            default:
                je4 h2 = ee4.h(str);
                h2.b();
                h2.l = he4Var;
                h2.c();
                return;
        }
    }
}
