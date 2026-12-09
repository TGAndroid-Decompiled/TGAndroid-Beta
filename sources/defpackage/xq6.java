package defpackage;

import java.util.regex.Pattern;
public final class xq6 extends jv5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final vo6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? vo6Var = new vo6();
        vo6Var.g = lu2.m(1, 1, a);
        return vo6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
