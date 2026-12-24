package defpackage;

import java.util.regex.Pattern;
public final class y76 extends k26 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final lw6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? lw6Var = new lw6();
        lw6Var.g = ax2.n(2, 2, a);
        return lw6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
