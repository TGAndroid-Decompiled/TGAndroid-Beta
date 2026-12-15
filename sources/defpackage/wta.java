package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class wta implements Callable {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public wta(fn7 fn7Var, tw5 tw5Var) {
        this.b = fn7Var;
        this.c = tw5Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (yta) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = bff.a;
                aif.M3();
                int i2 = whf.a;
                aif.M3();
                int i3 = bff.a;
                return ((fn7) obj2).b.h((tw5) obj);
        }
    }

    public wta(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
