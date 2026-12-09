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
public final class ya4 {
    public static volatile ya4[] g = new ya4[4];
    public static final Object[] h = new Object[4];
    public static de i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final ux3 e = new ux3(this, (byte) 16);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public ya4(int i2) {
        this.a = i2;
    }

    public static ya4 b(int i2) {
        ya4 ya4Var;
        ya4 ya4Var2 = g[i2];
        if (ya4Var2 == null) {
            synchronized (h[i2]) {
                ya4Var = g[i2];
                if (ya4Var == null) {
                    ya4[] ya4VarArr = g;
                    ya4 ya4Var3 = new ya4(i2);
                    ya4VarArr[i2] = ya4Var3;
                    ya4Var = ya4Var3;
                }
            }
            return ya4Var;
        }
        return ya4Var2;
    }

    public final void a(pa7 pa7Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLRPC.TL_editFactCheck tL_editFactCheck;
        if (TextUtils.isEmpty(tL_textWithEntities.text)) {
            if (z) {
                return;
            }
            TLRPC.TL_deleteFactCheck tL_deleteFactCheck = new TLRPC.TL_deleteFactCheck();
            tL_deleteFactCheck.peer = xi7.s1(this.a).j1(pa7.B0(pa7Var.k));
            tL_deleteFactCheck.msg_id = pa7Var.f1();
            tL_editFactCheck = tL_deleteFactCheck;
        } else {
            TLRPC.TL_editFactCheck tL_editFactCheck2 = new TLRPC.TL_editFactCheck();
            tL_editFactCheck2.peer = xi7.s1(this.a).j1(pa7.B0(pa7Var.k));
            tL_editFactCheck2.msg_id = pa7Var.f1();
            tL_editFactCheck2.text = tL_textWithEntities;
            tL_editFactCheck = tL_editFactCheck2;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        de deVar = new de(3, null, context);
        deVar.r(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_editFactCheck, new ek1(this, tL_textWithEntities, z, deVar, (byte) 6));
    }

    public final void c(Activity activity, iwb iwbVar, pa7 pa7Var) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e Q = LaunchActivity.Q();
        Activity X = bm.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof hva) && ((hva) Q.getFragmentView()).J() > bm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        de[] deVarArr = new de[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        TextView[] textViewArr = new TextView[1];
        if (pa7Var != null && (message = pa7Var.k) != null && message.factcheck != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        String M0 = kh6.M0(2131750810, null);
        de deVar = alertDialog$Builder2.a;
        deVar.S = M0;
        int i2 = this.a;
        int f = xi7.s1(i2).n4.h3.f();
        final ua4 ua4Var = new ua4(activity, iwbVar, f, iwbVar);
        ua4Var.s0 = true;
        boolean z3 = z2;
        ua4Var.setOnEditorActionListener(new va4(this, ua4Var, f, pa7Var, z3, deVarArr, view));
        dy6.d0(i2).O(bm.G0(), true);
        ua4Var.setTextSize(1, 18.0f);
        lxb.X(ua4Var, nwb.j5, iwbVar);
        lxb.l(ua4Var, 34, nwb.Mi, iwbVar);
        ua4Var.setHintText(kh6.M0(2131750807, null));
        ua4Var.setFocusable(true);
        ua4Var.setInputType(147457);
        lxb.F(ua4Var, nwb.k6, nwb.l6, nwb.p7, iwbVar);
        ua4Var.setImeOptions(6);
        ua4Var.setBackgroundDrawable(null);
        ua4Var.setPadding(0, bm.M(6.0f), 0, bm.M(6.0f));
        TLRPC.TL_factCheck S0 = pa7Var.S0();
        if (S0 != null && (tL_textWithEntities = S0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            pa7.b(valueOf, S0.text.entities, false, true, false, false, 0);
            ua4Var.setText(valueOf);
        }
        ua4Var.addTextChangedListener(new wa4(f, ua4Var, textViewArr, S0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(ua4Var, k1f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.b();
        alertDialog$Builder2.n(linearLayout);
        deVar.a = bm.M(292.0f);
        alertDialog$Builder2.j(kh6.M0(2131751312, null), new ew1(this, ua4Var, f, pa7Var, z3));
        alertDialog$Builder2.g(kh6.M0(2131752563, "Cancel"), new hu3((byte) 20));
        if (z) {
            i = deVar;
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new r51(view, (byte) 1));
            i.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    ua4 ua4Var2 = ua4Var;
                    switch (b) {
                        case 0:
                            ua4Var2.requestFocus();
                            bm.H3(ua4Var2);
                            return;
                        default:
                            ua4Var2.requestFocus();
                            bm.H3(ua4Var2);
                            return;
                    }
                }
            });
            i.r(250L);
        } else {
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new o1(ua4Var, (byte) 21));
            deVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    ua4 ua4Var2 = ua4Var;
                    switch (b) {
                        case 0:
                            ua4Var2.requestFocus();
                            bm.H3(ua4Var2);
                            return;
                        default:
                            ua4Var2.requestFocus();
                            bm.H3(ua4Var2);
                            return;
                    }
                }
            });
            deVarArr[0].show();
        }
        de deVar2 = deVarArr[0];
        deVar2.k0 = false;
        View d = deVar2.d(-1);
        if (d instanceof TextView) {
            textViewArr[0] = (TextView) d;
        }
        ua4Var.setSelection(ua4Var.getText().length());
    }
}
