package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class yz6 {
    public static final cea f;
    public static final cea g;
    public static final lk8 h;
    public static final lk8 i;
    public final cea a;
    public final lk8 b;
    public final or5 c;
    public final or5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        zd9 zd9Var = bea.d;
        int i3 = 0;
        while (true) {
            int i4 = zd9Var.d;
            i2 = zd9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new bea(((Integer) zd9Var.get(i3)).intValue()));
            i3++;
        }
        zd9 zd9Var2 = bea.e;
        for (int i5 = 0; i5 < zd9Var2.d; i5++) {
            hashSet.add(new bea(((Integer) zd9Var2.get(i5)).intValue()));
        }
        f = new cea(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new bea(((Integer) zd9Var.get(i6)).intValue()));
        }
        g = new cea(hashSet2);
        xb9 xb9Var = new xb9((byte) 10);
        zd9 zd9Var3 = bea.f;
        xb9Var.i(zd9Var3);
        xb9Var.i(bea.g);
        xb9Var.i(bea.d);
        xb9Var.i(bea.e);
        new cea((HashSet) xb9Var.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < zd9Var3.d; i7++) {
            hashSet3.add(new bea(((Integer) zd9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new bea(((Integer) zd9Var.get(i8)).intValue()));
        }
        new cea(hashSet3);
        kk8 kk8Var = new kk8();
        jm4 jm4Var = kk8.b;
        z31 z31Var = kk8Var.a;
        z31Var.c(jm4Var);
        z31Var.c(kk8.c);
        h = kk8Var.b();
        kk8 kk8Var2 = new kk8();
        kk8Var2.a.c(jm4Var);
        i = kk8Var2.b();
    }

    public yz6(cea ceaVar, lk8 lk8Var, or5 or5Var, or5 or5Var2, Bundle bundle) {
        this.a = ceaVar;
        this.b = lk8Var;
        this.c = or5Var;
        this.d = or5Var2;
        this.e = bundle;
    }
}
