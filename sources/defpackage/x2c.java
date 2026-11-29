package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class x2c implements i99 {
    public final a3c a;

    public x2c(a3c a3cVar) {
        this.a = a3cVar;
    }

    @Override
    public final void d(int i, View view) {
        a3c a3cVar = this.a;
        ArrayList arrayList = a3cVar.d;
        if (((z2c) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -a3cVar.c);
            bundle.putBoolean("for_select", true);
            u2c u2cVar = new u2c(bundle);
            u2cVar.B0 = a3cVar.e;
            u2cVar.w = new v2c(this);
            a3cVar.presentFragment(u2cVar);
        }
        if (((z2c) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((z2c) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", a3cVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            px8 px8Var = new px8(bundle2, null);
            px8Var.s = new w2c(this, tL_forumTopic);
            a3cVar.presentFragment(px8Var);
        }
        if (((z2c) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(a3cVar.getParentActivity());
            String M0 = nd6.M0(2131747608, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131747609, null);
            alertDialog$Builder.j(nd6.M0(2131751531, null), new v2c(this));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            a3cVar.showDialog(ieVar);
            TextView textView = (TextView) ieVar.c(-1);
            if (textView != null) {
                asb.X(textView, brb.q7, null);
            }
        }
    }
}
