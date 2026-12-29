package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;
public final class ybf {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static ybf c;
    public final d8i a;

    public ybf(d8i d8iVar) {
        this.a = d8iVar;
    }

    public final boolean a(kc0 kc0Var) {
        if (!TextUtils.isEmpty(kc0Var.c)) {
            this.a.getClass();
            if (kc0Var.f + kc0Var.e < (System.currentTimeMillis() / 1000) + 3600) {
                return true;
            }
            return false;
        }
        return true;
    }
}
