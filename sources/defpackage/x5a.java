package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class x5a extends my9 {
    public ep9 f;
    public final k6a h;

    public x5a(k6a k6aVar, Context context, g63 g63Var) {
        super(context, 13.0f, g63Var);
        this.h = k6aVar;
    }

    @Override
    public final void a(String str) {
        ep9 ep9Var = this.f;
        if (ep9Var != null) {
            gl.r(ep9Var);
        }
        this.f = new ep9(this, str, (byte) 26);
        boolean isEmpty = TextUtils.isEmpty(str);
        ep9 ep9Var2 = this.f;
        if (!isEmpty) {
            gl.e3(ep9Var2, 300L);
        } else {
            ep9Var2.run();
        }
        if (this.f != null) {
            k6a k6aVar = this.h;
            if (!k6aVar.R) {
                k6aVar.R = true;
                k6aVar.x.E();
                k6aVar.y.g1(0, -k6aVar.r.getPaddingTop());
            }
        }
    }
}
