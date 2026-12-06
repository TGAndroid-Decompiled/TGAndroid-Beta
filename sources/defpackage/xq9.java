package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class xq9 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        yq9 yq9Var = (yq9) view;
        yq9Var.set((TL_iv.RichMessage) yfcVar.H);
        yq9Var.setTranslationLoading(yfcVar.e);
    }

    @Override
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.d == yfcVar2.d && yfcVar.H == yfcVar2.H && yfcVar.e == yfcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        yq9 yq9Var = new yq9(i, nvbVar, context);
        yq9Var.setPadding(ul.M(20.0f), 0, ul.M(20.0f), ul.M(16.0f));
        return yq9Var;
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.d == yfcVar2.d) {
            return true;
        }
        return false;
    }
}
