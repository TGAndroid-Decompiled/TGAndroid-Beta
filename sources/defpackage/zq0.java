package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class zq0 extends bh9 {
    public final byte c;
    public Object d;
    public Object e;
    public Object f;

    public zq0(u32 u32Var, Context context) {
        this.c = (byte) 2;
        this.f = u32Var;
        this.d = new ArrayList();
        this.e = context;
    }

    @Override
    public final void B(ih9 ih9Var) {
        switch (this.c) {
            case 1:
                ((bh9) this.d).B(new b01(this, ih9Var));
                return;
            default:
                super.B(ih9Var);
                return;
        }
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                return true;
            case 1:
                return ((bh9) this.d).D(ci9Var);
            default:
                if (ci9Var.f == 0) {
                    return true;
                }
                return false;
        }
    }

    public final void E(sp6 sp6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) this.e;
        arrayList2.clear();
        ArrayList arrayList3 = (ArrayList) this.f;
        arrayList3.clear();
        for (int i = 0; i < sp6Var.m(); i++) {
            wsb wsbVar = (wsb) sp6Var.n(i);
            for (int i2 = 0; i2 < wsbVar.commands.size(); i2++) {
                tsb tsbVar = wsbVar.commands.get(i2);
                if (tsbVar != null && tsbVar.command != null) {
                    arrayList.add("/" + tsbVar.command);
                    arrayList2.add(tsbVar.description);
                    arrayList3.add(Boolean.valueOf(tsbVar.ephemeral));
                }
            }
        }
        f();
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return ((ArrayList) this.d).size();
            case 1:
                return ((bh9) this.d).b() + 1;
            default:
                return ((ArrayList) this.d).size();
        }
    }

    @Override
    public final int d(int i) {
        int i2 = 0;
        switch (this.c) {
            case 1:
                d01 d01Var = (d01) this.f;
                if (d01Var.I1) {
                    i2 = b() - 1;
                }
                if (i == i2) {
                    return -1000;
                }
                return ((bh9) this.d).d(i - (!d01Var.I1 ? 1 : 0));
            case 2:
                return 0;
            default:
                return super.d(i);
        }
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        int i2 = 0;
        switch (this.c) {
            case 0:
                yq0 yq0Var = (yq0) ci9Var.a;
                String str = (String) ((ArrayList) this.d).get(i);
                if (((Boolean) ((ArrayList) this.f).get(i)).booleanValue()) {
                    to2 to2Var = new to2(2131231955, 0);
                    to2Var.a(yle.u6);
                    to2Var.n = 1;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) " *");
                    spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    yq0Var.a.setText(spannableStringBuilder);
                } else {
                    yq0Var.a.setText(str);
                }
                yq0Var.b.setText((CharSequence) ((ArrayList) this.e).get(i));
                yq0Var.c = str;
                return;
            case 1:
                d01 d01Var = (d01) this.f;
                if (d01Var.I1) {
                    i2 = b() - 1;
                }
                if (i != i2) {
                    ((bh9) this.d).t(ci9Var, i - (!d01Var.I1 ? 1 : 0));
                    return;
                }
                return;
            default:
                owf owfVar = (owf) ci9Var.a;
                owfVar.d(1, false, false);
                owfVar.setSize(((u32) this.f).N);
                owfVar.e(((ArrayList) this.d).get(i), 1, 0, null);
                return;
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        switch (this.c) {
            case 0:
                Context context = viewGroup.getContext();
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.setPadding(nm.M(16.0f), nm.M(8.0f), nm.M(16.0f), nm.M(8.0f));
                yb ybVar = new yb(context, (byte) 17);
                linearLayout.b = ybVar;
                ex7.i(ybVar);
                ybVar.setTextSize(1, 16.0f);
                int i2 = yle.A6;
                ane.X(ybVar, i2, null);
                ybVar.setTag(Integer.valueOf(i2));
                ybVar.setMaxLines(2);
                ybVar.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(ybVar, euh.q(-1, -2, 1.0f, 16, 0, 0, nm.M(8.0f), 0));
                TextView textView = new TextView(context);
                linearLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                int i3 = yle.s6;
                ane.X(textView, i3, null);
                textView.setTag(Integer.valueOf(i3));
                linearLayout.addView(textView, euh.p(-2, -2, 0.0f, 16));
                linearLayout.setLayoutParams(new oh9(-1, -2));
                return new ci9(linearLayout);
            case 1:
                if (i == -1000) {
                    return new ci9(new ub((d01) this.f, (Context) this.e));
                }
                return ((bh9) this.d).x(viewGroup, i);
            default:
                t32 t32Var = new t32(this, (Context) this.e);
                t32Var.b = false;
                return new ci9(t32Var);
        }
    }

    public zq0(d01 d01Var, bh9 bh9Var, Context context) {
        this.c = (byte) 1;
        this.f = d01Var;
        this.d = bh9Var;
        this.e = context;
    }
}
