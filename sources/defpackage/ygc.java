package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class ygc extends xkc {
    static {
        xkc.h(new xkc());
    }

    public static ykc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, td6 td6Var, View.OnClickListener onClickListener2) {
        ykc M = ykc.M(ygc.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = td6Var;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        td6 td6Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        zgc zgcVar = (zgc) view;
        CharSequence charSequence = ykcVar.m;
        boolean z4 = ykcVar.f;
        View.OnClickListener onClickListener = ykcVar.E;
        Object obj = ykcVar.H;
        if (obj != null) {
            td6Var = (td6) obj;
        } else {
            td6Var = null;
        }
        boolean z5 = ykcVar.u;
        View.OnClickListener onClickListener2 = ykcVar.F;
        ImageView imageView2 = zgcVar.n;
        TextView textView = zgcVar.d;
        wgc wgcVar = zgcVar.c;
        xgc xgcVar = zgcVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = bn.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        fi6[] fi6VarArr = (fi6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fi6.class);
        if (fi6VarArr != null) {
            while (i5 < fi6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(fi6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(fi6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(fi6VarArr[i5]);
                int i6 = i5;
                fi6 fi6Var = fi6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                fi6 fi6Var2 = new fi6(xgcVar, fi6Var.a, fi6Var.d, null);
                fi6 fi6Var3 = fi6VarArr[i6];
                fi6Var2.f = fi6Var3.f;
                fi6Var2.h = fi6Var3.h;
                fi6Var2.n = fi6Var3.n;
                if (fi6Var3.n && fp2.h(p0c.u0(p0c.A6, zgcVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, fi6VarArr[i6].h);
                    imageView = imageView2;
                    fi6Var2.a(p0c.p1(Math.min(1.0f, 0.07f / max), -1), p0c.p1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(fi6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (zgcVar.h && !z4) {
            z2 = 0;
            wgcVar.setVisibility(0);
            xgcVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = wgcVar.animate().alpha(0.0f).withEndAction(new eyb(zgcVar, (byte) 18));
            TimeInterpolator timeInterpolator = a73.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            xgcVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            wgcVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            xgcVar.setVisibility(i2);
        }
        zgcVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        zgcVar.setClipChildren(z4);
        wgcVar.setText(spannableStringBuilder);
        xgcVar.setText(spannableStringBuilder);
        if (!z7 && (fi6VarArr == null || fi6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        xgcVar.setTextIsSelectable(z3);
        xgcVar.setOnLinkPressListener(td6Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        zgcVar.b = z;
        zgcVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        if (TextUtils.equals(ykcVar.m, ykcVar2.m) && ykcVar.f == ykcVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new zgc(context, k0cVar);
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.d == ykcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
