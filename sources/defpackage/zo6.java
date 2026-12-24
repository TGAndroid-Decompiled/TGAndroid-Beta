package defpackage;

import android.os.Build;
import java.util.Locale;
public final class zo6 {
    public static final zo6 b = a(new Locale[0]);
    public final bp6 a;

    public zo6(bp6 bp6Var) {
        this.a = bp6Var;
    }

    public static zo6 a(Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new zo6(new cp6(gk0.e(localeArr)));
        }
        return new zo6(new ap6(localeArr));
    }

    public static zo6 b(String str) {
        if (str != null && !str.isEmpty()) {
            String[] split = str.split(",", -1);
            int length = split.length;
            Locale[] localeArr = new Locale[length];
            for (int i = 0; i < length; i++) {
                String str2 = split[i];
                int i2 = yo6.a;
                localeArr[i] = Locale.forLanguageTag(str2);
            }
            return a(localeArr);
        }
        return b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zo6) {
            if (this.a.equals(((zo6) obj).a)) {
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
