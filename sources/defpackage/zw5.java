package defpackage;

import java.util.regex.Pattern;
public final class zw5 extends zr5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final hl6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? hl6Var = new hl6();
        hl6Var.g = ls2.m(2, 2, a);
        return hl6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
