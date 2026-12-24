package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class zla extends iea {
    public aha f;
    public final mma h;

    public zla(mma mmaVar, Context context, cb3 cb3Var) {
        super(context, 13.0f, cb3Var);
        this.h = mmaVar;
    }

    @Override
    public final void a(String str) {
        aha ahaVar = this.f;
        if (ahaVar != null) {
            cn.r(ahaVar);
        }
        this.f = new aha(this, str, (byte) 4);
        boolean isEmpty = TextUtils.isEmpty(str);
        aha ahaVar2 = this.f;
        if (!isEmpty) {
            cn.h3(ahaVar2, 300L);
        } else {
            ahaVar2.run();
        }
        if (this.f != null) {
            mma mmaVar = this.h;
            if (!mmaVar.U) {
                mmaVar.U = true;
                mmaVar.x.E();
                mmaVar.y.g1(0, -mmaVar.r.getPaddingTop());
            }
        }
    }
}
