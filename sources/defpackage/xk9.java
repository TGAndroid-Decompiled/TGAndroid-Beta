package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class xk9 extends yk9 {
    public final sb9 f;
    public final lv8 h;

    public xk9(is4 is4Var, bv5 bv5Var, n8a n8aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(is4Var, bv5Var, n8aVar, arrayList, arrayList2, arrayList3);
        sb9 sb9Var;
        Uri.parse(((gi0) bv5Var.get(0)).a);
        long j = n8aVar.e;
        if (j <= 0) {
            sb9Var = null;
        } else {
            sb9Var = new sb9(n8aVar.d, j, null);
        }
        this.f = sb9Var;
        this.h = sb9Var == null ? new lv8(new sb9(0L, -1L, null), (byte) 16) : null;
    }

    @Override
    public final String a() {
        return null;
    }

    @Override
    public final e93 b() {
        return this.h;
    }

    @Override
    public final sb9 d() {
        return this.f;
    }
}
