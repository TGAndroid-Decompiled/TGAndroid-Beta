package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xa4 {
    public static volatile xa4[] g = new xa4[4];
    public static final Object[] h = new Object[4];
    public static ce i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final fy3 e = new fy3(this, (byte) 14);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public xa4(int i2) {
        this.a = i2;
    }

    public static xa4 b(int i2) {
        xa4 xa4Var;
        xa4 xa4Var2 = g[i2];
        if (xa4Var2 == null) {
            synchronized (h[i2]) {
                xa4Var = g[i2];
                if (xa4Var == null) {
                    xa4[] xa4VarArr = g;
                    xa4 xa4Var3 = new xa4(i2);
                    xa4VarArr[i2] = xa4Var3;
                    xa4Var = xa4Var3;
                }
            }
            return xa4Var;
        }
        return xa4Var2;
    }

    public final void a(ca7 ca7Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLRPC.TL_editFactCheck tL_editFactCheck;
        if (TextUtils.isEmpty(tL_textWithEntities.text)) {
            if (z) {
                return;
            }
            TLRPC.TL_deleteFactCheck tL_deleteFactCheck = new TLRPC.TL_deleteFactCheck();
            tL_deleteFactCheck.peer = li7.s1(this.a).j1(ca7.B0(ca7Var.k));
            tL_deleteFactCheck.msg_id = ca7Var.f1();
            tL_editFactCheck = tL_deleteFactCheck;
        } else {
            TLRPC.TL_editFactCheck tL_editFactCheck2 = new TLRPC.TL_editFactCheck();
            tL_editFactCheck2.peer = li7.s1(this.a).j1(ca7.B0(ca7Var.k));
            tL_editFactCheck2.msg_id = ca7Var.f1();
            tL_editFactCheck2.text = tL_textWithEntities;
            tL_editFactCheck = tL_editFactCheck2;
        }
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = a.b;
        }
        ce ceVar = new ce(3, null, context);
        ceVar.r(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_editFactCheck, new bk1(this, tL_textWithEntities, z, ceVar, (byte) 6));
    }

    public final void c(Activity activity, ewb ewbVar, ca7 ca7Var) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e Q = LaunchActivity.Q();
        Activity X = am.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof bva) && ((bva) Q.getFragmentView()).J() > am.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        ce[] ceVarArr = new ce[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        TextView[] textViewArr = new TextView[1];
        if (ca7Var != null && (message = ca7Var.k) != null && message.factcheck != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        String M0 = jh6.M0(2131750811, null);
        ce ceVar = alertDialog$Builder2.a;
        ceVar.S = M0;
        int i2 = this.a;
        int f = li7.s1(i2).n4.g3.f();
        final ta4 ta4Var = new ta4(activity, ewbVar, f, ewbVar);
        ta4Var.s0 = true;
        boolean z3 = z2;
        ta4Var.setOnEditorActionListener(new ua4(this, ta4Var, f, ca7Var, z3, ceVarArr, view));
        rx6.d0(i2).O(am.G0(), true);
        ta4Var.setTextSize(1, 18.0f);
        hxb.X(ta4Var, jwb.j5, ewbVar);
        hxb.l(ta4Var, 34, jwb.Mi, ewbVar);
        ta4Var.setHintText(jh6.M0(2131750808, null));
        ta4Var.setFocusable(true);
        ta4Var.setInputType(147457);
        hxb.F(ta4Var, jwb.k6, jwb.l6, jwb.p7, ewbVar);
        ta4Var.setImeOptions(6);
        ta4Var.setBackgroundDrawable(null);
        ta4Var.setPadding(0, am.M(6.0f), 0, am.M(6.0f));
        TLRPC.TL_factCheck S0 = ca7Var.S0();
        if (S0 != null && (tL_textWithEntities = S0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            ca7.b(valueOf, S0.text.entities, false, true, false, false, 0);
            ta4Var.setText(valueOf);
        }
        ta4Var.addTextChangedListener(new va4(f, ta4Var, textViewArr, S0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(ta4Var, b1f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.b();
        alertDialog$Builder2.n(linearLayout);
        ceVar.a = am.M(292.0f);
        alertDialog$Builder2.j(jh6.M0(2131751313, null), new bw1(this, ta4Var, f, ca7Var, z3));
        alertDialog$Builder2.g(jh6.M0(2131752564, "Cancel"), new fu3((byte) 20));
        if (z) {
            i = ceVar;
            ceVarArr[0] = ceVar;
            ceVar.setOnDismissListener(new r51(view, (byte) 1));
            i.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    ta4 ta4Var2 = ta4Var;
                    switch (b) {
                        case 0:
                            ta4Var2.requestFocus();
                            am.H3(ta4Var2);
                            return;
                        default:
                            ta4Var2.requestFocus();
                            am.H3(ta4Var2);
                            return;
                    }
                }
            });
            i.r(250L);
        } else {
            ceVarArr[0] = ceVar;
            ceVar.setOnDismissListener(new o1(ta4Var, (byte) 21));
            ceVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    ta4 ta4Var2 = ta4Var;
                    switch (b) {
                        case 0:
                            ta4Var2.requestFocus();
                            am.H3(ta4Var2);
                            return;
                        default:
                            ta4Var2.requestFocus();
                            am.H3(ta4Var2);
                            return;
                    }
                }
            });
            ceVarArr[0].show();
        }
        ce ceVar2 = ceVarArr[0];
        ceVar2.k0 = false;
        View d = ceVar2.d(-1);
        if (d instanceof TextView) {
            textViewArr[0] = (TextView) d;
        }
        ta4Var.setSelection(ta4Var.getText().length());
    }
}
