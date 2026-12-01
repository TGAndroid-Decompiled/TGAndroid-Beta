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
public final class x94 {
    public static volatile x94[] g = new x94[4];
    public static final Object[] h = new Object[4];
    public static hd i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final px3 e = new px3(this, (byte) 13);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public x94(int i2) {
        this.a = i2;
    }

    public static x94 b(int i2) {
        x94 x94Var;
        x94 x94Var2 = g[i2];
        if (x94Var2 == null) {
            synchronized (h[i2]) {
                x94Var = g[i2];
                if (x94Var == null) {
                    x94[] x94VarArr = g;
                    x94 x94Var3 = new x94(i2);
                    x94VarArr[i2] = x94Var3;
                    x94Var = x94Var3;
                }
            }
            return x94Var;
        }
        return x94Var2;
    }

    public final void a(a87 a87Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLRPC.TL_editFactCheck tL_editFactCheck;
        if (TextUtils.isEmpty(tL_textWithEntities.text)) {
            if (z) {
                return;
            }
            TLRPC.TL_deleteFactCheck tL_deleteFactCheck = new TLRPC.TL_deleteFactCheck();
            tL_deleteFactCheck.peer = fg7.s1(this.a).j1(a87.B0(a87Var.k));
            tL_deleteFactCheck.msg_id = a87Var.e1();
            tL_editFactCheck = tL_deleteFactCheck;
        } else {
            TLRPC.TL_editFactCheck tL_editFactCheck2 = new TLRPC.TL_editFactCheck();
            tL_editFactCheck2.peer = fg7.s1(this.a).j1(a87.B0(a87Var.k));
            tL_editFactCheck2.msg_id = a87Var.e1();
            tL_editFactCheck2.text = tL_textWithEntities;
            tL_editFactCheck = tL_editFactCheck2;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        hd hdVar = new hd(3, null, context);
        hdVar.q(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_editFactCheck, new gj1(this, tL_textWithEntities, z, hdVar, (byte) 6));
    }

    public final void c(Activity activity, ysb ysbVar, a87 a87Var) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e Q = LaunchActivity.Q();
        Activity X = gl.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof vra) && ((vra) Q.getFragmentView()).Q() > gl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        hd[] hdVarArr = new hd[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        TextView[] textViewArr = new TextView[1];
        if (a87Var != null && (message = a87Var.k) != null && message.factcheck != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        String M0 = ve6.M0(2131750809, null);
        hd hdVar = alertDialog$Builder2.a;
        hdVar.S = M0;
        int i2 = this.a;
        int f = fg7.s1(i2).l4.f3.f();
        final t94 t94Var = new t94(activity, ysbVar, f, ysbVar);
        t94Var.s0 = true;
        boolean z3 = z2;
        t94Var.setOnEditorActionListener(new u94(this, t94Var, f, a87Var, z3, hdVarArr, view));
        ov6.d0(i2).O(gl.G0(), true);
        t94Var.setTextSize(1, 18.0f);
        aub.X(t94Var, ctb.j5, ysbVar);
        aub.l(t94Var, 34, ctb.Oi, ysbVar);
        t94Var.setHintText(ve6.M0(2131750806, null));
        t94Var.setFocusable(true);
        t94Var.setInputType(147457);
        aub.F(t94Var, ctb.k6, ctb.l6, ctb.p7, ysbVar);
        t94Var.setImeOptions(6);
        t94Var.setBackgroundDrawable(null);
        t94Var.setPadding(0, gl.M(6.0f), 0, gl.M(6.0f));
        TLRPC.TL_factCheck R0 = a87Var.R0();
        if (R0 != null && (tL_textWithEntities = R0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            a87.b(valueOf, R0.text.entities, false, true, false, false, 0);
            t94Var.setText(valueOf);
        }
        t94Var.addTextChangedListener(new v94(f, t94Var, textViewArr, R0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(t94Var, uxe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.b();
        alertDialog$Builder2.n(linearLayout);
        hdVar.a = gl.M(292.0f);
        alertDialog$Builder2.j(ve6.M0(2131751311, null), new iv1(this, t94Var, f, a87Var, z3));
        alertDialog$Builder2.g(ve6.M0(2131752562, "Cancel"), new et3((byte) 20));
        if (z) {
            i = hdVar;
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new u41(view, (byte) 1));
            i.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    t94 t94Var2 = t94Var;
                    switch (b) {
                        case 0:
                            t94Var2.requestFocus();
                            gl.F3(t94Var2);
                            return;
                        default:
                            t94Var2.requestFocus();
                            gl.F3(t94Var2);
                            return;
                    }
                }
            });
            i.q(250L);
        } else {
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new o1(t94Var, (byte) 21));
            hdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    t94 t94Var2 = t94Var;
                    switch (b) {
                        case 0:
                            t94Var2.requestFocus();
                            gl.F3(t94Var2);
                            return;
                        default:
                            t94Var2.requestFocus();
                            gl.F3(t94Var2);
                            return;
                    }
                }
            });
            hdVarArr[0].show();
        }
        hd hdVar2 = hdVarArr[0];
        hdVar2.k0 = false;
        View c = hdVar2.c(-1);
        if (c instanceof TextView) {
            textViewArr[0] = (TextView) c;
        }
        t94Var.setSelection(t94Var.getText().length());
    }
}
