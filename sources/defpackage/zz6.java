package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class zz6 {
    public static final fea f;
    public static final fea g;
    public static final nk8 h;
    public static final nk8 i;
    public final fea a;
    public final nk8 b;
    public final pr5 c;
    public final pr5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        ce9 ce9Var = eea.d;
        int i3 = 0;
        while (true) {
            int i4 = ce9Var.d;
            i2 = ce9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new eea(((Integer) ce9Var.get(i3)).intValue()));
            i3++;
        }
        ce9 ce9Var2 = eea.e;
        for (int i5 = 0; i5 < ce9Var2.d; i5++) {
            hashSet.add(new eea(((Integer) ce9Var2.get(i5)).intValue()));
        }
        f = new fea(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new eea(((Integer) ce9Var.get(i6)).intValue()));
        }
        g = new fea(hashSet2);
        ac9 ac9Var = new ac9((byte) 10);
        ce9 ce9Var3 = eea.f;
        ac9Var.i(ce9Var3);
        ac9Var.i(eea.g);
        ac9Var.i(eea.d);
        ac9Var.i(eea.e);
        new fea((HashSet) ac9Var.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < ce9Var3.d; i7++) {
            hashSet3.add(new eea(((Integer) ce9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new eea(((Integer) ce9Var.get(i8)).intValue()));
        }
        new fea(hashSet3);
        mk8 mk8Var = new mk8();
        km4 km4Var = mk8.b;
        z31 z31Var = mk8Var.a;
        z31Var.c(km4Var);
        z31Var.c(mk8.c);
        h = mk8Var.b();
        mk8 mk8Var2 = new mk8();
        mk8Var2.a.c(km4Var);
        i = mk8Var2.b();
    }

    public zz6(fea feaVar, nk8 nk8Var, pr5 pr5Var, pr5 pr5Var2, Bundle bundle) {
        this.a = feaVar;
        this.b = nk8Var;
        this.c = pr5Var;
        this.d = pr5Var2;
        this.e = bundle;
    }
}
