package defpackage;

import java.util.Locale;
import java.util.UUID;
public final class zja {
    public final upe a;
    public final acf b;

    public zja(upe upeVar, acf acfVar) {
        upeVar.getClass();
        acfVar.getClass();
        this.a = upeVar;
        this.b = acfVar;
    }

    public final sja a(sja sjaVar) {
        String str;
        int i;
        String str2;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = qnb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (sjaVar != null && (str2 = sjaVar.b) != null) {
            str = str2;
        } else {
            str = lowerCase;
        }
        if (sjaVar != null) {
            i = sjaVar.c + 1;
        } else {
            i = 0;
        }
        int i2 = i;
        this.a.getClass();
        return new sja(lowerCase, str, i2, upe.a().b);
    }
}
