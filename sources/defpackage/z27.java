package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class z27 {
    public static final oia f;
    public static final oia g;
    public static final uo8 h;
    public static final uo8 i;
    public final oia a;
    public final uo8 b;
    public final zu5 c;
    public final zu5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        ji9 ji9Var = nia.d;
        int i3 = 0;
        while (true) {
            int i4 = ji9Var.d;
            i2 = ji9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new nia(((Integer) ji9Var.get(i3)).intValue()));
            i3++;
        }
        ji9 ji9Var2 = nia.e;
        for (int i5 = 0; i5 < ji9Var2.d; i5++) {
            hashSet.add(new nia(((Integer) ji9Var2.get(i5)).intValue()));
        }
        f = new oia(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new nia(((Integer) ji9Var.get(i6)).intValue()));
        }
        g = new oia(hashSet2);
        s55 s55Var = new s55((byte) 1);
        ji9 ji9Var3 = nia.f;
        s55Var.a(ji9Var3);
        s55Var.a(nia.g);
        s55Var.a(nia.d);
        s55Var.a(nia.e);
        new oia(s55Var.a);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < ji9Var3.d; i7++) {
            hashSet3.add(new nia(((Integer) ji9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new nia(((Integer) ji9Var.get(i8)).intValue()));
        }
        new oia(hashSet3);
        to8 to8Var = new to8();
        io4 io4Var = to8.b;
        w41 w41Var = to8Var.a;
        w41Var.c(io4Var);
        w41Var.c(to8.c);
        h = to8Var.b();
        to8 to8Var2 = new to8();
        to8Var2.a.c(io4Var);
        i = to8Var2.b();
    }

    public z27(oia oiaVar, uo8 uo8Var, zu5 zu5Var, zu5 zu5Var2, Bundle bundle) {
        this.a = oiaVar;
        this.b = uo8Var;
        this.c = zu5Var;
        this.d = zu5Var2;
        this.e = bundle;
    }
}
