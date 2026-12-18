package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class yd8 extends FrameLayout {
    public final ei9 a;

    public yd8(Context context) {
        super(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setOnClickListener(new k67(this, (byte) 10));
        int M = cm.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView((View) imageView, layoutParams);
        setPadding(0, cm.M(32.0f), 0, 0);
        setLayoutParams(new on9(-1, -2));
    }
}
