package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class xs3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public xs3(Context context, yxb yxbVar) {
        super(context);
        setOrientation(1);
        setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        zu2.r(textView, 1, 15.0f);
        ezb.X(textView, cyb.A6, yxbVar);
        addView(textView, h3f.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        ezb.X(textView2, cyb.s6, yxbVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, h3f.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, yxbVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, h3f.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(ws3 ws3Var) {
        this.a.setText(ws3Var.a);
        this.b.setText(ws3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(ws3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(ws3Var.c)));
    }
}
