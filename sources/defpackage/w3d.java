package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class w3d {
    public ji2 a;
    public qd b;
    public TextView c;

    public static void a(Context context, qic qicVar, Runnable runnable) {
        ?? obj = new Object();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = qf6.M0(2131743832, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        LinearLayout i = ep9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        uub.X(textView, wtb.j5, null);
        textView.setTextSize(1, 14.0f);
        i.addView(textView, sye.t(-1, -2, 0, 24, 0, 24, 0));
        ji2 ji2Var = new ji2(1, null, context);
        obj.a = ji2Var;
        ji2Var.getTextView().getLayoutParams().width = -1;
        obj.a.getTextView().setTextSize(1, 14.0f);
        i.addView(obj.a, sye.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(pl.U2(qf6.M0(2131752892, null)));
        obj.a.e(pl.P2(qf6.M0(2131752893, null), -1, 0, new zg1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(qf6.M0(2131751728, null), new me((byte) 1, qicVar, zArr));
        alertDialog$Builder.g(qf6.M0(2131752562, null), new rkc((byte) 9));
        obj.b = qdVar;
        qdVar.show();
        TextView textView2 = (TextView) obj.b.c(-1);
        obj.c = textView2;
        textView2.setEnabled(false);
        obj.c.setAlpha(0.5f);
        obj.a.setOnClickListener(new v3d(obj, (byte) 0));
        obj.a.setBackground(wtb.f0(wtb.w0(null, wtb.i6, false), 7, -1));
        obj.b.setOnDismissListener(new eg(zArr, runnable));
    }
}
