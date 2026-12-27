package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class x97 {
    public static final wra f;
    public static final wra g;
    public static final vw8 h;
    public static final vw8 i;
    public final wra a;
    public final vw8 b;
    public final t06 c;
    public final t06 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        tq9 tq9Var = vra.d;
        int i3 = 0;
        while (true) {
            int i4 = tq9Var.d;
            i2 = tq9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new vra(((Integer) tq9Var.get(i3)).intValue()));
            i3++;
        }
        tq9 tq9Var2 = vra.e;
        for (int i5 = 0; i5 < tq9Var2.d; i5++) {
            hashSet.add(new vra(((Integer) tq9Var2.get(i5)).intValue()));
        }
        f = new wra(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new vra(((Integer) tq9Var.get(i6)).intValue()));
        }
        g = new wra(hashSet2);
        g9a g9aVar = new g9a((byte) 3);
        tq9 tq9Var3 = vra.f;
        g9aVar.b(tq9Var3);
        g9aVar.b(vra.g);
        g9aVar.b(vra.d);
        g9aVar.b(vra.e);
        new wra((HashSet) g9aVar.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < tq9Var3.d; i7++) {
            hashSet3.add(new vra(((Integer) tq9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new vra(((Integer) tq9Var.get(i8)).intValue()));
        }
        new wra(hashSet3);
        uw8 uw8Var = new uw8();
        at4 at4Var = uw8.b;
        h61 h61Var = uw8Var.a;
        h61Var.c(at4Var);
        h61Var.c(uw8.c);
        h = uw8Var.b();
        uw8 uw8Var2 = new uw8();
        uw8Var2.a.c(at4Var);
        i = uw8Var2.b();
    }

    public x97(wra wraVar, vw8 vw8Var, t06 t06Var, t06 t06Var2, Bundle bundle) {
        this.a = wraVar;
        this.b = vw8Var;
        this.c = t06Var;
        this.d = t06Var2;
        this.e = bundle;
    }
}
