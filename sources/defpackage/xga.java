package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class xga extends FrameLayout {
    public final aha a;

    public xga(aha ahaVar, Context context) {
        super(context);
        this.a = ahaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        aha ahaVar = this.a;
        View contentView = ahaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + ahaVar.F, iArr[1] + ahaVar.G};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (bm.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!ahaVar.B && !ahaVar.E) {
            ahaVar.E = true;
            ahaVar.l(new mza[0]);
        }
        return true;
    }
}
