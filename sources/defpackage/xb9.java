package defpackage;

import android.os.Bundle;
public abstract class xb9 {
    public static final String a;

    static {
        String str = smc.a;
        a = "0";
    }

    public static xb9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = v1c.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        o7f.f(z2);
                        if (bundle.getBoolean(v1c.d, false)) {
                            return new v1c(bundle.getBoolean(v1c.e, false));
                        }
                        return new v1c();
                    }
                    ji6.j(ss9.j(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = d5b.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                o7f.f(z);
                int i2 = bundle.getInt(d5b.d, 5);
                float f = bundle.getFloat(d5b.e, -1.0f);
                if (f == -1.0f) {
                    return new d5b(i2);
                }
                return new d5b(i2, f);
            }
            String str4 = nf8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            o7f.f(z);
            float f2 = bundle.getFloat(nf8.c, -1.0f);
            if (f2 == -1.0f) {
                return new nf8();
            }
            return new nf8(f2);
        }
        String str5 = hm5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        o7f.f(z2);
        if (bundle.getBoolean(hm5.d, false)) {
            return new hm5(bundle.getBoolean(hm5.e, false));
        }
        return new hm5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
