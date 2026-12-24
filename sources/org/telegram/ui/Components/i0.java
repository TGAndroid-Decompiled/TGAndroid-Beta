package org.telegram.ui.Components;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.ThemeEditorView;
public final class i0 extends FrameLayout {
    public final ImageView a;
    public final g0 b;
    public final ThemeEditorView.EditorAlert c;

    public i0(ThemeEditorView.EditorAlert editorAlert, Context context) {
        super(context);
        this.c = editorAlert;
        View view = new View(context);
        view.setBackgroundDrawable(l8c.Z(cn.M(18.0f), -854795));
        addView(view, mgf.d(-1, 36.0f, 51, 14.0f, 11.0f, 14.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232769);
        imageView.setColorFilter(new PorterDuffColorFilter(-6182737, PorterDuff.Mode.MULTIPLY));
        addView(imageView, mgf.d(36, 36.0f, 51, 16.0f, 11.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.a = imageView2;
        imageView2.setScaleType(scaleType);
        io2 io2Var = new io2();
        imageView2.setImageDrawable(io2Var);
        io2Var.f = cn.M(7.0f);
        imageView2.setScaleX(0.1f);
        imageView2.setScaleY(0.1f);
        imageView2.setAlpha(0.0f);
        addView(imageView2, mgf.d(36, 36.0f, 53, 14.0f, 11.0f, 14.0f, 0.0f));
        imageView2.setOnClickListener(new rxa(this, (byte) 24));
        g0 g0Var = new g0(this, context);
        this.b = g0Var;
        g0Var.setTextSize(1, 16.0f);
        g0Var.setHintTextColor(-6774617);
        g0Var.setTextColor(-14540254);
        g0Var.setBackgroundDrawable(null);
        g0Var.setPadding(0, 0, 0, 0);
        g0Var.setMaxLines(1);
        g0Var.setLines(1);
        g0Var.setSingleLine(true);
        g0Var.setImeOptions(268435459);
        g0Var.setHint(xo6.M0(2131745395, null));
        g0Var.setCursorColor(-11491093);
        g0Var.setCursorSize(cn.M(20.0f));
        g0Var.setCursorWidth(1.5f);
        addView(g0Var, mgf.d(-1, 40.0f, 51, 54.0f, 9.0f, 46.0f, 0.0f));
        g0Var.addTextChangedListener(new h0(this));
        g0Var.setOnEditorActionListener(new t6(this, (byte) 28));
    }
}
