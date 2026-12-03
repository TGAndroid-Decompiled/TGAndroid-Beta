package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class w8a extends m1a {
    public zo9 f;
    public final j9a h;

    public w8a(j9a j9aVar, Context context, w73 w73Var) {
        super(context, 13.0f, w73Var);
        this.h = j9aVar;
    }

    @Override
    public final void a(String str) {
        zo9 zo9Var = this.f;
        if (zo9Var != null) {
            ol.r(zo9Var);
        }
        this.f = new zo9(this, str, (byte) 28);
        boolean isEmpty = TextUtils.isEmpty(str);
        zo9 zo9Var2 = this.f;
        if (!isEmpty) {
            ol.e3(zo9Var2, 300L);
        } else {
            zo9Var2.run();
        }
        if (this.f != null) {
            j9a j9aVar = this.h;
            if (!j9aVar.R) {
                j9aVar.R = true;
                j9aVar.x.E();
                j9aVar.y.g1(0, -j9aVar.r.getPaddingTop());
            }
        }
    }
}
