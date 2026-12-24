package defpackage;

import java.util.regex.Pattern;
public final class w16 extends sw5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final jq6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? jq6Var = new jq6();
        jq6Var.g = xu2.l(2, 2, a);
        return jq6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
