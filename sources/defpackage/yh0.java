package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class yh0 extends na {
    public final boolean d;
    public final boolean e;
    public final ArrayList f = new ArrayList();
    public String h;
    public xh0 n;
    public wh0 r;
    public int s;
    public boolean w;

    public yh0(boolean z, boolean z2) {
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
        cr3 cr3Var = Utilities.g;
        wh0 wh0Var = new wh0((ri6) this, str, (byte) 0);
        this.r = wh0Var;
        cr3Var.c(wh0Var, 400L);
    }
}
