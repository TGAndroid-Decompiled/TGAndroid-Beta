package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class vy8 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public vy8(FrameLayout frameLayout, boolean z, int i, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.b = z;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = this.b;
        FrameLayout frameLayout = this.d;
        switch (b) {
            case 0:
                sla slaVar = (sla) frameLayout;
                if (slaVar.e.h() && slaVar.h.getCurrentPosition() != 0) {
                    slaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    i15 i15Var = new i15(slaVar.getContext(), i, slaVar.c, null, null);
                    i15Var.V0(ok0.a(i).c(slaVar.c));
                    i15Var.show();
                    return;
                }
                l05.a1(false, ok0.a(i).b());
                return;
            default:
                uoa uoaVar = (uoa) frameLayout;
                e eVar = uoaVar.y1;
                if (z) {
                    uoaVar.Y0(this.c, uoaVar.m1, eVar);
                    return;
                }
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                ohb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
