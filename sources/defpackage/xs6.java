package defpackage;

import java.util.regex.Pattern;
public final class xs6 extends sw5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final jq6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? jq6Var = new jq6();
        jq6Var.g = xu2.l(1, 1, a);
        return jq6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
