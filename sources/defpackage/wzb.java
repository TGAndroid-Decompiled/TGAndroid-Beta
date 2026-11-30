package defpackage;

import android.view.ViewGroup;
public final class wzb extends ViewGroup.MarginLayoutParams {
    public int a;
    public byte b;

    public wzb(wzb wzbVar) {
        super((ViewGroup.MarginLayoutParams) wzbVar);
        this.a = 0;
        this.a = wzbVar.a;
    }

    public wzb(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.a = 0;
    }
}
