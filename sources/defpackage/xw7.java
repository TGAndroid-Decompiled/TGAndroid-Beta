package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
public final class xw7 extends r3 {
    public final r3 e;
    public final zo4 f;

    public xw7(r3 r3Var, zo4 zo4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = zo4Var;
    }

    @Override
    public final void b() {
        this.e.b();
    }

    @Override
    public final Map d() {
        return new ly6(this.e.a(), new cs6(this, (byte) 19));
    }

    @Override
    public final Collection e() {
        return new q3(this, (byte) 0);
    }

    @Override
    public final Set f() {
        return this.e.j();
    }

    @Override
    public final Iterator h() {
        return new h76(this.e.g().iterator(), new iy6(this.f));
    }

    @Override
    public final Collection i(Object obj) {
        return j0h.b((List) this.e.i(obj), new gy6(this.f, obj));
    }

    @Override
    public final boolean k(Object obj, Object obj2) {
        return i(obj).remove(obj2);
    }

    @Override
    public final int l() {
        return this.e.l();
    }
}
