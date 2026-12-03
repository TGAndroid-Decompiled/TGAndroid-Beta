package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;
public final class xx1 implements View.OnClickListener {
    public final cw1 a;
    public final Activity b;
    public final ChatActivityEnterView c;

    public xx1(ChatActivityEnterView chatActivityEnterView, cw1 cw1Var, Activity activity) {
        this.c = chatActivityEnterView;
        this.a = cw1Var;
        this.b = activity;
    }

    @Override
    public final void onClick(View view) {
        String str;
        int i;
        int i2;
        ChatActivityEnterView chatActivityEnterView = this.c;
        ImageView imageView = chatActivityEnterView.x2;
        cw1 cw1Var = this.a;
        if (cw1Var == null) {
            return;
        }
        chatActivityEnterView.V2 = !chatActivityEnterView.V2;
        c63 c63Var = chatActivityEnterView.f0;
        if (c63Var == null) {
            c63Var = new c63(this.b, 2131231516, wtb.Nl);
            chatActivityEnterView.f0 = c63Var;
        }
        c63Var.a(chatActivityEnterView.V2, true);
        imageView.setImageDrawable(chatActivityEnterView.f0);
        SharedPreferences.Editor edit = ah7.s1(chatActivityEnterView.R).Z3.edit();
        edit.putBoolean("silent_" + chatActivityEnterView.F3, chatActivityEnterView.V2).commit();
        fu7.n(chatActivityEnterView.R).c0(chatActivityEnterView.F3, cw1Var.c(), true);
        cw1Var.i6();
        UndoView undoView = cw1Var.N3;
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
        imageView.setContentDescription(qf6.M0(i, str));
        chatActivityEnterView.x2(true);
    }
}
