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
public class yq4 extends hm3 {
    public final Handler E0 = new Handler(Looper.getMainLooper());
    public final z04 F0 = new z04(this, (byte) 6);
    public hm0 G0;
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
        hm0 hm0Var = this.G0;
        hm0Var.w = 0;
        hm0Var.d(1);
        hm0 hm0Var2 = this.G0;
        String q = q(2131689608);
        px7 px7Var = hm0Var2.y;
        if (px7Var == null) {
            px7Var = new px7();
            hm0Var2.y = px7Var;
        }
        hm0.f(px7Var, q);
    }

    @Override
    public final Dialog P() {
        String str;
        String str2;
        re reVar = new re(K());
        dm0 dm0Var = this.G0.d;
        String str3 = null;
        if (dm0Var != null) {
            str = dm0Var.a;
        } else {
            str = null;
        }
        ce ceVar = (ce) reVar.c;
        ceVar.d = str;
        View inflate = LayoutInflater.from(ceVar.a).inflate(2131492911, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(2131296438);
        if (textView != null) {
            this.G0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(2131296435);
        if (textView2 != null) {
            dm0 dm0Var2 = this.G0.d;
            if (dm0Var2 != null) {
                str2 = dm0Var2.b;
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
        if (sge.b(this.G0.c())) {
            str3 = q(2131689577);
        } else {
            hm0 hm0Var = this.G0;
            String str4 = hm0Var.i;
            if (str4 != null) {
                str3 = str4;
            } else {
                dm0 dm0Var3 = hm0Var.d;
                if (dm0Var3 != null && (str3 = dm0Var3.c) == null) {
                    str3 = "";
                }
            }
        }
        gm0 gm0Var = new gm0(this);
        ceVar.f = str3;
        ceVar.g = gm0Var;
        ceVar.k = inflate;
        ff g0 = reVar.g0();
        g0.setCanceledOnTouchOutside(false);
        return g0;
    }

    public final int Q(int i) {
        Context n = n();
        hy4 k = k();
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
        hm0 hm0Var = this.G0;
        px7 px7Var = hm0Var.v;
        if (px7Var == null) {
            px7Var = new px7();
            hm0Var.v = px7Var;
        }
        hm0.f(px7Var, Boolean.TRUE);
    }

    @Override
    public final void z(Bundle bundle) {
        int i;
        super.z(bundle);
        hy4 k = k();
        if (k != null) {
            hm0 hm0Var = (hm0) new r39(k).x(hm0.class);
            this.G0 = hm0Var;
            px7 px7Var = hm0Var.x;
            if (px7Var == null) {
                px7Var = new px7();
                hm0Var.x = px7Var;
            }
            px7Var.d(this, new lo4(this, (byte) 1));
            hm0 hm0Var2 = this.G0;
            px7 px7Var2 = hm0Var2.y;
            if (px7Var2 == null) {
                px7Var2 = new px7();
                hm0Var2.y = px7Var2;
            }
            px7Var2.d(this, new oo4(this, (byte) 1));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.H0 = Q(xq4.a());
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
