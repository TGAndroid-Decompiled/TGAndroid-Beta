package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class y8c extends edc {
    static {
        edc.h(new edc());
    }

    public static fdc i(int i, String str, String str2, String str3, w8c w8cVar) {
        return j(i, str, str2, str3, w8cVar, false, null, null);
    }

    public static fdc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        fdc L = fdc.L(y8c.class);
        L.d = i;
        L.m = str;
        L.n = str2;
        L.o = str3;
        L.E = onClickListener;
        L.e = z;
        L.F = onClickListener2;
        L.H = b0Var;
        return L;
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        View.OnClickListener onClickListener;
        int i;
        boolean z2;
        int i2;
        z8c z8cVar = (z8c) view;
        CharSequence charSequence = fdcVar.m;
        CharSequence charSequence2 = fdcVar.n;
        CharSequence charSequence3 = fdcVar.o;
        View.OnClickListener onClickListener2 = fdcVar.E;
        boolean z3 = fdcVar.e;
        View.OnClickListener onClickListener3 = fdcVar.F;
        Object obj = fdcVar.H;
        if (obj instanceof View.OnClickListener) {
            onClickListener = (View.OnClickListener) obj;
        } else {
            onClickListener = null;
        }
        LinearLayout linearLayout = z8cVar.r;
        LinearLayout linearLayout2 = z8cVar.h;
        LinearLayout linearLayout3 = z8cVar.b;
        z8cVar.c.setText(charSequence);
        z8cVar.d.setText(charSequence2);
        z8cVar.e.setText(charSequence3);
        ImageView imageView = z8cVar.f;
        int i3 = 8;
        if (onClickListener2 != null) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        linearLayout3.setOnClickListener(onClickListener2);
        if (onClickListener2 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        linearLayout3.setClickable(z2);
        z8cVar.n.a(z3, false);
        if (onClickListener3 != null) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout2.setVisibility(i2);
        linearLayout2.setOnClickListener(onClickListener3);
        if (onClickListener != null) {
            i3 = 0;
        }
        linearLayout.setVisibility(i3);
        linearLayout.setOnClickListener(new gnb(z8cVar, onClickListener, (byte) 6));
        z8cVar.updateColors();
    }

    @Override
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        if (TextUtils.equals(fdcVar.m, fdcVar2.m) && TextUtils.equals(fdcVar.n, fdcVar2.n) && TextUtils.equals(fdcVar.o, fdcVar2.o) && fdcVar.F == fdcVar2.F) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new z8c(context, ysbVar);
    }

    @Override
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.d == fdcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
