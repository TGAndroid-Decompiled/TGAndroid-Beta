package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class xwc extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public xwc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((axc) obj).f();
                return;
            case 1:
                wyc wycVar = (wyc) obj;
                if (wycVar.S0 == animator) {
                    wycVar.S0 = null;
                    return;
                }
                return;
            case 2:
                uyc uycVar = (uyc) obj;
                uycVar.n = false;
                uycVar.r = null;
                uycVar.c.setLayerType(0, null);
                return;
            case 3:
                dzc dzcVar = (dzc) obj;
                dzcVar.O = 0.0f;
                dzcVar.P = 0.0f;
                dzcVar.c0 = null;
                return;
            case 4:
                c0d c0dVar = (c0d) obj;
                c0dVar.J = null;
                c0dVar.j0 = 1.0f;
                c0dVar.i0 = 0.0f;
                c0dVar.h0 = 0.0f;
                c0dVar.b();
                return;
            case 5:
                o1d o1dVar = (o1d) obj;
                EditTextBoldCursor editTextBoldCursor = o1dVar.b;
                if (o1dVar.s == animator) {
                    o1dVar.s = null;
                    View view = o1dVar.a;
                    if (o1dVar.E) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (!o1dVar.E) {
                        i3 = 4;
                    }
                    editTextBoldCursor.setVisibility(i3);
                    if (o1dVar.E && !o1dVar.F) {
                        editTextBoldCursor.requestFocus();
                        ul.G3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                d2d d2dVar = (d2d) obj;
                d2dVar.n = null;
                c0d c0dVar2 = d2dVar.d;
                if (d2dVar.x) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                c0dVar2.setVisibility(i2);
                TextView textView = d2dVar.f;
                if (!d2dVar.y) {
                    i3 = 4;
                }
                textView.setVisibility(i3);
                return;
            case 7:
                ((v6d) obj).f0 = null;
                return;
            case 8:
                ((w7d) ((kv) obj).b).c.setVisibility(4);
                return;
            default:
                ((dcd) obj).L = null;
                return;
        }
    }
}
