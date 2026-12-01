package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class z4c implements hb9 {
    public final c5c a;

    public z4c(c5c c5cVar) {
        this.a = c5cVar;
    }

    @Override
    public final void c(int i, View view) {
        c5c c5cVar = this.a;
        ArrayList arrayList = c5cVar.d;
        if (((b5c) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -c5cVar.c);
            bundle.putBoolean("for_select", true);
            w4c w4cVar = new w4c(bundle);
            w4cVar.B0 = c5cVar.e;
            w4cVar.w = new x4c(this);
            c5cVar.presentFragment(w4cVar);
        }
        if (((b5c) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((b5c) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", c5cVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            rz8 rz8Var = new rz8(bundle2, null);
            rz8Var.s = new y4c(this, tL_forumTopic);
            c5cVar.presentFragment(rz8Var);
        }
        if (((b5c) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(c5cVar.getParentActivity());
            String M0 = ve6.M0(2131747632, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ve6.M0(2131747633, null);
            alertDialog$Builder.j(ve6.M0(2131751555, null), new x4c(this));
            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
            c5cVar.showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                aub.X(textView, ctb.q7, null);
            }
        }
    }
}
