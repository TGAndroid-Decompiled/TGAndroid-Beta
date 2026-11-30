package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class x18 extends FrameLayout {
    public final s59 a;

    public x18(Context context) {
        super(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setOnClickListener(new tt7(this, (byte) 5));
        int M = hl.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView((View) imageView, layoutParams);
        setPadding(0, hl.M(32.0f), 0, 0);
        setLayoutParams(new gb9(-1, -2));
    }
}
