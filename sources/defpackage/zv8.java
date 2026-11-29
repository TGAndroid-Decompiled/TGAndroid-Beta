package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class zv8 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public zv8(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                xia xiaVar = (xia) frameLayout;
                if (xiaVar.e.h() && xiaVar.h.getCurrentPosition() != 0) {
                    xiaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    rz4 rz4Var = new rz4(xiaVar.getContext(), i, xiaVar.c, null, null);
                    rz4Var.b1(pk0.a(i).c(xiaVar.c));
                    rz4Var.show();
                    return;
                }
                uy4.g1(false, pk0.a(i).b());
                return;
            default:
                zla zlaVar = (zla) frameLayout;
                e eVar = zlaVar.y1;
                if (z) {
                    zlaVar.U0(this.c, zlaVar.m1, eVar);
                    return;
                }
                eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                seb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
