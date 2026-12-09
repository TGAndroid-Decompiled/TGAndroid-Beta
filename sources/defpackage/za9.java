package defpackage;

import android.os.Bundle;
public abstract class za9 {
    public static final String a;

    static {
        String str = wkc.a;
        a = "0";
    }

    public static za9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = yzb.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        p5f.f(z2);
                        if (bundle.getBoolean(yzb.d, false)) {
                            return new yzb(bundle.getBoolean(yzb.e, false));
                        }
                        return new yzb();
                    }
                    jh6.j(op9.k(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = p3b.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                p5f.f(z);
                int i2 = bundle.getInt(p3b.d, 5);
                float f = bundle.getFloat(p3b.e, -1.0f);
                if (f == -1.0f) {
                    return new p3b(i2);
                }
                return new p3b(i2, f);
            }
            String str4 = oe8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            p5f.f(z);
            float f2 = bundle.getFloat(oe8.c, -1.0f);
            if (f2 == -1.0f) {
                return new oe8();
            }
            return new oe8(f2);
        }
        String str5 = il5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        p5f.f(z2);
        if (bundle.getBoolean(il5.d, false)) {
            return new il5(bundle.getBoolean(il5.e, false));
        }
        return new il5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
