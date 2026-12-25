package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class zka extends ida {
    public yka f;
    public final mla h;

    public zka(mla mlaVar, Context context, ab3 ab3Var) {
        super(context, 13.0f, ab3Var);
        this.h = mlaVar;
    }

    @Override
    public final void a(String str) {
        yka ykaVar = this.f;
        if (ykaVar != null) {
            cn.r(ykaVar);
        }
        this.f = new yka(this, str, (byte) 0);
        boolean isEmpty = TextUtils.isEmpty(str);
        yka ykaVar2 = this.f;
        if (!isEmpty) {
            cn.h3(ykaVar2, 300L);
        } else {
            ykaVar2.run();
        }
        if (this.f != null) {
            mla mlaVar = this.h;
            if (!mlaVar.U) {
                mlaVar.U = true;
                mlaVar.x.E();
                mlaVar.y.g1(0, -mlaVar.r.getPaddingTop());
            }
        }
    }
}
