package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class zkb extends LinearLayout implements hrd {
    public final TextView[] a;
    public final TextView[] b;
    public final TextView[] c;

    public zkb(Context context, int i) {
        super(context);
        int i2 = i << 1;
        this.a = new TextView[i2];
        this.b = new TextView[i2];
        this.c = new TextView[i2];
        setOrientation(1);
        setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        for (int i3 = 0; i3 < i; i3++) {
            LinearLayout j = de9.j(context, 0);
            for (int i4 = 0; i4 < 2; i4++) {
                LinearLayout j2 = de9.j(context, 1);
                LinearLayout j3 = de9.j(context, 0);
                int i5 = (i3 << 1) + i4;
                this.a[i5] = new TextView(context);
                this.b[i5] = new TextView(context);
                this.c[i5] = new TextView(context);
                this.a[i5].setTypeface(an.o());
                this.a[i5].setTextSize(1, 17.0f);
                this.c[i5].setTextSize(1, 13.0f);
                this.c[i5].setGravity(3);
                this.b[i5].setTextSize(1, 13.0f);
                this.b[i5].setPadding(an.M(4.0f), 0, 0, 0);
                j3.addView(this.a[i5]);
                j3.addView(this.b[i5]);
                j2.addView(j3);
                j2.addView(this.c[i5]);
                j.addView(j2, tzg.l(1.0f, -1, -2));
            }
            addView(j, tzg.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 16.0f));
        }
    }

    public final void a(String str, int i, String str2, String str3) {
        this.a[i].setText(str);
        this.b[i].setText(str2);
        this.c[i].setText(str3);
        updateColors();
    }

    public void setData(blb blbVar) {
        int i;
        int i2;
        int i3;
        int i4;
        TextView[] textViewArr = this.a;
        textViewArr[0].setText(blbVar.b);
        textViewArr[1].setText(blbVar.f);
        textViewArr[2].setText(blbVar.j);
        textViewArr[3].setText(blbVar.n);
        TextView[] textViewArr2 = this.b;
        textViewArr2[0].setText(blbVar.c);
        TextView textView = textViewArr2[0];
        if (blbVar.d) {
            i = ord.r6;
        } else {
            i = ord.j7;
        }
        textView.setTag(Integer.valueOf(i));
        textViewArr2[1].setText(blbVar.g);
        TextView textView2 = textViewArr2[1];
        if (blbVar.h) {
            i2 = ord.r6;
        } else {
            i2 = ord.j7;
        }
        textView2.setTag(Integer.valueOf(i2));
        textViewArr2[2].setText(blbVar.k);
        TextView textView3 = textViewArr2[2];
        if (blbVar.l) {
            i3 = ord.r6;
        } else {
            i3 = ord.j7;
        }
        textView3.setTag(Integer.valueOf(i3));
        textViewArr2[3].setText(blbVar.o);
        TextView textView4 = textViewArr2[3];
        if (blbVar.p) {
            i4 = ord.r6;
        } else {
            i4 = ord.j7;
        }
        textView4.setTag(Integer.valueOf(i4));
        TextView[] textViewArr3 = this.c;
        textViewArr3[0].setText(blbVar.a);
        textViewArr3[1].setText(blbVar.e);
        textViewArr3[2].setText(blbVar.i);
        textViewArr3[3].setText(blbVar.m);
        updateColors();
    }

    @Override
    public final void updateColors() {
        TextView[] textViewArr;
        TextView[] textViewArr2;
        TextView[] textViewArr3 = this.a;
        if (textViewArr3 != null && (textViewArr = this.b) != null && (textViewArr2 = this.c) != null) {
            for (int i = 0; i < textViewArr3.length; i++) {
                TextView textView = textViewArr3[i];
                int i2 = ord.A6;
                textView.setTextColor(ord.v0(null, i2, false));
                textViewArr2[i].setTextColor(ord.v0(null, ord.t6, false));
                Integer num = (Integer) textViewArr[i].getTag();
                if (num != null) {
                    textViewArr[i].setTextColor(ord.v0(null, num.intValue(), false));
                } else {
                    textViewArr[i].setTextColor(ord.v0(null, i2, false));
                }
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
