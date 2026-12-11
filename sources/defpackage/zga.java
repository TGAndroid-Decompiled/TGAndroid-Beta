package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
public final class zga {
    public static final dh9 d;
    public static final dh9 e;
    public static final dh9 f;
    public static final dh9 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        zt5 zt5Var = bu5.b;
        dh9 dh9Var = dh9.e;
        d = dh9Var;
        e = bu5.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        v3f.a(7, objArr);
        f = bu5.o(7, objArr);
        g = dh9Var;
        String str = nkc.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public zga(int i2) {
        boolean z;
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        g5f.e("commandCode shouldn't be COMMAND_CODE_CUSTOM", z);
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
        if (obj instanceof zga) {
            zga zgaVar = (zga) obj;
            if (this.a == zgaVar.a && TextUtils.equals(this.b, zgaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.a));
    }

    public zga(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
