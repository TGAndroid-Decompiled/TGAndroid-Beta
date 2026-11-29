package defpackage;

import java.util.regex.Pattern;
public final class zm6 extends rr5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final yk6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? yk6Var = new yk6();
        yk6Var.g = ht2.n(1, 1, a);
        return yk6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
