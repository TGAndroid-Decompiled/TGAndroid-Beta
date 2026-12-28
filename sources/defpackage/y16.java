package defpackage;

import java.util.regex.Pattern;
public final class y16 extends mw5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final wp6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? wp6Var = new wp6();
        wp6Var.g = du2.n(2, 2, a);
        return wp6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
