package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class zj9 extends ak9 {
    public final ua9 f;
    public final sm9 h;

    public zj9(ur4 ur4Var, cu5 cu5Var, j7a j7aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(ur4Var, cu5Var, j7aVar, arrayList, arrayList2, arrayList3);
        ua9 ua9Var;
        Uri.parse(((fi0) cu5Var.get(0)).a);
        long j = j7aVar.e;
        if (j <= 0) {
            ua9Var = null;
        } else {
            ua9Var = new ua9(j7aVar.d, j, null);
        }
        this.f = ua9Var;
        this.h = ua9Var == null ? new sm9(new ua9(0L, -1L, null), (byte) 10) : null;
    }

    @Override
    public final String a() {
        return null;
    }

    @Override
    public final s83 b() {
        return this.h;
    }

    @Override
    public final ua9 c() {
        return this.f;
    }
}
