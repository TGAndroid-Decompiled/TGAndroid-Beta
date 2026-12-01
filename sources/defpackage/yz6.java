package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class yz6 {
    public static final gea f;
    public static final gea g;
    public static final pk8 h;
    public static final pk8 i;
    public final gea a;
    public final pk8 b;
    public final or5 c;
    public final or5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        de9 de9Var = fea.d;
        int i3 = 0;
        while (true) {
            int i4 = de9Var.d;
            i2 = de9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new fea(((Integer) de9Var.get(i3)).intValue()));
            i3++;
        }
        de9 de9Var2 = fea.e;
        for (int i5 = 0; i5 < de9Var2.d; i5++) {
            hashSet.add(new fea(((Integer) de9Var2.get(i5)).intValue()));
        }
        f = new gea(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new fea(((Integer) de9Var.get(i6)).intValue()));
        }
        g = new gea(hashSet2);
        bc9 bc9Var = new bc9((byte) 10);
        de9 de9Var3 = fea.f;
        bc9Var.i(de9Var3);
        bc9Var.i(fea.g);
        bc9Var.i(fea.d);
        bc9Var.i(fea.e);
        new gea((HashSet) bc9Var.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < de9Var3.d; i7++) {
            hashSet3.add(new fea(((Integer) de9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new fea(((Integer) de9Var.get(i8)).intValue()));
        }
        new gea(hashSet3);
        ok8 ok8Var = new ok8();
        jm4 jm4Var = ok8.b;
        z31 z31Var = ok8Var.a;
        z31Var.c(jm4Var);
        z31Var.c(ok8.c);
        h = ok8Var.b();
        ok8 ok8Var2 = new ok8();
        ok8Var2.a.c(jm4Var);
        i = ok8Var2.b();
    }

    public yz6(gea geaVar, pk8 pk8Var, or5 or5Var, or5 or5Var2, Bundle bundle) {
        this.a = geaVar;
        this.b = pk8Var;
        this.c = or5Var;
        this.d = or5Var2;
        this.e = bundle;
    }
}
