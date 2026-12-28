package defpackage;

import android.view.View;
import java.util.HashMap;
import java.util.HashSet;
public abstract class xt2 {
    public int a = 1;
    public Object b;
    public Object c;

    public abstract int a(View view);

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e();

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l(View view);

    public abstract int m(View view);

    public final void n() {
        this.a = 2;
    }

    public final void o(String str) {
        this.b = str;
    }

    public abstract void p(int i);

    public final void q(bl2 bl2Var, au2 au2Var) {
        String str = (String) this.c;
        if (str != null && !str.isEmpty()) {
            au2Var.b = (String) this.c;
        }
        HashMap hashMap = (HashMap) bl2Var.b;
        String str2 = au2Var.a;
        if (!hashMap.containsKey(str2)) {
            if (((HashSet) bl2Var.c).add(au2Var.e())) {
                hashMap.put(str2, au2Var);
                return;
            } else {
                ua5.o(au2Var.e(), "Config storage key used twice: ");
                return;
            }
        }
        vce.b(h50.i("Config key registered twice: ", str2));
    }

    public final void r(boolean z, Number number) {
        if (z) {
            return;
        }
        String s = s();
        throw new IllegalStateException("Config key " + s + ": default " + number + " is outside its range");
    }

    public final String s() {
        String str = (String) this.b;
        if (str != null && !str.isEmpty()) {
            return (String) this.b;
        }
        vce.b("Config key without a name");
        return null;
    }

    public final void t(String str) {
        this.c = str;
    }
}
