package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public final class yu6 {
    public String a;
    public Uri b;
    public final zu6 c = new zu6();
    public final cv6 d = new cv6();
    public final List e = Collections.EMPTY_LIST;
    public final sq5 f;
    public final long g;
    public final ev6 h;
    public hv6 i;

    public yu6() {
        qq5 qq5Var = sq5.b;
        this.f = yc9.e;
        this.h = new ev6();
        this.i = hv6.d;
        this.g = -9223372036854775807L;
    }

    public final lv6 a() {
        boolean z;
        gv6 gv6Var;
        cv6 cv6Var = this.d;
        if (cv6Var.b != null && cv6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        u0f.p(z);
        Uri uri = this.b;
        dv6 dv6Var = null;
        if (uri != null) {
            if (cv6Var.a != null) {
                dv6Var = new dv6(cv6Var);
            }
            gv6Var = new gv6(uri, null, dv6Var, null, this.e, null, this.f, this.g);
        } else {
            gv6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        zu6 zu6Var = this.c;
        zu6Var.getClass();
        ?? av6Var = new av6(zu6Var);
        ev6 ev6Var = this.h;
        ev6Var.getClass();
        return new lv6(str2, av6Var, gv6Var, new fv6(ev6Var), tv6.M, this.i);
    }
}
