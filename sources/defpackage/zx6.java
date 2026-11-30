package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class zx6 {
    public static final vba f;
    public static final vba g;
    public static final bi8 h;
    public static final bi8 i;
    public final vba a;
    public final bi8 b;
    public final op5 c;
    public final op5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        rb9 rb9Var = uba.d;
        int i3 = 0;
        while (true) {
            int i4 = rb9Var.d;
            i2 = rb9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new uba(((Integer) rb9Var.get(i3)).intValue()));
            i3++;
        }
        rb9 rb9Var2 = uba.e;
        for (int i5 = 0; i5 < rb9Var2.d; i5++) {
            hashSet.add(new uba(((Integer) rb9Var2.get(i5)).intValue()));
        }
        f = new vba(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new uba(((Integer) rb9Var.get(i6)).intValue()));
        }
        g = new vba(hashSet2);
        r29 r29Var = new r29();
        rb9 rb9Var3 = uba.f;
        r29Var.g(rb9Var3);
        r29Var.g(uba.g);
        r29Var.g(uba.d);
        r29Var.g(uba.e);
        new vba((HashSet) r29Var.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < rb9Var3.d; i7++) {
            hashSet3.add(new uba(((Integer) rb9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new uba(((Integer) rb9Var.get(i8)).intValue()));
        }
        new vba(hashSet3);
        ai8 ai8Var = new ai8();
        hl4 hl4Var = ai8.b;
        o31 o31Var = ai8Var.a;
        o31Var.c(hl4Var);
        o31Var.c(ai8.c);
        h = ai8Var.b();
        ai8 ai8Var2 = new ai8();
        ai8Var2.a.c(hl4Var);
        i = ai8Var2.b();
    }

    public zx6(vba vbaVar, bi8 bi8Var, op5 op5Var, op5 op5Var2, Bundle bundle) {
        this.a = vbaVar;
        this.b = bi8Var;
        this.c = op5Var;
        this.d = op5Var2;
        this.e = bundle;
    }
}
