package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
public abstract class y8g {
    public static final Pattern a = Pattern.compile("^NOTE([ \t].*)?$");

    public static boolean a(h48 h48Var) {
        String n = h48Var.n(StandardCharsets.UTF_8);
        if (n != null && n.startsWith("WEBVTT")) {
            return true;
        }
        return false;
    }

    public static float b(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long c(String str) {
        String str2 = pjf.a;
        String[] split = str.split("\\.", 2);
        long j = 0;
        for (String str3 : split[0].split(":", -1)) {
            j = (j * 60) + Long.parseLong(str3);
        }
        long j2 = j * 1000;
        if (split.length == 2) {
            String trim = split[1].trim();
            if (trim.length() == 3) {
                j2 += Long.parseLong(trim);
            } else {
                qf6.j("Expected 3 decimal places, got: ".concat(trim));
                return 0L;
            }
        }
        return j2 * 1000;
    }

    public static void d(h48 h48Var) {
        int i = h48Var.b;
        if (a(h48Var)) {
            return;
        }
        h48Var.N(i);
        throw k48.a("Expected WEBVTT. Got " + h48Var.n(StandardCharsets.UTF_8), null);
    }
}
