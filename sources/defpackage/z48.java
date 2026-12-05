package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class z48 extends FrameLayout {
    public final x89 a;

    public z48(Context context) {
        super(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setOnClickListener(new is7(this, (byte) 6));
        int M = pl.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView((View) imageView, layoutParams);
        setPadding(0, pl.M(32.0f), 0, 0);
        setLayoutParams(new ge9(-1, -2));
    }
}
