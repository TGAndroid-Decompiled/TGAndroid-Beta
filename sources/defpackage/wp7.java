package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class wp7 extends pt5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final xm6 b() {
        int i;
        this.d++;
        xm6 xm6Var = (xm6) this.b.d;
        if (xm6Var instanceof nqb) {
            nqb nqbVar = (nqb) xm6Var;
            if (nqbVar.g.endsWith(" ")) {
                String str = nqbVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    nqbVar.g = wt2.n(i, 0, str);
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
