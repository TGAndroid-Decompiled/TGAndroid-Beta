package defpackage;

import java.util.Locale;
import java.util.UUID;
public final class zha {
    public final g0c a;
    public final mlc b;

    public zha(g0c g0cVar, mlc mlcVar) {
        g0cVar.getClass();
        mlcVar.getClass();
        this.a = g0cVar;
        this.b = mlcVar;
    }

    public final sha a(sha shaVar) {
        String str;
        int i;
        String str2;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = zlb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (shaVar != null && (str2 = shaVar.b) != null) {
            str = str2;
        } else {
            str = lowerCase;
        }
        if (shaVar != null) {
            i = shaVar.c + 1;
        } else {
            i = 0;
        }
        int i2 = i;
        this.a.getClass();
        return new sha(lowerCase, str, i2, g0c.a().b);
    }
}
