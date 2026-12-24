package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class wia extends FrameLayout {
    public final zia a;

    public wia(zia ziaVar, Context context) {
        super(context);
        this.a = ziaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zia ziaVar = this.a;
        View contentView = ziaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + ziaVar.F, iArr[1] + ziaVar.G};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (bm.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!ziaVar.B && !ziaVar.E) {
            ziaVar.E = true;
            ziaVar.l(new l1b[0]);
        }
        return true;
    }
}
