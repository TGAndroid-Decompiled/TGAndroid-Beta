package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;
public final class vx1 implements View.OnClickListener {
    public final zv1 a;
    public final Activity b;
    public final ChatActivityEnterView c;

    public vx1(ChatActivityEnterView chatActivityEnterView, zv1 zv1Var, Activity activity) {
        this.c = chatActivityEnterView;
        this.a = zv1Var;
        this.b = activity;
    }

    @Override
    public final void onClick(View view) {
        String str;
        int i;
        int i2;
        ChatActivityEnterView chatActivityEnterView = this.c;
        ImageView imageView = chatActivityEnterView.x2;
        zv1 zv1Var = this.a;
        if (zv1Var == null) {
            return;
        }
        chatActivityEnterView.V2 = !chatActivityEnterView.V2;
        s63 s63Var = chatActivityEnterView.f0;
        if (s63Var == null) {
            s63Var = new s63(this.b, 2131231518);
            chatActivityEnterView.f0 = s63Var;
        }
        s63Var.a(chatActivityEnterView.V2, true);
        imageView.setImageDrawable(chatActivityEnterView.f0);
        SharedPreferences.Editor edit = pk7.u1(chatActivityEnterView.R).Z3.edit();
        edit.putBoolean("silent_" + chatActivityEnterView.F3, chatActivityEnterView.V2).commit();
        vy7.n(chatActivityEnterView.R).c0(chatActivityEnterView.F3, zv1Var.c(), true);
        zv1Var.h6();
        UndoView undoView = zv1Var.O3;
        if (undoView != null) {
            if (!chatActivityEnterView.V2) {
                i2 = 54;
            } else {
                i2 = 55;
            }
            undoView.j(i2, 0L, null);
        }
        if (chatActivityEnterView.V2) {
            str = "AccDescrChanSilentOn";
            i = 2131754902;
        } else {
            str = "AccDescrChanSilentOff";
            i = 2131754903;
        }
        imageView.setContentDescription(wi6.M0(i, str));
        chatActivityEnterView.x2(true);
    }
}
