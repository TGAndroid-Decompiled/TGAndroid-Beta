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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yf4 {
    public static volatile yf4[] g = new yf4[4];
    public static final Object[] h = new Object[4];
    public static df i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final g24 e = new g24(this, (byte) 17);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public yf4(int i2) {
        this.a = i2;
    }

    public static yf4 b(int i2) {
        yf4 yf4Var;
        yf4 yf4Var2 = g[i2];
        if (yf4Var2 == null) {
            synchronized (h[i2]) {
                yf4Var = g[i2];
                if (yf4Var == null) {
                    yf4[] yf4VarArr = g;
                    yf4 yf4Var3 = new yf4(i2);
                    yf4VarArr[i2] = yf4Var3;
                    yf4Var = yf4Var3;
                }
            }
            return yf4Var;
        }
        return yf4Var2;
    }

    public final void a(vh7 vh7Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLMethod<?> tLMethod;
        if (TextUtils.isEmpty(tL_textWithEntities.text)) {
            if (z) {
                return;
            }
            ?? tLMethod2 = new TLMethod();
            tLMethod2.peer = kq7.w1(this.a).n1(vh7.E0(vh7Var.k));
            tLMethod2.msg_id = vh7Var.i1();
            tLMethod = tLMethod2;
        } else {
            ?? tLMethod3 = new TLMethod();
            tLMethod3.peer = kq7.w1(this.a).n1(vh7.E0(vh7Var.k));
            tLMethod3.msg_id = vh7Var.i1();
            tLMethod3.text = tL_textWithEntities;
            tLMethod = tLMethod3;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        df dfVar = new df(3, null, context);
        dfVar.r(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new tl1(this, tL_textWithEntities, z, dfVar, (byte) 6));
    }

    public final void c(Activity activity, krd krdVar, vh7 vh7Var) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e R = LaunchActivity.R();
        Activity X = an.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (R != null && (R.getFragmentView() instanceof b6b) && ((b6b) R.getFragmentView()).J() > an.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        df[] dfVarArr = new df[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, krdVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, krdVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        TextView[] textViewArr = new TextView[1];
        if (vh7Var != null && (message = vh7Var.k) != null && message.factcheck != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        String M0 = qo6.M0(2131750775, null);
        df dfVar = alertDialog$Builder2.a;
        dfVar.V = M0;
        int i2 = this.a;
        int f = kq7.w1(i2).r4.n3.f();
        final uf4 uf4Var = new uf4(activity, krdVar, f, krdVar);
        uf4Var.v0 = true;
        boolean z3 = z2;
        uf4Var.setOnEditorActionListener(new vf4(this, uf4Var, f, vh7Var, z3, dfVarArr, view));
        q57.e0(i2).P(an.H0(), true);
        uf4Var.setTextSize(1, 18.0f);
        qsd.X(uf4Var, ord.d5, krdVar);
        qsd.l(uf4Var, 34, ord.Gi, krdVar);
        uf4Var.setHintText(qo6.M0(2131750772, null));
        uf4Var.setFocusable(true);
        uf4Var.setInputType(147457);
        qsd.F(uf4Var, ord.e6, ord.f6, ord.j7, krdVar);
        uf4Var.setImeOptions(6);
        uf4Var.setBackgroundDrawable(null);
        uf4Var.setPadding(0, an.M(6.0f), 0, an.M(6.0f));
        c3c V0 = vh7Var.V0();
        if (V0 != null && (tL_textWithEntities = V0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            vh7.b(valueOf, V0.text.entities, false, true, false, false, 0);
            uf4Var.setText(valueOf);
        }
        uf4Var.addTextChangedListener(new wf4(f, uf4Var, textViewArr, V0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(uf4Var, tzg.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.b();
        alertDialog$Builder2.n(linearLayout);
        dfVar.a = an.M(292.0f);
        alertDialog$Builder2.j(qo6.M0(2131751277, null), new lx1(this, uf4Var, f, vh7Var, z3));
        alertDialog$Builder2.g(qo6.M0(2131752532, "Cancel"), new bv3((byte) 24));
        if (z) {
            i = dfVar;
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new c71(view, (byte) 1));
            i.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    uf4 uf4Var2 = uf4Var;
                    switch (b) {
                        case 0:
                            uf4Var2.requestFocus();
                            an.J3(uf4Var2);
                            return;
                        default:
                            uf4Var2.requestFocus();
                            an.J3(uf4Var2);
                            return;
                    }
                }
            });
            i.r(250L);
        } else {
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new n1(uf4Var, (byte) 21));
            dfVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    uf4 uf4Var2 = uf4Var;
                    switch (b) {
                        case 0:
                            uf4Var2.requestFocus();
                            an.J3(uf4Var2);
                            return;
                        default:
                            uf4Var2.requestFocus();
                            an.J3(uf4Var2);
                            return;
                    }
                }
            });
            dfVarArr[0].show();
        }
        df dfVar2 = dfVarArr[0];
        dfVar2.n0 = false;
        View d = dfVar2.d(-1);
        if (d instanceof TextView) {
            textViewArr[0] = (TextView) d;
        }
        uf4Var.setSelection(uf4Var.getText().length());
    }
}
