package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public final class xy6 {
    public String a;
    public Uri b;
    public final yy6 c = new yy6();
    public final bz6 d = new bz6();
    public final List e = Collections.EMPTY_LIST;
    public final yu5 f;
    public final long g;
    public final dz6 h;
    public gz6 i;

    public xy6() {
        wu5 wu5Var = yu5.b;
        this.f = ii9.e;
        this.h = new dz6();
        this.i = gz6.d;
        this.g = -9223372036854775807L;
    }

    public final kz6 a() {
        boolean z;
        fz6 fz6Var;
        bz6 bz6Var = this.d;
        if (bz6Var.b != null && bz6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        k7f.p(z);
        Uri uri = this.b;
        cz6 cz6Var = null;
        if (uri != null) {
            if (bz6Var.a != null) {
                cz6Var = new cz6(bz6Var);
            }
            fz6Var = new fz6(uri, null, cz6Var, null, this.e, null, this.f, this.g);
        } else {
            fz6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        yy6 yy6Var = this.c;
        yy6Var.getClass();
        ?? zy6Var = new zy6(yy6Var);
        dz6 dz6Var = this.h;
        dz6Var.getClass();
        return new kz6(str2, zy6Var, fz6Var, new ez6(dz6Var), sz6.M, this.i);
    }
}
