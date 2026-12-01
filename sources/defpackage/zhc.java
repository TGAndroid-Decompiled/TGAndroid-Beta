package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;
public final class zhc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static zhc c;
    public final nge a;

    public zhc(nge ngeVar) {
        this.a = ngeVar;
    }

    public final boolean a(sa0 sa0Var) {
        if (!TextUtils.isEmpty(sa0Var.c)) {
            this.a.getClass();
            if (sa0Var.f + sa0Var.e < (System.currentTimeMillis() / 1000) + 3600) {
                return true;
            }
            return false;
        }
        return true;
    }
}
