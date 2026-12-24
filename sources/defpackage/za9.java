package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class za9 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public za9(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                dza dzaVar = (dza) frameLayout;
                if (dzaVar.e.h() && dzaVar.h.getCurrentPosition() != 0) {
                    dzaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    c95 c95Var = new c95(dzaVar.getContext(), i, dzaVar.c, null, null);
                    c95Var.W0(km0.a(i).c(dzaVar.c));
                    c95Var.show();
                    return;
                }
                g85.c1(false, km0.a(i).b());
                return;
            default:
                a2b a2bVar = (a2b) frameLayout;
                e eVar = a2bVar.k1;
                if (z) {
                    a2bVar.a1(this.c, a2bVar.c1, eVar);
                    return;
                }
                eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                svb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
