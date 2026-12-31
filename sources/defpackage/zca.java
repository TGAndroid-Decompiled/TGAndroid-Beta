package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
public final class zca {
    public static final wd9 d;
    public static final wd9 e;
    public static final wd9 f;
    public static final wd9 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        mp4 mp4Var = vr5.b;
        wd9 wd9Var = wd9.e;
        d = wd9Var;
        e = vr5.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        q5i.a(7, objArr);
        f = vr5.o(7, objArr);
        g = wd9Var;
        String str = pjf.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public zca(int i2) {
        boolean z;
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        a7i.e("commandCode shouldn't be COMMAND_CODE_CUSTOM", z);
        this.a = i2;
        this.b = "";
        this.c = Bundle.EMPTY;
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putInt(h, this.a);
        bundle.putString(i, this.b);
        bundle.putBundle(j, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zca) {
            zca zcaVar = (zca) obj;
            if (this.a == zcaVar.a && TextUtils.equals(this.b, zcaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.a));
    }

    public zca(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
