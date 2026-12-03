package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class zr3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public zr3(Context context, rtb rtbVar) {
        super(context);
        setOrientation(1);
        setPadding(ol.M(6.0f), 0, ol.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        wt2.t(textView, 1, 15.0f);
        uub.X(textView, wtb.G6, rtbVar);
        addView(textView, sye.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        uub.X(textView2, wtb.y6, rtbVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, sye.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, rtbVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, sye.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(yr3 yr3Var) {
        this.a.setText(yr3Var.a);
        this.b.setText(yr3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(yr3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(yr3Var.c)));
    }
}
