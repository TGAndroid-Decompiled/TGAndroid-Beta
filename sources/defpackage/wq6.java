package defpackage;

import java.util.regex.Pattern;
public final class wq6 extends iv5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final uo6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? uo6Var = new uo6();
        uo6Var.g = ku2.m(1, 1, a);
        return uo6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
