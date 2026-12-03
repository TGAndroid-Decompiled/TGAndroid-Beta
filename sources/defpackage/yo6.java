package defpackage;

import java.util.regex.Pattern;
public final class yo6 extends pt5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final xm6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? xm6Var = new xm6();
        xm6Var.g = wt2.n(1, 1, a);
        return xm6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
