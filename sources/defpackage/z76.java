package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class z76 implements cnc {
    public final byte a;
    public final LaunchActivity b;

    public z76(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override
    public final void a(Object obj) {
        e lastFragment;
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                TLRPC.User user = (TLRPC.User) obj;
                String str = LaunchActivity.D1;
                oj7.s1(launchActivity.P).H3(null, user, null, 0, null, false, false);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.D1;
                if (launchActivity.p0 != null && booleanValue && bf6.c() < 100 && (lastFragment = launchActivity.p0.getLastFragment()) != null && !(lastFragment instanceof jf6)) {
                    int b2 = bf6.b();
                    m41 b0 = m41.b0(lastFragment);
                    mi0 mi0Var = new mi0(b2 / 100.0f, lastFragment.getThemedColor(gyb.S5));
                    String M0 = ki6.M0(2131748433, null);
                    String a0 = ki6.a0("LowPowerEnabledSubtitle", null, 2131748434, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = ki6.M0(2131751394, null);
                    n66 n66Var = new n66(launchActivity, (byte) 11);
                    b0.getClass();
                    Context X = b0.X();
                    cyb cybVar = b0.c;
                    b41 b41Var = new b41(X, cybVar);
                    b41Var.a.setImageDrawable(mi0Var);
                    b41Var.b.setText(M0);
                    b41Var.c.setText(a0);
                    c41 c41Var = new c41(cybVar, b0.X(), true);
                    c41Var.e(M02);
                    c41Var.b = n66Var;
                    b41Var.setButton(c41Var);
                    e41 b3 = b0.b(b41Var, 2750);
                    b3.j = 5000;
                    b3.j();
                    return;
                }
                return;
        }
    }
}
