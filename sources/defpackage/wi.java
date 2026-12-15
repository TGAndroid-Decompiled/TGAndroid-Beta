package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.a;
public final class wi extends LinearLayout {
    public final byte a = 0;
    public boolean b;
    public final View c;
    public final View d;

    public wi(Context context, ayb aybVar) {
        super(context);
        TextView textView = new TextView(context);
        this.c = textView;
        View imageView = new ImageView(context);
        this.d = imageView;
        setOrientation(1);
        setGravity(17);
        addView(imageView, j3f.o(-2, -2));
        gzb.X(textView, eyb.t6, aybVar);
        textView.setGravity(17);
        textView.setTextSize(1, 17.0f);
        textView.setPadding(bm.M(40.0f), 0, bm.M(40.0f), bm.M(128.0f));
        addView(textView, j3f.t(-2, -2, 17, 0, 24, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = 3;
        switch (this.a) {
            case 0:
                vi viVar = (vi) this.d;
                ti tiVar = (ti) this.c;
                this.b = true;
                Point point = bm.q;
                if (point.x <= point.y) {
                    i3 = 5;
                }
                tiVar.setItemCount(i3);
                viVar.setItemCount(i3);
                tiVar.getLayoutParams().height = bm.M(42.0f) * i3;
                viVar.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                this.b = true;
                if (bm.R1()) {
                    ((TextView) this.c).setPadding(bm.M(40.0f), 0, bm.M(40.0f), bm.M(128.0f));
                } else if (rotation != 3 && rotation != 1) {
                    ((TextView) this.c).setPadding(bm.M(40.0f), 0, bm.M(40.0f), bm.M(128.0f));
                } else {
                    ((TextView) this.c).setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
                }
                this.b = false;
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }

    public wi(Activity activity, ti tiVar, vi viVar) {
        super(activity);
        this.c = tiVar;
        this.d = viVar;
        this.b = false;
    }
}
