package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class yz7 extends k26 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final lw6 b() {
        int i;
        this.d++;
        lw6 lw6Var = (lw6) this.b.d;
        if (lw6Var instanceof a5c) {
            a5c a5cVar = (a5c) lw6Var;
            if (a5cVar.g.endsWith(" ")) {
                String str = a5cVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    a5cVar.g = ax2.n(i, 0, str);
                }
                if (i >= 2) {
                    return new q94((byte) 1);
                }
                return new q94((byte) 2);
            }
        }
        return new q94((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
