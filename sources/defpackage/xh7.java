package defpackage;

import android.content.Context;
import android.view.View;
public final class xh7 extends g4d {
    public final Context a;
    public final si7 b;

    public xh7(si7 si7Var, Context context) {
        this.b = si7Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new mi7(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((pi7) this.b.e.a.get(i)).a;
    }
}
