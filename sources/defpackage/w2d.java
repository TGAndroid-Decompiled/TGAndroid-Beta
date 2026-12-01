package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class w2d {
    public vh2 a;
    public hd b;
    public TextView c;

    public static void a(Context context, shc shcVar, Runnable runnable) {
        ?? obj = new Object();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = ve6.M0(2131743840, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        LinearLayout i = mm9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        aub.X(textView, ctb.j5, null);
        textView.setTextSize(1, 14.0f);
        i.addView(textView, uxe.t(-1, -2, 0, 24, 0, 24, 0));
        vh2 vh2Var = new vh2(1, null, context);
        obj.a = vh2Var;
        vh2Var.getTextView().getLayoutParams().width = -1;
        obj.a.getTextView().setTextSize(1, 14.0f);
        i.addView(obj.a, uxe.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(gl.T2(ve6.M0(2131752892, null)));
        obj.a.e(gl.O2(ve6.M0(2131752893, null), -1, 0, new lg1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(ve6.M0(2131751728, null), new de((byte) 1, shcVar, zArr));
        alertDialog$Builder.g(ve6.M0(2131752562, null), new kic((byte) 10));
        obj.b = hdVar;
        hdVar.show();
        TextView textView2 = (TextView) obj.b.c(-1);
        obj.c = textView2;
        textView2.setEnabled(false);
        obj.c.setAlpha(0.5f);
        obj.a.setOnClickListener(new v2d(obj, (byte) 0));
        obj.a.setBackground(ctb.f0(ctb.w0(null, ctb.i6, false), 7, -1));
        obj.b.setOnDismissListener(new vf(zArr, runnable));
    }
}
