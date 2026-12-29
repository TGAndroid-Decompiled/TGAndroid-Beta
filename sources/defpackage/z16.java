package defpackage;

import java.util.regex.Pattern;
public final class z16 extends ow5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final rq6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? rq6Var = new rq6();
        rq6Var.g = eu2.n(2, 2, a);
        return rq6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
