package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public final class wt6 {
    public String a;
    public Uri b;
    public final xt6 c = new xt6();
    public final au6 d = new au6();
    public final List e = Collections.EMPTY_LIST;
    public final op5 f;
    public final long g;
    public final cu6 h;
    public fu6 i;

    public wt6() {
        mp5 mp5Var = op5.b;
        this.f = rb9.e;
        this.h = new cu6();
        this.i = fu6.d;
        this.g = -9223372036854775807L;
    }

    public final ju6 a() {
        boolean z;
        eu6 eu6Var;
        au6 au6Var = this.d;
        if (au6Var.b != null && au6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        yye.p(z);
        Uri uri = this.b;
        bu6 bu6Var = null;
        if (uri != null) {
            if (au6Var.a != null) {
                bu6Var = new bu6(au6Var);
            }
            eu6Var = new eu6(uri, null, bu6Var, null, this.e, null, this.f, this.g);
        } else {
            eu6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        xt6 xt6Var = this.c;
        xt6Var.getClass();
        ?? yt6Var = new yt6(xt6Var);
        cu6 cu6Var = this.h;
        cu6Var.getClass();
        return new ju6(str2, yt6Var, eu6Var, new du6(cu6Var), ru6.M, this.i);
    }
}
