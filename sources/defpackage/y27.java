package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class y27 {
    public static final nia f;
    public static final nia g;
    public static final to8 h;
    public static final to8 i;
    public final nia a;
    public final to8 b;
    public final yu5 c;
    public final yu5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        ii9 ii9Var = mia.d;
        int i3 = 0;
        while (true) {
            int i4 = ii9Var.d;
            i2 = ii9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new mia(((Integer) ii9Var.get(i3)).intValue()));
            i3++;
        }
        ii9 ii9Var2 = mia.e;
        for (int i5 = 0; i5 < ii9Var2.d; i5++) {
            hashSet.add(new mia(((Integer) ii9Var2.get(i5)).intValue()));
        }
        f = new nia(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new mia(((Integer) ii9Var.get(i6)).intValue()));
        }
        g = new nia(hashSet2);
        r55 r55Var = new r55((byte) 1);
        ii9 ii9Var3 = mia.f;
        r55Var.a(ii9Var3);
        r55Var.a(mia.g);
        r55Var.a(mia.d);
        r55Var.a(mia.e);
        new nia(r55Var.a);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < ii9Var3.d; i7++) {
            hashSet3.add(new mia(((Integer) ii9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new mia(((Integer) ii9Var.get(i8)).intValue()));
        }
        new nia(hashSet3);
        so8 so8Var = new so8();
        ho4 ho4Var = so8.b;
        w41 w41Var = so8Var.a;
        w41Var.c(ho4Var);
        w41Var.c(so8.c);
        h = so8Var.b();
        so8 so8Var2 = new so8();
        so8Var2.a.c(ho4Var);
        i = so8Var2.b();
    }

    public y27(nia niaVar, to8 to8Var, yu5 yu5Var, yu5 yu5Var2, Bundle bundle) {
        this.a = niaVar;
        this.b = to8Var;
        this.c = yu5Var;
        this.d = yu5Var2;
        this.e = bundle;
    }
}
