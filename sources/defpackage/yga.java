package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class yga extends FrameLayout {
    public final bha a;

    public yga(bha bhaVar, Context context) {
        super(context);
        this.a = bhaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        bha bhaVar = this.a;
        View contentView = bhaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + bhaVar.F, iArr[1] + bhaVar.G};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (bm.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!bhaVar.B && !bhaVar.E) {
            bhaVar.E = true;
            bhaVar.l(new nza[0]);
        }
        return true;
    }
}
