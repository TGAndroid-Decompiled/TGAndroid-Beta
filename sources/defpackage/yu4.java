package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import java.io.Serializable;
import java.util.regex.Pattern;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class yu4 implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final k0c c;
    public final ry0 d;
    public final View e;
    public final Object f;
    public final Serializable h;
    public final Context n;
    public final Object r;

    public yu4(cv4 cv4Var, ImageView imageView, k0c k0cVar, boolean[] zArr, int i, String str, Activity activity, TL_fragment.TL_collectibleInfo tL_collectibleInfo) {
        this.d = cv4Var;
        this.e = imageView;
        this.c = k0cVar;
        this.f = zArr;
        this.b = i;
        this.h = str;
        this.n = activity;
        this.r = tL_collectibleInfo;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        double parseDouble;
        byte b = this.a;
        Object obj = this.r;
        Context context = this.n;
        Serializable serializable = this.h;
        Object obj2 = this.f;
        View view2 = this.e;
        ry0 ry0Var = this.d;
        switch (b) {
            case 0:
                cv4 cv4Var = (cv4) ry0Var;
                ImageView imageView = (ImageView) view2;
                String str = (String) serializable;
                Activity activity = (Activity) context;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) obj;
                iy0 iy0Var = cv4Var.c;
                k0c k0cVar = this.c;
                g16 I = g16.I(iy0Var, k0cVar, imageView);
                boolean z2 = ((boolean[]) obj2)[0];
                int i = this.b;
                if (!z2) {
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo2 = cv4Var.h1;
                    Pattern pattern = epc.a;
                    if ((tL_collectibleInfo2 != null && tL_collectibleInfo2.is_assigned_to_my_wallet) || epc.f(i, str) != null) {
                        z = true;
                        I.l(2131231918, wi6.M0(2131750465, null), new av4(activity, i, cv4Var, str, k0cVar, (byte) 1), z);
                        I.b(2131232279, wi6.M0(2131750428, null), new bv4(activity, tL_collectibleInfo, (byte) 1), false);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        cv4Var.x0(imageView, I, true);
                        return;
                    }
                }
                z = false;
                I.l(2131231918, wi6.M0(2131750465, null), new av4(activity, i, cv4Var, str, k0cVar, (byte) 1), z);
                I.b(2131232279, wi6.M0(2131750428, null), new bv4(activity, tL_collectibleInfo, (byte) 1), false);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                cv4Var.x0(imageView, I, true);
                return;
            default:
                g2b g2bVar = (g2b) ry0Var;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view2;
                n48 n48Var = (n48) obj2;
                int[] iArr = (int[]) serializable;
                y0 y0Var = (y0) obj;
                Editable text = editTextBoldCursor.getText();
                try {
                    if (TextUtils.isEmpty(text)) {
                        parseDouble = 0.0d;
                    } else {
                        parseDouble = Double.parseDouble(text.toString());
                    }
                    int i2 = this.b;
                    if (parseDouble > pk7.u1(i2).n4.c3.f() / 1.0E9d) {
                        editTextBoldCursor.setText(Double.toString(pk7.u1(i2).n4.c3.f() / 1.0E9d));
                        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                        int i3 = -iArr[0];
                        iArr[0] = i3;
                        bm.E3(i3, n48Var, null);
                        return;
                    } else if (!TextUtils.isEmpty(text) && parseDouble < pk7.u1(i2).n4.b3.f() / 1.0E9d) {
                        editTextBoldCursor.setText(Double.toString(pk7.u1(i2).n4.b3.f() / 1.0E9d));
                        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                        int i4 = -iArr[0];
                        iArr[0] = i4;
                        bm.E3(i4, n48Var, null);
                        return;
                    } else if (a9b.v(i2, true).f.toDouble() < parseDouble) {
                        new gub(context, this.c, ik.j((long) (parseDouble * 1.0E9d), jk.b), new vc((byte) 10));
                        return;
                    } else {
                        y0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                        g2bVar.dismiss();
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
        }
    }

    public yu4(g2b g2bVar, EditTextBoldCursor editTextBoldCursor, int i, n48 n48Var, int[] iArr, Context context, k0c k0cVar, y0 y0Var) {
        this.d = g2bVar;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = n48Var;
        this.h = iArr;
        this.n = context;
        this.c = k0cVar;
        this.r = y0Var;
    }
}
