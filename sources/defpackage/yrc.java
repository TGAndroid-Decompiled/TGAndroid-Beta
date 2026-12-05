package defpackage;

import android.content.Context;
public final class yrc extends wu8 {
    public final esc W;

    public yrc(esc escVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = escVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        esc escVar = this.W;
        escVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], escVar.Z.getMeasuredWidth()};
    }
}
