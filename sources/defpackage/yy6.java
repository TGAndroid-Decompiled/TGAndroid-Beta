package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public final class yy6 {
    public String a;
    public Uri b;
    public final zy6 c = new zy6();
    public final cz6 d = new cz6();
    public final List e = Collections.EMPTY_LIST;
    public final zu5 f;
    public final long g;
    public final ez6 h;
    public hz6 i;

    public yy6() {
        xu5 xu5Var = zu5.b;
        this.f = ji9.e;
        this.h = new ez6();
        this.i = hz6.d;
        this.g = -9223372036854775807L;
    }

    public final lz6 a() {
        boolean z;
        gz6 gz6Var;
        cz6 cz6Var = this.d;
        if (cz6Var.b != null && cz6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        m7f.p(z);
        Uri uri = this.b;
        dz6 dz6Var = null;
        if (uri != null) {
            if (cz6Var.a != null) {
                dz6Var = new dz6(cz6Var);
            }
            gz6Var = new gz6(uri, null, dz6Var, null, this.e, null, this.f, this.g);
        } else {
            gz6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        zy6 zy6Var = this.c;
        zy6Var.getClass();
        ?? az6Var = new az6(zy6Var);
        ez6 ez6Var = this.h;
        ez6Var.getClass();
        return new lz6(str2, az6Var, gz6Var, new fz6(ez6Var), tz6.M, this.i);
    }
}
