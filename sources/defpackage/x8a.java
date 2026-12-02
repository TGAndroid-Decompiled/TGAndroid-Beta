package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class x8a extends n1a {
    public ap9 f;
    public final k9a h;

    public x8a(k9a k9aVar, Context context, w73 w73Var) {
        super(context, 13.0f, w73Var);
        this.h = k9aVar;
    }

    @Override
    public final void a(String str) {
        ap9 ap9Var = this.f;
        if (ap9Var != null) {
            ol.r(ap9Var);
        }
        this.f = new ap9(this, str, (byte) 28);
        boolean isEmpty = TextUtils.isEmpty(str);
        ap9 ap9Var2 = this.f;
        if (!isEmpty) {
            ol.e3(ap9Var2, 300L);
        } else {
            ap9Var2.run();
        }
        if (this.f != null) {
            k9a k9aVar = this.h;
            if (!k9aVar.R) {
                k9aVar.R = true;
                k9aVar.x.E();
                k9aVar.y.g1(0, -k9aVar.r.getPaddingTop());
            }
        }
    }
}
