package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class w4c implements eb9 {
    public final z4c a;

    public w4c(z4c z4cVar) {
        this.a = z4cVar;
    }

    @Override
    public final void c(int i, View view) {
        z4c z4cVar = this.a;
        ArrayList arrayList = z4cVar.d;
        if (((y4c) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -z4cVar.c);
            bundle.putBoolean("for_select", true);
            t4c t4cVar = new t4c(bundle);
            t4cVar.B0 = z4cVar.e;
            t4cVar.w = new u4c(this);
            z4cVar.presentFragment(t4cVar);
        }
        if (((y4c) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((y4c) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", z4cVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            oz8 oz8Var = new oz8(bundle2, null);
            oz8Var.s = new v4c(this, tL_forumTopic);
            z4cVar.presentFragment(oz8Var);
        }
        if (((y4c) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z4cVar.getParentActivity());
            String M0 = ue6.M0(2131747632, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131747633, null);
            alertDialog$Builder.j(ue6.M0(2131751555, null), new u4c(this));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            z4cVar.showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                xtb.X(textView, zsb.q7, null);
            }
        }
    }
}
