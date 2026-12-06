package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class ww8 implements q7, c80 {
    public final ProfileActivity a;

    public ww8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final void Q() {
        RectF rectF = ProfileActivity.s7;
        o1a.d(new hp8(this.a, (byte) 5));
    }

    @Override
    public final void dismiss() {
        this.a.T0.U(null, null);
    }

    @Override
    public final void p(int i, int i2) {
        int i3;
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.a;
        long a = profileActivity.a();
        profileActivity.getMessagesController().W4(i, a);
        if (profileActivity.w2 == null && profileActivity.v2 == null) {
            return;
        }
        UndoView undoView = profileActivity.M;
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(a));
        TLRPC.UserFull userFull = profileActivity.w2;
        if (userFull != null) {
            i3 = userFull.ttl_period;
        } else {
            i3 = profileActivity.v2.ttl_period;
        }
        undoView.k(a, i2, X1, Integer.valueOf(i3), null, null);
    }

    @Override
    public final void x() {
        this.a.presentFragment(new z70());
        dismiss();
    }

    @Override
    public final void n() {
    }
}
