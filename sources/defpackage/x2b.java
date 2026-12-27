package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class x2b implements Callable {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public x2b(gu7 gu7Var, p26 p26Var) {
        this.b = gu7Var;
        this.c = p26Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (z2b) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = cbh.a;
                ceh.I1();
                int i2 = ydh.a;
                ceh.I1();
                int i3 = cbh.a;
                return ((gu7) obj2).b.u((p26) obj);
        }
    }

    public x2b(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
