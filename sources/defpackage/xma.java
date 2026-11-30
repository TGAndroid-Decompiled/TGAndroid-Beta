package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class xma implements Callable {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public xma(wh7 wh7Var, ir5 ir5Var) {
        this.b = wh7Var;
        this.c = ir5Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (zma) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = x6f.a;
                w9f.O3();
                int i2 = s9f.a;
                w9f.O3();
                int i3 = x6f.a;
                return ((wh7) obj2).b.e((ir5) obj);
        }
    }

    public xma(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
