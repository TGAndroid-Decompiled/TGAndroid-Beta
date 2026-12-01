package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public final class wv6 {
    public String a;
    public Uri b;
    public final xv6 c = new xv6();
    public final aw6 d = new aw6();
    public final List e = Collections.EMPTY_LIST;
    public final pr5 f;
    public final long g;
    public final cw6 h;
    public fw6 i;

    public wv6() {
        nr5 nr5Var = pr5.b;
        this.f = ce9.e;
        this.h = new cw6();
        this.i = fw6.d;
        this.g = -9223372036854775807L;
    }

    public final jw6 a() {
        boolean z;
        ew6 ew6Var;
        aw6 aw6Var = this.d;
        if (aw6Var.b != null && aw6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        x1f.p(z);
        Uri uri = this.b;
        bw6 bw6Var = null;
        if (uri != null) {
            if (aw6Var.a != null) {
                bw6Var = new bw6(aw6Var);
            }
            ew6Var = new ew6(uri, null, bw6Var, null, this.e, null, this.f, this.g);
        } else {
            ew6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        xv6 xv6Var = this.c;
        xv6Var.getClass();
        ?? yv6Var = new yv6(xv6Var);
        cw6 cw6Var = this.h;
        cw6Var.getClass();
        return new jw6(str2, yv6Var, ew6Var, new dw6(cw6Var), rw6.M, this.i);
    }
}
