package defpackage;

import java.util.regex.Pattern;
public final class zo6 extends qt5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final ym6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? ym6Var = new ym6();
        ym6Var.g = wt2.n(1, 1, a);
        return ym6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
