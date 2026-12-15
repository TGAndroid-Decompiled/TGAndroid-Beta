package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class yta implements Callable {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public yta(hn7 hn7Var, vw5 vw5Var) {
        this.b = hn7Var;
        this.c = vw5Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (aua) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = dff.a;
                cif.M3();
                int i2 = yhf.a;
                cif.M3();
                int i3 = dff.a;
                return ((hn7) obj2).b.h((vw5) obj);
        }
    }

    public yta(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
