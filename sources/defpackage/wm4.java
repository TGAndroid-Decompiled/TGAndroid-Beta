package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
public class wm4 extends dj3 {
    public final Handler E0 = new Handler(Looper.getMainLooper());
    public final ru3 F0 = new ru3(this, (byte) 8);
    public kl0 G0;
    public int H0;
    public int I0;
    public ImageView J0;
    public TextView K0;

    @Override
    public final void E() {
        this.Y = true;
        this.E0.removeCallbacksAndMessages(null);
    }

    @Override
    public final void F() {
        this.Y = true;
        kl0 kl0Var = this.G0;
        kl0Var.w = 0;
        kl0Var.d(1);
        kl0 kl0Var2 = this.G0;
        String q = q(2131689608);
        mr7 mr7Var = kl0Var2.y;
        if (mr7Var == null) {
            mr7Var = new mr7();
            kl0Var2.y = mr7Var;
        }
        kl0.f(mr7Var, q);
    }

    @Override
    public final Dialog P() {
        String str;
        String str2;
        ne neVar = new ne(K());
        gl0 gl0Var = this.G0.d;
        String str3 = null;
        if (gl0Var != null) {
            str = gl0Var.a;
        } else {
            str = null;
        }
        yd ydVar = (yd) neVar.c;
        ydVar.d = str;
        View inflate = LayoutInflater.from(ydVar.a).inflate(2131492911, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(2131296438);
        if (textView != null) {
            this.G0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(2131296435);
        if (textView2 != null) {
            gl0 gl0Var2 = this.G0.d;
            if (gl0Var2 != null) {
                str2 = gl0Var2.b;
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(str2);
            }
        }
        this.J0 = (ImageView) inflate.findViewById(2131296437);
        this.K0 = (TextView) inflate.findViewById(2131296436);
        if (lug.b(this.G0.c())) {
            str3 = q(2131689577);
        } else {
            kl0 kl0Var = this.G0;
            String str4 = kl0Var.i;
            if (str4 != null) {
                str3 = str4;
            } else {
                gl0 gl0Var3 = kl0Var.d;
                if (gl0Var3 != null && (str3 = gl0Var3.c) == null) {
                    str3 = "";
                }
            }
        }
        jl0 jl0Var = new jl0(this, (byte) 1);
        ydVar.f = str3;
        ydVar.g = jl0Var;
        ydVar.k = inflate;
        af r = neVar.r();
        r.setCanceledOnTouchOutside(false);
        return r;
    }

    public final int Q(int i) {
        Context n = n();
        du4 k = k();
        if (n != null && k != null) {
            TypedValue typedValue = new TypedValue();
            n.getTheme().resolveAttribute(i, typedValue, true);
            TypedArray obtainStyledAttributes = k.obtainStyledAttributes(typedValue.data, new int[]{i});
            int color = obtainStyledAttributes.getColor(0, 0);
            obtainStyledAttributes.recycle();
            return color;
        }
        Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
        return 0;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        kl0 kl0Var = this.G0;
        mr7 mr7Var = kl0Var.v;
        if (mr7Var == null) {
            mr7Var = new mr7();
            kl0Var.v = mr7Var;
        }
        kl0.f(mr7Var, Boolean.TRUE);
    }

    @Override
    public final void z(Bundle bundle) {
        int i;
        super.z(bundle);
        du4 k = k();
        if (k != null) {
            kl0 kl0Var = (kl0) new hj8(k).L1(kl0.class);
            this.G0 = kl0Var;
            mr7 mr7Var = kl0Var.x;
            if (mr7Var == null) {
                mr7Var = new mr7();
                kl0Var.x = mr7Var;
            }
            mr7Var.d(this, new cf3(this, (byte) 5));
            kl0 kl0Var2 = this.G0;
            mr7 mr7Var2 = kl0Var2.y;
            if (mr7Var2 == null) {
                mr7Var2 = new mr7();
                kl0Var2.y = mr7Var2;
            }
            mr7Var2.d(this, new zd3(this, (byte) 7));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.H0 = Q(vm4.a());
        } else {
            Context n = n();
            if (n != null) {
                i = n.getColor(2131099681);
            } else {
                i = 0;
            }
            this.H0 = i;
        }
        this.I0 = Q(16842808);
    }
}
