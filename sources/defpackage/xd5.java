package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.messenger.voip.GroupCallMessage;
public final class xd5 extends zd3 {
    public final zd5 F;

    public xd5(zd5 zd5Var) {
        this.F = zd5Var;
    }

    @Override
    public final float A(View view) {
        return 0.6f;
    }

    @Override
    public final void w(pd9 pd9Var) {
        ga9 ga9Var;
        yd5 yd5Var;
        zd5 zd5Var = this.F;
        wd5 wd5Var = zd5Var.T0;
        int b = pd9Var.b();
        List list = wd5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) wd5Var.c.get(b);
        }
        if (groupCallMessage != null && (ga9Var = groupCallMessage.visibleReaction) != null) {
            View view = pd9Var.a;
            if ((view instanceof rd5) && (yd5Var = zd5Var.Y0) != null) {
                fd5 fd5Var = ((hb5) yd5Var).a;
                ca9 ca9Var = new ca9(fd5Var.getContext(), null, fd5Var.z1, (rd5) view, null, 0.0f, 0.0f, ga9Var, fd5Var.a, 1, false);
                ca9.B = ca9Var;
                z99 z99Var = ca9Var.i;
                z99Var.setTag(2131296593, 1);
                fd5Var.c.addView(z99Var);
                ca9Var.s = true;
                ca9Var.y = System.currentTimeMillis();
            }
        }
    }
}
