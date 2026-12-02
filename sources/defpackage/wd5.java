package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.messenger.voip.GroupCallMessage;
public final class wd5 extends yd3 {
    public final yd5 F;

    public wd5(yd5 yd5Var) {
        this.F = yd5Var;
    }

    @Override
    public final float A(View view) {
        return 0.6f;
    }

    @Override
    public final void w(pd9 pd9Var) {
        fa9 fa9Var;
        xd5 xd5Var;
        yd5 yd5Var = this.F;
        vd5 vd5Var = yd5Var.T0;
        int b = pd9Var.b();
        List list = vd5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) vd5Var.c.get(b);
        }
        if (groupCallMessage != null && (fa9Var = groupCallMessage.visibleReaction) != null) {
            View view = pd9Var.a;
            if ((view instanceof qd5) && (xd5Var = yd5Var.Y0) != null) {
                ed5 ed5Var = ((gb5) xd5Var).a;
                ba9 ba9Var = new ba9(ed5Var.getContext(), null, ed5Var.z1, (qd5) view, null, 0.0f, 0.0f, fa9Var, ed5Var.a, 1, false);
                ba9.B = ba9Var;
                y99 y99Var = ba9Var.i;
                y99Var.setTag(2131296593, 1);
                ed5Var.c.addView(y99Var);
                ba9Var.s = true;
                ba9Var.y = System.currentTimeMillis();
            }
        }
    }
}
