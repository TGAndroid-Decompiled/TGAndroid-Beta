package defpackage;

import java.util.Locale;
public enum y1c extends m4c {
    public y1c() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        String str;
        if (pl1Var.m('/')) {
            w1cVar.e();
            w1cVar.a(m4c.w);
            return;
        }
        if (pl1Var.o() && w1cVar.o != null) {
            String str2 = "</" + w1cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (pl1Var.p(lowerCase) <= -1 && pl1Var.p(upperCase) <= -1) {
                r1c d = w1cVar.d(false);
                String str3 = w1cVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                w1cVar.i = d;
                w1cVar.k();
                pl1Var.q();
                w1cVar.c = m4c.a;
                return;
            }
        }
        w1cVar.h("<");
        w1cVar.c = m4c.c;
    }
}
