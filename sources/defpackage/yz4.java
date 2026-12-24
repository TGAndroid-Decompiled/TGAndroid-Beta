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
public final class yz4 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final h8c c;
    public final i01 d;
    public final View e;
    public final Object f;
    public final Serializable h;
    public final Context n;
    public final Object r;

    public yz4(c05 c05Var, ImageView imageView, h8c h8cVar, boolean[] zArr, int i, String str, Activity activity, TL_fragment.TL_collectibleInfo tL_collectibleInfo) {
        this.d = c05Var;
        this.e = imageView;
        this.c = h8cVar;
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
        i01 i01Var = this.d;
        switch (b) {
            case 0:
                c05 c05Var = (c05) i01Var;
                ImageView imageView = (ImageView) view2;
                String str = (String) serializable;
                Activity activity = (Activity) context;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) obj;
                zz0 zz0Var = c05Var.c;
                h8c h8cVar = this.c;
                g76 I = g76.I(zz0Var, h8cVar, imageView);
                boolean z2 = ((boolean[]) obj2)[0];
                int i = this.b;
                if (!z2) {
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo2 = c05Var.k1;
                    Pattern pattern = nxc.a;
                    if ((tL_collectibleInfo2 != null && tL_collectibleInfo2.is_assigned_to_my_wallet) || nxc.f(i, str) != null) {
                        z = true;
                        I.l(2131231919, xo6.M0(2131750432, null), new a05(activity, i, c05Var, str, h8cVar, (byte) 1), z);
                        I.b(2131232280, xo6.M0(2131750395, null), new b05(activity, tL_collectibleInfo, (byte) 1), false);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        c05Var.x0(imageView, I, true);
                        return;
                    }
                }
                z = false;
                I.l(2131231919, xo6.M0(2131750432, null), new a05(activity, i, c05Var, str, h8cVar, (byte) 1), z);
                I.b(2131232280, xo6.M0(2131750395, null), new b05(activity, tL_collectibleInfo, (byte) 1), false);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                c05Var.x0(imageView, I, true);
                return;
            default:
                bab babVar = (bab) i01Var;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view2;
                ab8 ab8Var = (ab8) obj2;
                int[] iArr = (int[]) serializable;
                x0 x0Var = (x0) obj;
                Editable text = editTextBoldCursor.getText();
                try {
                    if (TextUtils.isEmpty(text)) {
                        parseDouble = 0.0d;
                    } else {
                        parseDouble = Double.parseDouble(text.toString());
                    }
                    int i2 = this.b;
                    if (parseDouble > pq7.v1(i2).r4.c3.f() / 1.0E9d) {
                        editTextBoldCursor.setText(Double.toString(pq7.v1(i2).r4.c3.f() / 1.0E9d));
                        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                        int i3 = -iArr[0];
                        iArr[0] = i3;
                        cn.E3(i3, ab8Var, null);
                        return;
                    } else if (!TextUtils.isEmpty(text) && parseDouble < pq7.v1(i2).r4.b3.f() / 1.0E9d) {
                        editTextBoldCursor.setText(Double.toString(pq7.v1(i2).r4.b3.f() / 1.0E9d));
                        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                        int i4 = -iArr[0];
                        iArr[0] = i4;
                        cn.E3(i4, ab8Var, null);
                        return;
                    } else if (ygb.v(i2, true).f.toDouble() < parseDouble) {
                        new c2c(context, this.c, jl.j((long) (parseDouble * 1.0E9d), kl.b), new wd((byte) 10));
                        return;
                    } else {
                        x0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                        babVar.dismiss();
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
        }
    }

    public yz4(bab babVar, EditTextBoldCursor editTextBoldCursor, int i, ab8 ab8Var, int[] iArr, Context context, h8c h8cVar, x0 x0Var) {
        this.d = babVar;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = ab8Var;
        this.h = iArr;
        this.n = context;
        this.c = h8cVar;
        this.r = x0Var;
    }
}
