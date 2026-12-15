package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class zwc extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public zwc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3 = 4;
        switch (this.a) {
            case 0:
                ((axc) this.b).c.e();
                bm.N3(((axc) this.b).a);
                if (((axc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((axc) this.b).a.getSystemService("window");
                    ((axc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((axc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 1:
                gxc gxcVar = (gxc) this.b;
                AnimatorSet animatorSet = gxcVar.R;
                gxcVar.K = false;
                gxcVar.U.e = false;
                if (gxcVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                gxcVar.c();
                return;
            case 2:
                ((oxc) this.b).e.setVisibility(8);
                return;
            case 3:
                ((mzc) this.b).o();
                return;
            case 4:
                i1d i1dVar = (i1d) this.b;
                if (i1dVar.S0 == animator) {
                    i1dVar.S0 = null;
                    return;
                }
                return;
            case 5:
                g1d g1dVar = (g1d) this.b;
                g1dVar.n = false;
                g1dVar.r = null;
                g1dVar.c.setLayerType(0, null);
                return;
            case 6:
                o1d o1dVar = (o1d) this.b;
                o1dVar.O = 0.0f;
                o1dVar.P = 0.0f;
                o1dVar.c0 = null;
                return;
            case 7:
                o2d o2dVar = (o2d) this.b;
                o2dVar.J = null;
                o2dVar.j0 = 1.0f;
                o2dVar.i0 = 0.0f;
                o2dVar.h0 = 0.0f;
                o2dVar.b();
                return;
            case 8:
                c4d c4dVar = (c4d) this.b;
                EditTextBoldCursor editTextBoldCursor = c4dVar.b;
                if (c4dVar.s == animator) {
                    c4dVar.s = null;
                    View view = c4dVar.a;
                    if (c4dVar.E) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (c4dVar.E) {
                        i3 = 0;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (c4dVar.E && !c4dVar.F) {
                        editTextBoldCursor.requestFocus();
                        bm.H3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                s4d s4dVar = (s4d) this.b;
                s4dVar.n = null;
                o2d o2dVar2 = s4dVar.d;
                if (s4dVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                o2dVar2.setVisibility(i2);
                TextView textView = s4dVar.f;
                if (s4dVar.y) {
                    i3 = 0;
                }
                textView.setVisibility(i3);
                return;
            case 10:
                ((k9d) this.b).f0 = null;
                return;
            case 11:
                ((lad) ((pv) this.b).b).c.setVisibility(4);
                return;
            default:
                ((qed) this.b).L = null;
                return;
        }
    }
}
