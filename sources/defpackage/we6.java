package defpackage;

import android.os.Build;
import java.util.Locale;
public final class we6 {
    public static final we6 b = a(new Locale[0]);
    public final ye6 a;

    public we6(ye6 ye6Var) {
        this.a = ye6Var;
    }

    public static we6 a(Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new we6(new ze6(vh0.e(localeArr)));
        }
        return new we6(new xe6(localeArr));
    }

    public static we6 b(String str) {
        if (str != null && !str.isEmpty()) {
            String[] split = str.split(",", -1);
            int length = split.length;
            Locale[] localeArr = new Locale[length];
            for (int i = 0; i < length; i++) {
                String str2 = split[i];
                int i2 = ve6.a;
                localeArr[i] = Locale.forLanguageTag(str2);
            }
            return a(localeArr);
        }
        return b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof we6) {
            if (this.a.equals(((we6) obj).a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
