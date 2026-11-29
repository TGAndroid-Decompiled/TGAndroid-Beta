package defpackage;

import android.content.Context;
import android.view.View;
public final class z67 extends plc {
    public final Context a;
    public final t77 b;

    public z67(t77 t77Var, Context context) {
        this.b = t77Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new n77(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((q77) this.b.e.a.get(i)).a;
    }
}
