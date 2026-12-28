package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class zra implements Callable {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public zra(dn7 dn7Var, zw5 zw5Var) {
        this.b = dn7Var;
        this.c = zw5Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (bsa) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = l1i.a;
                k4i.k();
                int i2 = g4i.a;
                k4i.k();
                int i3 = l1i.a;
                return ((dn7) obj2).b.u((zw5) obj);
        }
    }

    public zra(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
