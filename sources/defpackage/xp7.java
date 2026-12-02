package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class xp7 extends qt5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final ym6 b() {
        int i;
        this.d++;
        ym6 ym6Var = (ym6) this.b.d;
        if (ym6Var instanceof oqb) {
            oqb oqbVar = (oqb) ym6Var;
            if (oqbVar.g.endsWith(" ")) {
                String str = oqbVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    oqbVar.g = wt2.n(i, 0, str);
                }
                if (i >= 2) {
                    return new s44((byte) 1);
                }
                return new s44((byte) 2);
            }
        }
        return new s44((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
