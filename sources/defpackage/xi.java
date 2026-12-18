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
public final class xi extends LinearLayout {
    public final byte a = 0;
    public boolean b;
    public final View c;
    public final View d;

    public xi(Context context, f6c f6cVar) {
        super(context);
        TextView textView = new TextView(context);
        this.c = textView;
        View imageView = new ImageView(context);
        this.d = imageView;
        setOrientation(1);
        setGravity(17);
        addView(imageView, zdf.o(-2, -2));
        m7c.X(textView, j6c.t6, f6cVar);
        textView.setGravity(17);
        textView.setTextSize(1, 17.0f);
        textView.setPadding(cm.M(40.0f), 0, cm.M(40.0f), cm.M(128.0f));
        addView(textView, zdf.t(-2, -2, 17, 0, 24, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = 3;
        switch (this.a) {
            case 0:
                wi wiVar = (wi) this.d;
                ui uiVar = (ui) this.c;
                this.b = true;
                Point point = cm.q;
                if (point.x <= point.y) {
                    i3 = 5;
                }
                uiVar.setItemCount(i3);
                wiVar.setItemCount(i3);
                uiVar.getLayoutParams().height = cm.M(42.0f) * i3;
                wiVar.getLayoutParams().height = cm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                this.b = true;
                if (cm.R1()) {
                    ((TextView) this.c).setPadding(cm.M(40.0f), 0, cm.M(40.0f), cm.M(128.0f));
                } else if (rotation != 3 && rotation != 1) {
                    ((TextView) this.c).setPadding(cm.M(40.0f), 0, cm.M(40.0f), cm.M(128.0f));
                } else {
                    ((TextView) this.c).setPadding(cm.M(40.0f), 0, cm.M(40.0f), 0);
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

    public xi(Activity activity, ui uiVar, wi wiVar) {
        super(activity);
        this.c = uiVar;
        this.d = wiVar;
        this.b = false;
    }
}
