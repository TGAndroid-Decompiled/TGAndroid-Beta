package defpackage;

import java.util.Locale;
public enum xcc extends lfc {
    public xcc() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        String str;
        if (qm1Var.m('/')) {
            vccVar.e();
            vccVar.a(lfc.w);
            return;
        }
        if (qm1Var.o() && vccVar.o != null) {
            String str2 = "</" + vccVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (qm1Var.p(lowerCase) <= -1 && qm1Var.p(upperCase) <= -1) {
                qcc d = vccVar.d(false);
                String str3 = vccVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                vccVar.i = d;
                vccVar.k();
                qm1Var.q();
                vccVar.c = lfc.a;
                return;
            }
        }
        vccVar.h("<");
        vccVar.c = lfc.c;
    }
}
