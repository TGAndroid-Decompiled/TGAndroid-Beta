package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class zx8 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public zx8(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                yka ykaVar = (yka) frameLayout;
                if (ykaVar.e.h() && ykaVar.h.getCurrentPosition() != 0) {
                    ykaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    m05 m05Var = new m05(ykaVar.getContext(), i, ykaVar.c, null, null);
                    m05Var.V0(ak0.a(i).c(ykaVar.c));
                    m05Var.show();
                    return;
                }
                pz4.a1(false, ak0.a(i).b());
                return;
            default:
                coa coaVar = (coa) frameLayout;
                e eVar = coaVar.y1;
                if (z) {
                    coaVar.U0(this.c, coaVar.m1, eVar);
                    return;
                }
                eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                rgb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
