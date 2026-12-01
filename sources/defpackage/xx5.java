package defpackage;

import java.util.regex.Pattern;
public final class xx5 extends vs5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final em6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? em6Var = new em6();
        em6Var.g = et2.m(2, 2, a);
        return em6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
