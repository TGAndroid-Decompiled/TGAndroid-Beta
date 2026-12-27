package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class w02 implements s65 {
    public final byte a;
    public final c b;
    public final FrameLayout c;

    public w02(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override
    public final void b(Canvas canvas) {
        byte b = this.a;
        pt1 pt1Var = null;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                frameLayout.getLocationInWindow(iArr);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                b6b b6bVar = chatActivityEnterView.e2;
                b6bVar.getLocationInWindow(iArr2);
                canvas.save();
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                Drawable backgroundImage = b6bVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                rx1 rx1Var = chatActivityEnterView.H3;
                if (rx1Var != null) {
                    pt1Var = rx1Var.E0;
                }
                if (pt1Var != null && pt1Var.getWidth() > 0) {
                    canvas.translate(pt1Var.getX(), pt1Var.getY());
                    pt1Var.draw(canvas);
                }
                canvas.restore();
                return;
            default:
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout.getLocationInWindow(iArr3);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                b6b b6bVar2 = chatActivityEnterView2.e2;
                b6bVar2.getLocationInWindow(iArr4);
                canvas.save();
                canvas.translate(iArr4[0] - iArr3[0], iArr4[1] - iArr3[1]);
                Drawable backgroundImage2 = b6bVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                rx1 rx1Var2 = chatActivityEnterView2.H3;
                if (rx1Var2 != null) {
                    pt1Var = rx1Var2.E0;
                }
                if (pt1Var != null && pt1Var.getWidth() > 0) {
                    canvas.translate(pt1Var.getX(), pt1Var.getY());
                    pt1Var.draw(canvas);
                }
                canvas.restore();
                return;
        }
    }
}
