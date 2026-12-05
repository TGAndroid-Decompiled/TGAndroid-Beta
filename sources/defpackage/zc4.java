package defpackage;
public final class zc4 implements Runnable {
    public final byte a;
    public final String b;
    public final jd4 c;

    public zc4(String str, jd4 jd4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = jd4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jd4 jd4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ld4 h = gd4.h(str);
                h.b();
                jd4 jd4Var2 = h.l;
                if (jd4Var2 != null && jd4Var2.c == jd4Var.c) {
                    h.l = null;
                }
                h.b.add(jd4Var);
                h.c();
                if (h.h) {
                    gd4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                return;
            default:
                ld4 h2 = gd4.h(str);
                h2.b();
                h2.l = jd4Var;
                h2.c();
                return;
        }
    }
}
