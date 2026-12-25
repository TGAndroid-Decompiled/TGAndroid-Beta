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
public final class xj extends LinearLayout {
    public final byte a = 0;
    public boolean b;
    public final View c;
    public final View d;

    public xj(Context context, z6c z6cVar) {
        super(context);
        TextView textView = new TextView(context);
        this.c = textView;
        View imageView = new ImageView(context);
        this.d = imageView;
        setOrientation(1);
        setGravity(17);
        addView(imageView, eff.o(-2, -2));
        f8c.X(textView, d7c.t6, z6cVar);
        textView.setGravity(17);
        textView.setTextSize(1, 17.0f);
        textView.setPadding(cn.M(40.0f), 0, cn.M(40.0f), cn.M(128.0f));
        addView(textView, eff.t(-2, -2, 17, 0, 24, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = 3;
        switch (this.a) {
            case 0:
                wj wjVar = (wj) this.d;
                uj ujVar = (uj) this.c;
                this.b = true;
                Point point = cn.q;
                if (point.x <= point.y) {
                    i3 = 5;
                }
                ujVar.setItemCount(i3);
                wjVar.setItemCount(i3);
                ujVar.getLayoutParams().height = cn.M(42.0f) * i3;
                wjVar.getLayoutParams().height = cn.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                this.b = true;
                if (cn.S1()) {
                    ((TextView) this.c).setPadding(cn.M(40.0f), 0, cn.M(40.0f), cn.M(128.0f));
                } else if (rotation != 3 && rotation != 1) {
                    ((TextView) this.c).setPadding(cn.M(40.0f), 0, cn.M(40.0f), cn.M(128.0f));
                } else {
                    ((TextView) this.c).setPadding(cn.M(40.0f), 0, cn.M(40.0f), 0);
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

    public xj(Activity activity, uj ujVar, wj wjVar) {
        super(activity);
        this.c = ujVar;
        this.d = wjVar;
        this.b = false;
    }
}
