package defpackage;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
public final class yi9 extends View {
    public final HashMap a;
    public final ArrayList b;
    public final ArrayList c;
    public final int d;

    public yi9(Activity activity) {
        super(activity);
        this.a = new HashMap();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = mfe.w0;
    }

    public static String b(wf2 wf2Var) {
        vh7 messageObject = wf2Var.getMessageObject();
        if (messageObject == null) {
            return null;
        }
        return messageObject.y0() + "_" + messageObject.i1();
    }

    public final boolean a() {
        for (Map.Entry entry : this.a.entrySet()) {
            if (!((xi9) entry.getValue()).S) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
        if (drawable instanceof xi9) {
            invalidate();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        HashMap hashMap = this.a;
        for (Map.Entry entry : hashMap.entrySet()) {
            ((xi9) entry.getValue()).e();
        }
        hashMap.clear();
        this.b.clear();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        HashMap hashMap = this.a;
        for (Map.Entry entry : hashMap.entrySet()) {
            ((xi9) entry.getValue()).draw(canvas);
        }
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xi9 xi9Var = (xi9) hashMap.remove((String) obj);
                if (xi9Var != null) {
                    xi9Var.e();
                }
            }
            arrayList.clear();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        for (Map.Entry entry : this.a.entrySet()) {
            ((xi9) entry.getValue()).setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
        }
    }
}
