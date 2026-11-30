package defpackage;

import java.util.regex.Pattern;
public final class wv5 extends vq5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final dk6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? dk6Var = new dk6();
        dk6Var.g = ks2.n(2, 2, a);
        return dk6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
