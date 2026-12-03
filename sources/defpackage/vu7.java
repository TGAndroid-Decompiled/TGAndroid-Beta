package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import android.util.SparseArray;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vu7 extends d6 {
    public final Context a;
    public final yu7 b;

    public vu7(yu7 yu7Var, Context context) {
        this.b = yu7Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        bra braVar;
        yu7 yu7Var = this.b;
        stb stbVar = yu7Var.f;
        SparseArray sparseArray = yu7Var.J;
        if (i == -1) {
            braVar = ((e) yu7Var).simpleActionBar;
            if (braVar.M()) {
                yu7Var.d0();
                return;
            } else {
                yu7Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, yu7Var.getParentActivity());
            String G = qf6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = G;
            qdVar.U = pl.U2(qf6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(qf6.M0(2131752562, null), new rt7((byte) 1));
            alertDialog$Builder.j(qf6.M0(2131751555, null), new bq6(this, (byte) 22));
            TextView textView = (TextView) alertDialog$Builder.o().c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, stbVar);
            }
        } else if (i == 2) {
            int size = sparseArray.size();
            Context context = this.a;
            if (size == 1) {
                Intent intent = new Intent(context, LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                i3 = ((e) yu7Var).currentAccount;
                Uri a = ((wu7) sparseArray.valueAt(0)).a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    i2 = ((e) yu7Var).currentAccount;
                    Uri a2 = ((wu7) sparseArray.valueAt(i4)).a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            yu7Var.d0();
            yu7Var.i0();
            yu7Var.e.f();
        }
    }
}
