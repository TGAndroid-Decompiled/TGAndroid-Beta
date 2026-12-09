package defpackage;

import android.text.TextUtils;
public final class z37 implements h47 {
    public final byte a;
    public final i47 b;
    public final Object c;

    public z37(i47 i47Var, Object obj, byte b) {
        this.a = b;
        this.b = i47Var;
        this.c = obj;
    }

    @Override
    public final void a(p27 p27Var) {
        byte b = this.a;
        Object obj = this.c;
        i47 i47Var = this.b;
        switch (b) {
            case 0:
                q37 q37Var = i47Var.j;
                q37Var.t();
                ((bp2) obj).e(q37Var.t);
                return;
            default:
                String str = ((gy6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    ood.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    return;
                }
                q37 q37Var2 = i47Var.j;
                q37Var2.t();
                po8 po8Var = q37Var2.t;
                if (!po8Var.m0(17)) {
                    ood.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    return;
                }
                o0c y0 = po8Var.y0();
                n0c n0cVar = new n0c();
                for (int i = 0; i < y0.o(); i++) {
                    if (TextUtils.equals(y0.m(i, n0cVar, 0L).b.a, str)) {
                        po8Var.O(i);
                        return;
                    }
                }
                return;
        }
    }
}
