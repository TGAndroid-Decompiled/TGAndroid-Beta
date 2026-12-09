package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public abstract class yy0 extends wz0 {
    public final LinearLayout O1;
    public FrameLayout P1;
    public l61 Q1;

    public yy0(Context context, iwb iwbVar) {
        super(context, null, false, false, iwbVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.O1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        return new wy0(this, (byte) 0);
    }

    @Override
    public final CharSequence E0() {
        return null;
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        this.k1.setTitle(charSequence);
    }
}
