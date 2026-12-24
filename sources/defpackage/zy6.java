package defpackage;

import java.util.regex.Pattern;
public final class zy6 extends k26 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final lw6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? lw6Var = new lw6();
        lw6Var.g = ax2.n(1, 1, a);
        return lw6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
