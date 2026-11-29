package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class w6c extends dbc {
    static {
        dbc.h(new dbc());
    }

    public static ebc i(int i, String str, String str2, String str3, u6c u6cVar) {
        return j(i, str, str2, str3, u6cVar, false, null, null);
    }

    public static ebc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        ebc K = ebc.K(w6c.class);
        K.d = i;
        K.m = str;
        K.n = str2;
        K.o = str3;
        K.E = onClickListener;
        K.e = z;
        K.F = onClickListener2;
        K.H = b0Var;
        return K;
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        View.OnClickListener onClickListener;
        int i;
        boolean z2;
        int i2;
        x6c x6cVar = (x6c) view;
        CharSequence charSequence = ebcVar.m;
        CharSequence charSequence2 = ebcVar.n;
        CharSequence charSequence3 = ebcVar.o;
        View.OnClickListener onClickListener2 = ebcVar.E;
        boolean z3 = ebcVar.e;
        View.OnClickListener onClickListener3 = ebcVar.F;
        Object obj = ebcVar.H;
        if (obj instanceof View.OnClickListener) {
            onClickListener = (View.OnClickListener) obj;
        } else {
            onClickListener = null;
        }
        LinearLayout linearLayout = x6cVar.r;
        LinearLayout linearLayout2 = x6cVar.h;
        LinearLayout linearLayout3 = x6cVar.b;
        x6cVar.c.setText(charSequence);
        x6cVar.d.setText(charSequence2);
        x6cVar.e.setText(charSequence3);
        ImageView imageView = x6cVar.f;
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
        x6cVar.n.a(z3, false);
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
        linearLayout.setOnClickListener(new jmb(x6cVar, onClickListener, (byte) 4));
        x6cVar.updateColors();
    }

    @Override
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        if (TextUtils.equals(ebcVar.m, ebcVar2.m) && TextUtils.equals(ebcVar.n, ebcVar2.n) && TextUtils.equals(ebcVar.o, ebcVar2.o) && ebcVar.F == ebcVar2.F) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new x6c(context, wqbVar);
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.d == ebcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
