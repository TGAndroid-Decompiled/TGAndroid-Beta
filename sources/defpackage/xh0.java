package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class xh0 extends oa {
    public final boolean d;
    public final boolean e;
    public final ArrayList f = new ArrayList();
    public String h;
    public wh0 n;
    public vh0 r;
    public int s;
    public boolean w;

    public xh0(boolean z, boolean z2) {
        this.d = z;
        this.e = z2;
    }

    public final void F() {
        if (this.r != null) {
            Utilities.g.a(this.r);
            this.r = null;
        }
        this.s++;
    }

    public final void G(String str) {
        F();
        if (TextUtils.isEmpty(str)) {
            this.f.clear();
            this.w = false;
            f();
            return;
        }
        this.w = true;
        dr3 dr3Var = Utilities.g;
        vh0 vh0Var = new vh0((si6) this, str, (byte) 0);
        this.r = vh0Var;
        dr3Var.c(vh0Var, 400L);
    }
}
