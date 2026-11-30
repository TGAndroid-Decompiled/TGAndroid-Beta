package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class zw8 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final int c;
    public final FrameLayout d;

    public zw8(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                wja wjaVar = (wja) frameLayout;
                if (wjaVar.e.h() && wjaVar.h.getCurrentPosition() != 0) {
                    wjaVar.a();
                    return;
                }
                int i = this.c;
                if (z) {
                    qz4 qz4Var = new qz4(wjaVar.getContext(), i, wjaVar.c, null, null);
                    qz4Var.b1(pj0.a(i).c(wjaVar.c));
                    qz4Var.show();
                    return;
                }
                ty4.g1(false, pj0.a(i).b());
                return;
            default:
                yma ymaVar = (yma) frameLayout;
                e eVar = ymaVar.y1;
                if (z) {
                    ymaVar.U0(this.c, ymaVar.m1, eVar);
                    return;
                }
                eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                qfb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                return;
        }
    }
}
