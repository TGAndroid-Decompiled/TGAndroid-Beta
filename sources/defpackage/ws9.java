package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class ws9 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        xs9 xs9Var = (xs9) view;
        xs9Var.set((TL_iv.RichMessage) kicVar.H);
        xs9Var.setTranslationLoading(kicVar.e);
    }

    @Override
    public final boolean c(kic kicVar, kic kicVar2) {
        if (kicVar.d == kicVar2.d && kicVar.H == kicVar2.H && kicVar.e == kicVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        xs9 xs9Var = new xs9(i, cybVar, context);
        xs9Var.setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(16.0f));
        return xs9Var;
    }

    @Override
    public final boolean e(kic kicVar, kic kicVar2) {
        if (kicVar.d == kicVar2.d) {
            return true;
        }
        return false;
    }
}
