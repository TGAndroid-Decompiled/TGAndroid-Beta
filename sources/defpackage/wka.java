package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class wka extends hic {
    static {
        hic.h(new hic());
    }

    public static iic i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        iic M = iic.M(wka.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        boolean z2;
        int i;
        float f;
        long j = iicVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        xka xkaVar = (xka) view;
        int i4 = iicVar.k;
        CharSequence charSequence = iicVar.m;
        CharSequence charSequence2 = iicVar.n;
        CharSequence charSequence3 = iicVar.o;
        TextView textView = xkaVar.e;
        TextView textView2 = xkaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        xkaVar.n = z2;
        FrameLayout frameLayout = xkaVar.c;
        if (i4 != 0) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        float f2 = 0.0f;
        if (i4 == 0) {
            f = bm.M(2.0f);
        } else {
            f = 0.0f;
        }
        textView.setTranslationX(f);
        if (i4 == 0) {
            f2 = bm.M(2.0f);
        }
        textView2.setTranslationX(f2);
        xkaVar.b.b(i2, i3);
        xkaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        xkaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        xkaVar.setValue(charSequence3);
        xkaVar.updateColors();
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new xka(context, aybVar);
    }
}
