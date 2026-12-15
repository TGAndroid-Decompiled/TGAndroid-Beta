package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class yka extends jic {
    static {
        jic.h(new jic());
    }

    public static kic i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        kic M = kic.M(yka.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        boolean z2;
        int i;
        float f;
        long j = kicVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        zka zkaVar = (zka) view;
        int i4 = kicVar.k;
        CharSequence charSequence = kicVar.m;
        CharSequence charSequence2 = kicVar.n;
        CharSequence charSequence3 = kicVar.o;
        TextView textView = zkaVar.e;
        TextView textView2 = zkaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        zkaVar.n = z2;
        FrameLayout frameLayout = zkaVar.c;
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
        zkaVar.b.b(i2, i3);
        zkaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        zkaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        zkaVar.setValue(charSequence3);
        zkaVar.updateColors();
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new zka(context, cybVar);
    }
}
