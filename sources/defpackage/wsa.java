package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class wsa extends yqc {
    static {
        yqc.h(new yqc());
    }

    public static zqc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        zqc M = zqc.M(wsa.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        boolean z2;
        int i;
        float f;
        long j = zqcVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        xsa xsaVar = (xsa) view;
        int i4 = zqcVar.k;
        CharSequence charSequence = zqcVar.m;
        CharSequence charSequence2 = zqcVar.n;
        CharSequence charSequence3 = zqcVar.o;
        TextView textView = xsaVar.e;
        TextView textView2 = xsaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        xsaVar.n = z2;
        FrameLayout frameLayout = xsaVar.c;
        if (i4 != 0) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        float f2 = 0.0f;
        if (i4 == 0) {
            f = cm.M(2.0f);
        } else {
            f = 0.0f;
        }
        textView.setTranslationX(f);
        if (i4 == 0) {
            f2 = cm.M(2.0f);
        }
        textView2.setTranslationX(f2);
        xsaVar.b.b(i2, i3);
        xsaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        xsaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        xsaVar.setValue(charSequence3);
        xsaVar.updateColors();
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new xsa(context, f6cVar);
    }
}
