package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class x8a extends n1a {
    public zo9 f;
    public final k9a h;

    public x8a(k9a k9aVar, Context context, x73 x73Var) {
        super(context, 13.0f, x73Var);
        this.h = k9aVar;
    }

    @Override
    public final void a(String str) {
        zo9 zo9Var = this.f;
        if (zo9Var != null) {
            pl.r(zo9Var);
        }
        this.f = new zo9(this, str, (byte) 28);
        boolean isEmpty = TextUtils.isEmpty(str);
        zo9 zo9Var2 = this.f;
        if (!isEmpty) {
            pl.f3(zo9Var2, 300L);
        } else {
            zo9Var2.run();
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
