package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class xj extends vd9 {
    public final nh n1;

    public xj(Context context, int i, f73 f73Var, nh nhVar) {
        super(1, f73Var, context, true);
        int i2;
        this.n1 = nhVar;
        this.w0 = false;
        this.v0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.O = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, dve.x(-1, -2, 51));
        ?? imageView = new ImageView(context);
        imageView.f(2131624178, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, dve.d(160, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        um8.v(textView, 1, 24.0f);
        asb.X(textView, brb.j5, f73Var);
        if (i == 0) {
            textView.setText(nd6.M0(2131745886, null));
        } else if (i == 6) {
            textView.setText(nd6.M0(2131745888, null));
        } else if (i == 1) {
            textView.setText(nd6.M0(2131745885, null));
        } else if (i == 2) {
            textView.setText(nd6.M0(2131745889, null));
        } else if (i == 5) {
            textView.setText(nd6.M0(2131745887, null));
        } else if (i == 100) {
            textView.setText(nd6.M0(2131745925, null));
        }
        TextView l = um8.l(frameLayout, textView, dve.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        asb.X(l, brb.r5, f73Var);
        mk9.q(l, 1, null, 2131745912);
        frameLayout.addView(l, dve.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.m1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        asb.D(editTextBoldCursor, brb.H6, f73Var);
        int i3 = brb.G6;
        asb.X(editTextBoldCursor, i3, f73Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        asb.F(editTextBoldCursor, brb.k6, brb.l6, brb.p7, f73Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(nd6.M0(2131745913, null));
        asb.l(editTextBoldCursor, 30, i3, f73Var);
        editTextBoldCursor.setCursorSize(hm.L(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 21));
        frameLayout.addView(editTextBoldCursor, dve.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        view.setBackground(sqb.f(brb.Fi, 8.0f));
        frameLayout2.addView(view, dve.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout2.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        asb.X(textView2, brb.Ji, f73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hm.o());
        frameLayout2.addView(textView2, dve.e(-2, -2, 17));
        this.l1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(nd6.M0(2131745903, null));
        s1f.a(frameLayout2);
        view.setOnClickListener(new w0(this, i, (byte) 21));
        frameLayout.addView((View) frameLayout2, dve.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.Q0 = true;
    }
}
