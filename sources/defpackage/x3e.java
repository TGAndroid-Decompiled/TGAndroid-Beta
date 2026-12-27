package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class x3e implements co9 {
    public final a4e a;

    public x3e(a4e a4eVar) {
        this.a = a4eVar;
    }

    @Override
    public final void e(int i, View view) {
        a4e a4eVar = this.a;
        ArrayList arrayList = a4eVar.d;
        if (((z3e) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -a4eVar.c);
            bundle.putBoolean("for_select", true);
            u3e u3eVar = new u3e(bundle);
            u3eVar.E0 = a4eVar.e;
            u3eVar.w = new v3e(this);
            a4eVar.presentFragment(u3eVar);
        }
        if (((z3e) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((z3e) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", a4eVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            nc9 nc9Var = new nc9(bundle2, null);
            nc9Var.s = new w3e(this, tL_forumTopic);
            a4eVar.presentFragment(nc9Var);
        }
        if (((z3e) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(a4eVar.getParentActivity());
            String M0 = qo6.M0(2131747478, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131747479, null);
            alertDialog$Builder.j(qo6.M0(2131751521, null), new v3e(this));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            a4eVar.showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                qsd.X(textView, ord.k7, null);
            }
        }
    }
}
