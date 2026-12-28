package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class xue implements ye9 {
    public final ave a;

    public xue(ave aveVar) {
        this.a = aveVar;
    }

    @Override
    public final void f(int i, View view) {
        ave aveVar = this.a;
        ArrayList arrayList = aveVar.d;
        if (((zue) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -aveVar.c);
            bundle.putBoolean("for_select", true);
            uue uueVar = new uue(bundle);
            uueVar.E0 = aveVar.e;
            uueVar.w = new vue(this);
            aveVar.presentFragment(uueVar);
        }
        if (((zue) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((zue) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", aveVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            r39 r39Var = new r39(bundle2, null);
            r39Var.s = new wue(this, tL_forumTopic);
            aveVar.presentFragment(r39Var);
        }
        if (((zue) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(aveVar.getParentActivity());
            String M0 = ki6.M0(2131747478, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131747479, null);
            alertDialog$Builder.j(ki6.M0(2131751521, null), new vue(this));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            aveVar.showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                cke.X(textView, aje.k7, null);
            }
        }
    }
}
