package defpackage;

import android.content.Context;
public final class ysc extends hw8 {
    public final etc W;

    public ysc(etc etcVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = etcVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        etc etcVar = this.W;
        etcVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], etcVar.Z.getMeasuredWidth()};
    }
}
