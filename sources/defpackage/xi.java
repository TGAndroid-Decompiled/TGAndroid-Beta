package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class xi extends se9 {
    public final ng n1;

    public xi(Context context, int i, j63 j63Var, ng ngVar) {
        super(1, j63Var, context, true);
        int i2;
        this.n1 = ngVar;
        this.w0 = false;
        this.v0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.O = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, rwe.x(-1, -2, 51));
        ?? imageView = new ImageView(context);
        imageView.f(2131624180, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, rwe.d(160, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        tn8.v(textView, 1, 24.0f);
        vsb.X(textView, xrb.j5, j63Var);
        if (i == 0) {
            textView.setText(xd6.M0(2131745910, null));
        } else if (i == 6) {
            textView.setText(xd6.M0(2131745912, null));
        } else if (i == 1) {
            textView.setText(xd6.M0(2131745909, null));
        } else if (i == 2) {
            textView.setText(xd6.M0(2131745913, null));
        } else if (i == 5) {
            textView.setText(xd6.M0(2131745911, null));
        } else if (i == 100) {
            textView.setText(xd6.M0(2131745949, null));
        }
        TextView l = tn8.l(frameLayout, textView, rwe.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        vsb.X(l, xrb.r5, j63Var);
        jl9.p(l, 1, null, 2131745936);
        frameLayout.addView(l, rwe.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.m1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        vsb.D(editTextBoldCursor, xrb.H6, j63Var);
        int i3 = xrb.G6;
        vsb.X(editTextBoldCursor, i3, j63Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        vsb.F(editTextBoldCursor, xrb.k6, xrb.l6, xrb.p7, j63Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(xd6.M0(2131745937, null));
        vsb.l(editTextBoldCursor, 30, i3, j63Var);
        editTextBoldCursor.setCursorSize(hl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 20));
        frameLayout.addView(editTextBoldCursor, rwe.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        view.setBackground(prb.f(xrb.Fi, 8.0f));
        frameLayout2.addView(view, rwe.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout2.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        vsb.X(textView2, xrb.Ji, j63Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hl.o());
        frameLayout2.addView(textView2, rwe.e(-2, -2, 17));
        this.l1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(xd6.M0(2131745927, null));
        c3f.a(frameLayout2);
        view.setOnClickListener(new w0(this, i, (byte) 21));
        frameLayout.addView((View) frameLayout2, rwe.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.Q0 = true;
    }
}
