package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;
public final class wx1 implements View.OnClickListener {
    public final bw1 a;
    public final Activity b;
    public final ChatActivityEnterView c;

    public wx1(ChatActivityEnterView chatActivityEnterView, bw1 bw1Var, Activity activity) {
        this.c = chatActivityEnterView;
        this.a = bw1Var;
        this.b = activity;
    }

    @Override
    public final void onClick(View view) {
        String str;
        int i;
        int i2;
        ChatActivityEnterView chatActivityEnterView = this.c;
        ImageView imageView = chatActivityEnterView.x2;
        bw1 bw1Var = this.a;
        if (bw1Var == null) {
            return;
        }
        chatActivityEnterView.V2 = !chatActivityEnterView.V2;
        b63 b63Var = chatActivityEnterView.f0;
        if (b63Var == null) {
            b63Var = new b63(this.b, 2131231516, xtb.Nl);
            chatActivityEnterView.f0 = b63Var;
        }
        b63Var.a(chatActivityEnterView.V2, true);
        imageView.setImageDrawable(chatActivityEnterView.f0);
        SharedPreferences.Editor edit = zg7.s1(chatActivityEnterView.R).X3.edit();
        edit.putBoolean("silent_" + chatActivityEnterView.F3, chatActivityEnterView.V2).commit();
        fu7.n(chatActivityEnterView.R).c0(chatActivityEnterView.F3, bw1Var.c(), true);
        bw1Var.i6();
        UndoView undoView = bw1Var.N3;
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
        imageView.setContentDescription(pf6.M0(i, str));
        chatActivityEnterView.y2(true);
    }
}
