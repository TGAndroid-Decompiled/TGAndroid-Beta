package defpackage;

import android.util.Property;
import android.view.View;
public final class xy1 extends Property {
    public final byte a;

    public xy1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((yd2) obj).Ud);
            case 2:
                return Float.valueOf(((em8) obj).a);
            case 3:
                return Float.valueOf(((kd9) obj).w);
            default:
                return Float.valueOf(((e1c) obj).h);
        }
    }

    @Override
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                return;
            case 1:
                ((yd2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                return;
            case 2:
                ((em8) obj).b(((Float) obj2).floatValue());
                return;
            case 3:
                ((kd9) obj).setTransitionProgress(((Float) obj2).floatValue());
                return;
            default:
                e1c e1cVar = (e1c) obj;
                e1cVar.h = ((Float) obj2).floatValue();
                e1cVar.invalidate();
                return;
        }
    }
}
