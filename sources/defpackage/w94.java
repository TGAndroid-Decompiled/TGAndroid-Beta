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
public final class w94 {
    public static volatile w94[] g = new w94[4];
    public static final Object[] h = new Object[4];
    public static hd i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final zw3 e = new zw3(this, (byte) 15);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public w94(int i2) {
        this.a = i2;
    }

    public static w94 b(int i2) {
        w94 w94Var;
        w94 w94Var2 = g[i2];
        if (w94Var2 == null) {
            synchronized (h[i2]) {
                w94Var = g[i2];
                if (w94Var == null) {
                    w94[] w94VarArr = g;
                    w94 w94Var3 = new w94(i2);
                    w94VarArr[i2] = w94Var3;
                    w94Var = w94Var3;
                }
            }
            return w94Var;
        }
        return w94Var2;
    }

    public final void a(z77 z77Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLRPC.TL_editFactCheck tL_editFactCheck;
        if (TextUtils.isEmpty(tL_textWithEntities.text)) {
            if (z) {
                return;
            }
            TLRPC.TL_deleteFactCheck tL_deleteFactCheck = new TLRPC.TL_deleteFactCheck();
            tL_deleteFactCheck.peer = fg7.s1(this.a).j1(z77.B0(z77Var.k));
            tL_deleteFactCheck.msg_id = z77Var.e1();
            tL_editFactCheck = tL_deleteFactCheck;
        } else {
            TLRPC.TL_editFactCheck tL_editFactCheck2 = new TLRPC.TL_editFactCheck();
            tL_editFactCheck2.peer = fg7.s1(this.a).j1(z77.B0(z77Var.k));
            tL_editFactCheck2.msg_id = z77Var.e1();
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

    public final void c(Activity activity, atb atbVar, z77 z77Var) {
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
        if (Q != null && (Q.getFragmentView() instanceof wra) && ((wra) Q.getFragmentView()).Q() > gl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        hd[] hdVarArr = new hd[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, atbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, atbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        TextView[] textViewArr = new TextView[1];
        if (z77Var != null && (message = z77Var.k) != null && message.factcheck != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        String M0 = ue6.M0(2131750809, null);
        hd hdVar = alertDialog$Builder2.a;
        hdVar.S = M0;
        int i2 = this.a;
        int f = fg7.s1(i2).l4.f3.f();
        final s94 s94Var = new s94(activity, atbVar, f, atbVar);
        s94Var.s0 = true;
        boolean z3 = z2;
        s94Var.setOnEditorActionListener(new t94(this, s94Var, f, z77Var, z3, hdVarArr, view));
        nv6.d0(i2).O(gl.G0(), true);
        s94Var.setTextSize(1, 18.0f);
        cub.X(s94Var, etb.j5, atbVar);
        cub.l(s94Var, 34, etb.Oi, atbVar);
        s94Var.setHintText(ue6.M0(2131750806, null));
        s94Var.setFocusable(true);
        s94Var.setInputType(147457);
        cub.F(s94Var, etb.k6, etb.l6, etb.p7, atbVar);
        s94Var.setImeOptions(6);
        s94Var.setBackgroundDrawable(null);
        s94Var.setPadding(0, gl.M(6.0f), 0, gl.M(6.0f));
        TLRPC.TL_factCheck R0 = z77Var.R0();
        if (R0 != null && (tL_textWithEntities = R0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            z77.b(valueOf, R0.text.entities, false, true, false, false, 0);
            s94Var.setText(valueOf);
        }
        s94Var.addTextChangedListener(new u94(f, s94Var, textViewArr, R0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(s94Var, vxe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.b();
        alertDialog$Builder2.n(linearLayout);
        hdVar.a = gl.M(292.0f);
        alertDialog$Builder2.j(ue6.M0(2131751311, null), new iv1(this, s94Var, f, z77Var, z3));
        alertDialog$Builder2.g(ue6.M0(2131752562, "Cancel"), new dt3((byte) 20));
        if (z) {
            i = hdVar;
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new u41(view, (byte) 1));
            i.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    s94 s94Var2 = s94Var;
                    switch (b) {
                        case 0:
                            s94Var2.requestFocus();
                            gl.F3(s94Var2);
                            return;
                        default:
                            s94Var2.requestFocus();
                            gl.F3(s94Var2);
                            return;
                    }
                }
            });
            i.q(250L);
        } else {
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new o1(s94Var, (byte) 21));
            hdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    s94 s94Var2 = s94Var;
                    switch (b) {
                        case 0:
                            s94Var2.requestFocus();
                            gl.F3(s94Var2);
                            return;
                        default:
                            s94Var2.requestFocus();
                            gl.F3(s94Var2);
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
        s94Var.setSelection(s94Var.getText().length());
    }
}
