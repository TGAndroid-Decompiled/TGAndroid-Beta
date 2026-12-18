package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;
public final class yy1 implements View.OnClickListener {
    public final zw1 a;
    public final Activity b;
    public final ChatActivityEnterView c;

    public yy1(ChatActivityEnterView chatActivityEnterView, zw1 zw1Var, Activity activity) {
        this.c = chatActivityEnterView;
        this.a = zw1Var;
        this.b = activity;
    }

    @Override
    public final void onClick(View view) {
        String str;
        int i;
        int i2;
        ChatActivityEnterView chatActivityEnterView = this.c;
        ImageView imageView = chatActivityEnterView.A2;
        zw1 zw1Var = this.a;
        if (zw1Var == null) {
            return;
        }
        chatActivityEnterView.Y2 = !chatActivityEnterView.Y2;
        a83 a83Var = chatActivityEnterView.i0;
        if (a83Var == null) {
            a83Var = new a83(this.b, 2131231518, j6c.Fl);
            chatActivityEnterView.i0 = a83Var;
        }
        a83Var.a(chatActivityEnterView.Y2, true);
        imageView.setImageDrawable(chatActivityEnterView.i0);
        SharedPreferences.Editor edit = ep7.s1(chatActivityEnterView.U).c4.edit();
        edit.putBoolean("silent_" + chatActivityEnterView.I3, chatActivityEnterView.Y2).commit();
        t38.n(chatActivityEnterView.U).c0(chatActivityEnterView.I3, zw1Var.c(), true);
        zw1Var.o6();
        UndoView undoView = zw1Var.Q3;
        if (undoView != null) {
            if (!chatActivityEnterView.Y2) {
                i2 = 54;
            } else {
                i2 = 55;
            }
            undoView.j(i2, 0L, null);
        }
        if (chatActivityEnterView.Y2) {
            str = "AccDescrChanSilentOn";
            i = 2131754902;
        } else {
            str = "AccDescrChanSilentOff";
            i = 2131754903;
        }
        imageView.setContentDescription(on6.M0(i, str));
        chatActivityEnterView.z2(true);
    }
}
