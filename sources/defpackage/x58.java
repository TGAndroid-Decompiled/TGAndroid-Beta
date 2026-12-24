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
public final class x58 extends d6 {
    public final Context a;
    public final a68 b;

    public x58(a68 a68Var, Context context) {
        this.b = a68Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        v4b v4bVar;
        a68 a68Var = this.b;
        h8c h8cVar = a68Var.f;
        SparseArray sparseArray = a68Var.M;
        if (i == -1) {
            v4bVar = ((e) a68Var).simpleActionBar;
            if (v4bVar.M()) {
                a68Var.k0();
                return;
            } else {
                a68Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, a68Var.getParentActivity());
            String G = xo6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            ef efVar = alertDialog$Builder.a;
            efVar.V = G;
            efVar.X = cn.W2(xo6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(xo6.M0(2131752532, null), new ft7((byte) 12));
            alertDialog$Builder.j(xo6.M0(2131751521, null), new xs6(this, (byte) 26));
            TextView textView = (TextView) alertDialog$Builder.o().d(-1);
            if (textView != null) {
                n9c.X(textView, l8c.k7, h8cVar);
            }
        } else if (i == 2) {
            int size = sparseArray.size();
            Context context = this.a;
            if (size == 1) {
                Intent intent = new Intent(context, LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                i3 = ((e) a68Var).currentAccount;
                Uri a = ((y58) sparseArray.valueAt(0)).a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    i2 = ((e) a68Var).currentAccount;
                    Uri a2 = ((y58) sparseArray.valueAt(i4)).a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            a68Var.k0();
            a68Var.p0();
            a68Var.e.f();
        }
    }
}
