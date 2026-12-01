package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class zg0 extends ka {
    public final boolean d;
    public final boolean e;
    public final ArrayList f = new ArrayList();
    public String h;
    public yg0 n;
    public xg0 r;
    public int s;
    public boolean w;

    public zg0(boolean z, boolean z2) {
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
        aq3 aq3Var = Utilities.g;
        xg0 xg0Var = new xg0((dg6) this, str, (byte) 0);
        this.r = xg0Var;
        aq3Var.d(xg0Var, 400L);
    }
}
