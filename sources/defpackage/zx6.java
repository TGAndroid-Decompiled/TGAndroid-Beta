package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public final class zx6 {
    public String a;
    public Uri b;
    public final ay6 c = new ay6();
    public final dy6 d = new dy6();
    public final List e = Collections.EMPTY_LIST;
    public final bu5 f;
    public final long g;
    public final fy6 h;
    public iy6 i;

    public zx6() {
        zt5 zt5Var = bu5.b;
        this.f = dh9.e;
        this.h = new fy6();
        this.i = iy6.d;
        this.g = -9223372036854775807L;
    }

    public final my6 a() {
        boolean z;
        hy6 hy6Var;
        dy6 dy6Var = this.d;
        if (dy6Var.b != null && dy6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        g5f.p(z);
        Uri uri = this.b;
        ey6 ey6Var = null;
        if (uri != null) {
            if (dy6Var.a != null) {
                ey6Var = new ey6(dy6Var);
            }
            hy6Var = new hy6(uri, null, ey6Var, null, this.e, null, this.f, this.g);
        } else {
            hy6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        ay6 ay6Var = this.c;
        ay6Var.getClass();
        ?? by6Var = new by6(ay6Var);
        fy6 fy6Var = this.h;
        fy6Var.getClass();
        return new my6(str2, by6Var, hy6Var, new gy6(fy6Var), uy6.M, this.i);
    }
}
