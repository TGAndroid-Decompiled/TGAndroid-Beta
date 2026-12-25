package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewPropertyAnimator;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wmc implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public wmc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.Chat chat;
        int i;
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((onc) obj).dismiss();
                return;
            case 1:
                wx1 wx1Var = ((vu1) obj).H;
                if (!wx1Var.getUserConfig().p() && ((chat = wx1Var.e) == null || !chat.autotranslation)) {
                    i = ((e) wx1Var).currentAccount;
                    SharedPreferences.Editor edit = cq7.w1(i).c4.edit();
                    edit.putInt("dialog_show_translate_count" + wx1Var.a(), 14).commit();
                    wx1Var.showDialog(new a19((e) wx1Var, 13, false));
                } else {
                    yoc yocVar = wx1Var.getMessagesController().o4;
                    long a = wx1Var.a();
                    yocVar.L(a, !yocVar.B(a));
                }
                wx1Var.Od(true);
                return;
            case 2:
                ((vtc) obj).dismiss();
                return;
            case 3:
                k31.w((Activity) obj, "https://fragment.com/", false);
                return;
            case 4:
                ((vbd) obj).dismiss();
                return;
            case 5:
                ded dedVar = (ded) obj;
                if (!dedVar.y && dedVar.r && !dedVar.h.b()) {
                    dedVar.h.setProgress(0.0f);
                    dedVar.h.d();
                    return;
                }
                return;
            case 6:
                ufd ufdVar = (ufd) obj;
                ufdVar.b(!ufdVar.H);
                return;
            case 7:
                fgd fgdVar = ((jgd) obj).c;
                fgdVar.requestFocus();
                cn.I3(fgdVar);
                return;
            case 8:
                ((gbd) obj).run();
                return;
            default:
                vjd vjdVar = (vjd) obj;
                hl2 hl2Var = vjdVar.a;
                hl2Var.c(!hl2Var.b(), true);
                vjdVar.c.setEnabled(vjdVar.a.b());
                ViewPropertyAnimator animate = vjdVar.c.animate();
                if (vjdVar.a.b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
        }
    }
}
