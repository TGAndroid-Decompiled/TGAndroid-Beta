package defpackage;

import android.text.StaticLayout;
import android.widget.TextView;
public abstract class zr {
    public abstract void a(StaticLayout.Builder builder, TextView textView);

    public boolean b(TextView textView) {
        return ((Boolean) as.e(textView, Boolean.FALSE, "getHorizontallyScrolling")).booleanValue();
    }
}
