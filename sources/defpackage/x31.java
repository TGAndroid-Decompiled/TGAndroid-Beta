package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class x31 implements uc9 {
    public final y31 a;

    public x31(y31 y31Var) {
        this.a = y31Var;
    }

    @Override
    public final void B(View view, id9 id9Var, boolean z, boolean z2) {
        boolean z3;
        y31 y31Var = this.a;
        e eVar = y31Var.f;
        if (y31Var.e == null) {
            return;
        }
        long e = b6f.h(eVar.getCurrentAccount()).e();
        if ((eVar instanceof yv1) && ((yv1) eVar).a() == e) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i = 0;
        for (int i2 = 0; i2 < y31Var.e.size(); i2++) {
            int keyAt = y31Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            xa7 xa7Var = new xa7(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(id9Var);
            eVar.getSendMessagesHelper().r0(xa7Var, arrayList, id9Var, false, false, y31Var.f, null);
            i = message.id;
        }
        y31Var.j();
        n41.e();
        nm.i3(new w31(this, id9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override
    public final boolean J() {
        return true;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean n0() {
        return false;
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void Z(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
