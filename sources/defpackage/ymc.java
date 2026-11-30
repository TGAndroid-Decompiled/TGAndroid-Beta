package defpackage;

import android.content.Context;
public final class ymc extends lq8 {
    public final enc W;

    public ymc(enc encVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = encVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        enc encVar = this.W;
        encVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], encVar.Z.getMeasuredWidth()};
    }
}
