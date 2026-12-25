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
public final class wz4 implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final z6c c;
    public final h01 d;
    public final View e;
    public final Object f;
    public final Serializable h;
    public final Context n;
    public final Object r;

    public wz4(a05 a05Var, ImageView imageView, z6c z6cVar, boolean[] zArr, int i, String str, Activity activity, TL_fragment.TL_collectibleInfo tL_collectibleInfo) {
        this.d = a05Var;
        this.e = imageView;
        this.c = z6cVar;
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
        h01 h01Var = this.d;
        switch (b) {
            case 0:
                a05 a05Var = (a05) h01Var;
                ImageView imageView = (ImageView) view2;
                String str = (String) serializable;
                Activity activity = (Activity) context;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) obj;
                yz0 yz0Var = a05Var.c;
                z6c z6cVar = this.c;
                d76 I = d76.I(yz0Var, z6cVar, imageView);
                boolean z2 = ((boolean[]) obj2)[0];
                int i = this.b;
                if (!z2) {
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo2 = a05Var.k1;
                    Pattern pattern = fwc.a;
                    if ((tL_collectibleInfo2 != null && tL_collectibleInfo2.is_assigned_to_my_wallet) || fwc.f(i, str) != null) {
                        z = true;
                        I.l(2131231919, uo6.M0(2131750432, null), new yz4(activity, i, a05Var, str, z6cVar, (byte) 1), z);
                        I.b(2131232280, uo6.M0(2131750394, null), new zz4(activity, tL_collectibleInfo, (byte) 1), false);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        a05Var.x0(imageView, I, true);
                        return;
                    }
                }
                z = false;
                I.l(2131231919, uo6.M0(2131750432, null), new yz4(activity, i, a05Var, str, z6cVar, (byte) 1), z);
                I.b(2131232280, uo6.M0(2131750394, null), new zz4(activity, tL_collectibleInfo, (byte) 1), false);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                a05Var.x0(imageView, I, true);
                return;
            default:
                c9b c9bVar = (c9b) h01Var;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view2;
                da8 da8Var = (da8) obj2;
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
                    if (parseDouble > cq7.w1(i2).r4.c3.f() / 1.0E9d) {
                        editTextBoldCursor.setText(Double.toString(cq7.w1(i2).r4.c3.f() / 1.0E9d));
                        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                        int i3 = -iArr[0];
                        iArr[0] = i3;
                        cn.E3(i3, da8Var, null);
                        return;
                    } else if (!TextUtils.isEmpty(text) && parseDouble < cq7.w1(i2).r4.b3.f() / 1.0E9d) {
                        editTextBoldCursor.setText(Double.toString(cq7.w1(i2).r4.b3.f() / 1.0E9d));
                        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                        int i4 = -iArr[0];
                        iArr[0] = i4;
                        cn.E3(i4, da8Var, null);
                        return;
                    } else if (zfb.v(i2, true).f.toDouble() < parseDouble) {
                        new w0c(context, this.c, jl.j((long) (parseDouble * 1.0E9d), kl.b), new wd((byte) 10));
                        return;
                    } else {
                        x0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                        c9bVar.dismiss();
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
        }
    }

    public wz4(c9b c9bVar, EditTextBoldCursor editTextBoldCursor, int i, da8 da8Var, int[] iArr, Context context, z6c z6cVar, x0 x0Var) {
        this.d = c9bVar;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = da8Var;
        this.h = iArr;
        this.n = context;
        this.c = z6cVar;
        this.r = x0Var;
    }
}
